package H;

import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class I0 implements Runnable {

    /* renamed from: a0, reason: collision with root package name */
    public static final Object f1174a0 = new Object();

    /* renamed from: H, reason: collision with root package name */
    public final Executor f1175H;

    /* renamed from: L, reason: collision with root package name */
    public final A2.f f1176L;

    /* renamed from: Q, reason: collision with root package name */
    public final AtomicReference f1178Q;

    /* renamed from: M, reason: collision with root package name */
    public final AtomicBoolean f1177M = new AtomicBoolean(true);

    /* renamed from: X, reason: collision with root package name */
    public Object f1179X = f1174a0;

    /* renamed from: Y, reason: collision with root package name */
    public int f1180Y = -1;

    /* renamed from: Z, reason: collision with root package name */
    public boolean f1181Z = false;

    public I0(AtomicReference atomicReference, Executor executor, A2.f fVar) {
        this.f1178Q = atomicReference;
        this.f1175H = executor;
        this.f1176L = fVar;
    }

    public final void a(int i6) {
        synchronized (this) {
            try {
                if (!this.f1177M.get()) {
                    return;
                }
                if (i6 <= this.f1180Y) {
                    return;
                }
                this.f1180Y = i6;
                if (this.f1181Z) {
                    return;
                }
                this.f1181Z = true;
                try {
                    this.f1175H.execute(this);
                } catch (Throwable unused) {
                    synchronized (this) {
                        this.f1181Z = false;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this) {
            try {
                if (!this.f1177M.get()) {
                    this.f1181Z = false;
                    return;
                }
                Object obj = this.f1178Q.get();
                int i6 = this.f1180Y;
                while (true) {
                    if (!Objects.equals(this.f1179X, obj)) {
                        this.f1179X = obj;
                        if (obj instanceof AbstractC0083k) {
                            this.f1176L.onError(null);
                        } else {
                            this.f1176L.l(obj);
                        }
                    }
                    synchronized (this) {
                        try {
                            if (i6 == this.f1180Y || !this.f1177M.get()) {
                                break;
                            }
                            obj = this.f1178Q.get();
                            i6 = this.f1180Y;
                        } finally {
                        }
                    }
                }
                this.f1181Z = false;
            } finally {
            }
        }
    }
}
