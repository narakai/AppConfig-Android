package com.leon.appconfig.compose

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withLink

/** http(s) links in a reply, e.g. the store's redeem page with the code filled in. */
private val URL = Regex("""https?://[^\s<>"'，。、）)]+""")

/** [text] with its web links tappable (opened by the platform's UriHandler) and underlined. */
internal fun linkified(text: String, color: Color): AnnotatedString = buildAnnotatedString {
    val style = TextLinkStyles(SpanStyle(color = color, textDecoration = TextDecoration.Underline))
    var at = 0
    for (m in URL.findAll(text)) {
        append(text.substring(at, m.range.first))
        withLink(LinkAnnotation.Url(m.value, style)) { append(m.value) }
        at = m.range.last + 1
    }
    append(text.substring(at))
}
