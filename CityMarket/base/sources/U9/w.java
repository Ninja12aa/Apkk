package U9;

import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.Regex;

/* JADX INFO: compiled from: TurbineSdkFeatureFlagsPath.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LU9/w;", "", "<init>", "()V", "kmp_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final w f8389a = new w();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final Regex f8390b = new Regex("^\\d{6}(-[^/\\s]+)?$");

    private w() {
    }

    @NotNull
    public static String a(@NotNull String segment) {
        Intrinsics.checkNotNullParameter(segment, "segment");
        byte[] bArrH = p174kotlin.text.n.h(segment);
        StringBuilder sb2 = new StringBuilder(bArrH.length * 3);
        for (byte b10 : bArrH) {
            int i10 = b10 & 255;
            f8389a.getClass();
            if ((65 > i10 || i10 >= 91) && ((97 > i10 || i10 >= 123) && !((48 <= i10 && i10 < 58) || i10 == 45 || i10 == 46 || i10 == 95 || i10 == 126))) {
                sb2.append('%');
                sb2.append("0123456789ABCDEF".charAt(i10 >> 4));
                sb2.append("0123456789ABCDEF".charAt(b10 & 15));
            } else {
                sb2.append((char) i10);
            }
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
