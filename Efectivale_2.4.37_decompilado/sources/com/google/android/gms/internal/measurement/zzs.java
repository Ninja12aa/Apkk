package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class zzs extends zzai {
    final boolean zza;
    final boolean zzb;
    final /* synthetic */ zzt zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzs(zzt zztVar, boolean z6, boolean z7) {
        super("log");
        this.zzc = zztVar;
        this.zza = z6;
        this.zzb = z7;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0080  */
    @Override // com.google.android.gms.internal.measurement.zzai
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final zzap zza(zzg zzgVar, List list) {
        int i6;
        int i7;
        zzr zzrVar;
        zzr zzrVar2;
        zzr zzrVar3;
        zzh.zzi("log", 1, list);
        if (list.size() == 1) {
            zzrVar3 = this.zzc.zza;
            zzrVar3.zza(3, zzgVar.zzb((zzap) list.get(0)).zzi(), Collections.EMPTY_LIST, this.zza, this.zzb);
            return zzap.zzf;
        }
        int zzb = zzh.zzb(zzgVar.zzb((zzap) list.get(0)).zzh().doubleValue());
        if (zzb != 2) {
            i6 = 3;
            if (zzb != 3) {
                if (zzb != 5) {
                    if (zzb == 6) {
                        i7 = 2;
                    }
                } else {
                    i7 = 5;
                }
            } else {
                i7 = 1;
            }
            String zzi = zzgVar.zzb((zzap) list.get(1)).zzi();
            if (list.size() != 2) {
                zzrVar2 = this.zzc.zza;
                zzrVar2.zza(i7, zzi, Collections.EMPTY_LIST, this.zza, this.zzb);
                return zzap.zzf;
            }
            ArrayList arrayList = new ArrayList();
            for (int i8 = 2; i8 < Math.min(list.size(), 5); i8++) {
                arrayList.add(zzgVar.zzb((zzap) list.get(i8)).zzi());
            }
            zzrVar = this.zzc.zza;
            zzrVar.zza(i7, zzi, arrayList, this.zza, this.zzb);
            return zzap.zzf;
        }
        i6 = 4;
        i7 = i6;
        String zzi2 = zzgVar.zzb((zzap) list.get(1)).zzi();
        if (list.size() != 2) {
        }
    }
}
