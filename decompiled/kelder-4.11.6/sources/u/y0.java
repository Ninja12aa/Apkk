package u;

import B.C0028p;
import X2.AbstractC0294o;
import Y2.X4;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import v.C1800i;

/* loaded from: classes.dex */
public final class y0 {

    /* renamed from: a, reason: collision with root package name */
    public final C1772l f12157a;

    /* renamed from: b, reason: collision with root package name */
    public final androidx.lifecycle.E f12158b = new androidx.lifecycle.E(0);

    /* renamed from: c, reason: collision with root package name */
    public final boolean f12159c;

    /* renamed from: d, reason: collision with root package name */
    public final G.k f12160d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f12161e;

    /* renamed from: f, reason: collision with root package name */
    public androidx.concurrent.futures.k f12162f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f12163g;

    public y0(C1772l c1772l, C1800i c1800i, G.k kVar) {
        this.f12157a = c1772l;
        this.f12160d = kVar;
        this.f12159c = X4.a(new k2.b(6, c1800i));
        c1772l.p(new InterfaceC1771k() { // from class: u.x0
            @Override // u.InterfaceC1771k
            public final boolean a(TotalCaptureResult totalCaptureResult) {
                y0 y0Var = y0.this;
                if (y0Var.f12162f != null) {
                    Integer num = (Integer) totalCaptureResult.getRequest().get(CaptureRequest.FLASH_MODE);
                    if ((num != null && num.intValue() == 2) == y0Var.f12163g) {
                        y0Var.f12162f.b(null);
                        y0Var.f12162f = null;
                    }
                }
                return false;
            }
        });
    }

    public static void b(androidx.lifecycle.E e6, Integer num) {
        if (AbstractC0294o.b()) {
            e6.setValue(num);
        } else {
            e6.postValue(num);
        }
    }

    public final void a(androidx.concurrent.futures.k kVar, boolean z2) {
        if (!this.f12159c) {
            if (kVar != null) {
                kVar.d(new IllegalStateException("No flash unit"));
                return;
            }
            return;
        }
        boolean z6 = this.f12161e;
        androidx.lifecycle.E e6 = this.f12158b;
        if (!z6) {
            b(e6, 0);
            if (kVar != null) {
                kVar.d(new C0028p("Camera is not active.", 0));
                return;
            }
            return;
        }
        this.f12163g = z2;
        this.f12157a.r(z2);
        b(e6, Integer.valueOf(z2 ? 1 : 0));
        androidx.concurrent.futures.k kVar2 = this.f12162f;
        if (kVar2 != null) {
            kVar2.d(new C0028p("There is a new enableTorch being set", 0));
        }
        this.f12162f = kVar;
    }
}
