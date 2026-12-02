package okhttp3.internal.connection;

import kotlin.Metadata;
import kotlin.jvm.JvmField;
import okhttp3.internal.ws.RealWebSocket;
import s5.f;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
/* loaded from: classes.dex */
public final class AddressPolicy {

    @JvmField
    public final long backoffDelayMillis;

    @JvmField
    public final int backoffJitterMillis;

    @JvmField
    public final int minimumConcurrentCalls;

    public AddressPolicy() {
        this(0, 0L, 0, 7, null);
    }

    public AddressPolicy(int i6, long j6, int i7) {
        this.minimumConcurrentCalls = i6;
        this.backoffDelayMillis = j6;
        this.backoffJitterMillis = i7;
    }

    public /* synthetic */ AddressPolicy(int i6, long j6, int i7, int i8, f fVar) {
        this((i8 & 1) != 0 ? 0 : i6, (i8 & 2) != 0 ? RealWebSocket.CANCEL_AFTER_CLOSE_MILLIS : j6, (i8 & 4) != 0 ? 100 : i7);
    }
}
