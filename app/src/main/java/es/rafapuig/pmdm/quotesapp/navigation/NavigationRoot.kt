package es.rafapuig.pmdm.quotesapp.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import es.rafapuig.pmdm.quotesapp.data.QuoteManager
import es.rafapuig.pmdm.quotesapp.presentation.about.AboutScreen
import es.rafapuig.pmdm.quotesapp.presentation.quote_details.QuoteDetailsScreen
import es.rafapuig.pmdm.quotesapp.presentation.quote_list.QuoteListScreen
import es.rafapuig.pmdm.quotesapp.ui.theme.QuotesAppTheme

@Composable
fun NavigationRoot(
    modifier: Modifier = Modifier
) {
    val backStack =
        rememberNavBackStack(
            QuoteListKey
        )

    val onNavigateBack = {
        backStack.removeLastOrNull()
    }

    NavDisplay(
        modifier = modifier,
        backStack = backStack,
        entryProvider = entryProvider {
            entry<AboutKey> {
                AboutScreen(
                    onBack = { onNavigateBack() }
                )
            }
            entry<QuoteListKey> {
                QuoteListScreen(
                    onRandomQuote = {
                        val quoteId = QuoteManager.getRandomQuote().id
                        backStack += QuoteDetailsKey(quoteId)
                    },
                    onSelectedQuote = {
                        backStack+= QuoteDetailsKey(it.id)
                    }
                )
            }
            entry<QuoteDetailsKey> { key ->
                QuoteDetailsScreen(
                    QuoteManager.getQuoteById(key.quoteId),
                    onFavorite = { quote ->
                        QuoteManager.toggleFavorite(quote.id)
                    },
                    onBack = { onNavigateBack() }
                )
            }
        }
    )

}

@Preview
@Composable
private fun NavigationRootPreview() {
    QuotesAppTheme(darkTheme = true) {
        NavigationRoot()
    }
}