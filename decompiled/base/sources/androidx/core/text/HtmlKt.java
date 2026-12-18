package androidx.core.text;

import android.text.Html;
import android.text.Spanned;

/* compiled from: Html.kt */
/* loaded from: classes.dex */
public final class HtmlKt {
    public static final Spanned parseAsHtml(String str, int i, Html.ImageGetter imageGetter, Html.TagHandler tagHandler) {
        return HtmlCompat.fromHtml(str, i, imageGetter, tagHandler);
    }

    public static final String toHtml(Spanned spanned, int i) {
        return HtmlCompat.toHtml(spanned, i);
    }
}
