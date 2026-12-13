package com.google.android.recaptcha.internal;

import A7.a;
import Q7.E;
import o4.AbstractC1032b;
import x7.InterfaceC1495d;
import z7.InterfaceC1572f;

/* loaded from: classes.dex */
public final class zzfj {
    private final InterfaceC1495d zza;

    public zzfj() {
        int i9 = zzav.zza;
        this.zza = AbstractC1032b.D(zzfi.zza);
    }

    public static final /* synthetic */ zzex zza(zzfj zzfjVar) {
        return (zzex) zzfjVar.zza.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object zzc(zzfj zzfjVar, zzbr zzbrVar, zzsp zzspVar, InterfaceC1572f interfaceC1572f) {
        zzfg zzfgVar;
        int i9;
        if (interfaceC1572f instanceof zzfg) {
            zzfgVar = (zzfg) interfaceC1572f;
            int i10 = zzfgVar.zzc;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                zzfgVar.zzc = i10 - Integer.MIN_VALUE;
                Object obj = zzfgVar.zza;
                a aVar = a.f168a;
                i9 = zzfgVar.zzc;
                if (i9 == 0) {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p8.a.B(obj);
                    return obj;
                }
                p8.a.B(obj);
                zzfh zzfhVar = new zzfh(zzfjVar, zzbrVar, zzspVar, null);
                zzfgVar.zzc = 1;
                Object e9 = E.e(zzfhVar, zzfgVar);
                return e9 == aVar ? aVar : e9;
            }
        }
        zzfgVar = new zzfg(zzfjVar, interfaceC1572f);
        Object obj2 = zzfgVar.zza;
        a aVar2 = a.f168a;
        i9 = zzfgVar.zzc;
        if (i9 == 0) {
        }
    }

    public final Object zzb(zzbr zzbrVar, zzsp zzspVar, InterfaceC1572f interfaceC1572f) {
        return zzc(this, zzbrVar, zzspVar, interfaceC1572f);
    }
}
