package okhttp3.internal.http;

import a6.a0;
import a6.c0;
import a6.t;
import a6.y;
import java.io.IOException;
import kotlin.Metadata;
import okhttp3.internal.connection.RealCall;
import okio.Sink;
import okio.Socket;
import okio.Source;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
@Metadata
/* loaded from: classes.dex */
public interface ExchangeCodec {

    @NotNull
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final int DISCARD_STREAM_TIMEOUT_MILLIS = 100;

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    @Metadata
    /* loaded from: classes.dex */
    public interface Carrier {
        /* renamed from: cancel */
        void mo11cancel();

        @NotNull
        c0 getRoute();

        void noNewExchanges();

        void trackFailure(@NotNull RealCall realCall, @Nullable IOException iOException);
    }

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    @Metadata
    /* loaded from: classes.dex */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final int DISCARD_STREAM_TIMEOUT_MILLIS = 100;

        private Companion() {
        }
    }

    void cancel();

    @NotNull
    Sink createRequestBody(@NotNull y yVar, long j6);

    void finishRequest();

    void flushRequest();

    @NotNull
    Carrier getCarrier();

    @NotNull
    Socket getSocket();

    boolean isResponseComplete();

    @NotNull
    Source openResponseBodySource(@NotNull a0 a0Var);

    @Nullable
    t peekTrailers();

    @Nullable
    a0.a readResponseHeaders(boolean z6);

    long reportedContentLength(@NotNull a0 a0Var);

    void writeRequestHeaders(@NotNull y yVar);
}
