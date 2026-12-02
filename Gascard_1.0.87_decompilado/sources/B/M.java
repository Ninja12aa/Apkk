package B;

import H.C0070d0;
import H.C0072e0;
import H.C0075g;
import H.C0090n0;
import H.C0099s0;
import H.InterfaceC0088m0;
import H.V0;
import H.W0;
import H.Y0;
import android.hardware.camera2.CaptureRequest;
import java.util.UUID;
import t.C1688a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class M implements V0, F {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f158a;

    /* renamed from: b, reason: collision with root package name */
    public final C0090n0 f159b;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public M(int i6) {
        this(C0090n0.k(), 0);
        this.f158a = i6;
        switch (i6) {
            case 1:
                this(C0090n0.k(), 1);
                return;
            case 2:
            default:
                return;
            case 3:
                this.f159b = C0090n0.k();
                return;
        }
    }

    @Override // B.F
    public final InterfaceC0088m0 a() {
        switch (this.f158a) {
            case 0:
                return this.f159b;
            case 1:
                return this.f159b;
            case 2:
                return this.f159b;
            default:
                throw null;
        }
    }

    @Override // H.V0
    public W0 b() {
        switch (this.f158a) {
            case 0:
                return new C0070d0(C0099s0.c(this.f159b));
            case 1:
                return new C0072e0(C0099s0.c(this.f159b));
            default:
                return new T.f(C0099s0.c(this.f159b));
        }
    }

    public void c(CaptureRequest.Key key, Object obj, H.T t6) {
        this.f159b.q(C1688a.Y(key), t6, obj);
    }

    public M(C0090n0 c0090n0, int i6) {
        this.f158a = i6;
        switch (i6) {
            case 1:
                this.f159b = c0090n0;
                C0075g c0075g = L.l.f1742N;
                Class cls = (Class) c0090n0.h(c0075g, null);
                if (cls != null && !cls.equals(C0003b0.class)) {
                    throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
                }
                c0090n0.r(W0.f1240D, Y0.IMAGE_CAPTURE);
                c0090n0.r(c0075g, C0003b0.class);
                C0075g c0075g2 = L.l.f1741K;
                if (c0090n0.h(c0075g2, null) == null) {
                    c0090n0.r(c0075g2, C0003b0.class.getCanonicalName() + "-" + UUID.randomUUID());
                    return;
                }
                return;
            case 2:
                this.f159b = c0090n0;
                C0075g c0075g3 = L.l.f1742N;
                Class cls2 = (Class) c0090n0.h(c0075g3, null);
                if (cls2 != null && !cls2.equals(T.e.class)) {
                    throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls2);
                }
                c0090n0.r(W0.f1240D, Y0.STREAM_SHARING);
                c0090n0.r(c0075g3, T.e.class);
                C0075g c0075g4 = L.l.f1741K;
                if (c0090n0.h(c0075g4, null) == null) {
                    c0090n0.r(c0075g4, T.e.class.getCanonicalName() + "-" + UUID.randomUUID());
                    return;
                }
                return;
            default:
                this.f159b = c0090n0;
                C0075g c0075g5 = L.l.f1742N;
                Class cls3 = (Class) c0090n0.h(c0075g5, null);
                if (cls3 != null && !cls3.equals(P.class)) {
                    throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls3);
                }
                c0090n0.r(W0.f1240D, Y0.IMAGE_ANALYSIS);
                c0090n0.r(c0075g5, P.class);
                C0075g c0075g6 = L.l.f1741K;
                if (c0090n0.h(c0075g6, null) == null) {
                    c0090n0.r(c0075g6, P.class.getCanonicalName() + "-" + UUID.randomUUID());
                    return;
                }
                return;
        }
    }
}
