package com.google.android.recaptcha.internal;

import A7.a;
import Q7.E;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.k;
import x7.C1498g;
import y7.f;
import y7.o;
import z7.InterfaceC1572f;

/* loaded from: classes.dex */
public final class zzl {
    private final List zza;
    private zzek zzb;

    /* JADX WARN: Multi-variable type inference failed */
    public zzl() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    private final void zzh(zze... elements) {
        List list = this.zza;
        k.f(list, "<this>");
        k.f(elements, "elements");
        list.addAll(f.y(elements));
    }

    public final Object zzb(String str, long j9, InterfaceC1572f interfaceC1572f) {
        return E.e(new zzh(this, str, j9, null), interfaceC1572f);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzc(long j9, zzsc zzscVar, zzek zzekVar, InterfaceC1572f interfaceC1572f) {
        zzi zziVar;
        int i9;
        if (interfaceC1572f instanceof zzi) {
            zziVar = (zzi) interfaceC1572f;
            int i10 = zziVar.zzc;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                zziVar.zzc = i10 - Integer.MIN_VALUE;
                Object obj = zziVar.zza;
                a aVar = a.f168a;
                i9 = zziVar.zzc;
                if (i9 != 0) {
                    p8.a.B(obj);
                    zzk zzkVar = new zzk(this, zzekVar, j9, zzscVar, null);
                    zziVar.zzc = 1;
                    obj = E.e(zzkVar, zziVar);
                    if (obj == aVar) {
                        return aVar;
                    }
                } else {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p8.a.B(obj);
                }
                return ((C1498g) obj).f17661a;
            }
        }
        zziVar = new zzi(this, interfaceC1572f);
        Object obj2 = zziVar.zza;
        a aVar2 = a.f168a;
        i9 = zziVar.zzc;
        if (i9 != 0) {
        }
        return ((C1498g) obj2).f17661a;
    }

    public final List zzd() {
        return this.zza;
    }

    public final void zzf(zze... zzeVarArr) {
        zzh((zze[]) Arrays.copyOf(zzeVarArr, 1));
    }

    public final void zzg(zzsr zzsrVar) {
        Iterator it = this.zza.iterator();
        while (it.hasNext()) {
            ((zze) it.next()).zzk(zzsrVar);
        }
    }

    public /* synthetic */ zzl(List list, int i9, kotlin.jvm.internal.f fVar) {
        o oVar = o.f17859a;
        this.zza = new ArrayList();
        zze[] zzeVarArr = (zze[]) oVar.toArray(new zze[0]);
        zzh((zze[]) Arrays.copyOf(zzeVarArr, zzeVarArr.length));
    }
}
