package es.rafapuig.pmdm.quotesapp.presentation.screens.quote_list.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.unit.dp
import es.rafapuig.pmdm.quotesapp.R
import es.rafapuig.pmdm.quotesapp.domain.model.Quote
import es.rafapuig.pmdm.quotesapp.presentation.preview.QuoteParameterProvider
import es.rafapuig.pmdm.quotesapp.presentation.quote_list.components.QuoteAvatar
import es.rafapuig.pmdm.quotesapp.ui.theme.QuotesAppTheme

@Composable
fun QuoteListItem(
    quote: Quote,
    modifier: Modifier = Modifier,
    onQuoteClick: (Quote) -> Unit = {},
    onFavoriteClick: (Quote) -> Unit = {}
) {
    Row(
        modifier = modifier
            .height(IntrinsicSize.Max)
            .clip(MaterialTheme.shapes.medium)
            .clickable { onQuoteClick(quote) }
            .padding(vertical = 8.dp, horizontal = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement
            .spacedBy(16.dp, alignment = Alignment.Start)
    ) {

        QuoteAvatar(quote = quote)

        Column(
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = quote.text,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.align(Alignment.End),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = quote.author,
                    color = MaterialTheme.colorScheme.primary,
                    style = MaterialTheme.typography.bodyMedium,
                    fontStyle = FontStyle.Italic,
                    fontWeight = FontWeight.SemiBold
                    //modifier = Modifier
                )
                Icon(
                    painter = painterResource(
                        if(quote.isFavorite) R.drawable.star_fill1_24px
                                else R.drawable.star_24px),
                    contentDescription = "Favorite",
                    modifier = Modifier.clickable {
                        onFavoriteClick(quote)
                    }
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun QuoteListItemPreview(
    @PreviewParameter(QuoteParameterProvider::class, 15)
    quote: Quote
) {
    QuotesAppTheme(darkTheme = true) {
        Surface {
            QuoteListItem(
                quote = quote
            )
        }
    }
}