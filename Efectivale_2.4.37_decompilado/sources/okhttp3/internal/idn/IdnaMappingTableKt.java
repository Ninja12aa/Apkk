package okhttp3.internal.idn;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import s5.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
/* loaded from: classes.dex */
public final class IdnaMappingTableKt {
    public static final int binarySearch(int i6, int i7, @NotNull Function1<? super Integer, Integer> function1) {
        h.f(function1, "compare");
        int i8 = i7 - 1;
        while (i6 <= i8) {
            int i9 = (i6 + i8) / 2;
            int intValue = ((Number) function1.invoke(Integer.valueOf(i9))).intValue();
            if (intValue < 0) {
                i8 = i9 - 1;
            } else if (intValue > 0) {
                i6 = i9 + 1;
            } else {
                return i9;
            }
        }
        return (-i6) - 1;
    }

    public static final int read14BitInt(@NotNull String str, int i6) {
        h.f(str, "<this>");
        char charAt = str.charAt(i6);
        return (charAt << 7) + str.charAt(i6 + 1);
    }
}
