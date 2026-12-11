package u;

import B.C0010d;
import D.C0069a;
import D.C0073c;
import D.C0093m;
import D.C0095n;
import D.T0;
import D.a1;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.CamcorderProfile;
import android.media.MediaRecorder;
import android.os.Build;
import android.util.Pair;
import android.util.Range;
import android.util.Size;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import v.C1800i;
import y.C1889c;

/* loaded from: classes.dex */
public final class r0 {

    /* renamed from: i, reason: collision with root package name */
    public final String f12091i;
    public final InterfaceC1765e j;

    /* renamed from: k, reason: collision with root package name */
    public final C1800i f12092k;

    /* renamed from: l, reason: collision with root package name */
    public final i1.n f12093l;

    /* renamed from: m, reason: collision with root package name */
    public final int f12094m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean f12095n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f12096o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f12097p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f12098q;

    /* renamed from: r, reason: collision with root package name */
    public final boolean f12099r;

    /* renamed from: s, reason: collision with root package name */
    public C0095n f12100s;

    /* renamed from: u, reason: collision with root package name */
    public final f0 f12102u;

    /* renamed from: x, reason: collision with root package name */
    public final C0010d f12105x;

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f12083a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f12084b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f12085c = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f12086d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    public final HashMap f12087e = new HashMap();

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f12088f = new ArrayList();

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList f12089g = new ArrayList();

    /* renamed from: h, reason: collision with root package name */
    public final ArrayList f12090h = new ArrayList();

    /* renamed from: t, reason: collision with root package name */
    public final ArrayList f12101t = new ArrayList();

    /* renamed from: v, reason: collision with root package name */
    public final g3.D f12103v = new g3.D(14);

