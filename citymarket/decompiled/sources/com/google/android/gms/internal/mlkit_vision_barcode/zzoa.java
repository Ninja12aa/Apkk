package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.List;

/* loaded from: classes.dex */
final class zzoa {
    private final zznz zza;

    private zzoa(zznz zznzVar) {
        zzou.zzb(zznzVar, "output");
        this.zza = zznzVar;
        zznzVar.zza = this;
    }

    public static zzoa zza(zznz zznzVar) {
        zzoa zzoaVar = zznzVar.zza;
        return zzoaVar != null ? zzoaVar : new zzoa(zznzVar);
    }

    public final void zzA(int i10, List<Integer> list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.zza.zzb(i10, list.get(i11).intValue());
                i11++;
            }
            return;
        }
        this.zza.zza(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            i12 += zznz.zzv(list.get(i13).intValue());
        }
        this.zza.zzl(i12);
        while (i11 < list.size()) {
            this.zza.zzk(list.get(i11).intValue());
            i11++;
        }
    }

    public final void zzB(int i10, List<Boolean> list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.zza.zzg(i10, list.get(i11).booleanValue());
                i11++;
            }
            return;
        }
        this.zza.zza(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            list.get(i13).booleanValue();
            i12++;
        }
        this.zza.zzl(i12);
        while (i11 < list.size()) {
            this.zza.zzj(list.get(i11).booleanValue() ? (byte) 1 : (byte) 0);
            i11++;
        }
    }

    public final void zzC(int i10, List<String> list) {
        int i11 = 0;
        if (!(list instanceof zzpb)) {
            while (i11 < list.size()) {
                this.zza.zzh(i10, list.get(i11));
                i11++;
            }
            return;
        }
        zzpb zzpbVar = (zzpb) list;
        while (i11 < list.size()) {
            Object zzf = zzpbVar.zzf(i11);
            if (zzf instanceof String) {
                this.zza.zzh(i10, (String) zzf);
            } else {
                this.zza.zzi(i10, (zzns) zzf);
            }
            i11++;
        }
    }

    public final void zzD(int i10, List<zzns> list) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            this.zza.zzi(i10, list.get(i11));
        }
    }

    public final void zzE(int i10, List<Integer> list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.zza.zzc(i10, list.get(i11).intValue());
                i11++;
            }
            return;
        }
        this.zza.zza(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            i12 += zznz.zzw(list.get(i13).intValue());
        }
        this.zza.zzl(i12);
        while (i11 < list.size()) {
            this.zza.zzl(list.get(i11).intValue());
            i11++;
        }
    }

    public final void zzF(int i10, List<Integer> list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.zza.zzd(i10, list.get(i11).intValue());
                i11++;
            }
            return;
        }
        this.zza.zza(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            list.get(i13).intValue();
            i12 += 4;
        }
        this.zza.zzl(i12);
        while (i11 < list.size()) {
            this.zza.zzm(list.get(i11).intValue());
            i11++;
        }
    }

    public final void zzG(int i10, List<Long> list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.zza.zzf(i10, list.get(i11).longValue());
                i11++;
            }
            return;
        }
        this.zza.zza(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            list.get(i13).longValue();
            i12 += 8;
        }
        this.zza.zzl(i12);
        while (i11 < list.size()) {
            this.zza.zzo(list.get(i11).longValue());
            i11++;
        }
    }

    public final void zzH(int i10, List<Integer> list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.zza.zzc(i10, zznz.zzC(list.get(i11).intValue()));
                i11++;
            }
            return;
        }
        this.zza.zza(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            i12 += zznz.zzw(zznz.zzC(list.get(i13).intValue()));
        }
        this.zza.zzl(i12);
        while (i11 < list.size()) {
            this.zza.zzl(zznz.zzC(list.get(i11).intValue()));
            i11++;
        }
    }

    public final void zzI(int i10, List<Long> list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.zza.zze(i10, zznz.zzD(list.get(i11).longValue()));
                i11++;
            }
            return;
        }
        this.zza.zza(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            i12 += zznz.zzx(zznz.zzD(list.get(i13).longValue()));
        }
        this.zza.zzl(i12);
        while (i11 < list.size()) {
            this.zza.zzn(zznz.zzD(list.get(i11).longValue()));
            i11++;
        }
    }

    public final void zzb(int i10, int i11) {
        this.zza.zzd(i10, i11);
    }

    public final void zzc(int i10, long j10) {
        this.zza.zze(i10, j10);
    }

    public final void zzd(int i10, long j10) {
        this.zza.zzf(i10, j10);
    }

    public final void zze(int i10, float f10) {
        this.zza.zzd(i10, Float.floatToRawIntBits(f10));
    }

    public final void zzf(int i10, double d10) {
        this.zza.zzf(i10, Double.doubleToRawLongBits(d10));
    }

    public final void zzg(int i10, int i11) {
        this.zza.zzb(i10, i11);
    }

    public final void zzh(int i10, long j10) {
        this.zza.zze(i10, j10);
    }

    public final void zzi(int i10, int i11) {
        this.zza.zzb(i10, i11);
    }

    public final void zzj(int i10, long j10) {
        this.zza.zzf(i10, j10);
    }

    public final void zzk(int i10, int i11) {
        this.zza.zzd(i10, i11);
    }

    public final void zzl(int i10, boolean z10) {
        this.zza.zzg(i10, z10);
    }

    public final void zzm(int i10, String str) {
        this.zza.zzh(i10, str);
    }

    public final void zzn(int i10, zzns zznsVar) {
        this.zza.zzi(i10, zznsVar);
    }

    public final void zzo(int i10, int i11) {
        this.zza.zzc(i10, i11);
    }

    public final void zzp(int i10, int i11) {
        this.zza.zzc(i10, zznz.zzC(i11));
    }

    public final void zzq(int i10, long j10) {
        this.zza.zze(i10, zznz.zzD(j10));
    }

    public final void zzr(int i10, Object obj, zzqc zzqcVar) {
        zzpr zzprVar = (zzpr) obj;
        zznx zznxVar = (zznx) this.zza;
        zznxVar.zzl((i10 << 3) | 2);
        zznd zzndVar = (zznd) zzprVar;
        int zzd = zzndVar.zzd();
        if (zzd == -1) {
            zzd = zzqcVar.zzd(zzndVar);
            zzndVar.zze(zzd);
        }
        zznxVar.zzl(zzd);
        zzqcVar.zzh(zzprVar, zznxVar.zza);
    }

    public final void zzs(int i10, Object obj, zzqc zzqcVar) {
        zznz zznzVar = this.zza;
        zznzVar.zza(i10, 3);
        zzqcVar.zzh((zzpr) obj, zznzVar.zza);
        zznzVar.zza(i10, 4);
    }

    public final void zzt(int i10, List<Integer> list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.zza.zzb(i10, list.get(i11).intValue());
                i11++;
            }
            return;
        }
        this.zza.zza(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            i12 += zznz.zzv(list.get(i13).intValue());
        }
        this.zza.zzl(i12);
        while (i11 < list.size()) {
            this.zza.zzk(list.get(i11).intValue());
            i11++;
        }
    }

    public final void zzu(int i10, List<Integer> list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.zza.zzd(i10, list.get(i11).intValue());
                i11++;
            }
            return;
        }
        this.zza.zza(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            list.get(i13).intValue();
            i12 += 4;
        }
        this.zza.zzl(i12);
        while (i11 < list.size()) {
            this.zza.zzm(list.get(i11).intValue());
            i11++;
        }
    }

    public final void zzv(int i10, List<Long> list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.zza.zze(i10, list.get(i11).longValue());
                i11++;
            }
            return;
        }
        this.zza.zza(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            i12 += zznz.zzx(list.get(i13).longValue());
        }
        this.zza.zzl(i12);
        while (i11 < list.size()) {
            this.zza.zzn(list.get(i11).longValue());
            i11++;
        }
    }

    public final void zzw(int i10, List<Long> list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.zza.zze(i10, list.get(i11).longValue());
                i11++;
            }
            return;
        }
        this.zza.zza(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            i12 += zznz.zzx(list.get(i13).longValue());
        }
        this.zza.zzl(i12);
        while (i11 < list.size()) {
            this.zza.zzn(list.get(i11).longValue());
            i11++;
        }
    }

    public final void zzx(int i10, List<Long> list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.zza.zzf(i10, list.get(i11).longValue());
                i11++;
            }
            return;
        }
        this.zza.zza(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            list.get(i13).longValue();
            i12 += 8;
        }
        this.zza.zzl(i12);
        while (i11 < list.size()) {
            this.zza.zzo(list.get(i11).longValue());
            i11++;
        }
    }

    public final void zzy(int i10, List<Float> list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.zza.zzd(i10, Float.floatToRawIntBits(list.get(i11).floatValue()));
                i11++;
            }
            return;
        }
        this.zza.zza(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            list.get(i13).floatValue();
            i12 += 4;
        }
        this.zza.zzl(i12);
        while (i11 < list.size()) {
            this.zza.zzm(Float.floatToRawIntBits(list.get(i11).floatValue()));
            i11++;
        }
    }

    public final void zzz(int i10, List<Double> list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.zza.zzf(i10, Double.doubleToRawLongBits(list.get(i11).doubleValue()));
                i11++;
            }
            return;
        }
        this.zza.zza(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            list.get(i13).doubleValue();
            i12 += 8;
        }
        this.zza.zzl(i12);
        while (i11 < list.size()) {
            this.zza.zzo(Double.doubleToRawLongBits(list.get(i11).doubleValue()));
            i11++;
        }
    }
}
