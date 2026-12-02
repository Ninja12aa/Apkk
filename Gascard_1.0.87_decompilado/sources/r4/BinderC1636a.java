package r4;

import B.AbstractC0025m0;
import F2.b;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Point;
import android.media.Image;
import android.os.Parcel;
import c3.C0776a;
import c3.C0777b;
import c3.C0778c;
import c3.C0779d;
import c3.C0780e;
import c3.f;
import c3.g;
import c3.h;
import c3.i;
import c3.j;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractBinderC0859t;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC0829d0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC0837h0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC0851o0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C0834g;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C0836h;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C0838i;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C0840j;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C0842k;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C0844l;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C0846m;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C0848n;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C0850o;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C0852p;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C0854q;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C0857s;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C0861u;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C0863v;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.D0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.E;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.F;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.G;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.H;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.I;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC0849n0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC0867x;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.T;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.r;
import com.google.android.libraries.barhopper.BarhopperV3;
import com.google.android.libraries.barhopper.MultiScaleDecodingOptions;
import com.google.android.libraries.barhopper.MultiScaleDetectionOptions;
import com.google.android.libraries.barhopper.RecognitionOptions;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import v2.v;
import w4.C1872b;
import x4.C1891a;
import x4.C1894d;
import x4.C1895e;
import x4.C1896f;
import x4.C1898h;
import x4.C1899i;
import x4.C1900j;
import x4.k;
import x4.m;
import x4.n;
import x4.o;
import x4.p;
import x4.q;
import x4.s;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: r4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class BinderC1636a extends AbstractBinderC0859t implements InterfaceC0867x {

    /* renamed from: h, reason: collision with root package name */
    public static final int[] f12579h = {5, 7, 7, 7, 5, 5};

    /* renamed from: i, reason: collision with root package name */
    public static final double[][] f12580i = {new double[]{0.075d, 1.0d}, new double[]{0.1d, 1.0d}, new double[]{0.125d, 1.0d}, new double[]{0.2d, 2.0d}, new double[]{0.2d, 0.5d}, new double[]{0.15d, 1.0d}, new double[]{0.2d, 1.0d}, new double[]{0.25d, 1.0d}, new double[]{0.35d, 2.0d}, new double[]{0.35d, 0.5d}, new double[]{0.35d, 3.0d}, new double[]{0.35d, 0.3333d}, new double[]{0.3d, 1.0d}, new double[]{0.4d, 1.0d}, new double[]{0.5d, 1.0d}, new double[]{0.5d, 2.0d}, new double[]{0.5d, 0.5d}, new double[]{0.5d, 3.0d}, new double[]{0.5d, 0.3333d}, new double[]{0.6d, 1.0d}, new double[]{0.8d, 1.0d}, new double[]{1.0d, 1.0d}, new double[]{0.65d, 2.0d}, new double[]{0.65d, 0.5d}, new double[]{0.65d, 3.0d}, new double[]{0.65d, 0.3333d}, new double[]{1.0d, 1.0d}, new double[]{0.8d, 2.0d}, new double[]{0.8d, 0.5d}, new double[]{0.8d, 3.0d}, new double[]{0.8d, 0.3333d}, new double[]{1.0d, 1.0d}, new double[]{0.95d, 2.0d}, new double[]{0.95d, 0.5d}, new double[]{0.95d, 3.0d}, new double[]{0.95d, 0.3333d}};

    /* renamed from: e, reason: collision with root package name */
    public final Context f12581e;

    /* renamed from: f, reason: collision with root package name */
    public final C0861u f12582f;

    /* renamed from: g, reason: collision with root package name */
    public BarhopperV3 f12583g;

    public BinderC1636a(Context context, C0861u c0861u) {
        super("com.google.mlkit.vision.barcode.aidls.IBarcodeScanner");
        this.f12581e = context;
        this.f12582f = c0861u;
    }

    public static C0836h k(m mVar, String str, String str2) {
        String str3 = null;
        if (mVar == null || str == null) {
            return null;
        }
        Matcher matcher = Pattern.compile(str2).matcher(str);
        int s6 = mVar.s();
        int q6 = mVar.q();
        int n6 = mVar.n();
        int o6 = mVar.o();
        int p6 = mVar.p();
        int r6 = mVar.r();
        boolean u6 = mVar.u();
        if (matcher.find()) {
            str3 = matcher.group(1);
        }
        return new C0836h(s6, q6, n6, o6, p6, r6, u6, str3);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractBinderC0859t
    public final boolean c(int i6, Parcel parcel, Parcel parcel2) {
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 3) {
                    if (i6 != 4) {
                        if (i6 != 5) {
                            return false;
                        }
                        E.b(parcel);
                        f();
                        parcel2.writeNoException();
                        return true;
                    }
                    F2.a r6 = b.r(parcel.readStrongBinder());
                    F f2 = (F) E.a(parcel, F.CREATOR);
                    C0863v c0863v = (C0863v) E.a(parcel, C0863v.CREATOR);
                    E.b(parcel);
                    RecognitionOptions recognitionOptions = new RecognitionOptions();
                    C0861u c0861u = this.f12582f;
                    recognitionOptions.setBarcodeFormats(c0861u.f6903H);
                    recognitionOptions.setOutputUnrecognizedBarcodes(c0861u.f6904L);
                    recognitionOptions.setEnableQrAlignmentGrid(true);
                    recognitionOptions.setEnableUseKeypointAsFinderPattern(true);
                    MultiScaleDecodingOptions multiScaleDecodingOptions = new MultiScaleDecodingOptions();
                    multiScaleDecodingOptions.setExtraScales(c0863v.f6907H.f6706H);
                    C c6 = c0863v.f6907H;
                    multiScaleDecodingOptions.setMinimumDetectedDimension(c6.f6707L);
                    multiScaleDecodingOptions.setSkipProcessingIfBarcodeFound(c6.f6708M);
                    recognitionOptions.setMultiScaleDecodingOptions(multiScaleDecodingOptions);
                    MultiScaleDetectionOptions multiScaleDetectionOptions = new MultiScaleDetectionOptions();
                    multiScaleDetectionOptions.setExtraScales(c6.f6706H);
                    recognitionOptions.setMultiScaleDetectionOptions(multiScaleDetectionOptions);
                    recognitionOptions.setQrEnableFourthCornerApproximation(c0863v.f6909M);
                    ArrayList o6 = o(r6, f2, recognitionOptions);
                    parcel2.writeNoException();
                    parcel2.writeTypedList(o6);
                    return true;
                }
                F2.a r7 = b.r(parcel.readStrongBinder());
                F f6 = (F) E.a(parcel, F.CREATOR);
                E.b(parcel);
                RecognitionOptions recognitionOptions2 = new RecognitionOptions();
                C0861u c0861u2 = this.f12582f;
                recognitionOptions2.setBarcodeFormats(c0861u2.f6903H);
                recognitionOptions2.setOutputUnrecognizedBarcodes(c0861u2.f6904L);
                recognitionOptions2.setEnableQrAlignmentGrid(true);
                recognitionOptions2.setEnableUseKeypointAsFinderPattern(true);
                ArrayList o7 = o(r7, f6, recognitionOptions2);
                parcel2.writeNoException();
                parcel2.writeTypedList(o7);
                return true;
            }
            BarhopperV3 barhopperV3 = this.f12583g;
            if (barhopperV3 != null) {
                barhopperV3.close();
                this.f12583g = null;
            }
            parcel2.writeNoException();
            return true;
        }
        f();
        parcel2.writeNoException();
        return true;
    }

    public final void f() {
        Context context = this.f12581e;
        if (this.f12583g == null) {
            this.f12583g = new BarhopperV3();
            h n6 = i.n();
            f n7 = g.n();
            int i6 = 16;
            int i7 = 0;
            for (int i8 = 0; i8 < 6; i8++) {
                C0779d n8 = C0780e.n();
                n8.e();
                C0780e.r((C0780e) n8.f6821L, i6);
                n8.e();
                C0780e.o((C0780e) n8.f6821L, i6);
                for (int i9 = 0; i9 < f12579h[i8]; i9++) {
                    double[] dArr = f12580i[i7];
                    double d6 = dArr[0] * 320.0d;
                    float sqrt = (float) Math.sqrt(dArr[1]);
                    float f2 = (float) d6;
                    n8.e();
                    C0780e.p((C0780e) n8.f6821L, f2 / sqrt);
                    n8.e();
                    C0780e.q((C0780e) n8.f6821L, f2 * sqrt);
                    i7++;
                }
                i6 += i6;
                n7.e();
                g.o((g) n7.f6821L, (C0780e) n8.b());
            }
            n6.e();
            i.o((i) n6.f6821L, (g) n7.b());
            try {
                InputStream open = context.getAssets().open("mlkit_barcode_models/barcode_ssd_mobilenet_v1_dmp25_quant.tflite");
                try {
                    InputStream open2 = context.getAssets().open("mlkit_barcode_models/oned_auto_regressor_mobile.tflite");
                    try {
                        InputStream open3 = context.getAssets().open("mlkit_barcode_models/oned_feature_extractor_mobile.tflite");
                        try {
                            BarhopperV3 barhopperV3 = this.f12583g;
                            v.g(barhopperV3);
                            j n9 = C0776a.n();
                            T w6 = T.w(open);
                            n6.e();
                            i.p((i) n6.f6821L, w6);
                            n9.e();
                            C0776a.o((C0776a) n9.f6821L, (i) n6.b());
                            C0777b n10 = C0778c.n();
                            T w7 = T.w(open2);
                            n10.e();
                            C0778c.p((C0778c) n10.f6821L, w7);
                            T w8 = T.w(open3);
                            n10.e();
                            C0778c.o((C0778c) n10.f6821L, w8);
                            n9.e();
                            C0776a.p((C0776a) n9.f6821L, (C0778c) n10.b());
                            barhopperV3.create((C0776a) n9.b());
                            if (open3 != null) {
                                open3.close();
                            }
                            if (open2 != null) {
                                open2.close();
                            }
                            if (open != null) {
                                open.close();
                            }
                        } finally {
                        }
                    } finally {
                    }
                } finally {
                }
            } catch (IOException e5) {
                throw new IllegalStateException("Failed to open Barcode models", e5);
            }
        }
    }

    public final C1891a n(ByteBuffer byteBuffer, F f2, RecognitionOptions recognitionOptions) {
        BarhopperV3 barhopperV3 = this.f12583g;
        v.g(barhopperV3);
        v.g(byteBuffer);
        if (byteBuffer.isDirect()) {
            return barhopperV3.recognize(f2.f6718L, f2.f6719M, byteBuffer, recognitionOptions);
        }
        if (byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0) {
            return barhopperV3.recognize(f2.f6718L, f2.f6719M, byteBuffer.array(), recognitionOptions);
        }
        byte[] bArr = new byte[byteBuffer.remaining()];
        byteBuffer.get(bArr);
        return barhopperV3.recognize(f2.f6718L, f2.f6719M, bArr, recognitionOptions);
    }

    public final ArrayList o(F2.a aVar, F f2, RecognitionOptions recognitionOptions) {
        C1891a recognize;
        Matrix matrix;
        int i6;
        int i7;
        C0844l c0844l;
        C0850o c0850o;
        C0852p c0852p;
        r rVar;
        C0854q c0854q;
        C0846m c0846m;
        C0838i c0838i;
        C0840j c0840j;
        C0842k c0842k;
        int i8;
        int i9;
        String str;
        int i10;
        byte[] bArr;
        Point[] pointArr;
        int i11;
        C0848n c0848n;
        C0850o[] c0850oArr;
        C0844l[] c0844lArr;
        C0834g[] c0834gArr;
        String str2;
        String str3;
        int i12 = f2.f6717H;
        int i13 = f2.f6720Q;
        int i14 = 0;
        int i15 = -1;
        if (i12 != -1) {
            if (i12 != 17) {
                if (i12 != 35) {
                    if (i12 != 842094169) {
                        throw new IllegalArgumentException(AbstractC0025m0.i(f2.f6717H, "Unsupported image format: "));
                    }
                } else {
                    Image image = (Image) b.s(aVar);
                    v.g(image);
                    recognize = n(image.getPlanes()[0].getBuffer(), f2, recognitionOptions);
                }
            }
            recognize = n((ByteBuffer) b.s(aVar), f2, recognitionOptions);
        } else {
            BarhopperV3 barhopperV3 = this.f12583g;
            v.g(barhopperV3);
            recognize = barhopperV3.recognize((Bitmap) b.s(aVar), recognitionOptions);
        }
        ArrayList arrayList = new ArrayList();
        C1872b c1872b = C1872b.f13988b;
        int i16 = f2.f6718L;
        int i17 = f2.f6719M;
        c1872b.getClass();
        AbstractC0837h0 abstractC0837h0 = null;
        if (i13 == 0) {
            matrix = null;
        } else {
            matrix = new Matrix();
            matrix.postTranslate((-i16) / 2.0f, (-i17) / 2.0f);
            matrix.postRotate(i13 * 90);
            int i18 = i13 % 2;
            if (i18 != 0) {
                i6 = i17;
            } else {
                i6 = i16;
            }
            if (i18 == 0) {
                i16 = i17;
            }
            matrix.postTranslate(i6 / 2.0f, i16 / 2.0f);
        }
        for (k kVar : recognize.o()) {
            int i19 = 5;
            if (kVar.o() > 0 && matrix != null) {
                float[] fArr = new float[8];
                InterfaceC0849n0 A6 = kVar.A();
                int o6 = kVar.o();
                int i20 = i14;
                while (i20 < o6) {
                    int i21 = i20 + i20;
                    fArr[i21] = ((C1895e) A6.get(i20)).n();
                    fArr[i21 + 1] = ((C1895e) A6.get(i20)).o();
                    i20++;
                    i15 = i15;
                }
                i7 = i15;
                matrix.mapPoints(fArr);
                int i22 = i14;
                while (i22 < o6) {
                    AbstractC0829d0 abstractC0829d0 = (AbstractC0829d0) kVar.m(i19, abstractC0837h0);
                    if (!abstractC0829d0.f6820H.equals(kVar)) {
                        if (!abstractC0829d0.f6821L.k()) {
                            abstractC0829d0.f();
                        }
                        AbstractC0837h0 abstractC0837h02 = abstractC0829d0.f6821L;
                        D0.f6711c.a(abstractC0837h02.getClass()).e(abstractC0837h02, kVar);
                    }
                    C1900j c1900j = (C1900j) abstractC0829d0;
                    int i23 = i22 + i22;
                    C1894d p6 = C1895e.p();
                    int i24 = (int) fArr[i23];
                    p6.e();
                    C1895e.q((C1895e) p6.f6821L, i24);
                    int i25 = (int) fArr[i23 + 1];
                    p6.e();
                    C1895e.r((C1895e) p6.f6821L, i25);
                    C1895e c1895e = (C1895e) p6.b();
                    c1900j.e();
                    k.B((k) c1900j.f6821L, (i22 + i13) % o6, c1895e);
                    kVar = (k) c1900j.b();
                    i22++;
                    abstractC0837h0 = null;
                    i19 = 5;
                }
            } else {
                i7 = i15;
            }
            if (kVar.F()) {
                q t6 = kVar.t();
                c0844l = new C0844l(t6.r() - 1, t6.o(), t6.q(), t6.p());
            } else {
                c0844l = null;
            }
            if (kVar.H()) {
                c0850o = new C0850o(r6.p() - 1, kVar.p().o());
            } else {
                c0850o = null;
            }
            if (kVar.I()) {
                C1896f v6 = kVar.v();
                c0852p = new C0852p(v6.o(), v6.p());
            } else {
                c0852p = null;
            }
            if (kVar.K()) {
                C1899i x6 = kVar.x();
                rVar = new r(x6.p(), x6.q() - 1, x6.o());
            } else {
                rVar = null;
            }
            if (kVar.J()) {
                C1898h w6 = kVar.w();
                c0854q = new C0854q(w6.o(), w6.p());
            } else {
                c0854q = null;
            }
            if (kVar.G()) {
                s u6 = kVar.u();
                c0846m = new C0846m(u6.n(), u6.o());
            } else {
                c0846m = null;
            }
            String str4 = "";
            if (kVar.C()) {
                n q6 = kVar.q();
                String u7 = q6.u();
                String q7 = q6.q();
                String r6 = q6.r();
                String s6 = q6.s();
                String t7 = q6.t();
                m o7 = q6.o();
                if (kVar.y().r()) {
                    T y2 = kVar.y();
                    y2.getClass();
                    Charset charset = AbstractC0851o0.f6879a;
                    if (y2.g() == 0) {
                        str2 = "";
                    } else {
                        str2 = y2.n(charset);
                    }
                } else {
                    str2 = null;
                }
                C0836h k6 = k(o7, str2, "DTSTART:([0-9TZ]*)");
                m n6 = q6.n();
                if (kVar.y().r()) {
                    T y6 = kVar.y();
                    y6.getClass();
                    Charset charset2 = AbstractC0851o0.f6879a;
                    if (y6.g() == 0) {
                        str3 = "";
                    } else {
                        str3 = y6.n(charset2);
                    }
                } else {
                    str3 = null;
                }
                c0838i = new C0838i(u7, q7, r6, s6, t7, k6, k(n6, str3, "DTEND:([0-9TZ]*)"));
            } else {
                c0838i = null;
            }
            if (kVar.D()) {
                o r7 = kVar.r();
                H n7 = r7.n();
                if (n7 != null) {
                    c0848n = new C0848n(n7.p(), n7.t(), n7.s(), n7.o(), n7.r(), n7.q(), n7.u());
                } else {
                    c0848n = null;
                }
                String p7 = r7.p();
                String q8 = r7.q();
                InterfaceC0849n0 t8 = r7.t();
                if (t8.isEmpty()) {
                    c0850oArr = null;
                } else {
                    C0850o[] c0850oArr2 = new C0850o[t8.size()];
                    for (int i26 = i14; i26 < t8.size(); i26++) {
                        c0850oArr2[i26] = new C0850o(((I) t8.get(i26)).p() - 1, ((I) t8.get(i26)).o());
                    }
                    c0850oArr = c0850oArr2;
                }
                InterfaceC0849n0 s7 = r7.s();
                if (s7.isEmpty()) {
                    c0844lArr = null;
                } else {
                    C0844l[] c0844lArr2 = new C0844l[s7.size()];
                    for (int i27 = i14; i27 < s7.size(); i27++) {
                        c0844lArr2[i27] = new C0844l(((q) s7.get(i27)).r() - 1, ((q) s7.get(i27)).o(), ((q) s7.get(i27)).q(), ((q) s7.get(i27)).p());
                    }
                    c0844lArr = c0844lArr2;
                }
                String[] strArr = (String[]) r7.u().toArray(new String[0]);
                InterfaceC0849n0 r8 = r7.r();
                if (r8.isEmpty()) {
                    c0834gArr = null;
                } else {
                    C0834g[] c0834gArr2 = new C0834g[r8.size()];
                    for (int i28 = 0; i28 < r8.size(); i28++) {
                        c0834gArr2[i28] = new C0834g(((G) r8.get(i28)).o() - 1, (String[]) ((G) r8.get(i28)).n().toArray(new String[0]));
                    }
                    c0834gArr = c0834gArr2;
                }
                c0840j = new C0840j(c0848n, p7, q8, c0850oArr, c0844lArr, strArr, c0834gArr);
            } else {
                c0840j = null;
            }
            if (kVar.E()) {
                p s8 = kVar.s();
                c0842k = new C0842k(s8.t(), s8.v(), s8.B(), s8.z(), s8.w(), s8.q(), s8.o(), s8.p(), s8.r(), s8.A(), s8.x(), s8.u(), s8.s(), s8.y());
            } else {
                c0842k = null;
            }
            int i29 = 2;
            switch (kVar.L() - 1) {
                case 0:
                    i8 = 0;
                    break;
                case 1:
                    i8 = 1;
                    break;
                case 2:
                    i8 = 2;
                    break;
                case 3:
                    i8 = 4;
                    break;
                case 4:
                    i8 = 8;
                    break;
                case 5:
                    i9 = 16;
                    break;
                case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                    i9 = 32;
                    break;
                case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                    i9 = 64;
                    break;
                case 8:
                    i9 = RecognitionOptions.ITF;
                    break;
                case 9:
                    i9 = RecognitionOptions.QR_CODE;
                    break;
                case 10:
                    i9 = RecognitionOptions.UPC_A;
                    break;
                case 11:
                    i9 = RecognitionOptions.UPC_E;
                    break;
                case 12:
                    i9 = RecognitionOptions.PDF417;
                    break;
                case 13:
                    i9 = RecognitionOptions.AZTEC;
                    break;
                default:
                    i8 = i7;
                    break;
            }
            i8 = i9;
            String z3 = kVar.z();
            if (kVar.y().r()) {
                T y7 = kVar.y();
                y7.getClass();
                Charset charset3 = AbstractC0851o0.f6879a;
                if (y7.g() != 0) {
                    str4 = y7.n(charset3);
                }
                str = str4;
            } else {
                str = null;
            }
            T y8 = kVar.y();
            int g6 = y8.g();
            if (g6 == 0) {
                bArr = AbstractC0851o0.f6880b;
                i10 = 0;
            } else {
                byte[] bArr2 = new byte[g6];
                i10 = 0;
                y8.h(0, 0, g6, bArr2);
                bArr = bArr2;
            }
            InterfaceC0849n0 A7 = kVar.A();
            if (A7.isEmpty()) {
                pointArr = null;
            } else {
                Point[] pointArr2 = new Point[A7.size()];
                for (int i30 = i10; i30 < A7.size(); i30++) {
                    pointArr2[i30] = new Point(((C1895e) A7.get(i30)).n(), ((C1895e) A7.get(i30)).o());
                }
                pointArr = pointArr2;
            }
            switch (kVar.n() - 1) {
                case 1:
                    i11 = 1;
                    continue;
                case 2:
                    break;
                case 3:
                    i29 = 3;
                    break;
                case 4:
                    i11 = 4;
                    continue;
                case 5:
                    i11 = 5;
                    continue;
                case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                    i29 = 6;
                    break;
                case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                    i29 = 7;
                    break;
                case 8:
                    i11 = 8;
                    continue;
                case 9:
                    i29 = 9;
                    break;
                case 10:
                    i29 = 10;
                    break;
                case 11:
                    i29 = 11;
                    break;
                case 12:
                    i29 = 12;
                    break;
                default:
                    i11 = i10;
                    continue;
            }
            i11 = i29;
            arrayList.add(new C0857s(i8, z3, str, bArr, pointArr, i11, c0844l, c0850o, c0852p, rVar, c0854q, c0846m, c0838i, c0840j, c0842k));
            i14 = i10;
            i15 = i7;
            abstractC0837h0 = null;
        }
        return arrayList;
    }
}
