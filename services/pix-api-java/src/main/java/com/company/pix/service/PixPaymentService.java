@Transactional
public boolean tryStartProcessing(UUID pixId) {
    PixPayment pix = em.find(
        PixPayment.class,
        pixId,
        LockModeType.PESSIMISTIC_WRITE
    );

    if (!pix.getStatus().equals("ENQUEUED")) {
        return false; // já processado ou inválido
    }

    pix.updateStatus("PROCESSING");
    return true;
}
