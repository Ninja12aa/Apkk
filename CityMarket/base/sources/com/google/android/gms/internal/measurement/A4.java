package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class A4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f17274a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final M4 f17275b = new M4();

    public A4() {
        a(new C1960y4());
        a(new B4());
        a(new C4());
        a(new F4());
        a(new K4());
        a(new L4());
        a(new N4());
    }

    public final void a(AbstractC1977z4 abstractC1977z4) {
        Iterator it = abstractC1977z4.f18522a.iterator();
        while (it.hasNext()) {
            this.f17274a.put(((zzbk) it.next()).zzb().toString(), abstractC1977z4);
        }
    }

    public final InterfaceC1858s4 b(P6 p10, InterfaceC1858s4 interfaceC1858s4) {
        C1828q7.k(p10);
        if (!(interfaceC1858s4 instanceof C1875t4)) {
            return interfaceC1858s4;
        }
        C1875t4 c1875t4 = (C1875t4) interfaceC1858s4;
        ArrayList arrayList = c1875t4.f18386b;
        HashMap map = this.f17274a;
        String str = c1875t4.f18385a;
        return (map.containsKey(str) ? (AbstractC1977z4) map.get(str) : this.f17275b).a(str, p10, arrayList);
    }
}
