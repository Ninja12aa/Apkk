package com.google.android.gms.measurement.internal;

import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import android.util.Pair;
import androidx.collection.a;
import com.genexus.android.websockets.WebSocketClient;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzmy;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes2.dex */
public final class zzfg extends zzjz implements zzad {
    private final Map<String, Map<String, String>> zza;
    private final Map<String, Map<String, Boolean>> zzb;
    private final Map<String, Map<String, Boolean>> zzc;
    private final Map<String, com.google.android.gms.internal.measurement.zzcq> zzd;
    private final Map<String, Map<String, Integer>> zze;
    private final Map<String, String> zzg;

    zzfg(zzki zzkiVar) {
        super(zzkiVar);
        this.zza = new a();
        this.zzb = new a();
        this.zzc = new a();
        this.zzd = new a();
        this.zzg = new a();
        this.zze = new a();
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x009a, code lost:
    
        if (r2 == null) goto L9;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0106  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void zzn(String str) {
        SQLiteException e10;
        Cursor cursor;
        Pair pair;
        Map map;
        zzZ();
        zzg();
        Preconditions.checkNotEmpty(str);
        if (this.zzd.get(str) == null) {
            zzai zzi = this.zzf.zzi();
            Preconditions.checkNotEmpty(str);
            zzi.zzg();
            zzi.zzZ();
            Cursor cursor2 = null;
            r1 = null;
            String str2 = null;
            try {
                cursor = zzi.zze().query("apps", new String[]{"remote_config", "config_last_modified_time"}, "app_id=?", new String[]{str}, null, null, null);
                try {
                    try {
                    } catch (SQLiteException e11) {
                        e10 = e11;
                        zzi.zzs.zzau().zzb().zzc("Error querying remote config. appId", zzem.zzl(str), e10);
                    }
                } catch (Throwable th) {
                    th = th;
                    cursor2 = cursor;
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
                byte[] blob = cursor.getBlob(0);
                String string = cursor.getString(1);
                if (cursor.moveToNext()) {
                    zzi.zzs.zzau().zzb().zzb("Got multiple records for app config, expected one. appId", zzem.zzl(str));
                }
                if (blob != null) {
                    pair = new Pair(blob, string);
                    cursor.close();
                    if (pair != null) {
                        this.zza.put(str, null);
                        this.zzb.put(str, null);
                        this.zzc.put(str, null);
                        this.zzd.put(str, null);
                        this.zzg.put(str, null);
                        map = this.zze;
                    } else {
                        com.google.android.gms.internal.measurement.zzcp zzbu = zzq(str, (byte[]) pair.first).zzbu();
                        zzo(str, zzbu);
                        this.zza.put(str, zzr(zzbu.zzaA()));
                        this.zzd.put(str, zzbu.zzaA());
                        zzmy.zzb();
                        if (this.zzs.zzc().zzn(null, zzea.zzaE)) {
                            map = this.zzg;
                            str2 = (String) pair.second;
                        } else {
                            map = this.zzg;
                        }
                    }
                    map.put(str, str2);
                }
            }
            cursor.close();
            pair = null;
            if (pair != null) {
            }
            map.put(str, str2);
        }
    }

    private final void zzo(String str, com.google.android.gms.internal.measurement.zzcp zzcpVar) {
        a aVar = new a();
        a aVar2 = new a();
        a aVar3 = new a();
        if (zzcpVar != null) {
            for (int i10 = 0; i10 < zzcpVar.zza(); i10++) {
                com.google.android.gms.internal.measurement.zzcn zzbu = zzcpVar.zzb(i10).zzbu();
                if (TextUtils.isEmpty(zzbu.zza())) {
                    this.zzs.zzau().zze().zza("EventConfig contained null event name");
                } else {
                    String zza = zzbu.zza();
                    String zzb = zzgm.zzb(zzbu.zza());
                    if (!TextUtils.isEmpty(zzb)) {
                        zzbu.zzb(zzb);
                        zzcpVar.zzc(i10, zzbu);
                    }
                    aVar.put(zza, Boolean.valueOf(zzbu.zzc()));
                    aVar2.put(zzbu.zza(), Boolean.valueOf(zzbu.zzd()));
                    if (zzbu.zze()) {
                        if (zzbu.zzf() < 2 || zzbu.zzf() > 65535) {
                            this.zzs.zzau().zze().zzc("Invalid sampling rate. Event name, sample rate", zzbu.zza(), Integer.valueOf(zzbu.zzf()));
                        } else {
                            aVar3.put(zzbu.zza(), Integer.valueOf(zzbu.zzf()));
                        }
                    }
                }
            }
        }
        this.zzb.put(str, aVar);
        this.zzc.put(str, aVar2);
        this.zze.put(str, aVar3);
    }

    private final com.google.android.gms.internal.measurement.zzcq zzq(String str, byte[] bArr) {
        if (bArr == null) {
            return com.google.android.gms.internal.measurement.zzcq.zzk();
        }
        try {
            com.google.android.gms.internal.measurement.zzcq zzaA = ((com.google.android.gms.internal.measurement.zzcp) zzkk.zzt(com.google.android.gms.internal.measurement.zzcq.zzj(), bArr)).zzaA();
            this.zzs.zzau().zzk().zzc("Parsed config. version, gmp_app_id", zzaA.zza() ? Long.valueOf(zzaA.zzb()) : null, zzaA.zzc() ? zzaA.zzd() : null);
            return zzaA;
        } catch (com.google.android.gms.internal.measurement.zzib e10) {
            e = e10;
            this.zzs.zzau().zze().zzc("Unable to merge remote config. appId", zzem.zzl(str), e);
            return com.google.android.gms.internal.measurement.zzcq.zzk();
        } catch (RuntimeException e11) {
            e = e11;
            this.zzs.zzau().zze().zzc("Unable to merge remote config. appId", zzem.zzl(str), e);
            return com.google.android.gms.internal.measurement.zzcq.zzk();
        }
    }

    private static final Map<String, String> zzr(com.google.android.gms.internal.measurement.zzcq zzcqVar) {
        a aVar = new a();
        if (zzcqVar != null) {
            for (com.google.android.gms.internal.measurement.zzcs zzcsVar : zzcqVar.zze()) {
                aVar.put(zzcsVar.zza(), zzcsVar.zzb());
            }
        }
        return aVar;
    }

    @Override // com.google.android.gms.measurement.internal.zzad
    public final String zza(String str, String str2) {
        zzg();
        zzn(str);
        Map<String, String> map = this.zza.get(str);
        if (map != null) {
            return map.get(str2);
        }
        return null;
    }

    @Override // com.google.android.gms.measurement.internal.zzjz
    protected final boolean zzaA() {
        return false;
    }

    protected final com.google.android.gms.internal.measurement.zzcq zzb(String str) {
        zzZ();
        zzg();
        Preconditions.checkNotEmpty(str);
        zzn(str);
        return this.zzd.get(str);
    }

    protected final String zzc(String str) {
        zzg();
        return this.zzg.get(str);
    }

    protected final void zzd(String str) {
        zzg();
        this.zzg.put(str, null);
    }

    final void zze(String str) {
        zzg();
        this.zzd.remove(str);
    }

    final boolean zzf(String str) {
        zzg();
        com.google.android.gms.internal.measurement.zzcq zzb = zzb(str);
        if (zzb == null) {
            return false;
        }
        return zzb.zzi();
    }

    protected final boolean zzh(String str, byte[] bArr, String str2) {
        zzZ();
        zzg();
        Preconditions.checkNotEmpty(str);
        com.google.android.gms.internal.measurement.zzcp zzbu = zzq(str, bArr).zzbu();
        if (zzbu == null) {
            return false;
        }
        zzo(str, zzbu);
        this.zzd.put(str, zzbu.zzaA());
        this.zzg.put(str, str2);
        this.zza.put(str, zzr(zzbu.zzaA()));
        this.zzf.zzi().zzL(str, new ArrayList(zzbu.zzd()));
        try {
            zzbu.zze();
            bArr = zzbu.zzaA().zzbp();
        } catch (RuntimeException e10) {
            this.zzs.zzau().zze().zzc("Unable to serialize reduced-size config. Storing full config instead. appId", zzem.zzl(str), e10);
        }
        zzmy.zzb();
        if (this.zzs.zzc().zzn(null, zzea.zzaE)) {
            this.zzf.zzi().zzw(str, bArr, str2);
        } else {
            this.zzf.zzi().zzw(str, bArr, null);
        }
        this.zzd.put(str, zzbu.zzaA());
        return true;
    }

    final boolean zzi(String str, String str2) {
        Boolean bool;
        zzg();
        zzn(str);
        if (zzl(str) && zzkp.zzR(str2)) {
            return true;
        }
        if (zzm(str) && zzkp.zzh(str2)) {
            return true;
        }
        Map<String, Boolean> map = this.zzb.get(str);
        if (map == null || (bool = map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    final boolean zzj(String str, String str2) {
        Boolean bool;
        zzg();
        zzn(str);
        if (FirebaseAnalytics.Event.ECOMMERCE_PURCHASE.equals(str2) || FirebaseAnalytics.Event.PURCHASE.equals(str2) || FirebaseAnalytics.Event.REFUND.equals(str2)) {
            return true;
        }
        Map<String, Boolean> map = this.zzc.get(str);
        if (map == null || (bool = map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    final int zzk(String str, String str2) {
        Integer num;
        zzg();
        zzn(str);
        Map<String, Integer> map = this.zze.get(str);
        if (map == null || (num = map.get(str2)) == null) {
            return 1;
        }
        return num.intValue();
    }

    final boolean zzl(String str) {
        return WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED.equals(zza(str, "measurement.upload.blacklist_internal"));
    }

    final boolean zzm(String str) {
        return WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED.equals(zza(str, "measurement.upload.blacklist_public"));
    }
}
