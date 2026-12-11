package D;

import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class S0 implements Runnable {

    /* renamed from: Z, reason: collision with root package name */
    public static final Object f978Z = new Object();

    /* renamed from: S, reason: collision with root package name */
    public final Executor f979S;

    /* renamed from: T, reason: collision with root package name */
    public final InterfaceC0105s0 f980T;

    /* renamed from: V, reason: collision with root package name */
    public final AtomicReference f982V;

    /* renamed from: U, reason: collision with root package name */
    public final AtomicBoolean f981U = new AtomicBoolean(true);

    /* renamed from: W, reason: collision with root package name */
    public Object f983W = f978Z;

    /* renamed from: X, reason: collision with root package name */
    public int f984X = -1;

    /* renamed from: Y, reason: collision with root package name */
    public boolean f985Y = false;

    public S0(AtomicReference atomicReference, Executor executor, InterfaceC0105s0 interfaceC0105s0) {
        this.f982V = atomicReference;
        this.f979S = executor;
        this.f980T = interfaceC0105s0;
    }

    public final void a(int i5) {
        synchronized (this) {
            try {
                if (this.f981U.get()) {
                    if (i5 <= this.f984X) {
                        return;
                    }
                    this.f984X = i5;
                    if (this.f985Y) {
                        return;
                    }
                    this.f985Y = true;
                    try {
                        this.f979S.execute(this);
                    } catch (Throwable unused) {
                        synchronized (this) {
                            this.f985Y = false;
                        }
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
                if (!this.f981U.get()) {
                    this.f985Y = false;
                    return;
                }
                Object obj = this.f982V.get();
                int i5 = this.f984X;
                while (true) {
                    if (!Objects.equals(this.f983W, obj)) {
                        this.f983W = obj;
                        if (obj instanceof C0089k) {
                            this.f980T.onError(((C0089k) obj).f1128a);
                        } else {
                            this.f980T.a(obj);
                        }
                    }
                    synchronized (this) {
                        try {
                            if (i5 == this.f984X || !this.f981U.get()) {
                                break;
                            }
                            obj = this.f982V.get();
                            i5 = this.f984X;
                        } finally {
                        }
                    }
                }
                this.f985Y = false;
            } finally {
            }
        }
    }
}
