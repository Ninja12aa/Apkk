package com.google.android.recaptcha.internal;

import A7.a;
import B7.i;
import I7.p;
import Q7.C;
import Q7.E;
import Q7.InterfaceC0226g0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import x7.C1498g;
import x7.C1502k;
import z7.InterfaceC1572f;

/* loaded from: classes.dex */
final class zzs extends i implements p {
    int zza;
    final /* synthetic */ zzv zzb;
    final /* synthetic */ String zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzs(zzv zzvVar, String str, InterfaceC1572f interfaceC1572f) {
        super(2, interfaceC1572f);
        this.zzb = zzvVar;
        this.zzc = str;
    }

    @Override // B7.a
    public final InterfaceC1572f create(Object obj, InterfaceC1572f interfaceC1572f) {
        zzs zzsVar = new zzs(this.zzb, this.zzc, interfaceC1572f);
        zzsVar.zzd = obj;
        return zzsVar;
    }

    @Override // I7.p
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzs) create((C) obj, (InterfaceC1572f) obj2)).invokeSuspend(C1502k.f17666a);
    }

    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        zzsi zzq;
        List list;
        a aVar = a.f168a;
        int i9 = this.zza;
        p8.a.B(obj);
        if (i9 == 0) {
            C c3 = (C) this.zzd;
            ArrayList arrayList = new ArrayList();
            zzv zzvVar = this.zzb;
            zzvVar.zzo().put(this.zzc, arrayList);
            ArrayList arrayList2 = new ArrayList();
            list = this.zzb.zzb;
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : list) {
                if (((zzy) obj2).zzf()) {
                    arrayList3.add(obj2);
                }
            }
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                arrayList2.add(E.p(c3, new zzr((zzy) it.next(), this.zzc, arrayList, null)));
            }
            InterfaceC0226g0[] interfaceC0226g0Arr = (InterfaceC0226g0[]) arrayList2.toArray(new InterfaceC0226g0[0]);
            InterfaceC0226g0[] interfaceC0226g0Arr2 = (InterfaceC0226g0[]) Arrays.copyOf(interfaceC0226g0Arr, interfaceC0226g0Arr.length);
            this.zza = 1;
            if (E.o(interfaceC0226g0Arr2, this) == aVar) {
                return aVar;
            }
        }
        zzq = this.zzb.zzq(this.zzc);
        return new C1498g(zzq);
    }
}
