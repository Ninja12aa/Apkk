package okhttp3.internal;

import java.text.Normalizer;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import s5.h;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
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
