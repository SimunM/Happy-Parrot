package hr.ferit.happyparrot

import android.graphics.Typeface
import android.text.TextPaint
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontSynthesis
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.font.createFontFamilyResolver
import androidx.core.content.res.ResourcesCompat
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import hr.ferit.happyparrot.ui.theme.AppTypography
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class ThemeTypographyTest {
    @Test
    fun materialStylesResolveBundledFonts() {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        val resolver = createFontFamilyResolver(context)

        fun assertFont(style: TextStyle, fontRes: Int, sample: String) {
            val expected = checkNotNull(ResourcesCompat.getFont(context, fontRes))
            val actual = resolver.resolve(
                fontFamily = style.fontFamily,
                fontWeight = style.fontWeight ?: FontWeight.Normal,
                fontStyle = style.fontStyle ?: FontStyle.Normal,
                fontSynthesis = style.fontSynthesis ?: FontSynthesis.All,
            ).value as Typeface
            val paint = TextPaint().apply { textSize = 64f }
            paint.typeface = expected
            val expectedWidth = paint.measureText(sample)
            paint.typeface = actual
            assertEquals(expectedWidth, paint.measureText(sample), 0.01f)
        }

        val latin = "HappyParrot: čćđšž 0123456789"
        val georgian = "ქართული ანბანი"
        assertFont(AppTypography.bodyLarge, R.font.noto_serif_regular, latin)
        assertFont(AppTypography.labelLarge, R.font.noto_serif_medium, latin)
        assertFont(AppTypography.headlineLarge, R.font.noto_serif_georgian_regular, georgian)
        assertFont(AppTypography.titleMedium, R.font.noto_serif_georgian_medium, georgian)
    }
}
