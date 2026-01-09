package com.company.pix;

import com.company.pix.domain.Pix;
import com.company.pix.repository.PixRepository;
import com.company.pix.service.PixTransferService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.concurrent.*;

import static org.junit.jupiter.api.Assertions.*;

class PixTransferConcurrencyTest {

    private PixTransferService service;
    private PixRepository repository;

    @BeforeEach
    void setup() {
        repository = new InMemoryPixRepository(true); // thread-safe
        service = new PixTransferService(repository);

        repository.save(new Pix(1L, new BigDecimal("100")));
        repository.save(new Pix(2L, new BigDecimal("0")));
        repository.save(new Pix(3L, new BigDecimal("0")));
    }

    @Test
    void naoDevePermitirSaldoNegativoEmConcorrencia() throws Exception {

        ExecutorService executor = Executors.newFixedThreadPool(2);

        Callable<Void> t1 = () -> {
            service.transferir(1L, 2L, new BigDecimal("80"));
            return null;
        };

        Callable<Void> t2 = () -> {
            service.transferir(1L, 3L, new BigDecimal("80"));
            return null;
        };

        executor.invokeAll(java.util.List.of(t1, t2));
        executor.shutdown();
        executor.awaitTermination(5, TimeUnit.SECONDS);

        Pix origem = repository.findById(1L);

        assertTrue(origem.getSaldo().compareTo(BigDecimal.ZERO) >= 0);

        BigDecimal total =
            repository.findById(1L).getSaldo()
            .add(repository.findById(2L).getSaldo())
            .add(repository.findById(3L).getSaldo());

        assertEquals(new BigDecimal("100"), total);
    }
}
