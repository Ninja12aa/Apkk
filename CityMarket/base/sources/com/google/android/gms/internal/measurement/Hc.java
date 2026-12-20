package com.google.android.gms.internal.measurement;

import S5.C1098h3;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class Hc extends S2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f17466c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f17467d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C1682hd f17468e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Hc(C1682hd c1682hd, boolean z10, boolean z11) {
        super("log");
        Objects.requireNonNull(c1682hd);
        this.f17468e = c1682hd;
        this.f17466c = z10;
        this.f17467d = z11;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0077  */
    /* JADX WARN: Code duplicated, block: B:22:0x0088  */
    /* JADX WARN: Code duplicated, block: B:25:0x0097 A[LOOP:0: B:23:0x008d->B:25:0x0097, LOOP_END] */
    @Override // com.google.android.gms.internal.measurement.S2
    public final InterfaceC1858s4 a(P6 p10, List list) {
        int i10;
        int i11;
        A4 a10;
        String strZzc;
        ArrayList arrayList;
        C1828q7.b("log", 1, list);
        int size = list.size();
        C1943x4 c1943x4 = InterfaceC1858s4.f18327X2;
        C1682hd c1682hd = this.f17468e;
        if (size == 1) {
            ((C1098h3) c1682hd.f18054c).a(3, p10.f17634b.b(p10, (InterfaceC1858s4) list.get(0)).zzc(), Collections.emptyList(), this.f17466c, this.f17467d);
            return c1943x4;
        }
        int iG = C1828q7.g(p10.f17634b.b(p10, (InterfaceC1858s4) list.get(0)).zzd().doubleValue());
        if (iG != 2) {
            i10 = 3;
            if (iG == 3) {
                i11 = 1;
            } else if (iG == 5) {
                i11 = 5;
            } else if (iG == 6) {
                i11 = 2;
            }
            InterfaceC1858s4 interfaceC1858s4 = (InterfaceC1858s4) list.get(1);
            a10 = p10.f17634b;
            strZzc = a10.b(p10, interfaceC1858s4).zzc();
            if (list.size() == 2) {
                ((C1098h3) c1682hd.f18054c).a(i11, strZzc, Collections.emptyList(), this.f17466c, this.f17467d);
                return c1943x4;
            }
            arrayList = new ArrayList();
            for (int i12 = 2; i12 < Math.min(list.size(), 5); i12++) {
                arrayList.add(a10.b(p10, (InterfaceC1858s4) list.get(i12)).zzc());
            }
            ((C1098h3) c1682hd.f18054c).a(i11, strZzc, arrayList, this.f17466c, this.f17467d);
            return c1943x4;
        }
        i10 = 4;
        i11 = i10;
        InterfaceC1858s4 interfaceC1858s5 = (InterfaceC1858s4) list.get(1);
        a10 = p10.f17634b;
        strZzc = a10.b(p10, interfaceC1858s5).zzc();
        if (list.size() == 2) {
            ((C1098h3) c1682hd.f18054c).a(i11, strZzc, Collections.emptyList(), this.f17466c, this.f17467d);
            return c1943x4;
        }
        arrayList = new ArrayList();
        while (i12 < Math.min(list.size(), 5)) {
            arrayList.add(a10.b(p10, (InterfaceC1858s4) list.get(i12)).zzc());
        }
        ((C1098h3) c1682hd.f18054c).a(i11, strZzc, arrayList, this.f17466c, this.f17467d);
        return c1943x4;
    }
}
