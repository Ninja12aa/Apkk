package W;

import android.graphics.Matrix;
import android.graphics.RectF;
import android.util.Log;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.h0;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.w0;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: SurfaceOutputImpl.java */
/* JADX INFO: loaded from: classes.dex */
public final class t implements w0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Surface f8700b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f8701c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Size f8702d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float[] f8703e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float[] f8704f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public D0.a<w0.b> f8705g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public androidx.camera.core.impl.utils.executor.c f8706h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final h0.b.d f8709k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public h0.b.a<Void> f8710l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f8699a = new Object();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f8707i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f8708j = false;

    public t(Surface surface, int i10, int i11, Size size, w0.a aVar, w0.a aVar2, Matrix matrix) {
        float[] fArr = new float[16];
        this.f8703e = fArr;
        float[] fArr2 = new float[16];
        this.f8704f = fArr2;
        this.f8700b = surface;
        this.f8701c = i11;
        this.f8702d = size;
        a(fArr, new float[16], aVar);
        a(fArr2, new float[16], aVar2);
        this.f8709k = p111h0.b.a(new B.q(this, 13));
    }

    public static void a(float[] fArr, float[] fArr2, w0.a aVar) {
        android.opengl.Matrix.setIdentityM(fArr, 0);
        if (aVar == null) {
            return;
        }
        Q.o.b(fArr);
        Q.o.a(aVar.e(), fArr);
        if (aVar.d()) {
            android.opengl.Matrix.translateM(fArr, 0, 1.0f, 0.0f, 0.0f);
            android.opengl.Matrix.scaleM(fArr, 0, -1.0f, 1.0f, 1.0f);
        }
        Size sizeH = Q.r.h(aVar.c(), aVar.e());
        Matrix matrixA = Q.r.a(Q.r.i(aVar.c()), Q.r.i(sizeH), aVar.e(), aVar.d());
        RectF rectF = new RectF(aVar.b());
        matrixA.mapRect(rectF);
        float width = rectF.left / sizeH.getWidth();
        float height = ((sizeH.getHeight() - rectF.height()) - rectF.top) / sizeH.getHeight();
        float fWidth = rectF.width() / sizeH.getWidth();
        float fHeight = rectF.height() / sizeH.getHeight();
        android.opengl.Matrix.translateM(fArr, 0, width, height, 0.0f);
        android.opengl.Matrix.scaleM(fArr, 0, fWidth, fHeight, 1.0f);
        CameraInternal cameraInternalA = aVar.a();
        android.opengl.Matrix.setIdentityM(fArr2, 0);
        Q.o.b(fArr2);
        if (cameraInternalA != null) {
            D0.f.g("Camera has no transform.", cameraInternalA.n());
            Q.o.a(cameraInternalA.a().d(), fArr2);
            if (cameraInternalA.c()) {
                android.opengl.Matrix.translateM(fArr2, 0, 1.0f, 0.0f, 0.0f);
                android.opengl.Matrix.scaleM(fArr2, 0, -1.0f, 1.0f, 1.0f);
            }
        }
        android.opengl.Matrix.invertM(fArr2, 0, fArr2, 0);
        android.opengl.Matrix.multiplyMM(fArr, 0, fArr2, 0, fArr, 0);
    }

    @Override // androidx.camera.core.w0
    public final void B(float[] fArr, float[] fArr2, boolean z10) {
        android.opengl.Matrix.multiplyMM(fArr, 0, fArr2, 0, z10 ? this.f8703e : this.f8704f, 0);
    }

    @Override // androidx.camera.core.w0
    public final void C(float[] fArr, float[] fArr2) {
        B(fArr, fArr2, true);
    }

    @Override // androidx.camera.core.w0
    public final Surface J(androidx.camera.core.impl.utils.executor.c cVar, D0.a aVar) {
        boolean z10;
        synchronized (this.f8699a) {
            this.f8706h = cVar;
            this.f8705g = aVar;
            z10 = this.f8707i;
        }
        if (z10) {
            b();
        }
        return this.f8700b;
    }

    public final void b() {
        androidx.camera.core.impl.utils.executor.c cVar;
        D0.a<w0.b> aVar;
        AtomicReference atomicReference = new AtomicReference();
        synchronized (this.f8699a) {
            try {
                if (this.f8706h == null || (aVar = this.f8705g) == null) {
                    this.f8707i = true;
                } else if (!this.f8708j) {
                    atomicReference.set(aVar);
                    cVar = this.f8706h;
                    this.f8707i = false;
                }
                cVar = null;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (cVar != null) {
            try {
                cVar.execute(new A3.f(14, this, atomicReference));
            } catch (RejectedExecutionException e10) {
                if (h0.e(3, "SurfaceOutputImpl")) {
                    Log.d("SurfaceOutputImpl", "Processor executor closed. Close request not posted.", e10);
                }
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (this.f8699a) {
            try {
                if (!this.f8708j) {
                    this.f8708j = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f8710l.a(null);
    }

    @Override // androidx.camera.core.w0
    public final Size g() {
        return this.f8702d;
    }

    @Override // androidx.camera.core.w0
    public final int getFormat() {
        return this.f8701c;
    }
}
