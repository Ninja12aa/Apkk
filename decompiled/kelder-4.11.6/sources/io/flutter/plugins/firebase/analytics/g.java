package io.flutter.plugins.firebase.analytics;

import B.C0028p;
import R4.l;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import androidx.concurrent.futures.k;
import io.flutter.plugins.firebase.performance.FlutterFirebasePerformancePlugin;
import k3.C1498k;
import u.InterfaceC1771k;
import u.l0;
import u.y0;

/* loaded from: classes.dex */
public final /* synthetic */ class g implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f10076S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ boolean f10077T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ Object f10078U;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ Object f10079V;

    public /* synthetic */ g(int i5, Object obj, Object obj2, boolean z2) {
        this.f10076S = i5;
        this.f10078U = obj;
        this.f10077T = z2;
        this.f10079V = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v7, types: [u.k, u.k0] */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f10076S) {
            case 0:
                FlutterFirebaseAnalyticsPlugin.handleSetAnalyticsCollectionEnabled$lambda$5((FlutterFirebaseAnalyticsPlugin) this.f10078U, this.f10077T, (C1498k) this.f10079V);
                break;
            case 1:
                FlutterFirebasePerformancePlugin.setPerformanceCollectionEnabled$lambda$0(this.f10077T, (l) this.f10078U, (FlutterFirebasePerformancePlugin) this.f10079V);
                break;
            case 2:
                final l0 l0Var = (l0) this.f10078U;
                boolean z2 = this.f10077T;
                final k kVar = (k) this.f10079V;
                l0Var.f12026a.y(l0Var.f12044t);
                l0Var.f12043s = z2;
                if (!l0Var.f12029d) {
                    kVar.d(new C0028p("Camera is not active.", 0));
                    break;
                } else {
                    final long B6 = l0Var.f12026a.B();
                    ?? r12 = new InterfaceC1771k() { // from class: u.k0
                        @Override // u.InterfaceC1771k
                        public final boolean a(TotalCaptureResult totalCaptureResult) {
                            l0 l0Var2 = l0.this;
                            l0Var2.getClass();
                            boolean z6 = ((Integer) totalCaptureResult.get(CaptureResult.CONTROL_AE_MODE)).intValue() == 5;
                            B5.a.b("FocusMeteringControl", "enableExternalFlashAeMode: isAeModeExternalFlash = " + z6);
                            if (z6 != l0Var2.f12043s || !C1772l.x(totalCaptureResult, B6)) {
                                return false;
                            }
                            B5.a.b("FocusMeteringControl", "enableExternalFlashAeMode: session updated with isAeModeExternalFlash = " + z6);
                            kVar.b(null);
                            return true;
                        }
                    };
                    l0Var.f12044t = r12;
                    l0Var.f12026a.p(r12);
                    break;
                }
            default:
                ((y0) this.f10078U).a((k) this.f10079V, this.f10077T);
                break;
        }
    }

    public /* synthetic */ g(y0 y0Var, k kVar, boolean z2) {
        this.f10076S = 3;
        this.f10078U = y0Var;
        this.f10079V = kVar;
        this.f10077T = z2;
    }

    public /* synthetic */ g(boolean z2, l lVar, FlutterFirebasePerformancePlugin flutterFirebasePerformancePlugin) {
        this.f10076S = 1;
        this.f10077T = z2;
        this.f10078U = lVar;
        this.f10079V = flutterFirebasePerformancePlugin;
    }
}
