package N;

import O.InterfaceC0963n;
import O.i0;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapRegionDecoder;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.DngCreator;
import android.os.Build;
import android.util.Size;
import androidx.camera.core.C1420g;
import androidx.camera.core.ImageProcessingUtil;
import androidx.camera.core.InterfaceC1412a0;
import androidx.camera.core.InterfaceC1414b0;
import androidx.camera.core.U;
import androidx.camera.core.V;
import androidx.camera.core.d0;
import androidx.camera.core.h0;
import androidx.camera.core.impl.utils.executor.SequentialExecutor;
import androidx.camera.core.internal.compat.quirk.IncorrectJpegMetadataQuirk;
import androidx.camera.core.internal.compat.quirk.LowMemoryQuirk;
import androidx.camera.core.internal.utils.ImageUtil;
import androidx.camera.core.r0;
import androidx.camera.core.t0;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: ProcessingNode.java */
/* JADX INFO: loaded from: classes.dex */
public class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f4716a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final W.k f4717b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CameraCharacteristics f4718c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public t f4719d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public C0901g f4720e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public F f4721f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public w f4722g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C0904j f4723h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public A f4724i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public z f4725j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public C f4726k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public B f4727l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public v f4728m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public C0905k f4729n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final i0 f4730o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f4731p;

    /* JADX INFO: compiled from: ProcessingNode.java */
    public static abstract class a {
        public abstract W.i<b> a();

        public abstract int b();

        public abstract List<Integer> c();

        public abstract W.i<b> d();
    }

    /* JADX INFO: compiled from: ProcessingNode.java */
    public static abstract class b {
        public abstract InterfaceC1414b0 a();

        public abstract I b();
    }

    public H(Executor executor, i0 i0Var, CameraCharacteristics cameraCharacteristics) {
        this(executor, cameraCharacteristics, null, i0Var);
    }

    public H(Executor executor, CameraCharacteristics cameraCharacteristics) {
        this(executor, cameraCharacteristics, null, T.b.f7904a);
    }

    public H(Executor executor, CameraCharacteristics cameraCharacteristics, W.k kVar) {
        this(executor, cameraCharacteristics, kVar, T.b.f7904a);
    }

    public H(Executor executor, CameraCharacteristics cameraCharacteristics, W.k kVar, i0 i0Var) {
        if (T.b.f7904a.b(LowMemoryQuirk.class) != null) {
            this.f4716a = new SequentialExecutor(executor);
        } else {
            this.f4716a = executor;
        }
        this.f4717b = kVar;
        this.f4718c = cameraCharacteristics;
        this.f4730o = i0Var;
        this.f4731p = i0Var.a(IncorrectJpegMetadataQuirk.class);
    }

    public final W.m<byte[]> a(W.m<byte[]> mVar, int i10) throws V {
        D0.f.g(null, ImageUtil.c(mVar.e()));
        this.f4725j.getClass();
        Rect rectB = mVar.b();
        byte[] bArrC = mVar.c();
        try {
            Bitmap bitmapDecodeRegion = BitmapRegionDecoder.newInstance(bArrC, 0, bArrC.length, false).decodeRegion(rectB, new BitmapFactory.Options());
            Q.f fVarD = mVar.d();
            Objects.requireNonNull(fVarD);
            Rect rect = new Rect(0, 0, bitmapDecodeRegion.getWidth(), bitmapDecodeRegion.getHeight());
            int iF = mVar.f();
            Matrix matrixG = mVar.g();
            RectF rectF = Q.r.f6100a;
            Matrix matrix = new Matrix(matrixG);
            matrix.postTranslate(-rectB.left, -rectB.top);
            W.b bVar = new W.b(bitmapDecodeRegion, fVarD, 42, new Size(bitmapDecodeRegion.getWidth(), bitmapDecodeRegion.getHeight()), rect, iF, matrix, mVar.a());
            C0905k c0905k = this.f4729n;
            if (c0905k != null) {
                W.j jVar = new W.j(new M(bVar), 1);
                W.k kVar = c0905k.f4801a;
                kVar.getClass();
                try {
                    InterfaceC1414b0 interfaceC1414b0A = ((InterfaceC1412a0.a) p111h0.b.a(new D.e(2, kVar, jVar)).f28629b.get()).a();
                    Objects.requireNonNull(interfaceC1414b0A);
                    InterfaceC1414b0.a[] aVarArrT = interfaceC1414b0A.t();
                    int width = interfaceC1414b0A.getWidth();
                    int height = interfaceC1414b0A.getHeight();
                    D0.f.a("Expect a single plane", aVarArrT.length == 1);
                    D0.f.a("Expect pixelStride=4", aVarArrT[0].b() == 4);
                    D0.f.a("Expect rowStride=width*4", aVarArrT[0].a() == 4 * width);
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                    aVarArrT[0].getBuffer().rewind();
                    ImageProcessingUtil.f(bitmapCreateBitmap, aVarArrT[0].getBuffer(), aVarArrT[0].a());
                    Q.f fVarD2 = bVar.d();
                    Objects.requireNonNull(fVarD2);
                    bVar = new W.b(bitmapCreateBitmap, fVarD2, 42, new Size(bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight()), bVar.b(), bVar.f(), bVar.g(), bVar.a());
                } catch (Exception e10) {
                    e = e10;
                    if (e.getCause() != null) {
                        e = e.getCause();
                    }
                    throw new V(0, "Failed to invoke ImageProcessor.", e);
                }
            }
            C0904j c0904j = this.f4723h;
            C0895a c0895a = new C0895a(bVar, i10);
            c0904j.getClass();
            W.m<Bitmap> mVarB = c0895a.b();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            mVarB.c().compress(Bitmap.CompressFormat.JPEG, c0895a.a(), byteArrayOutputStream);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            Q.f fVarD3 = mVarB.d();
            Objects.requireNonNull(fVarD3);
            return new W.b(byteArray, fVarD3, (Build.VERSION.SDK_INT < 34 || !C0904j.a.a(mVarB.c())) ? 256 : 4101, mVarB.h(), mVarB.b(), mVarB.f(), mVarB.g(), mVarB.a());
        } catch (IOException e11) {
            throw new V(1, "Failed to decode JPEG.", e11);
        }
    }

    public final InterfaceC1414b0 b(b bVar) {
        h0.a("ProcessingNode", "processInMemoryCapture: request ID = " + bVar.b().f4732a);
        I iB = bVar.b();
        W.m bVar2 = (W.m) this.f4721f.a(bVar);
        List<Integer> list = this.f4720e.f4796d;
        D0.f.b(!list.isEmpty());
        int iIntValue = list.get(0).intValue();
        if ((bVar2.e() == 35 || this.f4729n != null || this.f4731p) && iIntValue == 256) {
            W.m<byte[]> mVarA = (W.m) this.f4722g.a(new C0898d(bVar2, iB.f4738g));
            if (this.f4729n != null) {
                mVarA = a(mVarA, iB.f4738g);
            }
            this.f4727l.getClass();
            r0 r0Var = new r0(d0.a(mVarA.h().getWidth(), mVarA.h().getHeight(), 256, 2));
            InterfaceC1414b0 interfaceC1414b0B = ImageProcessingUtil.b(r0Var, mVarA.c());
            r0Var.a();
            Objects.requireNonNull(interfaceC1414b0B);
            Q.f fVarD = mVarA.d();
            Objects.requireNonNull(fVarD);
            Rect rectB = mVarA.b();
            int iF = mVarA.f();
            Matrix matrixG = mVarA.g();
            InterfaceC0963n interfaceC0963nA = mVarA.a();
            androidx.camera.core.J j10 = (androidx.camera.core.J) interfaceC1414b0B;
            Size size = new Size(j10.getWidth(), j10.getHeight());
            j10.getFormat();
            bVar2 = new W.b(interfaceC1414b0B, fVarD, j10.getFormat(), size, rectB, iF, matrixG, interfaceC0963nA);
        }
        this.f4726k.getClass();
        InterfaceC1414b0 interfaceC1414b0 = (InterfaceC1414b0) bVar2.c();
        t0 t0Var = new t0(interfaceC1414b0, bVar2.h(), new C1420g(interfaceC1414b0.p0().a(), interfaceC1414b0.p0().getTimestamp(), bVar2.f(), bVar2.g(), interfaceC1414b0.p0().d()));
        t0Var.b(bVar2.b());
        if (list.size() > 1) {
            iB.f4733b.n(t0Var.getFormat());
        }
        return t0Var;
    }

    public final U.i c(b bVar) {
        h0.a("ProcessingNode", "processOnDiskCapture: request ID = " + bVar.b().f4732a);
        List<Integer> list = this.f4720e.f4796d;
        D0.f.b(list.isEmpty() ^ true);
        Integer num = list.get(0);
        int iIntValue = num.intValue();
        D0.f.a("On-disk capture only support JPEG and JPEG/R and RAW output formats. Output format: " + num, ImageUtil.c(iIntValue) || iIntValue == 32);
        I iB = bVar.b();
        D0.f.a("OutputFileOptions cannot be empty", iB.f4734c != null);
        W.m<InterfaceC1414b0> mVar = (W.m) this.f4721f.a(bVar);
        int size = list.size();
        int i10 = iB.f4738g;
        U.h hVar = iB.f4734c;
        if (size <= 1) {
            if (iIntValue != 32) {
                Objects.requireNonNull(hVar);
                return d(mVar, hVar, i10);
            }
            Objects.requireNonNull(hVar);
            return e(mVar, hVar);
        }
        U.h hVar2 = iB.f4735d;
        D0.f.a("The number of OutputFileOptions for simultaneous capture should be at least two", (hVar == null || hVar2 == null) ? false : true);
        int iE = mVar.e();
        S s10 = iB.f4733b;
        if (iE != 32) {
            Objects.requireNonNull(hVar2);
            U.i iVarD = d(mVar, hVar2, i10);
            s10.n(256);
            return iVarD;
        }
        Objects.requireNonNull(hVar);
        U.i iVarE = e(mVar, hVar);
        s10.n(32);
        return iVarE;
    }

    public final U.i d(W.m<InterfaceC1414b0> mVar, U.h hVar, int i10) throws Throwable {
        W.m<byte[]> mVarA = (W.m) this.f4722g.a(new C0898d(mVar, i10));
        if (Q.r.c(mVarA.b(), mVarA.h()) || this.f4729n != null) {
            mVarA = a(mVarA, i10);
        }
        A a10 = this.f4724i;
        Objects.requireNonNull(hVar);
        C0899e c0899e = new C0899e(mVarA, hVar);
        a10.getClass();
        W.m<byte[]> mVarB = c0899e.b();
        U.h hVarA = c0899e.a();
        File fileE = u.e(hVarA);
        byte[] bArrC = mVarB.c();
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(fileE);
            try {
                fileOutputStream.write(bArrC, 0, new U.c().a(bArrC));
                fileOutputStream.close();
                Q.f fVarD = mVarB.d();
                Objects.requireNonNull(fVarD);
                int iF = mVarB.f();
                try {
                    Q.f fVarB = Q.f.b(fileE);
                    fVarD.a(fVarB);
                    if (fVarB.d() == 0 && iF != 0) {
                        fVarB.e(iF);
                    }
                    hVarA.f13567f.getClass();
                    fVarB.f();
                    return new U.i(u.f(fileE, hVarA), 256);
                } catch (IOException e10) {
                    throw new V(1, "Failed to update Exif data", e10);
                }
            } catch (Throwable th) {
                try {
                    fileOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException e11) {
            throw new V(1, "Failed to write to temp file", e11);
        }
    }

    public final U.i e(W.m<InterfaceC1414b0> mVar, U.h hVar) throws Exception {
        int i10 = 0;
        if (this.f4719d == null) {
            CameraCharacteristics cameraCharacteristics = this.f4718c;
            if (cameraCharacteristics == null) {
                throw new V(0, "CameraCharacteristics is null, DngCreator cannot be created", null);
            }
            if (mVar.a().m() == null) {
                throw new V(0, "CameraCaptureResult is null, DngCreator cannot be created", null);
            }
            CaptureResult captureResultM = mVar.a().m();
            Objects.requireNonNull(captureResultM);
            this.f4719d = new t(cameraCharacteristics, captureResultM);
        }
        t tVar = this.f4719d;
        InterfaceC1414b0 interfaceC1414b0C = mVar.c();
        int iF = mVar.f();
        Objects.requireNonNull(hVar);
        C0897c c0897c = new C0897c(interfaceC1414b0C, iF, hVar);
        tVar.getClass();
        U.h hVar2 = c0897c.f4786c;
        File fileE = u.e(hVar2);
        InterfaceC1414b0 interfaceC1414b0 = c0897c.f4784a;
        DngCreator dngCreator = tVar.f4827a;
        try {
            try {
                try {
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(fileE);
                        int i11 = c0897c.f4785b;
                        if (i11 == 0) {
                            i10 = 1;
                        } else if (i11 == 90) {
                            i10 = 6;
                        } else if (i11 == 180) {
                            i10 = 3;
                        } else if (i11 == 270) {
                            i10 = 8;
                        }
                        try {
                            dngCreator.setOrientation(i10);
                            dngCreator.writeImage(fileOutputStream, interfaceC1414b0.K0());
                            fileOutputStream.close();
                            interfaceC1414b0.close();
                            return new U.i(u.f(fileE, hVar2), 32);
                        } catch (Throwable th) {
                            try {
                                fileOutputStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    } catch (IOException e10) {
                        throw new V(1, "Failed to write to temp file", e10);
                    }
                } catch (IllegalStateException e11) {
                    throw new V(1, "Not enough metadata information has been set to write a well-formatted DNG file", e11);
                }
            } catch (IllegalArgumentException e12) {
                throw new V(1, "Image with an unsupported format was used", e12);
            }
        } catch (Throwable th3) {
            interfaceC1414b0.close();
            throw th3;
        }
    }
}
