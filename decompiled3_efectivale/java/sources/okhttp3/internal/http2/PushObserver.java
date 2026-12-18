package okhttp3.internal.http2;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import okio.BufferedSource;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
@Metadata
/* loaded from: classes.dex */
public interface PushObserver {

    @NotNull
    public static final Companion Companion = Companion.$$INSTANCE;

    @JvmField
    @NotNull
    public static final PushObserver CANCEL = new Companion.PushObserverCancel();

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    @Metadata
    /* loaded from: classes.dex */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
        @Metadata
        /* loaded from: classes.dex */
        private static final class PushObserverCancel implements PushObserver {
            @Override // okhttp3.internal.http2.PushObserver
            public boolean onData(int i6, @NotNull BufferedSource bufferedSource, int i7, boolean z6) {
                s5.h.f(bufferedSource, "source");
                bufferedSource.skip(i7);
                return true;
            }

            @Override // okhttp3.internal.http2.PushObserver
            public boolean onHeaders(int i6, @NotNull List<Header> list, boolean z6) {
                s5.h.f(list, "responseHeaders");
                return true;
            }

            @Override // okhttp3.internal.http2.PushObserver
            public boolean onRequest(int i6, @NotNull List<Header> list) {
                s5.h.f(list, "requestHeaders");
                return true;
            }

            @Override // okhttp3.internal.http2.PushObserver
            public void onReset(int i6, @NotNull ErrorCode errorCode) {
                s5.h.f(errorCode, "errorCode");
            }
        }

        private Companion() {
        }
    }

    boolean onData(int i6, @NotNull BufferedSource bufferedSource, int i7, boolean z6);

    boolean onHeaders(int i6, @NotNull List<Header> list, boolean z6);

    boolean onRequest(int i6, @NotNull List<Header> list);

    void onReset(int i6, @NotNull ErrorCode errorCode);
}
