package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.z2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1012z2 extends O1 {

    /* renamed from: U, reason: collision with root package name */
    public final ArrayList f7689U;

    /* renamed from: V, reason: collision with root package name */
    public final ArrayList f7690V;

    /* renamed from: W, reason: collision with root package name */
    public final G3 f7691W;

    public C1012z2(C1012z2 c1012z2) {
        super(c1012z2.f7056S);
        ArrayList arrayList = new ArrayList(c1012z2.f7689U.size());
        this.f7689U = arrayList;
        arrayList.addAll(c1012z2.f7689U);
        ArrayList arrayList2 = new ArrayList(c1012z2.f7690V.size());
        this.f7690V = arrayList2;
        arrayList2.addAll(c1012z2.f7690V);
        this.f7691W = c1012z2.f7691W;
    }

    @Override // com.google.android.gms.internal.measurement.O1
    public final A2 d(G3 g32, List list) {
        E2 e22;
        G3 d4 = this.f7691W.d();
        int i5 = 0;
        while (true) {
            ArrayList arrayList = this.f7689U;
            int size = arrayList.size();
            e22 = A2.f6728I;
            if (i5 >= size) {
                break;
            }
            if (i5 < list.size()) {
                d4.g((String) arrayList.get(i5), ((G2) g32.f6848U).e(g32, (A2) list.get(i5)));
            } else {
                d4.g((String) arrayList.get(i5), e22);
            }
            i5++;
        }
        Iterator it = this.f7690V.iterator();
        while (it.hasNext()) {
            A2 a22 = (A2) it.next();
            G2 g2 = (G2) d4.f6848U;
            A2 e6 = g2.e(d4, a22);
            if (e6 instanceof B2) {
                e6 = g2.e(d4, a22);
            }
            if (e6 instanceof S0) {
                return ((S0) e6).f7111S;
            }
        }
        return e22;
    }

    @Override // com.google.android.gms.internal.measurement.O1, com.google.android.gms.internal.measurement.A2
    public final A2 p() {
        return new C1012z2(this);
    }

    public C1012z2(String str, ArrayList arrayList, List list, G3 g32) {
        super(str);
        this.f7689U = new ArrayList();
        this.f7691W = g32;
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                this.f7689U.add(((A2) it.next()).zzc());
            }
        }
        this.f7690V = new ArrayList(list);
    }
}
