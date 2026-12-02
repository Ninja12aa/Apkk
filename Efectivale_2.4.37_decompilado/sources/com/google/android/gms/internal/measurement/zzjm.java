package com.google.android.gms.internal.measurement;

import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class zzjm implements zznf {
    private final zzjl zza;

    private zzjm(zzjl zzjlVar) {
        zzkm.zzf(zzjlVar, "output");
        this.zza = zzjlVar;
        zzjlVar.zza = this;
    }

    public static zzjm zza(zzjl zzjlVar) {
        zzjm zzjmVar = zzjlVar.zza;
        if (zzjmVar != null) {
            return zzjmVar;
        }
        return new zzjm(zzjlVar);
    }

    @Override // com.google.android.gms.internal.measurement.zznf
    public final void zzA(int i6, int i7) {
        this.zza.zzp(i6, (i7 >> 31) ^ (i7 + i7));
    }

    @Override // com.google.android.gms.internal.measurement.zznf
    public final void zzB(int i6, List list, boolean z6) {
        int i7 = 0;
        if (z6) {
            this.zza.zzo(i6, 2);
            int i8 = 0;
            for (int i9 = 0; i9 < list.size(); i9++) {
                int intValue = ((Integer) list.get(i9)).intValue();
                i8 += zzjl.zzA((intValue >> 31) ^ (intValue + intValue));
            }
            this.zza.zzq(i8);
            while (i7 < list.size()) {
                zzjl zzjlVar = this.zza;
                int intValue2 = ((Integer) list.get(i7)).intValue();
                zzjlVar.zzq((intValue2 >> 31) ^ (intValue2 + intValue2));
                i7++;
            }
            return;
        }
        while (i7 < list.size()) {
            zzjl zzjlVar2 = this.zza;
            int intValue3 = ((Integer) list.get(i7)).intValue();
            zzjlVar2.zzp(i6, (intValue3 >> 31) ^ (intValue3 + intValue3));
            i7++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zznf
    public final void zzC(int i6, long j6) {
        this.zza.zzr(i6, (j6 >> 63) ^ (j6 + j6));
    }

    @Override // com.google.android.gms.internal.measurement.zznf
    public final void zzD(int i6, List list, boolean z6) {
        int i7 = 0;
        if (z6) {
            this.zza.zzo(i6, 2);
            int i8 = 0;
            for (int i9 = 0; i9 < list.size(); i9++) {
                long longValue = ((Long) list.get(i9)).longValue();
                i8 += zzjl.zzB((longValue >> 63) ^ (longValue + longValue));
            }
            this.zza.zzq(i8);
            while (i7 < list.size()) {
                zzjl zzjlVar = this.zza;
                long longValue2 = ((Long) list.get(i7)).longValue();
                zzjlVar.zzs((longValue2 >> 63) ^ (longValue2 + longValue2));
                i7++;
            }
            return;
        }
        while (i7 < list.size()) {
            zzjl zzjlVar2 = this.zza;
            long longValue3 = ((Long) list.get(i7)).longValue();
            zzjlVar2.zzr(i6, (longValue3 >> 63) ^ (longValue3 + longValue3));
            i7++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zznf
    @Deprecated
    public final void zzE(int i6) {
        this.zza.zzo(i6, 3);
    }

    @Override // com.google.android.gms.internal.measurement.zznf
    public final void zzF(int i6, String str) {
        this.zza.zzm(i6, str);
    }

    @Override // com.google.android.gms.internal.measurement.zznf
    public final void zzG(int i6, List list) {
        int i7 = 0;
        if (list instanceof zzkt) {
            zzkt zzktVar = (zzkt) list;
            while (i7 < list.size()) {
                Object zzf = zzktVar.zzf(i7);
                if (zzf instanceof String) {
                    this.zza.zzm(i6, (String) zzf);
                } else {
                    this.zza.zze(i6, (zzjd) zzf);
                }
                i7++;
            }
            return;
        }
        while (i7 < list.size()) {
            this.zza.zzm(i6, (String) list.get(i7));
            i7++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zznf
    public final void zzH(int i6, int i7) {
        this.zza.zzp(i6, i7);
    }

    @Override // com.google.android.gms.internal.measurement.zznf
    public final void zzI(int i6, List list, boolean z6) {
        int i7 = 0;
        if (z6) {
            this.zza.zzo(i6, 2);
            int i8 = 0;
            for (int i9 = 0; i9 < list.size(); i9++) {
                i8 += zzjl.zzA(((Integer) list.get(i9)).intValue());
            }
            this.zza.zzq(i8);
            while (i7 < list.size()) {
                this.zza.zzq(((Integer) list.get(i7)).intValue());
                i7++;
            }
            return;
        }
        while (i7 < list.size()) {
            this.zza.zzp(i6, ((Integer) list.get(i7)).intValue());
            i7++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zznf
    public final void zzJ(int i6, long j6) {
        this.zza.zzr(i6, j6);
    }

    @Override // com.google.android.gms.internal.measurement.zznf
    public final void zzK(int i6, List list, boolean z6) {
        int i7 = 0;
        if (z6) {
            this.zza.zzo(i6, 2);
            int i8 = 0;
            for (int i9 = 0; i9 < list.size(); i9++) {
                i8 += zzjl.zzB(((Long) list.get(i9)).longValue());
            }
            this.zza.zzq(i8);
            while (i7 < list.size()) {
                this.zza.zzs(((Long) list.get(i7)).longValue());
                i7++;
            }
            return;
        }
        while (i7 < list.size()) {
            this.zza.zzr(i6, ((Long) list.get(i7)).longValue());
            i7++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zznf
    public final void zzb(int i6, boolean z6) {
        this.zza.zzd(i6, z6);
    }

    @Override // com.google.android.gms.internal.measurement.zznf
    public final void zzc(int i6, List list, boolean z6) {
        int i7 = 0;
        if (z6) {
            this.zza.zzo(i6, 2);
            int i8 = 0;
            for (int i9 = 0; i9 < list.size(); i9++) {
                ((Boolean) list.get(i9)).getClass();
                i8++;
            }
            this.zza.zzq(i8);
            while (i7 < list.size()) {
                this.zza.zzb(((Boolean) list.get(i7)).booleanValue() ? (byte) 1 : (byte) 0);
                i7++;
            }
            return;
        }
        while (i7 < list.size()) {
            this.zza.zzd(i6, ((Boolean) list.get(i7)).booleanValue());
            i7++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zznf
    public final void zzd(int i6, zzjd zzjdVar) {
        this.zza.zze(i6, zzjdVar);
    }

    @Override // com.google.android.gms.internal.measurement.zznf
    public final void zze(int i6, List list) {
        for (int i7 = 0; i7 < list.size(); i7++) {
            this.zza.zze(i6, (zzjd) list.get(i7));
        }
    }

    @Override // com.google.android.gms.internal.measurement.zznf
    public final void zzf(int i6, double d6) {
        this.zza.zzh(i6, Double.doubleToRawLongBits(d6));
    }

    @Override // com.google.android.gms.internal.measurement.zznf
    public final void zzg(int i6, List list, boolean z6) {
        int i7 = 0;
        if (z6) {
            this.zza.zzo(i6, 2);
            int i8 = 0;
            for (int i9 = 0; i9 < list.size(); i9++) {
                ((Double) list.get(i9)).getClass();
                i8 += 8;
            }
            this.zza.zzq(i8);
            while (i7 < list.size()) {
                this.zza.zzi(Double.doubleToRawLongBits(((Double) list.get(i7)).doubleValue()));
                i7++;
            }
            return;
        }
        while (i7 < list.size()) {
            this.zza.zzh(i6, Double.doubleToRawLongBits(((Double) list.get(i7)).doubleValue()));
            i7++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zznf
    @Deprecated
    public final void zzh(int i6) {
        this.zza.zzo(i6, 4);
    }

    @Override // com.google.android.gms.internal.measurement.zznf
    public final void zzi(int i6, int i7) {
        this.zza.zzj(i6, i7);
    }

    @Override // com.google.android.gms.internal.measurement.zznf
    public final void zzj(int i6, List list, boolean z6) {
        int i7 = 0;
        if (z6) {
            this.zza.zzo(i6, 2);
            int i8 = 0;
            for (int i9 = 0; i9 < list.size(); i9++) {
                i8 += zzjl.zzv(((Integer) list.get(i9)).intValue());
            }
            this.zza.zzq(i8);
            while (i7 < list.size()) {
                this.zza.zzk(((Integer) list.get(i7)).intValue());
                i7++;
            }
            return;
        }
        while (i7 < list.size()) {
            this.zza.zzj(i6, ((Integer) list.get(i7)).intValue());
            i7++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zznf
    public final void zzk(int i6, int i7) {
        this.zza.zzf(i6, i7);
    }

    @Override // com.google.android.gms.internal.measurement.zznf
    public final void zzl(int i6, List list, boolean z6) {
        int i7 = 0;
        if (z6) {
            this.zza.zzo(i6, 2);
            int i8 = 0;
            for (int i9 = 0; i9 < list.size(); i9++) {
                ((Integer) list.get(i9)).getClass();
                i8 += 4;
            }
            this.zza.zzq(i8);
            while (i7 < list.size()) {
                this.zza.zzg(((Integer) list.get(i7)).intValue());
                i7++;
            }
            return;
        }
        while (i7 < list.size()) {
            this.zza.zzf(i6, ((Integer) list.get(i7)).intValue());
            i7++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zznf
    public final void zzm(int i6, long j6) {
        this.zza.zzh(i6, j6);
    }

    @Override // com.google.android.gms.internal.measurement.zznf
    public final void zzn(int i6, List list, boolean z6) {
        int i7 = 0;
        if (z6) {
            this.zza.zzo(i6, 2);
            int i8 = 0;
            for (int i9 = 0; i9 < list.size(); i9++) {
                ((Long) list.get(i9)).getClass();
                i8 += 8;
            }
            this.zza.zzq(i8);
            while (i7 < list.size()) {
                this.zza.zzi(((Long) list.get(i7)).longValue());
                i7++;
            }
            return;
        }
        while (i7 < list.size()) {
            this.zza.zzh(i6, ((Long) list.get(i7)).longValue());
            i7++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zznf
    public final void zzo(int i6, float f6) {
        this.zza.zzf(i6, Float.floatToRawIntBits(f6));
    }

    @Override // com.google.android.gms.internal.measurement.zznf
    public final void zzp(int i6, List list, boolean z6) {
        int i7 = 0;
        if (z6) {
            this.zza.zzo(i6, 2);
            int i8 = 0;
            for (int i9 = 0; i9 < list.size(); i9++) {
                ((Float) list.get(i9)).getClass();
                i8 += 4;
            }
            this.zza.zzq(i8);
            while (i7 < list.size()) {
                this.zza.zzg(Float.floatToRawIntBits(((Float) list.get(i7)).floatValue()));
                i7++;
            }
            return;
        }
        while (i7 < list.size()) {
            this.zza.zzf(i6, Float.floatToRawIntBits(((Float) list.get(i7)).floatValue()));
            i7++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zznf
    public final void zzq(int i6, Object obj, zzlw zzlwVar) {
        zzjl zzjlVar = this.zza;
        zzjlVar.zzo(i6, 3);
        zzlwVar.zzi((zzll) obj, zzjlVar.zza);
        zzjlVar.zzo(i6, 4);
    }

    @Override // com.google.android.gms.internal.measurement.zznf
    public final void zzr(int i6, int i7) {
        this.zza.zzj(i6, i7);
    }

    @Override // com.google.android.gms.internal.measurement.zznf
    public final void zzs(int i6, List list, boolean z6) {
        int i7 = 0;
        if (z6) {
            this.zza.zzo(i6, 2);
            int i8 = 0;
            for (int i9 = 0; i9 < list.size(); i9++) {
                i8 += zzjl.zzv(((Integer) list.get(i9)).intValue());
            }
            this.zza.zzq(i8);
            while (i7 < list.size()) {
                this.zza.zzk(((Integer) list.get(i7)).intValue());
                i7++;
            }
            return;
        }
        while (i7 < list.size()) {
            this.zza.zzj(i6, ((Integer) list.get(i7)).intValue());
            i7++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zznf
    public final void zzt(int i6, long j6) {
        this.zza.zzr(i6, j6);
    }

    @Override // com.google.android.gms.internal.measurement.zznf
    public final void zzu(int i6, List list, boolean z6) {
        int i7 = 0;
        if (z6) {
            this.zza.zzo(i6, 2);
            int i8 = 0;
            for (int i9 = 0; i9 < list.size(); i9++) {
                i8 += zzjl.zzB(((Long) list.get(i9)).longValue());
            }
            this.zza.zzq(i8);
            while (i7 < list.size()) {
                this.zza.zzs(((Long) list.get(i7)).longValue());
                i7++;
            }
            return;
        }
        while (i7 < list.size()) {
            this.zza.zzr(i6, ((Long) list.get(i7)).longValue());
            i7++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zznf
    public final void zzv(int i6, Object obj, zzlw zzlwVar) {
        Object obj2 = (zzll) obj;
        zzji zzjiVar = (zzji) this.zza;
        zzjiVar.zzq((i6 << 3) | 2);
        zzin zzinVar = (zzin) obj2;
        int zzbr = zzinVar.zzbr();
        if (zzbr == -1) {
            zzbr = zzlwVar.zza(zzinVar);
            zzinVar.zzbu(zzbr);
        }
        zzjiVar.zzq(zzbr);
        zzlwVar.zzi(obj2, zzjiVar.zza);
    }

    @Override // com.google.android.gms.internal.measurement.zznf
    public final void zzw(int i6, int i7) {
        this.zza.zzf(i6, i7);
    }

    @Override // com.google.android.gms.internal.measurement.zznf
    public final void zzx(int i6, List list, boolean z6) {
        int i7 = 0;
        if (z6) {
            this.zza.zzo(i6, 2);
            int i8 = 0;
            for (int i9 = 0; i9 < list.size(); i9++) {
                ((Integer) list.get(i9)).getClass();
                i8 += 4;
            }
            this.zza.zzq(i8);
            while (i7 < list.size()) {
                this.zza.zzg(((Integer) list.get(i7)).intValue());
                i7++;
            }
            return;
        }
        while (i7 < list.size()) {
            this.zza.zzf(i6, ((Integer) list.get(i7)).intValue());
            i7++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zznf
    public final void zzy(int i6, long j6) {
        this.zza.zzh(i6, j6);
    }

    @Override // com.google.android.gms.internal.measurement.zznf
    public final void zzz(int i6, List list, boolean z6) {
        int i7 = 0;
        if (z6) {
            this.zza.zzo(i6, 2);
            int i8 = 0;
            for (int i9 = 0; i9 < list.size(); i9++) {
                ((Long) list.get(i9)).getClass();
                i8 += 8;
            }
            this.zza.zzq(i8);
            while (i7 < list.size()) {
                this.zza.zzi(((Long) list.get(i7)).longValue());
                i7++;
            }
            return;
        }
        while (i7 < list.size()) {
            this.zza.zzh(i6, ((Long) list.get(i7)).longValue());
            i7++;
        }
    }
}
