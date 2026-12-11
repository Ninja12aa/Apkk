package B;

import D.V0;
import android.graphics.Matrix;
import android.media.Image;

/* renamed from: B.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0004a implements InterfaceC0021i0 {

    /* renamed from: S, reason: collision with root package name */
    public final Image f178S;

    /* renamed from: T, reason: collision with root package name */
    public final J3.c[] f179T;

    /* renamed from: U, reason: collision with root package name */
    public final C0018h f180U;

    public C0004a(Image image) {
        this.f178S = image;
        Image.Plane[] planes = image.getPlanes();
        if (planes != null) {
            this.f179T = new J3.c[planes.length];
            for (int i5 = 0; i5 < planes.length; i5++) {
                this.f179T[i5] = new J3.c(3, planes[i5]);
            }
        } else {
            this.f179T = new J3.c[0];
        }
        this.f180U = new C0018h(V0.f1005b, image.getTimestamp(), 0, new Matrix());
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.f178S.close();
    }

    @Override // B.InterfaceC0021i0
    public final J3.c[] e() {
        return this.f179T;
    }

    @Override // B.InterfaceC0021i0
    public final InterfaceC0017g0 g() {
        return this.f180U;
    }

    @Override // B.InterfaceC0021i0
    public final int getHeight() {
        return this.f178S.getHeight();
    }

    @Override // B.InterfaceC0021i0
    public final int getWidth() {
        return this.f178S.getWidth();
    }

    @Override // B.InterfaceC0021i0
    public final Image l() {
        return this.f178S;
    }

    @Override // B.InterfaceC0021i0
    public final int v() {
        return this.f178S.getFormat();
    }
}
