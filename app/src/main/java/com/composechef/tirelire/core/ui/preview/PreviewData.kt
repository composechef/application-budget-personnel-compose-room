package com.composechef.tirelire.core.ui.preview

import com.composechef.tirelire.core.model.Account
import com.composechef.tirelire.core.model.AccountType
import com.composechef.tirelire.core.model.Category
import com.composechef.tirelire.core.model.CategorySpending
import com.composechef.tirelire.core.model.Money
import com.composechef.tirelire.core.model.MonthSummary
import com.composechef.tirelire.core.model.Transaction
import com.composechef.tirelire.core.model.TransactionType
import java.time.LocalDate
import java.time.YearMonth

/**
 * Données d'exemple pour les previews : trois comptes et les transactions de novembre 2026. Le
 * bilan correspond à ces transactions. Les montants sont en centimes.
 */
internal object PreviewData {
    val month: YearMonth = YearMonth.of(2026, 11)

    val cash = Account(
        id = 1,
        name = "Espèces",
        type = AccountType.Cash,
        balance = Money(cents = 8_540),
    )

    val bank = Account(
        id = 2,
        name = "Compte courant",
        type = AccountType.Bank,
        balance = Money(cents = 184_210),
    )

    val savings = Account(
        id = 3,
        name = "Livret A",
        type = AccountType.Savings,
        balance = Money(cents = 350_000),
    )

    val accounts = listOf(cash, bank, savings)

    val transactions = listOf(
        transaction(
            id = 1,
            account = cash,
            type = TransactionType.Expense,
            category = Category.Food,
            cents = 3_240,
            date = LocalDate.of(2026, 11, 21),
            note = "Courses",
        ),
        transaction(
            id = 2,
            account = cash,
            type = TransactionType.Expense,
            category = Category.Transport,
            cents = 1_690,
            date = LocalDate.of(2026, 11, 21),
            note = "Tickets de bus",
        ),
        transaction(
            id = 3,
            account = bank,
            type = TransactionType.Expense,
            category = Category.Bills,
            cents = 6_400,
            date = LocalDate.of(2026, 11, 20),
            note = "Électricité",
        ),
        transaction(
            id = 4,
            account = bank,
            type = TransactionType.Expense,
            category = Category.Shopping,
            cents = 4_590,
            date = LocalDate.of(2026, 11, 18),
            note = "Livres",
        ),
        transaction(
            id = 5,
            account = cash,
            type = TransactionType.Expense,
            category = Category.Leisure,
            cents = 1_200,
            date = LocalDate.of(2026, 11, 15),
            note = "Cinéma",
        ),
        transaction(
            id = 6,
            account = bank,
            type = TransactionType.Expense,
            category = Category.Family,
            cents = 5_000,
            date = LocalDate.of(2026, 11, 10),
            note = "Cadeau pour maman",
        ),
        transaction(
            id = 7,
            account = bank,
            type = TransactionType.Income,
            category = Category.Gift,
            cents = 10_000,
            date = LocalDate.of(2026, 11, 8),
            note = "Anniversaire",
        ),
        transaction(
            id = 8,
            account = bank,
            type = TransactionType.Expense,
            category = Category.Housing,
            cents = 75_000,
            date = LocalDate.of(2026, 11, 5),
            note = "Loyer",
        ),
        transaction(
            id = 9,
            account = bank,
            type = TransactionType.Income,
            category = Category.Salary,
            cents = 210_000,
            date = LocalDate.of(2026, 11, 1),
        ),
    )

    val summary = MonthSummary(
        income = Money(cents = 220_000),
        expense = Money(cents = 97_120),
        balance = Money(cents = 122_880),
        categories = listOf(
            spending(Category.Housing, cents = 75_000, percent = 77),
            spending(Category.Bills, cents = 6_400, percent = 7),
            spending(Category.Family, cents = 5_000, percent = 5),
            spending(Category.Shopping, cents = 4_590, percent = 5),
            spending(Category.Food, cents = 3_240, percent = 3),
            spending(Category.Transport, cents = 1_690, percent = 2),
            spending(Category.Leisure, cents = 1_200, percent = 1),
        ),
    )

    private fun transaction(
        id: Long,
        account: Account,
        type: TransactionType,
        category: Category,
        cents: Long,
        date: LocalDate,
        note: String = "",
    ) = Transaction(
        id = id,
        accountId = account.id,
        accountName = account.name,
        type = type,
        category = category,
        amount = Money(cents = cents),
        date = date,
        note = note,
    )

    private fun spending(category: Category, cents: Long, percent: Int) =
        CategorySpending(category = category, amount = Money(cents = cents), percent = percent)
}
