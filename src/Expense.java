import java.time.LocalDate;

public class Expense {
    private final Long id;
    private double amount;
    private ExpenseCategory category;
    private final LocalDate date;

    public enum ExpenseCategory {
        SERVICES,
        FOOD,
        SHOPPING,
        HOUSE,
        HEALTH,
        TRANSPORT,
        CLOTHING,
        OTHERS
    }

    public Expense(Long id, double amount, ExpenseCategory category) {
        this.id = id;
        this.amount = amount;
        this.category = category;
        this.date = LocalDate.now();
    }

    public Long getId() {
        return id;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        this.amount = amount;
    }

    public ExpenseCategory getCategory() {
        return category;
    }

    public void setCategory(ExpenseCategory category) {
        this.category = category;
    }

    public int[] getDate() {
        return new int[]{date.getDayOfMonth(), date.getMonthValue(), date.getYear()};
    }

    @Override
    public String toString() {
        return "Expense{" +
                "id=" + id +
                ", amount=" + amount +
                ", date=" + date +
                ", category=" + category +
                '}';
    }
}
