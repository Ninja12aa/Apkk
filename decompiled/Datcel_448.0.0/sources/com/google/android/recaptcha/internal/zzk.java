package com.google.android.recaptcha.internal;

import A7.a;
import B7.i;
import I7.p;
import Q7.C;
import Q7.E;
import Q7.H;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import x7.C1497f;
import x7.C1498g;
import x7.C1502k;
import z7.InterfaceC1572f;

/* loaded from: classes.dex */
final class zzk extends i implements p {
    int zza;
    final /* synthetic */ zzl zzb;
    final /* synthetic */ zzek zzc;
    final /* synthetic */ long zzd;
    final /* synthetic */ zzsc zze;
    private /* synthetic */ Object zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzk(zzl zzlVar, zzek zzekVar, long j9, zzsc zzscVar, InterfaceC1572f interfaceC1572f) {
        super(2, interfaceC1572f);
        this.zzb = zzlVar;
        this.zzc = zzekVar;
        this.zzd = j9;
        this.zze = zzscVar;
    }

    @Override // B7.a
    public final InterfaceC1572f create(Object obj, InterfaceC1572f interfaceC1572f) {
        zzk zzkVar = new zzk(this.zzb, this.zzc, this.zzd, this.zze, interfaceC1572f);
        zzkVar.zzf = obj;
        return zzkVar;
    }

    @Override // I7.p
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzk) create((C) obj, (InterfaceC1572f) obj2)).invokeSuspend(C1502k.f17666a);
    }

    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        zzen zzenVar;
        Object obj2;
        a aVar = a.f168a;
        if (this.zza != 0) {
            zzenVar = (zzen) this.zzf;
            p8.a.B(obj);
        } else {
            p8.a.B(obj);
            C c3 = (C) this.zzf;
            this.zzb.zzb = this.zzc;
            zzek zzekVar = this.zzc;
            zzekVar.zzc(zzekVar.zzd());
            zzen zzf = zzekVar.zzf(30);
            ArrayList arrayList = new ArrayList();
            Iterator it = this.zzb.zzd().iterator();
            while (it.hasNext()) {
                arrayList.add(E.c(c3, new zzj((zze) it.next(), this.zzd, this.zze, null)));
            }
            H[] hArr = (H[]) arrayList.toArray(new H[0]);
            H[] hArr2 = (H[]) Arrays.copyOf(hArr, hArr.length);
            this.zzf = zzf;
            this.zza = 1;
            obj = E.d(hArr2, this);
            if (obj == aVar) {
                return aVar;
            }
            zzenVar = zzf;
        }
        List list = (List) obj;
        if (list == null || !list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                if (!(((C1498g) it2.next()).f17661a instanceof C1497f)) {
                    zzenVar.zza();
                    obj2 = C1502k.f17666a;
                    break;
                }
            }
        }
        zzbd zzbdVar = new zzbd(zzbb.zzb, zzba.zzY, null);
        zzenVar.zzb(zzbdVar);
        obj2 = p8.a.e(zzbdVar);
        return new C1498g(obj2);
    }
}
