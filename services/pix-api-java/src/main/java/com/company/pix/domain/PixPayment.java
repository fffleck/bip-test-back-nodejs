@Entity
@Table(name = "pix_payment")
public class PixPayment {

    @Id
    private UUID id;

    private BigDecimal amount;
    private String status;
    private LocalDateTime createdAt;

    public void updateStatus(String newStatus) {
        this.status = newStatus;
    }
}
