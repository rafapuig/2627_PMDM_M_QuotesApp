package es.rafapuig.pmdm.quotesapp.presentation.quote_details

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import es.rafapuig.pmdm.quotesapp.data.QuoteProvider
import es.rafapuig.pmdm.quotesapp.domain.model.Quote
import es.rafapuig.pmdm.quotesapp.presentation.components.TopAppBarWithBackNavigationButton
import es.rafapuig.pmdm.quotesapp.presentation.preview.QuoteParameterProvider
import es.rafapuig.pmdm.quotesapp.presentation.quote_details.components.ErrorBox
import es.rafapuig.pmdm.quotesapp.presentation.quote_details.components.QuoteDetails
import es.rafapuig.pmdm.quotesapp.presentation.quote_details.components.QuoteText
import es.rafapuig.pmdm.quotesapp.presentation.utils.share
import es.rafapuig.pmdm.quotesapp.ui.theme.QuotesAppTheme

@Composable
fun QuoteDetailsScreen(
    quote: Quote?,
    modifier: Modifier = Modifier,
    onFavorite: (Quote) -> Unit = {},
    onBack: () -> Unit = {}
) {
    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBarWithBackNavigationButton(
                title = "Cita de ${quote?.author}",
                onBack = onBack
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .padding(innerPadding)
        ) {
            quote?.let {
                val context = LocalContext.current
                QuoteDetails(
                    quote = quote,
                    onFavoriteClick = onFavorite,
                    onShareClick = { it.share(context) }
                )
            } ?: run {
                ErrorBox()
            }
        }
    }
}

@Preview(showSystemUi = true)
@Composable
private fun QuoteDetailsScreenPreview(
    @PreviewParameter(
        QuoteParameterProvider::class,
        3
    )
    quote: Quote
) {
    QuotesAppTheme(dynamicColor = false, darkTheme = true) {
        QuoteDetailsScreen(quote = quote)
    }
}

@Preview(showSystemUi = true)
@Composable
private fun QuoteDetailsScreenPreview() {
    QuotesAppTheme(dynamicColor = false, darkTheme = true) {

        var quote by remember {
            mutableStateOf(QuoteProvider.programmingQuotes[1])
        }

        QuoteDetailsScreen(
            quote = quote,
            onFavorite = {
                quote = it.copy(isFavorite = !it.isFavorite)
            }
        )
    }
}