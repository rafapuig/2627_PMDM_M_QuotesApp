package es.rafapuig.pmdm.quotesapp.presentation.quote_details.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.unit.dp
import es.rafapuig.pmdm.quotesapp.domain.model.Quote
import es.rafapuig.pmdm.quotesapp.presentation.preview.QuoteParameterProvider
import es.rafapuig.pmdm.quotesapp.ui.theme.QuotesAppTheme

@Composable
fun QuoteDetails(
    quote: Quote,
    modifier: Modifier = Modifier,
    onFavoriteClick: (Quote) -> Unit = {},
    onShareClick: (Quote) -> Unit = {}
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween,
        modifier = modifier
            .padding(horizontal = 32.dp, vertical = 16.dp)
            .fillMaxSize()
    ) {

        QuoteImage(
            quote = quote,
            modifier = modifier
                .fillMaxWidth(.85f)
                .clip(MaterialTheme.shapes.extraLarge)
        )

        QuoteText(
            quoteText = quote.text,
            modifier = Modifier.height(250.dp)
        )
        AuthorText(
            authorText = quote.author,
            modifier = Modifier.fillMaxWidth()
        )
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            FavoriteChip(
                isFavorite = quote.isFavorite,
                onClick = { onFavoriteClick(quote) }
            )
            ShareChip(
                onClick = { onShareClick(quote) }
            )
        }
    }
}

@PreviewLightDark
@Preview
@Composable
private fun QuoteDetailsPreview(
    @PreviewParameter(
        QuoteParameterProvider::class, 1
    )
    quote: Quote
) {
    QuotesAppTheme {
        Surface {
            QuoteDetails(quote = quote)
        }
    }
}