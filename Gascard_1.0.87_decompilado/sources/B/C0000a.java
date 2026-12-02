package B;

import H.R0;
import android.graphics.Matrix;
import android.media.Image;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: B.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0000a implements InterfaceC0019j0 {

    /* renamed from: H, reason: collision with root package name */
    public final Image f216H;

    /* renamed from: L, reason: collision with root package name */
    public final A.j[] f217L;

    /* renamed from: M, reason: collision with root package name */
    public final C0014h f218M;

    public C0000a(Image image) {
        this.f216H = image;
        Image.Plane[] planes = image.getPlanes();
        if (planes != null) {
            this.f217L = new A.j[planes.length];
            for (int i6 = 0; i6 < planes.length; i6++) {
                this.f217L[i6] = new A.j(1, planes[i6]);
            }
        } else {
            this.f217L = new A.j[0];
        }
        this.f218M = new C0014h(R0.f1215b, image.getTimestamp(), 0, new Matrix(), 0);
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.f216H.close();
    }

    @Override // B.InterfaceC0019j0
    public final InterfaceC0017i0[] g() {
        return this.f217L;
    }

    @Override // B.InterfaceC0019j0
    public final int getFormat() {
        return this.f216H.getFormat();
    }

    @Override // B.InterfaceC0019j0
    public final int getHeight() {
        return this.f216H.getHeight();
    }

    @Override // B.InterfaceC0019j0
    public final int getWidth() {
        return this.f216H.getWidth();
    }

    @Override // B.InterfaceC0019j0
    public final InterfaceC0007d0 k() {
        return this.f218M;
    }

    @Override // B.InterfaceC0019j0
    public final Image w() {
        return this.f216H;
    }
}
