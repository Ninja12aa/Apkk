package okhttp3.internal;

import java.io.EOFException;
import kotlin.Metadata;
import okio.BufferedSource;
import org.jetbrains.annotations.NotNull;
import s5.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
/* loaded from: classes.dex */
public final class IsProbablyUtf8Kt {
    public static final boolean isProbablyUtf8(@NotNull BufferedSource bufferedSource, long j6) {
        h.f(bufferedSource, "<this>");
        try {
            BufferedSource peek = bufferedSource.peek();
            for (long j7 = 0; j7 < j6; j7++) {
                if (!peek.u()) {
                    int M = peek.M();
                    if (Character.isISOControl(M) && !Character.isWhitespace(M)) {
                        return false;
                    }
                } else {
                    return true;
                }
            }
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }

    public static /* synthetic */ boolean isProbablyUtf8$default(BufferedSource bufferedSource, long j6, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            j6 = Long.MAX_VALUE;
        }
        return isProbablyUtf8(bufferedSource, j6);
    }
}
