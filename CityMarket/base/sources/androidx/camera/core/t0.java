package androidx.camera.core;

import android.graphics.Rect;
import android.util.Size;

/* JADX INFO: compiled from: SettableImageProxy.java */
/* JADX INFO: loaded from: classes.dex */
public final class t0 extends J {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f13961d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final W f13962e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f13963f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f13964g;

    public t0(InterfaceC1414b0 interfaceC1414b0, Size size, W w10) {
        super(interfaceC1414b0);
        this.f13961d = new Object();
        if (size == null) {
            this.f13963f = this.f13485b.getWidth();
            this.f13964g = this.f13485b.getHeight();
        } else {
            this.f13963f = size.getWidth();
            this.f13964g = size.getHeight();
        }
        this.f13962e = w10;
    }

    public t0(InterfaceC1414b0 interfaceC1414b0, W w10) {
        this(interfaceC1414b0, null, w10);
    }

    public final void b(Rect rect) {
        if (rect != null) {
            Rect rect2 = new Rect(rect);
            if (!rect2.intersect(0, 0, this.f13963f, this.f13964g)) {
                rect2.setEmpty();
            }
        }
        synchronized (this.f13961d) {
        }
    }

    @Override // androidx.camera.core.J, androidx.camera.core.InterfaceC1414b0
    public final int getHeight() {
        return this.f13964g;
    }

    @Override // androidx.camera.core.J, androidx.camera.core.InterfaceC1414b0
    public final int getWidth() {
        return this.f13963f;
    }

    @Override // androidx.camera.core.J, androidx.camera.core.InterfaceC1414b0
    public final W p0() {
        return this.f13962e;
    }
}
