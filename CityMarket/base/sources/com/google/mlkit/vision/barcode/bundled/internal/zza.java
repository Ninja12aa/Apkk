package com.google.mlkit.vision.barcode.bundled.internal;

import A5.b;
import A5.c;
import T6.C1230a;
import T6.C1233d;
import T6.e;
import T6.f;
import T6.g;
import T6.i;
import T6.j;
import T6.l;
import T6.o;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Point;
import android.media.Image;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2272i1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C2247d1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C2261g0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C2286l0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C2295n;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C2296n0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C2300o;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C2305p;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C2310q;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C2311q0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C2312q1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C2319s;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C2324t;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C2329u;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C2334v;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C2339w;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C2344x;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C2349y;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C2354z;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.G;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.H0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC2307p1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.O;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.W;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.r;
import com.google.android.libraries.barhopper.BarhopperV3;
import com.google.android.libraries.barhopper.MultiScaleDecodingOptions;
import com.google.android.libraries.barhopper.MultiScaleDetectionOptions;
import com.google.android.libraries.barhopper.RecognitionOptions;
import com.google.mlkit.vision.common.internal.ImageUtils;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p198m8.A;
import p198m8.C3101a;
import p198m8.C3107g;
import p198m8.C3108h;
import p198m8.C3110j;
import p198m8.E;
import p198m8.H;
import p198m8.L;
import p198m8.m;
import p198m8.p;
import p198m8.q;
import p198m8.y;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
final class zza extends O {
    private static final int[] zza = {5, 7, 7, 7, 5, 5};
    private static final double[][] zzb;
    private final Context zzc;
    private final C zzd;
    private BarhopperV3 zze;

    static {
        double[] dArr = new double[2];
        // fill-array-data instruction
        dArr[0] = 0.5d;
        dArr[1] = 1.0d;
        zzb = new double[][]{new double[]{0.075d, 1.0d}, new double[]{0.1d, 1.0d}, new double[]{0.125d, 1.0d}, new double[]{0.2d, 2.0d}, new double[]{0.2d, 0.5d}, new double[]{0.15d, 1.0d}, new double[]{0.2d, 1.0d}, new double[]{0.25d, 1.0d}, new double[]{0.35d, 2.0d}, new double[]{0.35d, 0.5d}, new double[]{0.35d, 3.0d}, new double[]{0.35d, 0.3333d}, new double[]{0.3d, 1.0d}, new double[]{0.4d, 1.0d}, dArr, new double[]{0.5d, 2.0d}, new double[]{0.5d, 0.5d}, new double[]{0.5d, 3.0d}, new double[]{0.5d, 0.3333d}, new double[]{0.6d, 1.0d}, new double[]{0.8d, 1.0d}, new double[]{1.0d, 1.0d}, new double[]{0.65d, 2.0d}, new double[]{0.65d, 0.5d}, new double[]{0.65d, 3.0d}, new double[]{0.65d, 0.3333d}, new double[]{1.0d, 1.0d}, new double[]{0.8d, 2.0d}, new double[]{0.8d, 0.5d}, new double[]{0.8d, 3.0d}, new double[]{0.8d, 0.3333d}, new double[]{1.0d, 1.0d}, new double[]{0.95d, 2.0d}, new double[]{0.95d, 0.5d}, new double[]{0.95d, 3.0d}, new double[]{0.95d, 0.3333d}};
    }

    public zza(Context context, C c10) {
        this.zzc = context;
        this.zzd = c10;
    }

    private final RecognitionOptions zzg() {
        RecognitionOptions recognitionOptions = new RecognitionOptions();
        recognitionOptions.setBarcodeFormats(this.zzd.f19130a);
        recognitionOptions.setOutputUnrecognizedBarcodes(this.zzd.f19131b);
        recognitionOptions.setEnableQrAlignmentGrid(true);
        recognitionOptions.setEnableUseKeypointAsFinderPattern(true);
        return recognitionOptions;
    }