    /* renamed from: w, reason: collision with root package name */
    public final C1889c f12104w = new C1889c(1);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:94:0x07b7  */
    /* JADX WARN: Type inference failed for: r0v21, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v23, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public r0(android.content.Context r18, java.lang.String r19, v.C1806o r20, u.InterfaceC1765e r21) {
        /*
            Method dump skipped, instructions count: 2152
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: u.r0.<init>(android.content.Context, java.lang.String, v.o, u.e):void");
    }

    public static Size c(StreamConfigurationMap streamConfigurationMap, int i5, boolean z2) {
        Size[] highResolutionOutputSizes;
        Size[] outputSizes = i5 == 34 ? streamConfigurationMap.getOutputSizes(SurfaceTexture.class) : streamConfigurationMap.getOutputSizes(i5);
        if (outputSizes == null || outputSizes.length == 0) {
            return null;
        }
        F.f fVar = new F.f(false);
        Size size = (Size) Collections.max(Arrays.asList(outputSizes), fVar);
        Size size2 = L.b.f2322a;
        if (z2 && (highResolutionOutputSizes = streamConfigurationMap.getHighResolutionOutputSizes(i5)) != null && highResolutionOutputSizes.length > 0) {
            size2 = (Size) Collections.max(Arrays.asList(highResolutionOutputSizes), fVar);
        }
        return (Size) Collections.max(Arrays.asList(size, size2), fVar);
    }

    public static int e(Range range, Range range2) {
        v0.e.g((range.contains((Range) range2.getUpper()) || range.contains((Range) range2.getLower())) ? false : true, "Ranges must not intersect");
        return ((Integer) range.getLower()).intValue() > ((Integer) range2.getUpper()).intValue() ? ((Integer) range.getLower()).intValue() - ((Integer) range2.getUpper()).intValue() : ((Integer) range2.getLower()).intValue() - ((Integer) range.getUpper()).intValue();
    }

    public static int f(Range range) {
        return (((Integer) range.getUpper()).intValue() - ((Integer) range.getLower()).intValue()) + 1;
    }

    public final boolean a(C1763d c1763d, List list) {
        List list2;
        HashMap hashMap = this.f12087e;
        if (hashMap.containsKey(c1763d)) {
            list2 = (List) hashMap.get(c1763d);
        } else {
            ArrayList arrayList = new ArrayList();
            boolean z2 = c1763d.f11943d;
            int i5 = c1763d.f11940a;
            if (!z2) {
                int i6 = c1763d.f11941b;
                if (i6 == 8) {
                    if (i5 != 1) {
                        ArrayList arrayList2 = this.f12083a;
                        if (i5 != 2) {
                            if (c1763d.f11942c) {
                                arrayList2 = this.f12086d;
                            }
                            arrayList.addAll(arrayList2);
                        } else {
                            arrayList.addAll(this.f12084b);
                            arrayList.addAll(arrayList2);
                        }
                    } else {
                        arrayList = this.f12085c;
                    }
                } else if (i6 == 10 && i5 == 0) {
                    arrayList.addAll(this.f12088f);
                }
            } else if (i5 == 0) {
                arrayList.addAll(this.f12089g);
            }
            hashMap.put(c1763d, arrayList);
            list2 = arrayList;
        }
        Iterator it = list2.iterator();
        boolean z6 = false;
        while (it.hasNext()) {
            z6 = ((T0) it.next()).c(list) != null;
            if (z6) {
                break;
            }
        }
        return z6;
    }

    public final void b() {
        Size size;
        Size size2;
        Size size3;
        int parseInt;
        InterfaceC1765e interfaceC1765e;
        CamcorderProfile camcorderProfile;
        CamcorderProfile c6;
        Size e6 = this.f12102u.e();
        try {
            parseInt = Integer.parseInt(this.f12091i);
            interfaceC1765e = this.j;
            camcorderProfile = null;
            c6 = interfaceC1765e.d(parseInt, 1) ? interfaceC1765e.c(parseInt, 1) : null;
        } catch (NumberFormatException unused) {
            Size[] outputSizes = ((StreamConfigurationMap) ((i1.n) this.f12092k.b().f9189T).f9994T).getOutputSizes(MediaRecorder.class);
            if (outputSizes == null) {
                size = L.b.f2325d;
            } else {
                Arrays.sort(outputSizes, new F.f(true));
                for (Size size4 : outputSizes) {
                    int width = size4.getWidth();
                    Size size5 = L.b.f2327f;
                    if (width <= size5.getWidth() && size4.getHeight() <= size5.getHeight()) {
                        size2 = size4;
                        break;
                    }
                }
                size = L.b.f2325d;
            }
            size2 = size;
        }
        if (c6 != null) {
            size2 = new Size(c6.videoFrameWidth, c6.videoFrameHeight);
        } else {
            Size size6 = L.b.f2325d;
            if (interfaceC1765e.d(parseInt, 10)) {
                camcorderProfile = interfaceC1765e.c(parseInt, 10);
            } else if (interfaceC1765e.d(parseInt, 8)) {
                camcorderProfile = interfaceC1765e.c(parseInt, 8);
            } else if (interfaceC1765e.d(parseInt, 12)) {
                camcorderProfile = interfaceC1765e.c(parseInt, 12);
            } else if (interfaceC1765e.d(parseInt, 6)) {
                camcorderProfile = interfaceC1765e.c(parseInt, 6);
            } else if (interfaceC1765e.d(parseInt, 5)) {
                camcorderProfile = interfaceC1765e.c(parseInt, 5);
            } else if (interfaceC1765e.d(parseInt, 4)) {
                camcorderProfile = interfaceC1765e.c(parseInt, 4);
            }
            if (camcorderProfile == null) {
                size3 = size6;
                this.f12100s = new C0095n(L.b.f2324c, new HashMap(), e6, new HashMap(), size3, new HashMap(), new HashMap());
            }
            size2 = new Size(camcorderProfile.videoFrameWidth, camcorderProfile.videoFrameHeight);
        }
        size3 = size2;
        this.f12100s = new C0095n(L.b.f2324c, new HashMap(), e6, new HashMap(), size3, new HashMap(), new HashMap());
    }

    public final List d(C1763d c1763d, List list) {
        C0073c c0073c = q0.f12077a;
        if (c1763d.f11940a != 0 || c1763d.f11941b != 8) {
            return null;
        }
        Iterator it = this.f12090h.iterator();
        while (it.hasNext()) {
            List c6 = ((T0) it.next()).c(list);
            if (c6 != null) {
                return c6;
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:665:0x0b3f, code lost:
    
        if (f(r7) < f(r8)) goto L448;
     */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0534  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0546  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0550 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:658:0x0b0b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.util.Pair g(int r37, java.util.ArrayList r38, java.util.HashMap r39, boolean r40, boolean r41) {
        /*
            Method dump skipped, instructions count: 3889
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: u.r0.g(int, java.util.ArrayList, java.util.HashMap, boolean, boolean):android.util.Pair");
    }

    public final Pair h(int i5, ArrayList arrayList, List list, ArrayList arrayList2, ArrayList arrayList3, int i6, HashMap hashMap, HashMap hashMap2) {
        int i7;
        ArrayList arrayList4 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C0069a c0069a = (C0069a) it.next();
            arrayList4.add(c0069a.f1038a);
            if (hashMap != null) {
                hashMap.put(Integer.valueOf(arrayList4.size() - 1), c0069a);
            }
        }
        for (int i8 = 0; i8 < list.size(); i8++) {
            Size size = (Size) list.get(i8);
            a1 a1Var = (a1) arrayList2.get(((Integer) arrayList3.get(i8)).intValue());
            int p6 = a1Var.p();
            arrayList4.add(C0093m.b(i5, p6, size, i(p6)));
            if (hashMap2 != null) {
                hashMap2.put(Integer.valueOf(arrayList4.size() - 1), a1Var);
            }
            try {
                i7 = (int) (1.0E9d / ((StreamConfigurationMap) this.f12092k.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP)).getOutputMinFrameDuration(a1Var.p(), size));
            } catch (Exception unused) {
                i7 = 0;
            }
            i6 = Math.min(i6, i7);
        }
        return new Pair(arrayList4, Integer.valueOf(i6));
    }

    public final C0095n i(int i5) {
        CameraCharacteristics.Key key;
        ArrayList arrayList = this.f12101t;
        if (!arrayList.contains(Integer.valueOf(i5))) {
            j(this.f12100s.f1147b, L.b.f2326e, i5);
            j(this.f12100s.f1149d, L.b.f2328g, i5);
            HashMap hashMap = this.f12100s.f1151f;
            C1800i c1800i = this.f12092k;
            Size c6 = c((StreamConfigurationMap) ((i1.n) c1800i.b().f9189T).f9994T, i5, true);
            if (c6 != null) {
                hashMap.put(Integer.valueOf(i5), c6);
            }
            HashMap hashMap2 = this.f12100s.f1152g;
            if (Build.VERSION.SDK_INT >= 31 && this.f12099r) {
                key = CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP_MAXIMUM_RESOLUTION;
                StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) c1800i.a(key);
                if (streamConfigurationMap != null) {
                    hashMap2.put(Integer.valueOf(i5), c(streamConfigurationMap, i5, true));
                }
            }
            arrayList.add(Integer.valueOf(i5));
        }
        return this.f12100s;
    }

    public final void j(HashMap hashMap, Size size, int i5) {
        if (this.f12097p) {
            Size c6 = c((StreamConfigurationMap) ((i1.n) this.f12092k.b().f9189T).f9994T, i5, false);
            Integer valueOf = Integer.valueOf(i5);
            if (c6 != null) {
                size = (Size) Collections.min(Arrays.asList(size, c6), new F.f(false));
            }
            hashMap.put(valueOf, size);
        }
    }
}
