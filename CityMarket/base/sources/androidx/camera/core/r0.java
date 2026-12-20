package androidx.camera.core;

import android.view.Surface;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: SafeCloseImageReaderProxy.java */
/* JADX INFO: loaded from: classes.dex */
public class r0 implements O.S {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final O.S f13943d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Surface f13944e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public J.a f13945f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f13940a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13941b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f13942c = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final q0 f13946g = new J.a() { // from class: androidx.camera.core.q0
        @Override // androidx.camera.core.J.a
        public final void a(J j10) {
            J.a aVar;
            r0 r0Var = this.f13935a;
            synchronized (r0Var.f13940a) {
                try {
                    int i10 = r0Var.f13941b - 1;
                    r0Var.f13941b = i10;
                    if (r0Var.f13942c && i10 == 0) {
                        r0Var.close();
                    }
                    aVar = r0Var.f13945f;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (aVar != null) {
                aVar.a(j10);
            }
        }
    };

    /* JADX WARN: Type inference failed for: r0v2, types: [androidx.camera.core.q0] */
    public r0(O.S s10) {
        this.f13943d = s10;
        this.f13944e = s10.getSurface();
    }

    public final void a() {
        synchronized (this.f13940a) {
            try {
                this.f13942c = true;
                this.f13943d.d();
                if (this.f13941b == 0) {
                    close();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // O.S
    public final InterfaceC1414b0 acquireLatestImage() {
        u0 u0Var;
        synchronized (this.f13940a) {
            InterfaceC1414b0 interfaceC1414b0AcquireLatestImage = this.f13943d.acquireLatestImage();
            if (interfaceC1414b0AcquireLatestImage != null) {
                this.f13941b++;
                u0Var = new u0(interfaceC1414b0AcquireLatestImage);
                u0Var.a(this.f13946g);
            } else {
                u0Var = null;
            }
        }
        return u0Var;
    }

    @Override // O.S
    public final int b() {
        int iB;
        synchronized (this.f13940a) {
            iB = this.f13943d.b();
        }
        return iB;
    }

    @Override // O.S
    public final int c() {
        int iC;
        synchronized (this.f13940a) {
            iC = this.f13943d.c();
        }
        return iC;
    }

    @Override // O.S
    public final void close() {
        synchronized (this.f13940a) {
            try {
                Surface surface = this.f13944e;
                if (surface != null) {
                    surface.release();
                }
                this.f13943d.close();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // O.S
    public final void d() {
        synchronized (this.f13940a) {
            this.f13943d.d();
        }
    }

    @Override // O.S
    public final void e(O.S.a aVar, Executor executor) {
        synchronized (this.f13940a) {
            this.f13943d.e(new Cc.a(2, this, aVar), executor);
        }
    }

    @Override // O.S
    public final InterfaceC1414b0 f() {
        u0 u0Var;
        synchronized (this.f13940a) {
            InterfaceC1414b0 interfaceC1414b0F = this.f13943d.f();
            if (interfaceC1414b0F != null) {
                this.f13941b++;
                u0Var = new u0(interfaceC1414b0F);
                u0Var.a(this.f13946g);
            } else {
                u0Var = null;
            }
        }
        return u0Var;
    }

    @Override // O.S
    public final int getHeight() {
        int height;
        synchronized (this.f13940a) {
            height = this.f13943d.getHeight();
        }
        return height;
    }

    @Override // O.S
    public final Surface getSurface() {
        Surface surface;
        synchronized (this.f13940a) {
            surface = this.f13943d.getSurface();
        }
        return surface;
    }

    @Override // O.S
    public final int getWidth() {
        int width;
        synchronized (this.f13940a) {
            width = this.f13943d.getWidth();
        }
        return width;
    }
}
