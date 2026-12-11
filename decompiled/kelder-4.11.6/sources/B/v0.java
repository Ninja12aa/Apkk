package B;

import android.graphics.Rect;
import android.util.Size;

/* loaded from: classes.dex */
public final class v0 extends I {

    /* renamed from: V, reason: collision with root package name */
    public final Object f289V;

    /* renamed from: W, reason: collision with root package name */
    public final InterfaceC0017g0 f290W;

    /* renamed from: X, reason: collision with root package name */
    public Rect f291X;

    /* renamed from: Y, reason: collision with root package name */
    public final int f292Y;

    /* renamed from: Z, reason: collision with root package name */
    public final int f293Z;

    public v0(InterfaceC0021i0 interfaceC0021i0, Size size, InterfaceC0017g0 interfaceC0017g0) {
        super(interfaceC0021i0);
        this.f289V = new Object();
        if (size == null) {
            this.f292Y = this.f115T.getWidth();
            this.f293Z = this.f115T.getHeight();
        } else {
            this.f292Y = size.getWidth();
            this.f293Z = size.getHeight();
        }
        this.f290W = interfaceC0017g0;
    }

    public final Rect c() {
        synchronized (this.f289V) {
            try {
                if (this.f291X == null) {
                    return new Rect(0, 0, this.f292Y, this.f293Z);
                }
                return new Rect(this.f291X);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d(Rect rect) {
        if (rect != null) {
            Rect rect2 = new Rect(rect);
            if (!rect2.intersect(0, 0, this.f292Y, this.f293Z)) {
                rect2.setEmpty();
            }
            rect = rect2;
        }
        synchronized (this.f289V) {
            this.f291X = rect;
        }
    }

    @Override // B.I, B.InterfaceC0021i0
    public final InterfaceC0017g0 g() {
        return this.f290W;
    }

    @Override // B.I, B.InterfaceC0021i0
    public final int getHeight() {
        return this.f293Z;
    }

    @Override // B.I, B.InterfaceC0021i0
    public final int getWidth() {
        return this.f292Y;
    }
}
