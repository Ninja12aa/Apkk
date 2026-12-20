package U9;

import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FeatureFlag.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class b {
    @NotNull
    public static final String a(@NotNull String raw) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        StringBuilder sb2 = new StringBuilder(raw.length());
        int length = raw.length();
        for (int i10 = 0; i10 < length; i10++) {
            sb2.append(Character.toLowerCase(raw.charAt(i10)));
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
