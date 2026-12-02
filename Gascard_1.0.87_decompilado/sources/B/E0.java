package B;

import android.util.Size;
import android.view.Surface;
import d3.InterfaceFutureC0908a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class E0 extends H.Y {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f115o = 0;

    /* renamed from: p, reason: collision with root package name */
    public final Object f116p;

    public E0(Surface surface, Size size, int i6) {
        super(size, i6);
        this.f116p = surface;
    }

    @Override // H.Y
    public final InterfaceFutureC0908a f() {
        switch (this.f115o) {
            case 0:
                return ((H0) this.f116p).f130e;
            default:
                return K.i.c((Surface) this.f116p);
        }
    }

    public E0(Surface surface) {
        super(H.Y.f1252k, 0);
        this.f116p = surface;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E0(H0 h0, Size size) {
        super(size, 34);
        this.f116p = h0;
    }
}
