package androidx.camera.core;

import android.graphics.Matrix;
import android.media.Image;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: androidx.camera.core.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AndroidImageProxy.java */
/* JADX INFO: loaded from: classes.dex */
public final class C1411a implements InterfaceC1414b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Image f13593a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0178a[] f13594b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C1420g f13595c;

    /* JADX INFO: renamed from: androidx.camera.core.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AndroidImageProxy.java */
    public static final class C0178a implements InterfaceC1414b0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Image.Plane f13596a;

        public C0178a(Image.Plane plane) {
            this.f13596a = plane;
        }

        @Override // androidx.camera.core.InterfaceC1414b0.a
        public final int a() {
            return this.f13596a.getRowStride();
        }

        @Override // androidx.camera.core.InterfaceC1414b0.a
        public final int b() {
            return this.f13596a.getPixelStride();
        }

        @Override // androidx.camera.core.InterfaceC1414b0.a
        public final ByteBuffer getBuffer() {
            return this.f13596a.getBuffer();
        }
    }

    public C1411a(Image image) {
        this.f13593a = image;
        Image.Plane[] planes = image.getPlanes();
        if (planes != null) {
            this.f13594b = new C0178a[planes.length];
            for (int i10 = 0; i10 < planes.length; i10++) {
                this.f13594b[i10] = new C0178a(planes[i10]);
            }
        } else {
            this.f13594b = new C0178a[0];
        }
        this.f13595c = new C1420g(O.q0.f5404b, image.getTimestamp(), 0, new Matrix(), 0);
    }

    @Override // androidx.camera.core.InterfaceC1414b0
    public final Image K0() {
        return this.f13593a;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.f13593a.close();
    }

    @Override // androidx.camera.core.InterfaceC1414b0
    public final int getFormat() {
        return this.f13593a.getFormat();
    }

    @Override // androidx.camera.core.InterfaceC1414b0
    public final int getHeight() {
        return this.f13593a.getHeight();
    }

    @Override // androidx.camera.core.InterfaceC1414b0
    public final int getWidth() {
        return this.f13593a.getWidth();
    }

    @Override // androidx.camera.core.InterfaceC1414b0
    public final W p0() {
        return this.f13595c;
    }

    @Override // androidx.camera.core.InterfaceC1414b0
    public final InterfaceC1414b0.a[] t() {
        return this.f13594b;
    }
}
