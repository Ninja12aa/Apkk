package okhttp3.internal.publicsuffix;

import kotlin.Metadata;
import okhttp3.internal.publicsuffix.PublicSuffixList;
import org.jetbrains.annotations.NotNull;
import s5.h;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
@Metadata
/* loaded from: classes.dex */
public final class PublicSuffixList_androidKt {
    @NotNull
    public static final PublicSuffixList getDefault(@NotNull PublicSuffixList.Companion companion) {
        h.f(companion, "<this>");
        return new AssetPublicSuffixList(null, 1, null);
    }
}
