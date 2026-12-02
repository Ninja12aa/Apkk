package n0;

import android.view.WindowInsets;
import f0.C0929b;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class L extends K {

    /* renamed from: o, reason: collision with root package name */
    public C0929b f12054o;

    /* renamed from: p, reason: collision with root package name */
    public C0929b f12055p;

    /* renamed from: q, reason: collision with root package name */
    public C0929b f12056q;

    public L(T t6, WindowInsets windowInsets) {
        super(t6, windowInsets);
        this.f12054o = null;
        this.f12055p = null;
        this.f12056q = null;
    }

    @Override // n0.P
    public C0929b f() {
        if (this.f12055p == null) {
            this.f12055p = C0929b.b(this.f12047c.getMandatorySystemGestureInsets());
        }
        return this.f12055p;
    }

    @Override // n0.P
    public C0929b h() {
        if (this.f12054o == null) {
            this.f12054o = C0929b.b(this.f12047c.getSystemGestureInsets());
        }
        return this.f12054o;
    }

    @Override // n0.P
    public C0929b j() {
        if (this.f12056q == null) {
            this.f12056q = C0929b.b(this.f12047c.getTappableElementInsets());
        }
        return this.f12056q;
    }

    @Override // n0.AbstractC1453I, n0.P
    public T k(int i6, int i7, int i8, int i9) {
        return T.c(null, this.f12047c.inset(i6, i7, i8, i9));
    }

    @Override // n0.J, n0.P
    public void q(C0929b c0929b) {
    }
}
