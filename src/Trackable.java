import java.math.BigDecimal;
import java.util.List;

public interface Trackable {
    boolean addExpense(Expense expense);
    boolean addExpenses(List<Expense> expenses);
    List<Expense> getAllExpenses();
    List<Expense> getExpensesByDate(int year);
    List<Expense> getExpensesByDate(int year, int month);
    List<Expense> getExpensesByDate(int year, int month, int day);
    List<Expense> getExpensesByCategory(Expense.ExpenseCategory category);
    BigDecimal calculateAmountExpendedByDate(int year);
    BigDecimal calculateAmountExpendedByDate(int year, int month);
    BigDecimal calculateAmountExpendedByDate(int year, int month, int day);
    BigDecimal calculateAmountExpendedByCategory(Expense.ExpenseCategory category);
}
