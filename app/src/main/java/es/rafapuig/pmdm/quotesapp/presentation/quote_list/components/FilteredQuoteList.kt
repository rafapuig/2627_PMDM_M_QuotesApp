package es.rafapuig.pmdm.quotesapp.presentation.screens.quote_list.components

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.unit.dp
import es.rafapuig.pmdm.quotesapp.domain.model.Quote
import es.rafapuig.pmdm.quotesapp.presentation.components.SearchBar
import es.rafapuig.pmdm.quotesapp.presentation.preview.QuoteListParameterProvider
import es.rafapuig.pmdm.quotesapp.ui.theme.QuotesAppTheme

@Composable
fun FilteredQuoteList(
    quotes: List<Quote>,
    isSearchBarVisible: Boolean,
    modifier: Modifier = Modifier,
    onQuoteSelected : (Quote) -> Unit = {},
    onQuoteFavorite: (Quote) -> Unit = {},
) {
    var query by rememberSaveable { mutableStateOf("") }

    val filteredQuotes = quotes

    LazyColumn(modifier = modifier) {

        if (isSearchBarVisible) item {
            SearchBar(
                query = query,
                hint = "Buscar cita o autor...",
                onQueryCharge = { newQuery -> query = newQuery }
            )
        }

        items(filteredQuotes) {quote ->
            QuoteListItem(
                quote = quote,
                modifier = Modifier
                    .padding(horizontal = 6.dp, vertical = 2.dp),
                onQuoteClick = onQuoteSelected,
                onFavoriteClick = onQuoteFavorite
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun FilteredQuoteListPreview(
    @PreviewParameter(QuoteListParameterProvider::class)
    quotes: List<Quote>
) {
    QuotesAppTheme(darkTheme = true) {
        Surface {
            FilteredQuoteList(
                quotes = quotes,
                isSearchBarVisible = true
            )
        }
    }
}