package okhttp3.internal.publicsuffix;

import kotlin.Metadata;
import okhttp3.internal.publicsuffix.PublicSuffixList;
import org.jetbrains.annotations.NotNull;
import s5.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
/* loaded from: classes.dex */
public final class PublicSuffixList_androidKt {
    @NotNull
    public static final PublicSuffixList getDefault(@NotNull PublicSuffixList.Companion companion) {
        h.f(companion, "<this>");
        return new AssetPublicSuffixList(null, 1, null);
    }
}
