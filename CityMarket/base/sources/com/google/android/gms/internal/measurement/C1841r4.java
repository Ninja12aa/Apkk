package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.r4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1841r4 extends S2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f18299c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f18300d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final P6 f18301e;

    private C1841r4(C1841r4 c1841r4) {
        super(c1841r4.f17680a);
        ArrayList arrayList = new ArrayList(c1841r4.f18299c.size());
        this.f18299c = arrayList;
        arrayList.addAll(c1841r4.f18299c);
        ArrayList arrayList2 = new ArrayList(c1841r4.f18300d.size());
        this.f18300d = arrayList2;
        arrayList2.addAll(c1841r4.f18300d);
        this.f18301e = c1841r4.f18301e;
    }

    public C1841r4(String str, List list, List list2, P6 p10) {
        super(str);
        this.f18299c = new ArrayList();
        this.f18301e = p10;
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                this.f18299c.add(((InterfaceC1858s4) it.next()).zzc());
            }
        }
        this.f18300d = new ArrayList(list2);
    }

    @Override // com.google.android.gms.internal.measurement.S2
    public final InterfaceC1858s4 a(P6 p10, List list) {
        C1943x4 c1943x4;
        P6 p6C = this.f18301e.c();
        int i10 = 0;
        while (true) {
            ArrayList arrayList = this.f18299c;
            int size = arrayList.size();
            c1943x4 = InterfaceC1858s4.f18327X2;
            if (i10 >= size) {
                break;
            }
            if (i10 < list.size()) {
                p6C.f((String) arrayList.get(i10), p10.f17634b.b(p10, (InterfaceC1858s4) list.get(i10)));
            } else {
                p6C.f((String) arrayList.get(i10), c1943x4);
            }
            i10++;
        }
        for (InterfaceC1858s4 interfaceC1858s4 : this.f18300d) {
            A4 a10 = p6C.f17634b;
            InterfaceC1858s4 interfaceC1858s4B = a10.b(p6C, interfaceC1858s4);
            if (interfaceC1858s4B instanceof C1875t4) {
                interfaceC1858s4B = a10.b(p6C, interfaceC1858s4);
            }
            if (interfaceC1858s4B instanceof R1) {
                return ((R1) interfaceC1858s4B).f17661a;
            }
        }
        return c1943x4;
    }

    @Override // com.google.android.gms.internal.measurement.S2, com.google.android.gms.internal.measurement.InterfaceC1858s4
    public final InterfaceC1858s4 t() {
        return new C1841r4(this);
    }
}
