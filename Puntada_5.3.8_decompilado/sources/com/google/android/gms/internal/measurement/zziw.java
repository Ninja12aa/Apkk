package com.google.android.gms.internal.measurement;

import androidx.camera.camera2.internal.Camera2RequestProcessor$$ExternalSyntheticThrowCCEIfNotNull0;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
final class zziw implements zzna {
    private final zzit zza;

    public static zziw zza(zzit zzitVar) {
        zziw zziwVar = zzitVar.zza;
        return zziwVar != null ? zziwVar : new zziw(zzitVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzna
    public final int zza() {
        return 1;
    }

    private zziw(zzit zzitVar) {
        zzit zzitVar2 = (zzit) zzjm.zza(zzitVar, "output");
        this.zza = zzitVar2;
        zzitVar2.zza = this;
    }

    @Override // com.google.android.gms.internal.measurement.zzna
    public final void zza(int i, boolean z) {
        this.zza.zza(i, z);
    }

    @Override // com.google.android.gms.internal.measurement.zzna
    public final void zza(int i, List list, boolean z) {
        if (list instanceof zzhy) {
            Camera2RequestProcessor$$ExternalSyntheticThrowCCEIfNotNull0.m(list);
            if (z) {
                this.zza.zzc(i, 2);
                throw null;
            }
            throw null;
        }
        int i2 = 0;
        if (z) {
            this.zza.zzc(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += zzit.zza(((Boolean) list.get(i4)).booleanValue());
            }
            this.zza.zzc(i3);
            while (i2 < list.size()) {
                this.zza.zzb(((Boolean) list.get(i2)).booleanValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.zza.zza(i, ((Boolean) list.get(i2)).booleanValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzna
    public final void zza(int i, zzia zziaVar) {
        this.zza.zza(i, zziaVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzna
    public final void zza(int i, List list) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            this.zza.zza(i, (zzia) list.get(i2));
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzna
    public final void zza(int i, double d) {
        this.zza.zzb(i, d);
    }

    @Override // com.google.android.gms.internal.measurement.zzna
    public final void zzb(int i, List list, boolean z) {
        if (list instanceof zziv) {
            Camera2RequestProcessor$$ExternalSyntheticThrowCCEIfNotNull0.m(list);
            if (z) {
                this.zza.zzc(i, 2);
                throw null;
            }
            throw null;
        }
        int i2 = 0;
        if (z) {
            this.zza.zzc(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += zzit.zza(((Double) list.get(i4)).doubleValue());
            }
            this.zza.zzc(i3);
            while (i2 < list.size()) {
                this.zza.zzb(((Double) list.get(i2)).doubleValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.zza.zzb(i, ((Double) list.get(i2)).doubleValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzna
    public final void zza(int i) {
        this.zza.zzc(i, 4);
    }

    @Override // com.google.android.gms.internal.measurement.zzna
    public final void zza(int i, int i2) {
        this.zza.zzb(i, i2);
    }

    @Override // com.google.android.gms.internal.measurement.zzna
    public final void zzc(int i, List list, boolean z) {
        int i2 = 0;
        if (!(list instanceof zzjn)) {
            if (z) {
                this.zza.zzc(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += zzit.zzd(((Integer) list.get(i4)).intValue());
                }
                this.zza.zzc(i3);
                while (i2 < list.size()) {
                    this.zza.zzb(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                this.zza.zzb(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        zzjn zzjnVar = (zzjn) list;
        if (z) {
            this.zza.zzc(i, 2);
            int i5 = 0;
            for (int i6 = 0; i6 < zzjnVar.size(); i6++) {
                i5 += zzit.zzd(zzjnVar.zzb(i6));
            }
            this.zza.zzc(i5);
            while (i2 < zzjnVar.size()) {
                this.zza.zzb(zzjnVar.zzb(i2));
                i2++;
            }
            return;
        }
        while (i2 < zzjnVar.size()) {
            this.zza.zzb(i, zzjnVar.zzb(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzna
    public final void zzb(int i, int i2) {
        this.zza.zza(i, i2);
    }

    @Override // com.google.android.gms.internal.measurement.zzna
    public final void zzd(int i, List list, boolean z) {
        int i2 = 0;
        if (!(list instanceof zzjn)) {
            if (z) {
                this.zza.zzc(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += zzit.zze(((Integer) list.get(i4)).intValue());
                }
                this.zza.zzc(i3);
                while (i2 < list.size()) {
                    this.zza.zza(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                this.zza.zza(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        zzjn zzjnVar = (zzjn) list;
        if (z) {
            this.zza.zzc(i, 2);
            int i5 = 0;
            for (int i6 = 0; i6 < zzjnVar.size(); i6++) {
                i5 += zzit.zze(zzjnVar.zzb(i6));
            }
            this.zza.zzc(i5);
            while (i2 < zzjnVar.size()) {
                this.zza.zza(zzjnVar.zzb(i2));
                i2++;
            }
            return;
        }
        while (i2 < zzjnVar.size()) {
            this.zza.zza(i, zzjnVar.zzb(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzna
    public final void zza(int i, long j) {
        this.zza.zza(i, j);
    }

    @Override // com.google.android.gms.internal.measurement.zzna
    public final void zze(int i, List list, boolean z) {
        int i2 = 0;
        if (!(list instanceof zzke)) {
            if (z) {
                this.zza.zzc(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += zzit.zzc(((Long) list.get(i4)).longValue());
                }
                this.zza.zzc(i3);
                while (i2 < list.size()) {
                    this.zza.zza(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                this.zza.zza(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        zzke zzkeVar = (zzke) list;
        if (z) {
            this.zza.zzc(i, 2);
            int i5 = 0;
            for (int i6 = 0; i6 < zzkeVar.size(); i6++) {
                i5 += zzit.zzc(zzkeVar.zzb(i6));
            }
            this.zza.zzc(i5);
            while (i2 < zzkeVar.size()) {
                this.zza.zza(zzkeVar.zzb(i2));
                i2++;
            }
            return;
        }
        while (i2 < zzkeVar.size()) {
            this.zza.zza(i, zzkeVar.zzb(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzna
    public final void zza(int i, float f) {
        this.zza.zzb(i, f);
    }

    @Override // com.google.android.gms.internal.measurement.zzna
    public final void zzf(int i, List list, boolean z) {
        if (list instanceof zzjj) {
            Camera2RequestProcessor$$ExternalSyntheticThrowCCEIfNotNull0.m(list);
            if (z) {
                this.zza.zzc(i, 2);
                throw null;
            }
            throw null;
        }
        int i2 = 0;
        if (z) {
            this.zza.zzc(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += zzit.zza(((Float) list.get(i4)).floatValue());
            }
            this.zza.zzc(i3);
            while (i2 < list.size()) {
                this.zza.zzb(((Float) list.get(i2)).floatValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.zza.zzb(i, ((Float) list.get(i2)).floatValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzna
    public final void zza(int i, Object obj, zzll zzllVar) {
        zzit zzitVar = this.zza;
        zzitVar.zzc(i, 3);
        zzllVar.zza(obj, (zzna) zzitVar.zza);
        zzitVar.zzc(i, 4);
    }

    @Override // com.google.android.gms.internal.measurement.zzna
    public final void zza(int i, List list, zzll zzllVar) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            zza(i, list.get(i2), zzllVar);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzna
    public final void zzc(int i, int i2) {
        this.zza.zzb(i, i2);
    }

    @Override // com.google.android.gms.internal.measurement.zzna
    public final void zzg(int i, List list, boolean z) {
        int i2 = 0;
        if (!(list instanceof zzjn)) {
            if (z) {
                this.zza.zzc(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += zzit.zzf(((Integer) list.get(i4)).intValue());
                }
                this.zza.zzc(i3);
                while (i2 < list.size()) {
                    this.zza.zzb(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                this.zza.zzb(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        zzjn zzjnVar = (zzjn) list;
        if (z) {
            this.zza.zzc(i, 2);
            int i5 = 0;
            for (int i6 = 0; i6 < zzjnVar.size(); i6++) {
                i5 += zzit.zzf(zzjnVar.zzb(i6));
            }
            this.zza.zzc(i5);
            while (i2 < zzjnVar.size()) {
                this.zza.zzb(zzjnVar.zzb(i2));
                i2++;
            }
            return;
        }
        while (i2 < zzjnVar.size()) {
            this.zza.zzb(i, zzjnVar.zzb(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzna
    public final void zzb(int i, long j) {
        this.zza.zzb(i, j);
    }

    @Override // com.google.android.gms.internal.measurement.zzna
    public final void zzh(int i, List list, boolean z) {
        int i2 = 0;
        if (!(list instanceof zzke)) {
            if (z) {
                this.zza.zzc(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += zzit.zzd(((Long) list.get(i4)).longValue());
                }
                this.zza.zzc(i3);
                while (i2 < list.size()) {
                    this.zza.zzb(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                this.zza.zzb(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        zzke zzkeVar = (zzke) list;
        if (z) {
            this.zza.zzc(i, 2);
            int i5 = 0;
            for (int i6 = 0; i6 < zzkeVar.size(); i6++) {
                i5 += zzit.zzd(zzkeVar.zzb(i6));
            }
            this.zza.zzc(i5);
            while (i2 < zzkeVar.size()) {
                this.zza.zzb(zzkeVar.zzb(i2));
                i2++;
            }
            return;
        }
        while (i2 < zzkeVar.size()) {
            this.zza.zzb(i, zzkeVar.zzb(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzna
    public final void zza(int i, zzkk zzkkVar, Map map) {
        for (Map.Entry entry : map.entrySet()) {
            this.zza.zzc(i, 2);
            this.zza.zzc(zzkl.zza(zzkkVar, entry.getKey(), entry.getValue()));
            zzkl.zza(this.zza, zzkkVar, entry.getKey(), entry.getValue());
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzna
    public final void zzb(int i, Object obj, zzll zzllVar) {
        this.zza.zza(i, (zzkt) obj, zzllVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzna
    public final void zzb(int i, List list, zzll zzllVar) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            zzb(i, list.get(i2), zzllVar);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzna
    public final void zza(int i, Object obj) {
        if (obj instanceof zzia) {
            this.zza.zzb(i, (zzia) obj);
        } else {
            this.zza.zza(i, (zzkt) obj);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzna
    public final void zzd(int i, int i2) {
        this.zza.zza(i, i2);
    }

    @Override // com.google.android.gms.internal.measurement.zzna
    public final void zzi(int i, List list, boolean z) {
        int i2 = 0;
        if (!(list instanceof zzjn)) {
            if (z) {
                this.zza.zzc(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += zzit.zzg(((Integer) list.get(i4)).intValue());
                }
                this.zza.zzc(i3);
                while (i2 < list.size()) {
                    this.zza.zza(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                this.zza.zza(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        zzjn zzjnVar = (zzjn) list;
        if (z) {
            this.zza.zzc(i, 2);
            int i5 = 0;
            for (int i6 = 0; i6 < zzjnVar.size(); i6++) {
                i5 += zzit.zzg(zzjnVar.zzb(i6));
            }
            this.zza.zzc(i5);
            while (i2 < zzjnVar.size()) {
                this.zza.zza(zzjnVar.zzb(i2));
                i2++;
            }
            return;
        }
        while (i2 < zzjnVar.size()) {
            this.zza.zza(i, zzjnVar.zzb(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzna
    public final void zzc(int i, long j) {
        this.zza.zza(i, j);
    }

    @Override // com.google.android.gms.internal.measurement.zzna
    public final void zzj(int i, List list, boolean z) {
        int i2 = 0;
        if (!(list instanceof zzke)) {
            if (z) {
                this.zza.zzc(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += zzit.zze(((Long) list.get(i4)).longValue());
                }
                this.zza.zzc(i3);
                while (i2 < list.size()) {
                    this.zza.zza(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                this.zza.zza(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        zzke zzkeVar = (zzke) list;
        if (z) {
            this.zza.zzc(i, 2);
            int i5 = 0;
            for (int i6 = 0; i6 < zzkeVar.size(); i6++) {
                i5 += zzit.zze(zzkeVar.zzb(i6));
            }
            this.zza.zzc(i5);
            while (i2 < zzkeVar.size()) {
                this.zza.zza(zzkeVar.zzb(i2));
                i2++;
            }
            return;
        }
        while (i2 < zzkeVar.size()) {
            this.zza.zza(i, zzkeVar.zzb(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzna
    public final void zze(int i, int i2) {
        this.zza.zzk(i, i2);
    }

    @Override // com.google.android.gms.internal.measurement.zzna
    public final void zzk(int i, List list, boolean z) {
        int i2 = 0;
        if (!(list instanceof zzjn)) {
            if (z) {
                this.zza.zzc(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += zzit.zzh(((Integer) list.get(i4)).intValue());
                }
                this.zza.zzc(i3);
                while (i2 < list.size()) {
                    this.zza.zzk(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                this.zza.zzk(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        zzjn zzjnVar = (zzjn) list;
        if (z) {
            this.zza.zzc(i, 2);
            int i5 = 0;
            for (int i6 = 0; i6 < zzjnVar.size(); i6++) {
                i5 += zzit.zzh(zzjnVar.zzb(i6));
            }
            this.zza.zzc(i5);
            while (i2 < zzjnVar.size()) {
                this.zza.zzk(zzjnVar.zzb(i2));
                i2++;
            }
            return;
        }
        while (i2 < zzjnVar.size()) {
            this.zza.zzk(i, zzjnVar.zzb(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzna
    public final void zzd(int i, long j) {
        this.zza.zzh(i, j);
    }

    @Override // com.google.android.gms.internal.measurement.zzna
    public final void zzl(int i, List list, boolean z) {
        int i2 = 0;
        if (!(list instanceof zzke)) {
            if (z) {
                this.zza.zzc(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += zzit.zzf(((Long) list.get(i4)).longValue());
                }
                this.zza.zzc(i3);
                while (i2 < list.size()) {
                    this.zza.zzh(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                this.zza.zzh(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        zzke zzkeVar = (zzke) list;
        if (z) {
            this.zza.zzc(i, 2);
            int i5 = 0;
            for (int i6 = 0; i6 < zzkeVar.size(); i6++) {
                i5 += zzit.zzf(zzkeVar.zzb(i6));
            }
            this.zza.zzc(i5);
            while (i2 < zzkeVar.size()) {
                this.zza.zzh(zzkeVar.zzb(i2));
                i2++;
            }
            return;
        }
        while (i2 < zzkeVar.size()) {
            this.zza.zzh(i, zzkeVar.zzb(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzna
    public final void zzb(int i) {
        this.zza.zzc(i, 3);
    }

    @Override // com.google.android.gms.internal.measurement.zzna
    public final void zza(int i, String str) {
        this.zza.zza(i, str);
    }

    @Override // com.google.android.gms.internal.measurement.zzna
    public final void zzb(int i, List list) {
        int i2 = 0;
        if (list instanceof zzka) {
            zzka zzkaVar = (zzka) list;
            while (i2 < list.size()) {
                Object zza = zzkaVar.zza(i2);
                if (zza instanceof String) {
                    this.zza.zza(i, (String) zza);
                } else {
                    this.zza.zza(i, (zzia) zza);
                }
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.zza.zza(i, (String) list.get(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzna
    public final void zzf(int i, int i2) {
        this.zza.zzd(i, i2);
    }

    @Override // com.google.android.gms.internal.measurement.zzna
    public final void zzm(int i, List list, boolean z) {
        int i2 = 0;
        if (!(list instanceof zzjn)) {
            if (z) {
                this.zza.zzc(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += zzit.zzj(((Integer) list.get(i4)).intValue());
                }
                this.zza.zzc(i3);
                while (i2 < list.size()) {
                    this.zza.zzc(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                this.zza.zzd(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        zzjn zzjnVar = (zzjn) list;
        if (z) {
            this.zza.zzc(i, 2);
            int i5 = 0;
            for (int i6 = 0; i6 < zzjnVar.size(); i6++) {
                i5 += zzit.zzj(zzjnVar.zzb(i6));
            }
            this.zza.zzc(i5);
            while (i2 < zzjnVar.size()) {
                this.zza.zzc(zzjnVar.zzb(i2));
                i2++;
            }
            return;
        }
        while (i2 < zzjnVar.size()) {
            this.zza.zzd(i, zzjnVar.zzb(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzna
    public final void zze(int i, long j) {
        this.zza.zzb(i, j);
    }

    @Override // com.google.android.gms.internal.measurement.zzna
    public final void zzn(int i, List list, boolean z) {
        int i2 = 0;
        if (!(list instanceof zzke)) {
            if (z) {
                this.zza.zzc(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += zzit.zzg(((Long) list.get(i4)).longValue());
                }
                this.zza.zzc(i3);
                while (i2 < list.size()) {
                    this.zza.zzb(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                this.zza.zzb(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        zzke zzkeVar = (zzke) list;
        if (z) {
            this.zza.zzc(i, 2);
            int i5 = 0;
            for (int i6 = 0; i6 < zzkeVar.size(); i6++) {
                i5 += zzit.zzg(zzkeVar.zzb(i6));
            }
            this.zza.zzc(i5);
            while (i2 < zzkeVar.size()) {
                this.zza.zzb(zzkeVar.zzb(i2));
                i2++;
            }
            return;
        }
        while (i2 < zzkeVar.size()) {
            this.zza.zzb(i, zzkeVar.zzb(i2));
            i2++;
        }
    }
}
