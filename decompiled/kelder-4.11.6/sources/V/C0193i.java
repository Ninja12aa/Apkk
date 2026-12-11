package V;

import B.RunnableC0008c;
import D.C0102q0;
import android.content.Context;
import android.media.MediaMuxer;
import android.net.Uri;
import android.os.Build;
import java.io.IOException;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import u.AbstractC1781v;
import x1.C1865l;

/* renamed from: V.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0193i implements AutoCloseable {

    /* renamed from: S, reason: collision with root package name */
    public final J3.c f3355S;

    /* renamed from: T, reason: collision with root package name */
    public final AtomicBoolean f3356T;

    /* renamed from: U, reason: collision with root package name */
    public final AtomicReference f3357U;

    /* renamed from: V, reason: collision with root package name */
    public final AtomicReference f3358V;

    /* renamed from: W, reason: collision with root package name */
    public final AtomicReference f3359W;

    /* renamed from: X, reason: collision with root package name */
    public final AtomicBoolean f3360X;

    /* renamed from: Y, reason: collision with root package name */
    public final C0102q0 f3361Y;

    /* renamed from: Z, reason: collision with root package name */
    public final C0198n f3362Z;

    /* renamed from: a0, reason: collision with root package name */
    public final Executor f3363a0;

    /* renamed from: b0, reason: collision with root package name */
    public final C1865l f3364b0;

    /* renamed from: c0, reason: collision with root package name */
    public final boolean f3365c0;

    /* renamed from: d0, reason: collision with root package name */
    public final long f3366d0;

    public C0193i(C0198n c0198n, Executor executor, C1865l c1865l, boolean z2, long j) {
        J3.c cVar;
        if (Build.VERSION.SDK_INT >= 30) {
            cVar = new J3.c(15, new F.d());
        } else {
            cVar = new J3.c(15, new I3.a(3));
        }
        this.f3355S = cVar;
        this.f3356T = new AtomicBoolean(false);
        this.f3357U = new AtomicReference(null);
        this.f3358V = new AtomicReference(null);
        this.f3359W = new AtomicReference(new J.a(2));
        this.f3360X = new AtomicBoolean(false);
        this.f3361Y = new C0102q0(Boolean.FALSE);
        this.f3362Z = c0198n;
        this.f3363a0 = executor;
        this.f3364b0 = c1865l;
        this.f3365c0 = z2;
        this.f3366d0 = j;
    }

    public final void a(Uri uri) {
        if (this.f3356T.get()) {
            c((v0.a) this.f3359W.getAndSet(null), uri);
        }
    }

    public final void c(v0.a aVar, Uri uri) {
        if (aVar != null) {
            ((F.e) this.f3355S.f2167T).close();
            aVar.accept(uri);
        } else {
            throw new AssertionError("Recording " + this + " has already been finalized");
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        a(Uri.EMPTY);
    }

    public final void d(Context context) {
        if (this.f3356T.getAndSet(true)) {
            throw new AssertionError("Recording " + this + " has already been initialized");
        }
        ((F.e) this.f3355S.f2167T).b("finalizeRecording");
        this.f3357U.set(new C0208y(this.f3362Z));
        if (this.f3365c0) {
            int i5 = Build.VERSION.SDK_INT;
            AtomicReference atomicReference = this.f3358V;
            if (i5 >= 31) {
                atomicReference.set(new z(this, context));
            } else {
                atomicReference.set(new A(this));
            }
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0193i)) {
            return false;
        }
        C0193i c0193i = (C0193i) obj;
        if (!this.f3362Z.equals(c0193i.f3362Z)) {
            return false;
        }
        Executor executor = c0193i.f3363a0;
        Executor executor2 = this.f3363a0;
        if (executor2 == null) {
            if (executor != null) {
                return false;
            }
        } else if (!executor2.equals(executor)) {
            return false;
        }
        C1865l c1865l = c0193i.f3364b0;
        C1865l c1865l2 = this.f3364b0;
        if (c1865l2 == null) {
            if (c1865l != null) {
                return false;
            }
        } else if (!c1865l2.equals(c1865l)) {
            return false;
        }
        return this.f3365c0 == c0193i.f3365c0 && this.f3366d0 == c0193i.f3366d0;
    }

    public final MediaMuxer f(int i5, M.p pVar) {
        if (!this.f3356T.get()) {
            throw new AssertionError("Recording " + this + " has not been initialized");
        }
        C0208y c0208y = (C0208y) this.f3357U.getAndSet(null);
        if (c0208y == null) {
            throw new AssertionError("One-time media muxer creation has already occurred for recording " + this);
        }
        try {
            return c0208y.a(i5, pVar);
        } catch (RuntimeException e6) {
            throw new IOException("Failed to create MediaMuxer by " + e6, e6);
        }
    }

    public final void finalize() {
        try {
            ((F.e) this.f3355S.f2167T).a();
            v0.a aVar = (v0.a) this.f3359W.getAndSet(null);
            if (aVar != null) {
                c(aVar, Uri.EMPTY);
            }
        } finally {
            super.finalize();
        }
    }

    public final int hashCode() {
        int hashCode = (this.f3362Z.f3388b.hashCode() ^ 1000003) * 1000003;
        Executor executor = this.f3363a0;
        int hashCode2 = (hashCode ^ (executor == null ? 0 : executor.hashCode())) * 1000003;
        C1865l c1865l = this.f3364b0;
        int hashCode3 = (hashCode2 ^ (c1865l != null ? c1865l.hashCode() : 0)) * 1000003;
        int i5 = this.f3365c0 ? 1231 : 1237;
        long j = this.f3366d0;
        return ((((hashCode3 ^ i5) * 1000003) ^ 1237) * 1000003) ^ ((int) (j ^ (j >>> 32)));
    }

    public final void i(Y y6) {
        int i5;
        String str;
        C0198n c0198n = y6.f3321a;
        C0198n c0198n2 = this.f3362Z;
        if (!Objects.equals(c0198n, c0198n2)) {
            throw new AssertionError("Attempted to update event listener with event from incorrect recording [Recording: " + c0198n + ", Expected: " + c0198n2 + "]");
        }
        String concat = "Sending VideoRecordEvent ".concat(y6.getClass().getSimpleName());
        boolean z2 = y6 instanceof T;
        if (z2 && (i5 = ((T) y6).f3320c) != 0) {
            StringBuilder sb = new StringBuilder();
            sb.append(concat);
            switch (i5) {
                case 0:
                    str = "ERROR_NONE";
                    break;
                case 1:
                    str = "ERROR_UNKNOWN";
                    break;
                case 2:
                    str = "ERROR_FILE_SIZE_LIMIT_REACHED";
                    break;
                case 3:
                    str = "ERROR_INSUFFICIENT_STORAGE";
                    break;
                case 4:
                    str = "ERROR_SOURCE_INACTIVE";
                    break;
                case 5:
                    str = "ERROR_INVALID_OUTPUT_OPTIONS";
                    break;
                case 6:
                    str = "ERROR_ENCODING_FAILED";
                    break;
                case 7:
                    str = "ERROR_RECORDER_ERROR";
                    break;
                case 8:
                    str = "ERROR_NO_VALID_DATA";
                    break;
                case 9:
                    str = "ERROR_DURATION_LIMIT_REACHED";
                    break;
                case 10:
                    str = "ERROR_RECORDING_GARBAGE_COLLECTED";
                    break;
                default:
                    str = AbstractC1781v.c(i5, "Unknown(", ")");
                    break;
            }
            sb.append(" [error: " + str + "]");
            concat = sb.toString();
        }
        B5.a.b("Recorder", concat);
        boolean z6 = y6 instanceof W;
        C0102q0 c0102q0 = this.f3361Y;
        if (z6 || (y6 instanceof V)) {
            c0102q0.e(Boolean.TRUE);
        } else if ((y6 instanceof U) || z2) {
            c0102q0.e(Boolean.FALSE);
        }
        Executor executor = this.f3363a0;
        if (executor == null || this.f3364b0 == null) {
            return;
        }
        try {
            executor.execute(new RunnableC0008c(28, this, y6));
        } catch (RejectedExecutionException e6) {
            B5.a.d("Recorder", "The callback executor is invalid.", e6);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RecordingRecord{getOutputOptions=");
        sb.append(this.f3362Z);
        sb.append(", getCallbackExecutor=");
        sb.append(this.f3363a0);
        sb.append(", getEventListener=");
        sb.append(this.f3364b0);
        sb.append(", hasAudioEnabled=");
        sb.append(this.f3365c0);
        sb.append(", isPersistent=false, getRecordingId=");
        return android.support.v4.media.session.a.o(sb, this.f3366d0, "}");
    }
}
