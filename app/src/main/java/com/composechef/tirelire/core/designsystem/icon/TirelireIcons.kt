package com.composechef.tirelire.core.designsystem.icon

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.automirrored.outlined.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.outlined.KeyboardArrowRight
import androidx.compose.material.icons.outlined.AccountBalance
import androidx.compose.material.icons.outlined.AccountBalanceWallet
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material.icons.outlined.ArrowDropDown
import androidx.compose.material.icons.outlined.CardGiftcard
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.DateRange
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.DirectionsBus
import androidx.compose.material.icons.outlined.Euro
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Lightbulb
import androidx.compose.material.icons.outlined.LocalHospital
import androidx.compose.material.icons.outlined.MoreHoriz
import androidx.compose.material.icons.outlined.Movie
import androidx.compose.material.icons.outlined.NorthEast
import androidx.compose.material.icons.outlined.Payments
import androidx.compose.material.icons.outlined.People
import androidx.compose.material.icons.outlined.PhoneAndroid
import androidx.compose.material.icons.outlined.PieChart
import androidx.compose.material.icons.outlined.Receipt
import androidx.compose.material.icons.outlined.Restaurant
import androidx.compose.material.icons.outlined.Savings
import androidx.compose.material.icons.outlined.School
import androidx.compose.material.icons.outlined.ShoppingBag
import androidx.compose.material.icons.outlined.SouthWest
import androidx.compose.material.icons.outlined.Storefront
import androidx.compose.material.icons.outlined.Work
import androidx.compose.ui.graphics.vector.ImageVector

/** Toutes les icônes de l'app, au même endroit. Un écran n'importe jamais `Icons` directement. */
object TirelireIcons {
    // Navigation et actions
    val Summary: ImageVector = Icons.Outlined.PieChart
    val Transactions: ImageVector = Icons.Outlined.Receipt
    val Accounts: ImageVector = Icons.Outlined.AccountBalanceWallet
    val Add: ImageVector = Icons.Outlined.Add
    val Back: ImageVector = Icons.AutoMirrored.Outlined.ArrowBack
    val Close: ImageVector = Icons.Outlined.Close
    val Delete: ImageVector = Icons.Outlined.Delete
    val PreviousMonth: ImageVector = Icons.AutoMirrored.Outlined.KeyboardArrowLeft
    val NextMonth: ImageVector = Icons.AutoMirrored.Outlined.KeyboardArrowRight
    val DropDown: ImageVector = Icons.Outlined.ArrowDropDown
    val Calendar: ImageVector = Icons.Outlined.DateRange
    // L'argent qui entre (↙) et l'argent qui sort (↗), comme dans les apps bancaires.
    val Income: ImageVector = Icons.Outlined.SouthWest
    val Expense: ImageVector = Icons.Outlined.NorthEast

    // Types de comptes
    val Cash: ImageVector = Icons.Outlined.Payments
    val Bank: ImageVector = Icons.Outlined.AccountBalance
    val MobileMoney: ImageVector = Icons.Outlined.PhoneAndroid
    val Savings: ImageVector = Icons.Outlined.Savings

    // Catégories
    val Food: ImageVector = Icons.Outlined.Restaurant
    val Transport: ImageVector = Icons.Outlined.DirectionsBus
    val Housing: ImageVector = Icons.Outlined.Home
    val Bills: ImageVector = Icons.Outlined.Lightbulb
    val Health: ImageVector = Icons.Outlined.LocalHospital
    val Leisure: ImageVector = Icons.Outlined.Movie
    val Shopping: ImageVector = Icons.Outlined.ShoppingBag
    val Education: ImageVector = Icons.Outlined.School
    val Family: ImageVector = Icons.Outlined.People
    val Other: ImageVector = Icons.Outlined.MoreHoriz
    val Salary: ImageVector = Icons.Outlined.Work
    val Business: ImageVector = Icons.Outlined.Storefront
    val Gift: ImageVector = Icons.Outlined.CardGiftcard
    val Money: ImageVector = Icons.Outlined.Euro
}
