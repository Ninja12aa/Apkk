package B;

import D.InterfaceC0086i0;
import D.InterfaceC0088j0;
import android.view.Surface;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class u0 implements InterfaceC0088j0 {

    /* renamed from: V, reason: collision with root package name */
    public final InterfaceC0088j0 f282V;

    /* renamed from: W, reason: collision with root package name */
    public final Surface f283W;

    /* renamed from: X, reason: collision with root package name */
    public H f284X;

    /* renamed from: S, reason: collision with root package name */
    public final Object f279S = new Object();

    /* renamed from: T, reason: collision with root package name */
    public int f280T = 0;

    /* renamed from: U, reason: collision with root package name */
    public boolean f281U = false;

    /* renamed from: Y, reason: collision with root package name */
    public final V f285Y = new V(1, this);

    public u0(InterfaceC0088j0 interfaceC0088j0) {
        this.f282V = interfaceC0088j0;
        this.f283W = interfaceC0088j0.getSurface();
    }

    public final void a() {
        synchronized (this.f279S) {
            try {
                this.f281U = true;
                this.f282V.e();
                if (this.f280T == 0) {
                    close();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // D.InterfaceC0088j0
    public final InterfaceC0021i0 acquireLatestImage() {
        W w3;
        synchronized (this.f279S) {
            InterfaceC0021i0 acquireLatestImage = this.f282V.acquireLatestImage();
            if (acquireLatestImage != null) {
                this.f280T++;
                w3 = new W(acquireLatestImage);
                w3.a(this.f285Y);
            } else {
                w3 = null;
            }
        }
        return w3;
    }

    @Override // D.InterfaceC0088j0
    public final void close() {
        synchronized (this.f279S) {
            try {
                Surface surface = this.f283W;
                if (surface != null) {
                    surface.release();
                }
                this.f282V.close();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // D.InterfaceC0088j0
    public final int d() {
        int d4;
        synchronized (this.f279S) {
            d4 = this.f282V.d();
        }
        return d4;
    }

    @Override // D.InterfaceC0088j0
    public final void e() {
        synchronized (this.f279S) {
            this.f282V.e();
        }
    }

    @Override // D.InterfaceC0088j0
    public final int getHeight() {
        int height;
        synchronized (this.f279S) {
            height = this.f282V.getHeight();
        }
        return height;
    }

    @Override // D.InterfaceC0088j0
    public final Surface getSurface() {
        Surface surface;
        synchronized (this.f279S) {
            surface = this.f282V.getSurface();
        }
        return surface;
    }

    @Override // D.InterfaceC0088j0
    public final int getWidth() {
        int width;
        synchronized (this.f279S) {
            width = this.f282V.getWidth();
        }
        return width;
    }

    @Override // D.InterfaceC0088j0
    public final int h() {
        int h6;
        synchronized (this.f279S) {
            h6 = this.f282V.h();
        }
        return h6;
    }

    @Override // D.InterfaceC0088j0
    public final void i(InterfaceC0086i0 interfaceC0086i0, Executor executor) {
        synchronized (this.f279S) {
            this.f282V.i(new A.f(2, this, interfaceC0086i0), executor);
        }
    }

    @Override // D.InterfaceC0088j0
    public final InterfaceC0021i0 j() {
        W w3;
        synchronized (this.f279S) {
            InterfaceC0021i0 j = this.f282V.j();
            if (j != null) {
                this.f280T++;
                w3 = new W(j);
                w3.a(this.f285Y);
            } else {
                w3 = null;
            }
        }
        return w3;
    }
}
