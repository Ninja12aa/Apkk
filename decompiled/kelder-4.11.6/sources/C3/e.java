package C3;

import G4.k;
import android.graphics.Color;
import com.google.firebase.perf.util.Constants;
import e3.E;
import io.flutter.plugin.platform.PlatformPlugin;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class e implements E {

    /* renamed from: l, reason: collision with root package name */
    public static final b f876l = new b(new int[]{Color.rgb(102, 225, 0), Color.rgb(Constants.MAX_HOST_LENGTH, 0, 0)}, new float[]{0.2f, 1.0f}, 1000);

    /* renamed from: b, reason: collision with root package name */
    public List f877b;

    /* renamed from: c, reason: collision with root package name */
    public int f878c;

    /* renamed from: d, reason: collision with root package name */
    public b f879d;

    /* renamed from: e, reason: collision with root package name */
    public double f880e;

    /* renamed from: f, reason: collision with root package name */
    public double f881f;

    /* renamed from: g, reason: collision with root package name */
    public E3.b f882g;

    /* renamed from: h, reason: collision with root package name */
    public B3.a f883h;

    /* renamed from: i, reason: collision with root package name */
    public int[] f884i;
    public double[] j;

    /* renamed from: k, reason: collision with root package name */
    public double[] f885k;

    public final double[] a(int i5) {
        double[] dArr;
        Double valueOf;
        int i6 = 22;
        double[] dArr2 = new double[22];
        double d4 = 0.0d;
        if (this.f881f == 0.0d) {
            int i7 = 5;
            while (true) {
                if (i7 < 11) {
                    List<f> points = this.f877b;
                    B3.a aVar = this.f883h;
                    if (aVar == null) {
                        l.k("bounds");
                        throw null;
                    }
                    double d6 = d4;
                    int pow = (int) (Math.pow(2.0d, i7 - 3) * PlatformPlugin.DEFAULT_SYSTEM_UI);
                    l.f(points, "points");
                    double d7 = aVar.f382b;
                    double d8 = aVar.f381a;
                    double d9 = d7 - d8;
                    double d10 = aVar.f384d;
                    double d11 = aVar.f383c;
                    double d12 = d10 - d11;
                    if (d9 < d12) {
                        d9 = d12;
                    }
                    double d13 = ((int) ((pow / (i5 * 2)) + 0.5d)) / d9;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (f fVar : points) {
                        D3.a aVar2 = fVar.f888b;
                        double[] dArr3 = dArr2;
                        LinkedHashMap linkedHashMap2 = linkedHashMap;
                        d dVar = new d((int) ((aVar2.f1210a - d8) * d13), (int) ((aVar2.f1211b - d11) * d13));
                        Object obj = linkedHashMap2.get(dVar);
                        if (obj == null) {
                            obj = Double.valueOf(d6);
                            linkedHashMap2.put(dVar, obj);
                        }
                        linkedHashMap2.put(dVar, Double.valueOf(((Number) obj).doubleValue() + fVar.f889c));
                        linkedHashMap = linkedHashMap2;
                        dArr2 = dArr3;
                    }
                    double[] dArr4 = dArr2;
                    Collection values = linkedHashMap.values();
                    l.f(values, "<this>");
                    Iterator it = values.iterator();
                    if (it.hasNext()) {
                        double doubleValue = ((Number) it.next()).doubleValue();
                        while (it.hasNext()) {
                            doubleValue = Math.max(doubleValue, ((Number) it.next()).doubleValue());
                        }
                        valueOf = Double.valueOf(doubleValue);
                    } else {
                        valueOf = null;
                    }
                    dArr4[i7] = valueOf != null ? valueOf.doubleValue() : d6;
                    if (i7 == 5) {
                        for (int i8 = 0; i8 < i7; i8++) {
                            dArr4[i8] = dArr4[i7];
                        }
                    }
                    i7++;
                    d4 = d6;
                    dArr2 = dArr4;
                    i6 = 22;
                } else {
                    dArr = dArr2;
                    for (int i9 = 11; i9 < i6; i9++) {
                        dArr[i9] = dArr[10];
                    }
                }
            }
        } else {
            dArr = dArr2;
            for (int i10 = 0; i10 < 22; i10++) {
                dArr[i10] = this.f881f;
            }
        }
        return dArr;
    }

    public final void b(b gradient) {
        l.f(gradient, "gradient");
        this.f879d = gradient;
        double d4 = this.f880e;
        HashMap hashMap = new HashMap();
        float[] fArr = gradient.f867b;
        int i5 = 0;
        float f6 = fArr[0];
        int i6 = gradient.f868c;
        int[] iArr = gradient.f866a;
        if (f6 != 0.0f) {
            hashMap.put(0, new a(Color.argb(0, Color.red(iArr[0]), Color.green(iArr[0]), Color.blue(iArr[0])), iArr[0], i6 * fArr[0]));
        }
        int length = iArr.length;
        for (int i7 = 1; i7 < length; i7++) {
            float f7 = i6;
            int i8 = i7 - 1;
            float f8 = fArr[i8];
            hashMap.put(Integer.valueOf((int) (f7 * f8)), new a(iArr[i8], iArr[i7], (fArr[i7] - f8) * f7));
        }
        if (fArr.length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (fArr[fArr.length - 1] != 1.0f) {
            int length2 = fArr.length - 1;
            float f9 = i6;
            Integer valueOf = Integer.valueOf((int) (fArr[length2] * f9));
            int i9 = iArr[length2];
            hashMap.put(valueOf, new a(i9, i9, (1 - fArr[length2]) * f9));
        }
        int[] iArr2 = new int[i6];
        a aVar = (a) hashMap.get(0);
        int i10 = 0;
        int i11 = 0;
        while (i10 < i6) {
            if (hashMap.containsKey(Integer.valueOf(i10))) {
                aVar = (a) hashMap.get(Integer.valueOf(i10));
                i11 = i10;
            }
            l.c(aVar);
            float f10 = (i10 - i11) / aVar.f865c;
            int i12 = aVar.f864b;
            int alpha = Color.alpha(i12);
            int i13 = aVar.f863a;
            int alpha2 = (int) (((alpha - Color.alpha(i13)) * f10) + Color.alpha(i13));
            float[] fArr2 = new float[3];
            int i14 = i5;
            Color.RGBToHSV(Color.red(i13), Color.green(i13), Color.blue(i13), fArr2);
            float[] fArr3 = new float[3];
            Color.RGBToHSV(Color.red(i12), Color.green(i12), Color.blue(i12), fArr3);
            float f11 = fArr2[i14];
            float f12 = fArr3[i14];
            if (f11 - f12 > 180.0f) {
                fArr3[i14] = f12 + 360.0f;
            } else if (f12 - f11 > 180.0f) {
                fArr2[i14] = f11 + 360.0f;
            }
            float[] fArr4 = new float[3];
            for (int i15 = i14; i15 < 3; i15++) {
                float f13 = fArr3[i15];
                float f14 = fArr2[i15];
                fArr4[i15] = ((f13 - f14) * f10) + f14;
            }
            iArr2[i10] = Color.HSVToColor(alpha2, fArr4);
            i10++;
            i5 = i14;
        }
        int i16 = i5;
        if (d4 != 1.0d) {
            for (int i17 = i16; i17 < i6; i17++) {
                int i18 = iArr2[i17];
                iArr2[i17] = Color.argb((int) (Color.alpha(i18) * d4), Color.red(i18), Color.green(i18), Color.blue(i18));
            }
        }
        this.f884i = iArr2;
    }

    public final void c(List data) {
        l.f(data, "data");
        this.f877b = data;
        if (data.isEmpty()) {
            throw new IllegalArgumentException("No input points.");
        }
        List points = this.f877b;
        l.f(points, "points");
        D3.a aVar = ((f) k.m(points)).f888b;
        double d4 = aVar.f1210a;
        Iterator it = k.l(points, 1).iterator();
        double d6 = d4;
        double d7 = d6;
        double d8 = aVar.f1211b;
        double d9 = d8;
        while (it.hasNext()) {
            D3.a aVar2 = ((f) it.next()).f888b;
            double d10 = aVar2.f1210a;
            if (d10 < d6) {
                d6 = d10;
            }
            if (d10 > d7) {
                d7 = d10;
            }
            double d11 = aVar2.f1211b;
            if (d11 < d8) {
                d8 = d11;
            }
            if (d11 > d9) {
                d9 = d11;
            }
        }
        B3.a aVar3 = new B3.a(d6, d7, d8, d9);
        this.f883h = aVar3;
        this.f882g = new E3.b(aVar3);
        for (f item : this.f877b) {
            E3.b bVar = this.f882g;
            if (bVar == null) {
                l.k("tree");
                throw null;
            }
            l.f(item, "item");
            D3.a a3 = item.a();
            if (bVar.f1416a.a(a3.f1210a, a3.f1211b)) {
                bVar.a(a3.f1210a, a3.f1211b, item);
            }
        }
        this.f885k = a(this.f878c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0099  */
    @Override // e3.E
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final e3.C1305B getTile(int r41, int r42, int r43) {
        /*
            Method dump skipped, instructions count: 641
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: C3.e.getTile(int, int, int):e3.B");
    }
}
