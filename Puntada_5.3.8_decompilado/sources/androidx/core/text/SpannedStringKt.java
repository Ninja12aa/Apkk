package androidx.core.text;

import android.text.Spanned;
import android.text.SpannedString;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes.dex */
public final class SpannedStringKt {
    @NotNull
    public static final Spanned toSpanned(@NotNull CharSequence charSequence) {
        return SpannedString.valueOf(charSequence);
    }
}
