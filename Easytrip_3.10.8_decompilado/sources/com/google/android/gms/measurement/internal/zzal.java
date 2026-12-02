package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Pair;
import androidx.collection.ArrayMap;
import com.freshchat.consumer.sdk.beans.config.DefaultUserEventsConfig;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzfo;
import com.google.android.gms.internal.measurement.zzfy;
import com.google.android.gms.internal.measurement.zzjt;
import com.google.android.gms.internal.measurement.zzov;
import com.google.android.gms.internal.measurement.zzpn;
import com.google.android.gms.internal.measurement.zzpu;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.android.gms.measurement.internal.zzje;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.location.lite.common.log.logwrite.LogWriteConstants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.time.DurationKt;
import lib.android.paypal.com.magnessdk.filesystem.b;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement@@22.1.2 */
/* loaded from: classes2.dex */
public final class zzal extends zznr {
    private static final String[] zza = {"last_bundled_timestamp", "ALTER TABLE events ADD COLUMN last_bundled_timestamp INTEGER;", "last_bundled_day", "ALTER TABLE events ADD COLUMN last_bundled_day INTEGER;", "last_sampled_complex_event_id", "ALTER TABLE events ADD COLUMN last_sampled_complex_event_id INTEGER;", "last_sampling_rate", "ALTER TABLE events ADD COLUMN last_sampling_rate INTEGER;", "last_exempt_from_sampling", "ALTER TABLE events ADD COLUMN last_exempt_from_sampling INTEGER;", "current_session_count", "ALTER TABLE events ADD COLUMN current_session_count INTEGER;"};
    private static final String[] zzb = {"origin", "ALTER TABLE user_attributes ADD COLUMN origin TEXT;"};
    private static final String[] zzc = {"app_version", "ALTER TABLE apps ADD COLUMN app_version TEXT;", "app_store", "ALTER TABLE apps ADD COLUMN app_store TEXT;", "gmp_version", "ALTER TABLE apps ADD COLUMN gmp_version INTEGER;", "dev_cert_hash", "ALTER TABLE apps ADD COLUMN dev_cert_hash INTEGER;", "measurement_enabled", "ALTER TABLE apps ADD COLUMN measurement_enabled INTEGER;", "last_bundle_start_timestamp", "ALTER TABLE apps ADD COLUMN last_bundle_start_timestamp INTEGER;", "day", "ALTER TABLE apps ADD COLUMN day INTEGER;", "daily_public_events_count", "ALTER TABLE apps ADD COLUMN daily_public_events_count INTEGER;", "daily_events_count", "ALTER TABLE apps ADD COLUMN daily_events_count INTEGER;", "daily_conversions_count", "ALTER TABLE apps ADD COLUMN daily_conversions_count INTEGER;", "remote_config", "ALTER TABLE apps ADD COLUMN remote_config BLOB;", "config_fetched_time", "ALTER TABLE apps ADD COLUMN config_fetched_time INTEGER;", "failed_config_fetch_time", "ALTER TABLE apps ADD COLUMN failed_config_fetch_time INTEGER;", "app_version_int", "ALTER TABLE apps ADD COLUMN app_version_int INTEGER;", "firebase_instance_id", "ALTER TABLE apps ADD COLUMN firebase_instance_id TEXT;", "daily_error_events_count", "ALTER TABLE apps ADD COLUMN daily_error_events_count INTEGER;", "daily_realtime_events_count", "ALTER TABLE apps ADD COLUMN daily_realtime_events_count INTEGER;", "health_monitor_sample", "ALTER TABLE apps ADD COLUMN health_monitor_sample TEXT;", b.f, "ALTER TABLE apps ADD COLUMN android_id INTEGER;", "adid_reporting_enabled", "ALTER TABLE apps ADD COLUMN adid_reporting_enabled INTEGER;", "ssaid_reporting_enabled", "ALTER TABLE apps ADD COLUMN ssaid_reporting_enabled INTEGER;", "admob_app_id", "ALTER TABLE apps ADD COLUMN admob_app_id TEXT;", "linked_admob_app_id", "ALTER TABLE apps ADD COLUMN linked_admob_app_id TEXT;", "dynamite_version", "ALTER TABLE apps ADD COLUMN dynamite_version INTEGER;", "safelisted_events", "ALTER TABLE apps ADD COLUMN safelisted_events TEXT;", "ga_app_id", "ALTER TABLE apps ADD COLUMN ga_app_id TEXT;", "config_last_modified_time", "ALTER TABLE apps ADD COLUMN config_last_modified_time TEXT;", "e_tag", "ALTER TABLE apps ADD COLUMN e_tag TEXT;", "session_stitching_token", "ALTER TABLE apps ADD COLUMN session_stitching_token TEXT;", "sgtm_upload_enabled", "ALTER TABLE apps ADD COLUMN sgtm_upload_enabled INTEGER;", "target_os_version", "ALTER TABLE apps ADD COLUMN target_os_version INTEGER;", "session_stitching_token_hash", "ALTER TABLE apps ADD COLUMN session_stitching_token_hash INTEGER;", "ad_services_version", "ALTER TABLE apps ADD COLUMN ad_services_version INTEGER;", "unmatched_first_open_without_ad_id", "ALTER TABLE apps ADD COLUMN unmatched_first_open_without_ad_id INTEGER;", "npa_metadata_value", "ALTER TABLE apps ADD COLUMN npa_metadata_value INTEGER;", "attribution_eligibility_status", "ALTER TABLE apps ADD COLUMN attribution_eligibility_status INTEGER;", "sgtm_preview_key", "ALTER TABLE apps ADD COLUMN sgtm_preview_key TEXT;", "dma_consent_state", "ALTER TABLE apps ADD COLUMN dma_consent_state INTEGER;", "daily_realtime_dcu_count", "ALTER TABLE apps ADD COLUMN daily_realtime_dcu_count INTEGER;", "bundle_delivery_index", "ALTER TABLE apps ADD COLUMN bundle_delivery_index INTEGER;", "serialized_npa_metadata", "ALTER TABLE apps ADD COLUMN serialized_npa_metadata TEXT;", "unmatched_pfo", "ALTER TABLE apps ADD COLUMN unmatched_pfo INTEGER;", "unmatched_uwa", "ALTER TABLE apps ADD COLUMN unmatched_uwa INTEGER;", "ad_campaign_info", "ALTER TABLE apps ADD COLUMN ad_campaign_info BLOB;", "daily_registered_triggers_count", "ALTER TABLE apps ADD COLUMN daily_registered_triggers_count INTEGER;"};
    private static final String[] zzd = {"realtime", "ALTER TABLE raw_events ADD COLUMN realtime INTEGER;"};
    private static final String[] zze = {"has_realtime", "ALTER TABLE queue ADD COLUMN has_realtime INTEGER;", "retry_count", "ALTER TABLE queue ADD COLUMN retry_count INTEGER;"};
    private static final String[] zzf = {"session_scoped", "ALTER TABLE event_filters ADD COLUMN session_scoped BOOLEAN;"};
    private static final String[] zzh = {"session_scoped", "ALTER TABLE property_filters ADD COLUMN session_scoped BOOLEAN;"};
    private static final String[] zzi = {"previous_install_count", "ALTER TABLE app2 ADD COLUMN previous_install_count INTEGER;"};
    private static final String[] zzj = {"consent_source", "ALTER TABLE consent_settings ADD COLUMN consent_source INTEGER;", "dma_consent_settings", "ALTER TABLE consent_settings ADD COLUMN dma_consent_settings TEXT;", "storage_consent_at_bundling", "ALTER TABLE consent_settings ADD COLUMN storage_consent_at_bundling TEXT;"};
    private static final String[] zzk = {"idempotent", "CREATE INDEX IF NOT EXISTS trigger_uris_index ON trigger_uris (app_id);"};
    private final zzat zzl;
    private final zznl zzm;

    public final int zza(String str, String str2) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        zzt();
        zzal();
        try {
            return e_().delete("conditional_properties", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e) {
            zzj().zzg().zza("Error deleting conditional property", zzgo.zza(str), zzi().zzc(str2), e);
            return 0;
        }
    }

    @Override // com.google.android.gms.measurement.internal.zznr
    protected final boolean zzc() {
        return false;
    }

    public final long zza(String str) {
        Preconditions.checkNotEmpty(str);
        zzt();
        zzal();
        try {
            return e_().delete("raw_events", "rowid in (select rowid from raw_events where app_id=? order by rowid desc limit -1 offset ?)", new String[]{str, String.valueOf(Math.max(0, Math.min(DurationKt.NANOS_IN_MILLIS, zze().zzb(str, zzbh.zzp))))});
        } catch (SQLiteException e) {
            zzj().zzg().zza("Error deleting over the limit events. appId", zzgo.zza(str), e);
            return 0L;
        }
    }

