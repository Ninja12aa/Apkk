package u;

import H.C0075g;
import H.C0090n0;
import H.C0094p0;
import H.C0099s0;
import H.R0;
import H.W0;
import android.hardware.camera2.CameraCaptureSession;
import android.util.ArrayMap;
import java.util.ArrayList;
import java.util.HashSet;
import t.C1688a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class E {

    /* renamed from: a, reason: collision with root package name */
    public static final E f13131a = new Object();

    public void a(W0 w02, B.w0 w0Var) {
        H.S s6 = (H.S) w02.h(W0.f1246u, null);
        C0099s0 c0099s0 = C0099s0.f1366M;
        C0075g c0075g = H.S.f1217h;
        HashSet hashSet = new HashSet();
        C0090n0 k6 = C0090n0.k();
        ArrayList arrayList = new ArrayList();
        C0094p0 a6 = C0094p0.a();
        ArrayList arrayList2 = new ArrayList(hashSet);
        C0099s0 c6 = C0099s0.c(k6);
        ArrayList arrayList3 = new ArrayList(arrayList);
        R0 r02 = R0.f1215b;
        ArrayMap arrayMap = new ArrayMap();
        ArrayMap arrayMap2 = a6.f1216a;
        for (String str : arrayMap2.keySet()) {
            arrayMap.put(str, arrayMap2.get(str));
        }
        int i6 = -1;
        new H.S(arrayList2, c6, -1, arrayList3, false, new R0(arrayMap), null);
        if (s6 != null) {
            i6 = s6.f1221c;
            w0Var.a(s6.f1222d);
            c0099s0 = s6.f1220b;
        }
        w0Var.f328Q = C0090n0.p(c0099s0);
        w0Var.f325H = ((Integer) w02.h(C1688a.f12855M, Integer.valueOf(i6))).intValue();
        w0Var.b(new O((CameraCaptureSession.CaptureCallback) w02.h(C1688a.f12859Z, new CameraCaptureSession.CaptureCallback())));
        w0Var.c(A.i.d(w02).c());
    }
}
