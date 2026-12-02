package androidx.biometric;

import android.os.CancellationSignal;
import android.util.Log;
import androidx.annotation.VisibleForTesting;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
class CancellationSignalProvider {

    /* renamed from: a, reason: collision with root package name */
    private final Injector f1714a = new a();

    /* renamed from: b, reason: collision with root package name */
    private CancellationSignal f1715b;

    /* renamed from: c, reason: collision with root package name */
    private androidx.core.os.CancellationSignal f1716c;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @VisibleForTesting
    /* loaded from: classes.dex */
    interface Injector {
        androidx.core.os.CancellationSignal a();

        CancellationSignal b();
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a implements Injector {
        a() {
        }

        @Override // androidx.biometric.CancellationSignalProvider.Injector
        public androidx.core.os.CancellationSignal a() {
            return new androidx.core.os.CancellationSignal();
        }

        @Override // androidx.biometric.CancellationSignalProvider.Injector
        public CancellationSignal b() {
            return b.b();
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private static class b {
        static void a(CancellationSignal cancellationSignal) {
            cancellationSignal.cancel();
        }

        static CancellationSignal b() {
            return new CancellationSignal();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a() {
        CancellationSignal cancellationSignal = this.f1715b;
        if (cancellationSignal != null) {
            try {
                b.a(cancellationSignal);
            } catch (NullPointerException e6) {
                Log.e("CancelSignalProvider", "Got NPE while canceling biometric authentication.", e6);
            }
            this.f1715b = null;
        }
        androidx.core.os.CancellationSignal cancellationSignal2 = this.f1716c;
        if (cancellationSignal2 != null) {
            try {
                cancellationSignal2.a();
            } catch (NullPointerException e7) {
                Log.e("CancelSignalProvider", "Got NPE while canceling fingerprint authentication.", e7);
            }
            this.f1716c = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CancellationSignal b() {
        if (this.f1715b == null) {
            this.f1715b = this.f1714a.b();
        }
        return this.f1715b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public androidx.core.os.CancellationSignal c() {
        if (this.f1716c == null) {
            this.f1716c = this.f1714a.a();
        }
        return this.f1716c;
    }
}
