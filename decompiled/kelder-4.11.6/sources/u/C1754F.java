package u;

import D.C0073c;
import D.C0080f0;
import D.C0100p0;
import D.C0103r0;
import D.C0111v0;
import D.V0;
import D.a1;
import android.hardware.camera2.CameraCaptureSession;
import android.util.ArrayMap;
import java.util.ArrayList;
import java.util.HashSet;
import t.C1737a;

/* renamed from: u.F, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1754F {

    /* renamed from: a, reason: collision with root package name */
    public static final C1754F f11872a = new C1754F();

    public void a(C0080f0 c0080f0, D.N n4) {
        D.O o6 = (D.O) c0080f0.g(a1.f1050t, null);
        C0111v0 c0111v0 = C0111v0.f1184U;
        C0073c c0073c = D.O.f950i;
        HashSet hashSet = new HashSet();
        C0100p0 s6 = C0100p0.s();
        ArrayList arrayList = new ArrayList();
        C0103r0 a3 = C0103r0.a();
        ArrayList arrayList2 = new ArrayList(hashSet);
        C0111v0 q2 = C0111v0.q(s6);
        ArrayList arrayList3 = new ArrayList(arrayList);
        V0 v02 = V0.f1005b;
        ArrayMap arrayMap = new ArrayMap();
        ArrayMap arrayMap2 = a3.f1006a;
        for (String str : arrayMap2.keySet()) {
            arrayMap.put(str, arrayMap2.get(str));
        }
        int i5 = -1;
        new D.O(arrayList2, q2, -1, false, arrayList3, false, new V0(arrayMap), null);
        if (o6 != null) {
            n4.a(o6.f956e);
            c0111v0 = o6.f953b;
            i5 = o6.f954c;
        }
        n4.f944e = C0100p0.v(c0111v0);
        n4.f942c = ((Integer) c0080f0.g(C1737a.f11773U, Integer.valueOf(i5))).intValue();
        n4.b(new C1758a0((CameraCaptureSession.CaptureCallback) c0080f0.g(C1737a.f11777Y, new C1753E())));
        n4.c(A.g.d(c0080f0).c());
    }
}
