package okhttp3.internal.publicsuffix;

import g5.r;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import okio.BufferedSource;
import okio.Source;
import okio.f;
import okio.j0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p5.a;
import s5.h;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
@Metadata
/* loaded from: classes.dex */
public abstract class BasePublicSuffixList implements PublicSuffixList {
    public f bytes;
    public f exceptionBytes;

    @NotNull
    private final AtomicBoolean listRead = new AtomicBoolean(false);

    @NotNull
    private final CountDownLatch readCompleteLatch = new CountDownLatch(1);

    @Nullable
    private IOException readFailure;

    private final void readTheList() {
        try {
            BufferedSource c7 = j0.c(listSource());
            try {
                f i6 = c7.i(c7.readInt());
                f i7 = c7.i(c7.readInt());
                r rVar = r.f11911a;
                a.a(c7, null);
                synchronized (this) {
                    h.c(i6);
                    setBytes(i6);
                    h.c(i7);
                    setExceptionBytes(i7);
                }
            } finally {
            }
        } finally {
            this.readCompleteLatch.countDown();
        }
    }

    private final void readTheListUninterruptibly() {
        boolean z6 = false;
        while (true) {
            try {
                try {
                    readTheList();
                    break;
                } catch (InterruptedIOException unused) {
                    Thread.interrupted();
                    z6 = true;
                } catch (IOException e6) {
                    this.readFailure = e6;
                    if (!z6) {
                        return;
                    }
                }
            } finally {
                if (z6) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    @Override // okhttp3.internal.publicsuffix.PublicSuffixList
    public void ensureLoaded() {
        if (!this.listRead.get() && this.listRead.compareAndSet(false, true)) {
            readTheListUninterruptibly();
        } else {
            try {
                this.readCompleteLatch.await();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
        if (this.bytes != null) {
            return;
        }
        IllegalStateException illegalStateException = new IllegalStateException("Unable to load " + getPath() + " resource.");
        illegalStateException.initCause(this.readFailure);
        throw illegalStateException;
    }

    @Override // okhttp3.internal.publicsuffix.PublicSuffixList
    @NotNull
    public f getBytes() {
        f fVar = this.bytes;
        if (fVar != null) {
            return fVar;
        }
        h.v("bytes");
        return null;
    }

    @Override // okhttp3.internal.publicsuffix.PublicSuffixList
    @NotNull
    public f getExceptionBytes() {
        f fVar = this.exceptionBytes;
        if (fVar != null) {
            return fVar;
        }
        h.v("exceptionBytes");
        return null;
    }

    @NotNull
    public abstract Object getPath();

    @NotNull
    public abstract Source listSource();

    public void setBytes(@NotNull f fVar) {
        h.f(fVar, "<set-?>");
        this.bytes = fVar;
    }

    public void setExceptionBytes(@NotNull f fVar) {
        h.f(fVar, "<set-?>");
        this.exceptionBytes = fVar;
    }
}
