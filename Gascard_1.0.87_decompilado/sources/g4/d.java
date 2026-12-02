package g4;

import G5.i;
import M4.j;
import W2.B;
import W2.y;
import android.graphics.Bitmap;
import android.graphics.Color;
import com.google.android.libraries.barhopper.RecognitionOptions;
import f4.C0959a;
import h4.C1037a;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.NoSuchElementException;
import t5.AbstractC1729h;
import t5.p;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class d implements B {

    /* renamed from: d0, reason: collision with root package name */
    public static final j f7624d0 = new j(new int[]{Color.rgb(102, 225, 0), Color.rgb(255, 0, 0)}, new float[]{0.2f, 1.0f}, 1000);

    /* renamed from: H, reason: collision with root package name */
    public Collection f7625H;

    /* renamed from: L, reason: collision with root package name */
    public int f7626L;

    /* renamed from: M, reason: collision with root package name */
    public j f7627M;

    /* renamed from: Q, reason: collision with root package name */
    public double f7628Q;

    /* renamed from: X, reason: collision with root package name */
    public double f7629X;

    /* renamed from: Y, reason: collision with root package name */
    public i4.b f7630Y;

    /* renamed from: Z, reason: collision with root package name */
    public C0959a f7631Z;

    /* renamed from: a0, reason: collision with root package name */
    public int[] f7632a0;

    /* renamed from: b0, reason: collision with root package name */
    public double[] f7633b0;

    /* renamed from: c0, reason: collision with root package name */
    public double[] f7634c0;

    public final double[] a(int i6) {
        double[] dArr;
        Double valueOf;
        double d6;
        int i7 = 22;
        double[] dArr2 = new double[22];
        double d7 = 0.0d;
        if (this.f7629X == 0.0d) {
            int i8 = 5;
            while (true) {
                if (i8 < 11) {
                    Collection<e> collection = this.f7625H;
                    C0959a c0959a = this.f7631Z;
                    if (c0959a != null) {
                        double d8 = d7;
                        int pow = (int) (Math.pow(2.0d, i8 - 3) * 1280);
                        i.f("points", collection);
                        double d9 = c0959a.f7490a;
                        double d10 = c0959a.f7491b;
                        double d11 = c0959a.f7492c;
                        double d12 = d10 - d9;
                        double d13 = c0959a.f7493d - d11;
                        if (d12 < d13) {
                            d12 = d13;
                        }
                        double d14 = ((int) ((pow / (i6 * 2)) + 0.5d)) / d12;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        for (e eVar : collection) {
                            C1037a c1037a = eVar.f7637b;
                            double[] dArr3 = dArr2;
                            c cVar = new c((int) ((c1037a.f7677a - d9) * d14), (int) ((c1037a.f7678b - d11) * d14));
                            Object obj = linkedHashMap.get(cVar);
                            if (obj == null) {
                                obj = Double.valueOf(d8);
                                linkedHashMap.put(cVar, obj);
                            }
                            linkedHashMap.put(cVar, Double.valueOf(((Number) obj).doubleValue() + eVar.f7638c));
                            dArr2 = dArr3;
                            d8 = 0.0d;
                        }
                        double[] dArr4 = dArr2;
                        Collection values = linkedHashMap.values();
                        i.f("<this>", values);
                        Iterator it = values.iterator();
                        if (!it.hasNext()) {
                            valueOf = null;
                        } else {
                            double doubleValue = ((Number) it.next()).doubleValue();
                            while (it.hasNext()) {
                                doubleValue = Math.max(doubleValue, ((Number) it.next()).doubleValue());
                            }
                            valueOf = Double.valueOf(doubleValue);
                        }
                        if (valueOf != null) {
                            d6 = valueOf.doubleValue();
                        } else {
                            d6 = 0.0d;
                        }
                        dArr4[i8] = d6;
                        if (i8 == 5) {
                            for (int i9 = 0; i9 < i8; i9++) {
                                dArr4[i9] = dArr4[i8];
                            }
                        }
                        i8++;
                        dArr2 = dArr4;
                        i7 = 22;
                        d7 = 0.0d;
                    } else {
                        i.i("bounds");
                        throw null;
                    }
                } else {
                    dArr = dArr2;
                    int i10 = i7;
                    for (int i11 = 11; i11 < i10; i11++) {
                        dArr[i11] = dArr[10];
                    }
                }
            }
        } else {
            dArr = dArr2;
            for (int i12 = 0; i12 < 22; i12++) {
                dArr[i12] = this.f7629X;
            }
        }
        return dArr;
    }

    public final void b(j jVar) {
        i.f("gradient", jVar);
        this.f7627M = jVar;
        double d6 = this.f7628Q;
        int i6 = jVar.f2151a;
        int[] iArr = (int[]) jVar.f2152b;
        HashMap hashMap = new HashMap();
        float[] fArr = (float[]) jVar.f2153c;
        int i7 = 0;
        if (fArr[0] != 0.0f) {
            hashMap.put(0, new a(Color.argb(0, Color.red(iArr[0]), Color.green(iArr[0]), Color.blue(iArr[0])), iArr[0], i6 * fArr[0]));
        }
        int length = iArr.length;
        int i8 = 1;
        while (i8 < length) {
            float f2 = i6;
            int i9 = i8 - 1;
            float f6 = fArr[i9];
            hashMap.put(Integer.valueOf((int) (f2 * f6)), new a(iArr[i9], iArr[i8], f2 * (fArr[i8] - f6)));
            i8++;
            i7 = i7;
        }
        int i10 = i7;
        if (fArr.length != 0) {
            if (fArr[fArr.length - 1] != 1.0f) {
                int length2 = fArr.length - 1;
                float f7 = i6;
                Integer valueOf = Integer.valueOf((int) (fArr[length2] * f7));
                int i11 = iArr[length2];
                hashMap.put(valueOf, new a(i11, i11, (1 - fArr[length2]) * f7));
            }
            int[] iArr2 = new int[i6];
            a aVar = (a) hashMap.get(0);
            int i12 = i10;
            int i13 = i12;
            while (i12 < i6) {
                if (hashMap.containsKey(Integer.valueOf(i12))) {
                    aVar = (a) hashMap.get(Integer.valueOf(i12));
                    i13 = i12;
                }
                i.c(aVar);
                float f8 = (i12 - i13) / aVar.f7616c;
                int i14 = aVar.f7614a;
                int i15 = aVar.f7615b;
                int alpha = (int) (((Color.alpha(i15) - Color.alpha(i14)) * f8) + Color.alpha(i14));
                float[] fArr2 = new float[3];
                Color.RGBToHSV(Color.red(i14), Color.green(i14), Color.blue(i14), fArr2);
                float[] fArr3 = new float[3];
                Color.RGBToHSV(Color.red(i15), Color.green(i15), Color.blue(i15), fArr3);
                float f9 = fArr2[i10];
                float f10 = fArr3[i10];
                if (f9 - f10 > 180.0f) {
                    fArr3[i10] = f10 + 360.0f;
                } else if (f10 - f9 > 180.0f) {
                    fArr2[i10] = f9 + 360.0f;
                }
                float[] fArr4 = new float[3];
                for (int i16 = i10; i16 < 3; i16++) {
                    float f11 = fArr3[i16];
                    float f12 = fArr2[i16];
                    fArr4[i16] = ((f11 - f12) * f8) + f12;
                }
                iArr2[i12] = Color.HSVToColor(alpha, fArr4);
                i12++;
            }
            if (d6 != 1.0d) {
                for (int i17 = i10; i17 < i6; i17++) {
                    int i18 = iArr2[i17];
                    iArr2[i17] = Color.argb((int) (Color.alpha(i18) * d6), Color.red(i18), Color.green(i18), Color.blue(i18));
                }
            }
            this.f7632a0 = iArr2;
            return;
        }
        throw new NoSuchElementException("Array is empty.");
    }

    public final void c(Collection collection) {
        Object next;
        i.f("data", collection);
        this.f7625H = collection;
        if (!collection.isEmpty()) {
            Collection collection2 = this.f7625H;
            i.f("points", collection2);
            if (collection2 instanceof List) {
                next = AbstractC1729h.n((List) collection2);
            } else {
                Iterator it = collection2.iterator();
                if (it.hasNext()) {
                    next = it.next();
                } else {
                    throw new NoSuchElementException("Collection is empty.");
                }
            }
            C1037a c1037a = ((e) next).f7637b;
            double d6 = c1037a.f7677a;
            double d7 = c1037a.f7678b;
            Iterator it2 = AbstractC1729h.m(collection2, 1).iterator();
            double d8 = d6;
            double d9 = d8;
            double d10 = d7;
            double d11 = d10;
            while (it2.hasNext()) {
                C1037a c1037a2 = ((e) it2.next()).f7637b;
                double d12 = c1037a2.f7677a;
                double d13 = c1037a2.f7678b;
                if (d12 < d8) {
                    d8 = d12;
                }
                if (d12 > d9) {
                    d9 = d12;
                }
                if (d13 < d10) {
                    d10 = d13;
                }
                if (d13 > d11) {
                    d11 = d13;
                }
            }
            C0959a c0959a = new C0959a(d8, d9, d10, d11);
            this.f7631Z = c0959a;
            this.f7630Y = new i4.b(c0959a);
            for (e eVar : this.f7625H) {
                i4.b bVar = this.f7630Y;
                if (bVar != null) {
                    i.f("item", eVar);
                    C1037a a6 = eVar.a();
                    if (bVar.f7741a.a(a6.f7677a, a6.f7678b)) {
                        bVar.a(a6.f7677a, a6.f7678b, eVar);
                    }
                } else {
                    i.i("tree");
                    throw null;
                }
            }
            this.f7634c0 = a(this.f7626L);
            return;
        }
        throw new IllegalArgumentException("No input points.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // W2.B
    public final y g(int i6, int i7, int i8) {
        p<e> pVar;
        int i9;
        int i10;
        int i11;
        double pow = 1.0d / Math.pow(2.0d, i8);
        double d6 = (this.f7626L * pow) / RecognitionOptions.UPC_A;
        double d7 = 1.0d;
        double d8 = ((2 * d6) + pow) / ((r10 * 2) + RecognitionOptions.UPC_A);
        double d9 = (i6 * pow) - d6;
        double d10 = ((i6 + 1) * pow) + d6;
        double d11 = (i7 * pow) - d6;
        double d12 = ((i7 + 1) * pow) + d6;
        Throwable th = null;
        if (d9 < 0.0d) {
            C0959a c0959a = new C0959a(d9 + 1.0d, 1.0d, d11, d12);
            i4.b bVar = this.f7630Y;
            if (bVar != null) {
                ArrayList arrayList = new ArrayList();
                bVar.c(c0959a, arrayList);
                d7 = -1.0d;
                pVar = arrayList;
            } else {
                i.i("tree");
                throw null;
            }
        } else if (d10 > 1.0d) {
            C0959a c0959a2 = new C0959a(0.0d, d10 - 1.0d, d11, d12);
            i4.b bVar2 = this.f7630Y;
            if (bVar2 != null) {
                ArrayList arrayList2 = new ArrayList();
                bVar2.c(c0959a2, arrayList2);
                pVar = arrayList2;
            } else {
                i.i("tree");
                throw null;
            }
        } else {
            d7 = 0.0d;
            pVar = p.f13078H;
        }
        C0959a c0959a3 = new C0959a(d9, d10, d11, d12);
        C0959a c0959a4 = this.f7631Z;
        if (c0959a4 != null) {
            if (c0959a3.b(new C0959a(c0959a4.f7490a - d6, c0959a4.f7491b + d6, c0959a4.f7492c - d6, c0959a4.f7493d + d6))) {
                i4.b bVar3 = this.f7630Y;
                if (bVar3 != null) {
                    ArrayList arrayList3 = new ArrayList();
                    bVar3.c(c0959a3, arrayList3);
                    if (!arrayList3.isEmpty()) {
                        int i12 = (this.f7626L * 2) + RecognitionOptions.UPC_A;
                        double[][] dArr = new double[i12];
                        for (int i13 = 0; i13 < i12; i13++) {
                            dArr[i13] = new double[(this.f7626L * 2) + RecognitionOptions.UPC_A];
                        }
                        Iterator it = arrayList3.iterator();
                        while (it.hasNext()) {
                            e eVar = (e) it.next();
                            C1037a c1037a = eVar.f7637b;
                            double d13 = d8;
                            Throwable th2 = th;
                            int i14 = (int) ((c1037a.f7677a - d9) / d13);
                            int i15 = (int) ((c1037a.f7678b - d11) / d13);
                            double[] dArr2 = dArr[i14];
                            dArr2[i15] = dArr2[i15] + eVar.f7638c;
                            th = th2;
                            d8 = d13;
                        }
                        Throwable th3 = th;
                        double d14 = d8;
                        for (e eVar2 : pVar) {
                            C1037a c1037a2 = eVar2.f7637b;
                            int i16 = (int) (((c1037a2.f7677a + d7) - d9) / d14);
                            int i17 = (int) ((c1037a2.f7678b - d11) / d14);
                            double[] dArr3 = dArr[i16];
                            dArr3[i17] = dArr3[i17] + eVar2.f7638c;
                        }
                        double[] dArr4 = this.f7633b0;
                        i.f("kernel", dArr4);
                        int floor = (int) Math.floor(dArr4.length / 2.0d);
                        int i18 = i12 - (floor * 2);
                        int i19 = (floor + i18) - 1;
                        double[][] dArr5 = new double[i12];
                        for (int i20 = 0; i20 < i12; i20++) {
                            dArr5[i20] = new double[i12];
                        }
                        for (int i21 = 0; i21 < i12; i21++) {
                            for (int i22 = 0; i22 < i12; i22++) {
                                double d15 = dArr[i21][i22];
                                if (d15 != 0.0d) {
                                    int i23 = i21 + floor;
                                    if (i23 > i19) {
                                        i23 = i19;
                                    }
                                    int i24 = i21 - floor;
                                    if (i24 < floor) {
                                        i11 = floor;
                                    } else {
                                        i11 = i24;
                                    }
                                    if (i11 <= i23) {
                                        while (true) {
                                            double[] dArr6 = dArr5[i11];
                                            dArr6[i22] = (dArr4[i11 - i24] * d15) + dArr6[i22];
                                            if (i11 != i23) {
                                                i11++;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        double[][] dArr7 = new double[i18];
                        for (int i25 = 0; i25 < i18; i25++) {
                            dArr7[i25] = new double[i18];
                        }
                        if (floor <= i19) {
                            int i26 = floor;
                            while (true) {
                                for (int i27 = 0; i27 < i12; i27++) {
                                    double d16 = dArr5[i26][i27];
                                    if (d16 != 0.0d) {
                                        int i28 = i27 + floor;
                                        if (i28 > i19) {
                                            i28 = i19;
                                        }
                                        int i29 = i27 - floor;
                                        if (i29 < floor) {
                                            i10 = floor;
                                        } else {
                                            i10 = i29;
                                        }
                                        if (i10 <= i28) {
                                            while (true) {
                                                double[] dArr8 = dArr7[i26 - floor];
                                                int i30 = i10 - floor;
                                                dArr8[i30] = (dArr4[i10 - i29] * d16) + dArr8[i30];
                                                if (i10 != i28) {
                                                    i10++;
                                                }
                                            }
                                        }
                                    }
                                }
                                if (i26 == i19) {
                                    break;
                                }
                                i26++;
                            }
                        }
                        int[] iArr = this.f7632a0;
                        if (iArr != null) {
                            double[] dArr9 = this.f7634c0;
                            if (dArr9 != null) {
                                double d17 = dArr9[i8];
                                if (iArr.length != 0) {
                                    int i31 = iArr[iArr.length - 1];
                                    double length = (iArr.length - 1) / d17;
                                    int[] iArr2 = new int[i18 * i18];
                                    for (int i32 = 0; i32 < i18; i32++) {
                                        for (int i33 = 0; i33 < i18; i33++) {
                                            double d18 = dArr7[i33][i32];
                                            int i34 = (i32 * i18) + i33;
                                            int i35 = (int) (d18 * length);
                                            if (d18 == 0.0d) {
                                                i9 = 0;
                                            } else if (i35 < iArr.length) {
                                                i9 = iArr[i35];
                                            } else {
                                                i9 = i31;
                                            }
                                            iArr2[i34] = i9;
                                        }
                                    }
                                    Bitmap createBitmap = Bitmap.createBitmap(i18, i18, Bitmap.Config.ARGB_8888);
                                    createBitmap.setPixels(iArr2, 0, i18, 0, 0, i18, i18);
                                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                    createBitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                                    return new y(byteArrayOutputStream.toByteArray(), RecognitionOptions.UPC_A, RecognitionOptions.UPC_A);
                                }
                                throw new NoSuchElementException("Array is empty.");
                            }
                            i.i("maxIntensity");
                            throw th3;
                        }
                        i.i("colorMap");
                        throw th3;
                    }
                } else {
                    i.i("tree");
                    throw null;
                }
            }
            return B.f4819S;
        }
        i.i("bounds");
        throw null;
    }
}
