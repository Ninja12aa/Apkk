package androidx.biometric;

import android.os.CancellationSignal;
import android.util.Log;

/* loaded from: classes.dex */
class g {

    /* renamed from: a, reason: collision with root package name */
    private final c f2128a = new a();

    /* renamed from: b, reason: collision with root package name */
    private CancellationSignal f2129b;

    /* renamed from: c, reason: collision with root package name */
    private androidx.core.os.e f2130c;

    class a implements c {
        a() {
        }

        @Override // androidx.biometric.g.c
        public androidx.core.os.e a() {
            return new androidx.core.os.e();
        }

        @Override // androidx.biometric.g.c
        public CancellationSignal b() {
            return b.b();
        }
    }

    private static class b {
        static void a(CancellationSignal cancellationSignal) {
            cancellationSignal.cancel();
        }

        static CancellationSignal b() {
            return new CancellationSignal();
        }
    }

    interface c {
        androidx.core.os.e a();

        CancellationSignal b();
    }

    g() {
    }

    void a() {
        CancellationSignal cancellationSignal = this.f2129b;
        if (cancellationSignal != null) {
            try {
                b.a(cancellationSignal);
            } catch (NullPointerException e10) {
                Log.e("CancelSignalProvider", "Got NPE while canceling biometric authentication.", e10);
            }
            this.f2129b = null;
        }
        androidx.core.os.e eVar = this.f2130c;
        if (eVar != null) {
            try {
                eVar.a();
            } catch (NullPointerException e11) {
                Log.e("CancelSignalProvider", "Got NPE while canceling fingerprint authentication.", e11);
            }
            this.f2130c = null;
        }
    }

    CancellationSignal b() {
        if (this.f2129b == null) {
            this.f2129b = this.f2128a.b();
        }
        return this.f2129b;
    }

    androidx.core.os.e c() {
        if (this.f2130c == null) {
            this.f2130c = this.f2128a.a();
        }
        return this.f2130c;
    }
}
