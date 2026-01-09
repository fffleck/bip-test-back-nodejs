package com.company.pix;

import com.company.pix.domain.Pix;
import com.company.pix.exception.BusinessException;
import com.company.pix.repository.PixRepository;
import com.company.pix.service.PixTransferService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class PixTransferServiceTest {

    private PixTransferService service;
    private PixRepository repository;

    @BeforeEach
    void setup() {
        repository = new InMemoryPixRepository();
        service = new PixTransferService(repository);

        repository.save(new Pix(1L, new BigDecimal("100")));
        repository.save(new Pix(2L, new BigDecimal("50")));
    }

    @Test
    void deveTransferirComSaldoSuficiente() {
        service.transferir(1L, 2L, new BigDecimal("30"));

        assertEquals(new BigDecimal("70"), repository.findById(1L).getSaldo());
        assertEquals(new BigDecimal("80"), repository.findById(2L).getSaldo());
    }

    @Test
    void deveLancarExcecaoSeSaldoInsuficiente() {
        assertThrows(BusinessException.class, () ->
            service.transferir(1L, 2L, new BigDecimal("200"))
        );
    }
}
