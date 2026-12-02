package u;

import B.AbstractC0025m0;
import B.C0006d;
import H.B0;
import H.C0071e;
import H.C0072e0;
import H.C0075g;
import H.C0085l;
import H.C0087m;
import H.C0090n0;
import H.F0;
import H.InterfaceC0074f0;
import H.J0;
import H.K0;
import H.L0;
import H.M0;
import H.N0;
import H.O0;
import H.P0;
import H.Q0;
import H.W0;
import H.Y0;
import O2.AbstractC0183c8;
import O2.G0;
import P2.AbstractC0474i;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.MediaRecorder;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import android.util.Range;
import android.util.Rational;
import android.util.Size;
import androidx.camera.camera2.internal.compat.quirk.AspectRatioLegacyApi21Quirk;
import androidx.camera.camera2.internal.compat.quirk.ExtraCroppingQuirk;
import androidx.camera.camera2.internal.compat.quirk.ExtraSupportedSurfaceCombinationsQuirk;
import androidx.camera.camera2.internal.compat.quirk.Nexus4AndroidLTargetAspectRatioQuirk;
import com.google.android.libraries.barhopper.RecognitionOptions;
import io.sentry.C1174q;
import j0.AbstractC1353a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;
import m0.AbstractC1394c;
import n.H0;
import t.C1688a;
import t5.AbstractC1729h;
import t5.AbstractC1731j;
import v.C1821a;
import x.AbstractC1880a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class j0 {

    /* renamed from: B, reason: collision with root package name */
    public final C0006d f13261B;

    /* renamed from: C, reason: collision with root package name */
    public final b0 f13262C;

    /* renamed from: D, reason: collision with root package name */
    public final D.b f13263D;

    /* renamed from: k, reason: collision with root package name */
    public final String f13273k;

    /* renamed from: l, reason: collision with root package name */
    public final InterfaceC1745e f13274l;

    /* renamed from: m, reason: collision with root package name */
    public final v.i f13275m;

    /* renamed from: n, reason: collision with root package name */
    public final C1174q f13276n;

    /* renamed from: o, reason: collision with root package name */
    public final int f13277o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f13278p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f13279q;

    /* renamed from: r, reason: collision with root package name */
    public final boolean f13280r;

    /* renamed from: s, reason: collision with root package name */
    public final boolean f13281s;

    /* renamed from: t, reason: collision with root package name */
    public final boolean f13282t;

    /* renamed from: u, reason: collision with root package name */
    public final boolean f13283u;

    /* renamed from: v, reason: collision with root package name */
    public final boolean f13284v;

    /* renamed from: w, reason: collision with root package name */
    public C0087m f13285w;

    /* renamed from: y, reason: collision with root package name */
    public final V f13287y;

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f13264a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f13265b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f13266c = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f13267d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f13268e = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f13269f = new ArrayList();

    /* renamed from: g, reason: collision with root package name */
    public final HashMap f13270g = new HashMap();

    /* renamed from: h, reason: collision with root package name */
    public final ArrayList f13271h = new ArrayList();

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList f13272i = new ArrayList();
    public final ArrayList j = new ArrayList();

    /* renamed from: x, reason: collision with root package name */
    public final ArrayList f13286x = new ArrayList();

    /* renamed from: z, reason: collision with root package name */
    public final F3.f f13288z = new F3.f(19);

    /* renamed from: A, reason: collision with root package name */
    public final io.flutter.plugin.editing.a f13260A = new io.flutter.plugin.editing.a(24);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v32, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v34, types: [java.util.List] */
    public j0(Context context, String str, v.p pVar, InterfaceC1745e interfaceC1745e, D.b bVar) {
        ArrayList arrayList;
        int[] iArr;
        boolean z3;
        this.f13278p = false;
        this.f13279q = false;
        this.f13282t = false;
        this.f13283u = false;
        str.getClass();
        this.f13273k = str;
        interfaceC1745e.getClass();
        this.f13274l = interfaceC1745e;
        this.f13276n = new C1174q(18);
        this.f13287y = V.b(context);
        try {
            v.i b6 = pVar.b(str);
            this.f13275m = b6;
            Integer num = (Integer) b6.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
            this.f13277o = num != null ? num.intValue() : 2;
            int[] iArr2 = (int[]) b6.a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
            if (iArr2 != null) {
                for (int i6 : iArr2) {
                    if (i6 == 3) {
                        this.f13278p = true;
                    } else if (i6 == 6) {
                        this.f13279q = true;
                    } else if (Build.VERSION.SDK_INT >= 31 && i6 == 16) {
                        this.f13282t = true;
                    } else if (i6 == 1) {
                        this.f13283u = true;
                    }
                }
            }
            C0006d c0006d = new C0006d(this.f13275m);
            this.f13261B = c0006d;
            this.f13262C = new b0(this.f13275m);
            ArrayList arrayList2 = this.f13264a;
            int i7 = this.f13277o;
            boolean z4 = this.f13278p;
            boolean z6 = this.f13279q;
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            K0 k02 = new K0();
            N0 n02 = N0.PRIV;
            L0 l02 = L0.MAXIMUM;
            K0 d6 = AbstractC0025m0.d(n02, l02, k02, arrayList4, k02);
            N0 n03 = N0.JPEG;
            K0 d7 = AbstractC0025m0.d(n03, l02, d6, arrayList4, d6);
            N0 n04 = N0.YUV;
            K0 d8 = AbstractC0025m0.d(n04, l02, d7, arrayList4, d7);
            L0 l03 = L0.PREVIEW;
            AbstractC0025m0.v(n02, l03, d8, n03, l02);
            K0 e5 = AbstractC0025m0.e(arrayList4, d8);
            AbstractC0025m0.v(n04, l03, e5, n03, l02);
            K0 e6 = AbstractC0025m0.e(arrayList4, e5);
            AbstractC0025m0.v(n02, l03, e6, n02, l03);
            K0 e7 = AbstractC0025m0.e(arrayList4, e6);
            AbstractC0025m0.v(n02, l03, e7, n04, l03);
            K0 e8 = AbstractC0025m0.e(arrayList4, e7);
            AbstractC0025m0.v(n02, l03, e8, n04, l03);
            e8.a(P0.a(n03, l02));
            arrayList4.add(e8);
            arrayList3.addAll(arrayList4);
            if (i7 == 0 || i7 == 4 || i7 == 1 || i7 == 3) {
                ArrayList arrayList5 = new ArrayList();
                K0 k03 = new K0();
                k03.a(P0.a(n02, l03));
                L0 l04 = L0.RECORD;
                K0 d9 = AbstractC0025m0.d(n02, l04, k03, arrayList5, k03);
                AbstractC0025m0.v(n02, l03, d9, n04, l04);
                K0 e9 = AbstractC0025m0.e(arrayList5, d9);
                AbstractC0025m0.v(n04, l03, e9, n04, l04);
                K0 e10 = AbstractC0025m0.e(arrayList5, e9);
                AbstractC0025m0.v(n02, l03, e10, n02, l04);
                K0 d10 = AbstractC0025m0.d(n03, l04, e10, arrayList5, e10);
                AbstractC0025m0.v(n02, l03, d10, n04, l04);
                K0 d11 = AbstractC0025m0.d(n03, l04, d10, arrayList5, d10);
                AbstractC0025m0.v(n04, l03, d11, n04, l03);
                d11.a(P0.a(n03, l02));
                arrayList5.add(d11);
                arrayList3.addAll(arrayList5);
            }
            if (i7 == 1 || i7 == 3) {
                ArrayList arrayList6 = new ArrayList();
                K0 k04 = new K0();
                AbstractC0025m0.v(n02, l03, k04, n02, l02);
                K0 e11 = AbstractC0025m0.e(arrayList6, k04);
                AbstractC0025m0.v(n02, l03, e11, n04, l02);
                K0 e12 = AbstractC0025m0.e(arrayList6, e11);
                AbstractC0025m0.v(n04, l03, e12, n04, l02);
                K0 e13 = AbstractC0025m0.e(arrayList6, e12);
                AbstractC0025m0.v(n02, l03, e13, n02, l03);
                K0 d12 = AbstractC0025m0.d(n03, l02, e13, arrayList6, e13);
                L0 l05 = L0.VGA;
                AbstractC0025m0.v(n04, l05, d12, n02, l03);
                K0 d13 = AbstractC0025m0.d(n04, l02, d12, arrayList6, d12);
                AbstractC0025m0.v(n04, l05, d13, n04, l03);
                d13.a(P0.a(n04, l02));
                arrayList6.add(d13);
                arrayList3.addAll(arrayList6);
            }
            if (z4) {
                ArrayList arrayList7 = new ArrayList();
                K0 k05 = new K0();
                N0 n05 = N0.RAW;
                K0 d14 = AbstractC0025m0.d(n05, l02, k05, arrayList7, k05);
                AbstractC0025m0.v(n02, l03, d14, n05, l02);
                K0 e14 = AbstractC0025m0.e(arrayList7, d14);
                AbstractC0025m0.v(n04, l03, e14, n05, l02);
                K0 e15 = AbstractC0025m0.e(arrayList7, e14);
                AbstractC0025m0.v(n02, l03, e15, n02, l03);
                K0 d15 = AbstractC0025m0.d(n05, l02, e15, arrayList7, e15);
                AbstractC0025m0.v(n02, l03, d15, n04, l03);
                K0 d16 = AbstractC0025m0.d(n05, l02, d15, arrayList7, d15);
                AbstractC0025m0.v(n04, l03, d16, n04, l03);
                K0 d17 = AbstractC0025m0.d(n05, l02, d16, arrayList7, d16);
                AbstractC0025m0.v(n02, l03, d17, n03, l02);
                K0 d18 = AbstractC0025m0.d(n05, l02, d17, arrayList7, d17);
                AbstractC0025m0.v(n04, l03, d18, n03, l02);
                d18.a(P0.a(n05, l02));
                arrayList7.add(d18);
                arrayList3.addAll(arrayList7);
            }
            if (z6 && i7 == 0) {
                ArrayList arrayList8 = new ArrayList();
                K0 k06 = new K0();
                AbstractC0025m0.v(n02, l03, k06, n02, l02);
                K0 e16 = AbstractC0025m0.e(arrayList8, k06);
                AbstractC0025m0.v(n02, l03, e16, n04, l02);
                K0 e17 = AbstractC0025m0.e(arrayList8, e16);
                AbstractC0025m0.v(n04, l03, e17, n04, l02);
                arrayList8.add(e17);
                arrayList3.addAll(arrayList8);
            }
            if (i7 == 3) {
                ArrayList arrayList9 = new ArrayList();
                K0 k07 = new K0();
                k07.a(P0.a(n02, l03));
                L0 l06 = L0.VGA;
                AbstractC0025m0.v(n02, l06, k07, n04, l02);
                N0 n06 = N0.RAW;
                K0 d19 = AbstractC0025m0.d(n06, l02, k07, arrayList9, k07);
                AbstractC0025m0.v(n02, l03, d19, n02, l06);
                AbstractC0025m0.v(n03, l02, d19, n06, l02);
                arrayList9.add(d19);
                arrayList3.addAll(arrayList9);
            }
            arrayList2.addAll(arrayList3);
            C1174q c1174q = this.f13276n;
            String str2 = this.f13273k;
            if (((ExtraSupportedSurfaceCombinationsQuirk) c1174q.f10241H) == null) {
                arrayList = new ArrayList();
            } else {
                K0 k08 = ExtraSupportedSurfaceCombinationsQuirk.f5749a;
                String str3 = Build.DEVICE;
                if (!"heroqltevzw".equalsIgnoreCase(str3) && !"heroqltetmo".equalsIgnoreCase(str3)) {
                    if (!(!"google".equalsIgnoreCase(Build.BRAND) ? false : ExtraSupportedSurfaceCombinationsQuirk.f5751c.contains(Build.MODEL.toUpperCase(Locale.US))) && !ExtraSupportedSurfaceCombinationsQuirk.b()) {
                        arrayList = Collections.EMPTY_LIST;
                    } else {
                        arrayList = Collections.singletonList(ExtraSupportedSurfaceCombinationsQuirk.f5750b);
                    }
                } else {
                    ArrayList arrayList10 = new ArrayList();
                    arrayList = arrayList10;
                    if (str2.equals("1")) {
                        arrayList10.add(ExtraSupportedSurfaceCombinationsQuirk.f5749a);
                        arrayList = arrayList10;
                    }
                }
            }
            arrayList2.addAll(arrayList);
            if (this.f13282t) {
                ArrayList arrayList11 = this.f13265b;
                ArrayList arrayList12 = new ArrayList();
                K0 k09 = new K0();
                L0 l07 = L0.ULTRA_MAXIMUM;
                AbstractC0025m0.v(n04, l07, k09, n02, l03);
                L0 l08 = L0.RECORD;
                K0 d20 = AbstractC0025m0.d(n02, l08, k09, arrayList12, k09);
                AbstractC0025m0.v(n03, l07, d20, n02, l03);
                K0 d21 = AbstractC0025m0.d(n02, l08, d20, arrayList12, d20);
                N0 n07 = N0.RAW;
                AbstractC0025m0.v(n07, l07, d21, n02, l03);
                K0 d22 = AbstractC0025m0.d(n02, l08, d21, arrayList12, d21);
                AbstractC0025m0.v(n04, l07, d22, n02, l03);
                K0 d23 = AbstractC0025m0.d(n03, l02, d22, arrayList12, d22);
                AbstractC0025m0.v(n03, l07, d23, n02, l03);
                K0 d24 = AbstractC0025m0.d(n03, l02, d23, arrayList12, d23);
                AbstractC0025m0.v(n07, l07, d24, n02, l03);
                K0 d25 = AbstractC0025m0.d(n03, l02, d24, arrayList12, d24);
                AbstractC0025m0.v(n04, l07, d25, n02, l03);
                K0 d26 = AbstractC0025m0.d(n04, l02, d25, arrayList12, d25);
                AbstractC0025m0.v(n03, l07, d26, n02, l03);
                K0 d27 = AbstractC0025m0.d(n04, l02, d26, arrayList12, d26);
                AbstractC0025m0.v(n07, l07, d27, n02, l03);
                K0 d28 = AbstractC0025m0.d(n04, l02, d27, arrayList12, d27);
                AbstractC0025m0.v(n04, l07, d28, n02, l03);
                K0 d29 = AbstractC0025m0.d(n07, l02, d28, arrayList12, d28);
                AbstractC0025m0.v(n03, l07, d29, n02, l03);
                K0 d30 = AbstractC0025m0.d(n07, l02, d29, arrayList12, d29);
                AbstractC0025m0.v(n07, l07, d30, n02, l03);
                d30.a(P0.a(n07, l02));
                arrayList12.add(d30);
                arrayList11.addAll(arrayList12);
            }
            boolean hasSystemFeature = context.getPackageManager().hasSystemFeature("android.hardware.camera.concurrent");
            this.f13280r = hasSystemFeature;
            if (hasSystemFeature) {
                ArrayList arrayList13 = this.f13266c;
                ArrayList arrayList14 = new ArrayList();
                K0 k010 = new K0();
                L0 l09 = L0.S1440P_4_3;
                K0 d31 = AbstractC0025m0.d(n04, l09, k010, arrayList14, k010);
                K0 d32 = AbstractC0025m0.d(n02, l09, d31, arrayList14, d31);
                K0 d33 = AbstractC0025m0.d(n03, l09, d32, arrayList14, d32);
                L0 l010 = L0.S720P_16_9;
                AbstractC0025m0.v(n04, l010, d33, n03, l09);
                K0 e18 = AbstractC0025m0.e(arrayList14, d33);
                AbstractC0025m0.v(n02, l010, e18, n03, l09);
                K0 e19 = AbstractC0025m0.e(arrayList14, e18);
                AbstractC0025m0.v(n04, l010, e19, n04, l09);
                K0 e20 = AbstractC0025m0.e(arrayList14, e19);
                AbstractC0025m0.v(n04, l010, e20, n02, l09);
                K0 e21 = AbstractC0025m0.e(arrayList14, e20);
                AbstractC0025m0.v(n02, l010, e21, n04, l09);
                K0 e22 = AbstractC0025m0.e(arrayList14, e21);
                AbstractC0025m0.v(n02, l010, e22, n02, l09);
                arrayList14.add(e22);
                arrayList13.addAll(arrayList14);
            }
            if (c0006d.f235H) {
                ArrayList arrayList15 = this.f13271h;
                ArrayList arrayList16 = new ArrayList();
                K0 k011 = new K0();
                K0 d34 = AbstractC0025m0.d(n02, l02, k011, arrayList16, k011);
                K0 d35 = AbstractC0025m0.d(n04, l02, d34, arrayList16, d34);
                AbstractC0025m0.v(n02, l03, d35, n03, l02);
                K0 e23 = AbstractC0025m0.e(arrayList16, d35);
                AbstractC0025m0.v(n02, l03, e23, n04, l02);
                K0 e24 = AbstractC0025m0.e(arrayList16, e23);
                AbstractC0025m0.v(n04, l03, e24, n04, l02);
                K0 e25 = AbstractC0025m0.e(arrayList16, e24);
                e25.a(P0.a(n02, l03));
                L0 l011 = L0.RECORD;
                K0 d36 = AbstractC0025m0.d(n02, l011, e25, arrayList16, e25);
                AbstractC0025m0.v(n02, l03, d36, n02, l011);
                K0 d37 = AbstractC0025m0.d(n04, l011, d36, arrayList16, d36);
                AbstractC0025m0.v(n02, l03, d37, n02, l011);
                d37.a(P0.a(n03, l011));
                arrayList16.add(d37);
                arrayList15.addAll(arrayList16);
            }
            boolean d38 = h0.d(this.f13275m);
            this.f13281s = d38;
            if (d38 && Build.VERSION.SDK_INT >= 33) {
                ArrayList arrayList17 = this.j;
                ArrayList arrayList18 = new ArrayList();
                K0 k012 = new K0();
                L0 l012 = L0.S1440P_4_3;
                J0 j02 = J0.PREVIEW_VIDEO_STILL;
                k012.a(G0.a(n02, l012, j02));
                arrayList18.add(k012);
                K0 k013 = new K0();
                k013.a(G0.a(n04, l012, j02));
                arrayList18.add(k013);
                K0 k014 = new K0();
                L0 l013 = L0.RECORD;
                J0 j03 = J0.VIDEO_RECORD;
                k014.a(G0.a(n02, l013, j03));
                arrayList18.add(k014);
                K0 k015 = new K0();
                k015.a(G0.a(n04, l013, j03));
                arrayList18.add(k015);
                K0 k016 = new K0();
                J0 j04 = J0.STILL_CAPTURE;
                k016.a(G0.a(n03, l02, j04));
                arrayList18.add(k016);
                K0 k017 = new K0();
                k017.a(G0.a(n04, l02, j04));
                arrayList18.add(k017);
                K0 k018 = new K0();
                J0 j05 = J0.PREVIEW;
                k018.a(G0.a(n02, l03, j05));
                k018.a(G0.a(n03, l02, j04));
                K0 e26 = AbstractC0025m0.e(arrayList18, k018);
                e26.a(G0.a(n02, l03, j05));
                e26.a(G0.a(n04, l02, j04));
                K0 e27 = AbstractC0025m0.e(arrayList18, e26);
                e27.a(G0.a(n02, l03, j05));
                e27.a(G0.a(n02, l013, j03));
                K0 e28 = AbstractC0025m0.e(arrayList18, e27);
                e28.a(G0.a(n02, l03, j05));
                e28.a(G0.a(n04, l013, j03));
                K0 e29 = AbstractC0025m0.e(arrayList18, e28);
                e29.a(G0.a(n02, l03, j05));
                e29.a(G0.a(n04, l03, j05));
                K0 e30 = AbstractC0025m0.e(arrayList18, e29);
                e30.a(G0.a(n02, l03, j05));
                e30.a(G0.a(n02, l013, j03));
                e30.a(G0.a(n03, l013, j04));
                arrayList18.add(e30);
                K0 k019 = new K0();
                k019.a(G0.a(n02, l03, j05));
                k019.a(G0.a(n04, l013, j03));
                k019.a(G0.a(n03, l013, j04));
                arrayList18.add(k019);
                K0 k020 = new K0();
                k020.a(G0.a(n02, l03, j05));
                k020.a(G0.a(n04, l03, j05));
                k020.a(G0.a(n03, l02, j04));
                arrayList18.add(k020);
                arrayList17.addAll(arrayList18);
            }
            v.i iVar = this.f13275m;
            if (Build.VERSION.SDK_INT >= 33 && (iArr = (int[]) iVar.a(CameraCharacteristics.CONTROL_AVAILABLE_VIDEO_STABILIZATION_MODES)) != null && iArr.length != 0) {
                for (int i8 : iArr) {
                    if (i8 == 2) {
                        z3 = true;
                        break;
                    }
                }
            }
            z3 = false;
            this.f13284v = z3;
            if (z3 && Build.VERSION.SDK_INT >= 33) {
                ArrayList arrayList19 = this.f13267d;
                ArrayList arrayList20 = new ArrayList();
                K0 k021 = new K0();
                N0 n08 = N0.PRIV;
                L0 l014 = L0.S1440P_4_3;
                K0 d39 = AbstractC0025m0.d(n08, l014, k021, arrayList20, k021);
                N0 n09 = N0.YUV;
                K0 d40 = AbstractC0025m0.d(n09, l014, d39, arrayList20, d39);
                d40.a(P0.a(n08, l014));
                N0 n010 = N0.JPEG;
                L0 l015 = L0.MAXIMUM;
                K0 d41 = AbstractC0025m0.d(n010, l015, d40, arrayList20, d40);
                AbstractC0025m0.v(n09, l014, d41, n010, l015);
                K0 e31 = AbstractC0025m0.e(arrayList20, d41);
                AbstractC0025m0.v(n08, l014, e31, n09, l015);
                K0 e32 = AbstractC0025m0.e(arrayList20, e31);
                AbstractC0025m0.v(n09, l014, e32, n09, l015);
                K0 e33 = AbstractC0025m0.e(arrayList20, e32);
                L0 l016 = L0.PREVIEW;
                AbstractC0025m0.v(n08, l016, e33, n08, l014);
                K0 e34 = AbstractC0025m0.e(arrayList20, e33);
                AbstractC0025m0.v(n09, l016, e34, n08, l014);
                K0 e35 = AbstractC0025m0.e(arrayList20, e34);
                AbstractC0025m0.v(n08, l016, e35, n09, l014);
                K0 e36 = AbstractC0025m0.e(arrayList20, e35);
                AbstractC0025m0.v(n09, l016, e36, n09, l014);
                arrayList20.add(e36);
                arrayList19.addAll(arrayList20);
            }
            c();
            this.f13263D = bVar;
        } catch (C1821a e37) {
            throw new Exception(e37);
        }
    }

    public static Range d(Range range, int i6, Range[] rangeArr) {
        Range range2 = C0085l.f1337h;
        if (range2.equals(range) || rangeArr == null) {
            return range2;
        }
        Range range3 = new Range(Integer.valueOf(Math.min(((Integer) range.getLower()).intValue(), i6)), Integer.valueOf(Math.min(((Integer) range.getUpper()).intValue(), i6)));
        int length = rangeArr.length;
        int i7 = 0;
        for (int i8 = 0; i8 < length; i8++) {
            Range range4 = rangeArr[i8];
            Objects.requireNonNull(range4);
            if (i6 >= ((Integer) range4.getLower()).intValue()) {
                if (range2.equals(C0085l.f1337h)) {
                    range2 = range4;
                }
                if (range4.equals(range3)) {
                    return range4;
                }
                try {
                    int i9 = i(range4.intersect(range3));
                    if (i7 == 0) {
                        i7 = i9;
                    } else {
                        if (i9 >= i7) {
                            double i10 = i(range2.intersect(range3));
                            double i11 = i(range4.intersect(range3));
                            double i12 = i11 / i(range4);
                            double i13 = i10 / i(range2);
                            i7 = i11 <= i10 ? i(range3.intersect(range2)) : i(range3.intersect(range2));
                        }
                        range4 = range2;
                    }
                } catch (IllegalArgumentException unused) {
                    if (i7 == 0) {
                        if (h(range4, range3) >= h(range2, range3)) {
                            if (h(range4, range3) == h(range2, range3)) {
                                if (((Integer) range4.getLower()).intValue() <= ((Integer) range2.getUpper()).intValue() && i(range4) >= i(range2)) {
                                }
                            }
                        }
                    }
                }
                range2 = range4;
            }
        }
        return range2;
    }

    public static Size f(StreamConfigurationMap streamConfigurationMap, int i6, boolean z3, Rational rational) {
        Size[] sizeArr;
        Size[] highResolutionOutputSizes;
        try {
            if (i6 == 34) {
                sizeArr = streamConfigurationMap.getOutputSizes(SurfaceTexture.class);
            } else {
                sizeArr = streamConfigurationMap.getOutputSizes(i6);
            }
        } catch (Throwable unused) {
            sizeArr = null;
        }
        if (sizeArr != null && sizeArr.length != 0) {
            if (rational != null) {
                ArrayList arrayList = new ArrayList();
                for (Size size : sizeArr) {
                    if (I.b.a(rational, size)) {
                        arrayList.add(size);
                    }
                }
                if (!arrayList.isEmpty()) {
                    sizeArr = (Size[]) arrayList.toArray(new Size[0]);
                }
            }
            if (sizeArr != null || sizeArr.length == 0) {
                return null;
            }
            I.c cVar = new I.c(false);
            Size size2 = (Size) Collections.max(Arrays.asList(sizeArr), cVar);
            Size size3 = O.a.f2273a;
            if (z3 && (highResolutionOutputSizes = streamConfigurationMap.getHighResolutionOutputSizes(i6)) != null && highResolutionOutputSizes.length > 0) {
                size3 = (Size) Collections.max(Arrays.asList(highResolutionOutputSizes), cVar);
            }
            return (Size) Collections.max(Arrays.asList(size2, size3), cVar);
        }
        sizeArr = null;
        if (sizeArr != null) {
        }
        return null;
    }

    public static int h(Range range, Range range2) {
        boolean z3;
        if (!range.contains((Range) range2.getUpper()) && !range.contains((Range) range2.getLower())) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbstractC1394c.f("Ranges must not intersect", z3);
        if (((Integer) range.getLower()).intValue() > ((Integer) range2.getUpper()).intValue()) {
            return ((Integer) range.getLower()).intValue() - ((Integer) range2.getUpper()).intValue();
        }
        return ((Integer) range2.getLower()).intValue() - ((Integer) range.getUpper()).intValue();
    }

    public static int i(Range range) {
        return (((Integer) range.getUpper()).intValue() - ((Integer) range.getLower()).intValue()) + 1;
    }

    public static Range m(Range range, Range range2, boolean z3) {
        boolean z4;
        Range range3 = C0085l.f1337h;
        if (range3.equals(range2) && range3.equals(range)) {
            return range3;
        }
        if (range3.equals(range2)) {
            return range;
        }
        if (range3.equals(range)) {
            return range2;
        }
        if (z3) {
            if (range == range2) {
                z4 = true;
            } else {
                z4 = false;
            }
            AbstractC1394c.f("All targetFrameRate should be the same if strict fps is required", z4);
            return range;
        }
        try {
            return range2.intersect(range);
        } catch (IllegalArgumentException unused) {
            return range2;
        }
    }

    public final boolean a(C1744d c1744d, List list, Map map, List list2, List list3) {
        List list4;
        Size size;
        D.g gVar;
        Range range;
        String sb;
        boolean z3 = c1744d.f13230d;
        boolean z4 = c1744d.f13234h;
        HashMap hashMap = this.f13270g;
        if (hashMap.containsKey(c1744d)) {
            list4 = (List) hashMap.get(c1744d);
        } else {
            ArrayList arrayList = new ArrayList();
            int i6 = c1744d.f13227a;
            if (z4) {
                ArrayList arrayList2 = this.f13269f;
                if (arrayList2.isEmpty()) {
                    ArrayList arrayList3 = new ArrayList();
                    N0 n02 = N0.PRIV;
                    L0 l02 = L0.S1080P_16_9;
                    arrayList3.add(new K0(P0.a(n02, l02)));
                    L0 l03 = L0.S720P_16_9;
                    arrayList3.add(new K0(P0.a(n02, l03)));
                    L0 l04 = L0.MAXIMUM_16_9;
                    arrayList3.addAll(AbstractC0183c8.a(l02, l04));
                    L0 l05 = L0.UHD;
                    arrayList3.addAll(AbstractC0183c8.a(l02, l05));
                    arrayList3.addAll(AbstractC0183c8.a(l02, L0.S1440P_16_9));
                    arrayList3.addAll(AbstractC0183c8.a(l02, l02));
                    arrayList3.addAll(AbstractC0183c8.a(l03, l04));
                    arrayList3.addAll(AbstractC0183c8.a(l03, l05));
                    arrayList3.addAll(AbstractC0183c8.a(l03, l02));
                    L0 l06 = L0.X_VGA;
                    L0 l07 = L0.MAXIMUM_4_3;
                    arrayList3.addAll(AbstractC0183c8.a(l06, l07));
                    arrayList3.addAll(AbstractC0183c8.a(L0.S1080P_4_3, l07));
                    arrayList2.addAll(arrayList3);
                }
                arrayList.addAll(arrayList2);
            } else if (c1744d.f13231e) {
                ArrayList arrayList4 = this.f13272i;
                if (arrayList4.isEmpty()) {
                    ArrayList arrayList5 = new ArrayList();
                    K0 k02 = new K0();
                    N0 n03 = N0.JPEG_R;
                    L0 l08 = L0.MAXIMUM;
                    K0 d6 = AbstractC0025m0.d(n03, l08, k02, arrayList5, k02);
                    AbstractC0025m0.v(N0.PRIV, L0.PREVIEW, d6, n03, l08);
                    arrayList5.add(d6);
                    arrayList4.addAll(arrayList5);
                }
                if (i6 == 0) {
                    arrayList.addAll(arrayList4);
                }
            } else if (c1744d.f13232f) {
                ArrayList arrayList6 = this.f13268e;
                if (arrayList6.isEmpty()) {
                    b0 b0Var = this.f13262C;
                    if (((Boolean) b0Var.f13218b.getValue()).booleanValue()) {
                        arrayList6.clear();
                        Size size2 = (Size) b0Var.f13219c.getValue();
                        if (size2 != null) {
                            C0087m l4 = l(34);
                            ArrayList arrayList7 = new ArrayList();
                            J0 j02 = P0.f1203e;
                            G5.i.f("surfaceSizeDefinition", l4);
                            P0 b6 = G0.b(34, size2, l4, 0, M0.CAPTURE_SESSION_TABLES, P0.f1203e);
                            K0 k03 = new K0();
                            k03.a(b6);
                            arrayList7.add(k03);
                            K0 k04 = new K0();
                            k04.a(b6);
                            k04.a(b6);
                            arrayList7.add(k04);
                            arrayList6.addAll(arrayList7);
                        }
                    }
                }
                arrayList.addAll(arrayList6);
            } else {
                int i7 = c1744d.f13229c;
                if (i7 == 8) {
                    if (i6 != 1) {
                        ArrayList arrayList8 = this.f13264a;
                        if (i6 != 2) {
                            if (z3) {
                                arrayList8 = this.f13267d;
                            }
                            arrayList.addAll(arrayList8);
                        } else {
                            arrayList.addAll(this.f13265b);
                            arrayList.addAll(arrayList8);
                        }
                    } else {
                        arrayList = this.f13266c;
                    }
                } else if (i7 == 10 && i6 == 0) {
                    arrayList.addAll(this.f13271h);
                }
            }
            hashMap.put(c1744d, arrayList);
            list4 = arrayList;
        }
        Iterator it = list4.iterator();
        int i8 = 0;
        boolean z6 = false;
        while (it.hasNext()) {
            if (((K0) it.next()).c(list) != null) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (z6) {
                break;
            }
        }
        if (z6 && z4) {
            Range range2 = c1744d.f13235i;
            F0 f02 = new F0();
            while (i8 < list.size()) {
                P0 p02 = (P0) list.get(i8);
                C0087m l6 = l(p02.f1210d);
                int i9 = p02.f1210d;
                G5.i.f("definition", l6);
                HashMap hashMap2 = l6.f1352f;
                L0 l09 = p02.f1208b;
                switch (O0.f1201a[l09.ordinal()]) {
                    case 1:
                        size = l6.f1349c;
                        break;
                    case 2:
                        size = l6.f1351e;
                        break;
                    case 3:
                        size = (Size) hashMap2.get(Integer.valueOf(i9));
                        break;
                    case 4:
                        size = (Size) hashMap2.get(Integer.valueOf(i9));
                        break;
                    case 5:
                        size = (Size) hashMap2.get(Integer.valueOf(i9));
                        break;
                    case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                        size = (Size) l6.f1355i.get(Integer.valueOf(i9));
                        break;
                    case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                        throw new IllegalStateException("Not supported config size");
                    default:
                        size = l09.b();
                        break;
                }
                G5.i.c(size);
                W0 w02 = (W0) list2.get(((Integer) list3.get(i8)).intValue());
                B.E e5 = (B.E) map.get(p02);
                Objects.requireNonNull(e5);
                G5.i.f("<this>", w02);
                H.Y y2 = new H.Y(size, w02.A());
                D.g.Companion.getClass();
                int i10 = D.d.f735a[w02.m().ordinal()];
                boolean z7 = z3;
                if (i10 != 1) {
                    if (i10 != 2) {
                        if (i10 != 3) {
                            if (i10 != 4) {
                                gVar = D.g.UNDEFINED;
                            } else {
                                gVar = D.g.STREAM_SHARING;
                            }
                        } else {
                            gVar = D.g.VIDEO_CAPTURE;
                        }
                    } else {
                        gVar = D.g.PREVIEW;
                    }
                } else {
                    gVar = D.g.IMAGE_CAPTURE;
                }
                Class a6 = gVar.a();
                if (a6 != null) {
                    y2.j = a6;
                }
                B0 d7 = B0.d(w02, size);
                B.w0 w0Var = d7.f1134b;
                d7.b(y2, e5, -1);
                if (C0085l.f1337h.equals(range2)) {
                    range = E.c.f770d;
                } else {
                    range = range2;
                }
                w0Var.getClass();
                ((C0090n0) w0Var.f328Q).r(H.S.j, range);
                if (z7) {
                    w0Var.getClass();
                    ((C0090n0) w0Var.f328Q).r(W0.f1241E, 2);
                }
                f02.a(d7.c());
                boolean c6 = f02.c();
                StringBuilder sb2 = new StringBuilder("Cannot create a combined SessionConfig for feature combo after adding ");
                sb2.append(w02);
                sb2.append(" with ");
                sb2.append(p02);
                sb2.append(" due to [");
                if (!f02.f1149m) {
                    sb = "Template is not set";
                } else {
                    sb = f02.f1148l.toString();
                }
                sb2.append(sb);
                sb2.append("]; surfaceConfigList = ");
                sb2.append(list);
                sb2.append(", featureSettings = ");
                sb2.append(c1744d);
                sb2.append(", newUseCaseConfigs = ");
                sb2.append(list2);
                AbstractC1394c.f(sb2.toString(), c6);
                i8++;
                z3 = z7;
            }
            H.G0 b7 = f02.b();
            boolean b8 = this.f13263D.b(b7);
            Iterator it2 = b7.b().iterator();
            while (it2.hasNext()) {
                ((H.Y) it2.next()).a();
            }
            return b8;
        }
        return z6;
    }

    public final C1744d b(int i6, boolean z3, HashMap hashMap, boolean z4, boolean z6, boolean z7, boolean z8, boolean z9, Range range, boolean z10) {
        int i7;
        Range range2;
        Range range3;
        Iterator it = hashMap.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                i7 = 8;
                break;
            }
            if (((B.E) it.next()).f114b == 10) {
                i7 = 10;
                break;
            }
        }
        String str = "CONCURRENT_CAMERA";
        String str2 = this.f13273k;
        if (i6 != 0 && z6) {
            if (i6 != 1) {
                str = i6 != 2 ? "DEFAULT" : "ULTRA_HIGH_RESOLUTION_CAMERA";
            }
            throw new IllegalArgumentException("Camera device id is " + str2 + ". Ultra HDR is not currently supported in " + str + " camera mode.");
        }
        if (i6 != 0 && i7 == 10) {
            if (i6 != 1) {
                str = i6 != 2 ? "DEFAULT" : "ULTRA_HIGH_RESOLUTION_CAMERA";
            }
            throw new IllegalArgumentException("Camera device id is " + str2 + ". 10 bit dynamic range is not currently supported in " + str + " camera mode.");
        }
        if (i6 != 0 && z8) {
            if (i6 != 1) {
                str = i6 != 2 ? "DEFAULT" : "ULTRA_HIGH_RESOLUTION_CAMERA";
            }
            throw new IllegalArgumentException("Camera device id is " + str2 + ". Feature combination query is not currently supported in " + str + " camera mode.");
        }
        if (z7 && z8) {
            throw new IllegalArgumentException("High-speed session is not supported with feature combination");
        }
        if (z7 && !((Boolean) this.f13262C.f13218b.getValue()).booleanValue()) {
            throw new IllegalArgumentException("High-speed session is not supported on this device.");
        }
        if (z8) {
            range2 = range;
            if (range2 == C0085l.f1337h && z9) {
                range3 = E.c.f770d;
                return new C1744d(i6, z3, i7, z4, z6, z7, z8, z9, range3, z10);
            }
        } else {
            range2 = range;
        }
        range3 = range2;
        return new C1744d(i6, z3, i7, z4, z6, z7, z8, z9, range3, z10);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0028, code lost:
    
        r2 = new android.util.Size(r8.videoFrameWidth, r8.videoFrameHeight);
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0036, code lost:
    
        if (r2 != null) goto L14;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c() {
        Size[] sizeArr;
        Size size;
        Size size2;
        Size e5 = this.f13287y.e();
        Size size3 = null;
        int i6 = 0;
        try {
            int parseInt = Integer.parseInt(this.f13273k);
            InterfaceC1745e interfaceC1745e = this.f13274l;
            int[] iArr = {1, 13, 10, 8, 12, 6, 5, 4};
            int i7 = 0;
            while (true) {
                if (i7 < 8) {
                    int i8 = iArr[i7];
                    if (interfaceC1745e.f(parseInt, i8) && (r8 = interfaceC1745e.e(parseInt, i8)) != null) {
                        break;
                    } else {
                        i7++;
                    }
                } else {
                    size = null;
                    break;
                }
            }
        } catch (NumberFormatException unused) {
        }
        if (sizeArr != null) {
            Arrays.sort(sizeArr, new I.c(true));
            int length = sizeArr.length;
            while (true) {
                if (i6 >= length) {
                    break;
                }
                Size size4 = sizeArr[i6];
                int width = size4.getWidth();
                Size size5 = O.a.f2277e;
                if (width <= size5.getWidth() && size4.getHeight() <= size5.getHeight()) {
                    size3 = size4;
                    break;
                }
                i6++;
            }
        }
        if (size3 == null) {
            size2 = size3;
            this.f13285w = new C0087m(O.a.f2274b, new HashMap(), e5, new HashMap(), size2, new HashMap(), new HashMap(), new HashMap(), new HashMap());
            return;
        } else {
            size = O.a.f2275c;
            size2 = size;
            this.f13285w = new C0087m(O.a.f2274b, new HashMap(), e5, new HashMap(), size2, new HashMap(), new HashMap(), new HashMap(), new HashMap());
            return;
        }
        try {
            sizeArr = ((StreamConfigurationMap) ((io.flutter.plugin.editing.a) this.f13275m.c().f13680a).f7823L).getOutputSizes(MediaRecorder.class);
        } catch (Throwable unused2) {
            sizeArr = null;
        }
        if (sizeArr != null) {
        }
        if (size3 == null) {
        }
    }

    public final int e(int i6, Size size, boolean z3) {
        boolean z4;
        long j;
        if (z3 && i6 != 34) {
            z4 = false;
        } else {
            z4 = true;
        }
        List list = null;
        AbstractC1394c.f(null, z4);
        if (z3) {
            b0 b0Var = this.f13262C;
            b0Var.getClass();
            G5.i.f("size", size);
            List c6 = b0Var.c(size);
            if (!c6.isEmpty()) {
                list = c6;
            }
            if (list == null) {
                E1.x.m("HighSpeedResolver", "No supported high speed  fps for " + size);
                return 0;
            }
            Iterator it = list.iterator();
            if (it.hasNext()) {
                Integer num = (Integer) ((Range) it.next()).getUpper();
                while (it.hasNext()) {
                    Integer num2 = (Integer) ((Range) it.next()).getUpper();
                    if (num.compareTo(num2) < 0) {
                        num = num2;
                    }
                }
                G5.i.e("maxOf(...)", num);
                return num.intValue();
            }
            throw new NoSuchElementException();
        }
        v.u c7 = this.f13275m.c();
        Objects.requireNonNull(c7);
        try {
            j = ((StreamConfigurationMap) ((io.flutter.plugin.editing.a) c7.f13680a).f7823L).getOutputMinFrameDuration(i6, size);
        } catch (RuntimeException e5) {
            E1.x.n("StreamConfigurationMapCompat", "Failed to get min frame duration for format = " + i6 + " and size = " + size, e5);
            j = 0L;
        }
        if (j <= 0) {
            if (this.f13283u) {
                E1.x.m("SupportedSurfaceCombination", "minFrameDuration: " + j + " is invalid for imageFormat = " + i6 + ", size = " + size);
                return 0;
            }
            return Integer.MAX_VALUE;
        }
        return (int) (1.0E9d / j);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x00bf, code lost:
    
        if (r2 == false) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00c7, code lost:
    
        if (u.h0.a(r10.f13275m, r0) == false) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00c9, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0016, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List g(C1744d c1744d, List list, HashMap hashMap, HashMap hashMap2) {
        List list2;
        Y0 y02;
        C0075g c0075g = h0.f13252a;
        if (c1744d.f13227a == 0 && c1744d.f13229c == 8 && !c1744d.f13232f) {
            Iterator it = this.j.iterator();
            while (it.hasNext()) {
                List c6 = ((K0) it.next()).c(list);
                if (c6 != null) {
                    C0075g c0075g2 = h0.f13252a;
                    int size = c6.size();
                    boolean z3 = false;
                    int i6 = 0;
                    while (true) {
                        if (i6 < size) {
                            long a6 = ((P0) c6.get(i6)).f1209c.a();
                            if (hashMap.containsKey(Integer.valueOf(i6))) {
                                C0071e c0071e = (C0071e) hashMap.get(Integer.valueOf(i6));
                                G5.i.c(c0071e);
                                List list3 = c0071e.f1293e;
                                if (list3.size() == 1) {
                                    y02 = (Y0) list3.get(0);
                                } else {
                                    y02 = Y0.STREAM_SHARING;
                                }
                                G5.i.c(y02);
                                if (!h0.c(y02, a6, list3)) {
                                    break;
                                }
                                i6++;
                            } else if (hashMap2.containsKey(Integer.valueOf(i6))) {
                                Object obj = hashMap2.get(Integer.valueOf(i6));
                                G5.i.c(obj);
                                W0 w02 = (W0) obj;
                                Y0 m6 = w02.m();
                                G5.i.e("getCaptureType(...)", m6);
                                if (w02.m() == Y0.STREAM_SHARING) {
                                    list2 = (List) ((T.f) w02).b(T.f.f4181L);
                                    G5.i.e("getCaptureTypes(...)", list2);
                                } else {
                                    list2 = t5.p.f13078H;
                                }
                                if (!h0.c(m6, a6, list2)) {
                                    break;
                                }
                                i6++;
                            } else {
                                throw new AssertionError("SurfaceConfig does not map to any use case");
                            }
                        } else {
                            z3 = true;
                            break;
                        }
                    }
                }
            }
            return null;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r0v59, types: [java.util.Set] */
    public final Q0 j(int i6, ArrayList arrayList, HashMap hashMap, boolean z3, boolean z4, boolean z6) {
        boolean z7;
        HashMap hashMap2;
        boolean z8;
        boolean z9;
        i0 i0Var;
        Iterator it;
        HashMap hashMap3;
        ArrayList arrayList2;
        Set set;
        LinkedHashSet linkedHashSet;
        B.E e5;
        B.E e6;
        String str;
        boolean z10;
        B.E e7 = B.E.f106c;
        B.E e8 = B.E.f108e;
        V v6 = this.f13287y;
        v6.f13173b = v6.a();
        if (this.f13285w == null) {
            c();
        } else {
            Size e9 = this.f13287y.e();
            C0087m c0087m = this.f13285w;
            this.f13285w = new C0087m(c0087m.f1347a, c0087m.f1348b, e9, c0087m.f1350d, c0087m.f1351e, c0087m.f1352f, c0087m.f1353g, c0087m.f1354h, c0087m.f1355i);
        }
        Set keySet = hashMap.keySet();
        Range range = b0.f13216e;
        G5.i.f("newUseCaseConfigs", keySet);
        ArrayList arrayList3 = new ArrayList(AbstractC1731j.f(arrayList));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList3.add(Integer.valueOf(((C0071e) it2.next()).f1295g));
        }
        ArrayList arrayList4 = new ArrayList(AbstractC1731j.f(keySet));
        Iterator it3 = keySet.iterator();
        while (it3.hasNext()) {
            Integer num = (Integer) ((W0) it3.next()).h(W0.f1250y, 0);
            num.intValue();
            arrayList4.add(num);
        }
        ArrayList t6 = AbstractC1729h.t(arrayList3, arrayList4);
        if (!t6.isEmpty()) {
            Iterator it4 = t6.iterator();
            while (it4.hasNext()) {
                if (((Number) it4.next()).intValue() == 1) {
                    z7 = true;
                    break;
                }
            }
        }
        z7 = false;
        if (z7 && !t6.isEmpty()) {
            Iterator it5 = t6.iterator();
            while (it5.hasNext()) {
                if (((Number) it5.next()).intValue() != 1) {
                    throw new IllegalArgumentException("All sessionTypes should be high-speed when any of them is high-speed");
                }
            }
        }
        if (z7) {
            b0 b0Var = this.f13262C;
            b0Var.getClass();
            List a6 = b0.a(AbstractC1729h.x(hashMap.values()));
            ArrayList arrayList5 = new ArrayList();
            for (Object obj : a6) {
                if (((List) b0Var.f13220d.getValue()).contains((Size) obj)) {
                    arrayList5.add(obj);
                }
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(t5.s.c(hashMap.size()));
            for (Map.Entry entry : hashMap.entrySet()) {
                Object key = entry.getKey();
                List list = (List) entry.getValue();
                ArrayList arrayList6 = new ArrayList();
                for (Object obj2 : list) {
                    if (arrayList5.contains((Size) obj2)) {
                        arrayList6.add(obj2);
                    }
                }
                linkedHashMap.put(key, arrayList6);
            }
            hashMap2 = linkedHashMap;
        } else {
            hashMap2 = hashMap;
        }
        ArrayList arrayList7 = new ArrayList(hashMap2.keySet());
        ArrayList arrayList8 = new ArrayList();
        ArrayList arrayList9 = new ArrayList();
        Iterator it6 = arrayList7.iterator();
        while (it6.hasNext()) {
            Integer num2 = (Integer) ((W0) it6.next()).h(W0.f1249x, 0);
            num2.intValue();
            if (!arrayList9.contains(num2)) {
                arrayList9.add(num2);
            }
        }
        Collections.sort(arrayList9);
        Collections.reverse(arrayList9);
        Iterator it7 = arrayList9.iterator();
        while (it7.hasNext()) {
            int intValue = ((Integer) it7.next()).intValue();
            Iterator it8 = arrayList7.iterator();
            while (it8.hasNext()) {
                W0 w02 = (W0) it8.next();
                if (intValue == ((Integer) w02.h(W0.f1249x, 0)).intValue()) {
                    arrayList8.add(Integer.valueOf(arrayList7.indexOf(w02)));
                }
            }
        }
        C0006d c0006d = this.f13261B;
        w.c cVar = (w.c) c0006d.f237M;
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        Iterator it9 = arrayList.iterator();
        while (it9.hasNext()) {
            linkedHashSet2.add(((C0071e) it9.next()).f1292d);
        }
        Set a7 = ((w.b) cVar.f13853a).a();
        HashSet hashSet = new HashSet(a7);
        Iterator it10 = linkedHashSet2.iterator();
        while (it10.hasNext()) {
            C0006d.l(hashSet, (B.E) it10.next(), cVar);
        }
        ArrayList arrayList10 = new ArrayList();
        ArrayList arrayList11 = new ArrayList();
        ArrayList arrayList12 = new ArrayList();
        Iterator it11 = arrayList8.iterator();
        while (it11.hasNext()) {
            W0 w03 = (W0) arrayList7.get(((Integer) it11.next()).intValue());
            ArrayList arrayList13 = arrayList8;
            B.E e10 = (B.E) w03.h(InterfaceC0074f0.f1312i, e7);
            e10.getClass();
            if (e10.equals(e7)) {
                arrayList12.add(w03);
                z10 = z7;
            } else {
                z10 = z7;
                int i7 = e10.f113a;
                int i8 = e10.f114b;
                if (i7 != 2 && ((i7 == 0 || i8 != 0) && (i7 != 0 || i8 == 0))) {
                    arrayList10.add(w03);
                } else {
                    arrayList11.add(w03);
                }
            }
            arrayList8 = arrayList13;
            z7 = z10;
        }
        ArrayList arrayList14 = arrayList8;
        boolean z11 = z7;
        HashMap hashMap4 = new HashMap();
        LinkedHashSet linkedHashSet3 = new LinkedHashSet();
        ArrayList arrayList15 = new ArrayList();
        arrayList15.addAll(arrayList10);
        arrayList15.addAll(arrayList11);
        arrayList15.addAll(arrayList12);
        Iterator it12 = arrayList15.iterator();
        while (it12.hasNext()) {
            W0 w04 = (W0) it12.next();
            B.E e11 = (B.E) w04.h(InterfaceC0074f0.f1312i, e7);
            e11.getClass();
            String str2 = (String) w04.b(L.l.f1741K);
            B.E e12 = e7;
            B.E e13 = B.E.f107d;
            if (e11.b()) {
                if (hashSet.contains(e11)) {
                    it = it12;
                    linkedHashSet = linkedHashSet2;
                    set = a7;
                    e5 = e11;
                    hashMap3 = hashMap2;
                    arrayList2 = arrayList7;
                } else {
                    it = it12;
                    linkedHashSet = linkedHashSet2;
                    set = a7;
                    hashMap3 = hashMap2;
                    arrayList2 = arrayList7;
                    e5 = null;
                }
            } else {
                it = it12;
                int i9 = e11.f113a;
                hashMap3 = hashMap2;
                int i10 = e11.f114b;
                if (i9 == 1 && i10 == 0) {
                    if (hashSet.contains(e13)) {
                        e5 = e13;
                        linkedHashSet = linkedHashSet2;
                        set = a7;
                        arrayList2 = arrayList7;
                    } else {
                        linkedHashSet = linkedHashSet2;
                        set = a7;
                        arrayList2 = arrayList7;
                        e5 = null;
                    }
                } else {
                    B.E d6 = C0006d.d(e11, linkedHashSet2, hashSet);
                    arrayList2 = arrayList7;
                    set = a7;
                    linkedHashSet = linkedHashSet2;
                    if (d6 != null) {
                        E1.x.a("DynamicRangeResolver", "Resolved dynamic range for use case " + str2 + " from existing attached surface.\n" + e11 + "\n->\n" + d6);
                    } else {
                        d6 = C0006d.d(e11, linkedHashSet3, hashSet);
                        if (d6 != null) {
                            E1.x.a("DynamicRangeResolver", "Resolved dynamic range for use case " + str2 + " from concurrently bound use case.\n" + e11 + "\n->\n" + d6);
                        } else if (C0006d.b(e11, e13, hashSet)) {
                            E1.x.a("DynamicRangeResolver", "Resolved dynamic range for use case " + str2 + " to no compatible HDR dynamic ranges.\n" + e11 + "\n->\n" + e13);
                            e5 = e13;
                        } else {
                            if (i9 == 2 && (i10 == 10 || i10 == 0)) {
                                LinkedHashSet linkedHashSet4 = new LinkedHashSet();
                                if (Build.VERSION.SDK_INT >= 33) {
                                    e6 = AbstractC1353a.f((v.i) c0006d.f236L);
                                    if (e6 != null) {
                                        linkedHashSet4.add(e6);
                                    }
                                } else {
                                    e6 = null;
                                }
                                linkedHashSet4.add(e8);
                                d6 = C0006d.d(e11, linkedHashSet4, hashSet);
                                if (d6 != null) {
                                    if (d6.equals(e6)) {
                                        str = "recommended";
                                    } else {
                                        str = "required";
                                    }
                                    E1.x.a("DynamicRangeResolver", "Resolved dynamic range for use case " + str2 + " from " + str + " 10-bit supported dynamic range.\n" + e11 + "\n->\n" + d6);
                                }
                            }
                            Iterator it13 = hashSet.iterator();
                            while (it13.hasNext()) {
                                B.E e14 = (B.E) it13.next();
                                Iterator it14 = it13;
                                AbstractC1394c.f("Candidate dynamic range must be fully specified.", e14.b());
                                if (e14.equals(e13) || !C0006d.a(e11, e14)) {
                                    it13 = it14;
                                } else {
                                    E1.x.a("DynamicRangeResolver", "Resolved dynamic range for use case " + str2 + " from validated dynamic range constraints or supported HDR dynamic ranges.\n" + e11 + "\n->\n" + e14);
                                    e5 = e14;
                                    break;
                                }
                            }
                            e5 = null;
                        }
                    }
                    e5 = d6;
                }
            }
            if (e5 != null) {
                C0006d.l(hashSet, e5, cVar);
                hashMap4.put(w04, e5);
                ?? r02 = linkedHashSet;
                if (!r02.contains(e5)) {
                    linkedHashSet3.add(e5);
                }
                linkedHashSet2 = r02;
                e7 = e12;
                it12 = it;
                hashMap2 = hashMap3;
                arrayList7 = arrayList2;
                a7 = set;
            } else {
                throw new IllegalArgumentException("Unable to resolve supported dynamic range. The dynamic range may not be supported on the device or may not be allowed concurrently with other attached use cases.\nUse case:\n  " + ((String) w04.b(L.l.f1741K)) + "\nRequested dynamic range:\n  " + e11 + "\nSupported dynamic ranges:\n  " + TextUtils.join("\n  ", set) + "\nConstrained set of concurrent dynamic ranges:\n  " + TextUtils.join("\n  ", hashSet));
            }
        }
        HashMap hashMap5 = hashMap2;
        ArrayList arrayList16 = arrayList7;
        E1.x.a("SupportedSurfaceCombination", "resolvedDynamicRanges = " + hashMap4);
        Iterator it15 = arrayList.iterator();
        while (true) {
            if (it15.hasNext()) {
                if (((C0071e) it15.next()).f1290b == 4101) {
                    break;
                }
            } else {
                Iterator it16 = hashMap5.keySet().iterator();
                while (it16.hasNext()) {
                    if (((W0) it16.next()).A() == 4101) {
                    }
                }
                z8 = false;
            }
        }
        z8 = true;
        Iterator it17 = arrayList.iterator();
        Boolean bool = null;
        while (it17.hasNext()) {
            boolean z12 = ((C0071e) it17.next()).f1297i;
            if (bool != null && bool.booleanValue() != z12) {
                throw new IllegalStateException("All isStrictFpsRequired should be the same");
            }
            bool = Boolean.valueOf(z12);
        }
        Iterator it18 = arrayList16.iterator();
        while (it18.hasNext()) {
            Boolean bool2 = (Boolean) ((W0) it18.next()).h(W0.f1237A, Boolean.FALSE);
            Objects.requireNonNull(bool2);
            boolean booleanValue = bool2.booleanValue();
            if (bool != null && bool.booleanValue() != booleanValue) {
                throw new IllegalStateException("All isStrictFpsRequired should be the same");
            }
            bool = bool2;
        }
        if (bool != null) {
            z9 = bool.booleanValue();
        } else {
            z9 = false;
        }
        Range range2 = C0085l.f1337h;
        Iterator it19 = arrayList.iterator();
        while (it19.hasNext()) {
            range2 = m(((C0071e) it19.next()).f1296h, range2, z9);
        }
        Iterator it20 = arrayList14.iterator();
        Range range3 = range2;
        while (it20.hasNext()) {
            Range range4 = (Range) ((W0) arrayList16.get(((Integer) it20.next()).intValue())).h(W0.f1251z, C0085l.f1337h);
            Objects.requireNonNull(range4);
            range3 = m(range4, range3, z9);
        }
        if (z3 && !this.f13284v && z6) {
            throw new IllegalArgumentException("Preview stabilization is not supported by the camera.");
        }
        C1744d b6 = b(i6, z4, hashMap4, z3, z8, z11, z6, false, range3, z9);
        Collection values = hashMap4.values();
        if (!z6) {
            i0Var = i0.WITHOUT_FEATURE_COMBO;
        } else {
            ?? contains = values.contains(e8);
            int i11 = contains;
            if (range3 != null) {
                i11 = contains;
                if (((Integer) range3.getUpper()).intValue() == 60) {
                    i11 = contains + 1;
                }
            }
            if (z3) {
                i11++;
            }
            if (z8) {
                i11++;
            }
            if (i11 > 1) {
                i0Var = i0.WITH_FEATURE_COMBO;
            } else if (i11 == 1) {
                i0Var = i0.WITHOUT_FEATURE_COMBO_FIRST_AND_THEN_WITH_IT;
            } else {
                i0Var = i0.WITHOUT_FEATURE_COMBO;
            }
        }
        E1.x.a("SupportedSurfaceCombination", "resolveSpecsByCheckingMethod: checkingMethod = " + i0Var);
        int ordinal = i0Var.ordinal();
        if (ordinal != 1) {
            if (ordinal != 2) {
                return n(b6, arrayList, hashMap5, arrayList16, arrayList14, hashMap4);
            }
            try {
                return n(b6, arrayList, hashMap5, arrayList16, arrayList14, hashMap4);
            } catch (IllegalArgumentException e15) {
                E1.x.b("SupportedSurfaceCombination", "Failed to find a supported combination without feature combo, trying again with feature combo", e15);
                return n(b(b6.f13227a, b6.f13228b, hashMap4, b6.f13230d, b6.f13231e, b6.f13232f, b6.f13233g, true, b6.f13235i, b6.j), arrayList, hashMap5, arrayList16, arrayList14, hashMap4);
            }
        }
        return n(b(b6.f13227a, b6.f13228b, hashMap4, b6.f13230d, b6.f13231e, b6.f13232f, b6.f13233g, true, b6.f13235i, b6.j), arrayList, hashMap5, arrayList16, arrayList14, hashMap4);
    }

    public final Pair k(C1744d c1744d, ArrayList arrayList, List list, ArrayList arrayList2, ArrayList arrayList3, int i6, HashMap hashMap, HashMap hashMap2) {
        M0 m02;
        ArrayList arrayList4 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C0071e c0071e = (C0071e) it.next();
            arrayList4.add(c0071e.f1289a);
            hashMap.put(Integer.valueOf(arrayList4.size() - 1), c0071e);
        }
        int i7 = i6;
        for (int i8 = 0; i8 < list.size(); i8++) {
            Size size = (Size) list.get(i8);
            W0 w02 = (W0) arrayList2.get(((Integer) arrayList3.get(i8)).intValue());
            int A6 = w02.A();
            J0 j = w02.j();
            if (c1744d.f13234h) {
                m02 = M0.FEATURE_COMBINATION_TABLE;
            } else {
                m02 = M0.CAPTURE_SESSION_TABLES;
            }
            M0 m03 = m02;
            C0087m l4 = l(A6);
            int i9 = c1744d.f13227a;
            J0 j02 = P0.f1203e;
            arrayList4.add(G0.b(A6, size, l4, i9, m03, j));
            hashMap2.put(Integer.valueOf(arrayList4.size() - 1), w02);
            i7 = Math.min(i7, e(w02.A(), size, c1744d.f13232f));
        }
        return new Pair(arrayList4, Integer.valueOf(i7));
    }

    public final C0087m l(int i6) {
        StreamConfigurationMap streamConfigurationMap;
        Integer valueOf = Integer.valueOf(i6);
        ArrayList arrayList = this.f13286x;
        if (!arrayList.contains(valueOf)) {
            p(this.f13285w.f1348b, O.a.f2276d, i6);
            p(this.f13285w.f1350d, O.a.f2278f, i6);
            o(this.f13285w.f1352f, i6, null);
            o(this.f13285w.f1353g, i6, I.b.f1435a);
            o(this.f13285w.f1354h, i6, I.b.f1437c);
            HashMap hashMap = this.f13285w.f1355i;
            if (Build.VERSION.SDK_INT >= 31 && this.f13282t && (streamConfigurationMap = (StreamConfigurationMap) this.f13275m.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP_MAXIMUM_RESOLUTION)) != null) {
                hashMap.put(Integer.valueOf(i6), f(streamConfigurationMap, i6, true, null));
            }
            arrayList.add(Integer.valueOf(i6));
        }
        return this.f13285w;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02a7  */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v71 */
    /* JADX WARN: Type inference failed for: r2v72, types: [t5.p] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Q0 n(C1744d c1744d, ArrayList arrayList, Map map, ArrayList arrayList2, ArrayList arrayList3, HashMap hashMap) {
        int i6;
        ?? arrayList4;
        int i7;
        HashMap hashMap2;
        HashMap hashMap3;
        List list;
        ArrayList arrayList5;
        HashMap hashMap4;
        HashMap hashMap5;
        String str;
        HashMap hashMap6;
        List list2;
        ArrayList arrayList6;
        Range range;
        int i8;
        List list3;
        List list4;
        j0 j0Var;
        C1743c c1743c;
        HashMap hashMap7;
        HashMap hashMap8;
        Range[] rangeArr;
        int i9;
        int i10;
        List list5;
        HashMap hashMap9;
        List list6;
        j0 j0Var2;
        HashMap hashMap10;
        B.E e5;
        int i11;
        Rational rational;
        io.flutter.plugin.editing.a aVar;
        N0 n02;
        Size b6;
        M0 m02;
        Iterator it;
        int e6;
        boolean z3;
        j0 j0Var3 = this;
        C1744d c1744d2 = c1744d;
        Map map2 = map;
        HashMap hashMap11 = hashMap;
        E1.x.a("SupportedSurfaceCombination", "resolveSpecsBySettings: featureSettings = " + c1744d2);
        String str2 = "No supported surface combination is found for camera device - Id : ";
        boolean z4 = false;
        if (!c1744d2.f13234h) {
            ArrayList arrayList7 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList7.add(((C0071e) it2.next()).f1289a);
            }
            I.c cVar = new I.c(false);
            for (W0 w02 : map2.keySet()) {
                List list7 = (List) map2.get(w02);
                if (list7 != null && !list7.isEmpty()) {
                    z3 = true;
                } else {
                    z3 = z4;
                }
                AbstractC1394c.a("No available output size is found for " + w02 + ".", z3);
                Size size = (Size) Collections.min(list7, cVar);
                int A6 = w02.A();
                C0087m l4 = j0Var3.l(A6);
                int i12 = c1744d2.f13227a;
                M0 m03 = M0.CAPTURE_SESSION_TABLES;
                J0 j = w02.j();
                J0 j02 = P0.f1203e;
                arrayList7.add(G0.b(A6, size, l4, i12, m03, j));
                z4 = false;
            }
            i6 = 1;
            Map map3 = Collections.EMPTY_MAP;
            List list8 = Collections.EMPTY_LIST;
            if (!j0Var3.a(c1744d2, arrayList7, map3, list8, list8)) {
                throw new IllegalArgumentException("No supported surface combination is found for camera device - Id : " + j0Var3.f13273k + ".  May be attempting to bind too many use cases. Existing surfaces: " + arrayList + ". New configs: " + arrayList2 + ". GroupableFeature settings: " + c1744d2);
            }
        } else {
            i6 = 1;
        }
        HashMap hashMap12 = new HashMap();
        Iterator it3 = map2.keySet().iterator();
        Map map4 = map2;
        while (it3.hasNext()) {
            W0 w03 = (W0) it3.next();
            ArrayList arrayList8 = new ArrayList();
            HashMap hashMap13 = new HashMap();
            List list9 = (List) map4.get(w03);
            Objects.requireNonNull(list9);
            Iterator it4 = list9.iterator();
            while (it4.hasNext()) {
                Size size2 = (Size) it4.next();
                int A7 = w03.A();
                J0 j6 = w03.j();
                Range range2 = c1744d2.f13235i;
                C0087m l6 = j0Var3.l(A7);
                Iterator it5 = it3;
                int i13 = c1744d2.f13227a;
                if (c1744d2.f13234h) {
                    m02 = M0.FEATURE_COMBINATION_TABLE;
                } else {
                    m02 = M0.CAPTURE_SESSION_TABLES;
                }
                M0 m04 = m02;
                J0 j03 = P0.f1203e;
                L0 l02 = G0.b(A7, size2, l6, i13, m04, j6).f1208b;
                Range range3 = C0085l.f1337h;
                if (range3.equals(range2)) {
                    it = it4;
                    e6 = Integer.MAX_VALUE;
                } else {
                    it = it4;
                    e6 = j0Var3.e(A7, size2, c1744d2.f13232f);
                }
                if (!c1744d2.f13233g || (l02 != L0.NOT_SUPPORT && (range3.equals(range2) || e6 >= ((Integer) range2.getUpper()).intValue()))) {
                    Set set = (Set) hashMap13.get(l02);
                    if (set == null) {
                        set = new HashSet();
                        hashMap13.put(l02, set);
                    }
                    if (!set.contains(Integer.valueOf(e6))) {
                        arrayList8.add(size2);
                        set.add(Integer.valueOf(e6));
                    }
                }
                it4 = it;
                it3 = it5;
            }
            hashMap12.put(w03, arrayList8);
            map4 = map;
        }
        ArrayList arrayList9 = new ArrayList();
        Iterator it6 = arrayList3.iterator();
        while (it6.hasNext()) {
            W0 w04 = (W0) arrayList2.get(((Integer) it6.next()).intValue());
            List<Size> list10 = (List) hashMap12.get(w04);
            if (list10 == null) {
                list10 = Collections.EMPTY_LIST;
            }
            int A8 = w04.A();
            F3.f fVar = j0Var3.f13288z;
            v.i iVar = j0Var3.f13275m;
            fVar.getClass();
            if (((Nexus4AndroidLTargetAspectRatioQuirk) AbstractC1880a.f13997a.b(Nexus4AndroidLTargetAspectRatioQuirk.class)) != null || ((AspectRatioLegacyApi21Quirk) AbstractC0474i.a(iVar).b(AspectRatioLegacyApi21Quirk.class)) != null) {
                i11 = 2;
            } else {
                i11 = 3;
            }
            if (i11 != 2) {
                if (i11 != 3) {
                    throw new AssertionError(AbstractC0025m0.i(i11, "Undefined targetAspectRatio: "));
                }
            } else {
                Size size3 = (Size) j0Var3.l(RecognitionOptions.QR_CODE).f1352f.get(Integer.valueOf(RecognitionOptions.QR_CODE));
                if (size3 != null) {
                    rational = new Rational(size3.getWidth(), size3.getHeight());
                    if (rational != null) {
                        ArrayList arrayList10 = new ArrayList();
                        ArrayList arrayList11 = new ArrayList();
                        for (Size size4 : list10) {
                            if (I.b.a(rational, size4)) {
                                arrayList10.add(size4);
                            } else {
                                arrayList11.add(size4);
                            }
                        }
                        arrayList11.addAll(0, arrayList10);
                        list10 = arrayList11;
                    }
                    aVar = j0Var3.f13260A;
                    n02 = (N0) P0.f1206h.get(Integer.valueOf(A8));
                    if (n02 == null) {
                        n02 = N0.PRIV;
                    }
                    if (((ExtraCroppingQuirk) aVar.f7823L) != null && (b6 = ExtraCroppingQuirk.b(n02)) != null) {
                        ArrayList arrayList12 = new ArrayList();
                        arrayList12.add(b6);
                        for (Size size5 : list10) {
                            if (!size5.equals(b6)) {
                                arrayList12.add(size5);
                            }
                        }
                        list10 = arrayList12;
                    }
                    arrayList9.add(list10);
                }
            }
            rational = null;
            if (rational != null) {
            }
            aVar = j0Var3.f13260A;
            n02 = (N0) P0.f1206h.get(Integer.valueOf(A8));
            if (n02 == null) {
            }
            if (((ExtraCroppingQuirk) aVar.f7823L) != null) {
                ArrayList arrayList122 = new ArrayList();
                arrayList122.add(b6);
                while (r6.hasNext()) {
                }
                list10 = arrayList122;
            }
            arrayList9.add(list10);
        }
        if (c1744d2.f13232f) {
            j0Var3.f13262C.getClass();
            if (arrayList9.isEmpty()) {
                arrayList4 = t5.p.f13078H;
            } else {
                List<Size> a6 = b0.a(arrayList9);
                ArrayList arrayList13 = new ArrayList(AbstractC1731j.f(a6));
                for (Size size6 : a6) {
                    int size7 = arrayList9.size();
                    ArrayList arrayList14 = new ArrayList(size7);
                    for (int i14 = 0; i14 < size7; i14++) {
                        arrayList14.add(size6);
                    }
                    arrayList13.add(arrayList14);
                }
                arrayList4 = arrayList13;
            }
        } else {
            Iterator it7 = arrayList9.iterator();
            int i15 = i6;
            while (it7.hasNext()) {
                i15 *= ((List) it7.next()).size();
            }
            if (i15 != 0) {
                arrayList4 = new ArrayList();
                for (int i16 = 0; i16 < i15; i16++) {
                    arrayList4.add(new ArrayList());
                }
                int size8 = i15 / ((List) arrayList9.get(0)).size();
                int i17 = i15;
                for (int i18 = 0; i18 < arrayList9.size(); i18++) {
                    List list11 = (List) arrayList9.get(i18);
                    for (int i19 = 0; i19 < i15; i19++) {
                        ((List) arrayList4.get(i19)).add((Size) list11.get((i19 % i17) / size8));
                    }
                    if (i18 < arrayList9.size() - 1) {
                        i17 = size8;
                        size8 /= ((List) arrayList9.get(i18 + 1)).size();
                    }
                }
            } else {
                throw new IllegalArgumentException("Failed to find supported resolutions.");
            }
        }
        List list12 = arrayList4;
        HashMap hashMap14 = new HashMap();
        HashMap hashMap15 = new HashMap();
        HashMap hashMap16 = new HashMap();
        HashMap hashMap17 = new HashMap();
        C0075g c0075g = h0.f13252a;
        Iterator it8 = arrayList.iterator();
        while (true) {
            if (it8.hasNext()) {
                C0071e c0071e = (C0071e) it8.next();
                List list13 = c0071e.f1293e;
                G5.i.e("getCaptureTypes(...)", list13);
                Y0 y02 = (Y0) list13.get(0);
                H.U u6 = c0071e.f1294f;
                G5.i.c(u6);
                G5.i.c(y02);
                if (h0.e(u6, y02)) {
                    break;
                }
            } else {
                Iterator it9 = arrayList2.iterator();
                while (it9.hasNext()) {
                    W0 w05 = (W0) it9.next();
                    Y0 m6 = w05.m();
                    G5.i.e("getCaptureType(...)", m6);
                    if (h0.e(w05, m6)) {
                    }
                }
                i7 = 0;
            }
        }
        i7 = i6;
        boolean z6 = c1744d2.f13232f;
        Iterator it10 = arrayList.iterator();
        int i20 = Integer.MAX_VALUE;
        while (it10.hasNext()) {
            C0071e c0071e2 = (C0071e) it10.next();
            i20 = Math.min(i20, j0Var3.e(c0071e2.f1290b, c0071e2.f1291c, z6));
        }
        if (j0Var3.f13281s && i7 == 0) {
            Iterator it11 = list12.iterator();
            List list14 = null;
            while (true) {
                if (it11.hasNext()) {
                    hashMap2 = hashMap16;
                    hashMap3 = hashMap17;
                    list14 = j0Var3.g(c1744d2, (List) j0Var3.k(c1744d2, arrayList, (List) it11.next(), arrayList2, arrayList3, i20, hashMap16, hashMap17).first, hashMap2, hashMap3);
                    if (list14 != null) {
                        break;
                    }
                    hashMap2.clear();
                    hashMap3.clear();
                    hashMap16 = hashMap2;
                    hashMap17 = hashMap3;
                } else {
                    hashMap2 = hashMap16;
                    hashMap3 = hashMap17;
                    break;
                }
            }
            E1.x.a("SupportedSurfaceCombination", "orderedSurfaceConfigListForStreamUseCase = " + list14);
            list = list14;
        } else {
            hashMap2 = hashMap16;
            hashMap3 = hashMap17;
            list = null;
        }
        Range range4 = c1744d2.f13235i;
        Iterator it12 = list12.iterator();
        int i21 = Integer.MAX_VALUE;
        int i22 = Integer.MAX_VALUE;
        List list15 = null;
        List list16 = null;
        int i23 = 0;
        int i24 = 0;
        j0 j0Var4 = j0Var3;
        while (true) {
            if (it12.hasNext()) {
                List list17 = (List) it12.next();
                int i25 = i22;
                HashMap hashMap18 = new HashMap();
                int i26 = i21;
                HashMap hashMap19 = new HashMap();
                str = str2;
                hashMap4 = hashMap2;
                hashMap5 = hashMap3;
                Iterator it13 = it12;
                hashMap6 = hashMap14;
                list2 = list;
                range = range4;
                Pair k6 = j0Var4.k(c1744d2, arrayList, list17, arrayList2, arrayList3, i20, hashMap18, hashMap19);
                int i27 = i20;
                arrayList5 = arrayList;
                List list18 = (List) k6.first;
                int intValue = ((Integer) k6.second).intValue();
                if (!C0085l.f1337h.equals(range) && intValue < i27 && intValue < ((Integer) range.getUpper()).intValue()) {
                    i9 = 0;
                } else {
                    i9 = i6;
                }
                HashMap hashMap20 = new HashMap();
                int i28 = 0;
                while (i28 < list18.size()) {
                    P0 p02 = (P0) list18.get(i28);
                    B.E e7 = B.E.f106c;
                    List list19 = list18;
                    if (hashMap18.containsKey(Integer.valueOf(i28))) {
                        C0071e c0071e3 = (C0071e) hashMap18.get(Integer.valueOf(i28));
                        Objects.requireNonNull(c0071e3);
                        e5 = c0071e3.f1292d;
                    } else {
                        if (hashMap19.containsKey(Integer.valueOf(i28))) {
                            W0 w06 = (W0) hashMap19.get(Integer.valueOf(i28));
                            Objects.requireNonNull(w06);
                            e7 = (B.E) hashMap11.get(w06);
                        }
                        e5 = e7;
                    }
                    hashMap20.put(p02, e5);
                    i28++;
                    list18 = list19;
                }
                List list20 = list18;
                arrayList6 = arrayList2;
                if (i23 == 0) {
                    i10 = i27;
                    list5 = list20;
                    hashMap9 = hashMap18;
                    list6 = list17;
                    j0Var2 = this;
                    hashMap10 = hashMap19;
                    c1744d2 = c1744d;
                    boolean a7 = j0Var2.a(c1744d2, list5, hashMap20, arrayList6, arrayList3);
                    j0Var2 = j0Var2;
                    if (a7) {
                        if (i26 == Integer.MAX_VALUE || i26 < intValue) {
                            i21 = intValue;
                            list15 = list6;
                        } else {
                            i21 = i26;
                        }
                        if (i9 != 0) {
                            if (i24 != 0) {
                                i8 = i25;
                                i21 = intValue;
                                list4 = list16;
                                list3 = list6;
                                j0Var = j0Var2;
                                break;
                            }
                            i21 = intValue;
                            i23 = i6;
                            list15 = list6;
                        }
                        if (list2 == null && i24 == 0 && j0Var2.g(c1744d2, list5, hashMap9, hashMap10) != null) {
                            if (i25 == Integer.MAX_VALUE || i25 < intValue) {
                                i22 = intValue;
                                list16 = list6;
                            } else {
                                i22 = i25;
                            }
                            if (i9 == 0) {
                                continue;
                            } else {
                                if (i23 != 0) {
                                    i8 = intValue;
                                    list3 = list15;
                                    list4 = list6;
                                    j0Var = j0Var2;
                                    break;
                                }
                                i22 = intValue;
                                i24 = i6;
                                list16 = list6;
                            }
                        } else {
                            i22 = i25;
                        }
                        it12 = it13;
                        range4 = range;
                        str2 = str;
                        list = list2;
                        hashMap14 = hashMap6;
                        hashMap2 = hashMap4;
                        hashMap3 = hashMap5;
                        i20 = i10;
                        j0Var4 = j0Var2;
                    }
                } else {
                    i10 = i27;
                    list5 = list20;
                    hashMap9 = hashMap18;
                    list6 = list17;
                    j0Var2 = this;
                    hashMap10 = hashMap19;
                    c1744d2 = c1744d;
                }
                i21 = i26;
                if (list2 == null) {
                }
                i22 = i25;
                it12 = it13;
                range4 = range;
                str2 = str;
                list = list2;
                hashMap14 = hashMap6;
                hashMap2 = hashMap4;
                hashMap3 = hashMap5;
                i20 = i10;
                j0Var4 = j0Var2;
            } else {
                arrayList5 = arrayList;
                hashMap4 = hashMap2;
                hashMap5 = hashMap3;
                str = str2;
                hashMap6 = hashMap14;
                list2 = list;
                arrayList6 = arrayList2;
                range = range4;
                i8 = i22;
                list3 = list15;
                list4 = list16;
                j0Var = j0Var4;
                break;
            }
        }
        if (c1744d2.f13233g && !C0085l.f1337h.equals(range) && (i21 == Integer.MAX_VALUE || i21 < ((Integer) range.getUpper()).intValue())) {
            c1743c = new C1743c(null, null, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE);
        } else {
            c1743c = new C1743c(list3, list4, i21, i8, Integer.MAX_VALUE);
        }
        E1.x.a("SupportedSurfaceCombination", "resolveSpecsBySettings: bestSizesAndFps = " + c1743c);
        List list21 = c1743c.f13221a;
        int i29 = c1743c.f13223c;
        List list22 = c1743c.f13222b;
        int i30 = c1743c.f13224d;
        int i31 = c1743c.f13225e;
        if (list21 != null) {
            Range range5 = C0085l.f1337h;
            if (!range5.equals(c1744d2.f13235i)) {
                if (c1744d2.f13232f) {
                    rangeArr = j0Var.f13262C.b(list21);
                } else {
                    rangeArr = (Range[]) j0Var.f13275m.a(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES);
                }
                Range d6 = d(c1744d2.f13235i, i29, rangeArr);
                if (c1744d2.f13233g || c1744d2.j) {
                    AbstractC1394c.a("Target FPS range " + c1744d2.f13235i + " is not supported. Max FPS supported by the calculated best combination: " + i29 + ". Calculated best FPS range for device: " + d6 + ". Device supported FPS ranges: " + Arrays.toString(rangeArr), d6.equals(c1744d2.f13235i));
                }
                range5 = d6;
            } else if (c1744d2.f13232f) {
                range5 = d(b0.f13216e, i29, j0Var.f13262C.b(list21));
            }
            Iterator it14 = arrayList6.iterator();
            while (it14.hasNext()) {
                W0 w07 = (W0) it14.next();
                H0 a8 = C0085l.a((Size) list21.get(arrayList3.indexOf(Integer.valueOf(arrayList6.indexOf(w07)))));
                Iterator it15 = it14;
                a8.f11850Q = Integer.valueOf(c1744d2.f13232f ? 1 : 0);
                B.E e8 = (B.E) hashMap11.get(w07);
                e8.getClass();
                a8.f11849M = e8;
                G5.i.f("useCaseConfig", w07);
                C0090n0 k7 = C0090n0.k();
                C0075g c0075g2 = C1688a.f12856Q;
                if (w07.d(c0075g2)) {
                    k7.r(c0075g2, w07.b(c0075g2));
                }
                C0075g c0075g3 = W0.f1238B;
                if (w07.d(c0075g3)) {
                    k7.r(c0075g3, w07.b(c0075g3));
                }
                C0075g c0075g4 = C0072e0.f1298L;
                if (w07.d(c0075g4)) {
                    k7.r(c0075g4, w07.b(c0075g4));
                }
                C0075g c0075g5 = InterfaceC0074f0.f1310g;
                if (w07.d(c0075g5)) {
                    k7.r(c0075g5, w07.b(c0075g5));
                }
                a8.f11852Y = new A.j(0, k7);
                a8.f11853Z = Boolean.valueOf(c1744d2.f13228b);
                if (!C0085l.f1337h.equals(range5)) {
                    a8.f11851X = range5;
                }
                hashMap15.put(w07, a8.b());
                it14 = it15;
                hashMap11 = hashMap;
            }
            if (list2 != null && i29 == i30 && list21.size() == list22.size()) {
                for (int i32 = 0; i32 < list21.size(); i32++) {
                    if (((Size) list21.get(i32)).equals(list22.get(i32))) {
                    }
                }
                hashMap7 = hashMap6;
                if (!h0.f(j0Var.f13275m, arrayList5, hashMap15, hashMap7)) {
                    int size9 = list2.size();
                    int i33 = 0;
                    while (i33 < size9) {
                        List list23 = list2;
                        long a9 = ((P0) list23.get(i33)).f1209c.a();
                        HashMap hashMap21 = hashMap4;
                        if (hashMap21.containsKey(Integer.valueOf(i33))) {
                            C0071e c0071e4 = (C0071e) hashMap21.get(Integer.valueOf(i33));
                            G5.i.c(c0071e4);
                            H.U u7 = c0071e4.f1294f;
                            G5.i.c(u7);
                            C1688a b7 = h0.b(u7, Long.valueOf(a9));
                            if (b7 != null) {
                                H0 a10 = C0085l.a(c0071e4.f1291c);
                                a10.f11850Q = Integer.valueOf(c0071e4.f1295g);
                                Range range6 = c0071e4.f1296h;
                                if (range6 != null) {
                                    a10.f11851X = range6;
                                    B.E e9 = c0071e4.f1292d;
                                    if (e9 != null) {
                                        a10.f11849M = e9;
                                        a10.f11852Y = b7;
                                        hashMap7.put(c0071e4, a10.b());
                                    } else {
                                        throw new NullPointerException("Null dynamicRange");
                                    }
                                } else {
                                    throw new NullPointerException("Null expectedFrameRateRange");
                                }
                            }
                            hashMap8 = hashMap5;
                        } else {
                            hashMap8 = hashMap5;
                            if (hashMap8.containsKey(Integer.valueOf(i33))) {
                                Object obj = hashMap8.get(Integer.valueOf(i33));
                                G5.i.c(obj);
                                W0 w08 = (W0) obj;
                                C0085l c0085l = (C0085l) hashMap15.get(w08);
                                G5.i.c(c0085l);
                                H.U u8 = c0085l.f1343f;
                                G5.i.c(u8);
                                C1688a b8 = h0.b(u8, Long.valueOf(a9));
                                if (b8 != null) {
                                    H0 b9 = c0085l.b();
                                    b9.f11852Y = b8;
                                    hashMap15.put(w08, b9.b());
                                }
                            } else {
                                throw new AssertionError("SurfaceConfig does not map to any use case");
                            }
                        }
                        i33++;
                        list2 = list23;
                        hashMap4 = hashMap21;
                        hashMap5 = hashMap8;
                    }
                }
                return new Q0(hashMap15, hashMap7, i31);
            }
            hashMap7 = hashMap6;
            return new Q0(hashMap15, hashMap7, i31);
        }
        throw new IllegalArgumentException(str + j0Var.f13273k + " and Hardware level: " + j0Var.f13277o + ". May be the specified resolution is too large and not supported. Existing surfaces: " + arrayList5 + " New configs: " + arrayList6);
    }

    public final void o(HashMap hashMap, int i6, Rational rational) {
        Size f2 = f((StreamConfigurationMap) ((io.flutter.plugin.editing.a) this.f13275m.c().f13680a).f7823L, i6, true, rational);
        if (f2 != null) {
            hashMap.put(Integer.valueOf(i6), f2);
        }
    }

    public final void p(HashMap hashMap, Size size, int i6) {
        if (!this.f13280r) {
            return;
        }
        Size f2 = f((StreamConfigurationMap) ((io.flutter.plugin.editing.a) this.f13275m.c().f13680a).f7823L, i6, false, null);
        Integer valueOf = Integer.valueOf(i6);
        if (f2 != null) {
            size = (Size) Collections.min(Arrays.asList(size, f2), new I.c(false));
        }
        hashMap.put(valueOf, size);
    }
}
