@Transactional
public class PixPaymentService {

    @PersistenceContext
    private EntityManager em;

    public PixPayment create(BigDecimal amount) {
        PixPayment pix = new PixPayment(
            UUID.randomUUID(),
            amount,
            "RECEIVED",
            LocalDateTime.now()
        );

        em.persist(pix);
        return pix;
    }

    public void validate(UUID id) {
        PixPayment pix = lock(id);

        if (pix.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
            pix.updateStatus("FAILED");
            throw new BusinessException("Invalid amount");
        }

        pix.updateStatus("VALIDATED");
    }

    public void enqueue(UUID id) {
        PixPayment pix = lock(id);
        pix.updateStatus("ENQUEUED");
    }

    private PixPayment lock(UUID id) {
        return em.find(PixPayment.class, id, LockModeType.PESSIMISTIC_WRITE);
    }
}
