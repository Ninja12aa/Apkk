package okhttp3.internal;

import java.text.Normalizer;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import s5.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
/* loaded from: classes.dex */
public final class _NormalizeJvmKt {
    @NotNull
    public static final String normalizeNfc(@NotNull String str) {
        h.f(str, "string");
        String normalize = Normalizer.normalize(str, Normalizer.Form.NFC);
        h.e(normalize, "normalize(...)");
        return normalize;
    }
}
