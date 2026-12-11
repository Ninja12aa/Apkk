package B;

import D.InterfaceC0086i0;
import D.InterfaceC0088j0;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.ImageWriter;
import java.nio.ByteBuffer;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public abstract class T implements InterfaceC0086i0 {

    /* renamed from: S, reason: collision with root package name */
    public J f146S;

    /* renamed from: T, reason: collision with root package name */
    public volatile int f147T;

    /* renamed from: U, reason: collision with root package name */
    public volatile int f148U;

    /* renamed from: W, reason: collision with root package name */
    public volatile boolean f150W;

    /* renamed from: X, reason: collision with root package name */
    public volatile boolean f151X;

    /* renamed from: Y, reason: collision with root package name */
    public Executor f152Y;

    /* renamed from: Z, reason: collision with root package name */
    public u0 f153Z;

    /* renamed from: a0, reason: collision with root package name */
    public ImageWriter f154a0;

    /* renamed from: f0, reason: collision with root package name */
    public ByteBuffer f159f0;

    /* renamed from: g0, reason: collision with root package name */
    public ByteBuffer f160g0;

    /* renamed from: h0, reason: collision with root package name */
    public ByteBuffer f161h0;

    /* renamed from: i0, reason: collision with root package name */
    public ByteBuffer f162i0;

    /* renamed from: V, reason: collision with root package name */
    public volatile int f149V = 1;

    /* renamed from: b0, reason: collision with root package name */
    public Rect f155b0 = new Rect();

    /* renamed from: c0, reason: collision with root package name */
    public Rect f156c0 = new Rect();

    /* renamed from: d0, reason: collision with root package name */
    public Matrix f157d0 = new Matrix();

    /* renamed from: e0, reason: collision with root package name */
    public Matrix f158e0 = new Matrix();

    /* renamed from: j0, reason: collision with root package name */
    public final Object f163j0 = new Object();

    /* renamed from: k0, reason: collision with root package name */
    public boolean f164k0 = true;

    public abstract InterfaceC0021i0 a(InterfaceC0088j0 interfaceC0088j0);

    @Override // D.InterfaceC0086i0
    public final void b(InterfaceC0088j0 interfaceC0088j0) {
        try {
            InterfaceC0021i0 a3 = a(interfaceC0088j0);
            if (a3 != null) {
                f(a3);
            }
        } catch (IllegalStateException e6) {
            B5.a.d("ImageAnalysisAnalyzer", "Failed to acquire image.", e6);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.common.util.concurrent.ListenableFuture c(final B.InterfaceC0021i0 r17) {
        /*
            Method dump skipped, instructions count: 218
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: B.T.c(B.i0):com.google.common.util.concurrent.ListenableFuture");
    }

    public abstract void d();

    public final void e(InterfaceC0021i0 interfaceC0021i0) {
        if (this.f149V != 1) {
            if (this.f149V == 2 && this.f159f0 == null) {
                this.f159f0 = ByteBuffer.allocateDirect(interfaceC0021i0.getHeight() * interfaceC0021i0.getWidth() * 4);
                return;
            }
            return;
        }
        if (this.f160g0 == null) {
            this.f160g0 = ByteBuffer.allocateDirect(interfaceC0021i0.getHeight() * interfaceC0021i0.getWidth());
        }
        this.f160g0.position(0);
        if (this.f161h0 == null) {
            this.f161h0 = ByteBuffer.allocateDirect((interfaceC0021i0.getHeight() * interfaceC0021i0.getWidth()) / 4);
        }
        this.f161h0.position(0);
        if (this.f162i0 == null) {
            this.f162i0 = ByteBuffer.allocateDirect((interfaceC0021i0.getHeight() * interfaceC0021i0.getWidth()) / 4);
        }
        this.f162i0.position(0);
    }

    public abstract void f(InterfaceC0021i0 interfaceC0021i0);

    public final void g(int i5, int i6, int i7, int i8) {
        int i9 = this.f147T;
        Matrix matrix = new Matrix();
        if (i9 > 0) {
            RectF rectF = new RectF(0.0f, 0.0f, i5, i6);
            RectF rectF2 = F.s.f1472a;
            Matrix.ScaleToFit scaleToFit = Matrix.ScaleToFit.FILL;
            matrix.setRectToRect(rectF, rectF2, scaleToFit);
            matrix.postRotate(i9);
            RectF rectF3 = new RectF(0.0f, 0.0f, i7, i8);
            Matrix matrix2 = new Matrix();
            matrix2.setRectToRect(rectF2, rectF3, scaleToFit);
            matrix.postConcat(matrix2);
        }
        RectF rectF4 = new RectF(this.f155b0);
        matrix.mapRect(rectF4);
        Rect rect = new Rect();
        rectF4.round(rect);
        this.f156c0 = rect;
        this.f158e0.setConcat(this.f157d0, matrix);
    }

    public final void h(InterfaceC0021i0 interfaceC0021i0, int i5) {
        u0 u0Var = this.f153Z;
        if (u0Var == null) {
            return;
        }
        u0Var.a();
        int width = interfaceC0021i0.getWidth();
        int height = interfaceC0021i0.getHeight();
        int d4 = this.f153Z.d();
        int h6 = this.f153Z.h();
        boolean z2 = i5 == 90 || i5 == 270;
        int i6 = z2 ? height : width;
        if (!z2) {
            width = height;
        }
        this.f153Z = new u0(AbstractC0012e.a(i6, width, d4, h6));
        if (this.f149V == 1) {
            ImageWriter imageWriter = this.f154a0;
            if (imageWriter != null) {
                imageWriter.close();
            }
            this.f154a0 = ImageWriter.newInstance(this.f153Z.getSurface(), this.f153Z.h());
        }
    }
}
