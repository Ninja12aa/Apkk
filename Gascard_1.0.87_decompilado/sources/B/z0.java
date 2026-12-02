package B;

import android.util.Size;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class z0 extends I {

    /* renamed from: Q, reason: collision with root package name */
    public final Object f343Q;

    /* renamed from: X, reason: collision with root package name */
    public final InterfaceC0007d0 f344X;

    /* renamed from: Y, reason: collision with root package name */
    public final int f345Y;

    /* renamed from: Z, reason: collision with root package name */
    public final int f346Z;

    public z0(InterfaceC0019j0 interfaceC0019j0, Size size, InterfaceC0007d0 interfaceC0007d0) {
        super(interfaceC0019j0);
        this.f343Q = new Object();
        if (size == null) {
            this.f345Y = this.f139L.getWidth();
            this.f346Z = this.f139L.getHeight();
        } else {
            this.f345Y = size.getWidth();
            this.f346Z = size.getHeight();
        }
        this.f344X = interfaceC0007d0;
    }

    @Override // B.I, B.InterfaceC0019j0
    public final int getHeight() {
        return this.f346Z;
    }

    @Override // B.I, B.InterfaceC0019j0
    public final int getWidth() {
        return this.f345Y;
    }

    @Override // B.I, B.InterfaceC0019j0
    public final InterfaceC0007d0 k() {
        return this.f344X;
    }
}
