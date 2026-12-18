package com.google.android.gms.internal.play_billing;

import java.io.IOException;
import java.util.List;
import java.util.Map;

/* compiled from: com.android.billingclient:billing@@9.0.0 */
/* loaded from: classes3.dex */
final class zzfp implements zzjd {
    private final zzfo zza;

    private zzfp(zzfo zzfoVar) {
        this.zza = zzfoVar;
        zzfoVar.zza = this;
    }

    public static zzfp zza(zzfo zzfoVar) {
        Object obj = zzfoVar.zza;
        return obj != null ? (zzfp) obj : new zzfp(zzfoVar);
    }

    @Override // com.google.android.gms.internal.play_billing.zzjd
    public final void zzA(int i, long j) throws IOException {
        this.zza.zzj(i, j);
    }

    @Override // com.google.android.gms.internal.play_billing.zzjd
    public final void zzC(int i, int i2) throws IOException {
        this.zza.zzt(i, (i2 >> 31) ^ (i2 + i2));
    }

    @Override // com.google.android.gms.internal.play_billing.zzjd
    public final void zzE(int i, long j) throws IOException {
        this.zza.zzv(i, (j >> 63) ^ (j + j));
    }

    @Override // com.google.android.gms.internal.play_billing.zzjd
    @Deprecated
    public final void zzG(int i) throws IOException {
        this.zza.zzs(i, 3);
    }

    @Override // com.google.android.gms.internal.play_billing.zzjd
    public final void zzH(int i, String str) throws IOException {
        this.zza.zzq(i, str);
    }

    @Override // com.google.android.gms.internal.play_billing.zzjd
    public final void zzJ(int i, int i2) throws IOException {
        this.zza.zzt(i, i2);
    }

    @Override // com.google.android.gms.internal.play_billing.zzjd
    public final void zzL(int i, long j) throws IOException {
        this.zza.zzv(i, j);
    }

    @Override // com.google.android.gms.internal.play_billing.zzjd
    public final void zzb(int i, boolean z) throws IOException {
        this.zza.zzd(i, z);
    }

    @Override // com.google.android.gms.internal.play_billing.zzjd
    public final void zzd(int i, zzfg zzfgVar) throws IOException {
        this.zza.zzf(i, zzfgVar);
    }

