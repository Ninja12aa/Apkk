package okhttp3.internal.ws;

import kotlin.Metadata;
import okio.f;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
/* loaded from: classes.dex */
public final class MessageDeflaterKt {

    @NotNull
    private static final f EMPTY_DEFLATE_BLOCK = f.f14177g.b("000000ffff");
    private static final int LAST_OCTETS_COUNT_TO_REMOVE_AFTER_DEFLATION = 4;
}
