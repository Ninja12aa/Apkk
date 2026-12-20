package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.auth.api.credentials.CredentialsApi;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.sqlite.CursorWrapper;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.zzmg;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.medallia.digital.mobilesdk.j3;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
final class zzai extends zzjz {
    private static final String[] zza = {"last_bundled_timestamp", "ALTER TABLE events ADD COLUMN last_bundled_timestamp INTEGER;", "last_bundled_day", "ALTER TABLE events ADD COLUMN last_bundled_day INTEGER;", "last_sampled_complex_event_id", "ALTER TABLE events ADD COLUMN last_sampled_complex_event_id INTEGER;", "last_sampling_rate", "ALTER TABLE events ADD COLUMN last_sampling_rate INTEGER;", "last_exempt_from_sampling", "ALTER TABLE events ADD COLUMN last_exempt_from_sampling INTEGER;", "current_session_count", "ALTER TABLE events ADD COLUMN current_session_count INTEGER;"};
    private static final String[] zzb = {"origin", "ALTER TABLE user_attributes ADD COLUMN origin TEXT;"};
    private static final String[] zzc = {"app_version", "ALTER TABLE apps ADD COLUMN app_version TEXT;", "app_store", "ALTER TABLE apps ADD COLUMN app_store TEXT;", "gmp_version", "ALTER TABLE apps ADD COLUMN gmp_version INTEGER;", "dev_cert_hash", "ALTER TABLE apps ADD COLUMN dev_cert_hash INTEGER;", "measurement_enabled", "ALTER TABLE apps ADD COLUMN measurement_enabled INTEGER;", "last_bundle_start_timestamp", "ALTER TABLE apps ADD COLUMN last_bundle_start_timestamp INTEGER;", "day", "ALTER TABLE apps ADD COLUMN day INTEGER;", "daily_public_events_count", "ALTER TABLE apps ADD COLUMN daily_public_events_count INTEGER;", "daily_events_count", "ALTER TABLE apps ADD COLUMN daily_events_count INTEGER;", "daily_conversions_count", "ALTER TABLE apps ADD COLUMN daily_conversions_count INTEGER;", "remote_config", "ALTER TABLE apps ADD COLUMN remote_config BLOB;", "config_fetched_time", "ALTER TABLE apps ADD COLUMN config_fetched_time INTEGER;", "failed_config_fetch_time", "ALTER TABLE apps ADD COLUMN failed_config_fetch_time INTEGER;", "app_version_int", "ALTER TABLE apps ADD COLUMN app_version_int INTEGER;", "firebase_instance_id", "ALTER TABLE apps ADD COLUMN firebase_instance_id TEXT;", "daily_error_events_count", "ALTER TABLE apps ADD COLUMN daily_error_events_count INTEGER;", "daily_realtime_events_count", "ALTER TABLE apps ADD COLUMN daily_realtime_events_count INTEGER;", "health_monitor_sample", "ALTER TABLE apps ADD COLUMN health_monitor_sample TEXT;", "android_id", "ALTER TABLE apps ADD COLUMN android_id INTEGER;", "adid_reporting_enabled", "ALTER TABLE apps ADD COLUMN adid_reporting_enabled INTEGER;", "ssaid_reporting_enabled", "ALTER TABLE apps ADD COLUMN ssaid_reporting_enabled INTEGER;", "admob_app_id", "ALTER TABLE apps ADD COLUMN admob_app_id TEXT;", "linked_admob_app_id", "ALTER TABLE apps ADD COLUMN linked_admob_app_id TEXT;", "dynamite_version", "ALTER TABLE apps ADD COLUMN dynamite_version INTEGER;", "safelisted_events", "ALTER TABLE apps ADD COLUMN safelisted_events TEXT;", "ga_app_id", "ALTER TABLE apps ADD COLUMN ga_app_id TEXT;", "config_last_modified_time", "ALTER TABLE apps ADD COLUMN config_last_modified_time TEXT;"};
    private static final String[] zzd = {"realtime", "ALTER TABLE raw_events ADD COLUMN realtime INTEGER;"};
    private static final String[] zze = {"has_realtime", "ALTER TABLE queue ADD COLUMN has_realtime INTEGER;", "retry_count", "ALTER TABLE queue ADD COLUMN retry_count INTEGER;"};
    private static final String[] zzg = {"session_scoped", "ALTER TABLE event_filters ADD COLUMN session_scoped BOOLEAN;"};
    private static final String[] zzh = {"session_scoped", "ALTER TABLE property_filters ADD COLUMN session_scoped BOOLEAN;"};
    private static final String[] zzi = {"previous_install_count", "ALTER TABLE app2 ADD COLUMN previous_install_count INTEGER;"};
    private final zzah zzj;
    private final zzjv zzk;

    zzai(zzki zzkiVar) {
        super(zzkiVar);
        this.zzk = new zzjv(this.zzs.zzay());
        this.zzs.zzc();
        this.zzj = new zzah(this, this.zzs.zzax(), "google_app_measurement.db");
    }

    static final void zzX(ContentValues contentValues, String str, Object obj) {
        Preconditions.checkNotEmpty("value");
        Preconditions.checkNotNull(obj);
        if (obj instanceof String) {
            contentValues.put("value", (String) obj);
        } else if (obj instanceof Long) {
            contentValues.put("value", (Long) obj);
        } else {
            if (!(obj instanceof Double)) {
                throw new IllegalArgumentException("Invalid value type");
            }
            contentValues.put("value", (Double) obj);
        }
    }