    private static C2300o zzh(y yVar, String str, String str2) {
        if (yVar == null || str == null) {
            return null;
        }
        Matcher matcher = Pattern.compile(str2).matcher(str);
        return new C2300o(yVar.y(), yVar.w(), yVar.t(), yVar.u(), yVar.v(), yVar.x(), yVar.B(), matcher.find() ? matcher.group(1) : null);
    }

    private final C3101a zzi(ByteBuffer byteBuffer, C2261g0 c2261g0, RecognitionOptions recognitionOptions) {
        BarhopperV3 barhopperV3 = this.zze;
        C3247p.h(barhopperV3);
        C3247p.h(byteBuffer);
        if (byteBuffer.isDirect()) {
            return barhopperV3.recognize(c2261g0.f19240b, c2261g0.f19241c, byteBuffer, recognitionOptions);
        }
        if (byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0) {
            return barhopperV3.recognize(c2261g0.f19240b, c2261g0.f19241c, byteBuffer.array(), recognitionOptions);
        }
        byte[] bArr = new byte[byteBuffer.remaining()];
        byteBuffer.get(bArr);
        return barhopperV3.recognize(c2261g0.f19240b, c2261g0.f19241c, bArr, recognitionOptions);
    }

    private final List zzj(b bVar, C2261g0 c2261g0, RecognitionOptions recognitionOptions) {
        C3101a c3101aRecognize;
        C2319s c2319s;
        C2334v c2334v;
        C2339w c2339w;
        C2349y c2349y;
        C2344x c2344x;
        C2324t c2324t;
        C2305p c2305p;
        C2310q c2310q;
        r rVar;
        int i10;
        int i11;
        String strS;
        int i12;
        byte[] bArr;
        Point[] pointArr;
        int i13;
        int i14;
        C2334v[] c2334vArr;
        C2319s[] c2319sArr;
        C2295n[] c2295nArr;
        String strS2;
        String strS3;
        int i15 = c2261g0.f19239a;
        int i16 = 0;
        int i17 = -1;
        if (i15 == -1) {
            BarhopperV3 barhopperV3 = this.zze;
            C3247p.h(barhopperV3);
            c3101aRecognize = barhopperV3.recognize((Bitmap) c.T3(bVar), recognitionOptions);
        } else if (i15 == 17) {
            c3101aRecognize = zzi((ByteBuffer) c.T3(bVar), c2261g0, recognitionOptions);
        } else if (i15 != 35) {
            if (i15 != 842094169) {
                throw new IllegalArgumentException("Unsupported image format: " + c2261g0.f19239a);
            }
            c3101aRecognize = zzi((ByteBuffer) c.T3(bVar), c2261g0, recognitionOptions);
        } else {
            Image image = (Image) c.T3(bVar);
            C3247p.h(image);
            c3101aRecognize = zzi(image.getPlanes()[0].getBuffer(), c2261g0, recognitionOptions);
        }
        ArrayList arrayList = new ArrayList();
        ImageUtils imageUtils = ImageUtils.getInstance();
        int i18 = c2261g0.f19240b;
        int i19 = c2261g0.f19241c;
        int i20 = c2261g0.f19242d;
        Matrix uprightRotationMatrix = imageUtils.getUprightRotationMatrix(i18, i19, i20);
        for (p198m8.r rVar2 : c3101aRecognize.v()) {
            int i21 = 5;
            AbstractC2272i1 abstractC2272i1 = null;
            if (rVar2.u() > 0 && uprightRotationMatrix != null) {
                float[] fArr = new float[8];
                InterfaceC2307p1 interfaceC2307p1H = rVar2.H();
                int iU = rVar2.u();
                for (int i22 = i16; i22 < iU; i22++) {
                    int i23 = i22 + i22;
                    fArr[i23] = ((C3108h) interfaceC2307p1H.get(i22)).t();
                    fArr[i23 + 1] = ((C3108h) interfaceC2307p1H.get(i22)).u();
                }
                uprightRotationMatrix.mapPoints(fArr);
                int i24 = i16;
                while (i24 < iU) {
                    C2247d1 c2247d1 = (C2247d1) rVar2.q(i21, abstractC2272i1);
                    c2247d1.f(rVar2);
                    q qVar = (q) c2247d1;
                    int i25 = i24 + i24;
                    C3107g c3107gV = C3108h.v();
                    int i26 = (int) fArr[i25];
                    c3107gV.i();
                    C3108h.x((C3108h) c3107gV.f19228b, i26);
                    int i27 = (int) fArr[i25 + 1];
                    c3107gV.i();
                    C3108h.y((C3108h) c3107gV.f19228b, i27);
                    C3108h c3108h = (C3108h) c3107gV.g();
                    qVar.i();
                    p198m8.r.I((p198m8.r) qVar.f19228b, (i24 + i20) % iU, c3108h);
                    rVar2 = (p198m8.r) qVar.g();
                    i24++;
                    i21 = 5;
                    abstractC2272i1 = null;
                }
            }
            if (rVar2.M()) {
                H hA = rVar2.A();
                c2319s = new C2319s(hA.y() + i17, hA.v(), hA.x(), hA.w());
            } else {
                c2319s = null;
            }
            if (rVar2.O()) {
                C2311q0 c2311q0V = rVar2.v();
                c2334v = new C2334v(c2311q0V.w() + i17, c2311q0V.v());
            } else {
                c2334v = null;
            }
            if (rVar2.P()) {
                C3110j c3110jC = rVar2.C();
                c2339w = new C2339w(c3110jC.v(), c3110jC.w());
            } else {
                c2339w = null;
            }
            if (rVar2.R()) {
                p pVarE = rVar2.E();
                c2349y = new C2349y(pVarE.w(), pVarE.v(), pVarE.x() + i17);
            } else {
                c2349y = null;
            }
            if (rVar2.Q()) {
                m mVarD = rVar2.D();
                c2344x = new C2344x(mVarD.v(), mVarD.w());
            } else {
                c2344x = null;
            }
            if (rVar2.N()) {
                L lB = rVar2.B();
                c2324t = new C2324t(lB.t(), lB.u());
            } else {
                c2324t = null;
            }
            if (rVar2.J()) {
                A aX = rVar2.x();
                String strB = aX.B();
                String strX = aX.x();
                String strY = aX.y();
                String strZ = aX.z();
                String strA = aX.A();
                y yVarU = aX.u();
                if (rVar2.F().v()) {
                    H0 h0F = rVar2.F();
                    h0F.getClass();
                    strS2 = h0F.e() == 0 ? "" : h0F.s(C2312q1.f19299a);
                } else {
                    strS2 = null;
                }
                C2300o c2300oZzh = zzh(yVarU, strS2, "DTSTART:([0-9TZ]*)");
                y yVarT = aX.t();
                if (rVar2.F().v()) {
                    H0 h0F2 = rVar2.F();
                    h0F2.getClass();
                    strS3 = h0F2.e() == 0 ? "" : h0F2.s(C2312q1.f19299a);
                } else {
                    strS3 = null;
                }
                c2305p = new C2305p(strB, strX, strY, strZ, strA, c2300oZzh, zzh(yVarT, strS3, "DTEND:([0-9TZ]*)"));
            } else {
                c2305p = null;
            }
            if (rVar2.K()) {
                p198m8.C cY = rVar2.y();
                C2296n0 c2296n0T = cY.t();
                C2329u c2329u = c2296n0T != null ? new C2329u(c2296n0T.w(), c2296n0T.A(), c2296n0T.z(), c2296n0T.v(), c2296n0T.y(), c2296n0T.x(), c2296n0T.B()) : null;
                String strW = cY.w();
                String strX2 = cY.x();
                InterfaceC2307p1 interfaceC2307p1A = cY.A();
                if (interfaceC2307p1A.isEmpty()) {
                    c2334vArr = null;
                } else {
                    C2334v[] c2334vArr2 = new C2334v[interfaceC2307p1A.size()];
                    for (int i28 = i16; i28 < interfaceC2307p1A.size(); i28++) {
                        c2334vArr2[i28] = new C2334v(((C2311q0) interfaceC2307p1A.get(i28)).w() + i17, ((C2311q0) interfaceC2307p1A.get(i28)).v());
                    }
                    c2334vArr = c2334vArr2;
                }
                InterfaceC2307p1 interfaceC2307p1Z = cY.z();
                if (interfaceC2307p1Z.isEmpty()) {
                    c2319sArr = null;
                } else {
                    C2319s[] c2319sArr2 = new C2319s[interfaceC2307p1Z.size()];
                    int i29 = 0;
                    while (i29 < interfaceC2307p1Z.size()) {
                        c2319sArr2[i29] = new C2319s(((H) interfaceC2307p1Z.get(i29)).y() + i17, ((H) interfaceC2307p1Z.get(i29)).v(), ((H) interfaceC2307p1Z.get(i29)).x(), ((H) interfaceC2307p1Z.get(i29)).w());
                        i29++;
                        i17 = -1;
                    }
                    c2319sArr = c2319sArr2;
                }
                String[] strArr = (String[]) cY.B().toArray(new String[0]);
                InterfaceC2307p1 interfaceC2307p1Y = cY.y();
                if (interfaceC2307p1Y.isEmpty()) {
                    c2295nArr = null;
                } else {
                    C2295n[] c2295nArr2 = new C2295n[interfaceC2307p1Y.size()];
                    for (int i30 = 0; i30 < interfaceC2307p1Y.size(); i30++) {
                        c2295nArr2[i30] = new C2295n(((C2286l0) interfaceC2307p1Y.get(i30)).v() - 1, (String[]) ((C2286l0) interfaceC2307p1Y.get(i30)).u().toArray(new String[0]));
                    }
                    c2295nArr = c2295nArr2;
                }
                c2310q = new C2310q(c2329u, strW, strX2, c2334vArr, c2319sArr, strArr, c2295nArr);
            } else {
                c2310q = null;
            }
            if (rVar2.L()) {
                E eZ = rVar2.z();
                rVar = new r(eZ.A(), eZ.C(), eZ.I(), eZ.G(), eZ.D(), eZ.x(), eZ.v(), eZ.w(), eZ.y(), eZ.H(), eZ.E(), eZ.B(), eZ.z(), eZ.F());
            } else {
                rVar = null;
            }
            switch (rVar2.S() - 1) {
                case 0:
                    i10 = 0;
                    break;
                case 1:
                    i10 = 1;
                    break;
                case 2:
                    i10 = 2;
                    break;
                case 3:
                    i10 = 4;
                    break;
                case 4:
                    i10 = 8;
                    break;
                case 5:
                    i11 = 16;
                    i10 = i11;
                    break;
                case 6:
                    i11 = 32;
                    i10 = i11;
                    break;
                case 7:
                    i11 = 64;
                    i10 = i11;
                    break;
                case 8:
                    i11 = 128;
                    i10 = i11;
                    break;
                case 9:
                    i11 = 256;
                    i10 = i11;
                    break;
                case 10:
                    i11 = 512;
                    i10 = i11;
                    break;
                case 11:
                    i11 = 1024;
                    i10 = i11;
                    break;
                case 12:
                    i11 = 2048;
                    i10 = i11;
                    break;
                case 13:
                    i11 = 4096;
                    i10 = i11;
                    break;
                default:
                    i10 = -1;
                    break;
            }
            String strG = rVar2.G();
            if (rVar2.F().v()) {
                H0 h0F3 = rVar2.F();
                h0F3.getClass();
                strS = h0F3.e() != 0 ? h0F3.s(C2312q1.f19299a) : "";
            } else {
                strS = null;
            }
            H0 h0F4 = rVar2.F();
            int iE = h0F4.e();
            if (iE == 0) {
                bArr = C2312q1.f19300b;
                i12 = 0;
            } else {
                byte[] bArr2 = new byte[iE];
                i12 = 0;
                h0F4.f(0, bArr2, 0, iE);
                bArr = bArr2;
            }
            InterfaceC2307p1 interfaceC2307p1H2 = rVar2.H();
            if (interfaceC2307p1H2.isEmpty()) {
                pointArr = null;
            } else {
                Point[] pointArr2 = new Point[interfaceC2307p1H2.size()];
                for (int i31 = i12; i31 < interfaceC2307p1H2.size(); i31++) {
                    pointArr2[i31] = new Point(((C3108h) interfaceC2307p1H2.get(i31)).t(), ((C3108h) interfaceC2307p1H2.get(i31)).u());
                }
                pointArr = pointArr2;
            }
            switch (rVar2.t() - 1) {
                case 1:
                    i13 = 1;
                    continue;
                    arrayList.add(new C2354z(i10, strG, strS, bArr, pointArr, i13, c2319s, c2334v, c2339w, c2349y, c2344x, c2324t, c2305p, c2310q, rVar));
                    i17 = -1;
                    i16 = i12;
                    break;
                case 2:
                    i13 = 2;
                    continue;
                    arrayList.add(new C2354z(i10, strG, strS, bArr, pointArr, i13, c2319s, c2334v, c2339w, c2349y, c2344x, c2324t, c2305p, c2310q, rVar));
                    i17 = -1;
                    i16 = i12;
                    break;
                case 3:
                    i14 = 3;
                    break;
                case 4:
                    i13 = 4;
                    continue;
                    arrayList.add(new C2354z(i10, strG, strS, bArr, pointArr, i13, c2319s, c2334v, c2339w, c2349y, c2344x, c2324t, c2305p, c2310q, rVar));
                    i17 = -1;
                    i16 = i12;
                    break;
                case 5:
                    i13 = 5;
                    continue;
                    arrayList.add(new C2354z(i10, strG, strS, bArr, pointArr, i13, c2319s, c2334v, c2339w, c2349y, c2344x, c2324t, c2305p, c2310q, rVar));
                    i17 = -1;
                    i16 = i12;
                    break;
                case 6:
                    i14 = 6;
                    break;
                case 7:
                    i14 = 7;
                    break;
                case 8:
                    i13 = 8;
                    continue;
                    arrayList.add(new C2354z(i10, strG, strS, bArr, pointArr, i13, c2319s, c2334v, c2339w, c2349y, c2344x, c2324t, c2305p, c2310q, rVar));
                    i17 = -1;
                    i16 = i12;
                    break;
                case 9:
                    i14 = 9;
                    break;
                case 10:
                    i14 = 10;
                    break;
                case 11:
                    i14 = 11;
                    break;
                case 12:
                    i14 = 12;
                    break;
                default:
                    i13 = i12;
                    continue;
                    arrayList.add(new C2354z(i10, strG, strS, bArr, pointArr, i13, c2319s, c2334v, c2339w, c2349y, c2344x, c2324t, c2305p, c2310q, rVar));
                    i17 = -1;
                    i16 = i12;
                    break;
            }
            i13 = i14;
            arrayList.add(new C2354z(i10, strG, strS, bArr, pointArr, i13, c2319s, c2334v, c2339w, c2349y, c2344x, c2324t, c2305p, c2310q, rVar));
            i17 = -1;
            i16 = i12;
        }
        return arrayList;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.P
    public final List zzb(b bVar, C2261g0 c2261g0) {
        return zzj(bVar, c2261g0, zzg());
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.P
    public final List zzc(b bVar, C2261g0 c2261g0, com.google.android.gms.internal.mlkit_vision_barcode_bundled.E e10) {
        RecognitionOptions recognitionOptionsZzg = zzg();
        MultiScaleDecodingOptions multiScaleDecodingOptions = new MultiScaleDecodingOptions();
        multiScaleDecodingOptions.setExtraScales(e10.f19136a.f19199a);
        W w10 = e10.f19136a;
        multiScaleDecodingOptions.setMinimumDetectedDimension(w10.f19200b);
        multiScaleDecodingOptions.setSkipProcessingIfBarcodeFound(w10.f19201c);
        recognitionOptionsZzg.setMultiScaleDecodingOptions(multiScaleDecodingOptions);
        MultiScaleDetectionOptions multiScaleDetectionOptions = new MultiScaleDetectionOptions();
        multiScaleDetectionOptions.setExtraScales(w10.f19199a);
        recognitionOptionsZzg.setMultiScaleDetectionOptions(multiScaleDetectionOptions);
        recognitionOptionsZzg.setQrEnableFourthCornerApproximation(e10.f19139d);
        return zzj(bVar, c2261g0, recognitionOptionsZzg);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.P
    public final void zzd() {
        if (this.zze != null) {
            return;
        }
        this.zze = new BarhopperV3();
        l lVarT = T6.m.t();
        i iVarT = j.t();
        int i10 = 16;
        int i11 = 0;
        for (int i12 = 0; i12 < 6; i12++) {
            f fVarT = g.t();
            fVarT.i();
            g.y((g) fVarT.f19228b, i10);
            fVarT.i();
            g.v((g) fVarT.f19228b, i10);
            for (int i13 = 0; i13 < zza[i12]; i13++) {
                double[] dArr = zzb[i11];
                double d10 = dArr[0] * 320.0d;
                float fSqrt = (float) Math.sqrt(dArr[1]);
                float f10 = (float) d10;
                fVarT.i();
                g.w((g) fVarT.f19228b, f10 / fSqrt);
                fVarT.i();
                g.x((g) fVarT.f19228b, f10 * fSqrt);
                i11++;
            }
            i10 += i10;
            iVarT.i();
            j.v((j) iVarT.f19228b, (g) fVarT.g());
        }
        lVarT.i();
        T6.m.v((T6.m) lVarT.f19228b, (j) iVarT.g());
        try {
            InputStream inputStreamOpen = this.zzc.getAssets().open("mlkit_barcode_models/barcode_ssd_mobilenet_v1_dmp25_quant.tflite");
            try {
                InputStream inputStreamOpen2 = this.zzc.getAssets().open("mlkit_barcode_models/oned_auto_regressor_mobile.tflite");
                try {
                    InputStream inputStreamOpen3 = this.zzc.getAssets().open("mlkit_barcode_models/oned_feature_extractor_mobile.tflite");
                    try {
                        BarhopperV3 barhopperV3 = this.zze;
                        C3247p.h(barhopperV3);
                        o oVarT = C1230a.t();
                        H0 h0Z = H0.z(inputStreamOpen);
                        lVarT.i();
                        T6.m.w((T6.m) lVarT.f19228b, h0Z);
                        oVarT.i();
                        C1230a.v((C1230a) oVarT.f19228b, (T6.m) lVarT.g());
                        C1233d c1233dT = e.t();
                        H0 h0Z2 = H0.z(inputStreamOpen2);
                        c1233dT.i();
                        e.w((e) c1233dT.f19228b, h0Z2);
                        H0 h0Z3 = H0.z(inputStreamOpen3);
                        c1233dT.i();
                        e.v((e) c1233dT.f19228b, h0Z3);
                        oVarT.i();
                        C1230a.w((C1230a) oVarT.f19228b, (e) c1233dT.g());
                        barhopperV3.create(oVarT.g());
                        if (inputStreamOpen3 != null) {
                            inputStreamOpen3.close();
                        }
                        if (inputStreamOpen2 != null) {
                            inputStreamOpen2.close();
                        }
                        if (inputStreamOpen != null) {
                            inputStreamOpen.close();
                        }
                    } catch (Throwable th) {
                        if (inputStreamOpen3 != null) {
                            try {
                                inputStreamOpen3.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    if (inputStreamOpen2 != null) {
                        try {
                            inputStreamOpen2.close();
                        } catch (Throwable th4) {
                            th3.addSuppressed(th4);
                        }
                    }
                    throw th3;
                }
            } catch (Throwable th5) {
                if (inputStreamOpen != null) {
                    try {
                        inputStreamOpen.close();
                    } catch (Throwable th6) {
                        th5.addSuppressed(th6);
                    }
                }
                throw th5;
            }
        } catch (IOException e10) {
            throw new IllegalStateException("Failed to open Barcode models", e10);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.P
    public final void zze(G g10) {
        zzd();
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.P
    public final void zzf() {
        BarhopperV3 barhopperV3 = this.zze;
        if (barhopperV3 != null) {
            barhopperV3.close();
            this.zze = null;
        }
    }
}
