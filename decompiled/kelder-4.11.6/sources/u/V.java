package u;

import D.C0073c;
import D.C0100p0;
import D.C0103r0;
import D.C0111v0;
import D.InterfaceC0084h0;
import D.Q0;
import D.V0;
import D.a1;
import D.c1;
import D.d1;
import android.content.Context;
import android.util.ArrayMap;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;

/* loaded from: classes.dex */
public final class V implements d1 {

    /* renamed from: b, reason: collision with root package name */
    public final f0 f11920b;

    public V(Context context) {
        this.f11920b = f0.b(context);
    }

    @Override // D.d1
    public final D.S a(c1 c1Var, int i5) {
        int i6;
        C0100p0 s6 = C0100p0.s();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        HashSet hashSet = new HashSet();
        C0100p0 s7 = C0100p0.s();
        ArrayList arrayList = new ArrayList();
        C0103r0 a3 = C0103r0.a();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        int ordinal = c1Var.ordinal();
        if (ordinal != 0) {
            if (ordinal == 3) {
                i6 = 3;
            }
            i6 = 1;
        } else {
            if (i5 == 2) {
                i6 = 5;
            }
            i6 = 1;
        }
        C0073c c0073c = a1.f1049s;
        ArrayList arrayList5 = new ArrayList(linkedHashSet);
        ArrayList arrayList6 = new ArrayList(arrayList2);
        ArrayList arrayList7 = new ArrayList(arrayList3);
        ArrayList arrayList8 = new ArrayList(arrayList4);
        ArrayList arrayList9 = new ArrayList(hashSet);
        C0111v0 q2 = C0111v0.q(s7);
        ArrayList arrayList10 = new ArrayList(arrayList);
        V0 v02 = V0.f1005b;
        ArrayMap arrayMap = new ArrayMap();
        ArrayMap arrayMap2 = a3.f1006a;
        for (String str : arrayMap2.keySet()) {
            arrayMap.put(str, arrayMap2.get(str));
        }
        s6.x(c0073c, new Q0(arrayList5, arrayList6, arrayList7, arrayList8, new D.O(arrayList9, q2, i6, false, arrayList10, false, new V0(arrayMap), null), null, null, null));
        s6.x(a1.f1051u, U.f11919a);
        HashSet hashSet2 = new HashSet();
        C0100p0 s8 = C0100p0.s();
        ArrayList arrayList11 = new ArrayList();
        C0103r0 a6 = C0103r0.a();
        int ordinal2 = c1Var.ordinal();
        int i7 = ordinal2 != 0 ? ordinal2 != 3 ? 1 : 3 : i5 == 2 ? 5 : 2;
        C0073c c0073c2 = a1.f1050t;
        ArrayList arrayList12 = new ArrayList(hashSet2);
        C0111v0 q6 = C0111v0.q(s8);
        ArrayList arrayList13 = new ArrayList(arrayList11);
        V0 v03 = V0.f1005b;
        ArrayMap arrayMap3 = new ArrayMap();
        ArrayMap arrayMap4 = a6.f1006a;
        for (String str2 : arrayMap4.keySet()) {
            arrayMap3.put(str2, arrayMap4.get(str2));
        }
        s6.x(c0073c2, new D.O(arrayList12, q6, i7, false, arrayList13, false, new V0(arrayMap3), null));
        s6.x(a1.f1052v, c1Var == c1.f1064S ? m0.f12054b : C1754F.f11872a);
        c1 c1Var2 = c1.f1065T;
        f0 f0Var = this.f11920b;
        if (c1Var == c1Var2) {
            s6.x(InterfaceC0084h0.f1119o, f0Var.e());
        }
        s6.x(InterfaceC0084h0.j, Integer.valueOf(f0Var.c(true).getRotation()));
        if (c1Var == c1.f1067V || c1Var == c1.f1068W) {
            s6.x(a1.f1055y, Boolean.TRUE);
        }
        return C0111v0.q(s6);
    }
}
