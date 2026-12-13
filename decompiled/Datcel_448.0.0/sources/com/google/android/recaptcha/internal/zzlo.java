package com.google.android.recaptcha.internal;

import java.util.List;

/* loaded from: classes.dex */
final class zzlo implements zzpy {
    private final zzln zza;

    private zzlo(zzln zzlnVar) {
        byte[] bArr = zznl.zzb;
        this.zza = zzlnVar;
        zzlnVar.zza = this;
    }

    public static zzlo zza(zzln zzlnVar) {
        zzlo zzloVar = zzlnVar.zza;
        return zzloVar != null ? zzloVar : new zzlo(zzlnVar);
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzA(int i9, List list, boolean z8) {
        int i10 = 0;
        if (!(list instanceof zznx)) {
            if (!z8) {
                while (i10 < list.size()) {
                    this.zza.zzh(i9, ((Long) list.get(i10)).longValue());
                    i10++;
                }
                return;
            }
            this.zza.zzr(i9, 2);
            int i11 = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                ((Long) list.get(i12)).getClass();
                i11 += 8;
            }
            this.zza.zzt(i11);
            while (i10 < list.size()) {
                this.zza.zzi(((Long) list.get(i10)).longValue());
                i10++;
            }
            return;
        }
        zznx zznxVar = (zznx) list;
        if (!z8) {
            while (i10 < zznxVar.size()) {
                this.zza.zzh(i9, zznxVar.zze(i10));
                i10++;
            }
            return;
        }
        this.zza.zzr(i9, 2);
        int i13 = 0;
        for (int i14 = 0; i14 < zznxVar.size(); i14++) {
            zznxVar.zze(i14);
            i13 += 8;
        }
        this.zza.zzt(i13);
        while (i10 < zznxVar.size()) {
            this.zza.zzi(zznxVar.zze(i10));
            i10++;
        }
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzB(int i9, int i10) {
        this.zza.zzs(i9, (i10 >> 31) ^ (i10 + i10));
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzC(int i9, List list, boolean z8) {
        int i10 = 0;
        if (!(list instanceof zzne)) {
            if (!z8) {
                while (i10 < list.size()) {
                    zzln zzlnVar = this.zza;
                    int intValue = ((Integer) list.get(i10)).intValue();
                    zzlnVar.zzs(i9, (intValue >> 31) ^ (intValue + intValue));
                    i10++;
                }
                return;
            }
            this.zza.zzr(i9, 2);
            int i11 = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                int intValue2 = ((Integer) list.get(i12)).intValue();
                i11 += zzln.zzA((intValue2 >> 31) ^ (intValue2 + intValue2));
            }
            this.zza.zzt(i11);
            while (i10 < list.size()) {
                zzln zzlnVar2 = this.zza;
                int intValue3 = ((Integer) list.get(i10)).intValue();
                zzlnVar2.zzt((intValue3 >> 31) ^ (intValue3 + intValue3));
                i10++;
            }
            return;
        }
        zzne zzneVar = (zzne) list;
        if (!z8) {
            while (i10 < zzneVar.size()) {
                zzln zzlnVar3 = this.zza;
                int zze = zzneVar.zze(i10);
                zzlnVar3.zzs(i9, (zze >> 31) ^ (zze + zze));
                i10++;
            }
            return;
        }
        this.zza.zzr(i9, 2);
        int i13 = 0;
        for (int i14 = 0; i14 < zzneVar.size(); i14++) {
            int zze2 = zzneVar.zze(i14);
            i13 += zzln.zzA((zze2 >> 31) ^ (zze2 + zze2));
        }
        this.zza.zzt(i13);
        while (i10 < zzneVar.size()) {
            zzln zzlnVar4 = this.zza;
            int zze3 = zzneVar.zze(i10);
            zzlnVar4.zzt((zze3 >> 31) ^ (zze3 + zze3));
            i10++;
        }
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzD(int i9, long j9) {
        this.zza.zzu(i9, (j9 >> 63) ^ (j9 + j9));
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzE(int i9, List list, boolean z8) {
        int i10 = 0;
        if (!(list instanceof zznx)) {
            if (!z8) {
                while (i10 < list.size()) {
                    zzln zzlnVar = this.zza;
                    long longValue = ((Long) list.get(i10)).longValue();
                    zzlnVar.zzu(i9, (longValue >> 63) ^ (longValue + longValue));
                    i10++;
                }
                return;
            }
            this.zza.zzr(i9, 2);
            int i11 = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                long longValue2 = ((Long) list.get(i12)).longValue();
                i11 += zzln.zzB((longValue2 >> 63) ^ (longValue2 + longValue2));
            }
            this.zza.zzt(i11);
            while (i10 < list.size()) {
                zzln zzlnVar2 = this.zza;
                long longValue3 = ((Long) list.get(i10)).longValue();
                zzlnVar2.zzv((longValue3 >> 63) ^ (longValue3 + longValue3));
                i10++;
            }
            return;
        }
        zznx zznxVar = (zznx) list;
        if (!z8) {
            while (i10 < zznxVar.size()) {
                zzln zzlnVar3 = this.zza;
                long zze = zznxVar.zze(i10);
                zzlnVar3.zzu(i9, (zze >> 63) ^ (zze + zze));
                i10++;
            }
            return;
        }
        this.zza.zzr(i9, 2);
        int i13 = 0;
        for (int i14 = 0; i14 < zznxVar.size(); i14++) {
            long zze2 = zznxVar.zze(i14);
            i13 += zzln.zzB((zze2 >> 63) ^ (zze2 + zze2));
        }
        this.zza.zzt(i13);
        while (i10 < zznxVar.size()) {
            zzln zzlnVar4 = this.zza;
            long zze3 = zznxVar.zze(i10);
            zzlnVar4.zzv((zze3 >> 63) ^ (zze3 + zze3));
            i10++;
        }
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    @Deprecated
    public final void zzF(int i9) {
        this.zza.zzr(i9, 3);
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzG(int i9, String str) {
        this.zza.zzp(i9, str);
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzH(int i9, List list) {
        int i10 = 0;
        if (!(list instanceof zznu)) {
            while (i10 < list.size()) {
                this.zza.zzp(i9, (String) list.get(i10));
                i10++;
            }
            return;
        }
        zznu zznuVar = (zznu) list;
        while (i10 < list.size()) {
            Object zzc = zznuVar.zzc();
            if (zzc instanceof String) {
                this.zza.zzp(i9, (String) zzc);
            } else {
                this.zza.zze(i9, (zzle) zzc);
            }
            i10++;
        }
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzI(int i9, int i10) {
        this.zza.zzs(i9, i10);
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzJ(int i9, List list, boolean z8) {
        int i10 = 0;
        if (!(list instanceof zzne)) {
            if (!z8) {
                while (i10 < list.size()) {
                    this.zza.zzs(i9, ((Integer) list.get(i10)).intValue());
                    i10++;
                }
                return;
            }
            this.zza.zzr(i9, 2);
            int i11 = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                i11 += zzln.zzA(((Integer) list.get(i12)).intValue());
            }
            this.zza.zzt(i11);
            while (i10 < list.size()) {
                this.zza.zzt(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return;
        }
        zzne zzneVar = (zzne) list;
        if (!z8) {
            while (i10 < zzneVar.size()) {
                this.zza.zzs(i9, zzneVar.zze(i10));
                i10++;
            }
            return;
        }
        this.zza.zzr(i9, 2);
        int i13 = 0;
        for (int i14 = 0; i14 < zzneVar.size(); i14++) {
            i13 += zzln.zzA(zzneVar.zze(i14));
        }
        this.zza.zzt(i13);
        while (i10 < zzneVar.size()) {
            this.zza.zzt(zzneVar.zze(i10));
            i10++;
        }
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzK(int i9, long j9) {
        this.zza.zzu(i9, j9);
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzL(int i9, List list, boolean z8) {
        int i10 = 0;
        if (!(list instanceof zznx)) {
            if (!z8) {
                while (i10 < list.size()) {
                    this.zza.zzu(i9, ((Long) list.get(i10)).longValue());
                    i10++;
                }
                return;
            }
            this.zza.zzr(i9, 2);
            int i11 = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                i11 += zzln.zzB(((Long) list.get(i12)).longValue());
            }
            this.zza.zzt(i11);
            while (i10 < list.size()) {
                this.zza.zzv(((Long) list.get(i10)).longValue());
                i10++;
            }
            return;
        }
        zznx zznxVar = (zznx) list;
        if (!z8) {
            while (i10 < zznxVar.size()) {
                this.zza.zzu(i9, zznxVar.zze(i10));
                i10++;
            }
            return;
        }
        this.zza.zzr(i9, 2);
        int i13 = 0;
        for (int i14 = 0; i14 < zznxVar.size(); i14++) {
            i13 += zzln.zzB(zznxVar.zze(i14));
        }
        this.zza.zzt(i13);
        while (i10 < zznxVar.size()) {
            this.zza.zzv(zznxVar.zze(i10));
            i10++;
        }
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzb(int i9, boolean z8) {
        this.zza.zzd(i9, z8);
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzc(int i9, List list, boolean z8) {
        int i10 = 0;
        if (!(list instanceof zzkv)) {
            if (!z8) {
                while (i10 < list.size()) {
                    this.zza.zzd(i9, ((Boolean) list.get(i10)).booleanValue());
                    i10++;
                }
                return;
            }
            this.zza.zzr(i9, 2);
            int i11 = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                ((Boolean) list.get(i12)).getClass();
                i11++;
            }
            this.zza.zzt(i11);
            while (i10 < list.size()) {
                this.zza.zzb(((Boolean) list.get(i10)).booleanValue() ? (byte) 1 : (byte) 0);
                i10++;
            }
            return;
        }
        zzkv zzkvVar = (zzkv) list;
        if (!z8) {
            while (i10 < zzkvVar.size()) {
                this.zza.zzd(i9, zzkvVar.zzf(i10));
                i10++;
            }
            return;
        }
        this.zza.zzr(i9, 2);
        int i13 = 0;
        for (int i14 = 0; i14 < zzkvVar.size(); i14++) {
            zzkvVar.zzf(i14);
            i13++;
        }
        this.zza.zzt(i13);
        while (i10 < zzkvVar.size()) {
            this.zza.zzb(zzkvVar.zzf(i10) ? (byte) 1 : (byte) 0);
            i10++;
        }
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzd(int i9, zzle zzleVar) {
        this.zza.zze(i9, zzleVar);
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zze(int i9, List list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            this.zza.zze(i9, (zzle) list.get(i10));
        }
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzf(int i9, double d4) {
        this.zza.zzh(i9, Double.doubleToRawLongBits(d4));
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzg(int i9, List list, boolean z8) {
        int i10 = 0;
        if (!(list instanceof zzmi)) {
            if (!z8) {
                while (i10 < list.size()) {
                    this.zza.zzh(i9, Double.doubleToRawLongBits(((Double) list.get(i10)).doubleValue()));
                    i10++;
                }
                return;
            }
            this.zza.zzr(i9, 2);
            int i11 = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                ((Double) list.get(i12)).getClass();
                i11 += 8;
            }
            this.zza.zzt(i11);
            while (i10 < list.size()) {
                this.zza.zzi(Double.doubleToRawLongBits(((Double) list.get(i10)).doubleValue()));
                i10++;
            }
            return;
        }
        zzmi zzmiVar = (zzmi) list;
        if (!z8) {
            while (i10 < zzmiVar.size()) {
                this.zza.zzh(i9, Double.doubleToRawLongBits(zzmiVar.zze(i10)));
                i10++;
            }
            return;
        }
        this.zza.zzr(i9, 2);
        int i13 = 0;
        for (int i14 = 0; i14 < zzmiVar.size(); i14++) {
            zzmiVar.zze(i14);
            i13 += 8;
        }
        this.zza.zzt(i13);
        while (i10 < zzmiVar.size()) {
            this.zza.zzi(Double.doubleToRawLongBits(zzmiVar.zze(i10)));
            i10++;
        }
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    @Deprecated
    public final void zzh(int i9) {
        this.zza.zzr(i9, 4);
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzi(int i9, int i10) {
        this.zza.zzj(i9, i10);
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzj(int i9, List list, boolean z8) {
        int i10 = 0;
        if (!(list instanceof zzne)) {
            if (!z8) {
                while (i10 < list.size()) {
                    this.zza.zzj(i9, ((Integer) list.get(i10)).intValue());
                    i10++;
                }
                return;
            }
            this.zza.zzr(i9, 2);
            int i11 = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                i11 += zzln.zzB(((Integer) list.get(i12)).intValue());
            }
            this.zza.zzt(i11);
            while (i10 < list.size()) {
                this.zza.zzk(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return;
        }
        zzne zzneVar = (zzne) list;
        if (!z8) {
            while (i10 < zzneVar.size()) {
                this.zza.zzj(i9, zzneVar.zze(i10));
                i10++;
            }
            return;
        }
        this.zza.zzr(i9, 2);
        int i13 = 0;
        for (int i14 = 0; i14 < zzneVar.size(); i14++) {
            i13 += zzln.zzB(zzneVar.zze(i14));
        }
        this.zza.zzt(i13);
        while (i10 < zzneVar.size()) {
            this.zza.zzk(zzneVar.zze(i10));
            i10++;
        }
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzk(int i9, int i10) {
        this.zza.zzf(i9, i10);
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzl(int i9, List list, boolean z8) {
        int i10 = 0;
        if (!(list instanceof zzne)) {
            if (!z8) {
                while (i10 < list.size()) {
                    this.zza.zzf(i9, ((Integer) list.get(i10)).intValue());
                    i10++;
                }
                return;
            }
            this.zza.zzr(i9, 2);
            int i11 = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                ((Integer) list.get(i12)).getClass();
                i11 += 4;
            }
            this.zza.zzt(i11);
            while (i10 < list.size()) {
                this.zza.zzg(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return;
        }
        zzne zzneVar = (zzne) list;
        if (!z8) {
            while (i10 < zzneVar.size()) {
                this.zza.zzf(i9, zzneVar.zze(i10));
                i10++;
            }
            return;
        }
        this.zza.zzr(i9, 2);
        int i13 = 0;
        for (int i14 = 0; i14 < zzneVar.size(); i14++) {
            zzneVar.zze(i14);
            i13 += 4;
        }
        this.zza.zzt(i13);
        while (i10 < zzneVar.size()) {
            this.zza.zzg(zzneVar.zze(i10));
            i10++;
        }
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzm(int i9, long j9) {
        this.zza.zzh(i9, j9);
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzn(int i9, List list, boolean z8) {
        int i10 = 0;
        if (!(list instanceof zznx)) {
            if (!z8) {
                while (i10 < list.size()) {
                    this.zza.zzh(i9, ((Long) list.get(i10)).longValue());
                    i10++;
                }
                return;
            }
            this.zza.zzr(i9, 2);
            int i11 = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                ((Long) list.get(i12)).getClass();
                i11 += 8;
            }
            this.zza.zzt(i11);
            while (i10 < list.size()) {
                this.zza.zzi(((Long) list.get(i10)).longValue());
                i10++;
            }
            return;
        }
        zznx zznxVar = (zznx) list;
        if (!z8) {
            while (i10 < zznxVar.size()) {
                this.zza.zzh(i9, zznxVar.zze(i10));
                i10++;
            }
            return;
        }
        this.zza.zzr(i9, 2);
        int i13 = 0;
        for (int i14 = 0; i14 < zznxVar.size(); i14++) {
            zznxVar.zze(i14);
            i13 += 8;
        }
        this.zza.zzt(i13);
        while (i10 < zznxVar.size()) {
            this.zza.zzi(zznxVar.zze(i10));
            i10++;
        }
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzo(int i9, float f9) {
        this.zza.zzf(i9, Float.floatToRawIntBits(f9));
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzp(int i9, List list, boolean z8) {
        int i10 = 0;
        if (!(list instanceof zzmv)) {
            if (!z8) {
                while (i10 < list.size()) {
                    this.zza.zzf(i9, Float.floatToRawIntBits(((Float) list.get(i10)).floatValue()));
                    i10++;
                }
                return;
            }
            this.zza.zzr(i9, 2);
            int i11 = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                ((Float) list.get(i12)).getClass();
                i11 += 4;
            }
            this.zza.zzt(i11);
            while (i10 < list.size()) {
                this.zza.zzg(Float.floatToRawIntBits(((Float) list.get(i10)).floatValue()));
                i10++;
            }
            return;
        }
        zzmv zzmvVar = (zzmv) list;
        if (!z8) {
            while (i10 < zzmvVar.size()) {
                this.zza.zzf(i9, Float.floatToRawIntBits(zzmvVar.zze(i10)));
                i10++;
            }
            return;
        }
        this.zza.zzr(i9, 2);
        int i13 = 0;
        for (int i14 = 0; i14 < zzmvVar.size(); i14++) {
            zzmvVar.zze(i14);
            i13 += 4;
        }
        this.zza.zzt(i13);
        while (i10 < zzmvVar.size()) {
            this.zza.zzg(Float.floatToRawIntBits(zzmvVar.zze(i10)));
            i10++;
        }
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzq(int i9, Object obj, zzow zzowVar) {
        zzln zzlnVar = this.zza;
        zzlnVar.zzr(i9, 3);
        zzowVar.zzj((zzoi) obj, zzlnVar.zza);
        zzlnVar.zzr(i9, 4);
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzr(int i9, int i10) {
        this.zza.zzj(i9, i10);
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzs(int i9, List list, boolean z8) {
        int i10 = 0;
        if (!(list instanceof zzne)) {
            if (!z8) {
                while (i10 < list.size()) {
                    this.zza.zzj(i9, ((Integer) list.get(i10)).intValue());
                    i10++;
                }
                return;
            }
            this.zza.zzr(i9, 2);
            int i11 = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                i11 += zzln.zzB(((Integer) list.get(i12)).intValue());
            }
            this.zza.zzt(i11);
            while (i10 < list.size()) {
                this.zza.zzk(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return;
        }
        zzne zzneVar = (zzne) list;
        if (!z8) {
            while (i10 < zzneVar.size()) {
                this.zza.zzj(i9, zzneVar.zze(i10));
                i10++;
            }
            return;
        }
        this.zza.zzr(i9, 2);
        int i13 = 0;
        for (int i14 = 0; i14 < zzneVar.size(); i14++) {
            i13 += zzln.zzB(zzneVar.zze(i14));
        }
        this.zza.zzt(i13);
        while (i10 < zzneVar.size()) {
            this.zza.zzk(zzneVar.zze(i10));
            i10++;
        }
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzt(int i9, long j9) {
        this.zza.zzu(i9, j9);
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzu(int i9, List list, boolean z8) {
        int i10 = 0;
        if (!(list instanceof zznx)) {
            if (!z8) {
                while (i10 < list.size()) {
                    this.zza.zzu(i9, ((Long) list.get(i10)).longValue());
                    i10++;
                }
                return;
            }
            this.zza.zzr(i9, 2);
            int i11 = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                i11 += zzln.zzB(((Long) list.get(i12)).longValue());
            }
            this.zza.zzt(i11);
            while (i10 < list.size()) {
                this.zza.zzv(((Long) list.get(i10)).longValue());
                i10++;
            }
            return;
        }
        zznx zznxVar = (zznx) list;
        if (!z8) {
            while (i10 < zznxVar.size()) {
                this.zza.zzu(i9, zznxVar.zze(i10));
                i10++;
            }
            return;
        }
        this.zza.zzr(i9, 2);
        int i13 = 0;
        for (int i14 = 0; i14 < zznxVar.size(); i14++) {
            i13 += zzln.zzB(zznxVar.zze(i14));
        }
        this.zza.zzt(i13);
        while (i10 < zznxVar.size()) {
            this.zza.zzv(zznxVar.zze(i10));
            i10++;
        }
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzv(int i9, Object obj, zzow zzowVar) {
        this.zza.zzm(i9, (zzoi) obj, zzowVar);
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzw(int i9, Object obj) {
        if (obj instanceof zzle) {
            this.zza.zzo(i9, (zzle) obj);
        } else {
            this.zza.zzn(i9, (zzoi) obj);
        }
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzx(int i9, int i10) {
        this.zza.zzf(i9, i10);
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzy(int i9, List list, boolean z8) {
        int i10 = 0;
        if (!(list instanceof zzne)) {
            if (!z8) {
                while (i10 < list.size()) {
                    this.zza.zzf(i9, ((Integer) list.get(i10)).intValue());
                    i10++;
                }
                return;
            }
            this.zza.zzr(i9, 2);
            int i11 = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                ((Integer) list.get(i12)).getClass();
                i11 += 4;
            }
            this.zza.zzt(i11);
            while (i10 < list.size()) {
                this.zza.zzg(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return;
        }
        zzne zzneVar = (zzne) list;
        if (!z8) {
            while (i10 < zzneVar.size()) {
                this.zza.zzf(i9, zzneVar.zze(i10));
                i10++;
            }
            return;
        }
        this.zza.zzr(i9, 2);
        int i13 = 0;
        for (int i14 = 0; i14 < zzneVar.size(); i14++) {
            zzneVar.zze(i14);
            i13 += 4;
        }
        this.zza.zzt(i13);
        while (i10 < zzneVar.size()) {
            this.zza.zzg(zzneVar.zze(i10));
            i10++;
        }
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzz(int i9, long j9) {
        this.zza.zzh(i9, j9);
    }
}
