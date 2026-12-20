package com.google.android.gms.internal.measurement;

import com.google.common.collect.AbstractC2394s;
import com.google.common.collect.AbstractC2395t;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.se, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1868se implements com.google.common.util.concurrent.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f18361a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f18362b;

    private C1868se(List list, Executor executor) {
        this.f18361a = list;
        this.f18362b = executor;
    }

    public static C1868se a(AbstractC2395t abstractC2395t, Executor executor) {
        return new C1868se(abstractC2395t, executor);
    }

    @Override // com.google.common.util.concurrent.j
    public final /* bridge */ /* synthetic */ ListenableFuture apply(Object obj) {
        InterfaceC1767me interfaceC1767me = (InterfaceC1767me) obj;
        List list = this.f18361a;
        final int size = list.size();
        final ArrayList arrayList = new ArrayList(size);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((InterfaceC1784ne) it.next()).zza());
        }
        return com.google.common.util.concurrent.t.f(interfaceC1767me.a(dg.b(new com.google.common.util.concurrent.j() { // from class: com.google.android.gms.internal.measurement.re
            @Override // com.google.common.util.concurrent.j
            public final ListenableFuture apply(Object obj2) {
                final InterfaceC1806p2 interfaceC1806p2 = (InterfaceC1806p2) obj2;
                final C1868se c1868se = this.f18308a;
                c1868se.getClass();
                final List list2 = arrayList;
                com.google.common.util.concurrent.t.a aVar = new com.google.common.util.concurrent.t.a(false, AbstractC2395t.p(list2), null);
                final int i10 = size;
                Zf zfA = dg.a(new com.google.common.util.concurrent.i() { // from class: com.google.android.gms.internal.measurement.pe
                    @Override // com.google.common.util.concurrent.i
                    public final /* synthetic */ ListenableFuture call() {
                        C1868se c1868se2 = c1868se;
                        c1868se2.getClass();
                        ListenableFuture listenableFutureC = com.google.common.util.concurrent.t.c(interfaceC1806p2);
                        for (int i11 = 0; i11 < i10; i11++) {
                            if (((Boolean) com.google.common.util.concurrent.t.b((Future) list2.get(i11))).booleanValue()) {
                                final InterfaceC1784ne interfaceC1784ne = (InterfaceC1784ne) c1868se2.f18361a.get(i11);
                                listenableFutureC = com.google.common.util.concurrent.t.f(listenableFutureC, dg.b(new com.google.common.util.concurrent.j() { // from class: com.google.android.gms.internal.measurement.qe
                                    @Override // com.google.common.util.concurrent.j
                                    public final /* synthetic */ ListenableFuture apply(Object obj3) {
                                        return interfaceC1784ne.zzc();
                                    }
                                }), com.google.common.util.concurrent.C.a());
                            }
                        }
                        return listenableFutureC;
                    }
                });
                return new com.google.common.util.concurrent.l((AbstractC2394s<? extends ListenableFuture<?>>) aVar.f21082b, aVar.f21081a, c1868se.f18362b, zfA);
            }
        }), com.google.common.util.concurrent.C.a()), dg.b(new com.google.common.util.concurrent.j() { // from class: com.google.android.gms.internal.measurement.oe
            @Override // com.google.common.util.concurrent.j
            public final ListenableFuture apply(Object obj2) {
                C1868se c1868se = this.f18212a;
                c1868se.getClass();
                int i10 = size;
                ArrayList arrayList2 = new ArrayList(i10);
                for (int i11 = 0; i11 < i10; i11++) {
                    if (((Boolean) com.google.common.util.concurrent.t.b((Future) arrayList.get(i11))).booleanValue()) {
                        arrayList2.add(((InterfaceC1784ne) c1868se.f18361a.get(i11)).zzb());
                    }
                }
                com.google.common.util.concurrent.t.a aVar = new com.google.common.util.concurrent.t.a(true, AbstractC2395t.p(arrayList2), null);
                com.google.common.util.concurrent.k kVar = new com.google.common.util.concurrent.k();
                return new com.google.common.util.concurrent.l((AbstractC2394s<? extends ListenableFuture<?>>) aVar.f21082b, aVar.f21081a, com.google.common.util.concurrent.C.a(), kVar);
            }
        }), com.google.common.util.concurrent.C.a());
    }
}
