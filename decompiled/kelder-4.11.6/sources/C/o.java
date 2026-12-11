package C;

import B.AbstractC0012e;
import B.C0007b0;
import B.C0009c0;
import B.C0011d0;
import B.C0015f0;
import B.C0018h;
import B.D;
import B.I;
import B.InterfaceC0021i0;
import B.u0;
import B.v0;
import D.InterfaceC0110v;
import X2.D2;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapRegionDecoder;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.location.Location;
import android.net.Uri;
import android.os.Build;
import android.util.Size;
import androidx.camera.core.ImageProcessingUtil;
import androidx.camera.core.internal.compat.quirk.IncorrectJpegMetadataQuirk;
import androidx.camera.core.internal.compat.quirk.LowMemoryQuirk;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public final Executor f439a;

    /* renamed from: b, reason: collision with root package name */
    public c f440b;

    /* renamed from: c, reason: collision with root package name */
    public I3.a f441c;

    /* renamed from: d, reason: collision with root package name */
    public J3.c f442d;

    /* renamed from: e, reason: collision with root package name */
    public E1.g f443e;

    /* renamed from: f, reason: collision with root package name */
    public L3.a f444f;

    /* renamed from: g, reason: collision with root package name */
    public K3.b f445g;

    /* renamed from: h, reason: collision with root package name */
    public E1.g f446h;

    /* renamed from: i, reason: collision with root package name */
    public W2.u f447i;
    public I3.a j;

    /* renamed from: k, reason: collision with root package name */
    public final D f448k;

    /* renamed from: l, reason: collision with root package name */
    public final boolean f449l;

    public o(Executor executor) {
        D d4 = J.b.f2134a;
        if (J.b.f2134a.c(LowMemoryQuirk.class) != null) {
            this.f439a = new G.k(executor);
        } else {
            this.f439a = executor;
        }
        this.f448k = d4;
        this.f449l = d4.b(IncorrectJpegMetadataQuirk.class);
    }

    public final InterfaceC0021i0 a(d dVar) {
        p pVar = dVar.f410a;
        M.b bVar = (M.b) this.f441c.d(dVar);
        if ((bVar.f2372c == 35 || this.f449l) && this.f440b.f409d == 256) {
            M.b bVar2 = (M.b) this.f442d.w(new b(bVar, pVar.f454e));
            this.f447i.getClass();
            Size size = bVar2.f2373d;
            u0 u0Var = new u0(AbstractC0012e.a(size.getWidth(), size.getHeight(), 256, 2));
            InterfaceC0021i0 b2 = ImageProcessingUtil.b(u0Var, (byte[]) bVar2.f2370a);
            u0Var.a();
            Objects.requireNonNull(b2);
            F.i iVar = bVar2.f2371b;
            Objects.requireNonNull(iVar);
            Matrix matrix = bVar2.f2376g;
            I i5 = (I) b2;
            Size size2 = new Size(i5.getWidth(), i5.getHeight());
            i5.v();
            bVar = new M.b(b2, iVar, i5.v(), size2, bVar2.f2374e, bVar2.f2375f, matrix, bVar2.f2377h);
        }
        this.f446h.getClass();
        InterfaceC0021i0 interfaceC0021i0 = (InterfaceC0021i0) bVar.f2370a;
        v0 v0Var = new v0(interfaceC0021i0, bVar.f2373d, new C0018h(interfaceC0021i0.g().b(), interfaceC0021i0.g().c(), bVar.f2375f, bVar.f2376g));
        v0Var.d(bVar.f2374e);
        return v0Var;
    }

    public final C0011d0 b(d dVar) {
        int i5;
        int i6;
        int i7 = this.f440b.f409d;
        v0.e.b(D2.c(i7), "On-disk capture only support JPEG and JPEG/R output formats. Output format: " + i7);
        p pVar = dVar.f410a;
        M.b bVar = (M.b) this.f442d.w(new b((M.b) this.f441c.d(dVar), pVar.f454e));
        if (F.s.b(bVar.f2374e, bVar.f2373d)) {
            int i8 = pVar.f454e;
            v0.e.g(D2.c(bVar.f2372c), null);
            this.f445g.getClass();
            byte[] bArr = (byte[]) bVar.f2370a;
            try {
                BitmapRegionDecoder newInstance = BitmapRegionDecoder.newInstance(bArr, 0, bArr.length, false);
                BitmapFactory.Options options = new BitmapFactory.Options();
                Bitmap decodeRegion = newInstance.decodeRegion(bVar.f2374e, options);
                F.i iVar = bVar.f2371b;
                Objects.requireNonNull(iVar);
                Rect rect = new Rect(0, 0, decodeRegion.getWidth(), decodeRegion.getHeight());
                Matrix matrix = bVar.f2376g;
                RectF rectF = F.s.f1472a;
                Matrix matrix2 = new Matrix(matrix);
                matrix2.postTranslate(-r8.left, -r8.top);
                Size size = new Size(decodeRegion.getWidth(), decodeRegion.getHeight());
                InterfaceC0110v interfaceC0110v = bVar.f2377h;
                if (interfaceC0110v == null) {
                    throw new NullPointerException("Null cameraCaptureResult");
                }
                this.f443e.getClass();
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                decodeRegion.compress(Bitmap.CompressFormat.JPEG, i8, byteArrayOutputStream);
                bVar = new M.b(byteArrayOutputStream.toByteArray(), iVar, (Build.VERSION.SDK_INT < 34 || !g.j(decodeRegion)) ? 256 : 4101, size, rect, bVar.f2375f, matrix2, interfaceC0110v);
            } catch (IOException e6) {
                throw new C0015f0("Failed to decode JPEG.", e6);
            }
        }
        L3.a aVar = this.f444f;
        C0009c0 c0009c0 = pVar.f451b;
        Objects.requireNonNull(c0009c0);
        aVar.getClass();
        File file = (File) c0009c0.f192T;
        try {
            String parent = file.getParent();
            StringBuilder sb = new StringBuilder("CameraX");
            sb.append(UUID.randomUUID().toString());
            String name = file.getName();
            int lastIndexOf = name.lastIndexOf(46);
            sb.append(lastIndexOf >= 0 ? name.substring(lastIndexOf) : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
            File file2 = new File(parent, sb.toString());
            byte[] bArr2 = (byte[]) bVar.f2370a;
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                try {
                    fileOutputStream.write(bArr2, 0, new J3.c(24).C(bArr2));
                    fileOutputStream.close();
                    F.i iVar2 = bVar.f2371b;
                    Objects.requireNonNull(iVar2);
                    try {
                        F.h hVar = F.i.f1432b;
                        K0.g gVar = new K0.g(file2.toString());
                        F.i iVar3 = new F.i(gVar);
                        iVar2.a(iVar3);
                        if (iVar3.b() == 0 && (i6 = bVar.f2375f) != 0) {
                            iVar3.c(i6);
                        }
                        C0007b0 c0007b0 = (C0007b0) c0009c0.f193U;
                        if (c0007b0.f186b) {
                            switch (gVar.e(0, "Orientation")) {
                                case 2:
                                    i5 = 1;
                                    break;
                                case 3:
                                    i5 = 4;
                                    break;
                                case 4:
                                    i5 = 3;
                                    break;
                                case 5:
                                    i5 = 6;
                                    break;
                                case 6:
                                    i5 = 5;
                                    break;
                                case 7:
                                    i5 = 8;
                                    break;
                                case 8:
                                    i5 = 7;
                                    break;
                                default:
                                    i5 = 2;
                                    break;
                            }
                            gVar.H("Orientation", String.valueOf(i5));
                        }
                        Location location = (Location) c0007b0.f187c;
                        if (location != null) {
                            gVar.I(location);
                        }
                        try {
                            iVar3.d();
                            try {
                                Uri k6 = L3.a.k(file2, file);
                                file2.delete();
                                C0011d0 c0011d0 = new C0011d0();
                                c0011d0.f197a = k6;
                                return c0011d0;
                            } catch (IOException unused) {
                                throw new C0015f0("Failed to write to OutputStream.", null);
                            }
                        } catch (Throwable th) {
                            file2.delete();
                            throw th;
                        }
                    } catch (IOException e7) {
                        throw new C0015f0("Failed to update Exif data", e7);
                    }
                } finally {
                }
            } catch (IOException e8) {
                throw new C0015f0("Failed to write to temp file", e8);
            }
        } catch (IOException e9) {
            throw new C0015f0("Failed to create temp file.", e9);
        }
    }
}
