package u;

import H.C0072e0;
import H.C0075g;
import H.C0099s0;
import H.W0;
import y.C1910c;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class c0 extends E {

    /* renamed from: b, reason: collision with root package name */
    public static final c0 f13226b = new Object();

    @Override // u.E
    public final void a(W0 w02, B.w0 w0Var) {
        super.a(w02, w0Var);
        if (w02 instanceof C0072e0) {
            C0072e0 c0072e0 = (C0072e0) w02;
            B.M m6 = new B.M(3);
            C0075g c0075g = C0072e0.f1298L;
            if (c0072e0.d(c0075g)) {
                C1910c.a(((Integer) c0072e0.b(c0075g)).intValue(), m6);
            }
            w0Var.c(new A.j(0, C0099s0.c(m6.f159b)));
            return;
        }
        throw new IllegalArgumentException("config is not ImageCaptureConfig");
    }
}
