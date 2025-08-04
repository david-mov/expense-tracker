import java.math.BigDecimal;
import java.time.Year;
import java.util.ArrayList;
import java.util.List;

public class Tracker implements Trackable{
    private List<Expense> expenses;

    public Tracker() {
        this.expenses = new ArrayList<>(2000);
    }

    public Tracker(List<Expense> expenses) {
        this.expenses = expenses;
    }

    @Override
    public boolean addExpense(Expense expense) {
        this.expenses.add(expense);
        return true;
    }

    @Override
    public boolean addExpenses(List<Expense> expenses) {
        this.expenses.addAll(expenses);
        return true;
    }

    @Override
    public List<Expense> getAllExpenses() {
        return this.expenses;
    }

    @Override
    public List<Expense> getExpensesByDate(int year) {
        List<Expense> result = new ArrayList<>();
        for (Expense expense : this.expenses) {
            if (expense.getDate()[2] == year) result.add(expense);
        }
        return result;
    }

    @Override
    public List<Expense> getExpensesByDate(int year, int month) {
        List<Expense> result = new ArrayList<>();
        for (Expense expense : this.expenses) {
            int[] date = expense.getDate();
            if (date[2] == year && date[1] == month) result.add(expense);
        }
        return result;
    }

    @Override
    public List<Expense> getExpensesByDate(int year, int month, int day) {
        List<Expense> result = new ArrayList<>();
        for (Expense expense : this.expenses) {
            int[] date = expense.getDate();
            if (date[2] == year && date[1] == month && date[0] == day) {
                result.add(expense);
            }
        }
        return result;
    }

    @Override
    public List<Expense> getExpensesByCategory(Expense.ExpenseCategory category) {
        List<Expense> result = new ArrayList<>();
        for (Expense expense : this.expenses) {
            if (expense.getCategory() == category) result.add(expense);
        }
        return result;
    }

    @Override
    public BigDecimal calculateAmountExpendedByDate(int year) {
        return expenses.stream()
                .filter(expense -> expense.getDate()[2] == year)
                .map(Expense::getAmount)
                .map(BigDecimal::valueOf)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    @Override
    public BigDecimal calculateAmountExpendedByDate(int year, int month) {
        return expenses.stream()
                .filter(expense -> {
                    int[] date = expense.getDate();
                    return (date[2] == year && date[1] == month);
                })
                .map(Expense::getAmount)
                .map(BigDecimal::valueOf)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    @Override
    public BigDecimal calculateAmountExpendedByDate(int year, int month, int day) {
        return expenses.stream()
                .filter(expense -> {
                    int[] date = expense.getDate();
                    return (date[2] == year && date[1] == month && date[0] == day);
                })
                .map(Expense::getAmount)
                .map(BigDecimal::valueOf)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    @Override
    public BigDecimal calculateAmountExpendedByCategory(Expense.ExpenseCategory category) {
        return expenses.stream()
                .filter(expense -> expense.getCategory() == category)
                .map(Expense::getAmount)
                .map(BigDecimal::valueOf)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