    @Override // com.google.android.gms.internal.play_billing.zzjd
    public final void zze(int i, List list) throws IOException {
        for (int i2 = 0; i2 < list.size(); i2++) {
            this.zza.zzf(i, (zzfg) list.get(i2));
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzjd
    public final void zzf(int i, double d) throws IOException {
        this.zza.zzj(i, Double.doubleToRawLongBits(d));
    }

    @Override // com.google.android.gms.internal.play_billing.zzjd
    @Deprecated
    public final void zzh(int i) throws IOException {
        this.zza.zzs(i, 4);
    }

    @Override // com.google.android.gms.internal.play_billing.zzjd
    public final void zzi(int i, int i2) throws IOException {
        this.zza.zzl(i, i2);
    }

    @Override // com.google.android.gms.internal.play_billing.zzjd
    public final void zzk(int i, int i2) throws IOException {
        this.zza.zzh(i, i2);
    }

    @Override // com.google.android.gms.internal.play_billing.zzjd
    public final void zzm(int i, long j) throws IOException {
        this.zza.zzj(i, j);
    }

    @Override // com.google.android.gms.internal.play_billing.zzjd
    public final void zzo(int i, float f) throws IOException {
        this.zza.zzh(i, Float.floatToRawIntBits(f));
    }

    @Override // com.google.android.gms.internal.play_billing.zzjd
    public final void zzq(int i, Object obj, zzhw zzhwVar) throws IOException {
        zzfo zzfoVar = this.zza;
        zzfoVar.zzs(i, 3);
        zzhwVar.zzi((zzer) obj, this);
        zzfoVar.zzs(i, 4);
    }

    @Override // com.google.android.gms.internal.play_billing.zzjd
    public final void zzr(int i, int i2) throws IOException {
        this.zza.zzl(i, i2);
    }

    @Override // com.google.android.gms.internal.play_billing.zzjd
    public final void zzt(int i, long j) throws IOException {
        this.zza.zzv(i, j);
    }

    @Override // com.google.android.gms.internal.play_billing.zzjd
    public final void zzv(int i, zzhe zzheVar, Map map) throws IOException {
        for (Map.Entry entry : map.entrySet()) {
            zzfo zzfoVar = this.zza;
            zzfoVar.zzs(i, 2);
            zzfoVar.zzu(zzhf.zzb(zzheVar, entry.getKey(), entry.getValue()));
            zzhf.zze(zzfoVar, zzheVar, entry.getKey(), entry.getValue());
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzjd
    public final void zzw(int i, Object obj, zzhw zzhwVar) throws IOException {
        zzfo zzfoVar = this.zza;
        zzer zzerVar = (zzer) obj;
        zzfoVar.zzs(i, 2);
        zzfoVar.zzu(zzerVar.zzi(zzhwVar));
        zzhwVar.zzi(zzerVar, this);
    }

    @Override // com.google.android.gms.internal.play_billing.zzjd
    public final void zzx(int i, Object obj) throws IOException {
        if (obj instanceof zzfg) {
            this.zza.zzp(i, (zzfg) obj);
        } else {
            this.zza.zzo(i, (zzhm) obj);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzjd
    public final void zzy(int i, int i2) throws IOException {
        this.zza.zzh(i, i2);
    }

    @Override // com.google.android.gms.internal.play_billing.zzjd
    public final void zzI(int i, List list) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzgu)) {
            while (i2 < list.size()) {
                this.zza.zzq(i, (String) list.get(i2));
                i2++;
            }
            return;
        }
        zzgu zzguVar = (zzgu) list;
        while (i2 < list.size()) {
            Object zza = zzguVar.zza();
            if (zza instanceof String) {
                this.zza.zzq(i, (String) zza);
            } else {
                this.zza.zzf(i, (zzfg) zza);
            }
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzjd
    public final void zzK(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzgh)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzt(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            zzfo zzfoVar = this.zza;
            zzfoVar.zzs(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += zzfo.zzy(((Integer) list.get(i4)).intValue());
            }
            zzfoVar.zzu(i3);
            while (i2 < list.size()) {
                zzfoVar.zzu(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        zzgh zzghVar = (zzgh) list;
        if (!z) {
            while (i2 < zzghVar.size()) {
                this.zza.zzt(i, zzghVar.zze(i2));
                i2++;
            }
            return;
        }
        zzfo zzfoVar2 = this.zza;
        zzfoVar2.zzs(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzghVar.size(); i6++) {
            i5 += zzfo.zzy(zzghVar.zze(i6));
        }
        zzfoVar2.zzu(i5);
        while (i2 < zzghVar.size()) {
            zzfoVar2.zzu(zzghVar.zze(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzjd
    public final void zzM(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzha)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzv(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            zzfo zzfoVar = this.zza;
            zzfoVar.zzs(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += zzfo.zzz(((Long) list.get(i4)).longValue());
            }
            zzfoVar.zzu(i3);
            while (i2 < list.size()) {
                zzfoVar.zzw(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        zzha zzhaVar = (zzha) list;
        if (!z) {
            while (i2 < zzhaVar.size()) {
                this.zza.zzv(i, zzhaVar.zze(i2));
                i2++;
            }
            return;
        }
        zzfo zzfoVar2 = this.zza;
        zzfoVar2.zzs(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzhaVar.size(); i6++) {
            i5 += zzfo.zzz(zzhaVar.zze(i6));
        }
        zzfoVar2.zzu(i5);
        while (i2 < zzhaVar.size()) {
            zzfoVar2.zzw(zzhaVar.zze(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzjd
    public final void zzl(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzgh)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzh(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            zzfo zzfoVar = this.zza;
            zzfoVar.zzs(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).intValue();
                i3 += 4;
            }
            zzfoVar.zzu(i3);
            while (i2 < list.size()) {
                zzfoVar.zzi(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        zzgh zzghVar = (zzgh) list;
        if (!z) {
            while (i2 < zzghVar.size()) {
                this.zza.zzh(i, zzghVar.zze(i2));
                i2++;
            }
            return;
        }
        zzfo zzfoVar2 = this.zza;
        zzfoVar2.zzs(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzghVar.size(); i6++) {
            zzghVar.zze(i6);
            i5 += 4;
        }
        zzfoVar2.zzu(i5);
        while (i2 < zzghVar.size()) {
            zzfoVar2.zzi(zzghVar.zze(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzjd
    public final void zzn(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzha)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzj(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            zzfo zzfoVar = this.zza;
            zzfoVar.zzs(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Long) list.get(i4)).longValue();
                i3 += 8;
            }
            zzfoVar.zzu(i3);
            while (i2 < list.size()) {
                zzfoVar.zzk(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        zzha zzhaVar = (zzha) list;
        if (!z) {
            while (i2 < zzhaVar.size()) {
                this.zza.zzj(i, zzhaVar.zze(i2));
                i2++;
            }
            return;
        }
        zzfo zzfoVar2 = this.zza;
        zzfoVar2.zzs(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzhaVar.size(); i6++) {
            zzhaVar.zze(i6);
            i5 += 8;
        }
        zzfoVar2.zzu(i5);
        while (i2 < zzhaVar.size()) {
            zzfoVar2.zzk(zzhaVar.zze(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzjd
    public final void zzc(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzew)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzd(i, ((Boolean) list.get(i2)).booleanValue());
                    i2++;
                }
                return;
            }
            zzfo zzfoVar = this.zza;
            zzfoVar.zzs(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Boolean) list.get(i4)).booleanValue();
                i3++;
            }
            zzfoVar.zzu(i3);
            while (i2 < list.size()) {
                zzfoVar.zzb(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
                i2++;
            }
            return;
        }
        zzew zzewVar = (zzew) list;
        if (!z) {
            while (i2 < zzewVar.size()) {
                this.zza.zzd(i, zzewVar.zzf(i2));
                i2++;
            }
            return;
        }
        zzfo zzfoVar2 = this.zza;
        zzfoVar2.zzs(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzewVar.size(); i6++) {
            zzewVar.zzf(i6);
            i5++;
        }
        zzfoVar2.zzu(i5);
        while (i2 < zzewVar.size()) {
            zzfoVar2.zzb(zzewVar.zzf(i2) ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzjd
    public final void zzs(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzgh)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzl(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            zzfo zzfoVar = this.zza;
            zzfoVar.zzs(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += zzfo.zzz(((Integer) list.get(i4)).intValue());
            }
            zzfoVar.zzu(i3);
            while (i2 < list.size()) {
                zzfoVar.zzm(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        zzgh zzghVar = (zzgh) list;
        if (!z) {
            while (i2 < zzghVar.size()) {
                this.zza.zzl(i, zzghVar.zze(i2));
                i2++;
            }
            return;
        }
        zzfo zzfoVar2 = this.zza;
        zzfoVar2.zzs(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzghVar.size(); i6++) {
            i5 += zzfo.zzz(zzghVar.zze(i6));
        }
        zzfoVar2.zzu(i5);
        while (i2 < zzghVar.size()) {
            zzfoVar2.zzm(zzghVar.zze(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzjd
    public final void zzB(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzha)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzj(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            zzfo zzfoVar = this.zza;
            zzfoVar.zzs(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Long) list.get(i4)).longValue();
                i3 += 8;
            }
            zzfoVar.zzu(i3);
            while (i2 < list.size()) {
                zzfoVar.zzk(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        zzha zzhaVar = (zzha) list;
        if (!z) {
            while (i2 < zzhaVar.size()) {
                this.zza.zzj(i, zzhaVar.zze(i2));
                i2++;
            }
            return;
        }
        zzfo zzfoVar2 = this.zza;
        zzfoVar2.zzs(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzhaVar.size(); i6++) {
            zzhaVar.zze(i6);
            i5 += 8;
        }
        zzfoVar2.zzu(i5);
        while (i2 < zzhaVar.size()) {
            zzfoVar2.zzk(zzhaVar.zze(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzjd
    public final void zzg(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzfq)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzj(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            zzfo zzfoVar = this.zza;
            zzfoVar.zzs(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Double) list.get(i4)).doubleValue();
                i3 += 8;
            }
            zzfoVar.zzu(i3);
            while (i2 < list.size()) {
                zzfoVar.zzk(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        zzfq zzfqVar = (zzfq) list;
        if (!z) {
            while (i2 < zzfqVar.size()) {
                this.zza.zzj(i, Double.doubleToRawLongBits(zzfqVar.zze(i2)));
                i2++;
            }
            return;
        }
        zzfo zzfoVar2 = this.zza;
        zzfoVar2.zzs(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzfqVar.size(); i6++) {
            zzfqVar.zze(i6);
            i5 += 8;
        }
        zzfoVar2.zzu(i5);
        while (i2 < zzfqVar.size()) {
            zzfoVar2.zzk(Double.doubleToRawLongBits(zzfqVar.zze(i2)));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzjd
    public final void zzp(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzga)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzh(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            zzfo zzfoVar = this.zza;
            zzfoVar.zzs(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Float) list.get(i4)).floatValue();
                i3 += 4;
            }
            zzfoVar.zzu(i3);
            while (i2 < list.size()) {
                zzfoVar.zzi(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        zzga zzgaVar = (zzga) list;
        if (!z) {
            while (i2 < zzgaVar.size()) {
                this.zza.zzh(i, Float.floatToRawIntBits(zzgaVar.zze(i2)));
                i2++;
            }
            return;
        }
        zzfo zzfoVar2 = this.zza;
        zzfoVar2.zzs(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzgaVar.size(); i6++) {
            zzgaVar.zze(i6);
            i5 += 4;
        }
        zzfoVar2.zzu(i5);
        while (i2 < zzgaVar.size()) {
            zzfoVar2.zzi(Float.floatToRawIntBits(zzgaVar.zze(i2)));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzjd
    public final void zzz(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzgh)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzh(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            zzfo zzfoVar = this.zza;
            zzfoVar.zzs(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).intValue();
                i3 += 4;
            }
            zzfoVar.zzu(i3);
            while (i2 < list.size()) {
                zzfoVar.zzi(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        zzgh zzghVar = (zzgh) list;
        if (!z) {
            while (i2 < zzghVar.size()) {
                this.zza.zzh(i, zzghVar.zze(i2));
                i2++;
            }
            return;
        }
        zzfo zzfoVar2 = this.zza;
        zzfoVar2.zzs(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzghVar.size(); i6++) {
            zzghVar.zze(i6);
            i5 += 4;
        }
        zzfoVar2.zzu(i5);
        while (i2 < zzghVar.size()) {
            zzfoVar2.zzi(zzghVar.zze(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzjd
    public final void zzD(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzgh)) {
            if (!z) {
                while (i2 < list.size()) {
                    zzfo zzfoVar = this.zza;
                    int intValue = ((Integer) list.get(i2)).intValue();
                    zzfoVar.zzt(i, (intValue >> 31) ^ (intValue + intValue));
                    i2++;
                }
                return;
            }
            zzfo zzfoVar2 = this.zza;
            zzfoVar2.zzs(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                int intValue2 = ((Integer) list.get(i4)).intValue();
                i3 += zzfo.zzy((intValue2 >> 31) ^ (intValue2 + intValue2));
            }
            zzfoVar2.zzu(i3);
            while (i2 < list.size()) {
                int intValue3 = ((Integer) list.get(i2)).intValue();
                zzfoVar2.zzu((intValue3 >> 31) ^ (intValue3 + intValue3));
                i2++;
            }
            return;
        }
        zzgh zzghVar = (zzgh) list;
        if (!z) {
            while (i2 < zzghVar.size()) {
                zzfo zzfoVar3 = this.zza;
                int zze = zzghVar.zze(i2);
                zzfoVar3.zzt(i, (zze >> 31) ^ (zze + zze));
                i2++;
            }
            return;
        }
        zzfo zzfoVar4 = this.zza;
        zzfoVar4.zzs(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzghVar.size(); i6++) {
            int zze2 = zzghVar.zze(i6);
            i5 += zzfo.zzy((zze2 >> 31) ^ (zze2 + zze2));
        }
        zzfoVar4.zzu(i5);
        while (i2 < zzghVar.size()) {
            int zze3 = zzghVar.zze(i2);
            zzfoVar4.zzu((zze3 >> 31) ^ (zze3 + zze3));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzjd
    public final void zzF(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzha)) {
            if (!z) {
                while (i2 < list.size()) {
                    zzfo zzfoVar = this.zza;
                    long longValue = ((Long) list.get(i2)).longValue();
                    zzfoVar.zzv(i, (longValue >> 63) ^ (longValue + longValue));
                    i2++;
                }
                return;
            }
            zzfo zzfoVar2 = this.zza;
            zzfoVar2.zzs(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                long longValue2 = ((Long) list.get(i4)).longValue();
                i3 += zzfo.zzz((longValue2 >> 63) ^ (longValue2 + longValue2));
            }
            zzfoVar2.zzu(i3);
            while (i2 < list.size()) {
                long longValue3 = ((Long) list.get(i2)).longValue();
                zzfoVar2.zzw((longValue3 >> 63) ^ (longValue3 + longValue3));
                i2++;
            }
            return;
        }
        zzha zzhaVar = (zzha) list;
        if (!z) {
            while (i2 < zzhaVar.size()) {
                zzfo zzfoVar3 = this.zza;
                long zze = zzhaVar.zze(i2);
                zzfoVar3.zzv(i, (zze >> 63) ^ (zze + zze));
                i2++;
            }
            return;
        }
        zzfo zzfoVar4 = this.zza;
        zzfoVar4.zzs(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzhaVar.size(); i6++) {
            long zze2 = zzhaVar.zze(i6);
            i5 += zzfo.zzz((zze2 >> 63) ^ (zze2 + zze2));
        }
        zzfoVar4.zzu(i5);
        while (i2 < zzhaVar.size()) {
            long zze3 = zzhaVar.zze(i2);
            zzfoVar4.zzw((zze3 >> 63) ^ (zze3 + zze3));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzjd
    public final void zzj(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzgh)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzl(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            zzfo zzfoVar = this.zza;
            zzfoVar.zzs(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += zzfo.zzz(((Integer) list.get(i4)).intValue());
            }
            zzfoVar.zzu(i3);
            while (i2 < list.size()) {
                zzfoVar.zzm(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        zzgh zzghVar = (zzgh) list;
        if (!z) {
            while (i2 < zzghVar.size()) {
                this.zza.zzl(i, zzghVar.zze(i2));
                i2++;
            }
            return;
        }
        zzfo zzfoVar2 = this.zza;
        zzfoVar2.zzs(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzghVar.size(); i6++) {
            i5 += zzfo.zzz(zzghVar.zze(i6));
        }
        zzfoVar2.zzu(i5);
        while (i2 < zzghVar.size()) {
            zzfoVar2.zzm(zzghVar.zze(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzjd
    public final void zzu(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzha)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzv(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            zzfo zzfoVar = this.zza;
            zzfoVar.zzs(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += zzfo.zzz(((Long) list.get(i4)).longValue());
            }
            zzfoVar.zzu(i3);
            while (i2 < list.size()) {
                zzfoVar.zzw(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        zzha zzhaVar = (zzha) list;
        if (!z) {
            while (i2 < zzhaVar.size()) {
                this.zza.zzv(i, zzhaVar.zze(i2));
                i2++;
            }
            return;
        }
        zzfo zzfoVar2 = this.zza;
        zzfoVar2.zzs(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzhaVar.size(); i6++) {
            i5 += zzfo.zzz(zzhaVar.zze(i6));
        }
        zzfoVar2.zzu(i5);
        while (i2 < zzhaVar.size()) {
            zzfoVar2.zzw(zzhaVar.zze(i2));
            i2++;
        }
    }
}
