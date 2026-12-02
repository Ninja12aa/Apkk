package B;

import android.view.Surface;
import m0.AbstractC1394c;
import m0.C1393b;
import m0.InterfaceC1392a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class D implements K.c {

    /* renamed from: Q, reason: collision with root package name */
    public static final D f99Q;

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f100H;

    /* renamed from: L, reason: collision with root package name */
    public final Object f101L;

    /* renamed from: M, reason: collision with root package name */
    public final Object f102M;

    static {
        Float valueOf = Float.valueOf(1.0f);
        Float valueOf2 = Float.valueOf(0.0f);
        f99Q = new D(new C1393b(valueOf2, valueOf2), 0, new C1393b(valueOf, valueOf));
    }

    public /* synthetic */ D(Object obj, int i6, Object obj2) {
        this.f100H = i6;
        this.f101L = obj;
        this.f102M = obj2;
    }

    @Override // K.c
    public void C(Throwable th) {
        switch (this.f100H) {
            case 1:
                if (th instanceof G0) {
                    AbstractC1394c.f(null, ((a0.m) this.f102M).cancel(false));
                    return;
                } else {
                    AbstractC1394c.f(null, ((a0.i) this.f101L).a(null));
                    return;
                }
            default:
                AbstractC1394c.f("Camera surface session should only fail with request cancellation. Instead failed due to:\n" + th, th instanceof G0);
                ((InterfaceC1392a) this.f101L).accept(new C0022l(1, (Surface) this.f102M));
                return;
        }
    }

    @Override // K.c, b3.f
    public void c(Object obj) {
        switch (this.f100H) {
            case 1:
                AbstractC1394c.f(null, ((a0.i) this.f101L).a(null));
                return;
            default:
                ((InterfaceC1392a) this.f101L).accept(new C0022l(0, (Surface) this.f102M));
                return;
        }
    }
}
