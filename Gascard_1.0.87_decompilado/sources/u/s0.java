package u;

import O2.M0;
import P2.AbstractC0504n;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class s0 {

    /* renamed from: a, reason: collision with root package name */
    public final C1752l f13378a;

    /* renamed from: b, reason: collision with root package name */
    public final androidx.lifecycle.D f13379b;

    /* renamed from: c, reason: collision with root package name */
    public final androidx.lifecycle.D f13380c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f13381d;

    /* renamed from: e, reason: collision with root package name */
    public final J.i f13382e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f13383f;

    /* renamed from: g, reason: collision with root package name */
    public final int f13384g;

    /* renamed from: h, reason: collision with root package name */
    public a0.i f13385h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f13386i;

    /* JADX WARN: Type inference failed for: r5v3, types: [androidx.lifecycle.D, androidx.lifecycle.B] */
    /* JADX WARN: Type inference failed for: r5v4, types: [androidx.lifecycle.D, androidx.lifecycle.B] */
    public s0(C1752l c1752l, v.i iVar, J.i iVar2) {
        int i6;
        this.f13378a = c1752l;
        this.f13382e = iVar2;
        boolean a6 = AbstractC0504n.a(new io.sentry.android.core.Z(24, iVar));
        this.f13381d = a6;
        boolean e5 = iVar.e();
        if (a6 && e5) {
            i6 = iVar.b();
        } else {
            i6 = 0;
        }
        this.f13384g = i6;
        this.f13379b = new androidx.lifecycle.B(0);
        this.f13380c = new androidx.lifecycle.B(Integer.valueOf(i6));
        c1752l.l(new InterfaceC1751k() { // from class: u.r0
            @Override // u.InterfaceC1751k
            public final boolean b(TotalCaptureResult totalCaptureResult) {
                boolean z3;
                s0 s0Var = s0.this;
                if (s0Var.f13385h != null) {
                    Integer num = (Integer) totalCaptureResult.getRequest().get(CaptureRequest.FLASH_MODE);
                    if (num != null && num.intValue() == 2) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3 == s0Var.f13386i) {
                        s0Var.f13385h.a(null);
                        s0Var.f13385h = null;
                        return false;
                    }
                    return false;
                }
                return false;
            }
        });
    }

    public final void a(int i6) {
        int i7 = 1;
        if (i6 != 1) {
            i7 = 0;
        }
        Integer valueOf = Integer.valueOf(i7);
        boolean b6 = M0.b();
        androidx.lifecycle.D d6 = this.f13379b;
        if (b6) {
            d6.l(valueOf);
        } else {
            d6.i(valueOf);
        }
    }
}
