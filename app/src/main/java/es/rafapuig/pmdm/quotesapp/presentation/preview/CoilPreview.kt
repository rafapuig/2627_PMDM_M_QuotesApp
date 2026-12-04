package es.rafapuig.pmdm.quotesapp.presentation.preview

import androidx.annotation.DrawableRes
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalResources
import coil3.ColorImage
import coil3.annotation.ExperimentalCoilApi
import coil3.asImage
import coil3.compose.AsyncImagePreviewHandler
import coil3.compose.LocalAsyncImagePreviewHandler
import es.rafapuig.pmdm.quotesapp.R


@OptIn(ExperimentalCoilApi::class)
@Composable
fun AsyncImageWithPreview(
    @DrawableRes drawableResId: Int = R.drawable.strawberries_1080_1200x1200,
    content: @Composable () -> Unit
) {
    val resources = LocalResources.current

    val previewHandler = remember(drawableResId) {

        AsyncImagePreviewHandler {
            resources
                .getDrawable(drawableResId, null)
                .asImage()
        }
    }

    CompositionLocalProvider(
        LocalAsyncImagePreviewHandler provides previewHandler
    ) {
        content()
    }
}