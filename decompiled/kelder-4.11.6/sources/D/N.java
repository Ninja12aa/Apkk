package D;

import Y2.X4;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.util.ArrayMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import u.C1772l;
import v.C1800i;

/* loaded from: classes.dex */
public final class N {

    /* renamed from: a, reason: collision with root package name */
    public boolean f940a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f941b;

    /* renamed from: c, reason: collision with root package name */
    public int f942c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f943d;

    /* renamed from: e, reason: collision with root package name */
    public Object f944e;

    /* renamed from: f, reason: collision with root package name */
    public final Object f945f;

    /* renamed from: g, reason: collision with root package name */
    public final Object f946g;

    /* renamed from: h, reason: collision with root package name */
    public Object f947h;

    public N(C1772l c1772l, C1800i c1800i, B.D d4, G.k kVar, G.e eVar) {
        this.f942c = 1;
        this.f943d = c1772l;
        Integer num = (Integer) c1800i.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        this.f941b = num != null && num.intValue() == 2;
        this.f946g = kVar;
        this.f947h = eVar;
        this.f945f = d4;
        this.f944e = new K.b(d4, 6);
        this.f940a = X4.a(new k2.b(6, c1800i));
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00f8 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean f(android.hardware.camera2.TotalCaptureResult r11, boolean r12) {
        /*
            Method dump skipped, instructions count: 276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: D.N.f(android.hardware.camera2.TotalCaptureResult, boolean):boolean");
    }

    public static boolean g(TotalCaptureResult totalCaptureResult, int i5) {
        B5.a.b("Camera2CapturePipeline", "isFlashRequired: flashMode = " + i5);
        if (i5 == 0) {
            Integer num = totalCaptureResult != null ? (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AE_STATE) : null;
            B5.a.b("Camera2CapturePipeline", "isFlashRequired: aeState = " + num);
            return num != null && num.intValue() == 4;
        }
        if (i5 != 1) {
            if (i5 == 2) {
                return false;
            }
            if (i5 != 3) {
                throw new AssertionError(i5);
            }
        }
        return true;
    }

    public void a(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            b((AbstractC0097o) it.next());
        }
    }

    public void b(AbstractC0097o abstractC0097o) {
        ArrayList arrayList = (ArrayList) this.f945f;
        if (arrayList.contains(abstractC0097o)) {
            return;
        }
        arrayList.add(abstractC0097o);
    }

    public void c(S s6) {
        for (C0073c c0073c : s6.c()) {
            C0100p0 c0100p0 = (C0100p0) this.f944e;
            c0100p0.getClass();
            try {
                c0100p0.f(c0073c);
            } catch (IllegalArgumentException unused) {
            }
            ((C0100p0) this.f944e).w(c0073c, s6.b(c0073c), s6.f(c0073c));
        }
    }

    public O d() {
        ArrayList arrayList = new ArrayList((HashSet) this.f943d);
        C0111v0 q2 = C0111v0.q((C0100p0) this.f944e);
        int i5 = this.f942c;
        boolean z2 = this.f940a;
        ArrayList arrayList2 = new ArrayList((ArrayList) this.f945f);
        boolean z6 = this.f941b;
        V0 v02 = V0.f1005b;
        ArrayMap arrayMap = new ArrayMap();
        C0103r0 c0103r0 = (C0103r0) this.f946g;
        for (String str : c0103r0.f1006a.keySet()) {
            arrayMap.put(str, c0103r0.f1006a.get(str));
        }
        return new O(arrayList, q2, i5, z2, arrayList2, z6, new V0(arrayMap), (InterfaceC0110v) this.f947h);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0088, code lost:
    
        if (r2 > 0) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public u.M e(int r13, int r14, int r15) {
        /*
            r12 = this;
            y.a r6 = new y.a
            java.lang.Object r0 = r12.f945f
            r7 = r0
            B.D r7 = (B.D) r7
            r0 = 1
            r6.<init>(r7, r0)
            u.M r0 = new u.M
            int r1 = r12.f942c
            java.lang.Object r2 = r12.f946g
            G.k r2 = (G.k) r2
            java.lang.Object r3 = r12.f947h
            G.e r3 = (G.e) r3
            java.lang.Object r4 = r12.f943d
            u.l r4 = (u.C1772l) r4
            boolean r5 = r12.f941b
            r0.<init>(r1, r2, r3, r4, r5, r6)
            java.util.ArrayList r1 = r0.f11895h
            java.lang.Object r2 = r12.f943d
            u.l r2 = (u.C1772l) r2
            if (r13 != 0) goto L30
            u.H r3 = new u.H
            r3.<init>(r2)
            r1.add(r3)
        L30:
            r3 = 3
            if (r14 != r3) goto L4c
            u.Q r3 = new u.Q
            i1.n r4 = new i1.n
            r5 = 27
            r4.<init>(r7, r5)
            java.lang.Object r5 = r12.f946g
            G.k r5 = (G.k) r5
            java.lang.Object r6 = r12.f947h
            G.e r6 = (G.e) r6
            r3.<init>(r2, r5, r6, r4)
            r1.add(r3)
        L4a:
            r8 = r14
            goto La7
        L4c:
            boolean r4 = r12.f940a
            if (r4 == 0) goto L4a
            java.lang.Object r4 = r12.f944e
            K.b r4 = (K.b) r4
            boolean r4 = r4.f2180S
            r5 = 1
            if (r4 != 0) goto L69
            int r7 = r12.f942c
            if (r7 == r3) goto L69
            if (r15 != r5) goto L60
            goto L69
        L60:
            u.G r3 = new u.G
            r3.<init>(r2, r14, r6)
            r1.add(r3)
            goto L4a
        L69:
            if (r4 != 0) goto L8d
            n2.g r2 = r2.f12014o
            java.lang.Object r2 = r2.f11325U
            java.util.concurrent.atomic.AtomicInteger r2 = (java.util.concurrent.atomic.AtomicInteger) r2
            int r2 = r2.get()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "isInVideoUsage: mVideoUsageControl value = "
            r3.<init>(r4)
            r3.append(r2)
            java.lang.String r3 = r3.toString()
            java.lang.String r4 = "Camera2CameraControlImp"
            B5.a.b(r4, r3)
            if (r2 <= 0) goto L8b
            goto L8d
        L8b:
            r11 = r5
            goto L8f
        L8d:
            r5 = 0
            goto L8b
        L8f:
            u.T r6 = new u.T
            java.lang.Object r2 = r12.f947h
            r10 = r2
            G.e r10 = (G.e) r10
            java.lang.Object r2 = r12.f943d
            r7 = r2
            u.l r7 = (u.C1772l) r7
            java.lang.Object r2 = r12.f946g
            r9 = r2
            G.k r9 = (G.k) r9
            r8 = r14
            r6.<init>(r7, r8, r9, r10, r11)
            r1.add(r6)
        La7:
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            java.lang.String r2 = "createPipeline: captureMode = "
            r14.<init>(r2)
            r14.append(r13)
            java.lang.String r13 = ", flashMode = "
            r14.append(r13)
            r14.append(r8)
            java.lang.String r13 = ", flashType = "
            r14.append(r13)
            r14.append(r15)
            java.lang.String r13 = ", pipeline tasks = "
            r14.append(r13)
            r14.append(r1)
            java.lang.String r13 = r14.toString()
            java.lang.String r14 = "Camera2CapturePipeline"
            B5.a.b(r14, r13)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: D.N.e(int, int, int):u.M");
    }

    public N() {
        this.f943d = new HashSet();
        this.f944e = C0100p0.s();
        this.f942c = -1;
        this.f940a = false;
        this.f945f = new ArrayList();
        this.f941b = false;
        this.f946g = C0103r0.a();
    }

    public N(O o6) {
        HashSet hashSet = new HashSet();
        this.f943d = hashSet;
        this.f944e = C0100p0.s();
        this.f942c = -1;
        this.f940a = false;
        ArrayList arrayList = new ArrayList();
        this.f945f = arrayList;
        this.f941b = false;
        this.f946g = C0103r0.a();
        hashSet.addAll(o6.f952a);
        this.f944e = C0100p0.v(o6.f953b);
        this.f942c = o6.f954c;
        arrayList.addAll(o6.f956e);
        this.f941b = o6.f957f;
        ArrayMap arrayMap = new ArrayMap();
        V0 v02 = o6.f958g;
        for (String str : v02.f1006a.keySet()) {
            arrayMap.put(str, v02.f1006a.get(str));
        }
        this.f946g = new C0103r0(arrayMap);
        this.f940a = o6.f955d;
    }
}