    public final long b_() {
        Cursor cursor = null;
        try {
            try {
                cursor = e_().rawQuery("select rowid from raw_events order by rowid desc limit 1;", null);
                if (!cursor.moveToFirst()) {
                    if (cursor != null) {
                        cursor.close();
                    }
                    return -1L;
                }
                long j = cursor.getLong(0);
                if (cursor != null) {
                    cursor.close();
                }
                return j;
            } catch (SQLiteException e) {
                zzj().zzg().zza("Error querying raw events", e);
                if (cursor != null) {
                    cursor.close();
                }
                return -1L;
            }
        } catch (Throwable th) {
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
    }

    public final long zza(zzfy.zzk zzkVar) throws IOException {
        zzt();
        zzal();
        Preconditions.checkNotNull(zzkVar);
        Preconditions.checkNotEmpty(zzkVar.zzz());
        byte[] zzca = zzkVar.zzca();
        long zza2 = g_().zza(zzca);
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", zzkVar.zzz());
        contentValues.put("metadata_fingerprint", Long.valueOf(zza2));
        contentValues.put("metadata", zzca);
        try {
            e_().insertWithOnConflict("raw_events_metadata", null, contentValues, 4);
            return zza2;
        } catch (SQLiteException e) {
            zzj().zzg().zza("Error storing raw event metadata. appId", zzgo.zza(zzkVar.zzz()), e);
            throw e;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final long zzb(String str, String str2) {
        long zza2;
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        zzt();
        zzal();
        SQLiteDatabase e_ = e_();
        e_.beginTransaction();
        long j = 0;
        try {
            try {
                zza2 = zza("select " + str2 + " from app2 where app_id=?", new String[]{str}, -1L);
                if (zza2 == -1) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("app_id", str);
                    contentValues.put("first_open_count", (Integer) 0);
                    contentValues.put("previous_install_count", (Integer) 0);
                    if (e_.insertWithOnConflict("app2", null, contentValues, 5) == -1) {
                        zzj().zzg().zza("Failed to insert column (got -1). appId", zzgo.zza(str), str2);
                        return -1L;
                    }
                    zza2 = 0;
                }
            } catch (SQLiteException e) {
                e = e;
            }
            try {
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("app_id", str);
                contentValues2.put(str2, Long.valueOf(1 + zza2));
                if (e_.update("app2", contentValues2, "app_id = ?", new String[]{str}) == 0) {
                    zzj().zzg().zza("Failed to update column (got 0). appId", zzgo.zza(str), str2);
                    return -1L;
                }
                e_.setTransactionSuccessful();
                return zza2;
            } catch (SQLiteException e2) {
                long j2 = zza2;
                e = e2;
                j = j2;
                zzj().zzg().zza("Error inserting column. appId", zzgo.zza(str), str2, e);
                e_.endTransaction();
                return j;
            }
        } finally {
            e_.endTransaction();
        }
    }

    public final long zzb(String str) {
        Preconditions.checkNotEmpty(str);
        zzt();
        zzal();
        return zza("select first_open_count from app2 where app_id=?", new String[]{str}, -1L);
    }

    public final long c_() {
        return zza("select max(bundle_end_timestamp) from queue", (String[]) null, 0L);
    }

    public final long d_() {
        return zza("select max(timestamp) from raw_events", (String[]) null, 0L);
    }

    public final long zzc(String str) {
        Preconditions.checkNotEmpty(str);
        return zza("select count(1) from events where app_id=? and name not like '!_%' escape '!'", new String[]{str}, 0L);
    }

    private final long zzb(String str, String[] strArr) {
        Cursor cursor = null;
        try {
            try {
                Cursor rawQuery = e_().rawQuery(str, strArr);
                if (rawQuery.moveToFirst()) {
                    long j = rawQuery.getLong(0);
                    if (rawQuery != null) {
                        rawQuery.close();
                    }
                    return j;
                }
                throw new SQLiteException("Database returned empty set");
            } catch (SQLiteException e) {
                zzj().zzg().zza("Database error", str, e);
                throw e;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    private final long zza(String str, String[] strArr, long j) {
        Cursor cursor = null;
        try {
            try {
                cursor = e_().rawQuery(str, strArr);
                if (cursor.moveToFirst()) {
                    return cursor.getLong(0);
                }
                if (cursor != null) {
                    cursor.close();
                }
                return j;
            } catch (SQLiteException e) {
                zzj().zzg().zza("Database error", str, e);
                throw e;
            }
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final SQLiteDatabase e_() {
        zzt();
        try {
            return this.zzl.getWritableDatabase();
        } catch (SQLiteException e) {
            zzj().zzu().zza("Error opening database", e);
            throw e;
        }
    }

    /* JADX WARN: Not initialized variable reg: 1, insn: 0x0088: MOVE (r0 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]), block:B:33:0x0088 */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Bundle zzd(String str) {
        Cursor cursor;
        Cursor cursor2;
        zzt();
        zzal();
        Cursor cursor3 = null;
        try {
            try {
                cursor = e_().rawQuery("select parameters from default_event_params where app_id=?", new String[]{str});
                try {
                    if (!cursor.moveToFirst()) {
                        zzj().zzp().zza("Default event parameters not found");
                        if (cursor != null) {
                            cursor.close();
                        }
                        return null;
                    }
                    try {
                        zzfy.zzf zzfVar = (zzfy.zzf) ((com.google.android.gms.internal.measurement.zzjt) ((zzfy.zzf.zza) zzoo.zza(zzfy.zzf.zze(), cursor.getBlob(0))).zzai());
                        g_();
                        Bundle zza2 = zzoo.zza(zzfVar.zzh());
                        if (cursor != null) {
                            cursor.close();
                        }
                        return zza2;
                    } catch (IOException e) {
                        zzj().zzg().zza("Failed to retrieve default event parameters. appId", zzgo.zza(str), e);
                        if (cursor != null) {
                            cursor.close();
                        }
                        return null;
                    }
                } catch (SQLiteException e2) {
                    e = e2;
                    zzj().zzg().zza("Error selecting default event parameters", e);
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
        } catch (SQLiteException e3) {
            e = e3;
            cursor = null;
        } catch (Throwable th2) {
            th = th2;
            if (cursor3 != null) {
            }
            throw th;
        }
    }

    /* JADX WARN: Not initialized variable reg: 1, insn: 0x008e: MOVE (r0 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]), block:B:33:0x008e */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Pair<zzfy.zzf, Long> zza(String str, Long l) {
        Cursor cursor;
        Cursor cursor2;
        zzt();
        zzal();
        Cursor cursor3 = null;
        try {
            try {
                cursor = e_().rawQuery("select main_event, children_to_process from main_event_params where app_id=? and event_id=?", new String[]{str, String.valueOf(l)});
                try {
                    if (!cursor.moveToFirst()) {
                        zzj().zzp().zza("Main event not found");
                        if (cursor != null) {
                            cursor.close();
                        }
                        return null;
                    }
                    try {
                        Pair<zzfy.zzf, Long> create = Pair.create((zzfy.zzf) ((com.google.android.gms.internal.measurement.zzjt) ((zzfy.zzf.zza) zzoo.zza(zzfy.zzf.zze(), cursor.getBlob(0))).zzai()), Long.valueOf(cursor.getLong(1)));
                        if (cursor != null) {
                            cursor.close();
                        }
                        return create;
                    } catch (IOException e) {
                        zzj().zzg().zza("Failed to merge main event. appId, eventId", zzgo.zza(str), l, e);
                        if (cursor != null) {
                            cursor.close();
                        }
                        return null;
                    }
                } catch (SQLiteException e2) {
                    e = e2;
                    zzj().zzg().zza("Error selecting main event", e);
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
        } catch (SQLiteException e3) {
            e = e3;
            cursor = null;
        } catch (Throwable th2) {
            th = th2;
            if (cursor3 != null) {
            }
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x02e8 A[Catch: SQLiteException -> 0x0362, all -> 0x037f, TryCatch #2 {SQLiteException -> 0x0362, blocks: (B:5:0x007d, B:11:0x0089, B:13:0x009b, B:15:0x00a7, B:17:0x00bc, B:19:0x00ca, B:21:0x00d6, B:23:0x00ec, B:25:0x012e, B:29:0x0138, B:32:0x0182, B:34:0x01b1, B:38:0x01bb, B:41:0x01d6, B:43:0x01e1, B:44:0x01f3, B:46:0x01f9, B:48:0x0205, B:50:0x021c, B:52:0x0222, B:54:0x022e, B:56:0x0237, B:58:0x023f, B:61:0x0248, B:63:0x0260, B:65:0x0269, B:67:0x0281, B:69:0x028d, B:70:0x029f, B:72:0x02a7, B:75:0x02b0, B:78:0x02c8, B:81:0x02f2, B:83:0x0301, B:85:0x0309, B:86:0x0314, B:88:0x031c, B:89:0x0327, B:91:0x032d, B:93:0x0339, B:94:0x0342, B:96:0x034b, B:101:0x02e8, B:102:0x02bd, B:105:0x02c4, B:107:0x0213, B:108:0x01d2, B:110:0x017d, B:112:0x00e4, B:113:0x00b5), top: B:4:0x007d }] */
    /* JADX WARN: Removed duplicated region for block: B:102:0x02bd A[Catch: SQLiteException -> 0x0362, all -> 0x037f, TryCatch #2 {SQLiteException -> 0x0362, blocks: (B:5:0x007d, B:11:0x0089, B:13:0x009b, B:15:0x00a7, B:17:0x00bc, B:19:0x00ca, B:21:0x00d6, B:23:0x00ec, B:25:0x012e, B:29:0x0138, B:32:0x0182, B:34:0x01b1, B:38:0x01bb, B:41:0x01d6, B:43:0x01e1, B:44:0x01f3, B:46:0x01f9, B:48:0x0205, B:50:0x021c, B:52:0x0222, B:54:0x022e, B:56:0x0237, B:58:0x023f, B:61:0x0248, B:63:0x0260, B:65:0x0269, B:67:0x0281, B:69:0x028d, B:70:0x029f, B:72:0x02a7, B:75:0x02b0, B:78:0x02c8, B:81:0x02f2, B:83:0x0301, B:85:0x0309, B:86:0x0314, B:88:0x031c, B:89:0x0327, B:91:0x032d, B:93:0x0339, B:94:0x0342, B:96:0x034b, B:101:0x02e8, B:102:0x02bd, B:105:0x02c4, B:107:0x0213, B:108:0x01d2, B:110:0x017d, B:112:0x00e4, B:113:0x00b5), top: B:4:0x007d }] */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01d2 A[Catch: SQLiteException -> 0x0362, all -> 0x037f, TryCatch #2 {SQLiteException -> 0x0362, blocks: (B:5:0x007d, B:11:0x0089, B:13:0x009b, B:15:0x00a7, B:17:0x00bc, B:19:0x00ca, B:21:0x00d6, B:23:0x00ec, B:25:0x012e, B:29:0x0138, B:32:0x0182, B:34:0x01b1, B:38:0x01bb, B:41:0x01d6, B:43:0x01e1, B:44:0x01f3, B:46:0x01f9, B:48:0x0205, B:50:0x021c, B:52:0x0222, B:54:0x022e, B:56:0x0237, B:58:0x023f, B:61:0x0248, B:63:0x0260, B:65:0x0269, B:67:0x0281, B:69:0x028d, B:70:0x029f, B:72:0x02a7, B:75:0x02b0, B:78:0x02c8, B:81:0x02f2, B:83:0x0301, B:85:0x0309, B:86:0x0314, B:88:0x031c, B:89:0x0327, B:91:0x032d, B:93:0x0339, B:94:0x0342, B:96:0x034b, B:101:0x02e8, B:102:0x02bd, B:105:0x02c4, B:107:0x0213, B:108:0x01d2, B:110:0x017d, B:112:0x00e4, B:113:0x00b5), top: B:4:0x007d }] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x017d A[Catch: SQLiteException -> 0x0362, all -> 0x037f, TryCatch #2 {SQLiteException -> 0x0362, blocks: (B:5:0x007d, B:11:0x0089, B:13:0x009b, B:15:0x00a7, B:17:0x00bc, B:19:0x00ca, B:21:0x00d6, B:23:0x00ec, B:25:0x012e, B:29:0x0138, B:32:0x0182, B:34:0x01b1, B:38:0x01bb, B:41:0x01d6, B:43:0x01e1, B:44:0x01f3, B:46:0x01f9, B:48:0x0205, B:50:0x021c, B:52:0x0222, B:54:0x022e, B:56:0x0237, B:58:0x023f, B:61:0x0248, B:63:0x0260, B:65:0x0269, B:67:0x0281, B:69:0x028d, B:70:0x029f, B:72:0x02a7, B:75:0x02b0, B:78:0x02c8, B:81:0x02f2, B:83:0x0301, B:85:0x0309, B:86:0x0314, B:88:0x031c, B:89:0x0327, B:91:0x032d, B:93:0x0339, B:94:0x0342, B:96:0x034b, B:101:0x02e8, B:102:0x02bd, B:105:0x02c4, B:107:0x0213, B:108:0x01d2, B:110:0x017d, B:112:0x00e4, B:113:0x00b5), top: B:4:0x007d }] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01e1 A[Catch: SQLiteException -> 0x0362, all -> 0x037f, TryCatch #2 {SQLiteException -> 0x0362, blocks: (B:5:0x007d, B:11:0x0089, B:13:0x009b, B:15:0x00a7, B:17:0x00bc, B:19:0x00ca, B:21:0x00d6, B:23:0x00ec, B:25:0x012e, B:29:0x0138, B:32:0x0182, B:34:0x01b1, B:38:0x01bb, B:41:0x01d6, B:43:0x01e1, B:44:0x01f3, B:46:0x01f9, B:48:0x0205, B:50:0x021c, B:52:0x0222, B:54:0x022e, B:56:0x0237, B:58:0x023f, B:61:0x0248, B:63:0x0260, B:65:0x0269, B:67:0x0281, B:69:0x028d, B:70:0x029f, B:72:0x02a7, B:75:0x02b0, B:78:0x02c8, B:81:0x02f2, B:83:0x0301, B:85:0x0309, B:86:0x0314, B:88:0x031c, B:89:0x0327, B:91:0x032d, B:93:0x0339, B:94:0x0342, B:96:0x034b, B:101:0x02e8, B:102:0x02bd, B:105:0x02c4, B:107:0x0213, B:108:0x01d2, B:110:0x017d, B:112:0x00e4, B:113:0x00b5), top: B:4:0x007d }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01f9 A[Catch: SQLiteException -> 0x0362, all -> 0x037f, TryCatch #2 {SQLiteException -> 0x0362, blocks: (B:5:0x007d, B:11:0x0089, B:13:0x009b, B:15:0x00a7, B:17:0x00bc, B:19:0x00ca, B:21:0x00d6, B:23:0x00ec, B:25:0x012e, B:29:0x0138, B:32:0x0182, B:34:0x01b1, B:38:0x01bb, B:41:0x01d6, B:43:0x01e1, B:44:0x01f3, B:46:0x01f9, B:48:0x0205, B:50:0x021c, B:52:0x0222, B:54:0x022e, B:56:0x0237, B:58:0x023f, B:61:0x0248, B:63:0x0260, B:65:0x0269, B:67:0x0281, B:69:0x028d, B:70:0x029f, B:72:0x02a7, B:75:0x02b0, B:78:0x02c8, B:81:0x02f2, B:83:0x0301, B:85:0x0309, B:86:0x0314, B:88:0x031c, B:89:0x0327, B:91:0x032d, B:93:0x0339, B:94:0x0342, B:96:0x034b, B:101:0x02e8, B:102:0x02bd, B:105:0x02c4, B:107:0x0213, B:108:0x01d2, B:110:0x017d, B:112:0x00e4, B:113:0x00b5), top: B:4:0x007d }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0222 A[Catch: SQLiteException -> 0x0362, all -> 0x037f, TryCatch #2 {SQLiteException -> 0x0362, blocks: (B:5:0x007d, B:11:0x0089, B:13:0x009b, B:15:0x00a7, B:17:0x00bc, B:19:0x00ca, B:21:0x00d6, B:23:0x00ec, B:25:0x012e, B:29:0x0138, B:32:0x0182, B:34:0x01b1, B:38:0x01bb, B:41:0x01d6, B:43:0x01e1, B:44:0x01f3, B:46:0x01f9, B:48:0x0205, B:50:0x021c, B:52:0x0222, B:54:0x022e, B:56:0x0237, B:58:0x023f, B:61:0x0248, B:63:0x0260, B:65:0x0269, B:67:0x0281, B:69:0x028d, B:70:0x029f, B:72:0x02a7, B:75:0x02b0, B:78:0x02c8, B:81:0x02f2, B:83:0x0301, B:85:0x0309, B:86:0x0314, B:88:0x031c, B:89:0x0327, B:91:0x032d, B:93:0x0339, B:94:0x0342, B:96:0x034b, B:101:0x02e8, B:102:0x02bd, B:105:0x02c4, B:107:0x0213, B:108:0x01d2, B:110:0x017d, B:112:0x00e4, B:113:0x00b5), top: B:4:0x007d }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0237 A[Catch: SQLiteException -> 0x0362, all -> 0x037f, TryCatch #2 {SQLiteException -> 0x0362, blocks: (B:5:0x007d, B:11:0x0089, B:13:0x009b, B:15:0x00a7, B:17:0x00bc, B:19:0x00ca, B:21:0x00d6, B:23:0x00ec, B:25:0x012e, B:29:0x0138, B:32:0x0182, B:34:0x01b1, B:38:0x01bb, B:41:0x01d6, B:43:0x01e1, B:44:0x01f3, B:46:0x01f9, B:48:0x0205, B:50:0x021c, B:52:0x0222, B:54:0x022e, B:56:0x0237, B:58:0x023f, B:61:0x0248, B:63:0x0260, B:65:0x0269, B:67:0x0281, B:69:0x028d, B:70:0x029f, B:72:0x02a7, B:75:0x02b0, B:78:0x02c8, B:81:0x02f2, B:83:0x0301, B:85:0x0309, B:86:0x0314, B:88:0x031c, B:89:0x0327, B:91:0x032d, B:93:0x0339, B:94:0x0342, B:96:0x034b, B:101:0x02e8, B:102:0x02bd, B:105:0x02c4, B:107:0x0213, B:108:0x01d2, B:110:0x017d, B:112:0x00e4, B:113:0x00b5), top: B:4:0x007d }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0281 A[Catch: SQLiteException -> 0x0362, all -> 0x037f, TryCatch #2 {SQLiteException -> 0x0362, blocks: (B:5:0x007d, B:11:0x0089, B:13:0x009b, B:15:0x00a7, B:17:0x00bc, B:19:0x00ca, B:21:0x00d6, B:23:0x00ec, B:25:0x012e, B:29:0x0138, B:32:0x0182, B:34:0x01b1, B:38:0x01bb, B:41:0x01d6, B:43:0x01e1, B:44:0x01f3, B:46:0x01f9, B:48:0x0205, B:50:0x021c, B:52:0x0222, B:54:0x022e, B:56:0x0237, B:58:0x023f, B:61:0x0248, B:63:0x0260, B:65:0x0269, B:67:0x0281, B:69:0x028d, B:70:0x029f, B:72:0x02a7, B:75:0x02b0, B:78:0x02c8, B:81:0x02f2, B:83:0x0301, B:85:0x0309, B:86:0x0314, B:88:0x031c, B:89:0x0327, B:91:0x032d, B:93:0x0339, B:94:0x0342, B:96:0x034b, B:101:0x02e8, B:102:0x02bd, B:105:0x02c4, B:107:0x0213, B:108:0x01d2, B:110:0x017d, B:112:0x00e4, B:113:0x00b5), top: B:4:0x007d }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x02a7 A[Catch: SQLiteException -> 0x0362, all -> 0x037f, TryCatch #2 {SQLiteException -> 0x0362, blocks: (B:5:0x007d, B:11:0x0089, B:13:0x009b, B:15:0x00a7, B:17:0x00bc, B:19:0x00ca, B:21:0x00d6, B:23:0x00ec, B:25:0x012e, B:29:0x0138, B:32:0x0182, B:34:0x01b1, B:38:0x01bb, B:41:0x01d6, B:43:0x01e1, B:44:0x01f3, B:46:0x01f9, B:48:0x0205, B:50:0x021c, B:52:0x0222, B:54:0x022e, B:56:0x0237, B:58:0x023f, B:61:0x0248, B:63:0x0260, B:65:0x0269, B:67:0x0281, B:69:0x028d, B:70:0x029f, B:72:0x02a7, B:75:0x02b0, B:78:0x02c8, B:81:0x02f2, B:83:0x0301, B:85:0x0309, B:86:0x0314, B:88:0x031c, B:89:0x0327, B:91:0x032d, B:93:0x0339, B:94:0x0342, B:96:0x034b, B:101:0x02e8, B:102:0x02bd, B:105:0x02c4, B:107:0x0213, B:108:0x01d2, B:110:0x017d, B:112:0x00e4, B:113:0x00b5), top: B:4:0x007d }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0301 A[Catch: SQLiteException -> 0x0362, all -> 0x037f, TryCatch #2 {SQLiteException -> 0x0362, blocks: (B:5:0x007d, B:11:0x0089, B:13:0x009b, B:15:0x00a7, B:17:0x00bc, B:19:0x00ca, B:21:0x00d6, B:23:0x00ec, B:25:0x012e, B:29:0x0138, B:32:0x0182, B:34:0x01b1, B:38:0x01bb, B:41:0x01d6, B:43:0x01e1, B:44:0x01f3, B:46:0x01f9, B:48:0x0205, B:50:0x021c, B:52:0x0222, B:54:0x022e, B:56:0x0237, B:58:0x023f, B:61:0x0248, B:63:0x0260, B:65:0x0269, B:67:0x0281, B:69:0x028d, B:70:0x029f, B:72:0x02a7, B:75:0x02b0, B:78:0x02c8, B:81:0x02f2, B:83:0x0301, B:85:0x0309, B:86:0x0314, B:88:0x031c, B:89:0x0327, B:91:0x032d, B:93:0x0339, B:94:0x0342, B:96:0x034b, B:101:0x02e8, B:102:0x02bd, B:105:0x02c4, B:107:0x0213, B:108:0x01d2, B:110:0x017d, B:112:0x00e4, B:113:0x00b5), top: B:4:0x007d }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x032d A[Catch: SQLiteException -> 0x0362, all -> 0x037f, TryCatch #2 {SQLiteException -> 0x0362, blocks: (B:5:0x007d, B:11:0x0089, B:13:0x009b, B:15:0x00a7, B:17:0x00bc, B:19:0x00ca, B:21:0x00d6, B:23:0x00ec, B:25:0x012e, B:29:0x0138, B:32:0x0182, B:34:0x01b1, B:38:0x01bb, B:41:0x01d6, B:43:0x01e1, B:44:0x01f3, B:46:0x01f9, B:48:0x0205, B:50:0x021c, B:52:0x0222, B:54:0x022e, B:56:0x0237, B:58:0x023f, B:61:0x0248, B:63:0x0260, B:65:0x0269, B:67:0x0281, B:69:0x028d, B:70:0x029f, B:72:0x02a7, B:75:0x02b0, B:78:0x02c8, B:81:0x02f2, B:83:0x0301, B:85:0x0309, B:86:0x0314, B:88:0x031c, B:89:0x0327, B:91:0x032d, B:93:0x0339, B:94:0x0342, B:96:0x034b, B:101:0x02e8, B:102:0x02bd, B:105:0x02c4, B:107:0x0213, B:108:0x01d2, B:110:0x017d, B:112:0x00e4, B:113:0x00b5), top: B:4:0x007d }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x034b A[Catch: SQLiteException -> 0x0362, all -> 0x037f, TRY_LEAVE, TryCatch #2 {SQLiteException -> 0x0362, blocks: (B:5:0x007d, B:11:0x0089, B:13:0x009b, B:15:0x00a7, B:17:0x00bc, B:19:0x00ca, B:21:0x00d6, B:23:0x00ec, B:25:0x012e, B:29:0x0138, B:32:0x0182, B:34:0x01b1, B:38:0x01bb, B:41:0x01d6, B:43:0x01e1, B:44:0x01f3, B:46:0x01f9, B:48:0x0205, B:50:0x021c, B:52:0x0222, B:54:0x022e, B:56:0x0237, B:58:0x023f, B:61:0x0248, B:63:0x0260, B:65:0x0269, B:67:0x0281, B:69:0x028d, B:70:0x029f, B:72:0x02a7, B:75:0x02b0, B:78:0x02c8, B:81:0x02f2, B:83:0x0301, B:85:0x0309, B:86:0x0314, B:88:0x031c, B:89:0x0327, B:91:0x032d, B:93:0x0339, B:94:0x0342, B:96:0x034b, B:101:0x02e8, B:102:0x02bd, B:105:0x02c4, B:107:0x0213, B:108:0x01d2, B:110:0x017d, B:112:0x00e4, B:113:0x00b5), top: B:4:0x007d }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x035e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final zzg zze(String str) {
        Cursor cursor;
        boolean z;
        boolean z2;
        Boolean valueOf;
        Preconditions.checkNotEmpty(str);
        zzt();
        zzal();
        Cursor cursor2 = null;
        try {
            cursor = e_().query("apps", new String[]{"app_instance_id", "gmp_app_id", "resettable_device_id_hash", "last_bundle_index", "last_bundle_start_timestamp", "last_bundle_end_timestamp", "app_version", "app_store", "gmp_version", "dev_cert_hash", "measurement_enabled", "day", "daily_public_events_count", "daily_events_count", "daily_conversions_count", "config_fetched_time", "failed_config_fetch_time", "app_version_int", "firebase_instance_id", "daily_error_events_count", "daily_realtime_events_count", "health_monitor_sample", b.f, "adid_reporting_enabled", "admob_app_id", "dynamite_version", "safelisted_events", "ga_app_id", "session_stitching_token", "sgtm_upload_enabled", "target_os_version", "session_stitching_token_hash", "ad_services_version", "unmatched_first_open_without_ad_id", "npa_metadata_value", "attribution_eligibility_status", "sgtm_preview_key", "dma_consent_state", "daily_realtime_dcu_count", "bundle_delivery_index", "serialized_npa_metadata", "unmatched_pfo", "unmatched_uwa", "ad_campaign_info"}, "app_id=?", new String[]{str}, null, null, null);
            try {
                try {
                    if (!cursor.moveToFirst()) {
                        if (cursor != null) {
                            cursor.close();
                        }
                        return null;
                    }
                    zzg zzgVar = new zzg(this.zzg.zzk(), str);
                    if (!com.google.android.gms.internal.measurement.zznm.zza() || !zze().zza(zzbh.zzcy) || this.zzg.zzb(str).zza(zzje.zza.ANALYTICS_STORAGE)) {
                        zzgVar.zzb(cursor.getString(0));
                    }
                    zzgVar.zzf(cursor.getString(1));
                    if (!com.google.android.gms.internal.measurement.zznm.zza() || !zze().zza(zzbh.zzcy) || this.zzg.zzb(str).zza(zzje.zza.AD_STORAGE)) {
                        zzgVar.zzh(cursor.getString(2));
                    }
                    zzgVar.zzq(cursor.getLong(3));
                    zzgVar.zzr(cursor.getLong(4));
                    zzgVar.zzp(cursor.getLong(5));
                    zzgVar.zzd(cursor.getString(6));
                    zzgVar.zzc(cursor.getString(7));
                    zzgVar.zzn(cursor.getLong(8));
                    zzgVar.zzk(cursor.getLong(9));
                    if (!cursor.isNull(10) && cursor.getInt(10) == 0) {
                        z = false;
                        zzgVar.zzb(z);
                        zzgVar.zzj(cursor.getLong(11));
                        zzgVar.zzh(cursor.getLong(12));
                        zzgVar.zzg(cursor.getLong(13));
                        zzgVar.zze(cursor.getLong(14));
                        zzgVar.zzd(cursor.getLong(15));
                        zzgVar.zzm(cursor.getLong(16));
                        zzgVar.zzb(!cursor.isNull(17) ? -2147483648L : cursor.getInt(17));
                        zzgVar.zze(cursor.getString(18));
                        zzgVar.zzf(cursor.getLong(19));
                        zzgVar.zzi(cursor.getLong(20));
                        zzgVar.zzg(cursor.getString(21));
                        if (!cursor.isNull(23) && cursor.getInt(23) == 0) {
                            z2 = false;
                            zzgVar.zza(z2);
                            zzgVar.zza(cursor.getString(24));
                            zzgVar.zzl(!cursor.isNull(25) ? 0L : cursor.getLong(25));
                            if (!cursor.isNull(26)) {
                                zzgVar.zza(Arrays.asList(cursor.getString(26).split(LogWriteConstants.SPLIT, -1)));
                            }
                            if (com.google.android.gms.internal.measurement.zznm.zza() || !zze().zza(zzbh.zzcy) || this.zzg.zzb(str).zza(zzje.zza.ANALYTICS_STORAGE)) {
                                zzgVar.zzj(cursor.getString(28));
                            }
                            if (zzpu.zza() && zze().zza(zzbh.zzbx)) {
                                zzq();
                                if (zzos.zzf(str)) {
                                    zzgVar.zzc((cursor.isNull(29) || cursor.getInt(29) == 0) ? false : true);
                                    zzgVar.zzo(cursor.getLong(39));
                                    if (zze().zza(zzbh.zzby)) {
                                        zzgVar.zzk(cursor.getString(36));
                                    }
                                }
                            }
                            zzgVar.zzt(cursor.getLong(30));
                            zzgVar.zzs(cursor.getLong(31));
                            if (zzpn.zza() && zze().zze(str, zzbh.zzch)) {
                                zzgVar.zza(cursor.getInt(32));
                                zzgVar.zzc(cursor.getLong(35));
                            }
                            zzgVar.zzd(cursor.isNull(33) && cursor.getInt(33) != 0);
                            if (cursor.isNull(34)) {
                                valueOf = Boolean.valueOf(cursor.getInt(34) != 0);
                            } else {
                                valueOf = null;
                            }
                            zzgVar.zza(valueOf);
                            zzgVar.zzc(cursor.getInt(37));
                            zzgVar.zzb(cursor.getInt(38));
                            zzgVar.zzi(!cursor.isNull(40) ? "" : (String) Preconditions.checkNotNull(cursor.getString(40)));
                            if (zze().zza(zzbh.zzcw)) {
                                if (!cursor.isNull(41)) {
                                    zzgVar.zza(Long.valueOf(cursor.getLong(41)));
                                }
                                if (!cursor.isNull(42)) {
                                    zzgVar.zzb(Long.valueOf(cursor.getLong(42)));
                                }
                            }
                            if (zzov.zza() && zze().zze(str, zzbh.zzcu)) {
                                zzgVar.zza(cursor.getBlob(43));
                            }
                            zzgVar.zzao();
                            if (cursor.moveToNext()) {
                                zzj().zzg().zza("Got multiple records for app, expected one. appId", zzgo.zza(str));
                            }
                            if (cursor != null) {
                                cursor.close();
                            }
                            return zzgVar;
                        }
                        z2 = true;
                        zzgVar.zza(z2);
                        zzgVar.zza(cursor.getString(24));
                        zzgVar.zzl(!cursor.isNull(25) ? 0L : cursor.getLong(25));
                        if (!cursor.isNull(26)) {
                        }
                        if (com.google.android.gms.internal.measurement.zznm.zza()) {
                        }
                        zzgVar.zzj(cursor.getString(28));
                        if (zzpu.zza()) {
                            zzq();
                            if (zzos.zzf(str)) {
                            }
                        }
                        zzgVar.zzt(cursor.getLong(30));
                        zzgVar.zzs(cursor.getLong(31));
                        if (zzpn.zza()) {
                            zzgVar.zza(cursor.getInt(32));
                            zzgVar.zzc(cursor.getLong(35));
                        }
                        zzgVar.zzd(cursor.isNull(33) && cursor.getInt(33) != 0);
                        if (cursor.isNull(34)) {
                        }
                        zzgVar.zza(valueOf);
                        zzgVar.zzc(cursor.getInt(37));
                        zzgVar.zzb(cursor.getInt(38));
                        zzgVar.zzi(!cursor.isNull(40) ? "" : (String) Preconditions.checkNotNull(cursor.getString(40)));
                        if (zze().zza(zzbh.zzcw)) {
                        }
                        if (zzov.zza()) {
                            zzgVar.zza(cursor.getBlob(43));
                        }
                        zzgVar.zzao();
                        if (cursor.moveToNext()) {
                        }
                        if (cursor != null) {
                        }
                        return zzgVar;
                    }
                    z = true;
                    zzgVar.zzb(z);
                    zzgVar.zzj(cursor.getLong(11));
                    zzgVar.zzh(cursor.getLong(12));
                    zzgVar.zzg(cursor.getLong(13));
                    zzgVar.zze(cursor.getLong(14));
                    zzgVar.zzd(cursor.getLong(15));
                    zzgVar.zzm(cursor.getLong(16));
                    zzgVar.zzb(!cursor.isNull(17) ? -2147483648L : cursor.getInt(17));
                    zzgVar.zze(cursor.getString(18));
                    zzgVar.zzf(cursor.getLong(19));
                    zzgVar.zzi(cursor.getLong(20));
                    zzgVar.zzg(cursor.getString(21));
                    if (!cursor.isNull(23)) {
                        z2 = false;
                        zzgVar.zza(z2);
                        zzgVar.zza(cursor.getString(24));
                        zzgVar.zzl(!cursor.isNull(25) ? 0L : cursor.getLong(25));
                        if (!cursor.isNull(26)) {
                        }
                        if (com.google.android.gms.internal.measurement.zznm.zza()) {
                        }
                        zzgVar.zzj(cursor.getString(28));
                        if (zzpu.zza()) {
                        }
                        zzgVar.zzt(cursor.getLong(30));
                        zzgVar.zzs(cursor.getLong(31));
                        if (zzpn.zza()) {
                        }
                        zzgVar.zzd(cursor.isNull(33) && cursor.getInt(33) != 0);
                        if (cursor.isNull(34)) {
                        }
                        zzgVar.zza(valueOf);
                        zzgVar.zzc(cursor.getInt(37));
                        zzgVar.zzb(cursor.getInt(38));
                        zzgVar.zzi(!cursor.isNull(40) ? "" : (String) Preconditions.checkNotNull(cursor.getString(40)));
                        if (zze().zza(zzbh.zzcw)) {
                        }
                        if (zzov.zza()) {
                        }
                        zzgVar.zzao();
                        if (cursor.moveToNext()) {
                        }
                        if (cursor != null) {
                        }
                        return zzgVar;
                    }
                    z2 = true;
                    zzgVar.zza(z2);
                    zzgVar.zza(cursor.getString(24));
                    zzgVar.zzl(!cursor.isNull(25) ? 0L : cursor.getLong(25));
                    if (!cursor.isNull(26)) {
                    }
                    if (com.google.android.gms.internal.measurement.zznm.zza()) {
                    }
                    zzgVar.zzj(cursor.getString(28));
                    if (zzpu.zza()) {
                    }
                    zzgVar.zzt(cursor.getLong(30));
                    zzgVar.zzs(cursor.getLong(31));
                    if (zzpn.zza()) {
                    }
                    zzgVar.zzd(cursor.isNull(33) && cursor.getInt(33) != 0);
                    if (cursor.isNull(34)) {
                    }
                    zzgVar.zza(valueOf);
                    zzgVar.zzc(cursor.getInt(37));
                    zzgVar.zzb(cursor.getInt(38));
                    zzgVar.zzi(!cursor.isNull(40) ? "" : (String) Preconditions.checkNotNull(cursor.getString(40)));
                    if (zze().zza(zzbh.zzcw)) {
                    }
                    if (zzov.zza()) {
                    }
                    zzgVar.zzao();
                    if (cursor.moveToNext()) {
                    }
                    if (cursor != null) {
                    }
                    return zzgVar;
                } catch (SQLiteException e) {
                    e = e;
                    zzj().zzg().zza("Error querying app. appId", zzgo.zza(str), e);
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
        } catch (SQLiteException e2) {
            e = e2;
            cursor = null;
        } catch (Throwable th2) {
            th = th2;
            if (cursor2 != null) {
            }
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0120  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final zzae zzc(String str, String str2) {
        Cursor cursor;
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        zzt();
        zzal();
        Cursor cursor2 = null;
        try {
            cursor = e_().query("conditional_properties", new String[]{"origin", "value", AppMeasurementSdk.ConditionalUserProperty.ACTIVE, AppMeasurementSdk.ConditionalUserProperty.TRIGGER_EVENT_NAME, AppMeasurementSdk.ConditionalUserProperty.TRIGGER_TIMEOUT, "timed_out_event", AppMeasurementSdk.ConditionalUserProperty.CREATION_TIMESTAMP, "triggered_event", AppMeasurementSdk.ConditionalUserProperty.TRIGGERED_TIMESTAMP, AppMeasurementSdk.ConditionalUserProperty.TIME_TO_LIVE, "expired_event"}, "app_id=? and name=?", new String[]{str, str2}, null, null, null);
            try {
                try {
                    if (!cursor.moveToFirst()) {
                        if (cursor != null) {
                            cursor.close();
                        }
                        return null;
                    }
                    String string = cursor.getString(0);
                    if (string == null) {
                        string = "";
                    }
                    String str3 = string;
                    Object zza2 = zza(cursor, 1);
                    boolean z = cursor.getInt(2) != 0;
                    String string2 = cursor.getString(3);
                    long j = cursor.getLong(4);
                    zzae zzaeVar = new zzae(str, str3, new zzon(str2, cursor.getLong(8), zza2, str3), cursor.getLong(6), z, string2, (zzbf) g_().zza(cursor.getBlob(5), zzbf.CREATOR), j, (zzbf) g_().zza(cursor.getBlob(7), zzbf.CREATOR), cursor.getLong(9), (zzbf) g_().zza(cursor.getBlob(10), zzbf.CREATOR));
                    if (cursor.moveToNext()) {
                        zzj().zzg().zza("Got multiple records for conditional property, expected one", zzgo.zza(str), zzi().zzc(str2));
                    }
                    if (cursor != null) {
                        cursor.close();
                    }
                    return zzaeVar;
                } catch (SQLiteException e) {
                    e = e;
                    zzj().zzg().zza("Error querying conditional property", zzgo.zza(str), zzi().zzc(str2), e);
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
        } catch (SQLiteException e2) {
            e = e2;
            cursor = null;
        } catch (Throwable th2) {
            th = th2;
            if (cursor2 != null) {
            }
            throw th;
        }
    }

    /* JADX WARN: Not initialized variable reg: 1, insn: 0x008a: MOVE (r0 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]), block:B:31:0x008a */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final zzan zzf(String str) {
        Cursor cursor;
        Cursor cursor2;
        Preconditions.checkNotEmpty(str);
        zzt();
        zzal();
        Cursor cursor3 = null;
        try {
            try {
                cursor = e_().query("apps", new String[]{"remote_config", "config_last_modified_time", "e_tag"}, "app_id=?", new String[]{str}, null, null, null);
                try {
                    if (!cursor.moveToFirst()) {
                        if (cursor != null) {
                            cursor.close();
                        }
                        return null;
                    }
                    byte[] blob = cursor.getBlob(0);
                    String string = cursor.getString(1);
                    String string2 = cursor.getString(2);
                    if (cursor.moveToNext()) {
                        zzj().zzg().zza("Got multiple records for app config, expected one. appId", zzgo.zza(str));
                    }
                    if (blob == null) {
                        if (cursor != null) {
                            cursor.close();
                        }
                        return null;
                    }
                    zzan zzanVar = new zzan(blob, string, string2);
                    if (cursor != null) {
                        cursor.close();
                    }
                    return zzanVar;
                } catch (SQLiteException e) {
                    e = e;
                    zzj().zzg().zza("Error querying remote config. appId", zzgo.zza(str), e);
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
        } catch (SQLiteException e2) {
            e = e2;
            cursor = null;
        } catch (Throwable th2) {
            th = th2;
            if (cursor3 != null) {
            }
            throw th;
        }
    }

    public final zzaq zza(long j, String str, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        return zza(j, str, 1L, false, false, z3, false, z5, z6, z7);
    }

    public final zzaq zza(long j, String str, long j2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        Preconditions.checkNotEmpty(str);
        zzt();
        zzal();
        String[] strArr = {str};
        zzaq zzaqVar = new zzaq();
        Cursor cursor = null;
        try {
            try {
                SQLiteDatabase e_ = e_();
                Cursor query = e_.query("apps", new String[]{"day", "daily_events_count", "daily_public_events_count", "daily_conversions_count", "daily_error_events_count", "daily_realtime_events_count", "daily_realtime_dcu_count", "daily_registered_triggers_count"}, "app_id=?", new String[]{str}, null, null, null);
                if (!query.moveToFirst()) {
                    zzj().zzu().zza("Not updating daily counts, app is not known. appId", zzgo.zza(str));
                    if (query != null) {
                        query.close();
                    }
                    return zzaqVar;
                }
                if (query.getLong(0) == j) {
                    zzaqVar.zzb = query.getLong(1);
                    zzaqVar.zza = query.getLong(2);
                    zzaqVar.zzc = query.getLong(3);
                    zzaqVar.zzd = query.getLong(4);
                    zzaqVar.zze = query.getLong(5);
                    zzaqVar.zzf = query.getLong(6);
                    zzaqVar.zzg = query.getLong(7);
                }
                if (z) {
                    zzaqVar.zzb += j2;
                }
                if (z2) {
                    zzaqVar.zza += j2;
                }
                if (z3) {
                    zzaqVar.zzc += j2;
                }
                if (z4) {
                    zzaqVar.zzd += j2;
                }
                if (z5) {
                    zzaqVar.zze += j2;
                }
                if (z6) {
                    zzaqVar.zzf += j2;
                }
                if (z7) {
                    zzaqVar.zzg += j2;
                }
                ContentValues contentValues = new ContentValues();
                contentValues.put("day", Long.valueOf(j));
                contentValues.put("daily_public_events_count", Long.valueOf(zzaqVar.zza));
                contentValues.put("daily_events_count", Long.valueOf(zzaqVar.zzb));
                contentValues.put("daily_conversions_count", Long.valueOf(zzaqVar.zzc));
                contentValues.put("daily_error_events_count", Long.valueOf(zzaqVar.zzd));
                contentValues.put("daily_realtime_events_count", Long.valueOf(zzaqVar.zze));
                contentValues.put("daily_realtime_dcu_count", Long.valueOf(zzaqVar.zzf));
                contentValues.put("daily_registered_triggers_count", Long.valueOf(zzaqVar.zzg));
                e_.update("apps", contentValues, "app_id=?", strArr);
                if (query != null) {
                    query.close();
                }
                return zzaqVar;
            } catch (SQLiteException e) {
                zzj().zzg().zza("Error updating daily counts. appId", zzgo.zza(str), e);
                if (0 != 0) {
                    cursor.close();
                }
                return zzaqVar;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    public final zzax zzg(String str) {
        Preconditions.checkNotNull(str);
        zzt();
        zzal();
        return zzax.zza(zza("select dma_consent_settings from consent_settings where app_id=? limit 1;", new String[]{str}, ""));
    }

    public final zzbb zzd(String str, String str2) {
        return zzc("events", str, str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x012f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final zzbb zzc(String str, String str2, String str3) {
        Cursor cursor;
        Boolean bool;
        Preconditions.checkNotEmpty(str2);
        Preconditions.checkNotEmpty(str3);
        zzt();
        zzal();
        Cursor cursor2 = null;
        try {
            cursor = e_().query(str, (String[]) new ArrayList(Arrays.asList("lifetime_count", "current_bundle_count", "last_fire_timestamp", "last_bundled_timestamp", "last_bundled_day", "last_sampled_complex_event_id", "last_sampling_rate", "last_exempt_from_sampling", "current_session_count")).toArray(new String[0]), "app_id=? and name=?", new String[]{str2, str3}, null, null, null);
            try {
                try {
                    if (!cursor.moveToFirst()) {
                        if (cursor != null) {
                            cursor.close();
                        }
                        return null;
                    }
                    long j = cursor.getLong(0);
                    long j2 = cursor.getLong(1);
                    long j3 = cursor.getLong(2);
                    long j4 = cursor.isNull(3) ? 0L : cursor.getLong(3);
                    Long valueOf = cursor.isNull(4) ? null : Long.valueOf(cursor.getLong(4));
                    Long valueOf2 = cursor.isNull(5) ? null : Long.valueOf(cursor.getLong(5));
                    Long valueOf3 = cursor.isNull(6) ? null : Long.valueOf(cursor.getLong(6));
                    if (cursor.isNull(7)) {
                        bool = null;
                    } else {
                        bool = Boolean.valueOf(cursor.getLong(7) == 1);
                    }
                    zzbb zzbbVar = new zzbb(str2, str3, j, j2, cursor.isNull(8) ? 0L : cursor.getLong(8), j3, j4, valueOf, valueOf2, valueOf3, bool);
                    if (cursor.moveToNext()) {
                        zzj().zzg().zza("Got multiple records for event aggregates, expected one. appId", zzgo.zza(str2));
                    }
                    if (cursor != null) {
                        cursor.close();
                    }
                    return zzbbVar;
                } catch (SQLiteException e) {
                    e = e;
                    zzj().zzg().zza("Error querying events. appId", zzgo.zza(str2), zzi().zza(str3), e);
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
        } catch (SQLiteException e2) {
            e = e2;
            cursor = null;
        } catch (Throwable th2) {
            th = th2;
            if (cursor2 != null) {
            }
            throw th;
        }
    }

    public final zzje zzh(String str) {
        Preconditions.checkNotNull(str);
        zzt();
        zzal();
        return zzje.zzb(zza("select storage_consent_at_bundling from consent_settings where app_id=? limit 1;", new String[]{str}, ""));
    }

    public final zzje zzi(String str) {
        Preconditions.checkNotNull(str);
        zzt();
        zzal();
        zzje zzjeVar = (zzje) zza("select consent_state, consent_source from consent_settings where app_id=? limit 1;", new String[]{str}, new zzau() { // from class: com.google.android.gms.measurement.internal.zzao
            @Override // com.google.android.gms.measurement.internal.zzau
            public final Object zza(Cursor cursor) {
                zzje zza2;
                zza2 = zzje.zza(cursor.getString(0), cursor.getInt(1));
                return zza2;
            }
        });
        return zzjeVar == null ? zzje.zza : zzjeVar;
    }

    public final zzoj zzj(String str) {
        Cursor cursor;
        Preconditions.checkNotEmpty(str);
        zzt();
        zzal();
        Cursor cursor2 = null;
        if (zzpu.zza() && !zze().zza(zzbh.zzcb)) {
            return null;
        }
        try {
            cursor = e_().query("upload_queue", new String[]{"rowId", "app_id", "measurement_batch", "upload_uri", "upload_headers", "upload_type", "retry_count"}, "app_id=? AND NOT " + zzao(), new String[]{str}, null, null, "creation_timestamp ASC", "1");
            try {
                try {
                    if (!cursor.moveToFirst()) {
                        if (cursor != null) {
                            cursor.close();
                        }
                        return null;
                    }
                    String string = cursor.getString(3);
                    if (TextUtils.isEmpty(string)) {
                        zzj().zzc().zza("Upload uri is null or empty. Destination is unknown. Dropping batch. ");
                        if (cursor != null) {
                            cursor.close();
                        }
                        return null;
                    }
                    try {
                        zzfy.zzj.zza zzaVar = (zzfy.zzj.zza) zzoo.zza(zzfy.zzj.zzb(), cursor.getBlob(2));
                        zznt zzntVar = zznt.values()[cursor.getInt(5)];
                        if ((zzntVar == zznt.SGTM || zzntVar == zznt.GOOGLE_ANALYTICS) && cursor.getInt(6) > 0) {
                            ArrayList arrayList = new ArrayList();
                            Iterator<zzfy.zzk> it = zzaVar.zzd().iterator();
                            while (it.hasNext()) {
                                zzfy.zzk.zza zzcd = it.next().zzcd();
                                zzfy.zzk.zza zzaVar2 = zzcd;
                                zzfy.zzk.zza zzaVar3 = zzcd;
                                zzaVar3.zzi(cursor.getInt(6));
                                arrayList.add((zzfy.zzk) ((com.google.android.gms.internal.measurement.zzjt) zzaVar3.zzai()));
                            }
                            zzaVar.zzb();
                            zzaVar.zza(arrayList);
                        }
                        HashMap hashMap = new HashMap();
                        String string2 = cursor.getString(4);
                        if (string2 != null) {
                            String[] split = string2.split("\r\n");
                            int length = split.length;
                            int i = 0;
                            while (true) {
                                if (i >= length) {
                                    break;
                                }
                                String str2 = split[i];
                                if (str2.isEmpty()) {
                                    break;
                                }
                                String[] split2 = str2.split(ContainerUtils.KEY_VALUE_DELIMITER, 2);
                                if (split2.length != 2) {
                                    zzj().zzg().zza("Invalid upload header: ", str2);
                                    break;
                                }
                                hashMap.put(split2[0], split2[1]);
                                i++;
                            }
                        }
                        zzoj zza2 = new zzom().zza(cursor.getLong(0)).zza((zzfy.zzj) ((com.google.android.gms.internal.measurement.zzjt) zzaVar.zzai())).zza(string).zza(hashMap).zza(zzntVar).zza();
                        if (cursor != null) {
                            cursor.close();
                        }
                        return zza2;
                    } catch (IOException e) {
                        zzj().zzg().zza("Failed to queued MeasurementBatch from upload_queue. appId", str, e);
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
            } catch (SQLiteException e2) {
                e = e2;
                zzj().zzg().zza("Error to querying MeasurementBatch from upload_queue. appId", str, e);
                if (cursor != null) {
                    cursor.close();
                }
                return null;
            }
        } catch (SQLiteException e3) {
            e = e3;
            cursor = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX WARN: Not initialized variable reg: 1, insn: 0x0098: MOVE (r0 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]), block:B:32:0x0098 */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final zzop zze(String str, String str2) {
        Cursor cursor;
        Cursor cursor2;
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        zzt();
        zzal();
        Cursor cursor3 = null;
        try {
            try {
                cursor = e_().query("user_attributes", new String[]{"set_timestamp", "value", "origin"}, "app_id=? and name=?", new String[]{str, str2}, null, null, null);
                try {
                    if (!cursor.moveToFirst()) {
                        if (cursor != null) {
                            cursor.close();
                        }
                        return null;
                    }
                    long j = cursor.getLong(0);
                    Object zza2 = zza(cursor, 1);
                    if (zza2 == null) {
                        if (cursor != null) {
                            cursor.close();
                        }
                        return null;
                    }
                    zzop zzopVar = new zzop(str, cursor.getString(2), str2, j, zza2);
                    if (cursor.moveToNext()) {
                        zzj().zzg().zza("Got multiple records for user property, expected one. appId", zzgo.zza(str));
                    }
                    if (cursor != null) {
                        cursor.close();
                    }
                    return zzopVar;
                } catch (SQLiteException e) {
                    e = e;
                    zzj().zzg().zza("Error querying user property. appId", zzgo.zza(str), zzi().zzc(str2), e);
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
        } catch (SQLiteException e2) {
            e = e2;
            cursor = null;
        } catch (Throwable th2) {
            th = th2;
            if (cursor3 != null) {
            }
            throw th;
        }
    }

    private final Object zza(Cursor cursor, int i) {
        int type = cursor.getType(i);
        if (type == 0) {
            zzj().zzg().zza("Loaded invalid null value from database");
            return null;
        }
        if (type == 1) {
            return Long.valueOf(cursor.getLong(i));
        }
        if (type == 2) {
            return Double.valueOf(cursor.getDouble(i));
        }
        if (type == 3) {
            return cursor.getString(i);
        }
        if (type == 4) {
            zzj().zzg().zza("Loaded invalid blob type value, ignoring it");
            return null;
        }
        zzj().zzg().zza("Loaded invalid unknown value type, ignoring it", Integer.valueOf(type));
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0049  */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final <T> T zza(String str, String[] strArr, zzau<T> zzauVar) {
        Cursor cursor;
        ?? r0 = 0;
        try {
            try {
                cursor = e_().rawQuery(str, strArr);
                try {
                    if (!cursor.moveToFirst()) {
                        zzj().zzp().zza("No data found");
                        if (cursor != null) {
                            cursor.close();
                        }
                        return null;
                    }
                    T zza2 = zzauVar.zza(cursor);
                    if (cursor != null) {
                        cursor.close();
                    }
                    return zza2;
                } catch (SQLiteException e) {
                    e = e;
                    zzj().zzg().zza("Error querying database.", e);
                    if (cursor != null) {
                        cursor.close();
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                r0 = str;
                if (r0 != 0) {
                    r0.close();
                }
                throw th;
            }
        } catch (SQLiteException e2) {
            e = e2;
            cursor = null;
        } catch (Throwable th2) {
            th = th2;
            if (r0 != 0) {
            }
            throw th;
        }
    }

    private final String zzao() {
        long currentTimeMillis = zzb().currentTimeMillis();
        return "(" + ("(upload_type = " + zznt.GOOGLE_SIGNAL.zza() + " AND (ABS(creation_timestamp - " + currentTimeMillis + ") > CAST(" + zzbh.zzaf.zza(null).longValue() + " AS INTEGER)))") + " OR " + ("(upload_type != " + zznt.GOOGLE_SIGNAL.zza() + " AND (ABS(creation_timestamp - " + currentTimeMillis + ") > CAST(" + zzag.zzm() + " AS INTEGER)))") + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String zza(long j) {
        Cursor cursor;
        zzt();
        zzal();
        Cursor cursor2 = null;
        try {
            try {
                cursor = e_().rawQuery("select app_id from apps where app_id in (select distinct app_id from raw_events) and config_fetched_time < ? order by failed_config_fetch_time limit 1;", new String[]{String.valueOf(j)});
                try {
                    if (!cursor.moveToFirst()) {
                        zzj().zzp().zza("No expired configs for apps with pending events");
                        if (cursor != null) {
                            cursor.close();
                        }
                        return null;
                    }
                    String string = cursor.getString(0);
                    if (cursor != null) {
                        cursor.close();
                    }
                    return string;
                } catch (SQLiteException e) {
                    e = e;
                    zzj().zzg().zza("Error selecting expired configs", e);
                    if (cursor != null) {
                        cursor.close();
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                cursor2 = j;
                if (cursor2 != null) {
                    cursor2.close();
                }
                throw th;
            }
        } catch (SQLiteException e2) {
            e = e2;
            cursor = null;
        } catch (Throwable th2) {
            th = th2;
            if (cursor2 != null) {
            }
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String f_() {
        Throwable th;
        Cursor cursor;
        try {
            cursor = e_().rawQuery("select app_id from queue order by has_realtime desc, rowid asc limit 1;", null);
            try {
                try {
                    if (!cursor.moveToFirst()) {
                        if (cursor != null) {
                            cursor.close();
                        }
                        return null;
                    }
                    String string = cursor.getString(0);
                    if (cursor != null) {
                        cursor.close();
                    }
                    return string;
                } catch (SQLiteException e) {
                    e = e;
                    zzj().zzg().zza("Database error getting next bundle app id", e);
                    if (cursor != null) {
                        cursor.close();
                    }
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                if (cursor != null) {
                    cursor.close();
                }
                throw th;
            }
        } catch (SQLiteException e2) {
            e = e2;
            cursor = null;
        } catch (Throwable th3) {
            th = th3;
            cursor = null;
            if (cursor != null) {
            }
            throw th;
        }
    }

    private final String zza(String str, String[] strArr, String str2) {
        Cursor cursor = null;
        try {
            try {
                cursor = e_().rawQuery(str, strArr);
                if (cursor.moveToFirst()) {
                    return cursor.getString(0);
                }
                if (cursor != null) {
                    cursor.close();
                }
                return str2;
            } catch (SQLiteException e) {
                zzj().zzg().zza("Database error", str, e);
                throw e;
            }
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x016e, code lost:
    
        r4.close();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List<Pair<zzfy.zzk, Long>> zza(String str, int i, int i2) {
        byte[] zzc2;
        long j;
        long j2;
        zzt();
        zzal();
        int i3 = 1;
        Preconditions.checkArgument(i > 0);
        Preconditions.checkArgument(i2 > 0);
        Preconditions.checkNotEmpty(str);
        Cursor cursor = null;
        try {
            try {
                Cursor query = e_().query("queue", new String[]{"rowid", "data", "retry_count"}, "app_id=?", new String[]{str}, null, null, "rowid", String.valueOf(i));
                if (!query.moveToFirst()) {
                    List<Pair<zzfy.zzk, Long>> emptyList = Collections.emptyList();
                    if (query != null) {
                        query.close();
                    }
                    return emptyList;
                }
                ArrayList arrayList = new ArrayList();
                int i4 = 0;
                while (true) {
                    long j3 = query.getLong(0);
                    try {
                        zzc2 = g_().zzc(query.getBlob(i3));
                    } catch (IOException e) {
                        zzj().zzg().zza("Failed to unzip queued bundle. appId", zzgo.zza(str), e);
                    }
                    if (!arrayList.isEmpty() && zzc2.length + i4 > i2) {
                        break;
                    }
                    try {
                        zzfy.zzk.zza zzaVar = (zzfy.zzk.zza) zzoo.zza(zzfy.zzk.zzw(), zzc2);
                        if (!arrayList.isEmpty()) {
                            zzfy.zzk zzkVar = (zzfy.zzk) ((Pair) arrayList.get(0)).first;
                            zzfy.zzk zzkVar2 = (zzfy.zzk) ((com.google.android.gms.internal.measurement.zzjt) zzaVar.zzai());
                            if (!zzkVar.zzae().equals(zzkVar2.zzae()) || !zzkVar.zzad().equals(zzkVar2.zzad()) || zzkVar.zzau() != zzkVar2.zzau() || !zzkVar.zzaf().equals(zzkVar2.zzaf())) {
                                break;
                            }
                            Iterator<zzfy.zzo> it = zzkVar.zzas().iterator();
                            while (true) {
                                j = -1;
                                if (!it.hasNext()) {
                                    j2 = -1;
                                    break;
                                }
                                zzfy.zzo next = it.next();
                                if ("_npa".equals(next.zzg())) {
                                    j2 = next.zzc();
                                    break;
                                }
                            }
                            Iterator<zzfy.zzo> it2 = zzkVar2.zzas().iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    break;
                                }
                                zzfy.zzo next2 = it2.next();
                                if ("_npa".equals(next2.zzg())) {
                                    j = next2.zzc();
                                    break;
                                }
                            }
                            if (j2 != j) {
                                break;
                            }
                        }
                        if (!query.isNull(2)) {
                            zzaVar.zzi(query.getInt(2));
                        }
                        i4 += zzc2.length;
                        arrayList.add(Pair.create((zzfy.zzk) ((com.google.android.gms.internal.measurement.zzjt) zzaVar.zzai()), Long.valueOf(j3)));
                    } catch (IOException e2) {
                        zzj().zzg().zza("Failed to merge queued bundle. appId", zzgo.zza(str), e2);
                    }
                    if (!query.moveToNext() || i4 > i2) {
                        break;
                    }
                    i3 = 1;
                }
                return arrayList;
            } catch (SQLiteException e3) {
                zzj().zzg().zza("Error querying bundles. appId", zzgo.zza(str), e3);
                List<Pair<zzfy.zzk, Long>> emptyList2 = Collections.emptyList();
                if (0 != 0) {
                    cursor.close();
                }
                return emptyList2;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    public final List<zzae> zza(String str, String str2, String str3) {
        Preconditions.checkNotEmpty(str);
        zzt();
        zzal();
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(str);
        StringBuilder sb = new StringBuilder("app_id=?");
        if (!TextUtils.isEmpty(str2)) {
            arrayList.add(str2);
            sb.append(" and origin=?");
        }
        if (!TextUtils.isEmpty(str3)) {
            arrayList.add(str3 + "*");
            sb.append(" and name glob ?");
        }
        return zza(sb.toString(), (String[]) arrayList.toArray(new String[arrayList.size()]));
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0052, code lost:
    
        zzj().zzg().zza("Read more than the max allowed conditional properties, ignoring extra", 1000);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List<zzae> zza(String str, String[] strArr) {
        zzt();
        zzal();
        ArrayList arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            try {
                cursor = e_().query("conditional_properties", new String[]{"app_id", "origin", "name", "value", AppMeasurementSdk.ConditionalUserProperty.ACTIVE, AppMeasurementSdk.ConditionalUserProperty.TRIGGER_EVENT_NAME, AppMeasurementSdk.ConditionalUserProperty.TRIGGER_TIMEOUT, "timed_out_event", AppMeasurementSdk.ConditionalUserProperty.CREATION_TIMESTAMP, "triggered_event", AppMeasurementSdk.ConditionalUserProperty.TRIGGERED_TIMESTAMP, AppMeasurementSdk.ConditionalUserProperty.TIME_TO_LIVE, "expired_event"}, str, strArr, null, null, "rowid", "1001");
                if (!cursor.moveToFirst()) {
                    if (cursor != null) {
                        cursor.close();
                    }
                    return arrayList;
                }
                while (true) {
                    if (arrayList.size() >= 1000) {
                        break;
                    }
                    String string = cursor.getString(0);
                    String string2 = cursor.getString(1);
                    String string3 = cursor.getString(2);
                    Object zza2 = zza(cursor, 3);
                    boolean z = cursor.getInt(4) != 0;
                    String string4 = cursor.getString(5);
                    long j = cursor.getLong(6);
                    zzbf zzbfVar = (zzbf) g_().zza(cursor.getBlob(7), zzbf.CREATOR);
                    arrayList.add(new zzae(string, string2, new zzon(string3, cursor.getLong(10), zza2, string2), cursor.getLong(8), z, string4, zzbfVar, j, (zzbf) g_().zza(cursor.getBlob(9), zzbf.CREATOR), cursor.getLong(11), (zzbf) g_().zza(cursor.getBlob(12), zzbf.CREATOR)));
                    if (!cursor.moveToNext()) {
                        break;
                    }
                }
                if (cursor != null) {
                    cursor.close();
                }
                return arrayList;
            } catch (SQLiteException e) {
                zzj().zzg().zza("Error querying conditional user property value", e);
                List<zzae> emptyList = Collections.emptyList();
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

    public final List<zzno> zzk(String str) {
        Preconditions.checkNotEmpty(str);
        zzt();
        zzal();
        ArrayList arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            try {
                cursor = e_().query("trigger_uris", new String[]{"trigger_uri", "timestamp_millis", "source"}, "app_id=?", new String[]{str}, null, null, "rowid", null);
                if (!cursor.moveToFirst()) {
                    if (cursor != null) {
                        cursor.close();
                    }
                    return arrayList;
                }
                do {
                    String string = cursor.getString(0);
                    if (string == null) {
                        string = "";
                    }
                    arrayList.add(new zzno(string, cursor.getLong(1), cursor.getInt(2)));
                } while (cursor.moveToNext());
                if (cursor != null) {
                    cursor.close();
                }
                return arrayList;
            } catch (SQLiteException e) {
                zzj().zzg().zza("Error querying trigger uris. appId", zzgo.zza(str), e);
                List<zzno> emptyList = Collections.emptyList();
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

    public final List<zzop> zzl(String str) {
        Preconditions.checkNotEmpty(str);
        zzt();
        zzal();
        ArrayList arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            try {
                cursor = e_().query("user_attributes", new String[]{"name", "origin", "set_timestamp", "value"}, "app_id=?", new String[]{str}, null, null, "rowid", "1000");
                if (!cursor.moveToFirst()) {
                    if (cursor != null) {
                        cursor.close();
                    }
                    return arrayList;
                }
                do {
                    String string = cursor.getString(0);
                    String string2 = cursor.getString(1);
                    if (string2 == null) {
                        string2 = "";
                    }
                    String str2 = string2;
                    long j = cursor.getLong(2);
                    Object zza2 = zza(cursor, 3);
                    if (zza2 == null) {
                        zzj().zzg().zza("Read invalid user property value, ignoring it. appId", zzgo.zza(str));
                    } else {
                        arrayList.add(new zzop(str, str2, string, j, zza2));
                    }
                } while (cursor.moveToNext());
                if (cursor != null) {
                    cursor.close();
                }
                return arrayList;
            } catch (SQLiteException e) {
                zzj().zzg().zza("Error querying user properties. appId", zzgo.zza(str), e);
                List<zzop> emptyList = Collections.emptyList();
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

    /* JADX WARN: Code restructure failed: missing block: B:47:0x0099, code lost:
    
        zzj().zzg().zza("Read more than the max allowed user properties, ignoring excess", 1000);
     */
    /* JADX WARN: Removed duplicated region for block: B:40:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0126  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List<zzop> zzb(String str, String str2, String str3) {
        String str4;
        Preconditions.checkNotEmpty(str);
        zzt();
        zzal();
        ArrayList arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            try {
                try {
                    ArrayList arrayList2 = new ArrayList(3);
                    try {
                        arrayList2.add(str);
                        StringBuilder sb = new StringBuilder("app_id=?");
                        if (TextUtils.isEmpty(str2)) {
                            str4 = str2;
                        } else {
                            str4 = str2;
                            try {
                                arrayList2.add(str4);
                                sb.append(" and origin=?");
                            } catch (SQLiteException e) {
                                e = e;
                                zzj().zzg().zza("(2)Error querying user properties", zzgo.zza(str), str4, e);
                                List<zzop> emptyList = Collections.emptyList();
                                if (cursor != null) {
                                }
                                return emptyList;
                            }
                        }
                        if (!TextUtils.isEmpty(str3)) {
                            arrayList2.add(str3 + "*");
                            sb.append(" and name glob ?");
                        }
                        cursor = e_().query("user_attributes", new String[]{"name", "set_timestamp", "value", "origin"}, sb.toString(), (String[]) arrayList2.toArray(new String[arrayList2.size()]), null, null, "rowid", "1001");
                        if (!cursor.moveToFirst()) {
                            if (cursor != null) {
                                cursor.close();
                            }
                            return arrayList;
                        }
                        while (true) {
                            if (arrayList.size() >= 1000) {
                                break;
                            }
                            String string = cursor.getString(0);
                            long j = cursor.getLong(1);
                            try {
                                Object zza2 = zza(cursor, 2);
                                String string2 = cursor.getString(3);
                                if (zza2 == null) {
                                    try {
                                        zzj().zzg().zza("(2)Read invalid user property value, ignoring it", zzgo.zza(str), string2, str3);
                                    } catch (SQLiteException e2) {
                                        e = e2;
                                        str4 = string2;
                                        zzj().zzg().zza("(2)Error querying user properties", zzgo.zza(str), str4, e);
                                        List<zzop> emptyList2 = Collections.emptyList();
                                        if (cursor != null) {
                                        }
                                        return emptyList2;
                                    }
                                } else {
                                    arrayList.add(new zzop(str, string2, string, j, zza2));
                                }
                                if (!cursor.moveToNext()) {
                                    break;
                                }
                                str4 = string2;
                            } catch (SQLiteException e3) {
                                e = e3;
                            }
                        }
                        if (cursor != null) {
                            cursor.close();
                        }
                        return arrayList;
                    } catch (SQLiteException e4) {
                        e = e4;
                        str4 = str2;
                        zzj().zzg().zza("(2)Error querying user properties", zzgo.zza(str), str4, e);
                        List<zzop> emptyList22 = Collections.emptyList();
                        if (cursor != null) {
                            cursor.close();
                        }
                        return emptyList22;
                    }
                } catch (Throwable th) {
                    th = th;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            } catch (SQLiteException e5) {
                e = e5;
            }
        } catch (Throwable th2) {
            th = th2;
            if (cursor != null) {
            }
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Map<Integer, zzfy.zzm> zzm(String str) {
        zzal();
        zzt();
        Preconditions.checkNotEmpty(str);
        Cursor cursor = null;
        try {
            try {
                Cursor query = e_().query("audience_filter_values", new String[]{"audience_id", "current_results"}, "app_id=?", new String[]{str}, null, null, null);
                if (!query.moveToFirst()) {
                    Map<Integer, zzfy.zzm> emptyMap = Collections.emptyMap();
                    if (query != null) {
                        query.close();
                    }
                    return emptyMap;
                }
                ArrayMap arrayMap = new ArrayMap();
                do {
                    int i = query.getInt(0);
                    try {
                        arrayMap.put(Integer.valueOf(i), (zzfy.zzm) ((com.google.android.gms.internal.measurement.zzjt) ((zzfy.zzm.zza) zzoo.zza(zzfy.zzm.zze(), query.getBlob(1))).zzai()));
                    } catch (IOException e) {
                        zzj().zzg().zza("Failed to merge filter results. appId, audienceId, error", zzgo.zza(str), Integer.valueOf(i), e);
                    }
                } while (query.moveToNext());
                if (query != null) {
                    query.close();
                }
                return arrayMap;
            } catch (SQLiteException e2) {
                zzj().zzg().zza("Database error querying filter results. appId", zzgo.zza(str), e2);
                Map<Integer, zzfy.zzm> emptyMap2 = Collections.emptyMap();
                if (0 != 0) {
                    cursor.close();
                }
                return emptyMap2;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Map<Integer, List<zzfo.zzb>> zzn(String str) {
        Preconditions.checkNotEmpty(str);
        ArrayMap arrayMap = new ArrayMap();
        Cursor cursor = null;
        try {
            try {
                Cursor query = e_().query("event_filters", new String[]{"audience_id", "data"}, "app_id=?", new String[]{str}, null, null, null);
                if (!query.moveToFirst()) {
                    Map<Integer, List<zzfo.zzb>> emptyMap = Collections.emptyMap();
                    if (query != null) {
                        query.close();
                    }
                    return emptyMap;
                }
                do {
                    try {
                        zzfo.zzb zzbVar = (zzfo.zzb) ((com.google.android.gms.internal.measurement.zzjt) ((zzfo.zzb.zza) zzoo.zza(zzfo.zzb.zzc(), query.getBlob(1))).zzai());
                        if (zzbVar.zzk()) {
                            int i = query.getInt(0);
                            List list = (List) arrayMap.get(Integer.valueOf(i));
                            if (list == null) {
                                list = new ArrayList();
                                arrayMap.put(Integer.valueOf(i), list);
                            }
                            list.add(zzbVar);
                        }
                    } catch (IOException e) {
                        zzj().zzg().zza("Failed to merge filter. appId", zzgo.zza(str), e);
                    }
                } while (query.moveToNext());
                if (query != null) {
                    query.close();
                }
                return arrayMap;
            } catch (Throwable th) {
                if (0 != 0) {
                    cursor.close();
                }
                throw th;
            }
        } catch (SQLiteException e2) {
            zzj().zzg().zza("Database error querying filters. appId", zzgo.zza(str), e2);
            Map<Integer, List<zzfo.zzb>> emptyMap2 = Collections.emptyMap();
            if (0 != 0) {
                cursor.close();
            }
            return emptyMap2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Map<Integer, List<zzfo.zzb>> zzf(String str, String str2) {
        zzal();
        zzt();
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        ArrayMap arrayMap = new ArrayMap();
        Cursor cursor = null;
        try {
            try {
                Cursor query = e_().query("event_filters", new String[]{"audience_id", "data"}, "app_id=? AND event_name=?", new String[]{str, str2}, null, null, null);
                if (!query.moveToFirst()) {
                    Map<Integer, List<zzfo.zzb>> emptyMap = Collections.emptyMap();
                    if (query != null) {
                        query.close();
                    }
                    return emptyMap;
                }
                do {
                    try {
                        zzfo.zzb zzbVar = (zzfo.zzb) ((com.google.android.gms.internal.measurement.zzjt) ((zzfo.zzb.zza) zzoo.zza(zzfo.zzb.zzc(), query.getBlob(1))).zzai());
                        int i = query.getInt(0);
                        List list = (List) arrayMap.get(Integer.valueOf(i));
                        if (list == null) {
                            list = new ArrayList();
                            arrayMap.put(Integer.valueOf(i), list);
                        }
                        list.add(zzbVar);
                    } catch (IOException e) {
                        zzj().zzg().zza("Failed to merge filter. appId", zzgo.zza(str), e);
                    }
                } while (query.moveToNext());
                if (query != null) {
                    query.close();
                }
                return arrayMap;
            } catch (Throwable th) {
                if (0 != 0) {
                    cursor.close();
                }
                throw th;
            }
        } catch (SQLiteException e2) {
            zzj().zzg().zza("Database error querying filters. appId", zzgo.zza(str), e2);
            Map<Integer, List<zzfo.zzb>> emptyMap2 = Collections.emptyMap();
            if (0 != 0) {
                cursor.close();
            }
            return emptyMap2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Map<Integer, List<zzfo.zze>> zzg(String str, String str2) {
        zzal();
        zzt();
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        ArrayMap arrayMap = new ArrayMap();
        Cursor cursor = null;
        try {
            try {
                Cursor query = e_().query("property_filters", new String[]{"audience_id", "data"}, "app_id=? AND property_name=?", new String[]{str, str2}, null, null, null);
                if (!query.moveToFirst()) {
                    Map<Integer, List<zzfo.zze>> emptyMap = Collections.emptyMap();
                    if (query != null) {
                        query.close();
                    }
                    return emptyMap;
                }
                do {
                    try {
                        zzfo.zze zzeVar = (zzfo.zze) ((com.google.android.gms.internal.measurement.zzjt) ((zzfo.zze.zza) zzoo.zza(zzfo.zze.zzc(), query.getBlob(1))).zzai());
                        int i = query.getInt(0);
                        List list = (List) arrayMap.get(Integer.valueOf(i));
                        if (list == null) {
                            list = new ArrayList();
                            arrayMap.put(Integer.valueOf(i), list);
                        }
                        list.add(zzeVar);
                    } catch (IOException e) {
                        zzj().zzg().zza("Failed to merge filter", zzgo.zza(str), e);
                    }
                } while (query.moveToNext());
                if (query != null) {
                    query.close();
                }
                return arrayMap;
            } catch (Throwable th) {
                if (0 != 0) {
                    cursor.close();
                }
                throw th;
            }
        } catch (SQLiteException e2) {
            zzj().zzg().zza("Database error querying filters. appId", zzgo.zza(str), e2);
            Map<Integer, List<zzfo.zze>> emptyMap2 = Collections.emptyMap();
            if (0 != 0) {
                cursor.close();
            }
            return emptyMap2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Map<Integer, List<Integer>> zzo(String str) {
        zzal();
        zzt();
        Preconditions.checkNotEmpty(str);
        ArrayMap arrayMap = new ArrayMap();
        Cursor cursor = null;
        try {
            try {
                Cursor rawQuery = e_().rawQuery("select audience_id, filter_id from event_filters where app_id = ? and session_scoped = 1 UNION select audience_id, filter_id from property_filters where app_id = ? and session_scoped = 1;", new String[]{str, str});
                if (!rawQuery.moveToFirst()) {
                    Map<Integer, List<Integer>> emptyMap = Collections.emptyMap();
                    if (rawQuery != null) {
                        rawQuery.close();
                    }
                    return emptyMap;
                }
                do {
                    int i = rawQuery.getInt(0);
                    List list = (List) arrayMap.get(Integer.valueOf(i));
                    if (list == null) {
                        list = new ArrayList();
                        arrayMap.put(Integer.valueOf(i), list);
                    }
                    list.add(Integer.valueOf(rawQuery.getInt(1)));
                } while (rawQuery.moveToNext());
                if (rawQuery != null) {
                    rawQuery.close();
                }
                return arrayMap;
            } catch (SQLiteException e) {
                zzj().zzg().zza("Database error querying scoped filters. appId", zzgo.zza(str), e);
                Map<Integer, List<Integer>> emptyMap2 = Collections.emptyMap();
                if (0 != 0) {
                    cursor.close();
                }
                return emptyMap2;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzal(zznv zznvVar) {
        super(zznvVar);
        this.zzm = new zznl(zzb());
        this.zzl = new zzat(this, zza(), "google_app_measurement.db");
    }

    public final void zza(String str, Bundle bundle) {
        Preconditions.checkNotNull(bundle);
        zzt();
        zzal();
        zzar zzarVar = new zzar(this, str);
        for (List<zzap> zza2 = zzarVar.zza(); !zza2.isEmpty(); zza2 = zzarVar.zza()) {
            for (zzap zzapVar : zza2) {
                zzoo g_ = g_();
                zzfy.zzf zzfVar = zzapVar.zzd;
                Bundle bundle2 = new Bundle();
                for (zzfy.zzh zzhVar : zzfVar.zzh()) {
                    if (zzhVar.zzj()) {
                        bundle2.putDouble(zzhVar.zzg(), zzhVar.zza());
                    } else if (zzhVar.zzk()) {
                        bundle2.putFloat(zzhVar.zzg(), zzhVar.zzb());
                    } else if (zzhVar.zzl()) {
                        bundle2.putLong(zzhVar.zzg(), zzhVar.zzd());
                    } else if (zzhVar.zzn()) {
                        bundle2.putString(zzhVar.zzg(), zzhVar.zzh());
                    } else if (!zzhVar.zzi().isEmpty()) {
                        bundle2.putParcelableArray(zzhVar.zzg(), zzoo.zzb(zzhVar.zzi()));
                    } else {
                        g_.zzj().zzg().zza("Unexpected parameter type for parameter", zzhVar);
                    }
                }
                String string = bundle2.getString("_o");
                bundle2.remove("_o");
                String zzg = zzfVar.zzg();
                if (string == null) {
                    string = "";
                }
                zzgs zzgsVar = new zzgs(zzg, string, bundle2, zzfVar.zzd());
                zzq().zza(zzgsVar.zzc, bundle);
                zza(zzapVar.zza, new zzbc(this.zzu, zzgsVar.zzb, str, zzapVar.zzd.zzg(), zzapVar.zzd.zzd(), zzapVar.zzd.zzc(), zzgsVar.zzc), zzapVar.zzb, zzapVar.zzc);
            }
        }
    }

    public final void zzp() {
        zzal();
        e_().beginTransaction();
    }

    public final void zzp(String str) {
        zzt();
        zzal();
        try {
            e_().execSQL("delete from default_event_params where app_id=?", new String[]{str});
        } catch (SQLiteException e) {
            zzj().zzg().zza("Error clearing default event params", e);
        }
    }

    private final void zzi(String str, String str2) {
        Preconditions.checkNotEmpty(str2);
        zzt();
        zzal();
        try {
            e_().delete(str, "app_id=?", new String[]{str2});
        } catch (SQLiteException e) {
            zzj().zzg().zza("Error deleting snapshot. appId", zzgo.zza(str2), e);
        }
    }

    public final void zzq(String str) {
        zzbb zzd2;
        zzi("events_snapshot", str);
        Cursor cursor = null;
        try {
            try {
                cursor = e_().query("events", (String[]) Collections.singletonList("name").toArray(new String[0]), "app_id=?", new String[]{str}, null, null, null);
                if (!cursor.moveToFirst()) {
                    if (cursor != null) {
                        cursor.close();
                        return;
                    }
                    return;
                }
                do {
                    String string = cursor.getString(0);
                    if (string != null && (zzd2 = zzd(str, string)) != null) {
                        zza("events_snapshot", zzd2);
                    }
                } while (cursor.moveToNext());
                if (cursor != null) {
                    cursor.close();
                }
            } catch (SQLiteException e) {
                zzj().zzg().zza("Error creating snapshot. appId", zzgo.zza(str), e);
                if (cursor != null) {
                    cursor.close();
                }
            }
        } catch (Throwable th) {
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
    }

    public final void zzu() {
        zzal();
        e_().endTransaction();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zza(List<Long> list) {
        zzt();
        zzal();
        Preconditions.checkNotNull(list);
        Preconditions.checkNotZero(list.size());
        if (zzaa()) {
            String str = "(" + TextUtils.join(LogWriteConstants.SPLIT, list) + ")";
            if (zzb("SELECT COUNT(1) FROM queue WHERE rowid IN " + str + " AND retry_count =  2147483647 LIMIT 1", (String[]) null) > 0) {
                zzj().zzu().zza("The number of upload retries exceeds the limit. Will remain unchanged.");
            }
            try {
                e_().execSQL("UPDATE queue SET retry_count = IFNULL(retry_count, 0) + 1 WHERE rowid IN " + str + " AND (retry_count IS NULL OR retry_count < 2147483647)");
            } catch (SQLiteException e) {
                zzj().zzg().zza("Error incrementing retry count. error", e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zza(Long l) {
        zzt();
        zzal();
        Preconditions.checkNotNull(l);
        if ((!zzpu.zza() || zze().zza(zzbh.zzcb)) && zzaa()) {
            if (zzb("SELECT COUNT(1) FROM upload_queue WHERE rowid = " + l + " AND retry_count =  2147483647 LIMIT 1", (String[]) null) > 0) {
                zzj().zzu().zza("The number of upload retries exceeds the limit. Will remain unchanged.");
            }
            try {
                e_().execSQL("UPDATE upload_queue SET retry_count = retry_count + 1 WHERE rowid = " + l + " AND retry_count < 2147483647");
            } catch (SQLiteException e) {
                zzj().zzg().zza("Error incrementing retry count. error", e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzv() {
        int delete;
        zzt();
        zzal();
        if (zzaa()) {
            long zza2 = zzn().zza.zza();
            long elapsedRealtime = zzb().elapsedRealtime();
            if (Math.abs(elapsedRealtime - zza2) > zzag.zzn()) {
                zzn().zza.zza(elapsedRealtime);
                zzt();
                zzal();
                if (!zzaa() || (delete = e_().delete("queue", "abs(bundle_end_timestamp - ?) > cast(? as integer)", new String[]{String.valueOf(zzb().currentTimeMillis()), String.valueOf(zzag.zzm())})) <= 0) {
                    return;
                }
                zzj().zzp().zza("Deleted stale rows. rowsDeleted", Integer.valueOf(delete));
            }
        }
    }

    public final void zzh(String str, String str2) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        zzt();
        zzal();
        try {
            e_().delete("user_attributes", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e) {
            zzj().zzg().zza("Error deleting user property. appId", zzgo.zza(str), zzi().zzc(str2), e);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x009a, code lost:
    
        if ("_v".equals(r0) != false) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00fd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zzr(String str) {
        boolean z;
        zzbb zzc2;
        ArrayList arrayList = new ArrayList(Arrays.asList("name", "lifetime_count"));
        zzbb zzd2 = zzd(str, "_f");
        zzbb zzd3 = zzd(str, "_v");
        zzi("events", str);
        boolean z2 = false;
        Cursor cursor = null;
        try {
            cursor = e_().query("events_snapshot", (String[]) arrayList.toArray(new String[0]), "app_id=?", new String[]{str}, null, null, null);
            if (!cursor.moveToFirst()) {
                if (cursor != null) {
                    cursor.close();
                }
                if (zzd2 != null) {
                    zza("events", zzd2);
                } else if (zzd3 != null) {
                    zza("events", zzd3);
                }
                zzi("events_snapshot", str);
                return;
            }
            boolean z3 = false;
            z = false;
            do {
                try {
                    String string = cursor.getString(0);
                    if (zze().zza(zzbh.zzda)) {
                        if (cursor.getLong(1) >= 1) {
                            if ("_f".equals(string)) {
                                z3 = true;
                            } else if ("_v".equals(string)) {
                                z = true;
                            }
                        }
                        if (string != null && (zzc2 = zzc("events_snapshot", str, string)) != null) {
                            zza("events", zzc2);
                        }
                    } else {
                        if (!"_f".equals(string)) {
                        }
                        z3 = true;
                        if (string != null) {
                            zza("events", zzc2);
                        }
                    }
                } catch (SQLiteException e) {
                    e = e;
                    z2 = z3;
                    try {
                        zzj().zzg().zza("Error querying snapshot. appId", zzgo.zza(str), e);
                        if (cursor != null) {
                            cursor.close();
                        }
                        if (!z2 && zzd2 != null) {
                            zza("events", zzd2);
                        } else if (!z && zzd3 != null) {
                            zza("events", zzd3);
                        }
                        zzi("events_snapshot", str);
                        return;
                    } catch (Throwable th) {
                        th = th;
                        if (cursor != null) {
                            cursor.close();
                        }
                        if (z2 && zzd2 != null) {
                            zza("events", zzd2);
                        } else if (!z && zzd3 != null) {
                            zza("events", zzd3);
                        }
                        zzi("events_snapshot", str);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    z2 = z3;
                    if (cursor != null) {
                    }
                    if (z2) {
                    }
                    if (!z) {
                        zza("events", zzd3);
                    }
                    zzi("events_snapshot", str);
                    throw th;
                }
            } while (cursor.moveToNext());
            if (cursor != null) {
                cursor.close();
            }
            if (!z3 && zzd2 != null) {
                zza("events", zzd2);
            } else if (!z && zzd3 != null) {
                zza("events", zzd3);
            }
            zzi("events_snapshot", str);
        } catch (SQLiteException e2) {
            e = e2;
            z = false;
        } catch (Throwable th3) {
            th = th3;
            z = false;
        }
    }

    private static void zza(ContentValues contentValues, String str, Object obj) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(obj);
        if (obj instanceof String) {
            contentValues.put(str, (String) obj);
        } else if (obj instanceof Long) {
            contentValues.put(str, (Long) obj);
        } else {
            if (obj instanceof Double) {
                contentValues.put(str, (Double) obj);
                return;
            }
            throw new IllegalArgumentException("Invalid value type");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zza(String str, List<zzfo.zza> list) {
        boolean z;
        boolean z2;
        Preconditions.checkNotNull(list);
        for (int i = 0; i < list.size(); i++) {
            zzfo.zza.C0062zza zzcd = list.get(i).zzcd();
            if (zzcd.zza() != 0) {
                for (int i2 = 0; i2 < zzcd.zza(); i2++) {
                    zzfo.zzb.zza zzcd2 = zzcd.zza(i2).zzcd();
                    zzfo.zzb.zza zzaVar = (zzfo.zzb.zza) ((zzjt.zzb) zzcd2.clone());
                    String zzb2 = zzji.zzb(zzcd2.zzb());
                    if (zzb2 != null) {
                        zzaVar.zza(zzb2);
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    for (int i3 = 0; i3 < zzcd2.zza(); i3++) {
                        zzfo.zzc zza2 = zzcd2.zza(i3);
                        String zza3 = zzjk.zza(zza2.zze());
                        if (zza3 != null) {
                            zzaVar.zza(i3, (zzfo.zzc) ((com.google.android.gms.internal.measurement.zzjt) zza2.zzcd().zza(zza3).zzai()));
                            z2 = true;
                        }
                    }
                    if (z2) {
                        zzcd = zzcd.zza(i2, zzaVar);
                        list.set(i, (zzfo.zza) ((com.google.android.gms.internal.measurement.zzjt) zzcd.zzai()));
                    }
                }
            }
            if (zzcd.zzb() != 0) {
                for (int i4 = 0; i4 < zzcd.zzb(); i4++) {
                    zzfo.zze zzb3 = zzcd.zzb(i4);
                    String zza4 = zzjj.zza(zzb3.zze());
                    if (zza4 != null) {
                        zzcd = zzcd.zza(i4, zzb3.zzcd().zza(zza4));
                        list.set(i, (zzfo.zza) ((com.google.android.gms.internal.measurement.zzjt) zzcd.zzai()));
                    }
                }
            }
        }
        zzal();
        zzt();
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(list);
        SQLiteDatabase e_ = e_();
        e_.beginTransaction();
        try {
            zzal();
            zzt();
            Preconditions.checkNotEmpty(str);
            SQLiteDatabase e_2 = e_();
            e_2.delete("property_filters", "app_id=?", new String[]{str});
            e_2.delete("event_filters", "app_id=?", new String[]{str});
            for (zzfo.zza zzaVar2 : list) {
                zzal();
                zzt();
                Preconditions.checkNotEmpty(str);
                Preconditions.checkNotNull(zzaVar2);
                if (!zzaVar2.zzg()) {
                    zzj().zzu().zza("Audience with no ID. appId", zzgo.zza(str));
                } else {
                    int zza5 = zzaVar2.zza();
                    Iterator<zzfo.zzb> it = zzaVar2.zze().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (!it.next().zzl()) {
                                zzj().zzu().zza("Event filter with no ID. Audience definition ignored. appId, audienceId", zzgo.zza(str), Integer.valueOf(zza5));
                                break;
                            }
                        } else {
                            Iterator<zzfo.zze> it2 = zzaVar2.zzf().iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    if (!it2.next().zzi()) {
                                        zzj().zzu().zza("Property filter with no ID. Audience definition ignored. appId, audienceId", zzgo.zza(str), Integer.valueOf(zza5));
                                        break;
                                    }
                                } else {
                                    Iterator<zzfo.zzb> it3 = zzaVar2.zze().iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            if (!zza(str, zza5, it3.next())) {
                                                z = false;
                                                break;
                                            }
                                        } else {
                                            z = true;
                                            break;
                                        }
                                    }
                                    if (z) {
                                        Iterator<zzfo.zze> it4 = zzaVar2.zzf().iterator();
                                        while (true) {
                                            if (it4.hasNext()) {
                                                if (!zza(str, zza5, it4.next())) {
                                                    z = false;
                                                    break;
                                                }
                                            } else {
                                                break;
                                            }
                                        }
                                    }
                                    if (!z) {
                                        zzal();
                                        zzt();
                                        Preconditions.checkNotEmpty(str);
                                        SQLiteDatabase e_3 = e_();
                                        e_3.delete("property_filters", "app_id=? and audience_id=?", new String[]{str, String.valueOf(zza5)});
                                        e_3.delete("event_filters", "app_id=? and audience_id=?", new String[]{str, String.valueOf(zza5)});
                                    }
                                }
                            }
                        }
                    }
                }
            }
            ArrayList arrayList = new ArrayList();
            for (zzfo.zza zzaVar3 : list) {
                arrayList.add(zzaVar3.zzg() ? Integer.valueOf(zzaVar3.zza()) : null);
            }
            zzb(str, arrayList);
            e_.setTransactionSuccessful();
        } finally {
            e_.endTransaction();
        }
    }

    public final void zzw() {
        zzal();
        e_().setTransactionSuccessful();
    }

    /* JADX WARN: Code restructure failed: missing block: B:74:0x0043, code lost:
    
        if (r7.zzg.zzb(r0).zza(com.google.android.gms.measurement.internal.zzje.zza.ANALYTICS_STORAGE) != false) goto L10;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x02d9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zza(zzg zzgVar, boolean z, boolean z2) {
        List<String> zzan;
        SQLiteDatabase e_;
        Preconditions.checkNotNull(zzgVar);
        zzt();
        zzal();
        String zzac = zzgVar.zzac();
        Preconditions.checkNotNull(zzac);
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", zzac);
        try {
            if (com.google.android.gms.internal.measurement.zznm.zza() && zze().zza(zzbh.zzcy)) {
                if (z) {
                    contentValues.put("app_instance_id", (String) null);
                }
                contentValues.put("gmp_app_id", zzgVar.zzah());
                if (com.google.android.gms.internal.measurement.zznm.zza() || !zze().zza(zzbh.zzcy) || this.zzg.zzb(zzac).zza(zzje.zza.AD_STORAGE)) {
                    contentValues.put("resettable_device_id_hash", zzgVar.zzaj());
                }
                contentValues.put("last_bundle_index", Long.valueOf(zzgVar.zzt()));
                contentValues.put("last_bundle_start_timestamp", Long.valueOf(zzgVar.zzu()));
                contentValues.put("last_bundle_end_timestamp", Long.valueOf(zzgVar.zzs()));
                contentValues.put("app_version", zzgVar.zzaf());
                contentValues.put("app_store", zzgVar.zzae());
                contentValues.put("gmp_version", Long.valueOf(zzgVar.zzq()));
                contentValues.put("dev_cert_hash", Long.valueOf(zzgVar.zzn()));
                contentValues.put("measurement_enabled", Boolean.valueOf(zzgVar.zzar()));
                contentValues.put("day", Long.valueOf(zzgVar.zzm()));
                contentValues.put("daily_public_events_count", Long.valueOf(zzgVar.zzk()));
                contentValues.put("daily_events_count", Long.valueOf(zzgVar.zzj()));
                contentValues.put("daily_conversions_count", Long.valueOf(zzgVar.zzh()));
                contentValues.put("config_fetched_time", Long.valueOf(zzgVar.zzg()));
                contentValues.put("failed_config_fetch_time", Long.valueOf(zzgVar.zzp()));
                contentValues.put("app_version_int", Long.valueOf(zzgVar.zze()));
                contentValues.put("firebase_instance_id", zzgVar.zzag());
                contentValues.put("daily_error_events_count", Long.valueOf(zzgVar.zzi()));
                contentValues.put("daily_realtime_events_count", Long.valueOf(zzgVar.zzl()));
                contentValues.put("health_monitor_sample", zzgVar.zzai());
                contentValues.put(b.f, Long.valueOf(zzgVar.zzd()));
                contentValues.put("adid_reporting_enabled", Boolean.valueOf(zzgVar.zzaq()));
                contentValues.put("admob_app_id", zzgVar.zzaa());
                contentValues.put("dynamite_version", Long.valueOf(zzgVar.zzo()));
                if (com.google.android.gms.internal.measurement.zznm.zza() || !zze().zza(zzbh.zzcy) || this.zzg.zzb(zzac).zza(zzje.zza.ANALYTICS_STORAGE)) {
                    contentValues.put("session_stitching_token", zzgVar.zzal());
                }
                contentValues.put("sgtm_upload_enabled", Boolean.valueOf(zzgVar.zzat()));
                contentValues.put("target_os_version", Long.valueOf(zzgVar.zzw()));
                contentValues.put("session_stitching_token_hash", Long.valueOf(zzgVar.zzv()));
                if (zzpn.zza() && zze().zze(zzac, zzbh.zzch)) {
                    contentValues.put("ad_services_version", Integer.valueOf(zzgVar.zza()));
                    contentValues.put("attribution_eligibility_status", Long.valueOf(zzgVar.zzf()));
                }
                contentValues.put("unmatched_first_open_without_ad_id", Boolean.valueOf(zzgVar.zzau()));
                contentValues.put("npa_metadata_value", zzgVar.zzx());
                if (zzpu.zza() && zze().zze(zzac, zzbh.zzbx)) {
                    zzq();
                    if (zzos.zzf(zzac)) {
                        contentValues.put("bundle_delivery_index", Long.valueOf(zzgVar.zzr()));
                    }
                }
                if (zzpu.zza() && zze().zze(zzac, zzbh.zzby)) {
                    contentValues.put("sgtm_preview_key", zzgVar.zzam());
                }
                contentValues.put("dma_consent_state", Integer.valueOf(zzgVar.zzc()));
                contentValues.put("daily_realtime_dcu_count", Integer.valueOf(zzgVar.zzb()));
                contentValues.put("serialized_npa_metadata", zzgVar.zzak());
                zzan = zzgVar.zzan();
                if (zzan != null) {
                    if (zzan.isEmpty()) {
                        zzj().zzu().zza("Safelisted events should not be an empty list. appId", zzac);
                    } else {
                        contentValues.put("safelisted_events", TextUtils.join(LogWriteConstants.SPLIT, zzan));
                    }
                }
                if (com.google.android.gms.internal.measurement.zzny.zza() && zze().zza(zzbh.zzbu) && !contentValues.containsKey("safelisted_events")) {
                    contentValues.put("safelisted_events", (String) null);
                }
                if (zze().zza(zzbh.zzcw)) {
                    contentValues.put("unmatched_pfo", zzgVar.zzy());
                    contentValues.put("unmatched_uwa", zzgVar.zzz());
                }
                if (zzov.zza() && zze().zze(zzac, zzbh.zzcu)) {
                    contentValues.put("ad_campaign_info", zzgVar.zzav());
                }
                e_ = e_();
                if (e_.update("apps", contentValues, "app_id = ?", new String[]{zzac}) == 0 || e_.insertWithOnConflict("apps", null, contentValues, 5) != -1) {
                    return;
                }
                zzj().zzg().zza("Failed to insert/update app (got -1). appId", zzgo.zza(zzac));
                return;
            }
            e_ = e_();
            if (e_.update("apps", contentValues, "app_id = ?", new String[]{zzac}) == 0) {
                return;
            } else {
                return;
            }
        } catch (SQLiteException e) {
            zzj().zzg().zza("Error storing app. appId", zzgo.zza(zzac), e);
            return;
        }
        contentValues.put("app_instance_id", zzgVar.zzad());
        contentValues.put("gmp_app_id", zzgVar.zzah());
        if (com.google.android.gms.internal.measurement.zznm.zza()) {
        }
        contentValues.put("resettable_device_id_hash", zzgVar.zzaj());
        contentValues.put("last_bundle_index", Long.valueOf(zzgVar.zzt()));
        contentValues.put("last_bundle_start_timestamp", Long.valueOf(zzgVar.zzu()));
        contentValues.put("last_bundle_end_timestamp", Long.valueOf(zzgVar.zzs()));
        contentValues.put("app_version", zzgVar.zzaf());
        contentValues.put("app_store", zzgVar.zzae());
        contentValues.put("gmp_version", Long.valueOf(zzgVar.zzq()));
        contentValues.put("dev_cert_hash", Long.valueOf(zzgVar.zzn()));
        contentValues.put("measurement_enabled", Boolean.valueOf(zzgVar.zzar()));
        contentValues.put("day", Long.valueOf(zzgVar.zzm()));
        contentValues.put("daily_public_events_count", Long.valueOf(zzgVar.zzk()));
        contentValues.put("daily_events_count", Long.valueOf(zzgVar.zzj()));
        contentValues.put("daily_conversions_count", Long.valueOf(zzgVar.zzh()));
        contentValues.put("config_fetched_time", Long.valueOf(zzgVar.zzg()));
        contentValues.put("failed_config_fetch_time", Long.valueOf(zzgVar.zzp()));
        contentValues.put("app_version_int", Long.valueOf(zzgVar.zze()));
        contentValues.put("firebase_instance_id", zzgVar.zzag());
        contentValues.put("daily_error_events_count", Long.valueOf(zzgVar.zzi()));
        contentValues.put("daily_realtime_events_count", Long.valueOf(zzgVar.zzl()));
        contentValues.put("health_monitor_sample", zzgVar.zzai());
        contentValues.put(b.f, Long.valueOf(zzgVar.zzd()));
        contentValues.put("adid_reporting_enabled", Boolean.valueOf(zzgVar.zzaq()));
        contentValues.put("admob_app_id", zzgVar.zzaa());
        contentValues.put("dynamite_version", Long.valueOf(zzgVar.zzo()));
        if (com.google.android.gms.internal.measurement.zznm.zza()) {
        }
        contentValues.put("session_stitching_token", zzgVar.zzal());
        contentValues.put("sgtm_upload_enabled", Boolean.valueOf(zzgVar.zzat()));
        contentValues.put("target_os_version", Long.valueOf(zzgVar.zzw()));
        contentValues.put("session_stitching_token_hash", Long.valueOf(zzgVar.zzv()));
        if (zzpn.zza()) {
            contentValues.put("ad_services_version", Integer.valueOf(zzgVar.zza()));
            contentValues.put("attribution_eligibility_status", Long.valueOf(zzgVar.zzf()));
        }
        contentValues.put("unmatched_first_open_without_ad_id", Boolean.valueOf(zzgVar.zzau()));
        contentValues.put("npa_metadata_value", zzgVar.zzx());
        if (zzpu.zza()) {
            zzq();
            if (zzos.zzf(zzac)) {
            }
        }
        if (zzpu.zza()) {
            contentValues.put("sgtm_preview_key", zzgVar.zzam());
        }
        contentValues.put("dma_consent_state", Integer.valueOf(zzgVar.zzc()));
        contentValues.put("daily_realtime_dcu_count", Integer.valueOf(zzgVar.zzb()));
        contentValues.put("serialized_npa_metadata", zzgVar.zzak());
        zzan = zzgVar.zzan();
        if (zzan != null) {
        }
        if (com.google.android.gms.internal.measurement.zzny.zza()) {
            contentValues.put("safelisted_events", (String) null);
        }
        if (zze().zza(zzbh.zzcw)) {
        }
        if (zzov.zza()) {
            contentValues.put("ad_campaign_info", zzgVar.zzav());
        }
    }

    public final void zza(String str, zzax zzaxVar) {
        Preconditions.checkNotNull(str);
        Preconditions.checkNotNull(zzaxVar);
        zzt();
        zzal();
        if (zze().zza(zzbh.zzcr) && zzi(str) == zzje.zza) {
            zzb(str, zzje.zza);
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("dma_consent_settings", zzaxVar.zzf());
        zza("consent_settings", "app_id", contentValues);
    }

    public final void zza(zzbb zzbbVar) {
        zza("events", zzbbVar);
    }

    private final void zza(String str, zzbb zzbbVar) {
        Preconditions.checkNotNull(zzbbVar);
        zzt();
        zzal();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", zzbbVar.zza);
        contentValues.put("name", zzbbVar.zzb);
        contentValues.put("lifetime_count", Long.valueOf(zzbbVar.zzc));
        contentValues.put("current_bundle_count", Long.valueOf(zzbbVar.zzd));
        contentValues.put("last_fire_timestamp", Long.valueOf(zzbbVar.zzf));
        contentValues.put("last_bundled_timestamp", Long.valueOf(zzbbVar.zzg));
        contentValues.put("last_bundled_day", zzbbVar.zzh);
        contentValues.put("last_sampled_complex_event_id", zzbbVar.zzi);
        contentValues.put("last_sampling_rate", zzbbVar.zzj);
        contentValues.put("current_session_count", Long.valueOf(zzbbVar.zze));
        contentValues.put("last_exempt_from_sampling", (zzbbVar.zzk == null || !zzbbVar.zzk.booleanValue()) ? null : 1L);
        try {
            if (e_().insertWithOnConflict(str, null, contentValues, 5) == -1) {
                zzj().zzg().zza("Failed to insert/update event aggregates (got -1). appId", zzgo.zza(zzbbVar.zza));
            }
        } catch (SQLiteException e) {
            zzj().zzg().zza("Error storing event aggregates. appId", zzgo.zza(zzbbVar.zza), e);
        }
    }

    private final void zza(String str, String str2, ContentValues contentValues) {
        try {
            SQLiteDatabase e_ = e_();
            if (contentValues.getAsString(str2) == null) {
                zzj().zzm().zza("Value of the primary key is not set.", zzgo.zza(str2));
                return;
            }
            if (e_.update(str, contentValues, str2 + " = ?", new String[]{r1}) == 0 && e_.insertWithOnConflict(str, null, contentValues, 5) == -1) {
                zzj().zzg().zza("Failed to insert/update table (got -1). key", zzgo.zza(str), zzgo.zza(str2));
            }
        } catch (SQLiteException e) {
            zzj().zzg().zza("Error storing into table. key", zzgo.zza(str), zzgo.zza(str2), e);
        }
    }

    public final void zza(String str, zzje zzjeVar) {
        Preconditions.checkNotNull(str);
        Preconditions.checkNotNull(zzjeVar);
        zzt();
        zzal();
        zzb(str, zzi(str));
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("storage_consent_at_bundling", zzjeVar.zzf());
        zza("consent_settings", "app_id", contentValues);
    }

    public final void zzb(String str, zzje zzjeVar) {
        Preconditions.checkNotNull(str);
        Preconditions.checkNotNull(zzjeVar);
        zzt();
        zzal();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("consent_state", zzjeVar.zzf());
        contentValues.put("consent_source", Integer.valueOf(zzjeVar.zza()));
        zza("consent_settings", "app_id", contentValues);
    }

    private final boolean zzb(String str, List<Integer> list) {
        Preconditions.checkNotEmpty(str);
        zzal();
        zzt();
        SQLiteDatabase e_ = e_();
        try {
            long zzb2 = zzb("select count(1) from audience_filter_values where app_id=?", new String[]{str});
            int max = Math.max(0, Math.min(2000, zze().zzb(str, zzbh.zzah)));
            if (zzb2 <= max) {
                return false;
            }
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < list.size(); i++) {
                Integer num = list.get(i);
                if (num == null) {
                    return false;
                }
                arrayList.add(Integer.toString(num.intValue()));
            }
            String str2 = "(" + TextUtils.join(LogWriteConstants.SPLIT, arrayList) + ")";
            StringBuilder sb = new StringBuilder("audience_id in (select audience_id from audience_filter_values where app_id=? and audience_id not in ");
            sb.append(str2);
            sb.append(" order by rowid desc limit -1 offset ?)");
            return e_.delete("audience_filter_values", sb.toString(), new String[]{str, Integer.toString(max)}) > 0;
        } catch (SQLiteException e) {
            zzj().zzg().zza("Database error querying filters. appId", zzgo.zza(str), e);
            return false;
        }
    }

    public final boolean zzx() {
        return zzb("select count(1) > 0 from raw_events", (String[]) null) != 0;
    }

    public final boolean zzy() {
        return zzb("select count(1) > 0 from queue where has_realtime = 1", (String[]) null) != 0;
    }

    public final boolean zzz() {
        return zzb("select count(1) > 0 from raw_events where realtime = 1", (String[]) null) != 0;
    }

    public final boolean zzs(String str) {
        if (zzpu.zza() && !zze().zza(zzbh.zzcb)) {
            return false;
        }
        String zzao = zzao();
        StringBuilder sb = new StringBuilder("SELECT COUNT(1) > 0 FROM upload_queue WHERE app_id=? AND NOT ");
        sb.append(zzao);
        return zzb(sb.toString(), new String[]{str}) != 0;
    }

    public final boolean zza(zzfy.zzk zzkVar, boolean z) {
        zzt();
        zzal();
        Preconditions.checkNotNull(zzkVar);
        Preconditions.checkNotEmpty(zzkVar.zzz());
        Preconditions.checkState(zzkVar.zzbj());
        zzv();
        long currentTimeMillis = zzb().currentTimeMillis();
        if (zzkVar.zzm() < currentTimeMillis - zzag.zzm() || zzkVar.zzm() > zzag.zzm() + currentTimeMillis) {
            zzj().zzu().zza("Storing bundle outside of the max uploading time span. appId, now, timestamp", zzgo.zza(zzkVar.zzz()), Long.valueOf(currentTimeMillis), Long.valueOf(zzkVar.zzm()));
        }
        try {
            byte[] zzb2 = g_().zzb(zzkVar.zzca());
            zzj().zzp().zza("Saving bundle, size", Integer.valueOf(zzb2.length));
            ContentValues contentValues = new ContentValues();
            contentValues.put("app_id", zzkVar.zzz());
            contentValues.put("bundle_end_timestamp", Long.valueOf(zzkVar.zzm()));
            contentValues.put("data", zzb2);
            contentValues.put("has_realtime", Integer.valueOf(z ? 1 : 0));
            if (zzkVar.zzbq()) {
                contentValues.put("retry_count", Integer.valueOf(zzkVar.zzg()));
            }
            try {
                if (e_().insert("queue", null, contentValues) != -1) {
                    return true;
                }
                zzj().zzg().zza("Failed to insert bundle (got -1). appId", zzgo.zza(zzkVar.zzz()));
                return false;
            } catch (SQLiteException e) {
                zzj().zzg().zza("Error storing bundle. appId", zzgo.zza(zzkVar.zzz()), e);
                return false;
            }
        } catch (IOException e2) {
            zzj().zzg().zza("Data loss. Failed to serialize bundle. appId", zzgo.zza(zzkVar.zzz()), e2);
            return false;
        }
    }

    private final boolean zza(String str, int i, zzfo.zzb zzbVar) {
        zzal();
        zzt();
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(zzbVar);
        if (zzbVar.zzf().isEmpty()) {
            zzj().zzu().zza("Event filter had no event name. Audience definition ignored. appId, audienceId, filterId", zzgo.zza(str), Integer.valueOf(i), String.valueOf(zzbVar.zzl() ? Integer.valueOf(zzbVar.zzb()) : null));
            return false;
        }
        byte[] zzca = zzbVar.zzca();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("audience_id", Integer.valueOf(i));
        contentValues.put("filter_id", zzbVar.zzl() ? Integer.valueOf(zzbVar.zzb()) : null);
        contentValues.put("event_name", zzbVar.zzf());
        contentValues.put("session_scoped", zzbVar.zzm() ? Boolean.valueOf(zzbVar.zzj()) : null);
        contentValues.put("data", zzca);
        try {
            if (e_().insertWithOnConflict("event_filters", null, contentValues, 5) != -1) {
                return true;
            }
            zzj().zzg().zza("Failed to insert event filter (got -1). appId", zzgo.zza(str));
            return true;
        } catch (SQLiteException e) {
            zzj().zzg().zza("Error storing event filter. appId", zzgo.zza(str), e);
            return false;
        }
    }

    private final boolean zza(String str, int i, zzfo.zze zzeVar) {
        zzal();
        zzt();
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(zzeVar);
        if (zzeVar.zze().isEmpty()) {
            zzj().zzu().zza("Property filter had no property name. Audience definition ignored. appId, audienceId, filterId", zzgo.zza(str), Integer.valueOf(i), String.valueOf(zzeVar.zzi() ? Integer.valueOf(zzeVar.zza()) : null));
            return false;
        }
        byte[] zzca = zzeVar.zzca();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("audience_id", Integer.valueOf(i));
        contentValues.put("filter_id", zzeVar.zzi() ? Integer.valueOf(zzeVar.zza()) : null);
        contentValues.put("property_name", zzeVar.zze());
        contentValues.put("session_scoped", zzeVar.zzj() ? Boolean.valueOf(zzeVar.zzh()) : null);
        contentValues.put("data", zzca);
        try {
            if (e_().insertWithOnConflict("property_filters", null, contentValues, 5) != -1) {
                return true;
            }
            zzj().zzg().zza("Failed to insert property filter (got -1). appId", zzgo.zza(str));
            return false;
        } catch (SQLiteException e) {
            zzj().zzg().zza("Error storing property filter. appId", zzgo.zza(str), e);
            return false;
        }
    }

    public final boolean zza(zzbc zzbcVar, long j, boolean z) {
        zzt();
        zzal();
        Preconditions.checkNotNull(zzbcVar);
        Preconditions.checkNotEmpty(zzbcVar.zza);
        byte[] zzca = g_().zza(zzbcVar).zzca();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", zzbcVar.zza);
        contentValues.put("name", zzbcVar.zzb);
        contentValues.put("timestamp", Long.valueOf(zzbcVar.zzd));
        contentValues.put("metadata_fingerprint", Long.valueOf(j));
        contentValues.put("data", zzca);
        contentValues.put("realtime", Integer.valueOf(z ? 1 : 0));
        try {
            if (e_().insert("raw_events", null, contentValues) != -1) {
                return true;
            }
            zzj().zzg().zza("Failed to insert raw event (got -1). appId", zzgo.zza(zzbcVar.zza));
            return false;
        } catch (SQLiteException e) {
            zzj().zzg().zza("Error storing raw event. appId", zzgo.zza(zzbcVar.zza), e);
            return false;
        }
    }

    public final boolean zza(String str, zzno zznoVar) {
        zzt();
        zzal();
        Preconditions.checkNotNull(zznoVar);
        Preconditions.checkNotEmpty(str);
        long currentTimeMillis = zzb().currentTimeMillis();
        if (zznoVar.zzb < currentTimeMillis - zzbh.zzbh.zza(null).longValue() || zznoVar.zzb > zzbh.zzbh.zza(null).longValue() + currentTimeMillis) {
            zzj().zzu().zza("Storing trigger URI outside of the max retention time span. appId, now, timestamp", zzgo.zza(str), Long.valueOf(currentTimeMillis), Long.valueOf(zznoVar.zzb));
        }
        zzj().zzp().zza("Saving trigger URI");
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("trigger_uri", zznoVar.zza);
        contentValues.put("source", Integer.valueOf(zznoVar.zzc));
        contentValues.put("timestamp_millis", Long.valueOf(zznoVar.zzb));
        try {
            if (e_().insert("trigger_uris", null, contentValues) != -1) {
                return true;
            }
            zzj().zzg().zza("Failed to insert trigger URI (got -1). appId", zzgo.zza(str));
            return false;
        } catch (SQLiteException e) {
            zzj().zzg().zza("Error storing trigger URI. appId", zzgo.zza(str), e);
            return false;
        }
    }

    public final boolean zza(String str, zzfy.zzj zzjVar, String str2, Map<String, String> map, zznt zzntVar) {
        int delete;
        zzt();
        zzal();
        Preconditions.checkNotNull(zzjVar);
        Preconditions.checkNotEmpty(str);
        if (zzpu.zza() && !zze().zza(zzbh.zzcb)) {
            return false;
        }
        zzt();
        zzal();
        if (zzaa()) {
            long zza2 = zzn().zzb.zza();
            long elapsedRealtime = zzb().elapsedRealtime();
            if (Math.abs(elapsedRealtime - zza2) > zzag.zzn()) {
                zzn().zzb.zza(elapsedRealtime);
                zzt();
                zzal();
                if (zzaa() && (delete = e_().delete("upload_queue", zzao(), new String[0])) > 0) {
                    zzj().zzp().zza("Deleted stale MeasurementBatch rows from upload_queue. rowsDeleted", Integer.valueOf(delete));
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            arrayList.add(entry.getKey() + ContainerUtils.KEY_VALUE_DELIMITER + entry.getValue());
        }
        byte[] zzca = zzjVar.zzca();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("measurement_batch", zzca);
        contentValues.put("upload_uri", str2);
        StringBuilder sb = new StringBuilder();
        int size = arrayList.size();
        if (size > 0) {
            sb.append((CharSequence) arrayList.get(0));
            int i = 1;
            while (i < size) {
                sb.append((CharSequence) "\r\n");
                Object obj = arrayList.get(i);
                i++;
                sb.append((CharSequence) obj);
            }
        }
        contentValues.put("upload_headers", sb.toString());
        contentValues.put("upload_type", Integer.valueOf(zzntVar.zza()));
        contentValues.put(AppMeasurementSdk.ConditionalUserProperty.CREATION_TIMESTAMP, Long.valueOf(zzb().currentTimeMillis()));
        contentValues.put("retry_count", (Integer) 0);
        try {
            if (e_().insert("upload_queue", null, contentValues) != -1) {
                return true;
            }
            zzj().zzg().zza("Failed to insert MeasurementBatch (got -1) to upload_queue. appId", str);
            return false;
        } catch (SQLiteException e) {
            zzj().zzg().zza("Error storing MeasurementBatch to upload_queue. appId", str, e);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final boolean zzaa() {
        return zza().getDatabasePath("google_app_measurement.db").exists();
    }

    public final boolean zza(String str, Long l, long j, zzfy.zzf zzfVar) {
        zzt();
        zzal();
        Preconditions.checkNotNull(zzfVar);
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(l);
        byte[] zzca = zzfVar.zzca();
        zzj().zzp().zza("Saving complex main event, appId, data size", zzi().zza(str), Integer.valueOf(zzca.length));
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("event_id", l);
        contentValues.put("children_to_process", Long.valueOf(j));
        contentValues.put("main_event", zzca);
        try {
            if (e_().insertWithOnConflict("main_event_params", null, contentValues, 5) != -1) {
                return true;
            }
            zzj().zzg().zza("Failed to insert complex main event (got -1). appId", zzgo.zza(str));
            return false;
        } catch (SQLiteException e) {
            zzj().zzg().zza("Error storing complex main event. appId", zzgo.zza(str), e);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean zzt(String str) {
        boolean z;
        boolean z2;
        Cursor cursor = null;
        try {
            try {
                cursor = e_().rawQuery("select timestamp from raw_events where app_id=? and name = '_f' limit 1;", new String[]{str});
            } catch (SQLiteException e) {
                e = e;
                z = false;
            }
            if (!cursor.moveToFirst()) {
                return false;
            }
            z = zzb().currentTimeMillis() < cursor.getLong(0) + DefaultUserEventsConfig.MAX_DELAY_IN_MILLIS_UNTIL_UPLOAD;
            try {
                z2 = zza("select count(*) from raw_events where app_id=? and name not like '!_%' escape '!' limit 1;", new String[]{str}, 0L) > 0;
                if (cursor != null) {
                    cursor.close();
                }
            } catch (SQLiteException e2) {
                e = e2;
                zzj().zzg().zza("Error checking backfill conditions", e);
                if (cursor != null) {
                    cursor.close();
                }
                z2 = false;
                if (z) {
                }
            }
            return (z || z2) ? false : true;
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
    }

    public final boolean zza(zzae zzaeVar) {
        Preconditions.checkNotNull(zzaeVar);
        zzt();
        zzal();
        String str = zzaeVar.zza;
        Preconditions.checkNotNull(str);
        if (zze(str, zzaeVar.zzc.zza) == null && zzb("SELECT COUNT(1) FROM conditional_properties WHERE app_id=?", new String[]{str}) >= 1000) {
            return false;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("origin", zzaeVar.zzb);
        contentValues.put("name", zzaeVar.zzc.zza);
        zza(contentValues, "value", Preconditions.checkNotNull(zzaeVar.zzc.zza()));
        contentValues.put(AppMeasurementSdk.ConditionalUserProperty.ACTIVE, Boolean.valueOf(zzaeVar.zze));
        contentValues.put(AppMeasurementSdk.ConditionalUserProperty.TRIGGER_EVENT_NAME, zzaeVar.zzf);
        contentValues.put(AppMeasurementSdk.ConditionalUserProperty.TRIGGER_TIMEOUT, Long.valueOf(zzaeVar.zzh));
        zzq();
        contentValues.put("timed_out_event", zzos.zza((Parcelable) zzaeVar.zzg));
        contentValues.put(AppMeasurementSdk.ConditionalUserProperty.CREATION_TIMESTAMP, Long.valueOf(zzaeVar.zzd));
        zzq();
        contentValues.put("triggered_event", zzos.zza((Parcelable) zzaeVar.zzi));
        contentValues.put(AppMeasurementSdk.ConditionalUserProperty.TRIGGERED_TIMESTAMP, Long.valueOf(zzaeVar.zzc.zzb));
        contentValues.put(AppMeasurementSdk.ConditionalUserProperty.TIME_TO_LIVE, Long.valueOf(zzaeVar.zzj));
        zzq();
        contentValues.put("expired_event", zzos.zza((Parcelable) zzaeVar.zzk));
        try {
            if (e_().insertWithOnConflict("conditional_properties", null, contentValues, 5) != -1) {
                return true;
            }
            zzj().zzg().zza("Failed to insert/update conditional user property (got -1)", zzgo.zza(str));
            return true;
        } catch (SQLiteException e) {
            zzj().zzg().zza("Error storing conditional user property", zzgo.zza(str), e);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean zzb(String str, Bundle bundle) {
        zzt();
        zzal();
        byte[] zzca = g_().zza(new zzbc(this.zzu, "", str, "dep", 0L, 0L, bundle)).zzca();
        zzj().zzp().zza("Saving default event parameters, appId, data size", zzi().zza(str), Integer.valueOf(zzca.length));
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("parameters", zzca);
        try {
            if (e_().insertWithOnConflict("default_event_params", null, contentValues, 5) != -1) {
                return true;
            }
            zzj().zzg().zza("Failed to insert default event parameters (got -1). appId", zzgo.zza(str));
            return false;
        } catch (SQLiteException e) {
            zzj().zzg().zza("Error storing default event parameters. appId", zzgo.zza(str), e);
            return false;
        }
    }

    private final boolean zza(long j, zzbc zzbcVar, long j2, boolean z) {
        zzt();
        zzal();
        Preconditions.checkNotNull(zzbcVar);
        Preconditions.checkNotEmpty(zzbcVar.zza);
        byte[] zzca = g_().zza(zzbcVar).zzca();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", zzbcVar.zza);
        contentValues.put("name", zzbcVar.zzb);
        contentValues.put("timestamp", Long.valueOf(zzbcVar.zzd));
        contentValues.put("metadata_fingerprint", Long.valueOf(j2));
        contentValues.put("data", zzca);
        contentValues.put("realtime", Integer.valueOf(z ? 1 : 0));
        try {
            long update = e_().update("raw_events", contentValues, "rowid = ?", new String[]{String.valueOf(j)});
            if (update == 1) {
                return true;
            }
            zzj().zzg().zza("Failed to update raw event. appId, updatedRows", zzgo.zza(zzbcVar.zza), Long.valueOf(update));
            return false;
        } catch (SQLiteException e) {
            zzj().zzg().zza("Error updating raw event. appId", zzgo.zza(zzbcVar.zza), e);
            return false;
        }
    }

    public final boolean zza(zzop zzopVar) {
        Preconditions.checkNotNull(zzopVar);
        zzt();
        zzal();
        if (zze(zzopVar.zza, zzopVar.zzc) == null) {
            if (zzos.zzh(zzopVar.zzc)) {
                if (zzb("select count(1) from user_attributes where app_id=? and name not like '!_%' escape '!'", new String[]{zzopVar.zza}) >= zze().zza(zzopVar.zza, zzbh.zzai, 25, 100)) {
                    return false;
                }
            } else if (!"_npa".equals(zzopVar.zzc) && zzb("select count(1) from user_attributes where app_id=? and origin=? AND name like '!_%' escape '!'", new String[]{zzopVar.zza, zzopVar.zzb}) >= 25) {
                return false;
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", zzopVar.zza);
        contentValues.put("origin", zzopVar.zzb);
        contentValues.put("name", zzopVar.zzc);
        contentValues.put("set_timestamp", Long.valueOf(zzopVar.zzd));
        zza(contentValues, "value", zzopVar.zze);
        try {
            if (e_().insertWithOnConflict("user_attributes", null, contentValues, 5) != -1) {
                return true;
            }
            zzj().zzg().zza("Failed to insert/update user property (got -1). appId", zzgo.zza(zzopVar.zza));
            return true;
        } catch (SQLiteException e) {
            zzj().zzg().zza("Error storing user property. appId", zzgo.zza(zzopVar.zza), e);
            return true;
        }
    }
}