    private final long zzab(String str, String[] strArr) {
        Cursor cursor = null;
        try {
            try {
                Cursor rawQuery = zze().rawQuery(str, strArr);
                if (!rawQuery.moveToFirst()) {
                    throw new SQLiteException("Database returned empty set");
                }
                long j10 = rawQuery.getLong(0);
                rawQuery.close();
                return j10;
            } catch (SQLiteException e10) {
                this.zzs.zzau().zzb().zzc("Database error", str, e10);
                throw e10;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    private final long zzac(String str, String[] strArr, long j10) {
        Cursor cursor = null;
        try {
            try {
                cursor = zze().rawQuery(str, strArr);
                if (!cursor.moveToFirst()) {
                    cursor.close();
                    return j10;
                }
                long j11 = cursor.getLong(0);
                cursor.close();
                return j11;
            } catch (SQLiteException e10) {
                this.zzs.zzau().zzb().zzc("Database error", str, e10);
                throw e10;
            }
        } catch (Throwable th) {
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
    }

    final void zzA() {
        zzg();
        zzZ();
        if (zzM()) {
            long zza2 = this.zzf.zzn().zza.zza();
            long elapsedRealtime = this.zzs.zzay().elapsedRealtime();
            long abs = Math.abs(elapsedRealtime - zza2);
            this.zzs.zzc();
            if (abs > zzea.zzx.zzb(null).longValue()) {
                this.zzf.zzn().zza.zzb(elapsedRealtime);
                zzg();
                zzZ();
                if (zzM()) {
                    SQLiteDatabase zze2 = zze();
                    String valueOf = String.valueOf(this.zzs.zzay().currentTimeMillis());
                    this.zzs.zzc();
                    int delete = zze2.delete("queue", "abs(bundle_end_timestamp - ?) > cast(? as integer)", new String[]{valueOf, String.valueOf(zzae.zzA())});
                    if (delete > 0) {
                        this.zzs.zzau().zzk().zzb("Deleted stale rows. rowsDeleted", Integer.valueOf(delete));
                    }
                }
            }
        }
    }

    @VisibleForTesting
    final void zzB(List<Long> list) {
        zzg();
        zzZ();
        Preconditions.checkNotNull(list);
        Preconditions.checkNotZero(list.size());
        if (zzM()) {
            String join = TextUtils.join(",", list);
            StringBuilder sb2 = new StringBuilder(String.valueOf(join).length() + 2);
            sb2.append("(");
            sb2.append(join);
            sb2.append(")");
            String sb3 = sb2.toString();
            StringBuilder sb4 = new StringBuilder(String.valueOf(sb3).length() + 80);
            sb4.append("SELECT COUNT(1) FROM queue WHERE rowid IN ");
            sb4.append(sb3);
            sb4.append(" AND retry_count =  2147483647 LIMIT 1");
            if (zzab(sb4.toString(), null) > 0) {
                this.zzs.zzau().zze().zza("The number of upload retries exceeds the limit. Will remain unchanged.");
            }
            try {
                SQLiteDatabase zze2 = zze();
                StringBuilder sb5 = new StringBuilder(String.valueOf(sb3).length() + j3.f23712d);
                sb5.append("UPDATE queue SET retry_count = IFNULL(retry_count, 0) + 1 WHERE rowid IN ");
                sb5.append(sb3);
                sb5.append(" AND (retry_count IS NULL OR retry_count < ");
                sb5.append(Api.BaseClientBuilder.API_PRIORITY_OTHER);
                sb5.append(")");
                zze2.execSQL(sb5.toString());
            } catch (SQLiteException e10) {
                this.zzs.zzau().zzb().zzb("Error incrementing retry count. error", e10);
            }
        }
    }

    @VisibleForTesting
    final Object zzC(Cursor cursor, int i10) {
        int type = cursor.getType(i10);
        if (type == 0) {
            this.zzs.zzau().zzb().zza("Loaded invalid null value from database");
            return null;
        }
        if (type == 1) {
            return Long.valueOf(cursor.getLong(i10));
        }
        if (type == 2) {
            return Double.valueOf(cursor.getDouble(i10));
        }
        if (type == 3) {
            return cursor.getString(i10);
        }
        if (type != 4) {
            this.zzs.zzau().zzb().zzb("Loaded invalid unknown value type, ignoring it", Integer.valueOf(type));
            return null;
        }
        this.zzs.zzau().zzb().zza("Loaded invalid blob type value, ignoring it");
        return null;
    }

    public final long zzD() {
        return zzac("select max(bundle_end_timestamp) from queue", null, 0L);
    }

    @VisibleForTesting
    protected final long zzE(String str, String str2) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty("first_open_count");
        zzg();
        zzZ();
        SQLiteDatabase zze2 = zze();
        zze2.beginTransaction();
        long j10 = 0;
        try {
            try {
                StringBuilder sb2 = new StringBuilder(48);
                sb2.append("select ");
                sb2.append("first_open_count");
                sb2.append(" from app2 where app_id=?");
                long zzac = zzac(sb2.toString(), new String[]{str}, -1L);
                if (zzac == -1) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("app_id", str);
                    contentValues.put("first_open_count", (Integer) 0);
                    contentValues.put("previous_install_count", (Integer) 0);
                    if (zze2.insertWithOnConflict("app2", null, contentValues, 5) == -1) {
                        this.zzs.zzau().zzb().zzc("Failed to insert column (got -1). appId", zzem.zzl(str), "first_open_count");
                        return -1L;
                    }
                    zzac = 0;
                }
                try {
                    ContentValues contentValues2 = new ContentValues();
                    contentValues2.put("app_id", str);
                    contentValues2.put("first_open_count", Long.valueOf(1 + zzac));
                    if (zze2.update("app2", contentValues2, "app_id = ?", new String[]{str}) == 0) {
                        this.zzs.zzau().zzb().zzc("Failed to update column (got 0). appId", zzem.zzl(str), "first_open_count");
                        return -1L;
                    }
                    zze2.setTransactionSuccessful();
                    return zzac;
                } catch (SQLiteException e10) {
                    e = e10;
                    j10 = zzac;
                    this.zzs.zzau().zzb().zzd("Error inserting column. appId", zzem.zzl(str), "first_open_count", e);
                    zze2.endTransaction();
                    return j10;
                }
            } finally {
                zze2.endTransaction();
            }
        } catch (SQLiteException e11) {
            e = e11;
        }
    }

    public final long zzF() {
        return zzac("select max(timestamp) from raw_events", null, 0L);
    }

    public final boolean zzG() {
        return zzab("select count(1) > 0 from raw_events", null) != 0;
    }

    public final boolean zzH() {
        return zzab("select count(1) > 0 from raw_events where realtime = 1", null) != 0;
    }

    public final long zzI(String str) {
        Preconditions.checkNotEmpty(str);
        return zzac("select count(1) from events where app_id=? and name not like '!_%' escape '!'", new String[]{str}, 0L);
    }

    public final boolean zzJ(String str, Long l10, long j10, com.google.android.gms.internal.measurement.zzdc zzdcVar) {
        zzg();
        zzZ();
        Preconditions.checkNotNull(zzdcVar);
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(l10);
        byte[] zzbp = zzdcVar.zzbp();
        this.zzs.zzau().zzk().zzc("Saving complex main event, appId, data size", this.zzs.zzm().zzc(str), Integer.valueOf(zzbp.length));
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("event_id", l10);
        contentValues.put("children_to_process", Long.valueOf(j10));
        contentValues.put("main_event", zzbp);
        try {
            if (zze().insertWithOnConflict("main_event_params", null, contentValues, 5) != -1) {
                return true;
            }
            this.zzs.zzau().zzb().zzb("Failed to insert complex main event (got -1). appId", zzem.zzl(str));
            return false;
        } catch (SQLiteException e10) {
            this.zzs.zzau().zzb().zzc("Error storing complex main event. appId", zzem.zzl(str), e10);
            return false;
        }
    }

    /* JADX WARN: Not initialized variable reg: 1, insn: 0x00bf: MOVE (r0 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]), block:B:58:0x00bf */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00dc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Bundle zzK(String str) {
        Cursor cursor;
        Cursor cursor2;
        zzg();
        zzZ();
        Cursor cursor3 = null;
        try {
            try {
                cursor = zze().rawQuery("select parameters from default_event_params where app_id=?", new String[]{str});
                try {
                    if (!cursor.moveToFirst()) {
                        this.zzs.zzau().zzk().zza("Default event parameters not found");
                        cursor.close();
                        return null;
                    }
                    try {
                        com.google.android.gms.internal.measurement.zzdc zzaA = ((com.google.android.gms.internal.measurement.zzdb) zzkk.zzt(com.google.android.gms.internal.measurement.zzdc.zzk(), cursor.getBlob(0))).zzaA();
                        this.zzf.zzm();
                        List<com.google.android.gms.internal.measurement.zzdg> zza2 = zzaA.zza();
                        Bundle bundle = new Bundle();
                        for (com.google.android.gms.internal.measurement.zzdg zzdgVar : zza2) {
                            String zzb2 = zzdgVar.zzb();
                            if (zzdgVar.zzi()) {
                                bundle.putDouble(zzb2, zzdgVar.zzj());
                            } else if (zzdgVar.zzg()) {
                                bundle.putFloat(zzb2, zzdgVar.zzh());
                            } else if (zzdgVar.zzc()) {
                                bundle.putString(zzb2, zzdgVar.zzd());
                            } else if (zzdgVar.zze()) {
                                bundle.putLong(zzb2, zzdgVar.zzf());
                            }
                        }
                        cursor.close();
                        return bundle;
                    } catch (IOException e10) {
                        this.zzs.zzau().zzb().zzc("Failed to retrieve default event parameters. appId", zzem.zzl(str), e10);
                        cursor.close();
                        return null;
                    }
                } catch (SQLiteException e11) {
                    e = e11;
                    this.zzs.zzau().zzb().zzb("Error selecting default event parameters", e);
                    if (cursor != null) {
                        cursor.close();
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                cursor3 = cursor2;
                if (cursor3 != null) {
                    cursor3.close();
                }
                throw th;
            }
        } catch (SQLiteException e12) {
            e = e12;
            cursor = null;
        } catch (Throwable th2) {
            th = th2;
            if (cursor3 != null) {
            }
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0385, code lost:
    
        zzZ();
        zzg();
        com.google.android.gms.common.internal.Preconditions.checkNotEmpty(r25);
        r0 = zze();
        r10 = r17;
        r0.delete("property_filters", r10, new java.lang.String[]{r4, java.lang.String.valueOf(r9)});
        r0.delete("event_filters", r10, new java.lang.String[]{r4, java.lang.String.valueOf(r9)});
        r17 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x03b5, code lost:
    
        r4 = r22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0261, code lost:
    
        r8 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0245, code lost:
    
        r8 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x01eb, code lost:
    
        r0 = r24.zzs.zzau().zze();
        r8 = com.google.android.gms.measurement.internal.zzem.zzl(r25);
        r10 = java.lang.Integer.valueOf(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0203, code lost:
    
        if (r11.zza() == false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0205, code lost:
    
        r20 = java.lang.Integer.valueOf(r11.zzb());
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0212, code lost:
    
        r0.zzd("Event filter had no event name. Audience definition ignored. appId, audienceId, filterId", r8, r10, java.lang.String.valueOf(r20));
        r22 = r4;
        r4 = r25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0210, code lost:
    
        r20 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x02a7, code lost:
    
        r22 = r4;
        r4 = r25;
        r0 = r0.zzc().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x02b7, code lost:
    
        if (r0.hasNext() == false) goto L181;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x02b9, code lost:
    
        r3 = r0.next();
        zzZ();
        zzg();
        com.google.android.gms.common.internal.Preconditions.checkNotEmpty(r25);
        com.google.android.gms.common.internal.Preconditions.checkNotNull(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x02d3, code lost:
    
        if (android.text.TextUtils.isEmpty(r3.zzc()) == false) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0302, code lost:
    
        r10 = r3.zzbp();
        r11 = new android.content.ContentValues();
        r11.put("app_id", r4);
        r11.put("audience_id", java.lang.Integer.valueOf(r9));
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0319, code lost:
    
        if (r3.zza() == false) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x031b, code lost:
    
        r14 = java.lang.Integer.valueOf(r3.zzb());
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x0325, code lost:
    
        r11.put("filter_id", r14);
        r23 = r0;
        r11.put("property_name", r3.zzc());
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x0337, code lost:
    
        if (r3.zzg() == false) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x0339, code lost:
    
        r0 = java.lang.Boolean.valueOf(r3.zzh());
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x0343, code lost:
    
        r11.put("session_scoped", r0);
        r11.put("data", r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0357, code lost:
    
        if (zze().insertWithOnConflict("property_filters", null, r11, 5) != (-1)) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x036f, code lost:
    
        r0 = r23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x0359, code lost:
    
        r24.zzs.zzau().zzb().zzb("Failed to insert property filter (got -1). appId", com.google.android.gms.measurement.internal.zzem.zzl(r25));
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x036d, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x0373, code lost:
    
        r3 = r24.zzs.zzau().zzb();
        r7 = "Error storing property filter. appId";
        r8 = com.google.android.gms.measurement.internal.zzem.zzl(r25);
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x0342, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x0324, code lost:
    
        r14 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x02d5, code lost:
    
        r0 = r24.zzs.zzau().zze();
        r8 = com.google.android.gms.measurement.internal.zzem.zzl(r25);
        r10 = java.lang.Integer.valueOf(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x02ed, code lost:
    
        if (r3.zza() == false) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x02ef, code lost:
    
        r3 = java.lang.Integer.valueOf(r3.zzb());
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x02f9, code lost:
    
        r0.zzd("Property filter had no property name. Audience definition ignored. appId, audienceId, filterId", r8, r10, java.lang.String.valueOf(r3));
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x02f8, code lost:
    
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0188, code lost:
    
        r10 = r0.zzc().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0194, code lost:
    
        if (r10.hasNext() == false) goto L164;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x01a0, code lost:
    
        if (r10.next().zza() != false) goto L174;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x01a2, code lost:
    
        r0 = r24.zzs.zzau().zze();
        r7 = "Property filter with no ID. Audience definition ignored. appId, audienceId";
        r8 = com.google.android.gms.measurement.internal.zzem.zzl(r25);
        r9 = java.lang.Integer.valueOf(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01b7, code lost:
    
        r10 = r0.zzf().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x01cd, code lost:
    
        if (r10.hasNext() == false) goto L176;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01cf, code lost:
    
        r11 = r10.next();
        zzZ();
        zzg();
        com.google.android.gms.common.internal.Preconditions.checkNotEmpty(r25);
        com.google.android.gms.common.internal.Preconditions.checkNotNull(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x01e9, code lost:
    
        if (android.text.TextUtils.isEmpty(r11.zzc()) == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x021f, code lost:
    
        r14 = r11.zzbp();
        r3 = new android.content.ContentValues();
        r22 = r4;
        r4 = r25;
        r3.put("app_id", r4);
        r3.put("audience_id", java.lang.Integer.valueOf(r9));
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x023a, code lost:
    
        if (r11.zza() == false) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x023c, code lost:
    
        r8 = java.lang.Integer.valueOf(r11.zzb());
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0246, code lost:
    
        r3.put("filter_id", r8);
        r3.put("event_name", r11.zzc());
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0256, code lost:
    
        if (r11.zzk() == false) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0258, code lost:
    
        r8 = java.lang.Boolean.valueOf(r11.zzm());
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0262, code lost:
    
        r3.put("session_scoped", r8);
        r3.put("data", r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0276, code lost:
    
        if (zze().insertWithOnConflict("event_filters", null, r3, 5) != (-1)) goto L178;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0278, code lost:
    
        r24.zzs.zzau().zzb().zzb("Failed to insert event filter (got -1). appId", com.google.android.gms.measurement.internal.zzem.zzl(r25));
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x028b, code lost:
    
        r4 = r22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0291, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0292, code lost:
    
        r3 = r24.zzs.zzau().zzb();
        r7 = "Error storing event filter. appId";
        r8 = com.google.android.gms.measurement.internal.zzem.zzl(r25);
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x02a2, code lost:
    
        r3.zzc(r7, r8, r0);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final void zzL(String str, List<com.google.android.gms.internal.measurement.zzbv> list) {
        zzek zze2;
        String str2;
        Object zzl;
        Integer valueOf;
        String str3;
        com.google.android.gms.internal.measurement.zzbu zzbuVar;
        boolean z10;
        String str4 = "app_id=? and audience_id=?";
        Preconditions.checkNotNull(list);
        int i10 = 0;
        while (i10 < list.size()) {
            com.google.android.gms.internal.measurement.zzbu zzbu = list.get(i10).zzbu();
            if (zzbu.zzd() != 0) {
                zzbuVar = zzbu;
                int i11 = 0;
                while (i11 < zzbuVar.zzd()) {
                    com.google.android.gms.internal.measurement.zzbw zzbu2 = zzbuVar.zze(i11).zzbu();
                    com.google.android.gms.internal.measurement.zzbw clone = zzbu2.clone();
                    String zzb2 = zzgm.zzb(zzbu2.zza());
                    if (zzb2 != null) {
                        clone.zzb(zzb2);
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    int i12 = 0;
                    while (i12 < zzbu2.zzc()) {
                        com.google.android.gms.internal.measurement.zzbz zzd2 = zzbu2.zzd(i12);
                        com.google.android.gms.internal.measurement.zzbw zzbwVar = zzbu2;
                        String str5 = str4;
                        String zzc2 = zzhx.zzc(zzd2.zzh(), zzgn.zza, zzgn.zzb);
                        if (zzc2 != null) {
                            com.google.android.gms.internal.measurement.zzby zzbu3 = zzd2.zzbu();
                            zzbu3.zza(zzc2);
                            clone.zze(i12, zzbu3.zzaA());
                            z10 = true;
                        }
                        i12++;
                        zzbu2 = zzbwVar;
                        str4 = str5;
                    }
                    String str6 = str4;
                    if (z10) {
                        zzbuVar.zzf(i11, clone);
                        list.set(i10, zzbu.zzaA());
                        zzbuVar = zzbu;
                    }
                    i11++;
                    str4 = str6;
                }
                str3 = str4;
            } else {
                str3 = str4;
                zzbuVar = zzbu;
            }
            if (zzbuVar.zza() != 0) {
                for (int i13 = 0; i13 < zzbuVar.zza(); i13++) {
                    com.google.android.gms.internal.measurement.zzcg zzb3 = zzbuVar.zzb(i13);
                    String zzc3 = zzhx.zzc(zzb3.zzc(), zzgo.zza, zzgo.zzb);
                    if (zzc3 != null) {
                        com.google.android.gms.internal.measurement.zzcf zzbu4 = zzb3.zzbu();
                        zzbu4.zza(zzc3);
                        zzbuVar.zzc(i13, zzbu4);
                        list.set(i10, zzbu.zzaA());
                        zzbuVar = zzbu;
                    }
                }
            }
            i10++;
            str4 = str3;
        }
        String str7 = str4;
        zzZ();
        zzg();
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(list);
        SQLiteDatabase zze3 = zze();
        zze3.beginTransaction();
        try {
            zzZ();
            zzg();
            Preconditions.checkNotEmpty(str);
            SQLiteDatabase zze4 = zze();
            zze4.delete("property_filters", "app_id=?", new String[]{str});
            zze4.delete("event_filters", "app_id=?", new String[]{str});
            Iterator<com.google.android.gms.internal.measurement.zzbv> it = list.iterator();
            while (it.hasNext()) {
                com.google.android.gms.internal.measurement.zzbv next = it.next();
                zzZ();
                zzg();
                Preconditions.checkNotEmpty(str);
                Preconditions.checkNotNull(next);
                if (next.zza()) {
                    int zzb4 = next.zzb();
                    Iterator<com.google.android.gms.internal.measurement.zzbx> it2 = next.zzf().iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        if (!it2.next().zza()) {
                            zze2 = this.zzs.zzau().zze();
                            str2 = "Event filter with no ID. Audience definition ignored. appId, audienceId";
                            zzl = zzem.zzl(str);
                            valueOf = Integer.valueOf(zzb4);
                            break;
                        }
                    }
                    zze2.zzc(str2, zzl, valueOf);
                } else {
                    this.zzs.zzau().zze().zzb("Audience with no ID. appId", zzem.zzl(str));
                }
            }
            ArrayList arrayList = new ArrayList();
            for (com.google.android.gms.internal.measurement.zzbv zzbvVar : list) {
                arrayList.add(zzbvVar.zza() ? Integer.valueOf(zzbvVar.zzb()) : null);
            }
            Preconditions.checkNotEmpty(str);
            zzZ();
            zzg();
            SQLiteDatabase zze5 = zze();
            try {
                long zzab = zzab("select count(1) from audience_filter_values where app_id=?", new String[]{str});
                int max = Math.max(0, Math.min(CredentialsApi.CREDENTIAL_PICKER_REQUEST_CODE, this.zzs.zzc().zzk(str, zzea.zzE)));
                if (zzab > max) {
                    ArrayList arrayList2 = new ArrayList();
                    int i14 = 0;
                    while (true) {
                        if (i14 >= arrayList.size()) {
                            String join = TextUtils.join(",", arrayList2);
                            StringBuilder sb2 = new StringBuilder(String.valueOf(join).length() + 2);
                            sb2.append("(");
                            sb2.append(join);
                            sb2.append(")");
                            String sb3 = sb2.toString();
                            StringBuilder sb4 = new StringBuilder(String.valueOf(sb3).length() + 140);
                            sb4.append("audience_id in (select audience_id from audience_filter_values where app_id=? and audience_id not in ");
                            sb4.append(sb3);
                            sb4.append(" order by rowid desc limit -1 offset ?)");
                            zze5.delete("audience_filter_values", sb4.toString(), new String[]{str, Integer.toString(max)});
                            break;
                        }
                        Integer num = (Integer) arrayList.get(i14);
                        if (num == null) {
                            break;
                        }
                        arrayList2.add(Integer.toString(num.intValue()));
                        i14++;
                    }
                }
            } catch (SQLiteException e10) {
                this.zzs.zzau().zzb().zzc("Database error querying filters. appId", zzem.zzl(str), e10);
            }
            zze3.setTransactionSuccessful();
            zze3.endTransaction();
        } catch (Throwable th) {
            zze3.endTransaction();
            throw th;
        }
    }

    @VisibleForTesting
    protected final boolean zzM() {
        Context zzax = this.zzs.zzax();
        this.zzs.zzc();
        return zzax.getDatabasePath("google_app_measurement.db").exists();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 4, insn: 0x0082: MOVE (r3 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]), block:B:108:0x0082 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v2, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r4v3, types: [boolean] */
    public final void zzW(String str, long j10, long j11, zzkh zzkhVar) {
        ?? r42;
        Cursor cursor;
        String str2;
        Cursor rawQuery;
        String string;
        String str3;
        String[] strArr;
        Preconditions.checkNotNull(zzkhVar);
        zzg();
        zzZ();
        Cursor cursor2 = null;
        r3 = null;
        r3 = null;
        String str4 = null;
        try {
            try {
                SQLiteDatabase zze2 = zze();
                r42 = TextUtils.isEmpty(null);
                try {
                    if (r42 != 0) {
                        String[] strArr2 = j11 != -1 ? new String[]{String.valueOf(j11), String.valueOf(j10)} : new String[]{String.valueOf(j10)};
                        str2 = j11 != -1 ? "rowid <= ? and " : "";
                        StringBuilder sb2 = new StringBuilder(str2.length() + 148);
                        sb2.append("select app_id, metadata_fingerprint from raw_events where ");
                        sb2.append(str2);
                        sb2.append("app_id in (select app_id from apps where config_fetched_time >= ?) order by rowid limit 1;");
                        rawQuery = zze2.rawQuery(sb2.toString(), strArr2);
                        if (!rawQuery.moveToFirst()) {
                            rawQuery.close();
                            return;
                        } else {
                            str4 = rawQuery.getString(0);
                            string = rawQuery.getString(1);
                            rawQuery.close();
                        }
                    } else {
                        String[] strArr3 = j11 != -1 ? new String[]{null, String.valueOf(j11)} : new String[]{null};
                        str2 = j11 != -1 ? " and rowid <= ?" : "";
                        StringBuilder sb3 = new StringBuilder(str2.length() + 84);
                        sb3.append("select metadata_fingerprint from raw_events where app_id = ?");
                        sb3.append(str2);
                        sb3.append(" order by rowid limit 1;");
                        rawQuery = zze2.rawQuery(sb3.toString(), strArr3);
                        if (!rawQuery.moveToFirst()) {
                            rawQuery.close();
                            return;
                        } else {
                            string = rawQuery.getString(0);
                            rawQuery.close();
                        }
                    }
                    Cursor cursor3 = rawQuery;
                    String str5 = string;
                    try {
                        String str6 = str5;
                        Cursor query = zze2.query("raw_events_metadata", new String[]{"metadata"}, "app_id = ? and metadata_fingerprint = ?", new String[]{str4, str5}, null, null, "rowid", "2");
                        try {
                            if (!query.moveToFirst()) {
                                this.zzs.zzau().zzb().zzb("Raw event metadata record is missing. appId", zzem.zzl(str4));
                                query.close();
                                return;
                            }
                            try {
                                try {
                                    com.google.android.gms.internal.measurement.zzdk zzaA = ((com.google.android.gms.internal.measurement.zzdj) zzkk.zzt(com.google.android.gms.internal.measurement.zzdk.zzaj(), query.getBlob(0))).zzaA();
                                    if (query.moveToNext()) {
                                        this.zzs.zzau().zze().zzb("Get multiple raw event metadata records, expected one. appId", zzem.zzl(str4));
                                    }
                                    query.close();
                                    Preconditions.checkNotNull(zzaA);
                                    zzkhVar.zza = zzaA;
                                    if (j11 != -1) {
                                        str3 = "app_id = ? and metadata_fingerprint = ? and rowid <= ?";
                                        strArr = new String[]{str4, str6, String.valueOf(j11)};
                                    } else {
                                        str3 = "app_id = ? and metadata_fingerprint = ?";
                                        strArr = new String[]{str4, str6};
                                    }
                                    Cursor query2 = zze2.query("raw_events", new String[]{"rowid", AppMeasurementSdk.ConditionalUserProperty.NAME, "timestamp", "data"}, str3, strArr, null, null, "rowid", null);
                                    if (!query2.moveToFirst()) {
                                        this.zzs.zzau().zze().zzb("Raw event data disappeared while in transaction. appId", zzem.zzl(str4));
                                        query2.close();
                                        return;
                                    }
                                    do {
                                        long j12 = query2.getLong(0);
                                        try {
                                            com.google.android.gms.internal.measurement.zzdb zzdbVar = (com.google.android.gms.internal.measurement.zzdb) zzkk.zzt(com.google.android.gms.internal.measurement.zzdc.zzk(), query2.getBlob(3));
                                            zzdbVar.zzl(query2.getString(1));
                                            zzdbVar.zzo(query2.getLong(2));
                                            if (!zzkhVar.zza(j12, zzdbVar.zzaA())) {
                                                query2.close();
                                                return;
                                            }
                                        } catch (IOException e10) {
                                            this.zzs.zzau().zzb().zzc("Data loss. Failed to merge raw event. appId", zzem.zzl(str4), e10);
                                        }
                                    } while (query2.moveToNext());
                                    query2.close();
                                } catch (IOException e11) {
                                    this.zzs.zzau().zzb().zzc("Data loss. Failed to merge raw event metadata. appId", zzem.zzl(str4), e11);
                                    query.close();
                                }
                            } catch (SQLiteException e12) {
                                e = e12;
                                r42 = str6;
                                this.zzs.zzau().zzb().zzc("Data loss. Error selecting raw event. appId", zzem.zzl(str4), e);
                                if (r42 != 0) {
                                    r42.close();
                                }
                            } catch (Throwable th) {
                                th = th;
                                cursor2 = str6;
                                if (cursor2 != null) {
                                    cursor2.close();
                                }
                                throw th;
                            }
                        } catch (SQLiteException e13) {
                            e = e13;
                            str6 = query;
                        } catch (Throwable th2) {
                            th = th2;
                            str6 = query;
                        }
                    } catch (SQLiteException e14) {
                        e = e14;
                        r42 = cursor3;
                    } catch (Throwable th3) {
                        th = th3;
                        cursor2 = cursor3;
                    }
                } catch (SQLiteException e15) {
                    e = e15;
                }
            } catch (Throwable th4) {
                th = th4;
                cursor2 = cursor;
            }
        } catch (SQLiteException e16) {
            e = e16;
            r42 = 0;
        } catch (Throwable th5) {
            th = th5;
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzjz
    protected final boolean zzaA() {
        return false;
    }

    public final void zzb() {
        zzZ();
        zze().beginTransaction();
    }

    public final void zzc() {
        zzZ();
        zze().setTransactionSuccessful();
    }

    public final void zzd() {
        zzZ();
        zze().endTransaction();
    }

    @VisibleForTesting
    final SQLiteDatabase zze() {
        zzg();
        try {
            return this.zzj.getWritableDatabase();
        } catch (SQLiteException e10) {
            this.zzs.zzau().zze().zzb("Error opening database", e10);
            throw e10;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0135  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final zzao zzf(String str, String str2) {
        Cursor cursor;
        Boolean bool;
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        zzg();
        zzZ();
        CursorWrapper cursorWrapper = 0;
        try {
            try {
                cursor = zze().query("events", (String[]) new ArrayList(Arrays.asList("lifetime_count", "current_bundle_count", "last_fire_timestamp", "last_bundled_timestamp", "last_bundled_day", "last_sampled_complex_event_id", "last_sampling_rate", "last_exempt_from_sampling", "current_session_count")).toArray(new String[0]), "app_id=? and name=?", new String[]{str, str2}, null, null, null);
                try {
                    if (!cursor.moveToFirst()) {
                        cursor.close();
                        return null;
                    }
                    long j10 = cursor.getLong(0);
                    long j11 = cursor.getLong(1);
                    long j12 = cursor.getLong(2);
                    long j13 = cursor.isNull(3) ? 0L : cursor.getLong(3);
                    Long valueOf = cursor.isNull(4) ? null : Long.valueOf(cursor.getLong(4));
                    Long valueOf2 = cursor.isNull(5) ? null : Long.valueOf(cursor.getLong(5));
                    Long valueOf3 = cursor.isNull(6) ? null : Long.valueOf(cursor.getLong(6));
                    if (cursor.isNull(7)) {
                        bool = null;
                    } else {
                        bool = Boolean.valueOf(cursor.getLong(7) == 1);
                    }
                    zzao zzaoVar = new zzao(str, str2, j10, j11, cursor.isNull(8) ? 0L : cursor.getLong(8), j12, j13, valueOf, valueOf2, valueOf3, bool);
                    if (cursor.moveToNext()) {
                        this.zzs.zzau().zzb().zzb("Got multiple records for event aggregates, expected one. appId", zzem.zzl(str));
                    }
                    cursor.close();
                    return zzaoVar;
                } catch (SQLiteException e10) {
                    e = e10;
                    this.zzs.zzau().zzb().zzd("Error querying events. appId", zzem.zzl(str), this.zzs.zzm().zzc(str2), e);
                    if (cursor != null) {
                        cursor.close();
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                cursorWrapper = "current_bundle_count";
                if (cursorWrapper != 0) {
                    cursorWrapper.close();
                }
                throw th;
            }
        } catch (SQLiteException e11) {
            e = e11;
            cursor = null;
        } catch (Throwable th2) {
            th = th2;
            if (cursorWrapper != 0) {
            }
            throw th;
        }
    }

    public final void zzh(zzao zzaoVar) {
        Preconditions.checkNotNull(zzaoVar);
        zzg();
        zzZ();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", zzaoVar.zza);
        contentValues.put(AppMeasurementSdk.ConditionalUserProperty.NAME, zzaoVar.zzb);
        contentValues.put("lifetime_count", Long.valueOf(zzaoVar.zzc));
        contentValues.put("current_bundle_count", Long.valueOf(zzaoVar.zzd));
        contentValues.put("last_fire_timestamp", Long.valueOf(zzaoVar.zzf));
        contentValues.put("last_bundled_timestamp", Long.valueOf(zzaoVar.zzg));
        contentValues.put("last_bundled_day", zzaoVar.zzh);
        contentValues.put("last_sampled_complex_event_id", zzaoVar.zzi);
        contentValues.put("last_sampling_rate", zzaoVar.zzj);
        contentValues.put("current_session_count", Long.valueOf(zzaoVar.zze));
        Boolean bool = zzaoVar.zzk;
        contentValues.put("last_exempt_from_sampling", (bool == null || !bool.booleanValue()) ? null : 1L);
        try {
            if (zze().insertWithOnConflict("events", null, contentValues, 5) == -1) {
                this.zzs.zzau().zzb().zzb("Failed to insert/update event aggregates (got -1). appId", zzem.zzl(zzaoVar.zza));
            }
        } catch (SQLiteException e10) {
            this.zzs.zzau().zzb().zzc("Error storing event aggregates. appId", zzem.zzl(zzaoVar.zza), e10);
        }
    }

    public final void zzi(String str, String str2) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        zzg();
        zzZ();
        try {
            zze().delete("user_attributes", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e10) {
            this.zzs.zzau().zzb().zzd("Error deleting user property. appId", zzem.zzl(str), this.zzs.zzm().zze(str2), e10);
        }
    }

    public final boolean zzj(zzkn zzknVar) {
        Preconditions.checkNotNull(zzknVar);
        zzg();
        zzZ();
        if (zzk(zzknVar.zza, zzknVar.zzc) == null) {
            if (zzkp.zzh(zzknVar.zzc)) {
                if (zzab("select count(1) from user_attributes where app_id=? and name not like '!_%' escape '!'", new String[]{zzknVar.zza}) >= this.zzs.zzc().zzl(zzknVar.zza, zzea.zzF, 25, 100)) {
                    return false;
                }
            } else if (!"_npa".equals(zzknVar.zzc)) {
                long zzab = zzab("select count(1) from user_attributes where app_id=? and origin=? AND name like '!_%' escape '!'", new String[]{zzknVar.zza, zzknVar.zzb});
                this.zzs.zzc();
                if (zzab >= 25) {
                    return false;
                }
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", zzknVar.zza);
        contentValues.put("origin", zzknVar.zzb);
        contentValues.put(AppMeasurementSdk.ConditionalUserProperty.NAME, zzknVar.zzc);
        contentValues.put("set_timestamp", Long.valueOf(zzknVar.zzd));
        zzX(contentValues, "value", zzknVar.zze);
        try {
            if (zze().insertWithOnConflict("user_attributes", null, contentValues, 5) != -1) {
                return true;
            }
            this.zzs.zzau().zzb().zzb("Failed to insert/update user property (got -1). appId", zzem.zzl(zzknVar.zza));
            return true;
        } catch (SQLiteException e10) {
            this.zzs.zzau().zzb().zzc("Error storing user property. appId", zzem.zzl(zzknVar.zza), e10);
            return true;
        }
    }

    /* JADX WARN: Not initialized variable reg: 3, insn: 0x007a: MOVE (r2 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]), block:B:27:0x007a */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final zzkn zzk(String str, String str2) {
        Cursor cursor;
        Cursor cursor2;
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        zzg();
        zzZ();
        Cursor cursor3 = null;
        try {
            try {
                cursor = zze().query("user_attributes", new String[]{"set_timestamp", "value", "origin"}, "app_id=? and name=?", new String[]{str, str2}, null, null, null);
                try {
                    if (!cursor.moveToFirst()) {
                        cursor.close();
                        return null;
                    }
                    long j10 = cursor.getLong(0);
                    Object zzC = zzC(cursor, 1);
                    if (zzC == null) {
                        cursor.close();
                        return null;
                    }
                    zzkn zzknVar = new zzkn(str, cursor.getString(2), str2, j10, zzC);
                    if (cursor.moveToNext()) {
                        this.zzs.zzau().zzb().zzb("Got multiple records for user property, expected one. appId", zzem.zzl(str));
                    }
                    cursor.close();
                    return zzknVar;
                } catch (SQLiteException e10) {
                    e = e10;
                    this.zzs.zzau().zzb().zzd("Error querying user property. appId", zzem.zzl(str), this.zzs.zzm().zze(str2), e);
                    if (cursor != null) {
                        cursor.close();
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                cursor3 = cursor2;
                if (cursor3 != null) {
                    cursor3.close();
                }
                throw th;
            }
        } catch (SQLiteException e11) {
            e = e11;
            cursor = null;
        } catch (Throwable th2) {
            th = th2;
            if (cursor3 != null) {
            }
            throw th;
        }
    }

    public final List<zzkn> zzl(String str) {
        Preconditions.checkNotEmpty(str);
        zzg();
        zzZ();
        ArrayList arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            try {
                SQLiteDatabase zze2 = zze();
                String[] strArr = {AppMeasurementSdk.ConditionalUserProperty.NAME, "origin", "set_timestamp", "value"};
                this.zzs.zzc();
                cursor = zze2.query("user_attributes", strArr, "app_id=?", new String[]{str}, null, null, "rowid", "1000");
                if (!cursor.moveToFirst()) {
                    cursor.close();
                    return arrayList;
                }
                do {
                    String string = cursor.getString(0);
                    String string2 = cursor.getString(1);
                    if (string2 == null) {
                        string2 = "";
                    }
                    String str2 = string2;
                    long j10 = cursor.getLong(2);
                    Object zzC = zzC(cursor, 3);
                    if (zzC == null) {
                        this.zzs.zzau().zzb().zzb("Read invalid user property value, ignoring it. appId", zzem.zzl(str));
                    } else {
                        arrayList.add(new zzkn(str, str2, string, j10, zzC));
                    }
                } while (cursor.moveToNext());
                cursor.close();
                return arrayList;
            } catch (SQLiteException e10) {
                this.zzs.zzau().zzb().zzc("Error querying user properties. appId", zzem.zzl(str), e10);
                List<zzkn> emptyList = Collections.emptyList();
                if (cursor != null) {
                    cursor.close();
                }
                return emptyList;
            }
        } catch (Throwable th) {
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00b3, code lost:
    
        r3 = r19.zzs.zzau().zzb();
        r19.zzs.zzc();
        r3.zzb("Read more than the max allowed user properties, ignoring excess", 1000);
     */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0140  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List<zzkn> zzm(String str, String str2, String str3) {
        Cursor cursor;
        String str4;
        ArrayList arrayList;
        Cursor query;
        Preconditions.checkNotEmpty(str);
        zzg();
        zzZ();
        ArrayList arrayList2 = new ArrayList();
        try {
            try {
                arrayList = new ArrayList(3);
            } catch (SQLiteException e10) {
                e = e10;
            }
            try {
                arrayList.add(str);
                StringBuilder sb2 = new StringBuilder("app_id=?");
                if (TextUtils.isEmpty(str2)) {
                    str4 = str2;
                } else {
                    str4 = str2;
                    try {
                        arrayList.add(str4);
                        sb2.append(" and origin=?");
                    } catch (SQLiteException e11) {
                        e = e11;
                        cursor = null;
                        try {
                            this.zzs.zzau().zzb().zzd("(2)Error querying user properties", zzem.zzl(str), str4, e);
                            List<zzkn> emptyList = Collections.emptyList();
                            if (cursor != null) {
                                cursor.close();
                            }
                            return emptyList;
                        } catch (Throwable th) {
                            th = th;
                            if (cursor != null) {
                                cursor.close();
                            }
                            throw th;
                        }
                    }
                }
                if (!TextUtils.isEmpty(str3)) {
                    arrayList.add(String.valueOf(str3).concat("*"));
                    sb2.append(" and name glob ?");
                }
                String[] strArr = (String[]) arrayList.toArray(new String[arrayList.size()]);
                SQLiteDatabase zze2 = zze();
                String[] strArr2 = {AppMeasurementSdk.ConditionalUserProperty.NAME, "set_timestamp", "value", "origin"};
                String sb3 = sb2.toString();
                this.zzs.zzc();
                query = zze2.query("user_attributes", strArr2, sb3, strArr, null, null, "rowid", "1001");
            } catch (SQLiteException e12) {
                e = e12;
                str4 = str2;
                cursor = null;
                this.zzs.zzau().zzb().zzd("(2)Error querying user properties", zzem.zzl(str), str4, e);
                List<zzkn> emptyList2 = Collections.emptyList();
                if (cursor != null) {
                }
                return emptyList2;
            }
        } catch (Throwable th2) {
            th = th2;
            cursor = null;
        }
        try {
            if (!query.moveToFirst()) {
                query.close();
                return arrayList2;
            }
            while (true) {
                int size = arrayList2.size();
                this.zzs.zzc();
                if (size < 1000) {
                    String string = query.getString(0);
                    long j10 = query.getLong(1);
                    Object zzC = zzC(query, 2);
                    str4 = query.getString(3);
                    if (zzC == null) {
                        this.zzs.zzau().zzb().zzd("(2)Read invalid user property value, ignoring it", zzem.zzl(str), str4, str3);
                    } else {
                        arrayList2.add(new zzkn(str, str4, string, j10, zzC));
                    }
                    if (!query.moveToNext()) {
                        break;
                    }
                } else {
                    break;
                }
            }
            query.close();
            return arrayList2;
        } catch (SQLiteException e13) {
            e = e13;
            cursor = query;
            this.zzs.zzau().zzb().zzd("(2)Error querying user properties", zzem.zzl(str), str4, e);
            List<zzkn> emptyList22 = Collections.emptyList();
            if (cursor != null) {
            }
            return emptyList22;
        } catch (Throwable th3) {
            th = th3;
            cursor = query;
            if (cursor != null) {
            }
            throw th;
        }
    }

    public final boolean zzn(zzaa zzaaVar) {
        Preconditions.checkNotNull(zzaaVar);
        zzg();
        zzZ();
        String str = zzaaVar.zza;
        Preconditions.checkNotNull(str);
        if (zzk(str, zzaaVar.zzc.zzb) == null) {
            long zzab = zzab("SELECT COUNT(1) FROM conditional_properties WHERE app_id=?", new String[]{str});
            this.zzs.zzc();
            if (zzab >= 1000) {
                return false;
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("origin", zzaaVar.zzb);
        contentValues.put(AppMeasurementSdk.ConditionalUserProperty.NAME, zzaaVar.zzc.zzb);
        zzX(contentValues, "value", Preconditions.checkNotNull(zzaaVar.zzc.zza()));
        contentValues.put(AppMeasurementSdk.ConditionalUserProperty.ACTIVE, Boolean.valueOf(zzaaVar.zze));
        contentValues.put(AppMeasurementSdk.ConditionalUserProperty.TRIGGER_EVENT_NAME, zzaaVar.zzf);
        contentValues.put(AppMeasurementSdk.ConditionalUserProperty.TRIGGER_TIMEOUT, Long.valueOf(zzaaVar.zzh));
        contentValues.put("timed_out_event", this.zzs.zzl().zzX(zzaaVar.zzg));
        contentValues.put(AppMeasurementSdk.ConditionalUserProperty.CREATION_TIMESTAMP, Long.valueOf(zzaaVar.zzd));
        contentValues.put("triggered_event", this.zzs.zzl().zzX(zzaaVar.zzi));
        contentValues.put(AppMeasurementSdk.ConditionalUserProperty.TRIGGERED_TIMESTAMP, Long.valueOf(zzaaVar.zzc.zzc));
        contentValues.put(AppMeasurementSdk.ConditionalUserProperty.TIME_TO_LIVE, Long.valueOf(zzaaVar.zzj));
        contentValues.put("expired_event", this.zzs.zzl().zzX(zzaaVar.zzk));
        try {
            if (zze().insertWithOnConflict("conditional_properties", null, contentValues, 5) != -1) {
                return true;
            }
            this.zzs.zzau().zzb().zzb("Failed to insert/update conditional user property (got -1)", zzem.zzl(str));
            return true;
        } catch (SQLiteException e10) {
            this.zzs.zzau().zzb().zzc("Error storing conditional user property", zzem.zzl(str), e10);
            return true;
        }
    }

    /* JADX WARN: Not initialized variable reg: 10, insn: 0x0128: MOVE (r9 I:??[OBJECT, ARRAY]) = (r10 I:??[OBJECT, ARRAY]), block:B:27:0x0128 */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0153  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final zzaa zzo(String str, String str2) {
        Cursor cursor;
        Cursor cursor2;
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        zzg();
        zzZ();
        Cursor cursor3 = null;
        try {
            try {
                cursor = zze().query("conditional_properties", new String[]{"origin", "value", AppMeasurementSdk.ConditionalUserProperty.ACTIVE, AppMeasurementSdk.ConditionalUserProperty.TRIGGER_EVENT_NAME, AppMeasurementSdk.ConditionalUserProperty.TRIGGER_TIMEOUT, "timed_out_event", AppMeasurementSdk.ConditionalUserProperty.CREATION_TIMESTAMP, "triggered_event", AppMeasurementSdk.ConditionalUserProperty.TRIGGERED_TIMESTAMP, AppMeasurementSdk.ConditionalUserProperty.TIME_TO_LIVE, "expired_event"}, "app_id=? and name=?", new String[]{str, str2}, null, null, null);
                try {
                    if (!cursor.moveToFirst()) {
                        cursor.close();
                        return null;
                    }
                    String string = cursor.getString(0);
                    Object zzC = zzC(cursor, 1);
                    boolean z10 = cursor.getInt(2) != 0;
                    String string2 = cursor.getString(3);
                    long j10 = cursor.getLong(4);
                    zzkk zzm = this.zzf.zzm();
                    byte[] blob = cursor.getBlob(5);
                    Parcelable.Creator<zzas> creator = zzas.CREATOR;
                    zzaa zzaaVar = new zzaa(str, string, new zzkl(str2, cursor.getLong(8), zzC, string), cursor.getLong(6), z10, string2, (zzas) zzm.zzk(blob, creator), j10, (zzas) this.zzf.zzm().zzk(cursor.getBlob(7), creator), cursor.getLong(9), (zzas) this.zzf.zzm().zzk(cursor.getBlob(10), creator));
                    if (cursor.moveToNext()) {
                        this.zzs.zzau().zzb().zzc("Got multiple records for conditional property, expected one", zzem.zzl(str), this.zzs.zzm().zze(str2));
                    }
                    cursor.close();
                    return zzaaVar;
                } catch (SQLiteException e10) {
                    e = e10;
                    this.zzs.zzau().zzb().zzd("Error querying conditional property", zzem.zzl(str), this.zzs.zzm().zze(str2), e);
                    if (cursor != null) {
                        cursor.close();
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                cursor3 = cursor2;
                if (cursor3 != null) {
                    cursor3.close();
                }
                throw th;
            }
        } catch (SQLiteException e11) {
            e = e11;
            cursor = null;
        } catch (Throwable th2) {
            th = th2;
            if (cursor3 != null) {
            }
            throw th;
        }
    }

    public final int zzp(String str, String str2) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        zzg();
        zzZ();
        try {
            return zze().delete("conditional_properties", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e10) {
            this.zzs.zzau().zzb().zzd("Error deleting conditional property", zzem.zzl(str), this.zzs.zzm().zze(str2), e10);
            return 0;
        }
    }

    public final List<zzaa> zzq(String str, String str2, String str3) {
        Preconditions.checkNotEmpty(str);
        zzg();
        zzZ();
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(str);
        StringBuilder sb2 = new StringBuilder("app_id=?");
        if (!TextUtils.isEmpty(str2)) {
            arrayList.add(str2);
            sb2.append(" and origin=?");
        }
        if (!TextUtils.isEmpty(str3)) {
            arrayList.add(String.valueOf(str3).concat("*"));
            sb2.append(" and name glob ?");
        }
        return zzr(sb2.toString(), (String[]) arrayList.toArray(new String[arrayList.size()]));
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x008f, code lost:
    
        r3 = r41.zzs.zzau().zzb();
        r41.zzs.zzc();
        r3.zzb("Read more than the max allowed conditional properties, ignoring extra", 1000);
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0191  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List<zzaa> zzr(String str, String[] strArr) {
        Cursor cursor;
        int i10;
        Cursor query;
        zzg();
        zzZ();
        ArrayList arrayList = new ArrayList();
        try {
            SQLiteDatabase zze2 = zze();
            String[] strArr2 = {"app_id", "origin", AppMeasurementSdk.ConditionalUserProperty.NAME, "value", AppMeasurementSdk.ConditionalUserProperty.ACTIVE, AppMeasurementSdk.ConditionalUserProperty.TRIGGER_EVENT_NAME, AppMeasurementSdk.ConditionalUserProperty.TRIGGER_TIMEOUT, "timed_out_event", AppMeasurementSdk.ConditionalUserProperty.CREATION_TIMESTAMP, "triggered_event", AppMeasurementSdk.ConditionalUserProperty.TRIGGERED_TIMESTAMP, AppMeasurementSdk.ConditionalUserProperty.TIME_TO_LIVE, "expired_event"};
            this.zzs.zzc();
            i10 = 4;
            query = zze2.query("conditional_properties", strArr2, str, strArr, null, null, "rowid", "1001");
        } catch (SQLiteException e10) {
            e = e10;
            cursor = null;
        } catch (Throwable th) {
            th = th;
            cursor = null;
        }
        try {
            if (!query.moveToFirst()) {
                query.close();
                return arrayList;
            }
            while (true) {
                int size = arrayList.size();
                this.zzs.zzc();
                if (size >= 1000) {
                    break;
                }
                String string = query.getString(0);
                String string2 = query.getString(1);
                String string3 = query.getString(2);
                Object zzC = zzC(query, 3);
                boolean z10 = query.getInt(i10) != 0;
                String string4 = query.getString(5);
                long j10 = query.getLong(6);
                zzkk zzm = this.zzf.zzm();
                byte[] blob = query.getBlob(7);
                Parcelable.Creator<zzas> creator = zzas.CREATOR;
                arrayList.add(new zzaa(string, string2, new zzkl(string3, query.getLong(10), zzC, string2), query.getLong(8), z10, string4, (zzas) zzm.zzk(blob, creator), j10, (zzas) this.zzf.zzm().zzk(query.getBlob(9), creator), query.getLong(11), (zzas) this.zzf.zzm().zzk(query.getBlob(12), creator)));
                if (!query.moveToNext()) {
                    break;
                }
                i10 = 4;
            }
            query.close();
            return arrayList;
        } catch (SQLiteException e11) {
            e = e11;
            cursor = query;
            try {
                this.zzs.zzau().zzb().zzb("Error querying conditional user property value", e);
                List<zzaa> emptyList = Collections.emptyList();
                if (cursor != null) {
                    cursor.close();
                }
                return emptyList;
            } catch (Throwable th2) {
                th = th2;
                if (cursor != null) {
                    cursor.close();
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            cursor = query;
            if (cursor != null) {
            }
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0288  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final zzg zzs(String str) {
        Cursor cursor;
        Preconditions.checkNotEmpty(str);
        zzg();
        zzZ();
        Cursor cursor2 = null;
        try {
            cursor = zze().query("apps", new String[]{"app_instance_id", "gmp_app_id", "resettable_device_id_hash", "last_bundle_index", "last_bundle_start_timestamp", "last_bundle_end_timestamp", "app_version", "app_store", "gmp_version", "dev_cert_hash", "measurement_enabled", "day", "daily_public_events_count", "daily_events_count", "daily_conversions_count", "config_fetched_time", "failed_config_fetch_time", "app_version_int", "firebase_instance_id", "daily_error_events_count", "daily_realtime_events_count", "health_monitor_sample", "android_id", "adid_reporting_enabled", "admob_app_id", "dynamite_version", "safelisted_events", "ga_app_id"}, "app_id=?", new String[]{str}, null, null, null);
            try {
                try {
                    if (!cursor.moveToFirst()) {
                        cursor.close();
                        return null;
                    }
                    zzg zzgVar = new zzg(this.zzf.zzO(), str);
                    zzgVar.zze(cursor.getString(0));
                    zzgVar.zzg(cursor.getString(1));
                    zzgVar.zzm(cursor.getString(2));
                    zzgVar.zzH(cursor.getLong(3));
                    zzgVar.zzq(cursor.getLong(4));
                    zzgVar.zzs(cursor.getLong(5));
                    zzgVar.zzu(cursor.getString(6));
                    zzgVar.zzy(cursor.getString(7));
                    zzgVar.zzA(cursor.getLong(8));
                    zzgVar.zzC(cursor.getLong(9));
                    zzgVar.zzG(cursor.isNull(10) || cursor.getInt(10) != 0);
                    zzgVar.zzP(cursor.getLong(11));
                    zzgVar.zzR(cursor.getLong(12));
                    zzgVar.zzT(cursor.getLong(13));
                    zzgVar.zzV(cursor.getLong(14));
                    zzgVar.zzK(cursor.getLong(15));
                    zzgVar.zzM(cursor.getLong(16));
                    zzgVar.zzw(cursor.isNull(17) ? -2147483648L : cursor.getInt(17));
                    zzgVar.zzo(cursor.getString(18));
                    zzgVar.zzZ(cursor.getLong(19));
                    zzgVar.zzX(cursor.getLong(20));
                    zzgVar.zzac(cursor.getString(21));
                    if (!this.zzs.zzc().zzn(null, zzea.zzat)) {
                        zzgVar.zzae(cursor.isNull(22) ? 0L : cursor.getLong(22));
                    }
                    zzgVar.zzag(cursor.isNull(23) || cursor.getInt(23) != 0);
                    zzgVar.zzi(cursor.getString(24));
                    zzgVar.zzE(cursor.isNull(25) ? 0L : cursor.getLong(25));
                    if (!cursor.isNull(26)) {
                        zzgVar.zzak(Arrays.asList(cursor.getString(26).split(",", -1)));
                    }
                    zzmg.zzb();
                    if (this.zzs.zzc().zzn(str, zzea.zzag)) {
                        zzgVar.zzk(cursor.getString(27));
                    }
                    zzgVar.zzb();
                    if (cursor.moveToNext()) {
                        this.zzs.zzau().zzb().zzb("Got multiple records for app, expected one. appId", zzem.zzl(str));
                    }
                    cursor.close();
                    return zzgVar;
                } catch (SQLiteException e10) {
                    e = e10;
                    this.zzs.zzau().zzb().zzc("Error querying app. appId", zzem.zzl(str), e);
                    if (cursor != null) {
                        cursor.close();
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                cursor2 = cursor;
                if (cursor2 != null) {
                    cursor2.close();
                }
                throw th;
            }
        } catch (SQLiteException e11) {
            e = e11;
            cursor = null;
        } catch (Throwable th2) {
            th = th2;
            if (cursor2 != null) {
            }
            throw th;
        }
    }

    public final void zzt(zzg zzgVar) {
        Preconditions.checkNotNull(zzgVar);
        zzg();
        zzZ();
        String zzc2 = zzgVar.zzc();
        Preconditions.checkNotNull(zzc2);
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", zzc2);
        contentValues.put("app_instance_id", zzgVar.zzd());
        contentValues.put("gmp_app_id", zzgVar.zzf());
        contentValues.put("resettable_device_id_hash", zzgVar.zzl());
        contentValues.put("last_bundle_index", Long.valueOf(zzgVar.zzI()));
        contentValues.put("last_bundle_start_timestamp", Long.valueOf(zzgVar.zzp()));
        contentValues.put("last_bundle_end_timestamp", Long.valueOf(zzgVar.zzr()));
        contentValues.put("app_version", zzgVar.zzt());
        contentValues.put("app_store", zzgVar.zzx());
        contentValues.put("gmp_version", Long.valueOf(zzgVar.zzz()));
        contentValues.put("dev_cert_hash", Long.valueOf(zzgVar.zzB()));
        contentValues.put("measurement_enabled", Boolean.valueOf(zzgVar.zzF()));
        contentValues.put("day", Long.valueOf(zzgVar.zzO()));
        contentValues.put("daily_public_events_count", Long.valueOf(zzgVar.zzQ()));
        contentValues.put("daily_events_count", Long.valueOf(zzgVar.zzS()));
        contentValues.put("daily_conversions_count", Long.valueOf(zzgVar.zzU()));
        contentValues.put("config_fetched_time", Long.valueOf(zzgVar.zzJ()));
        contentValues.put("failed_config_fetch_time", Long.valueOf(zzgVar.zzL()));
        contentValues.put("app_version_int", Long.valueOf(zzgVar.zzv()));
        contentValues.put("firebase_instance_id", zzgVar.zzn());
        contentValues.put("daily_error_events_count", Long.valueOf(zzgVar.zzY()));
        contentValues.put("daily_realtime_events_count", Long.valueOf(zzgVar.zzW()));
        contentValues.put("health_monitor_sample", zzgVar.zzaa());
        contentValues.put("android_id", Long.valueOf(zzgVar.zzad()));
        contentValues.put("adid_reporting_enabled", Boolean.valueOf(zzgVar.zzaf()));
        contentValues.put("admob_app_id", zzgVar.zzh());
        contentValues.put("dynamite_version", Long.valueOf(zzgVar.zzD()));
        List<String> zzaj = zzgVar.zzaj();
        if (zzaj != null) {
            if (zzaj.size() == 0) {
                this.zzs.zzau().zze().zzb("Safelisted events should not be an empty list. appId", zzc2);
            } else {
                contentValues.put("safelisted_events", TextUtils.join(",", zzaj));
            }
        }
        zzmg.zzb();
        if (this.zzs.zzc().zzn(zzc2, zzea.zzag)) {
            contentValues.put("ga_app_id", zzgVar.zzj());
        }
        try {
            SQLiteDatabase zze2 = zze();
            if (zze2.update("apps", contentValues, "app_id = ?", new String[]{zzc2}) == 0 && zze2.insertWithOnConflict("apps", null, contentValues, 5) == -1) {
                this.zzs.zzau().zzb().zzb("Failed to insert/update app (got -1). appId", zzem.zzl(zzc2));
            }
        } catch (SQLiteException e10) {
            this.zzs.zzau().zzb().zzc("Error storing app. appId", zzem.zzl(zzc2), e10);
        }
    }

    public final zzag zzu(long j10, String str, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14) {
        return zzv(j10, str, 1L, false, false, z12, false, z14);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0141  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final zzag zzv(long j10, String str, long j11, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14) {
        Cursor cursor;
        SQLiteDatabase zze2;
        Cursor query;
        Preconditions.checkNotEmpty(str);
        zzg();
        zzZ();
        String[] strArr = {str};
        zzag zzagVar = new zzag();
        try {
            zze2 = zze();
            query = zze2.query("apps", new String[]{"day", "daily_events_count", "daily_public_events_count", "daily_conversions_count", "daily_error_events_count", "daily_realtime_events_count"}, "app_id=?", new String[]{str}, null, null, null);
        } catch (SQLiteException e10) {
            e = e10;
            cursor = null;
        } catch (Throwable th) {
            th = th;
            cursor = null;
        }
        try {
            if (!query.moveToFirst()) {
                this.zzs.zzau().zze().zzb("Not updating daily counts, app is not known. appId", zzem.zzl(str));
                query.close();
                return zzagVar;
            }
            if (query.getLong(0) == j10) {
                zzagVar.zzb = query.getLong(1);
                zzagVar.zza = query.getLong(2);
                zzagVar.zzc = query.getLong(3);
                zzagVar.zzd = query.getLong(4);
                zzagVar.zze = query.getLong(5);
            }
            if (z10) {
                zzagVar.zzb += j11;
            }
            if (z11) {
                zzagVar.zza += j11;
            }
            if (z12) {
                zzagVar.zzc += j11;
            }
            if (z13) {
                zzagVar.zzd += j11;
            }
            if (z14) {
                zzagVar.zze += j11;
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("day", Long.valueOf(j10));
            contentValues.put("daily_public_events_count", Long.valueOf(zzagVar.zza));
            contentValues.put("daily_events_count", Long.valueOf(zzagVar.zzb));
            contentValues.put("daily_conversions_count", Long.valueOf(zzagVar.zzc));
            contentValues.put("daily_error_events_count", Long.valueOf(zzagVar.zzd));
            contentValues.put("daily_realtime_events_count", Long.valueOf(zzagVar.zze));
            zze2.update("apps", contentValues, "app_id=?", strArr);
            query.close();
            return zzagVar;
        } catch (SQLiteException e11) {
            e = e11;
            cursor = query;
            try {
                this.zzs.zzau().zzb().zzc("Error updating daily counts. appId", zzem.zzl(str), e);
                if (cursor != null) {
                    cursor.close();
                }
                return zzagVar;
            } catch (Throwable th2) {
                th = th2;
                if (cursor != null) {
                    cursor.close();
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            cursor = query;
            if (cursor != null) {
            }
            throw th;
        }
    }

    public final void zzw(String str, byte[] bArr, String str2) {
        Preconditions.checkNotEmpty(str);
        zzg();
        zzZ();
        ContentValues contentValues = new ContentValues();
        contentValues.put("remote_config", bArr);
        contentValues.put("config_last_modified_time", str2);
        try {
            if (zze().update("apps", contentValues, "app_id = ?", new String[]{str}) == 0) {
                this.zzs.zzau().zzb().zzb("Failed to update remote config (got 0). appId", zzem.zzl(str));
            }
        } catch (SQLiteException e10) {
            this.zzs.zzau().zzb().zzc("Error storing remote config. appId", zzem.zzl(str), e10);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0047, code lost:
    
        if (r2 > (com.google.android.gms.measurement.internal.zzae.zzA() + r0)) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean zzx(com.google.android.gms.internal.measurement.zzdk zzdkVar, boolean z10) {
        zzek zzb2;
        Object zzl;
        String str;
        zzg();
        zzZ();
        Preconditions.checkNotNull(zzdkVar);
        Preconditions.checkNotEmpty(zzdkVar.zzA());
        Preconditions.checkState(zzdkVar.zzn());
        zzA();
        long currentTimeMillis = this.zzs.zzay().currentTimeMillis();
        long zzo = zzdkVar.zzo();
        this.zzs.zzc();
        if (zzo >= currentTimeMillis - zzae.zzA()) {
            long zzo2 = zzdkVar.zzo();
            this.zzs.zzc();
        }
        this.zzs.zzau().zze().zzd("Storing bundle outside of the max uploading time span. appId, now, timestamp", zzem.zzl(zzdkVar.zzA()), Long.valueOf(currentTimeMillis), Long.valueOf(zzdkVar.zzo()));
        try {
            byte[] zzs = this.zzf.zzm().zzs(zzdkVar.zzbp());
            this.zzs.zzau().zzk().zzb("Saving bundle, size", Integer.valueOf(zzs.length));
            ContentValues contentValues = new ContentValues();
            contentValues.put("app_id", zzdkVar.zzA());
            contentValues.put("bundle_end_timestamp", Long.valueOf(zzdkVar.zzo()));
            contentValues.put("data", zzs);
            contentValues.put("has_realtime", Integer.valueOf(z10 ? 1 : 0));
            if (zzdkVar.zzab()) {
                contentValues.put("retry_count", Integer.valueOf(zzdkVar.zzac()));
            }
            try {
                if (zze().insert("queue", null, contentValues) != -1) {
                    return true;
                }
                this.zzs.zzau().zzb().zzb("Failed to insert bundle (got -1). appId", zzem.zzl(zzdkVar.zzA()));
                return false;
            } catch (SQLiteException e10) {
                e = e10;
                zzb2 = this.zzs.zzau().zzb();
                zzl = zzem.zzl(zzdkVar.zzA());
                str = "Error storing bundle. appId";
                zzb2.zzc(str, zzl, e);
                return false;
            }
        } catch (IOException e11) {
            e = e11;
            zzb2 = this.zzs.zzau().zzb();
            zzl = zzem.zzl(zzdkVar.zzA());
            str = "Data loss. Failed to serialize bundle. appId";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0042  */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String zzy() {
        SQLiteException e10;
        Cursor cursor;
        SQLiteDatabase zze2 = zze();
        ?? r12 = 0;
        try {
            try {
                cursor = zze2.rawQuery("select app_id from queue order by has_realtime desc, rowid asc limit 1;", null);
                try {
                    if (!cursor.moveToFirst()) {
                        cursor.close();
                        return null;
                    }
                    String string = cursor.getString(0);
                    cursor.close();
                    return string;
                } catch (SQLiteException e11) {
                    e10 = e11;
                    this.zzs.zzau().zzb().zzb("Database error getting next bundle app id", e10);
                    if (cursor != null) {
                        cursor.close();
                    }
                    return null;
                }
            } catch (Throwable th) {
                r12 = zze2;
                th = th;
                if (r12 != 0) {
                    r12.close();
                }
                throw th;
            }
        } catch (SQLiteException e12) {
            e10 = e12;
            cursor = null;
        } catch (Throwable th2) {
            th = th2;
            if (r12 != 0) {
            }
            throw th;
        }
    }

    public final boolean zzz() {
        return zzab("select count(1) > 0 from queue where has_realtime = 1", null) != 0;
    }
}
