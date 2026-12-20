package androidx.core.os;

import android.os.CancellationSignal;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    private boolean f2890a;

    /* renamed from: b, reason: collision with root package name */
    private b f2891b;

    /* renamed from: c, reason: collision with root package name */
    private Object f2892c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f2893d;

    static class a {
        static void a(Object obj) {
            ((CancellationSignal) obj).cancel();
        }

        static CancellationSignal b() {
            return new CancellationSignal();
        }
    }

    public interface b {
        void onCancel();
    }

    private void e() {
        while (this.f2893d) {
            try {
                wait();
            } catch (InterruptedException unused) {
            }
        }
    }

    public void a() {
        synchronized (this) {
            try {
                if (this.f2890a) {
                    return;
                }
                this.f2890a = true;
                this.f2893d = true;
                b bVar = this.f2891b;
                Object obj = this.f2892c;
                if (bVar != null) {
                    try {
                        bVar.onCancel();
                    } catch (Throwable th) {
                        synchronized (this) {
                            this.f2893d = false;
                            notifyAll();
                            throw th;
                        }
                    }
                }
                if (obj != null) {
                    a.a(obj);
                }
                synchronized (this) {
                    this.f2893d = false;
                    notifyAll();
                }
            } finally {
            }
        }
    }

    public Object b() {
        Object obj;
        synchronized (this) {
            try {
                if (this.f2892c == null) {
                    CancellationSignal b10 = a.b();
                    this.f2892c = b10;
                    if (this.f2890a) {
                        a.a(b10);
                    }
                }
                obj = this.f2892c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    public boolean c() {
        boolean z10;
        synchronized (this) {
            z10 = this.f2890a;
        }
        return z10;
    }

    public void d(b bVar) {
        synchronized (this) {
            try {
                e();
                if (this.f2891b == bVar) {
                    return;
                }
                this.f2891b = bVar;
                if (this.f2890a && bVar != null) {
                    bVar.onCancel();
                }
            } finally {
            }
        }
    }
}
