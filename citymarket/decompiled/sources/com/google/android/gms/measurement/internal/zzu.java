package com.google.android.gms.measurement.internal;

import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.common.internal.Preconditions;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
final class zzu {
    final /* synthetic */ zzy zza;
    private com.google.android.gms.internal.measurement.zzdc zzb;
    private Long zzc;
    private long zzd;

    /* synthetic */ zzu(zzy zzyVar, zzs zzsVar) {
        this.zza = zzyVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0063, code lost:
    
        if (r8 != r13.zzc.longValue()) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00f9, code lost:
    
        if (r8 == null) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01d5  */
    /* JADX WARN: Type inference failed for: r8v10, types: [long] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final com.google.android.gms.internal.measurement.zzdc zza(String str, com.google.android.gms.internal.measurement.zzdc zzdcVar) {
        zzek zzc;
        String str2;
        SQLiteException e10;
        Cursor cursor;
        Pair pair;
        Object obj;
        ?? longValue;
        String zzd = zzdcVar.zzd();
        List<com.google.android.gms.internal.measurement.zzdg> zza = zzdcVar.zza();
        this.zza.zzf.zzm();
        Long l10 = (Long) zzkk.zzA(zzdcVar, "_eid");
        if (l10 != null) {
            if (zzd.equals("_ep")) {
                Preconditions.checkNotNull(l10);
                this.zza.zzf.zzm();
                zzd = (String) zzkk.zzA(zzdcVar, "_en");
                Cursor cursor2 = null;
                if (TextUtils.isEmpty(zzd)) {
                    this.zza.zzs.zzau().zzc().zzb("Extra parameter without an event name. eventId", l10);
                    return null;
                }
                if (this.zzb != null && this.zzc != null) {
                    longValue = l10.longValue();
                }
                zzai zzi = this.zza.zzf.zzi();
                zzi.zzg();
                zzi.zzZ();
                try {
                    try {
                        cursor = zzi.zze().rawQuery("select main_event, children_to_process from main_event_params where app_id=? and event_id=?", new String[]{str, String.valueOf(l10)});
                        try {
                        } catch (SQLiteException e11) {
                            e10 = e11;
                            zzi.zzs.zzau().zzb().zzb("Error selecting main event", e10);
                        }
                    } catch (Throwable th) {
                        th = th;
                        cursor2 = longValue;
                        if (cursor2 != null) {
                            cursor2.close();
                        }
                        throw th;
                    }
                } catch (SQLiteException e12) {
                    e10 = e12;
                    cursor = null;
                } catch (Throwable th2) {
                    th = th2;
                    if (cursor2 != null) {
                    }
                    throw th;
                }
                if (cursor.moveToFirst()) {
                    try {
                        pair = Pair.create(((com.google.android.gms.internal.measurement.zzdb) zzkk.zzt(com.google.android.gms.internal.measurement.zzdc.zzk(), cursor.getBlob(0))).zzaA(), Long.valueOf(cursor.getLong(1)));
                        cursor.close();
                    } catch (IOException e13) {
                        zzi.zzs.zzau().zzb().zzd("Failed to merge main event. appId, eventId", zzem.zzl(str), l10, e13);
                    }
                    if (pair != null || (obj = pair.first) == null) {
                        this.zza.zzs.zzau().zzc().zzc("Extra parameter without existing main event. eventName, eventId", zzd, l10);
                        return null;
                    }
                    this.zzb = (com.google.android.gms.internal.measurement.zzdc) obj;
                    this.zzd = ((Long) pair.second).longValue();
                    this.zza.zzf.zzm();
                    this.zzc = (Long) zzkk.zzA(this.zzb, "_eid");
                    long j10 = this.zzd - 1;
                    this.zzd = j10;
                    zzki zzkiVar = this.zza.zzf;
                    if (j10 <= 0) {
                        zzai zzi2 = zzkiVar.zzi();
                        zzi2.zzg();
                        zzi2.zzs.zzau().zzk().zzb("Clearing complex main event info. appId", str);
                        try {
                            zzi2.zze().execSQL("delete from main_event_params where app_id=?", new String[]{str});
                        } catch (SQLiteException e14) {
                            zzi2.zzs.zzau().zzb().zzb("Error clearing complex main event", e14);
                        }
                    } else {
                        zzkiVar.zzi().zzJ(str, l10, this.zzd, this.zzb);
                    }
                    ArrayList arrayList = new ArrayList();
                    for (com.google.android.gms.internal.measurement.zzdg zzdgVar : this.zzb.zza()) {
                        this.zza.zzf.zzm();
                        if (zzkk.zzz(zzdcVar, zzdgVar.zzb()) == null) {
                            arrayList.add(zzdgVar);
                        }
                    }
                    if (arrayList.isEmpty()) {
                        zzc = this.zza.zzs.zzau().zzc();
                        str2 = "No unique parameters in main event. eventName";
                        zzc.zzb(str2, zzd);
                    } else {
                        arrayList.addAll(zza);
                        zza = arrayList;
                    }
                } else {
                    zzi.zzs.zzau().zzk().zza("Main event not found");
                }
                cursor.close();
                pair = null;
                if (pair != null) {
                }
                this.zza.zzs.zzau().zzc().zzc("Extra parameter without existing main event. eventName, eventId", zzd, l10);
                return null;
            }
            this.zzc = l10;
            this.zzb = zzdcVar;
            this.zza.zzf.zzm();
            Object zzA = zzkk.zzA(zzdcVar, "_epc");
            long longValue2 = ((Long) (zzA != null ? zzA : 0L)).longValue();
            this.zzd = longValue2;
            if (longValue2 <= 0) {
                zzc = this.zza.zzs.zzau().zzc();
                str2 = "Complex event with zero extra param count. eventName";
                zzc.zzb(str2, zzd);
            } else {
                this.zza.zzf.zzi().zzJ(str, (Long) Preconditions.checkNotNull(l10), this.zzd, zzdcVar);
            }
        }
        com.google.android.gms.internal.measurement.zzdb zzbu = zzdcVar.zzbu();
        zzbu.zzl(zzd);
        zzbu.zzi();
        zzbu.zzh(zza);
        return zzbu.zzaA();
    }
}
