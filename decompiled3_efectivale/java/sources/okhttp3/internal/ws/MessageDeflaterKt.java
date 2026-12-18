package okhttp3.internal.ws;

import kotlin.Metadata;
import okio.f;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
@Metadata
/* loaded from: classes.dex */
public final class MessageDeflaterKt {

    @NotNull
    private static final f EMPTY_DEFLATE_BLOCK = f.f14174g.b("000000ffff");
    private static final int LAST_OCTETS_COUNT_TO_REMOVE_AFTER_DEFLATION = 4;
}
