package com.google.android.gms.internal.measurement;

import U2.C0184d;
import com.facebook.appevents.internal.Constants;
import g3.C1378k0;
import g3.CallableC1375j0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* renamed from: com.google.android.gms.internal.measurement.d5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0808d5 extends O1 {

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ int f7296U = 0;

    /* renamed from: V, reason: collision with root package name */
    public final Object f7297V;

    public C0808d5(B.B0 b02) {
        super("internal.eventLogger");
        this.f7297V = b02;
    }

    @Override // com.google.android.gms.internal.measurement.O1
    public final A2 d(G3 g32, List list) {
        TreeMap treeMap;
        switch (this.f7296U) {
            case 0:
                AbstractC0801c8.c(this.f7056S, 3, list);
                String zzc = ((G2) g32.f6848U).e(g32, (A2) list.get(0)).zzc();
                A2 a22 = (A2) list.get(1);
                G2 g2 = (G2) g32.f6848U;
                long l6 = (long) AbstractC0801c8.l(g2.e(g32, a22).c().doubleValue());
                A2 e6 = g2.e(g32, (A2) list.get(2));
                HashMap n4 = e6 instanceof C0994x2 ? AbstractC0801c8.n((C0994x2) e6) : new HashMap();
                B.B0 b02 = (B.B0) this.f7297V;
                b02.getClass();
                HashMap hashMap = new HashMap();
                for (String str : n4.keySet()) {
                    HashMap hashMap2 = ((C0782b) b02.f63T).f7247c;
                    hashMap.put(str, C0782b.b(hashMap2.containsKey(str) ? hashMap2.get(str) : null, str, n4.get(str)));
                }
                ((ArrayList) b02.f65V).add(new C0782b(zzc, l6, hashMap));
                return A2.f6728I;
            case 1:
                AbstractC0801c8.c("getValue", 2, list);
                A2 e7 = ((G2) g32.f6848U).e(g32, (A2) list.get(0));
                A2 e8 = ((G2) g32.f6848U).e(g32, (A2) list.get(1));
                String zzc2 = e7.zzc();
                U.g gVar = (U.g) this.f7297V;
                Map map = (Map) ((C1378k0) gVar.f3122U).f9618V.get((String) gVar.f3121T);
                String str2 = (map == null || !map.containsKey(zzc2)) ? null : (String) map.get(zzc2);
                return str2 != null ? new D2(str2) : e8;
            case 2:
                return A2.f6728I;
            case 3:
                try {
                    return AbstractC0842h.b(((CallableC1375j0) this.f7297V).call());
                } catch (Exception unused) {
                    return A2.f6728I;
                }
            default:
                AbstractC0801c8.c(this.f7056S, 3, list);
                ((G2) g32.f6848U).e(g32, (A2) list.get(0)).zzc();
                A2 a23 = (A2) list.get(1);
                G2 g22 = (G2) g32.f6848U;
                A2 e9 = g22.e(g32, a23);
                if (!(e9 instanceof C1012z2)) {
                    throw new IllegalArgumentException("Invalid callback type");
                }
                A2 e10 = g22.e(g32, (A2) list.get(2));
                if (!(e10 instanceof C0994x2)) {
                    throw new IllegalArgumentException("Invalid callback params");
                }
                C0994x2 c0994x2 = (C0994x2) e10;
                if (!c0994x2.f7660S.containsKey(Constants.GP_IAP_TYPE)) {
                    throw new IllegalArgumentException("Undefined rule type");
                }
                String zzc3 = c0994x2.f(Constants.GP_IAP_TYPE).zzc();
                int k6 = c0994x2.f7660S.containsKey("priority") ? AbstractC0801c8.k(c0994x2.f("priority").c().doubleValue()) : 1000;
                C1012z2 c1012z2 = (C1012z2) e9;
                G2 g23 = (G2) this.f7297V;
                g23.getClass();
                if ("create".equals(zzc3)) {
                    treeMap = (TreeMap) g23.f6845U;
                } else {
                    if (!"edit".equals(zzc3)) {
                        throw new IllegalStateException("Unknown callback type: ".concat(String.valueOf(zzc3)));
                    }
                    treeMap = (TreeMap) g23.f6844T;
                }
                if (treeMap.containsKey(Integer.valueOf(k6))) {
                    k6 = ((Integer) treeMap.lastKey()).intValue() + 1;
                }
                treeMap.put(Integer.valueOf(k6), c1012z2);
                return A2.f6728I;
        }
    }

    public C0808d5(C0184d c0184d) {
        super("internal.logger");
        this.f7297V = c0184d;
        this.f7057T.put("log", new C0790b7(this, false, true));
        this.f7057T.put("silent", new P5("silent", 1));
        ((O1) this.f7057T.get("silent")).l("log", new C0790b7(this, true, true));
        this.f7057T.put("unmonitored", new P5("unmonitored", 2));
        ((O1) this.f7057T.get("unmonitored")).l("log", new C0790b7(this, false, false));
    }

    public C0808d5(G2 g2) {
        super("internal.registerCallback");
        this.f7297V = g2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0808d5(P5 p52, U.g gVar) {
        super("getValue");
        this.f7297V = gVar;
    }

    public C0808d5(CallableC1375j0 callableC1375j0) {
        super("internal.appMetadata");
        this.f7297V = callableC1375j0;
    }
}
