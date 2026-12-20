package androidx.camera.core;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.ImageWriter;
import com.google.common.util.concurrent.ListenableFuture;
import java.nio.ByteBuffer;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: ImageAnalysisAbstractAnalyzer.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class O implements O.S.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public L.a f13515a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile int f13516b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile int f13517c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile boolean f13519e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile boolean f13520f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Executor f13521g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public r0 f13522h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ImageWriter f13523i;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ByteBuffer f13528n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ByteBuffer f13529o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ByteBuffer f13530p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ByteBuffer f13531q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ByteBuffer f13532r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ByteBuffer f13533s;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile int f13518d = 1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Rect f13524j = new Rect();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Rect f13525k = new Rect();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Matrix f13526l = new Matrix();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Matrix f13527m = new Matrix();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Object f13534t = new Object();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f13535u = true;

    public abstract InterfaceC1414b0 a(O.S s10);

    /* JADX WARN: Code duplicated, block: B:54:0x009d  */
    public final ListenableFuture<Void> b(final InterfaceC1414b0 interfaceC1414b0) {
        final Executor executor;
        final L.a aVar;
        boolean z10;
        r0 r0Var;
        ImageWriter imageWriter;
        ByteBuffer byteBuffer;
        ByteBuffer byteBuffer2;
        ByteBuffer byteBuffer3;
        ByteBuffer byteBuffer4;
        ByteBuffer byteBuffer5;
        ByteBuffer byteBuffer6;
        u0 u0VarJ;
        int i10 = this.f13519e ? this.f13516b : 0;
        synchronized (this.f13534t) {
            try {
                executor = this.f13521g;
                aVar = this.f13515a;
                z10 = this.f13519e && i10 != this.f13517c;
                if (z10) {
                    h(interfaceC1414b0, i10);
                }
                if (this.f13519e || this.f13518d == 3) {
                    e(interfaceC1414b0);
                }
                r0Var = this.f13522h;
                imageWriter = this.f13523i;
                byteBuffer = this.f13528n;
                byteBuffer2 = this.f13529o;
                byteBuffer3 = this.f13530p;
                byteBuffer4 = this.f13531q;
                byteBuffer5 = this.f13532r;
                byteBuffer6 = this.f13533s;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (aVar == null || executor == null || !this.f13535u) {
            A0.k kVar = new A0.k("No analyzer or executor currently set.");
            R.g.a aVar2 = R.g.f6424a;
            return new R.j.a(kVar);
        }
        if (r0Var != null) {
            if (this.f13518d == 2) {
                u0VarJ = ImageProcessingUtil.d(interfaceC1414b0, r0Var, byteBuffer, i10, this.f13520f);
            } else if (this.f13518d != 1) {
                u0VarJ = null;
            } else {
                if (this.f13520f) {
                    ImageProcessingUtil.a(interfaceC1414b0);
                }
                if (imageWriter == null || byteBuffer2 == null || byteBuffer3 == null || byteBuffer4 == null) {
                    u0VarJ = null;
                } else {
                    u0VarJ = ImageProcessingUtil.i(interfaceC1414b0, r0Var, imageWriter, byteBuffer2, byteBuffer3, byteBuffer4, i10);
                }
            }
        } else if (this.f13518d != 3) {
            u0VarJ = null;
        } else {
            if (this.f13520f) {
                ImageProcessingUtil.a(interfaceC1414b0);
            }
            if (byteBuffer2 == null || byteBuffer3 == null || byteBuffer4 == null || byteBuffer5 == null || byteBuffer6 == null) {
                u0VarJ = null;
            } else {
                u0VarJ = ImageProcessingUtil.j(interfaceC1414b0, byteBuffer2, byteBuffer3, byteBuffer4, byteBuffer5, byteBuffer6, i10);
            }
        }
        boolean z11 = u0VarJ == null;
        final InterfaceC1414b0 interfaceC1414b1 = z11 ? interfaceC1414b0 : u0VarJ;
        final Rect rect = new Rect();
        final Matrix matrix = new Matrix();
        synchronized (this.f13534t) {
            if (z10 && !z11) {
                try {
                    g(interfaceC1414b0.getWidth(), interfaceC1414b0.getHeight(), interfaceC1414b1.getWidth(), interfaceC1414b1.getHeight());
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            this.f13517c = i10;
            rect.set(this.f13525k);
            matrix.set(this.f13527m);
        }
        return p111h0.b.a(new h0.b.c() { // from class: androidx.camera.core.M
            @Override // h0.b.c
            public final Object f(final h0.b.a aVar3) {
                final O o10 = this.f13501a;
                final InterfaceC1414b0 interfaceC1414b2 = interfaceC1414b0;
                final Matrix matrix2 = matrix;
                final Rect rect2 = rect;
                final L.a aVar4 = aVar;
                final InterfaceC1414b0 interfaceC1414b3 = interfaceC1414b1;
                executor.execute(new Runnable() { // from class: androidx.camera.core.N
                    @Override // java.lang.Runnable
                    public final void run() {
                        O o11 = o10;
                        InterfaceC1414b0 interfaceC1414b4 = interfaceC1414b2;
                        Matrix matrix3 = matrix2;
                        InterfaceC1414b0 interfaceC1414b5 = interfaceC1414b3;
                        Rect rect3 = rect2;
                        L.a aVar5 = aVar4;
                        h0.b.a aVar6 = aVar3;
                        if (!o11.f13535u) {
                            aVar6.c(new A0.k("ImageAnalysis is detached"));
                            return;
                        }
                        t0 t0Var = new t0(interfaceC1414b5, new C1420g(interfaceC1414b4.p0().a(), interfaceC1414b4.p0().getTimestamp(), o11.f13519e ? 0 : o11.f13516b, matrix3, interfaceC1414b4.p0().d()));
                        if (!rect3.isEmpty()) {
                            t0Var.b(rect3);
                        }
                        aVar5.b(t0Var);
                        aVar6.a(null);
                    }
                });
                return "analyzeImage";
            }
        });
    }

    public abstract void c();

    @Override // O.S.a
    public final void d(O.S s10) {
        try {
            InterfaceC1414b0 interfaceC1414b0A = a(s10);
            if (interfaceC1414b0A != null) {
                f(interfaceC1414b0A);
            }
        } catch (IllegalStateException e10) {
            h0.c("ImageAnalysisAnalyzer", "Failed to acquire image.", e10);
        }
    }

    public final void e(InterfaceC1414b0 interfaceC1414b0) {
        if (this.f13518d != 1 && this.f13518d != 3) {
            if (this.f13518d == 2 && this.f13528n == null) {
                this.f13528n = ByteBuffer.allocateDirect(interfaceC1414b0.getHeight() * interfaceC1414b0.getWidth() * 4);
                return;
            }
            return;
        }
        if (this.f13529o == null) {
            this.f13529o = ByteBuffer.allocateDirect(interfaceC1414b0.getHeight() * interfaceC1414b0.getWidth());
        }
        this.f13529o.position(0);
        if (this.f13530p == null) {
            this.f13530p = ByteBuffer.allocateDirect((interfaceC1414b0.getHeight() * interfaceC1414b0.getWidth()) / 4);
        }
        this.f13530p.position(0);
        if (this.f13531q == null) {
            this.f13531q = ByteBuffer.allocateDirect((interfaceC1414b0.getHeight() * interfaceC1414b0.getWidth()) / 4);
        }
        this.f13531q.position(0);
        if (this.f13518d == 3) {
            if (this.f13532r == null) {
                this.f13532r = ByteBuffer.allocateDirect(interfaceC1414b0.getHeight() * interfaceC1414b0.getWidth());
            }
            this.f13532r.position(0);
            if (this.f13533s == null) {
                this.f13533s = ByteBuffer.allocateDirect((interfaceC1414b0.getHeight() * interfaceC1414b0.getWidth()) / 2);
            }
            this.f13533s.position(0);
        }
    }

    public abstract void f(InterfaceC1414b0 interfaceC1414b0);

    public final void g(int i10, int i11, int i12, int i13) {
        int i14 = this.f13516b;
        Matrix matrix = new Matrix();
        if (i14 > 0) {
            RectF rectF = new RectF(0.0f, 0.0f, i10, i11);
            RectF rectF2 = Q.r.f6100a;
            Matrix.ScaleToFit scaleToFit = Matrix.ScaleToFit.FILL;
            matrix.setRectToRect(rectF, rectF2, scaleToFit);
            matrix.postRotate(i14);
            RectF rectF3 = new RectF(0.0f, 0.0f, i12, i13);
            Matrix matrix2 = new Matrix();
            matrix2.setRectToRect(rectF2, rectF3, scaleToFit);
            matrix.postConcat(matrix2);
        }
        RectF rectF4 = new RectF(this.f13524j);
        matrix.mapRect(rectF4);
        Rect rect = new Rect();
        rectF4.round(rect);
        this.f13525k = rect;
        this.f13527m.setConcat(this.f13526l, matrix);
    }

    public final void h(InterfaceC1414b0 interfaceC1414b0, int i10) {
        r0 r0Var = this.f13522h;
        if (r0Var == null) {
            return;
        }
        r0Var.a();
        int width = interfaceC1414b0.getWidth();
        int height = interfaceC1414b0.getHeight();
        int iC = this.f13522h.c();
        int iB = this.f13522h.b();
        boolean z10 = i10 == 90 || i10 == 270;
        int i11 = z10 ? height : width;
        if (!z10) {
            width = height;
        }
        this.f13522h = new r0(d0.a(i11, width, iC, iB));
        if (this.f13518d == 1) {
            ImageWriter imageWriter = this.f13523i;
            if (imageWriter != null) {
                imageWriter.close();
            }
            this.f13523i = ImageWriter.newInstance(this.f13522h.getSurface(), this.f13522h.b());
        }
    }

    public final void i(Matrix matrix) {
        synchronized (this.f13534t) {
            this.f13526l = matrix;
            this.f13527m = new Matrix(this.f13526l);
        }
    }

    public final void j(Rect rect) {
        synchronized (this.f13534t) {
            this.f13524j = rect;
            this.f13525k = new Rect(this.f13524j);
        }
    }
}
