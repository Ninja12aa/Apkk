package com.google.android.gms.internal.measurement;

import S5.C1097h2;
import S5.C1102i;
import S5.C1133m;
import S5.C1178s3;
import S5.C1191u2;
import S5.C1198v2;
import S5.C1202w;
import S5.C1209x;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.datastore.preferences.protobuf.C1443e;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import io.flutter.plugins.firebase.analytics.Constants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class G6 extends S5.Z5 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String[] f17431f = {"last_bundled_timestamp", "ALTER TABLE events ADD COLUMN last_bundled_timestamp INTEGER;", "last_bundled_day", "ALTER TABLE events ADD COLUMN last_bundled_day INTEGER;", "last_sampled_complex_event_id", "ALTER TABLE events ADD COLUMN last_sampled_complex_event_id INTEGER;", "last_sampling_rate", "ALTER TABLE events ADD COLUMN last_sampling_rate INTEGER;", "last_exempt_from_sampling", "ALTER TABLE events ADD COLUMN last_exempt_from_sampling INTEGER;", "current_session_count", "ALTER TABLE events ADD COLUMN current_session_count INTEGER;"};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String[] f17432g = {"associated_row_id", "ALTER TABLE upload_queue ADD COLUMN associated_row_id INTEGER;", "last_upload_timestamp", "ALTER TABLE upload_queue ADD COLUMN last_upload_timestamp INTEGER;"};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String[] f17433h = {"origin", "ALTER TABLE user_attributes ADD COLUMN origin TEXT;"};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String[] f17434i = {"app_version", "ALTER TABLE apps ADD COLUMN app_version TEXT;", "app_store", "ALTER TABLE apps ADD COLUMN app_store TEXT;", "gmp_version", "ALTER TABLE apps ADD COLUMN gmp_version INTEGER;", "dev_cert_hash", "ALTER TABLE apps ADD COLUMN dev_cert_hash INTEGER;", "measurement_enabled", "ALTER TABLE apps ADD COLUMN measurement_enabled INTEGER;", "last_bundle_start_timestamp", "ALTER TABLE apps ADD COLUMN last_bundle_start_timestamp INTEGER;", "day", "ALTER TABLE apps ADD COLUMN day INTEGER;", "daily_public_events_count", "ALTER TABLE apps ADD COLUMN daily_public_events_count INTEGER;", "daily_events_count", "ALTER TABLE apps ADD COLUMN daily_events_count INTEGER;", "daily_conversions_count", "ALTER TABLE apps ADD COLUMN daily_conversions_count INTEGER;", "remote_config", "ALTER TABLE apps ADD COLUMN remote_config BLOB;", "config_fetched_time", "ALTER TABLE apps ADD COLUMN config_fetched_time INTEGER;", "failed_config_fetch_time", "ALTER TABLE apps ADD COLUMN failed_config_fetch_time INTEGER;", "app_version_int", "ALTER TABLE apps ADD COLUMN app_version_int INTEGER;", "firebase_instance_id", "ALTER TABLE apps ADD COLUMN firebase_instance_id TEXT;", "daily_error_events_count", "ALTER TABLE apps ADD COLUMN daily_error_events_count INTEGER;", "daily_realtime_events_count", "ALTER TABLE apps ADD COLUMN daily_realtime_events_count INTEGER;", "health_monitor_sample", "ALTER TABLE apps ADD COLUMN health_monitor_sample TEXT;", "android_id", "ALTER TABLE apps ADD COLUMN android_id INTEGER;", "adid_reporting_enabled", "ALTER TABLE apps ADD COLUMN adid_reporting_enabled INTEGER;", "ssaid_reporting_enabled", "ALTER TABLE apps ADD COLUMN ssaid_reporting_enabled INTEGER;", "admob_app_id", "ALTER TABLE apps ADD COLUMN admob_app_id TEXT;", "linked_admob_app_id", "ALTER TABLE apps ADD COLUMN linked_admob_app_id TEXT;", "dynamite_version", "ALTER TABLE apps ADD COLUMN dynamite_version INTEGER;", "safelisted_events", "ALTER TABLE apps ADD COLUMN safelisted_events TEXT;", "ga_app_id", "ALTER TABLE apps ADD COLUMN ga_app_id TEXT;", "config_last_modified_time", "ALTER TABLE apps ADD COLUMN config_last_modified_time TEXT;", "e_tag", "ALTER TABLE apps ADD COLUMN e_tag TEXT;", "session_stitching_token", "ALTER TABLE apps ADD COLUMN session_stitching_token TEXT;", "sgtm_upload_enabled", "ALTER TABLE apps ADD COLUMN sgtm_upload_enabled INTEGER;", "target_os_version", "ALTER TABLE apps ADD COLUMN target_os_version INTEGER;", "session_stitching_token_hash", "ALTER TABLE apps ADD COLUMN session_stitching_token_hash INTEGER;", "ad_services_version", "ALTER TABLE apps ADD COLUMN ad_services_version INTEGER;", "unmatched_first_open_without_ad_id", "ALTER TABLE apps ADD COLUMN unmatched_first_open_without_ad_id INTEGER;", "npa_metadata_value", "ALTER TABLE apps ADD COLUMN npa_metadata_value INTEGER;", "attribution_eligibility_status", "ALTER TABLE apps ADD COLUMN attribution_eligibility_status INTEGER;", "sgtm_preview_key", "ALTER TABLE apps ADD COLUMN sgtm_preview_key TEXT;", "dma_consent_state", "ALTER TABLE apps ADD COLUMN dma_consent_state INTEGER;", "daily_realtime_dcu_count", "ALTER TABLE apps ADD COLUMN daily_realtime_dcu_count INTEGER;", "bundle_delivery_index", "ALTER TABLE apps ADD COLUMN bundle_delivery_index INTEGER;", "serialized_npa_metadata", "ALTER TABLE apps ADD COLUMN serialized_npa_metadata TEXT;", "unmatched_pfo", "ALTER TABLE apps ADD COLUMN unmatched_pfo INTEGER;", "unmatched_uwa", "ALTER TABLE apps ADD COLUMN unmatched_uwa INTEGER;", "ad_campaign_info", "ALTER TABLE apps ADD COLUMN ad_campaign_info BLOB;", "daily_registered_triggers_count", "ALTER TABLE apps ADD COLUMN daily_registered_triggers_count INTEGER;", "client_upload_eligibility", "ALTER TABLE apps ADD COLUMN client_upload_eligibility INTEGER;", "gmp_version_for_remote_config", "ALTER TABLE apps ADD COLUMN gmp_version_for_remote_config INTEGER;", "last_diagnostics_signal_upload_timestamp", "ALTER TABLE apps ADD COLUMN last_diagnostics_signal_upload_timestamp INTEGER;", "last_session_checkpoint_timestamp", "ALTER TABLE apps ADD COLUMN last_session_checkpoint_timestamp INTEGER;", "is_app_in_background", "ALTER TABLE apps ADD COLUMN is_app_in_background INTEGER;", "session_timeout_millis", "ALTER TABLE apps ADD COLUMN session_timeout_millis INTEGER;"};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String[] f17435j = {"realtime", "ALTER TABLE raw_events ADD COLUMN realtime INTEGER;", "elapsed_time", "ALTER TABLE raw_events ADD COLUMN elapsed_time INTEGER;"};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String[] f17436k = {"has_realtime", "ALTER TABLE queue ADD COLUMN has_realtime INTEGER;", "retry_count", "ALTER TABLE queue ADD COLUMN retry_count INTEGER;", "events_count", "ALTER TABLE queue ADD COLUMN events_count INTEGER;"};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final String[] f17437l = {"session_scoped", "ALTER TABLE event_filters ADD COLUMN session_scoped BOOLEAN;"};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final String[] f17438m = {"session_scoped", "ALTER TABLE property_filters ADD COLUMN session_scoped BOOLEAN;"};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final String[] f17439n = {"previous_install_count", "ALTER TABLE app2 ADD COLUMN previous_install_count INTEGER;"};

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final String[] f17440o = {"consent_source", "ALTER TABLE consent_settings ADD COLUMN consent_source INTEGER;", "dma_consent_settings", "ALTER TABLE consent_settings ADD COLUMN dma_consent_settings TEXT;", "storage_consent_at_bundling", "ALTER TABLE consent_settings ADD COLUMN storage_consent_at_bundling TEXT;"};

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final String[] f17441p = {"idempotent", "CREATE INDEX IF NOT EXISTS trigger_uris_index ON trigger_uris (app_id);"};

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final String[] f17442q = {"sum", "ALTER TABLE diagnostic_signals ADD COLUMN sum INTEGER;"};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final F6 f17443d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final S5.R5 f17444e;

    public G6(S5.p6 p6Var) {
        super(p6Var);
        this.f17444e = new S5.R5(this.f7124a.f7585k);
        this.f7124a.getClass();
        this.f17443d = new F6(this, this.f7124a.f7575a, "google_app_measurement.db");
    }

    public static final void A(ContentValues contentValues, Object obj) {
        C3247p.e("value");
        C3247p.h(obj);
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

    public static final String K(List list) {
        return list.isEmpty() ? "" : android.support.v4.media.session.c.k(" AND (upload_type IN (", TextUtils.join(", ", list), "))");
    }

    public final long B(String str, String[] strArr) {
        Cursor cursor = null;
        try {
            try {
                Cursor cursorRawQuery = Z().rawQuery(str, strArr);
                if (!cursorRawQuery.moveToFirst()) {
                    throw new SQLiteException("Database returned empty set");
                }
                long j10 = cursorRawQuery.getLong(0);
                cursorRawQuery.close();
                return j10;
            } catch (SQLiteException e10) {
                S5.N2 n10 = this.f7124a.f7580f;
                C1178s3.m(n10);
                n10.f6995f.c(str, e10, "Database error");
                throw e10;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    public final long C(String str, String[] strArr, long j10) {
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = Z().rawQuery(str, strArr);
                if (cursorRawQuery.moveToFirst()) {
                    j10 = cursorRawQuery.getLong(0);
                }
                cursorRawQuery.close();
                return j10;
            } catch (SQLiteException e10) {
                S5.N2 n10 = this.f7124a.f7580f;
                C1178s3.m(n10);
                n10.f6995f.c(str, e10, "Database error");
                throw e10;
            }
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0033  */
    public final String D(String str, String[] strArr) {
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = Z().rawQuery(str, strArr);
                if (!cursorRawQuery.moveToFirst()) {
                    cursorRawQuery.close();
                    return "";
                }
                String string = cursorRawQuery.getString(0);
                cursorRawQuery.close();
                return string;
            } catch (SQLiteException e10) {
                S5.N2 n10 = this.f7124a.f7580f;
                C1178s3.m(n10);
                n10.f6995f.c(str, e10, "Database error");
                throw e10;
            }
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
        if (cursorRawQuery != null) {
            cursorRawQuery.close();
        }
        throw th;
    }

    public final void E(ContentValues contentValues) {
        C1178s3 c1178s3 = this.f7124a;
        try {
            SQLiteDatabase sQLiteDatabaseZ = Z();
            String asString = contentValues.getAsString(HiAnalyticsConstant.BI_KEY_APP_ID);
            if (asString == null) {
                S5.N2 n10 = c1178s3.f7580f;
                C1178s3.m(n10);
                n10.f6997h.b(S5.N2.p(HiAnalyticsConstant.BI_KEY_APP_ID), "Value of the primary key is not set.");
                return;
            }
            StringBuilder sb2 = new StringBuilder(10);
            sb2.append("app_id = ?");
            if (sQLiteDatabaseZ.update("consent_settings", contentValues, sb2.toString(), new String[]{asString}) == 0 && sQLiteDatabaseZ.insertWithOnConflict("consent_settings", null, contentValues, 5) == -1) {
                S5.N2 n11 = c1178s3.f7580f;
                C1178s3.m(n11);
                n11.f6995f.c(S5.N2.p("consent_settings"), S5.N2.p(HiAnalyticsConstant.BI_KEY_APP_ID), "Failed to insert/update table (got -1). key");
            }
        } catch (SQLiteException e10) {
            S5.N2 n12 = c1178s3.f7580f;
            C1178s3.m(n12);
            n12.f6995f.d("Error storing into table. key", S5.N2.p("consent_settings"), S5.N2.p(HiAnalyticsConstant.BI_KEY_APP_ID), e10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:54:0x012c  */
    public final C1209x F(String str, String str2, String str3) {
        Cursor cursorQuery;
        Boolean boolValueOf;
        C1178s3 c1178s3 = this.f7124a;
        C3247p.e(str2);
        C3247p.e(str3);
        g();
        i();
        Cursor cursor = null;
        try {
            cursorQuery = Z().query(str, (String[]) new ArrayList(Arrays.asList("lifetime_count", "current_bundle_count", "last_fire_timestamp", "last_bundled_timestamp", "last_bundled_day", "last_sampled_complex_event_id", "last_sampling_rate", "last_exempt_from_sampling", "current_session_count")).toArray(new String[0]), "app_id=? and name=?", new String[]{str2, str3}, null, null, null);
            try {
                try {
                    if (cursorQuery.moveToFirst()) {
                        long j10 = cursorQuery.getLong(0);
                        long j11 = cursorQuery.getLong(1);
                        long j12 = cursorQuery.getLong(2);
                        long j13 = cursorQuery.isNull(3) ? 0L : cursorQuery.getLong(3);
                        Long lValueOf = cursorQuery.isNull(4) ? null : Long.valueOf(cursorQuery.getLong(4));
                        Long lValueOf2 = cursorQuery.isNull(5) ? null : Long.valueOf(cursorQuery.getLong(5));
                        Long lValueOf3 = cursorQuery.isNull(6) ? null : Long.valueOf(cursorQuery.getLong(6));
                        if (cursorQuery.isNull(7)) {
                            boolValueOf = null;
                        } else {
                            boolValueOf = Boolean.valueOf(cursorQuery.getLong(7) == 1);
                        }
                        C1209x c1209x = new C1209x(str2, str3, j10, j11, cursorQuery.isNull(8) ? 0L : cursorQuery.getLong(8), j12, j13, lValueOf, lValueOf2, lValueOf3, boolValueOf);
                        if (cursorQuery.moveToNext()) {
                            S5.N2 n10 = c1178s3.f7580f;
                            C1178s3.m(n10);
                            n10.f6995f.b(S5.N2.p(str2), "Got multiple records for event aggregates, expected one. appId");
                        }
                        cursorQuery.close();
                        return c1209x;
                    }
                } catch (SQLiteException e10) {
                    e = e10;
                    S5.N2 n11 = c1178s3.f7580f;
                    C1178s3.m(n11);
                    n11.f6995f.d("Error querying events. appId", S5.N2.p(str2), c1178s3.f7584j.a(str3), e);
                }
            } catch (Throwable th) {
                th = th;
                cursor = cursorQuery;
                if (cursor != null) {
                    cursor.close();
                }
                throw th;
            }
        } catch (SQLiteException e11) {
            e = e11;
            cursorQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return null;
    }

    public final void G(String str, C1209x c1209x) {
        C1178s3 c1178s3 = this.f7124a;
        C3247p.h(c1209x);
        g();
        i();
        ContentValues contentValues = new ContentValues();
        String str2 = c1209x.f7810a;
        contentValues.put(HiAnalyticsConstant.BI_KEY_APP_ID, str2);
        contentValues.put(Constants.NAME, c1209x.f7811b);
        contentValues.put("lifetime_count", Long.valueOf(c1209x.f7812c));
        contentValues.put("current_bundle_count", Long.valueOf(c1209x.f7813d));
        contentValues.put("last_fire_timestamp", Long.valueOf(c1209x.f7815f));
        contentValues.put("last_bundled_timestamp", Long.valueOf(c1209x.f7816g));
        contentValues.put("last_bundled_day", c1209x.f7817h);
        contentValues.put("last_sampled_complex_event_id", c1209x.f7818i);
        contentValues.put("last_sampling_rate", c1209x.f7819j);
        contentValues.put("current_session_count", Long.valueOf(c1209x.f7814e));
        Boolean bool = c1209x.f7820k;
        contentValues.put("last_exempt_from_sampling", (bool == null || !bool.booleanValue()) ? null : 1L);
        try {
            if (Z().insertWithOnConflict(str, null, contentValues, 5) == -1) {
                S5.N2 n10 = c1178s3.f7580f;
                C1178s3.m(n10);
                n10.f6995f.b(S5.N2.p(str2), "Failed to insert/update event aggregates (got -1). appId");
            }
        } catch (SQLiteException e10) {
            S5.N2 n11 = c1178s3.f7580f;
            C1178s3.m(n11);
            n11.f6995f.c(S5.N2.p(str2), e10, "Error storing event aggregates. appId");
        }
    }

    public final void H(String str, String str2) {
        C3247p.e(str2);
        g();
        i();
        try {
            Z().delete(str, "app_id=?", new String[]{str2});
        } catch (SQLiteException e10) {
            S5.N2 n10 = this.f7124a.f7580f;
            C1178s3.m(n10);
            n10.f6995f.c(S5.N2.p(str2), e10, "Error deleting snapshot. appId");
        }
    }

    public final S5.s6 I(long j10, String str, byte[] bArr, String str2, String str3, int i10, int i11, long j11, long j12, long j13) {
        boolean zIsEmpty = TextUtils.isEmpty(str2);
        C1178s3 c1178s3 = this.f7124a;
        if (zIsEmpty) {
            S5.N2 n10 = c1178s3.f7580f;
            C1178s3.m(n10);
            n10.f7002m.a("Upload uri is null or empty. Destination is unknown. Dropping batch. ");
            return null;
        }
        try {
            N8 n11 = (N8) S5.t6.T(P8.F(), bArr);
            zzhc zzhcVarZzb = zzhc.zzb(i10);
            if (zzhcVarZzb != zzhc.GOOGLE_SIGNAL && zzhcVarZzb != zzhc.GOOGLE_SIGNAL_PENDING && i11 > 0) {
                ArrayList arrayList = new ArrayList();
                Iterator it = Collections.unmodifiableList(((P8) n11.f17495b).y()).iterator();
                while (it.hasNext()) {
                    Q8 q10 = (Q8) ((R8) it.next()).p();
                    q10.m();
                    ((R8) q10.f17495b).d1(i11);
                    arrayList.add((R8) q10.p());
                }
                n11.m();
                ((P8) n11.f17495b).K();
                n11.m();
                ((P8) n11.f17495b).J(arrayList);
            }
            HashMap map = new HashMap();
            if (str3 != null) {
                for (String str4 : str3.split("\r\n")) {
                    if (str4.isEmpty()) {
                        break;
                    }
                    String[] strArrSplit = str4.split(ContainerUtils.KEY_VALUE_DELIMITER, 2);
                    if (strArrSplit.length != 2) {
                        S5.N2 n12 = c1178s3.f7580f;
                        C1178s3.m(n12);
                        n12.f6995f.b(str4, "Invalid upload header: ");
                        break;
                    }
                    map.put(strArrSplit[0], strArrSplit[1]);
                }
            }
            S5.r6 r6Var = new S5.r6();
            r6Var.f7559a = j10;
            r6Var.f7560b = str;
            try {
                return new S5.s6(r6Var.f7559a, r6Var.f7560b, (P8) n11.p(), str2, map, zzhcVarZzb, j11, j12, j13, i11, null);
            } catch (IOException e10) {
                e = e10;
                S5.N2 n13 = c1178s3.f7580f;
                C1178s3.m(n13);
                n13.f6995f.c(str, e, "Failed to queue MeasurementBatch from upload_queue. appId");
                return null;
            }
        } catch (IOException e11) {
            e = e11;
        }
    }

    public final String J() {
        this.f7124a.f7585k.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Locale locale = Locale.US;
        zzhc zzhcVar = zzhc.GOOGLE_SIGNAL;
        int iZza = zzhcVar.zza();
        Long l9 = (Long) C1198v2.f7721c0.a(null);
        l9.getClass();
        String str = "(upload_type = " + iZza + " AND ABS(creation_timestamp - " + jCurrentTimeMillis + ") > " + l9 + ")";
        String str2 = "(upload_type != " + zzhcVar.zza() + " AND ABS(creation_timestamp - " + jCurrentTimeMillis + ") > " + ((Long) C1198v2.f7718b0.a(null)).longValue() + ")";
        StringBuilder sb2 = new StringBuilder(p246p8.a.e(str.length(), 5, str2.length(), 1));
        sb2.append('(');
        sb2.append(str);
        sb2.append(" OR ");
        sb2.append(str2);
        sb2.append(')');
        return sb2.toString();
    }

    public final boolean L(String str, String str2) {
        return B("select count(1) from raw_events where app_id = ? and name = ?", new String[]{str, str2}) > 0;
    }

    public final long M(String str) {
        C3247p.e(str);
        return C("select count(1) from events where app_id=? and name not like '!_%' escape '!'", new String[]{str}, 0L);
    }

    public final void N(String str, Long l9, long j10, F8 f10) {
        g();
        i();
        C3247p.h(f10);
        C3247p.e(str);
        byte[] bArrB = f10.b();
        C1178s3 c1178s3 = this.f7124a;
        S5.N2 n10 = c1178s3.f7580f;
        S5.N2 n11 = c1178s3.f7580f;
        C1178s3.m(n10);
        n10.f7003n.c(c1178s3.f7584j.a(str), Integer.valueOf(bArrB.length), "Saving complex main event, appId, data size");
        ContentValues contentValues = new ContentValues();
        contentValues.put(HiAnalyticsConstant.BI_KEY_APP_ID, str);
        contentValues.put("event_id", l9);
        contentValues.put("children_to_process", Long.valueOf(j10));
        contentValues.put("main_event", bArrB);
        try {
            if (Z().insertWithOnConflict("main_event_params", null, contentValues, 5) == -1) {
                C1178s3.m(n11);
                n11.f6995f.b(S5.N2.p(str), "Failed to insert complex main event (got -1). appId");
            }
        } catch (SQLiteException e10) {
            C1178s3.m(n11);
            n11.f6995f.c(S5.N2.p(str), e10, "Error storing complex main event. appId");
        }
    }

    /* JADX WARN: Code duplicated, block: B:121:0x0114 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:122:0x0114 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:124:0x002e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:126:? A[LOOP:2: B:51:0x00fa->B:126:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:53:0x0100  */
    public final void O(String str, Long l9, String str2, Bundle bundle) throws Throwable {
        S5.N2 n10;
        Bundle bundle2;
        long j10;
        String str3;
        ContentValues contentValues;
        S5.N2 n11;
        R8 r10;
        Iterator<E> it;
        G6 g10 = this;
        C3247p.h(bundle);
        g();
        i();
        E6 e10 = l9 != null ? new E6(g10, str, l9.longValue()) : new E6(g10, str);
        List<D6> listA = e10.a();
        while (!listA.isEmpty()) {
            for (D6 d10 : listA) {
                boolean zIsEmpty = TextUtils.isEmpty(str2);
                C1178s3 c1178s3 = g10.f7124a;
                try {
                    if (!zIsEmpty) {
                        Cursor cursor = null;
                        R8 r11 = null;
                        Cursor cursor2 = null;
                        try {
                            try {
                                Cursor cursorQuery = Z().query("raw_events_metadata", new String[]{"metadata"}, "app_id = ? and metadata_fingerprint = ?", new String[]{str, Long.toString(d10.f17352b)}, null, null, "rowid", "2");
                                try {
                                    try {
                                        if (cursorQuery.moveToFirst()) {
                                            try {
                                                r10 = (R8) ((Q8) S5.t6.T(R8.e0(), cursorQuery.getBlob(0))).p();
                                                try {
                                                    if (cursorQuery.moveToNext()) {
                                                        S5.N2 n12 = c1178s3.f7580f;
                                                        C1178s3.m(n12);
                                                        n12.f6998i.b(S5.N2.p(str), "Get multiple raw event metadata records, expected one. appId");
                                                    }
                                                    cursorQuery.close();
                                                    cursorQuery.close();
                                                } catch (SQLiteException e11) {
                                                    e = e11;
                                                    cursor2 = cursorQuery;
                                                    S5.N2 n13 = c1178s3.f7580f;
                                                    C1178s3.m(n13);
                                                    n13.f6995f.c(S5.N2.p(str), e, "Data loss. Error selecting raw event. appId");
                                                    if (cursor2 != null) {
                                                        cursor2.close();
                                                    }
                                                }
                                                r11 = r10;
                                            } catch (IOException e12) {
                                                S5.N2 n14 = c1178s3.f7580f;
                                                C1178s3.m(n14);
                                                n14.f6995f.c(S5.N2.p(str), e12, "Data loss. Failed to merge raw event metadata. appId");
                                                cursorQuery.close();
                                            }
                                            if (r11 != null) {
                                                it = r11.c2().iterator();
                                                while (true) {
                                                    if (it.hasNext()) {
                                                        if (((C1644f9) it.next()).A().equals(str2)) {
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            S5.N2 n15 = c1178s3.f7580f;
                                            C1178s3.m(n15);
                                            n15.f6995f.b(S5.N2.p(str), "Raw event metadata record is missing. appId");
                                        }
                                        cursorQuery.close();
                                    } catch (Throwable th) {
                                        th = th;
                                        cursor = cursorQuery;
                                        if (cursor != null) {
                                            cursor.close();
                                        }
                                        throw th;
                                    }
                                } catch (SQLiteException e13) {
                                    e = e13;
                                    r10 = null;
                                }
                            } catch (SQLiteException e14) {
                                e = e14;
                                r10 = null;
                            }
                            if (r11 != null) {
                                it = r11.c2().iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        if (((C1644f9) it.next()).A().equals(str2)) {
                                        }
                                    }
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    }
                    long jUpdate = Z().update("raw_events", contentValues, "rowid = ?", new String[]{String.valueOf(j10)});
                    if (jUpdate != 1) {
                        C1178s3.m(n10);
                        n11 = n10;
                        try {
                            n11.f6995f.c(S5.N2.p(str3), Long.valueOf(jUpdate), "Failed to update raw event. appId, updatedRows");
                        } catch (SQLiteException e15) {
                            e = e15;
                            C1178s3.m(n11);
                            n11.f6995f.c(S5.N2.p(str3), e, "Error updating raw event. appId");
                        }
                    }
                } catch (SQLiteException e16) {
                    e = e16;
                    n11 = n10;
                }
                S5.t6 t6VarH = h();
                F8 f10 = d10.f17354d;
                Bundle bundle3 = new Bundle();
                for (J8 j11 : f10.B()) {
                    if (j11.G()) {
                        bundle3.putDouble(j11.z(), j11.H());
                    } else if (j11.E()) {
                        bundle3.putFloat(j11.z(), j11.F());
                    } else if (j11.C()) {
                        bundle3.putLong(j11.z(), j11.D());
                    } else if (j11.A()) {
                        bundle3.putString(j11.z(), j11.B());
                    } else if (j11.I().isEmpty()) {
                        S5.N2 n16 = t6VarH.f7124a.f7580f;
                        C1178s3.m(n16);
                        n16.f6995f.b(j11, "Unexpected parameter type for parameter");
                    } else {
                        bundle3.putParcelableArray(j11.z(), S5.t6.l((Y1) j11.I()));
                    }
                }
                String string = bundle3.getString("_o");
                bundle3.remove("_o");
                String strE = f10.E();
                if (string == null) {
                    string = "";
                }
                S5.O2 o10 = new S5.O2(strE, string, bundle3, f10.G(), f10.O());
                S5.z6 z6Var = c1178s3.f7583i;
                n10 = c1178s3.f7580f;
                C1178s3.k(z6Var);
                if (o10.f7013a.equals("_cmp")) {
                    bundle2 = new Bundle(bundle);
                    for (String str4 : bundle.keySet()) {
                        if (str4.startsWith("gad_")) {
                            bundle2.remove(str4);
                        }
                    }
                } else {
                    bundle2 = bundle;
                }
                Bundle bundle4 = o10.f7017e;
                z6Var.w(bundle4, bundle2);
                C1202w c1202w = new C1202w(g10.f7124a, o10.f7014b, str, f10.E(), f10.G(), f10.O(), f10.I(), bundle4);
                j10 = d10.f17351a;
                g();
                i();
                str3 = c1202w.f7789a;
                C3247p.e(str3);
                byte[] bArrB = h().H(c1202w).b();
                contentValues = new ContentValues();
                contentValues.put(HiAnalyticsConstant.BI_KEY_APP_ID, str3);
                contentValues.put(Constants.NAME, c1202w.f7790b);
                contentValues.put(io.flutter.plugins.firebase.crashlytics.Constants.TIMESTAMP, Long.valueOf(c1202w.f7792d));
                contentValues.put("metadata_fingerprint", Long.valueOf(d10.f17352b));
                contentValues.put("data", bArrB);
                contentValues.put("realtime", Integer.valueOf(d10.f17353c ? 1 : 0));
                contentValues.put("elapsed_time", Long.valueOf(c1202w.f7793e));
                g10 = this;
            }
            listA = e10.a();
            g10 = this;
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005c  */
    /* JADX WARN: Code duplicated, block: B:26:0x005f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x0062  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r3v1, types: [android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v8, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r5v9, types: [android.database.Cursor] */
    public final C1945x6 P(String str) {
        Throwable th;
        SQLiteException e10;
        C1178s3 c1178s3 = this.f7124a;
        C3247p.h(str);
        g();
        i();
        ?? RawQuery = {str};
        ?? r10 = 0;
        c1945x6D = null;
        c1945x6D = null;
        C1945x6 c1945x6D = null;
        try {
            try {
                RawQuery = Z().rawQuery("select consent_state, consent_source from consent_settings where app_id=? limit 1;", RawQuery);
                try {
                    if (RawQuery.moveToFirst()) {
                        c1945x6D = C1945x6.d(RawQuery.getInt(1), RawQuery.getString(0));
                    } else {
                        S5.N2 n10 = c1178s3.f7580f;
                        C1178s3.m(n10);
                        n10.f7003n.a("No data found");
                    }
                } catch (SQLiteException e11) {
                    e10 = e11;
                    S5.N2 n11 = c1178s3.f7580f;
                    C1178s3.m(n11);
                    n11.f6995f.b(e10, "Error querying database.");
                    if (RawQuery != 0) {
                    }
                    if (c1945x6D == null) {
                        return C1945x6.f18467c;
                    }
                    return c1945x6D;
                }
            } catch (Throwable th2) {
                th = th2;
                r10 = RawQuery;
                if (r10 != 0) {
                    r10.close();
                }
                throw th;
            }
        } catch (SQLiteException e12) {
            e10 = e12;
            RawQuery = 0;
        } catch (Throwable th3) {
            th = th3;
            if (r10 != 0) {
                r10.close();
            }
            throw th;
        }
        RawQuery.close();
        if (c1945x6D == null) {
            return C1945x6.f18467c;
        }
        return c1945x6D;
    }

    public final void Q(String str, C1945x6 c1945x6) {
        C3247p.h(str);
        C3247p.h(c1945x6);
        g();
        i();
        ContentValues contentValues = new ContentValues();
        contentValues.put(HiAnalyticsConstant.BI_KEY_APP_ID, str);
        contentValues.put("consent_state", c1945x6.h());
        contentValues.put("consent_source", Integer.valueOf(c1945x6.f18470b));
        E(contentValues);
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0124 A[Catch: SQLiteException -> 0x00b5, TryCatch #1 {SQLiteException -> 0x00b5, blocks: (B:3:0x0017, B:27:0x007a, B:30:0x0089, B:32:0x00a9, B:35:0x00b7, B:37:0x00bd, B:39:0x00cc, B:41:0x00fd, B:42:0x0104, B:44:0x0110, B:50:0x0124, B:51:0x0127), top: B:56:0x0017 }] */
    public final void R(String str, String str2, String str3, long j10, long j11) {
        Cursor cursor;
        Cursor cursorQuery;
        long j12;
        C1178s3 c1178s3 = this.f7124a;
        g();
        i();
        C3247p.h(str);
        C3247p.h(str3);
        C3247p.e(str2);
        try {
            SQLiteDatabase sQLiteDatabaseZ = Z();
            String[] strArr = {str, str2, str3};
            boolean zQ = c1178s3.f7578d.q(str, C1198v2.f7746k1);
            try {
                try {
                    cursorQuery = sQLiteDatabaseZ.query("diagnostic_signals", zQ ? new String[]{"count", "sum"} : new String[]{"count"}, "app_id = ? AND signal_name = ? AND metadata = ?", strArr, null, null, null);
                    try {
                        long j13 = 0;
                        if (cursorQuery.moveToFirst()) {
                            j12 = cursorQuery.getLong(0);
                            if (zQ && !cursorQuery.isNull(1)) {
                                j13 = cursorQuery.getLong(1);
                            }
                        } else {
                            j12 = -1;
                        }
                        cursorQuery.close();
                        S5.N2 n10 = c1178s3.f7580f;
                        p370x5.b bVar = c1178s3.f7585k;
                        if (j12 != -1) {
                            ContentValues contentValues = new ContentValues();
                            contentValues.put("count", Long.valueOf(j12 + j10));
                            bVar.getClass();
                            contentValues.put("last_increment_timestamp", Long.valueOf(System.currentTimeMillis()));
                            if (zQ) {
                                contentValues.put("sum", Long.valueOf(j13 + j11));
                            }
                            if (sQLiteDatabaseZ.update("diagnostic_signals", contentValues, "app_id = ? AND signal_name = ? AND metadata = ?", strArr) == 0) {
                                C1178s3.m(n10);
                                n10.f6995f.c(S5.N2.p(str), str2, "Failed to update diagnostic signal count (got 0). appId, signalName");
                                return;
                            }
                            return;
                        }
                        ContentValues contentValues2 = new ContentValues();
                        contentValues2.put(HiAnalyticsConstant.BI_KEY_APP_ID, str);
                        contentValues2.put("signal_name", str2);
                        contentValues2.put("metadata", str3);
                        bVar.getClass();
                        contentValues2.put("last_increment_timestamp", Long.valueOf(System.currentTimeMillis()));
                        contentValues2.put("count", Long.valueOf(j10));
                        if (zQ) {
                            contentValues2.put("sum", Long.valueOf(j11));
                        }
                        if (sQLiteDatabaseZ.insertWithOnConflict("diagnostic_signals", null, contentValues2, 4) == -1) {
                            C1178s3.m(n10);
                            n10.f6995f.c(S5.N2.p(str), str2, "Failed to insert diagnostic signal (got -1). appId, signalName");
                        }
                    } catch (Throwable th) {
                        th = th;
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    cursor = null;
                    cursorQuery = cursor;
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                cursor = null;
            }
        } catch (SQLiteException e10) {
            S5.N2 n11 = c1178s3.f7580f;
            C1178s3.m(n11);
            n11.f6995f.d("Error storing diagnostic signal. appId, signalName", S5.N2.p(str), str2, e10);
        }
    }

    public final void S(String str, C1945x6 c1945x6) {
        C3247p.h(str);
        g();
        i();
        Q(str, P(str));
        ContentValues contentValues = new ContentValues();
        contentValues.put(HiAnalyticsConstant.BI_KEY_APP_ID, str);
        contentValues.put("storage_consent_at_bundling", c1945x6.h());
        E(contentValues);
    }

    public final C1945x6 T(String str) {
        C3247p.h(str);
        g();
        i();
        return C1945x6.d(100, D("select storage_consent_at_bundling from consent_settings where app_id=? limit 1;", new String[]{str}));
    }

    public final C1209x U(String str, F8 f10, String str2) {
        C1209x c1209xF = F("events", str, f10.E());
        if (c1209xF != null) {
            long j10 = c1209xF.f7814e + 1;
            long j11 = c1209xF.f7813d + 1;
            return new C1209x(c1209xF.f7810a, c1209xF.f7811b, c1209xF.f7812c + 1, j11, j10, c1209xF.f7815f, c1209xF.f7816g, c1209xF.f7817h, c1209xF.f7818i, c1209xF.f7819j, c1209xF.f7820k);
        }
        C1178s3 c1178s3 = this.f7124a;
        S5.N2 n10 = c1178s3.f7580f;
        C1178s3.m(n10);
        n10.f6998i.c(S5.N2.p(str), c1178s3.f7584j.a(str2), "Event aggregate wasn't created during raw event logging. appId, event");
        return new C1209x(str, f10.E(), 1L, 1L, 1L, f10.G(), 0L, null, null, null, null);
    }

    public final boolean V() {
        return this.f7124a.f7575a.getDatabasePath("google_app_measurement.db").exists();
    }

    public final void W() {
        i();
        Z().beginTransaction();
    }

    public final void X() {
        i();
        Z().setTransactionSuccessful();
    }

    public final void Y() {
        i();
        Z().endTransaction();
    }

    public final SQLiteDatabase Z() {
        g();
        try {
            return this.f17443d.getWritableDatabase();
        } catch (SQLiteException e10) {
            S5.N2 n10 = this.f7124a.f7580f;
            C1178s3.m(n10);
            n10.f6998i.b(e10, "Error opening database");
            throw e10;
        }
    }

    public final C1209x a0(String str, String str2) {
        return F("events", str, str2);
    }

    public final void b0(String str) {
        C1209x c1209xF;
        H("events_snapshot", str);
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = Z().query("events", (String[]) Collections.singletonList(Constants.NAME).toArray(new String[0]), "app_id=?", new String[]{str}, null, null, null);
                if (cursorQuery.moveToFirst()) {
                    do {
                        String string = cursorQuery.getString(0);
                        if (string != null && (c1209xF = F("events", str, string)) != null) {
                            G("events_snapshot", c1209xF);
                        }
                    } while (cursorQuery.moveToNext());
                }
            } catch (SQLiteException e10) {
                S5.N2 n10 = this.f7124a.f7580f;
                C1178s3.m(n10);
                n10.f6995f.c(S5.N2.p(str), e10, "Error creating snapshot. appId");
            }
        } finally {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x00d7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:7:0x0054  */
    /* JADX WARN: Code duplicated, block: B:9:0x005b  */
    public final void c0(String str) throws Throwable {
        boolean z10;
        C1209x c1209xF;
        ArrayList arrayList = new ArrayList(Arrays.asList(Constants.NAME, "lifetime_count"));
        C1209x c1209xF2 = F("events", str, "_f");
        C1209x c1209xF3 = F("events", str, "_v");
        H("events", str);
        Cursor cursorQuery = null;
        boolean z11 = false;
        try {
            cursorQuery = Z().query("events_snapshot", (String[]) arrayList.toArray(new String[0]), "app_id=?", new String[]{str}, null, null, null);
            if (cursorQuery.moveToFirst()) {
                boolean z12 = false;
                z10 = false;
                do {
                    try {
                        String string = cursorQuery.getString(0);
                        if (cursorQuery.getLong(1) >= 1) {
                            if ("_f".equals(string)) {
                                z12 = true;
                            } else if ("_v".equals(string)) {
                                z10 = true;
                            }
                        }
                        if (string != null && (c1209xF = F("events_snapshot", str, string)) != null) {
                            G("events", c1209xF);
                        }
                    } catch (SQLiteException e10) {
                        e = e10;
                        z11 = z12;
                        try {
                            S5.N2 n10 = this.f7124a.f7580f;
                            C1178s3.m(n10);
                            n10.f6995f.c(S5.N2.p(str), e, "Error querying snapshot. appId");
                            z12 = z11;
                        } catch (Throwable th) {
                            th = th;
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                            if (z11 && c1209xF2 != null) {
                                G("events", c1209xF2);
                            } else if (!z10 && c1209xF3 != null) {
                                G("events", c1209xF3);
                            }
                            H("events_snapshot", str);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        z11 = z12;
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        if (z11) {
                            if (!z10) {
                                G("events", c1209xF3);
                            }
                        } else if (!z10) {
                            G("events", c1209xF3);
                        }
                        H("events_snapshot", str);
                        throw th;
                    }
                } while (cursorQuery.moveToNext());
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                if (!z12 && c1209xF2 != null) {
                    G("events", c1209xF2);
                } else if (!z10 && c1209xF3 != null) {
                    G("events", c1209xF3);
                }
            } else {
                cursorQuery.close();
                if (c1209xF2 != null) {
                    G("events", c1209xF2);
                } else if (c1209xF3 != null) {
                    G("events", c1209xF3);
                }
            }
        } catch (SQLiteException e11) {
            e = e11;
            z10 = false;
        } catch (Throwable th3) {
            th = th3;
            z10 = false;
        }
        H("events_snapshot", str);
    }

    public final void d0(String str, String str2) {
        C3247p.e(str);
        C3247p.e(str2);
        g();
        i();
        try {
            Z().delete("user_attributes", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e10) {
            C1178s3 c1178s3 = this.f7124a;
            S5.N2 n10 = c1178s3.f7580f;
            C1178s3.m(n10);
            n10.f6995f.d("Error deleting user property. appId", S5.N2.p(str), c1178s3.f7584j.c(str2), e10);
        }
    }

    public final boolean e0(S5.w6 w6Var) {
        g();
        i();
        String str = w6Var.f7805a;
        String str2 = w6Var.f7807c;
        S5.w6 w6VarF0 = f0(str, str2);
        C1178s3 c1178s3 = this.f7124a;
        String str3 = w6Var.f7806b;
        if (w6VarF0 == null) {
            if (S5.z6.l0(str2)) {
                if (B("select count(1) from user_attributes where app_id=? and name not like '!_%' escape '!'", new String[]{str}) >= Math.max(Math.min(c1178s3.f7578d.o(str, C1198v2.f7730f0), 100), 25)) {
                    return false;
                }
            } else if (!"_npa".equals(str2)) {
                long jB = B("select count(1) from user_attributes where app_id=? and origin=? AND name like '!_%' escape '!'", new String[]{str, str3});
                c1178s3.getClass();
                if (jB >= 25) {
                    return false;
                }
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put(HiAnalyticsConstant.BI_KEY_APP_ID, str);
        contentValues.put("origin", str3);
        contentValues.put(Constants.NAME, str2);
        contentValues.put("set_timestamp", Long.valueOf(w6Var.f7808d));
        A(contentValues, w6Var.f7809e);
        try {
            if (Z().insertWithOnConflict("user_attributes", null, contentValues, 5) != -1) {
                return true;
            }
            S5.N2 n10 = c1178s3.f7580f;
            C1178s3.m(n10);
            n10.f6995f.b(S5.N2.p(str), "Failed to insert/update user property (got -1). appId");
            return true;
        } catch (SQLiteException e10) {
            S5.N2 n11 = c1178s3.f7580f;
            C1178s3.m(n11);
            n11.f6995f.c(S5.N2.p(str), e10, "Error storing user property. appId");
            return true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0091  */
    /* JADX WARN: Not initialized variable reg: 2, insn: 0x006c: MOVE (r1 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:20:0x006c */
    public final S5.w6 f0(String str, String str2) {
        SQLiteException e10;
        Cursor cursorQuery;
        Cursor cursor;
        C1178s3 c1178s3 = this.f7124a;
        C3247p.e(str);
        C3247p.e(str2);
        g();
        i();
        Cursor cursor2 = null;
        try {
            try {
                cursorQuery = Z().query("user_attributes", new String[]{"set_timestamp", "value", "origin"}, "app_id=? and name=?", new String[]{str, str2}, null, null, null);
                try {
                    if (cursorQuery.moveToFirst()) {
                        long j10 = cursorQuery.getLong(0);
                        Object objX = x(cursorQuery, 1);
                        if (objX != null) {
                            S5.w6 w6Var = new S5.w6(str, cursorQuery.getString(2), str2, j10, objX);
                            if (cursorQuery.moveToNext()) {
                                S5.N2 n10 = c1178s3.f7580f;
                                C1178s3.m(n10);
                                n10.f6995f.b(S5.N2.p(str), "Got multiple records for user property, expected one. appId");
                            }
                            cursorQuery.close();
                            return w6Var;
                        }
                    }
                } catch (SQLiteException e11) {
                    e10 = e11;
                    S5.N2 n11 = c1178s3.f7580f;
                    C1178s3.m(n11);
                    n11.f6995f.d("Error querying user property. appId", S5.N2.p(str), c1178s3.f7584j.c(str2), e10);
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
            cursorQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (cursor2 != null) {
                cursor2.close();
            }
            throw th;
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.List] */
    public final List g0(String str) {
        C1178s3 c1178s3 = this.f7124a;
        C3247p.e(str);
        g();
        i();
        ?? arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                c1178s3.getClass();
                cursorQuery = Z().query("user_attributes", new String[]{Constants.NAME, "origin", "set_timestamp", "value"}, "app_id=?", new String[]{str}, null, null, "rowid", "1000");
                if (cursorQuery.moveToFirst()) {
                    do {
                        String string = cursorQuery.getString(0);
                        String string2 = cursorQuery.getString(1);
                        if (string2 == null) {
                            string2 = "";
                        }
                        String str2 = string2;
                        long j10 = cursorQuery.getLong(2);
                        Object objX = x(cursorQuery, 3);
                        if (objX == null) {
                            S5.N2 n10 = c1178s3.f7580f;
                            C1178s3.m(n10);
                            n10.f6995f.b(S5.N2.p(str), "Read invalid user property value, ignoring it. appId");
                        } else {
                            arrayList.add(new S5.w6(str, str2, string, j10, objX));
                        }
                    } while (cursorQuery.moveToNext());
                }
            } catch (SQLiteException e10) {
                S5.N2 n11 = c1178s3.f7580f;
                C1178s3.m(n11);
                n11.f6995f.c(S5.N2.p(str), e10, "Error querying user properties. appId");
                arrayList = Collections.emptyList();
            }
            return arrayList;
        } finally {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0123  */
    /* JADX WARN: Code duplicated, block: B:47:0x0129  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.List] */
    public final List h0(String str, String str2, String str3) throws Throwable {
        Cursor cursor;
        String string;
        Cursor cursorQuery;
        C1178s3 c1178s3 = this.f7124a;
        C3247p.e(str);
        g();
        i();
        ?? arrayList = new ArrayList();
        try {
            try {
                try {
                    ArrayList arrayList2 = new ArrayList(3);
                    try {
                        arrayList2.add(str);
                        StringBuilder sb2 = new StringBuilder("app_id=?");
                        if (!TextUtils.isEmpty(str2)) {
                            arrayList2.add(str2);
                            sb2.append(" and origin=?");
                        }
                        if (!TextUtils.isEmpty(str3)) {
                            StringBuilder sb3 = new StringBuilder(String.valueOf(str3).length() + 1);
                            sb3.append(str3);
                            sb3.append('*');
                            arrayList2.add(sb3.toString());
                            sb2.append(" and name glob ?");
                        }
                        String[] strArr = (String[]) arrayList2.toArray(new String[arrayList2.size()]);
                        SQLiteDatabase sQLiteDatabaseZ = Z();
                        String[] strArr2 = {Constants.NAME, "set_timestamp", "value", "origin"};
                        String string2 = sb2.toString();
                        c1178s3.getClass();
                        cursorQuery = sQLiteDatabaseZ.query("user_attributes", strArr2, string2, strArr, null, null, "rowid", "1001");
                        try {
                            if (cursorQuery.moveToFirst()) {
                                string = str2;
                                do {
                                    try {
                                        int size = arrayList.size();
                                        S5.N2 n10 = c1178s3.f7580f;
                                        if (size >= 1000) {
                                            C1178s3.m(n10);
                                            n10.f6995f.b(1000, "Read more than the max allowed user properties, ignoring excess");
                                            break;
                                        }
                                        String string3 = cursorQuery.getString(0);
                                        long j10 = cursorQuery.getLong(1);
                                        Object objX = x(cursorQuery, 2);
                                        string = cursorQuery.getString(3);
                                        if (objX == null) {
                                            C1178s3.m(n10);
                                            n10.f6995f.d("(2)Read invalid user property value, ignoring it", S5.N2.p(str), string, str3);
                                        } else {
                                            arrayList.add(new S5.w6(str, string, string3, j10, objX));
                                        }
                                    } catch (SQLiteException e10) {
                                        e = e10;
                                        S5.N2 n11 = c1178s3.f7580f;
                                        C1178s3.m(n11);
                                        n11.f6995f.d("(2)Error querying user properties", S5.N2.p(str), string, e);
                                        arrayList = Collections.emptyList();
                                    }
                                } while (cursorQuery.moveToNext());
                            }
                        } catch (SQLiteException e11) {
                            e = e11;
                            string = str2;
                        }
                    } catch (SQLiteException e12) {
                        e = e12;
                        string = str2;
                        cursorQuery = null;
                        S5.N2 n12 = c1178s3.f7580f;
                        C1178s3.m(n12);
                        n12.f6995f.d("(2)Error querying user properties", S5.N2.p(str), string, e);
                        arrayList = Collections.emptyList();
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        return arrayList;
                    }
                } catch (Throwable th) {
                    th = th;
                    if (0 != 0) {
                        cursor.close();
                    }
                    throw th;
                }
            } catch (SQLiteException e13) {
                e = e13;
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            cursor = null;
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    public final boolean i0(C1102i c1102i) {
        g();
        i();
        String str = c1102i.f7366a;
        C3247p.h(str);
        S5.w6 w6VarF0 = f0(str, c1102i.f7368c.f7652b);
        C1178s3 c1178s3 = this.f7124a;
        if (w6VarF0 == null) {
            long jB = B("SELECT COUNT(1) FROM conditional_properties WHERE app_id=?", new String[]{str});
            c1178s3.getClass();
            if (jB >= 1000) {
                return false;
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put(HiAnalyticsConstant.BI_KEY_APP_ID, str);
        contentValues.put("origin", c1102i.f7367b);
        contentValues.put(Constants.NAME, c1102i.f7368c.f7652b);
        Object objZza = c1102i.f7368c.zza();
        C3247p.h(objZza);
        A(contentValues, objZza);
        contentValues.put("active", Boolean.valueOf(c1102i.f7370e));
        contentValues.put("trigger_event_name", c1102i.f7371f);
        contentValues.put("trigger_timeout", Long.valueOf(c1102i.f7373h));
        S5.z6 z6Var = c1178s3.f7583i;
        S5.N2 n10 = c1178s3.f7580f;
        C1178s3.k(z6Var);
        contentValues.put("timed_out_event", S5.z6.S(c1102i.f7372g));
        contentValues.put("creation_timestamp", Long.valueOf(c1102i.f7369d));
        C1178s3.k(c1178s3.f7583i);
        contentValues.put("triggered_event", S5.z6.S(c1102i.f7374i));
        contentValues.put("triggered_timestamp", Long.valueOf(c1102i.f7368c.f7653c));
        contentValues.put("time_to_live", Long.valueOf(c1102i.f7375j));
        contentValues.put("expired_event", S5.z6.S(c1102i.f7376k));
        try {
            if (Z().insertWithOnConflict("conditional_properties", null, contentValues, 5) != -1) {
                return true;
            }
            C1178s3.m(n10);
            n10.f6995f.b(S5.N2.p(str), "Failed to insert/update conditional user property (got -1)");
            return true;
        } catch (SQLiteException e10) {
            C1178s3.m(n10);
            n10.f6995f.c(S5.N2.p(str), e10, "Error storing conditional user property");
            return true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0113  */
    public final C1102i j0(String str, String str2) throws Throwable {
        Cursor cursorQuery;
        C1178s3 c1178s3 = this.f7124a;
        C3247p.e(str);
        C3247p.e(str2);
        g();
        i();
        Cursor cursor = null;
        try {
            cursorQuery = Z().query("conditional_properties", new String[]{"origin", "value", "active", "trigger_event_name", "trigger_timeout", "timed_out_event", "creation_timestamp", "triggered_event", "triggered_timestamp", "time_to_live", "expired_event"}, "app_id=? and name=?", new String[]{str, str2}, null, null, null);
            try {
                try {
                    if (cursorQuery.moveToFirst()) {
                        String string = cursorQuery.getString(0);
                        if (string == null) {
                            string = "";
                        }
                        String str3 = string;
                        Object objX = x(cursorQuery, 1);
                        boolean z10 = cursorQuery.getInt(2) != 0;
                        String string2 = cursorQuery.getString(3);
                        long j10 = cursorQuery.getLong(4);
                        S5.t6 t6VarH = h();
                        byte[] blob = cursorQuery.getBlob(5);
                        Parcelable.Creator<S5.C> creator = S5.C.CREATOR;
                        C1102i c1102i = new C1102i(str, str3, new S5.u6(str2, cursorQuery.getLong(8), objX, str3), cursorQuery.getLong(6), z10, string2, (S5.C) t6VarH.L(blob, creator), j10, (S5.C) h().L(cursorQuery.getBlob(7), creator), cursorQuery.getLong(9), (S5.C) h().L(cursorQuery.getBlob(10), creator));
                        if (cursorQuery.moveToNext()) {
                            S5.N2 n10 = c1178s3.f7580f;
                            C1178s3.m(n10);
                            n10.f6995f.c(S5.N2.p(str), c1178s3.f7584j.c(str2), "Got multiple records for conditional property, expected one");
                        }
                        cursorQuery.close();
                        return c1102i;
                    }
                } catch (SQLiteException e10) {
                    e = e10;
                    S5.N2 n11 = c1178s3.f7580f;
                    C1178s3.m(n11);
                    n11.f6995f.d("Error querying conditional property", S5.N2.p(str), c1178s3.f7584j.c(str2), e);
                }
            } catch (Throwable th) {
                th = th;
                cursor = cursorQuery;
                if (cursor != null) {
                    cursor.close();
                }
                throw th;
            }
        } catch (SQLiteException e11) {
            e = e11;
            cursorQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return null;
    }

    @Override // S5.Z5
    public final void k() {
        V6 v10 = this.f7124a.f7581g;
        C1178s3.m(v10);
        v10.q(new Runnable() { // from class: com.google.android.gms.internal.measurement.C6
            @Override // java.lang.Runnable
            public final void run() {
                G6 g10 = this.f17320a;
                g10.getClass();
                try {
                    SQLiteDatabase sQLiteDatabaseZ = g10.Z();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("elapsed_time", (Long) 0L);
                    sQLiteDatabaseZ.update("raw_events", contentValues, null, null);
                } catch (SQLiteException e10) {
                    S5.N2 n10 = g10.f7124a.f7580f;
                    C1178s3.m(n10);
                    n10.f6995f.b(e10, "Failed to remove elapsed times from raw events table");
                }
            }
        });
    }

    public final void k0(String str, String str2) {
        C3247p.e(str);
        C3247p.e(str2);
        g();
        i();
        try {
            Z().delete("conditional_properties", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e10) {
            C1178s3 c1178s3 = this.f7124a;
            S5.N2 n10 = c1178s3.f7580f;
            C1178s3.m(n10);
            n10.f6995f.d("Error deleting conditional property", S5.N2.p(str), c1178s3.f7584j.c(str2), e10);
        }
    }

    public final void l(String str, boolean z10) {
        C1178s3 c1178s3 = this.f7124a;
        C3247p.e(str);
        g();
        i();
        ContentValues contentValues = new ContentValues();
        contentValues.put("is_app_in_background", Boolean.valueOf(z10));
        try {
            if (Z().update("apps", contentValues, "app_id = ?", new String[]{str}) == 0) {
                S5.N2 n10 = c1178s3.f7580f;
                C1178s3.m(n10);
                n10.f6995f.b(S5.N2.p(str), "Failed to update background status (got -1). appId");
            }
        } catch (SQLiteException e10) {
            S5.N2 n11 = c1178s3.f7580f;
            C1178s3.m(n11);
            n11.f6995f.c(S5.N2.p(str), e10, "Error updating app background status. appId");
        }
    }

    public final List l0(String str, String str2, String str3) {
        C3247p.e(str);
        g();
        i();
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
        return m0(sb2.toString(), (String[]) arrayList.toArray(new String[arrayList.size()]));
    }

    public final void m(C1097h2 c1097h2, boolean z10) {
        g();
        i();
        String strH = c1097h2.H();
        C3247p.h(strH);
        ContentValues contentValues = new ContentValues();
        contentValues.put(HiAnalyticsConstant.BI_KEY_APP_ID, strH);
        S5.p6 p6Var = this.f7088b;
        if (z10) {
            contentValues.put("app_instance_id", (String) null);
        } else if (p6Var.a(strH).j(zzfg.ANALYTICS_STORAGE)) {
            contentValues.put("app_instance_id", c1097h2.I());
        }
        contentValues.put("gmp_app_id", c1097h2.K());
        boolean zJ = p6Var.a(strH).j(zzfg.AD_STORAGE);
        C1178s3 c1178s3 = c1097h2.f7329a;
        if (zJ) {
            V6 v10 = c1178s3.f7581g;
            C1178s3.m(v10);
            v10.g();
            contentValues.put("resettable_device_id_hash", c1097h2.f7333e);
        }
        V6 v11 = c1178s3.f7581g;
        C1178s3.m(v11);
        v11.g();
        contentValues.put("last_bundle_index", Long.valueOf(c1097h2.f7335g));
        V6 v12 = c1178s3.f7581g;
        C1178s3.m(v12);
        v12.g();
        contentValues.put("last_bundle_start_timestamp", Long.valueOf(c1097h2.f7336h));
        V6 v13 = c1178s3.f7581g;
        C1178s3.m(v13);
        v13.g();
        contentValues.put("last_bundle_end_timestamp", Long.valueOf(c1097h2.f7337i));
        contentValues.put("app_version", c1097h2.R());
        V6 v14 = c1178s3.f7581g;
        C1178s3.m(v14);
        v14.g();
        contentValues.put("app_store", c1097h2.f7340l);
        V6 v15 = c1178s3.f7581g;
        C1178s3.m(v15);
        v15.g();
        contentValues.put("gmp_version", Long.valueOf(c1097h2.f7341m));
        V6 v16 = c1178s3.f7581g;
        C1178s3.m(v16);
        v16.g();
        contentValues.put("dev_cert_hash", Long.valueOf(c1097h2.f7342n));
        V6 v17 = c1178s3.f7581g;
        C1178s3.m(v17);
        v17.g();
        contentValues.put("measurement_enabled", Boolean.valueOf(c1097h2.f7343o));
        V6 v18 = c1178s3.f7581g;
        C1178s3.m(v18);
        v18.g();
        contentValues.put("day", Long.valueOf(c1097h2.f7319N));
        V6 v19 = c1178s3.f7581g;
        C1178s3.m(v19);
        v19.g();
        contentValues.put("daily_public_events_count", Long.valueOf(c1097h2.f7320O));
        C1178s3.m(v19);
        v19.g();
        contentValues.put("daily_events_count", Long.valueOf(c1097h2.f7321P));
        C1178s3.m(v19);
        v19.g();
        contentValues.put("daily_conversions_count", Long.valueOf(c1097h2.f7322Q));
        V6 v20 = c1178s3.f7581g;
        C1178s3.m(v20);
        v20.g();
        contentValues.put("config_fetched_time", Long.valueOf(c1097h2.f7327V));
        V6 v21 = c1178s3.f7581g;
        C1178s3.m(v21);
        v21.g();
        contentValues.put("failed_config_fetch_time", Long.valueOf(c1097h2.f7328W));
        contentValues.put("app_version_int", Long.valueOf(c1097h2.T()));
        contentValues.put("firebase_instance_id", c1097h2.N());
        C1178s3.m(v19);
        v19.g();
        contentValues.put("daily_error_events_count", Long.valueOf(c1097h2.f7323R));
        C1178s3.m(v19);
        v19.g();
        contentValues.put("daily_realtime_events_count", Long.valueOf(c1097h2.f7324S));
        C1178s3.m(v19);
        v19.g();
        contentValues.put("health_monitor_sample", c1097h2.f7325T);
        contentValues.put("android_id", (Long) 0L);
        V6 v22 = c1178s3.f7581g;
        C1178s3.m(v22);
        v22.g();
        contentValues.put("adid_reporting_enabled", Boolean.valueOf(c1097h2.f7344p));
        contentValues.put("dynamite_version", Long.valueOf(c1097h2.b()));
        if (p6Var.a(strH).j(zzfg.ANALYTICS_STORAGE)) {
            V6 v23 = c1178s3.f7581g;
            C1178s3.m(v23);
            v23.g();
            contentValues.put("session_stitching_token", c1097h2.f7348t);
        }
        contentValues.put("sgtm_upload_enabled", Boolean.valueOf(c1097h2.C()));
        V6 v24 = c1178s3.f7581g;
        C1178s3.m(v24);
        v24.g();
        contentValues.put("target_os_version", Long.valueOf(c1097h2.f7350v));
        V6 v25 = c1178s3.f7581g;
        C1178s3.m(v25);
        v25.g();
        contentValues.put("session_stitching_token_hash", Long.valueOf(c1097h2.f7351w));
        U3.f17731b.get().getClass();
        C1178s3 c1178s4 = this.f7124a;
        if (c1178s4.f7578d.q(strH, C1198v2.f7687M0)) {
            V6 v26 = c1178s3.f7581g;
            C1178s3.m(v26);
            v26.g();
            contentValues.put("ad_services_version", Integer.valueOf(c1097h2.f7352x));
            V6 v27 = c1178s3.f7581g;
            C1178s3.m(v27);
            v27.g();
            contentValues.put("attribution_eligibility_status", Long.valueOf(c1097h2.f7307B));
        }
        V6 v28 = c1178s3.f7581g;
        C1178s3.m(v28);
        v28.g();
        contentValues.put("unmatched_first_open_without_ad_id", Boolean.valueOf(c1097h2.f7353y));
        contentValues.put("npa_metadata_value", c1097h2.A());
        V6 v29 = c1178s3.f7581g;
        C1178s3.m(v29);
        v29.g();
        contentValues.put("bundle_delivery_index", Long.valueOf(c1097h2.f7311F));
        contentValues.put("sgtm_preview_key", c1097h2.G());
        C1178s3.m(v19);
        v19.g();
        contentValues.put("dma_consent_state", Integer.valueOf(c1097h2.f7309D));
        C1178s3.m(v19);
        v19.g();
        contentValues.put("daily_realtime_dcu_count", Integer.valueOf(c1097h2.f7310E));
        contentValues.put("serialized_npa_metadata", c1097h2.s());
        contentValues.put("client_upload_eligibility", Integer.valueOf(c1097h2.t()));
        V6 v30 = c1178s3.f7581g;
        C1178s3.m(v30);
        v30.g();
        ArrayList arrayList = c1097h2.f7347s;
        S5.N2 n10 = c1178s4.f7580f;
        if (arrayList != null) {
            if (arrayList.isEmpty()) {
                C1178s3.m(n10);
                n10.f6998i.b(strH, "Safelisted events should not be an empty list. appId");
            } else {
                contentValues.put("safelisted_events", TextUtils.join(",", arrayList));
            }
        }
        ((InterfaceC1976z3) C1959y3.f18488b.f18489a.f20515a).getClass();
        C1191u2 c1191u2 = C1198v2.f7681J0;
        C1133m c1133m = c1178s4.f7578d;
        if (c1133m.q(null, c1191u2) && !contentValues.containsKey("safelisted_events")) {
            contentValues.put("safelisted_events", (String) null);
        }
        V6 v31 = c1178s3.f7581g;
        C1178s3.m(v31);
        v31.g();
        contentValues.put("unmatched_pfo", c1097h2.f7354z);
        V6 v32 = c1178s3.f7581g;
        C1178s3.m(v32);
        v32.g();
        contentValues.put("unmatched_uwa", c1097h2.f7306A);
        V6 v33 = c1178s3.f7581g;
        C1178s3.m(v33);
        v33.g();
        contentValues.put("ad_campaign_info", c1097h2.f7313H);
        if (c1133m.q(strH, C1198v2.f7695Q0)) {
            V6 v34 = c1178s3.f7581g;
            C1178s3.m(v34);
            v34.g();
            contentValues.put("last_diagnostics_signal_upload_timestamp", Long.valueOf(c1097h2.f7315J));
        }
        if (c1133m.q(strH, C1198v2.f7731f1)) {
            V6 v35 = c1178s3.f7581g;
            C1178s3.m(v35);
            v35.g();
            contentValues.put("last_session_checkpoint_timestamp", Long.valueOf(c1097h2.f7316K));
            V6 v36 = c1178s3.f7581g;
            C1178s3.m(v36);
            v36.g();
            contentValues.put("is_app_in_background", Boolean.valueOf(c1097h2.f7317L));
            V6 v37 = c1178s3.f7581g;
            C1178s3.m(v37);
            v37.g();
            contentValues.put("session_timeout_millis", Long.valueOf(c1097h2.f7318M));
        }
        try {
            SQLiteDatabase sQLiteDatabaseZ = Z();
            if (sQLiteDatabaseZ.update("apps", contentValues, "app_id = ?", new String[]{strH}) == 0 && sQLiteDatabaseZ.insertWithOnConflict("apps", null, contentValues, 5) == -1) {
                C1178s3.m(n10);
                n10.f6995f.b(S5.N2.p(strH), "Failed to insert/update app (got -1). appId");
            }
        } catch (SQLiteException e10) {
            C1178s3.m(n10);
            n10.f6995f.c(S5.N2.p(strH), e10, "Error storing app. appId");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.List] */
    public final List m0(String str, String[] strArr) {
        C1178s3 c1178s3 = this.f7124a;
        g();
        i();
        ?? arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseZ = Z();
                String[] strArr2 = {HiAnalyticsConstant.BI_KEY_APP_ID, "origin", Constants.NAME, "value", "active", "trigger_event_name", "trigger_timeout", "timed_out_event", "creation_timestamp", "triggered_event", "triggered_timestamp", "time_to_live", "expired_event"};
                c1178s3.getClass();
                cursorQuery = sQLiteDatabaseZ.query("conditional_properties", strArr2, str, strArr, null, null, "rowid", "1001");
                if (cursorQuery.moveToFirst()) {
                    do {
                        if (arrayList.size() >= 1000) {
                            S5.N2 n10 = c1178s3.f7580f;
                            C1178s3.m(n10);
                            n10.f6995f.b(1000, "Read more than the max allowed conditional properties, ignoring extra");
                            break;
                        }
                        String string = cursorQuery.getString(0);
                        String string2 = cursorQuery.getString(1);
                        String string3 = cursorQuery.getString(2);
                        Object objX = x(cursorQuery, 3);
                        boolean z10 = cursorQuery.getInt(4) != 0;
                        String string4 = cursorQuery.getString(5);
                        long j10 = cursorQuery.getLong(6);
                        S5.t6 t6VarH = h();
                        byte[] blob = cursorQuery.getBlob(7);
                        Parcelable.Creator<S5.C> creator = S5.C.CREATOR;
                        S5.C c10 = (S5.C) t6VarH.L(blob, creator);
                        arrayList.add(new C1102i(string, string2, new S5.u6(string3, cursorQuery.getLong(10), objX, string2), cursorQuery.getLong(8), z10, string4, c10, j10, (S5.C) h().L(cursorQuery.getBlob(9), creator), cursorQuery.getLong(11), (S5.C) h().L(cursorQuery.getBlob(12), creator)));
                    } while (cursorQuery.moveToNext());
                }
            } catch (SQLiteException e10) {
                S5.N2 n11 = c1178s3.f7580f;
                C1178s3.m(n11);
                n11.f6995f.b(e10, "Error querying conditional user property value");
                arrayList = Collections.emptyList();
            }
            return arrayList;
        } finally {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:79:0x01ef  */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public final B6 n(long j10, String str, long j11, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15) {
        long j12;
        long j13;
        long j14;
        long j15;
        long j16;
        long j17;
        long j18;
        B6 b10;
        Cursor cursor;
        long j19;
        long j20;
        long j21;
        long j22;
        long j23;
        long j24;
        long j25;
        long j26;
        C1178s3 c1178s3 = this.f7124a;
        C3247p.e(str);
        g();
        i();
        String[] strArr = {str};
        Cursor cursorQuery = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseZ = Z();
                cursorQuery = sQLiteDatabaseZ.query("apps", new String[]{"day", "daily_events_count", "daily_public_events_count", "daily_conversions_count", "daily_error_events_count", "daily_realtime_events_count", "daily_realtime_dcu_count", "daily_registered_triggers_count"}, "app_id=?", new String[]{str}, null, null, null);
                try {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            if (cursorQuery.getLong(0) == j10) {
                                long j27 = cursorQuery.getLong(1);
                                try {
                                    j21 = cursorQuery.getLong(2);
                                    try {
                                        j22 = cursorQuery.getLong(3);
                                        try {
                                            j23 = cursorQuery.getLong(4);
                                            try {
                                                j24 = cursorQuery.getLong(5);
                                                try {
                                                    long j28 = cursorQuery.getLong(6);
                                                    try {
                                                        j20 = cursorQuery.getLong(7);
                                                        j25 = j28;
                                                        j19 = j27;
                                                    } catch (SQLiteException e10) {
                                                        e = e10;
                                                        j18 = 0;
                                                        j16 = j24;
                                                        j17 = j28;
                                                        j15 = j23;
                                                        j14 = j22;
                                                        j13 = j27;
                                                        j12 = j21;
                                                        S5.N2 n10 = c1178s3.f7580f;
                                                        C1178s3.m(n10);
                                                        n10.f6995f.c(S5.N2.p(str), e, "Error updating daily counts. appId");
                                                        b10 = new B6(j12, j13, j14, j15, j16, j17, j18);
                                                    }
                                                } catch (SQLiteException e11) {
                                                    e = e11;
                                                    j18 = 0;
                                                    j17 = 0;
                                                    j16 = j24;
                                                    j15 = j23;
                                                    j26 = j21;
                                                    j14 = j22;
                                                    j13 = j27;
                                                    j12 = j26;
                                                    S5.N2 n11 = c1178s3.f7580f;
                                                    C1178s3.m(n11);
                                                    n11.f6995f.c(S5.N2.p(str), e, "Error updating daily counts. appId");
                                                    b10 = new B6(j12, j13, j14, j15, j16, j17, j18);
                                                    if (cursorQuery != null) {
                                                        cursorQuery.close();
                                                    }
                                                    return b10;
                                                }
                                            } catch (SQLiteException e12) {
                                                e = e12;
                                                j17 = 0;
                                                j18 = 0;
                                                j16 = 0;
                                            }
                                        } catch (SQLiteException e13) {
                                            e = e13;
                                            c1178s3 = c1178s3;
                                            j16 = 0;
                                            j17 = 0;
                                            j18 = 0;
                                            j15 = 0;
                                            j14 = j22;
                                            j13 = j27;
                                            j12 = j21;
                                        }
                                    } catch (SQLiteException e14) {
                                        e = e14;
                                        c1178s3 = c1178s3;
                                        j15 = 0;
                                        j16 = 0;
                                        j17 = 0;
                                        j18 = 0;
                                        j14 = 0;
                                        j13 = j27;
                                        j12 = j21;
                                    }
                                } catch (SQLiteException e15) {
                                    e = e15;
                                    j13 = j27;
                                    j12 = 0;
                                    j14 = 0;
                                    j15 = 0;
                                    j16 = 0;
                                    j17 = 0;
                                    j18 = 0;
                                    S5.N2 n12 = c1178s3.f7580f;
                                    C1178s3.m(n12);
                                    n12.f6995f.c(S5.N2.p(str), e, "Error updating daily counts. appId");
                                    b10 = new B6(j12, j13, j14, j15, j16, j17, j18);
                                    if (cursorQuery != null) {
                                        cursorQuery.close();
                                    }
                                    return b10;
                                }
                            } else {
                                j19 = 0;
                                j20 = 0;
                                j21 = 0;
                                j22 = 0;
                                j23 = 0;
                                j24 = 0;
                                j25 = 0;
                            }
                            if (z10) {
                                j19 += j11;
                            }
                            if (z11) {
                                j21 += j11;
                            }
                            if (z12) {
                                j22 += j11;
                            }
                            if (z13) {
                                j23 += j11;
                            }
                            if (z14) {
                                j24 += j11;
                            }
                            if (z15) {
                                j25 += j11;
                            }
                            try {
                                ContentValues contentValues = new ContentValues();
                                cursor = cursorQuery;
                                try {
                                    contentValues.put("day", Long.valueOf(j10));
                                    contentValues.put("daily_public_events_count", Long.valueOf(j21));
                                    contentValues.put("daily_events_count", Long.valueOf(j19));
                                    contentValues.put("daily_conversions_count", Long.valueOf(j22));
                                    contentValues.put("daily_error_events_count", Long.valueOf(j23));
                                    contentValues.put("daily_realtime_events_count", Long.valueOf(j24));
                                    contentValues.put("daily_realtime_dcu_count", Long.valueOf(j25));
                                    contentValues.put("daily_registered_triggers_count", Long.valueOf(j20));
                                    sQLiteDatabaseZ.update("apps", contentValues, "app_id=?", strArr);
                                    b10 = new B6(j21, j19, j22, j23, j24, j25, j20);
                                    cursorQuery = cursor;
                                } catch (SQLiteException e16) {
                                    e = e16;
                                    cursorQuery = cursor;
                                    long j29 = j24;
                                    j17 = j25;
                                    j18 = j20;
                                    j16 = j29;
                                    j15 = j23;
                                    j26 = j21;
                                    j14 = j22;
                                    j13 = j19;
                                    j12 = j26;
                                    S5.N2 n13 = c1178s3.f7580f;
                                    C1178s3.m(n13);
                                    n13.f6995f.c(S5.N2.p(str), e, "Error updating daily counts. appId");
                                    b10 = new B6(j12, j13, j14, j15, j16, j17, j18);
                                } catch (Throwable th) {
                                    th = th;
                                    cursorQuery = cursor;
                                    if (cursorQuery != null) {
                                        cursorQuery.close();
                                    }
                                    throw th;
                                }
                            } catch (SQLiteException e17) {
                                e = e17;
                                cursor = cursorQuery;
                            }
                        } else {
                            S5.N2 n14 = c1178s3.f7580f;
                            C1178s3.m(n14);
                            n14.f6998i.b(S5.N2.p(str), "Not updating daily counts, app is not known. appId");
                            b10 = B6.f17297g;
                        }
                    } catch (SQLiteException e18) {
                        e = e18;
                        cursorQuery = cursorQuery;
                        j12 = 0;
                        j13 = 0;
                        j14 = 0;
                        j15 = 0;
                        j16 = 0;
                        j17 = 0;
                        j18 = 0;
                        S5.N2 n15 = c1178s3.f7580f;
                        C1178s3.m(n15);
                        n15.f6995f.c(S5.N2.p(str), e, "Error updating daily counts. appId");
                        b10 = new B6(j12, j13, j14, j15, j16, j17, j18);
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        return b10;
                    }
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return b10;
                } catch (Throwable th2) {
                    th = th2;
                    cursor = cursorQuery;
                }
            } catch (SQLiteException e19) {
                e = e19;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:151:0x0453  */
    /* JADX WARN: Code duplicated, block: B:159:? A[SYNTHETIC] */
    public final C1097h2 n0(String str) {
        Throwable th;
        SQLiteException sQLiteException;
        Cursor cursorQuery;
        Throwable th2;
        Boolean boolValueOf;
        String string;
        C1178s3 c1178s3 = this.f7124a;
        C3247p.e(str);
        g();
        i();
        Cursor cursor = null;
        try {
            cursorQuery = Z().query("apps", new String[]{"app_instance_id", "gmp_app_id", "resettable_device_id_hash", "last_bundle_index", "last_bundle_start_timestamp", "last_bundle_end_timestamp", "app_version", "app_store", "gmp_version", "dev_cert_hash", "measurement_enabled", "day", "daily_public_events_count", "daily_events_count", "daily_conversions_count", "config_fetched_time", "failed_config_fetch_time", "app_version_int", "firebase_instance_id", "daily_error_events_count", "daily_realtime_events_count", "health_monitor_sample", "android_id", "adid_reporting_enabled", "admob_app_id", "dynamite_version", "safelisted_events", "ga_app_id", "session_stitching_token", "sgtm_upload_enabled", "target_os_version", "session_stitching_token_hash", "ad_services_version", "unmatched_first_open_without_ad_id", "npa_metadata_value", "attribution_eligibility_status", "sgtm_preview_key", "dma_consent_state", "daily_realtime_dcu_count", "bundle_delivery_index", "serialized_npa_metadata", "unmatched_pfo", "unmatched_uwa", "ad_campaign_info", "client_upload_eligibility", "last_diagnostics_signal_upload_timestamp", "last_session_checkpoint_timestamp", "is_app_in_background", "session_timeout_millis"}, "app_id=?", new String[]{str}, null, null, null);
            try {
                if (cursorQuery.moveToFirst()) {
                    S5.p6 p6Var = this.f7088b;
                    C1097h2 c1097h2 = new C1097h2(p6Var.f7517m, str);
                    C1178s3 c1178s4 = c1097h2.f7329a;
                    C1945x6 c1945x6A = p6Var.a(str);
                    zzfg zzfgVar = zzfg.ANALYTICS_STORAGE;
                    if (c1945x6A.j(zzfgVar)) {
                        c1097h2.J(cursorQuery.getString(0));
                    }
                    boolean z10 = true;
                    c1097h2.L(cursorQuery.getString(1));
                    if (p6Var.a(str).j(zzfg.AD_STORAGE)) {
                        c1097h2.M(cursorQuery.getString(2));
                    }
                    c1097h2.e(cursorQuery.getLong(3));
                    c1097h2.P(cursorQuery.getLong(4));
                    c1097h2.Q(cursorQuery.getLong(5));
                    c1097h2.S(cursorQuery.getString(6));
                    c1097h2.V(cursorQuery.getString(7));
                    c1097h2.W(cursorQuery.getLong(8));
                    c1097h2.a(cursorQuery.getLong(9));
                    c1097h2.d(cursorQuery.isNull(10) || cursorQuery.getInt(10) != 0);
                    c1097h2.i(cursorQuery.getLong(11));
                    c1097h2.j(cursorQuery.getLong(12));
                    c1097h2.k(cursorQuery.getLong(13));
                    c1097h2.l(cursorQuery.getLong(14));
                    c1097h2.f(cursorQuery.getLong(15));
                    c1097h2.g(cursorQuery.getLong(16));
                    c1097h2.U(cursorQuery.isNull(17) ? -2147483648L : cursorQuery.getInt(17));
                    c1097h2.O(cursorQuery.getString(18));
                    c1097h2.n(cursorQuery.getLong(19));
                    c1097h2.m(cursorQuery.getLong(20));
                    c1097h2.z(cursorQuery.getString(21));
                    boolean z11 = cursorQuery.isNull(23) || cursorQuery.getInt(23) != 0;
                    V6 v10 = c1178s4.f7581g;
                    C1178s3.m(v10);
                    v10.g();
                    c1097h2.f7326U |= c1097h2.f7344p != z11;
                    c1097h2.f7344p = z11;
                    c1097h2.c(cursorQuery.isNull(25) ? 0L : cursorQuery.getLong(25));
                    if (!cursorQuery.isNull(26)) {
                        c1097h2.B(Arrays.asList(cursorQuery.getString(26).split(",", -1)));
                    }
                    if (p6Var.a(str).j(zzfgVar)) {
                        String string2 = cursorQuery.getString(28);
                        V6 v11 = c1178s4.f7581g;
                        C1178s3.m(v11);
                        v11.g();
                        c1097h2.f7326U |= !Objects.equals(c1097h2.f7348t, string2);
                        c1097h2.f7348t = string2;
                    }
                    boolean z12 = (cursorQuery.isNull(29) || cursorQuery.getInt(29) == 0) ? false : true;
                    V6 v12 = c1178s4.f7581g;
                    C1178s3.m(v12);
                    v12.g();
                    c1097h2.f7326U |= c1097h2.f7349u != z12;
                    c1097h2.f7349u = z12;
                    c1097h2.r(cursorQuery.getLong(39));
                    String string3 = cursorQuery.getString(36);
                    V6 v13 = c1178s4.f7581g;
                    C1178s3.m(v13);
                    v13.g();
                    c1097h2.f7326U |= c1097h2.f7308C != string3;
                    c1097h2.f7308C = string3;
                    c1097h2.D(cursorQuery.getLong(30));
                    c1097h2.E(cursorQuery.getLong(31));
                    U3.f17731b.get().getClass();
                    C1133m c1133m = c1178s3.f7578d;
                    C1133m c1133m2 = c1178s3.f7578d;
                    if (c1133m.q(str, C1198v2.f7687M0)) {
                        int i10 = cursorQuery.getInt(32);
                        V6 v14 = c1178s4.f7581g;
                        C1178s3.m(v14);
                        v14.g();
                        c1097h2.f7326U |= c1097h2.f7352x != i10;
                        c1097h2.f7352x = i10;
                        c1097h2.F(cursorQuery.getLong(35));
                    }
                    boolean z13 = (cursorQuery.isNull(33) || cursorQuery.getInt(33) == 0) ? false : true;
                    V6 v15 = c1178s4.f7581g;
                    C1178s3.m(v15);
                    v15.g();
                    c1097h2.f7326U |= c1097h2.f7353y != z13;
                    c1097h2.f7353y = z13;
                    if (cursorQuery.isNull(34)) {
                        boolValueOf = null;
                    } else {
                        boolValueOf = Boolean.valueOf(cursorQuery.getInt(34) != 0);
                    }
                    V6 v16 = c1178s4.f7581g;
                    C1178s3.m(v16);
                    v16.g();
                    c1097h2.f7326U |= !Objects.equals(c1097h2.f7345q, boolValueOf);
                    c1097h2.f7345q = boolValueOf;
                    c1097h2.p(cursorQuery.getInt(37));
                    c1097h2.q(cursorQuery.getInt(38));
                    if (cursorQuery.isNull(40)) {
                        string = "";
                    } else {
                        string = cursorQuery.getString(40);
                        C3247p.h(string);
                    }
                    V6 v17 = c1178s4.f7581g;
                    C1178s3.m(v17);
                    v17.g();
                    c1097h2.f7326U |= c1097h2.f7312G != string;
                    c1097h2.f7312G = string;
                    if (!cursorQuery.isNull(41)) {
                        Long lValueOf = Long.valueOf(cursorQuery.getLong(41));
                        V6 v18 = c1178s4.f7581g;
                        C1178s3.m(v18);
                        v18.g();
                        c1097h2.f7326U |= !Objects.equals(c1097h2.f7354z, lValueOf);
                        c1097h2.f7354z = lValueOf;
                    }
                    if (!cursorQuery.isNull(42)) {
                        Long lValueOf2 = Long.valueOf(cursorQuery.getLong(42));
                        V6 v19 = c1178s4.f7581g;
                        C1178s3.m(v19);
                        v19.g();
                        c1097h2.f7326U |= !Objects.equals(c1097h2.f7306A, lValueOf2);
                        c1097h2.f7306A = lValueOf2;
                    }
                    byte[] blob = cursorQuery.getBlob(43);
                    V6 v20 = c1178s4.f7581g;
                    C1178s3.m(v20);
                    v20.g();
                    c1097h2.f7326U |= c1097h2.f7313H != blob;
                    c1097h2.f7313H = blob;
                    if (!cursorQuery.isNull(44)) {
                        int i11 = cursorQuery.getInt(44);
                        V6 v21 = c1178s4.f7581g;
                        C1178s3.m(v21);
                        v21.g();
                        c1097h2.f7326U |= c1097h2.f7314I != i11;
                        c1097h2.f7314I = i11;
                    }
                    if (c1133m2.q(str, C1198v2.f7695Q0) && !cursorQuery.isNull(45)) {
                        c1097h2.u(cursorQuery.getLong(45));
                    }
                    if (c1133m2.q(str, C1198v2.f7731f1)) {
                        if (!cursorQuery.isNull(46)) {
                            c1097h2.v(cursorQuery.getLong(46));
                        }
                        if (!cursorQuery.isNull(47)) {
                            if (cursorQuery.getInt(47) == 0) {
                                z10 = false;
                            }
                            c1097h2.w(z10);
                        }
                        if (!cursorQuery.isNull(48)) {
                            c1097h2.x(cursorQuery.getLong(48));
                        }
                    }
                    V6 v22 = c1178s4.f7581g;
                    C1178s3.m(v22);
                    v22.g();
                    c1097h2.f7326U = false;
                    if (cursorQuery.moveToNext()) {
                        S5.N2 n10 = c1178s3.f7580f;
                        C1178s3.m(n10);
                        n10.f6995f.b(S5.N2.p(str), "Got multiple records for app, expected one. appId");
                    }
                    cursorQuery.close();
                    return c1097h2;
                }
            } catch (SQLiteException e10) {
                sQLiteException = e10;
                try {
                    S5.N2 n11 = c1178s3.f7580f;
                    C1178s3.m(n11);
                    n11.f6995f.c(S5.N2.p(str), sQLiteException, "Error querying app. appId");
                } catch (Throwable th3) {
                    th2 = th3;
                    th = th2;
                    cursor = cursorQuery;
                    if (cursor == null) {
                        throw th;
                    }
                    cursor.close();
                    throw th;
                }
            } catch (Throwable th4) {
                th2 = th4;
                th = th2;
                cursor = cursorQuery;
                if (cursor == null) {
                    throw th;
                }
                cursor.close();
                throw th;
            }
        } catch (SQLiteException e11) {
            sQLiteException = e11;
            cursorQuery = null;
        } catch (Throwable th5) {
            th = th5;
            if (cursor == null) {
                throw th;
            }
            cursor.close();
            throw th;
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0085  */
    public final A6 o(String str) {
        SQLiteException e10;
        Cursor cursorQuery;
        C1178s3 c1178s3 = this.f7124a;
        C3247p.e(str);
        g();
        i();
        Cursor cursor = null;
        try {
            cursorQuery = Z().query("apps", new String[]{"remote_config", "config_last_modified_time", "e_tag"}, "app_id=?", new String[]{str}, null, null, null);
            try {
                try {
                    if (cursorQuery.moveToFirst()) {
                        byte[] blob = cursorQuery.getBlob(0);
                        String string = cursorQuery.getString(1);
                        String string2 = cursorQuery.getString(2);
                        if (cursorQuery.moveToNext()) {
                            S5.N2 n10 = c1178s3.f7580f;
                            C1178s3.m(n10);
                            n10.f6995f.b(S5.N2.p(str), "Got multiple records for app config, expected one. appId");
                        }
                        if (blob != null) {
                            A6 a10 = new A6(blob, string, string2, null);
                            cursorQuery.close();
                            return a10;
                        }
                    }
                } catch (SQLiteException e11) {
                    e10 = e11;
                    S5.N2 n11 = c1178s3.f7580f;
                    C1178s3.m(n11);
                    n11.f6995f.c(S5.N2.p(str), e10, "Error querying remote config. appId");
                }
            } catch (Throwable th) {
                th = th;
                cursor = cursorQuery;
                if (cursor != null) {
                    cursor.close();
                }
                throw th;
            }
        } catch (SQLiteException e12) {
            e10 = e12;
            cursorQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x02b1 A[Catch: all -> 0x02e9, SQLiteException -> 0x02eb, LOOP:2: B:101:0x02ab->B:103:0x02b1, LOOP_END, TryCatch #17 {SQLiteException -> 0x02eb, all -> 0x02e9, blocks: (B:90:0x0266, B:100:0x02a3, B:101:0x02ab, B:103:0x02b1, B:108:0x02ed), top: B:187:0x0266 }] */
    /* JADX WARN: Code duplicated, block: B:118:0x031a  */
    /* JADX WARN: Code duplicated, block: B:121:0x0334  */
    /* JADX WARN: Code duplicated, block: B:123:0x0344  */
    /* JADX WARN: Code duplicated, block: B:127:0x034d  */
    /* JADX WARN: Code duplicated, block: B:146:0x03c0 A[LOOP:0: B:144:0x03ba->B:146:0x03c0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:149:0x0450  */
    /* JADX WARN: Code duplicated, block: B:153:0x0464 A[Catch: SQLiteException -> 0x046f, TRY_LEAVE, TryCatch #12 {SQLiteException -> 0x046f, blocks: (B:151:0x0457, B:153:0x0464), top: B:180:0x0457 }] */
    /* JADX WARN: Code duplicated, block: B:157:0x0471  */
    /* JADX WARN: Code duplicated, block: B:4:0x0027  */
    /* JADX WARN: Code duplicated, block: B:77:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:80:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:84:0x01fc A[LOOP:5: B:82:0x01f6->B:84:0x01fc, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:89:0x025f  */
    /* JADX WARN: Code duplicated, block: B:94:0x0281 A[Catch: all -> 0x029c, SQLiteException -> 0x029e, LOOP:1: B:92:0x027b->B:94:0x0281, LOOP_END, TryCatch #7 {SQLiteException -> 0x029e, blocks: (B:91:0x0274, B:92:0x027b, B:94:0x0281, B:99:0x02a0), top: B:173:0x0274 }] */
    public final long p(String str, P8 p10, String str2, Map map, zzhc zzhcVar, Long l9) throws Throwable {
        C1178s3 c1178s3;
        String str3;
        int i10;
        String str4;
        int iDelete;
        String str5;
        Cursor cursorQuery;
        C1178s3 c1178s4;
        C1133m c1133m;
        char c10;
        int iDelete2;
        S5.N2 n10;
        String str6;
        C1133m c1133m2;
        String str7;
        String str8;
        int iO;
        SQLiteDatabase sQLiteDatabaseZ;
        Cursor cursor;
        Cursor cursorRawQuery;
        S5.N2 n11;
        int i11;
        long j10;
        ArrayList arrayList;
        long jI;
        int iO2;
        int iDelete3;
        int i12;
        ArrayList arrayList2;
        ContentValues contentValues;
        S5.N2 n12;
        long jInsert;
        g();
        i();
        C3247p.h(p10);
        C3247p.e(str);
        g();
        i();
        boolean zV = V();
        String str9 = "measurement_batch";
        String str10 = HiAnalyticsConstant.BI_KEY_APP_ID;
        String str11 = "upload_queue";
        C1178s3 c1178s5 = this.f7124a;
        if (zV) {
            S5.p6 p6Var = this.f7088b;
            long jA = p6Var.f7513i.f6959f.a();
            c1178s5.f7585k.getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (Math.abs(jElapsedRealtime - jA) > ((Long) C1198v2.f7706W.a(null)).longValue()) {
                p6Var.f7513i.f6959f.b(jElapsedRealtime);
                C1191u2 c1191u2 = C1198v2.f7716a1;
                C1133m c1133m3 = c1178s5.f7578d;
                boolean zQ = c1133m3.q(null, c1191u2);
                S5.N2 n13 = c1178s5.f7580f;
                if (zQ && c1133m3.q(null, C1198v2.f7695Q0)) {
                    g();
                    i();
                    String str12 = ",";
                    if (V()) {
                        HashMap map2 = new HashMap();
                        SQLiteDatabase sQLiteDatabaseZ2 = Z();
                        sQLiteDatabaseZ2.beginTransaction();
                        try {
                            try {
                                String strJ = J();
                                str5 = "Error deleting over the limit queued batches. appId";
                                iDelete2 = 0;
                                while (true) {
                                    try {
                                        ArrayList arrayList3 = new ArrayList();
                                        c1178s4 = c1178s5;
                                        try {
                                            c1133m = c1133m3;
                                            try {
                                                cursorQuery = sQLiteDatabaseZ2.query("upload_queue", new String[]{"rowid", str10, str9}, strJ, null, null, null, "rowid ASC", String.valueOf(((Integer) C1198v2.f7670E.a(null)).intValue()));
                                                try {
                                                    try {
                                                        if (cursorQuery.moveToFirst()) {
                                                            int i13 = 0;
                                                            while (true) {
                                                                long j11 = cursorQuery.getLong(i13);
                                                                str8 = strJ;
                                                                String string = cursorQuery.getString(1);
                                                                C3247p.h(string);
                                                                arrayList3.add(Long.valueOf(j11));
                                                                int I10 = h().I(string, cursorQuery.getBlob(2));
                                                                if (I10 > 0) {
                                                                    Long l10 = (Long) map2.get(string);
                                                                    try {
                                                                        map2.put(string, Long.valueOf((l10 == null ? 0L : l10.longValue()) + ((long) I10)));
                                                                    } catch (SQLiteException e10) {
                                                                        e = e10;
                                                                        c10 = ')';
                                                                        map2.clear();
                                                                        C1178s3.m(n13);
                                                                        n13.f6995f.b(e, "Error querying or deleting stale upload queue batches for diagnostics");
                                                                        if (cursorQuery != null) {
                                                                            cursorQuery.close();
                                                                        }
                                                                        sQLiteDatabaseZ2.endTransaction();
                                                                        iDelete2 = 0;
                                                                    }
                                                                } else {
                                                                    str9 = str9;
                                                                    str10 = str10;
                                                                }
                                                                if (!cursorQuery.moveToNext()) {
                                                                    break;
                                                                }
                                                                i13 = 0;
                                                                str9 = str9;
                                                                strJ = str8;
                                                                str10 = str10;
                                                            }
                                                            cursorQuery.close();
                                                            try {
                                                                if (arrayList3.isEmpty()) {
                                                                    c10 = ')';
                                                                    break;
                                                                }
                                                                String strJoin = TextUtils.join(",", arrayList3);
                                                                StringBuilder sb2 = new StringBuilder(String.valueOf(strJoin).length() + 11);
                                                                sb2.append("rowid in (");
                                                                sb2.append(strJoin);
                                                                c10 = ')';
                                                                try {
                                                                    sb2.append(')');
                                                                    iDelete2 += sQLiteDatabaseZ2.delete("upload_queue", sb2.toString(), null);
                                                                    str9 = str9;
                                                                    strJ = str8;
                                                                    str10 = str10;
                                                                    c1178s5 = c1178s4;
                                                                    c1133m3 = c1133m;
                                                                } catch (SQLiteException e11) {
                                                                    e = e11;
                                                                }
                                                            } catch (SQLiteException e12) {
                                                                e = e12;
                                                                c10 = ')';
                                                                cursorQuery = null;
                                                                map2.clear();
                                                                C1178s3.m(n13);
                                                                n13.f6995f.b(e, "Error querying or deleting stale upload queue batches for diagnostics");
                                                                if (cursorQuery != null) {
                                                                    cursorQuery.close();
                                                                }
                                                                sQLiteDatabaseZ2.endTransaction();
                                                                iDelete2 = 0;
                                                            }
                                                            e = e11;
                                                            cursorQuery = null;
                                                            map2.clear();
                                                            C1178s3.m(n13);
                                                            n13.f6995f.b(e, "Error querying or deleting stale upload queue batches for diagnostics");
                                                            if (cursorQuery != null) {
                                                                cursorQuery.close();
                                                            }
                                                            sQLiteDatabaseZ2.endTransaction();
                                                            iDelete2 = 0;
                                                            if (iDelete2 > 0) {
                                                                C1178s3.m(n13);
                                                                n13.f7003n.b(Integer.valueOf(iDelete2), "Deleted stale MeasurementBatch rows from upload_queue. rowsDeleted");
                                                            }
                                                            for (Map.Entry entry : map2.entrySet()) {
                                                                R((String) entry.getKey(), "event_dropped_count", "sgtm_queue_expired", ((Long) entry.getValue()).longValue(), 0L);
                                                                str12 = str12;
                                                                str11 = str11;
                                                                n13 = n13;
                                                                str9 = str9;
                                                                c10 = ')';
                                                            }
                                                            n10 = n13;
                                                            str4 = str11;
                                                            str3 = str9;
                                                            str6 = str5;
                                                            c1178s3 = c1178s4;
                                                            c1133m2 = c1133m;
                                                            i10 = 0;
                                                            str7 = str12;
                                                        } else {
                                                            str9 = str9;
                                                            str10 = str10;
                                                            c10 = ')';
                                                            try {
                                                                cursorQuery.close();
                                                                break;
                                                            } catch (SQLiteException e13) {
                                                                e = e13;
                                                                map2.clear();
                                                                C1178s3.m(n13);
                                                                n13.f6995f.b(e, "Error querying or deleting stale upload queue batches for diagnostics");
                                                                if (cursorQuery != null) {
                                                                    cursorQuery.close();
                                                                }
                                                                sQLiteDatabaseZ2.endTransaction();
                                                                iDelete2 = 0;
                                                            }
                                                        }
                                                    } catch (SQLiteException e14) {
                                                        e = e14;
                                                        str9 = str9;
                                                        str10 = str10;
                                                    }
                                                } catch (Throwable th) {
                                                    th = th;
                                                    if (cursorQuery != null) {
                                                        cursorQuery.close();
                                                    }
                                                    sQLiteDatabaseZ2.endTransaction();
                                                    throw th;
                                                }
                                            } catch (SQLiteException e15) {
                                                e = e15;
                                                str9 = str9;
                                                str10 = str10;
                                                c10 = ')';
                                                cursorQuery = null;
                                                map2.clear();
                                                C1178s3.m(n13);
                                                n13.f6995f.b(e, "Error querying or deleting stale upload queue batches for diagnostics");
                                                if (cursorQuery != null) {
                                                    cursorQuery.close();
                                                }
                                                sQLiteDatabaseZ2.endTransaction();
                                                iDelete2 = 0;
                                                if (iDelete2 > 0) {
                                                    C1178s3.m(n13);
                                                    n13.f7003n.b(Integer.valueOf(iDelete2), "Deleted stale MeasurementBatch rows from upload_queue. rowsDeleted");
                                                }
                                                while (r0.hasNext()) {
                                                    R((String) entry.getKey(), "event_dropped_count", "sgtm_queue_expired", ((Long) entry.getValue()).longValue(), 0L);
                                                    str12 = str12;
                                                    str11 = str11;
                                                    n13 = n13;
                                                    str9 = str9;
                                                    c10 = ')';
                                                }
                                                n10 = n13;
                                                str4 = str11;
                                                str3 = str9;
                                                str6 = str5;
                                                c1178s3 = c1178s4;
                                                c1133m2 = c1133m;
                                                i10 = 0;
                                                str7 = str12;
                                                C3247p.e(str);
                                                g();
                                                i();
                                                iO = c1133m2.o(str, C1198v2.f7664B);
                                                if (iO > 0) {
                                                    sQLiteDatabaseZ = Z();
                                                    sQLiteDatabaseZ.beginTransaction();
                                                    try {
                                                        cursorRawQuery = sQLiteDatabaseZ.rawQuery("SELECT rowid, measurement_batch FROM upload_queue WHERE app_id=? ORDER BY rowid DESC LIMIT -1 OFFSET ?", new String[]{str, String.valueOf(iO)});
                                                        try {
                                                            try {
                                                                arrayList = new ArrayList();
                                                                jI = 0;
                                                                while (cursorRawQuery.moveToNext()) {
                                                                    arrayList.add(Long.valueOf(cursorRawQuery.getLong(i10)));
                                                                    jI += (long) h().I(str, cursorRawQuery.getBlob(1));
                                                                }
                                                                cursorRawQuery.close();
                                                                iO2 = c1133m2.o(str, C1198v2.f7670E);
                                                                iDelete3 = i10;
                                                                i12 = iDelete3;
                                                                while (i12 < arrayList.size()) {
                                                                    int i14 = i12 + iO2;
                                                                    String strJoin2 = TextUtils.join(str7, arrayList.subList(i12, Math.min(i14, arrayList.size())));
                                                                    StringBuilder sb3 = new StringBuilder(String.valueOf(strJoin2).length() + 11);
                                                                    sb3.append("rowid in (");
                                                                    sb3.append(strJoin2);
                                                                    sb3.append(')');
                                                                    iDelete3 += sQLiteDatabaseZ.delete(str4, sb3.toString(), null);
                                                                    i12 = i14;
                                                                }
                                                                sQLiteDatabaseZ.setTransactionSuccessful();
                                                                sQLiteDatabaseZ.endTransaction();
                                                                i11 = iDelete3;
                                                                j10 = jI;
                                                                n11 = n10;
                                                            } catch (SQLiteException e16) {
                                                                e = e16;
                                                                C1178s3.m(n10);
                                                                n11 = n10;
                                                                n11.f6995f.c(S5.N2.p(str), e, str6);
                                                                if (cursorRawQuery != null) {
                                                                    cursorRawQuery.close();
                                                                }
                                                                sQLiteDatabaseZ.endTransaction();
                                                                i11 = i10;
                                                                j10 = 0;
                                                            }
                                                        } catch (Throwable th2) {
                                                            th = th2;
                                                            cursor = cursorRawQuery;
                                                            if (cursor != null) {
                                                                cursor.close();
                                                            }
                                                            sQLiteDatabaseZ.endTransaction();
                                                            throw th;
                                                        }
                                                    } catch (SQLiteException e17) {
                                                        e = e17;
                                                        cursorRawQuery = null;
                                                    } catch (Throwable th3) {
                                                        th = th3;
                                                        cursor = null;
                                                        if (cursor != null) {
                                                            cursor.close();
                                                        }
                                                        sQLiteDatabaseZ.endTransaction();
                                                        throw th;
                                                    }
                                                    if (i11 > 0) {
                                                        C1178s3.m(n11);
                                                        n11.f7002m.d("Deleted over the limit queued batches. appId, deletedEntries, deletedEvents", S5.N2.p(str), Integer.valueOf(i11), Long.valueOf(j10));
                                                    }
                                                    if (j10 > 0) {
                                                        R(str, "event_dropped_count", "sgtm_queue_over_limit", j10, 0L);
                                                    }
                                                }
                                                arrayList2 = new ArrayList();
                                                for (Map.Entry entry2 : map.entrySet()) {
                                                    String str13 = (String) entry2.getKey();
                                                    String str14 = (String) entry2.getValue();
                                                    StringBuilder sb4 = new StringBuilder(String.valueOf(str13).length() + 1 + String.valueOf(str14).length());
                                                    sb4.append(str13);
                                                    sb4.append('=');
                                                    sb4.append(str14);
                                                    arrayList2.add(sb4.toString());
                                                }
                                                byte[] bArrB = p10.b();
                                                contentValues = new ContentValues();
                                                contentValues.put(str10, str);
                                                contentValues.put(str3, bArrB);
                                                contentValues.put("upload_uri", str2);
                                                contentValues.put("upload_headers", TextUtils.join("\r\n", arrayList2));
                                                contentValues.put("upload_type", Integer.valueOf(zzhcVar.zza()));
                                                C1178s3 c1178s6 = c1178s3;
                                                p370x5.b bVar = c1178s6.f7585k;
                                                n12 = c1178s6.f7580f;
                                                bVar.getClass();
                                                contentValues.put("creation_timestamp", Long.valueOf(System.currentTimeMillis()));
                                                contentValues.put("retry_count", Integer.valueOf(i10));
                                                if (l9 != null) {
                                                    contentValues.put("associated_row_id", l9);
                                                }
                                                jInsert = Z().insert(str4, null, contentValues);
                                                if (jInsert == -1) {
                                                    return jInsert;
                                                }
                                                C1178s3.m(n12);
                                                n12.f6995f.b(str, "Failed to insert MeasurementBatch (got -1) to upload_queue. appId");
                                                return -1L;
                                            }
                                        } catch (SQLiteException e18) {
                                            e = e18;
                                            c1133m = c1133m3;
                                            str9 = str9;
                                            str10 = str10;
                                            c10 = ')';
                                            cursorQuery = null;
                                            map2.clear();
                                            C1178s3.m(n13);
                                            n13.f6995f.b(e, "Error querying or deleting stale upload queue batches for diagnostics");
                                            if (cursorQuery != null) {
                                                cursorQuery.close();
                                            }
                                            sQLiteDatabaseZ2.endTransaction();
                                            iDelete2 = 0;
                                            if (iDelete2 > 0) {
                                                C1178s3.m(n13);
                                                n13.f7003n.b(Integer.valueOf(iDelete2), "Deleted stale MeasurementBatch rows from upload_queue. rowsDeleted");
                                            }
                                            while (r0.hasNext()) {
                                                R((String) entry.getKey(), "event_dropped_count", "sgtm_queue_expired", ((Long) entry.getValue()).longValue(), 0L);
                                                str12 = str12;
                                                str11 = str11;
                                                n13 = n13;
                                                str9 = str9;
                                                c10 = ')';
                                            }
                                            n10 = n13;
                                            str4 = str11;
                                            str3 = str9;
                                            str6 = str5;
                                            c1178s3 = c1178s4;
                                            c1133m2 = c1133m;
                                            i10 = 0;
                                            str7 = str12;
                                            C3247p.e(str);
                                            g();
                                            i();
                                            iO = c1133m2.o(str, C1198v2.f7664B);
                                            if (iO > 0) {
                                                sQLiteDatabaseZ = Z();
                                                sQLiteDatabaseZ.beginTransaction();
                                                cursorRawQuery = sQLiteDatabaseZ.rawQuery("SELECT rowid, measurement_batch FROM upload_queue WHERE app_id=? ORDER BY rowid DESC LIMIT -1 OFFSET ?", new String[]{str, String.valueOf(iO)});
                                                arrayList = new ArrayList();
                                                jI = 0;
                                                while (cursorRawQuery.moveToNext()) {
                                                    arrayList.add(Long.valueOf(cursorRawQuery.getLong(i10)));
                                                    jI += (long) h().I(str, cursorRawQuery.getBlob(1));
                                                }
                                                cursorRawQuery.close();
                                                iO2 = c1133m2.o(str, C1198v2.f7670E);
                                                iDelete3 = i10;
                                                i12 = iDelete3;
                                                while (i12 < arrayList.size()) {
                                                    int i15 = i12 + iO2;
                                                    String strJoin3 = TextUtils.join(str7, arrayList.subList(i12, Math.min(i15, arrayList.size())));
                                                    StringBuilder sb5 = new StringBuilder(String.valueOf(strJoin3).length() + 11);
                                                    sb5.append("rowid in (");
                                                    sb5.append(strJoin3);
                                                    sb5.append(')');
                                                    iDelete3 += sQLiteDatabaseZ.delete(str4, sb5.toString(), null);
                                                    i12 = i15;
                                                }
                                                sQLiteDatabaseZ.setTransactionSuccessful();
                                                sQLiteDatabaseZ.endTransaction();
                                                i11 = iDelete3;
                                                j10 = jI;
                                                n11 = n10;
                                                if (i11 > 0) {
                                                    C1178s3.m(n11);
                                                    n11.f7002m.d("Deleted over the limit queued batches. appId, deletedEntries, deletedEvents", S5.N2.p(str), Integer.valueOf(i11), Long.valueOf(j10));
                                                }
                                                if (j10 > 0) {
                                                    R(str, "event_dropped_count", "sgtm_queue_over_limit", j10, 0L);
                                                }
                                            }
                                            arrayList2 = new ArrayList();
                                            while (r1.hasNext()) {
                                                String str15 = (String) entry2.getKey();
                                                String str16 = (String) entry2.getValue();
                                                StringBuilder sb6 = new StringBuilder(String.valueOf(str15).length() + 1 + String.valueOf(str16).length());
                                                sb6.append(str15);
                                                sb6.append('=');
                                                sb6.append(str16);
                                                arrayList2.add(sb6.toString());
                                            }
                                            byte[] bArrB2 = p10.b();
                                            contentValues = new ContentValues();
                                            contentValues.put(str10, str);
                                            contentValues.put(str3, bArrB2);
                                            contentValues.put("upload_uri", str2);
                                            contentValues.put("upload_headers", TextUtils.join("\r\n", arrayList2));
                                            contentValues.put("upload_type", Integer.valueOf(zzhcVar.zza()));
                                            C1178s3 c1178s7 = c1178s3;
                                            p370x5.b bVar2 = c1178s7.f7585k;
                                            n12 = c1178s7.f7580f;
                                            bVar2.getClass();
                                            contentValues.put("creation_timestamp", Long.valueOf(System.currentTimeMillis()));
                                            contentValues.put("retry_count", Integer.valueOf(i10));
                                            if (l9 != null) {
                                                contentValues.put("associated_row_id", l9);
                                            }
                                            jInsert = Z().insert(str4, null, contentValues);
                                            if (jInsert == -1) {
                                                return jInsert;
                                            }
                                            C1178s3.m(n12);
                                            n12.f6995f.b(str, "Failed to insert MeasurementBatch (got -1) to upload_queue. appId");
                                            return -1L;
                                        }
                                    } catch (SQLiteException e19) {
                                        e = e19;
                                        c1178s4 = c1178s5;
                                        c1133m = c1133m3;
                                        str9 = str9;
                                        str10 = str10;
                                        c10 = ')';
                                        cursorQuery = null;
                                        map2.clear();
                                        C1178s3.m(n13);
                                        n13.f6995f.b(e, "Error querying or deleting stale upload queue batches for diagnostics");
                                        if (cursorQuery != null) {
                                            cursorQuery.close();
                                        }
                                        sQLiteDatabaseZ2.endTransaction();
                                        iDelete2 = 0;
                                        if (iDelete2 > 0) {
                                            C1178s3.m(n13);
                                            n13.f7003n.b(Integer.valueOf(iDelete2), "Deleted stale MeasurementBatch rows from upload_queue. rowsDeleted");
                                        }
                                        while (r0.hasNext()) {
                                            R((String) entry.getKey(), "event_dropped_count", "sgtm_queue_expired", ((Long) entry.getValue()).longValue(), 0L);
                                            str12 = str12;
                                            str11 = str11;
                                            n13 = n13;
                                            str9 = str9;
                                            c10 = ')';
                                        }
                                        n10 = n13;
                                        str4 = str11;
                                        str3 = str9;
                                        str6 = str5;
                                        c1178s3 = c1178s4;
                                        c1133m2 = c1133m;
                                        i10 = 0;
                                        str7 = str12;
                                        C3247p.e(str);
                                        g();
                                        i();
                                        iO = c1133m2.o(str, C1198v2.f7664B);
                                        if (iO > 0) {
                                            sQLiteDatabaseZ = Z();
                                            sQLiteDatabaseZ.beginTransaction();
                                            cursorRawQuery = sQLiteDatabaseZ.rawQuery("SELECT rowid, measurement_batch FROM upload_queue WHERE app_id=? ORDER BY rowid DESC LIMIT -1 OFFSET ?", new String[]{str, String.valueOf(iO)});
                                            arrayList = new ArrayList();
                                            jI = 0;
                                            while (cursorRawQuery.moveToNext()) {
                                                arrayList.add(Long.valueOf(cursorRawQuery.getLong(i10)));
                                                jI += (long) h().I(str, cursorRawQuery.getBlob(1));
                                            }
                                            cursorRawQuery.close();
                                            iO2 = c1133m2.o(str, C1198v2.f7670E);
                                            iDelete3 = i10;
                                            i12 = iDelete3;
                                            while (i12 < arrayList.size()) {
                                                int i16 = i12 + iO2;
                                                String strJoin4 = TextUtils.join(str7, arrayList.subList(i12, Math.min(i16, arrayList.size())));
                                                StringBuilder sb7 = new StringBuilder(String.valueOf(strJoin4).length() + 11);
                                                sb7.append("rowid in (");
                                                sb7.append(strJoin4);
                                                sb7.append(')');
                                                iDelete3 += sQLiteDatabaseZ.delete(str4, sb7.toString(), null);
                                                i12 = i16;
                                            }
                                            sQLiteDatabaseZ.setTransactionSuccessful();
                                            sQLiteDatabaseZ.endTransaction();
                                            i11 = iDelete3;
                                            j10 = jI;
                                            n11 = n10;
                                            if (i11 > 0) {
                                                C1178s3.m(n11);
                                                n11.f7002m.d("Deleted over the limit queued batches. appId, deletedEntries, deletedEvents", S5.N2.p(str), Integer.valueOf(i11), Long.valueOf(j10));
                                            }
                                            if (j10 > 0) {
                                                R(str, "event_dropped_count", "sgtm_queue_over_limit", j10, 0L);
                                            }
                                        }
                                        arrayList2 = new ArrayList();
                                        while (r1.hasNext()) {
                                            String str17 = (String) entry2.getKey();
                                            String str18 = (String) entry2.getValue();
                                            StringBuilder sb8 = new StringBuilder(String.valueOf(str17).length() + 1 + String.valueOf(str18).length());
                                            sb8.append(str17);
                                            sb8.append('=');
                                            sb8.append(str18);
                                            arrayList2.add(sb8.toString());
                                        }
                                        byte[] bArrB3 = p10.b();
                                        contentValues = new ContentValues();
                                        contentValues.put(str10, str);
                                        contentValues.put(str3, bArrB3);
                                        contentValues.put("upload_uri", str2);
                                        contentValues.put("upload_headers", TextUtils.join("\r\n", arrayList2));
                                        contentValues.put("upload_type", Integer.valueOf(zzhcVar.zza()));
                                        C1178s3 c1178s8 = c1178s3;
                                        p370x5.b bVar3 = c1178s8.f7585k;
                                        n12 = c1178s8.f7580f;
                                        bVar3.getClass();
                                        contentValues.put("creation_timestamp", Long.valueOf(System.currentTimeMillis()));
                                        contentValues.put("retry_count", Integer.valueOf(i10));
                                        if (l9 != null) {
                                            contentValues.put("associated_row_id", l9);
                                        }
                                        jInsert = Z().insert(str4, null, contentValues);
                                        if (jInsert == -1) {
                                            return jInsert;
                                        }
                                        C1178s3.m(n12);
                                        n12.f6995f.b(str, "Failed to insert MeasurementBatch (got -1) to upload_queue. appId");
                                        return -1L;
                                    }
                                }
                                sQLiteDatabaseZ2.setTransactionSuccessful();
                                sQLiteDatabaseZ2.endTransaction();
                            } catch (Throwable th4) {
                                th = th4;
                                cursorQuery = null;
                                if (cursorQuery != null) {
                                    cursorQuery.close();
                                }
                                sQLiteDatabaseZ2.endTransaction();
                                throw th;
                            }
                        } catch (SQLiteException e20) {
                            e = e20;
                            str5 = "Error deleting over the limit queued batches. appId";
                        }
                        if (iDelete2 > 0) {
                            C1178s3.m(n13);
                            n13.f7003n.b(Integer.valueOf(iDelete2), "Deleted stale MeasurementBatch rows from upload_queue. rowsDeleted");
                        }
                        while (r0.hasNext()) {
                            R((String) entry.getKey(), "event_dropped_count", "sgtm_queue_expired", ((Long) entry.getValue()).longValue(), 0L);
                            str12 = str12;
                            str11 = str11;
                            n13 = n13;
                            str9 = str9;
                            c10 = ')';
                        }
                        n10 = n13;
                        str4 = str11;
                        str3 = str9;
                        str6 = str5;
                        c1178s3 = c1178s4;
                        c1133m2 = c1133m;
                        i10 = 0;
                        str7 = str12;
                    } else {
                        str7 = ",";
                        str6 = "Error deleting over the limit queued batches. appId";
                        n10 = n13;
                        c1178s3 = c1178s5;
                        str3 = "measurement_batch";
                        str10 = HiAnalyticsConstant.BI_KEY_APP_ID;
                        i10 = 0;
                        c1133m2 = c1133m3;
                        str4 = "upload_queue";
                    }
                    C3247p.e(str);
                    g();
                    i();
                    iO = c1133m2.o(str, C1198v2.f7664B);
                    if (iO > 0) {
                        sQLiteDatabaseZ = Z();
                        sQLiteDatabaseZ.beginTransaction();
                        cursorRawQuery = sQLiteDatabaseZ.rawQuery("SELECT rowid, measurement_batch FROM upload_queue WHERE app_id=? ORDER BY rowid DESC LIMIT -1 OFFSET ?", new String[]{str, String.valueOf(iO)});
                        arrayList = new ArrayList();
                        jI = 0;
                        while (cursorRawQuery.moveToNext()) {
                            arrayList.add(Long.valueOf(cursorRawQuery.getLong(i10)));
                            jI += (long) h().I(str, cursorRawQuery.getBlob(1));
                        }
                        cursorRawQuery.close();
                        iO2 = c1133m2.o(str, C1198v2.f7670E);
                        iDelete3 = i10;
                        i12 = iDelete3;
                        while (i12 < arrayList.size()) {
                            int i17 = i12 + iO2;
                            String strJoin5 = TextUtils.join(str7, arrayList.subList(i12, Math.min(i17, arrayList.size())));
                            StringBuilder sb9 = new StringBuilder(String.valueOf(strJoin5).length() + 11);
                            sb9.append("rowid in (");
                            sb9.append(strJoin5);
                            sb9.append(')');
                            iDelete3 += sQLiteDatabaseZ.delete(str4, sb9.toString(), null);
                            i12 = i17;
                        }
                        sQLiteDatabaseZ.setTransactionSuccessful();
                        sQLiteDatabaseZ.endTransaction();
                        i11 = iDelete3;
                        j10 = jI;
                        n11 = n10;
                        if (i11 > 0) {
                            C1178s3.m(n11);
                            n11.f7002m.d("Deleted over the limit queued batches. appId, deletedEntries, deletedEvents", S5.N2.p(str), Integer.valueOf(i11), Long.valueOf(j10));
                        }
                        if (j10 > 0) {
                            R(str, "event_dropped_count", "sgtm_queue_over_limit", j10, 0L);
                        }
                    }
                } else {
                    c1178s3 = c1178s5;
                    str3 = "measurement_batch";
                    str10 = HiAnalyticsConstant.BI_KEY_APP_ID;
                    i10 = 0;
                    str4 = "upload_queue";
                    g();
                    i();
                    if (V() && (iDelete = Z().delete(str4, J(), new String[0])) > 0) {
                        C1178s3.m(n13);
                        n13.f7003n.b(Integer.valueOf(iDelete), "Deleted stale MeasurementBatch rows from upload_queue. rowsDeleted");
                    }
                    C3247p.e(str);
                    g();
                    i();
                    try {
                        int iO3 = c1133m3.o(str, C1198v2.f7664B);
                        if (iO3 > 0) {
                            Z().delete(str4, "rowid in (SELECT rowid FROM upload_queue WHERE app_id=? ORDER BY rowid DESC LIMIT -1 OFFSET ?)", new String[]{str, String.valueOf(iO3)});
                        }
                    } catch (SQLiteException e21) {
                        C1178s3.m(n13);
                        n13.f6995f.c(S5.N2.p(str), e21, "Error deleting over the limit queued batches. appId");
                    }
                }
            } else {
                c1178s3 = c1178s5;
                str3 = "measurement_batch";
                str10 = HiAnalyticsConstant.BI_KEY_APP_ID;
                i10 = 0;
                str4 = "upload_queue";
            }
        } else {
            c1178s3 = c1178s5;
            str3 = "measurement_batch";
            str10 = HiAnalyticsConstant.BI_KEY_APP_ID;
            i10 = 0;
            str4 = "upload_queue";
        }
        arrayList2 = new ArrayList();
        while (r1.hasNext()) {
            String str19 = (String) entry2.getKey();
            String str110 = (String) entry2.getValue();
            StringBuilder sb10 = new StringBuilder(String.valueOf(str19).length() + 1 + String.valueOf(str110).length());
            sb10.append(str19);
            sb10.append('=');
            sb10.append(str110);
            arrayList2.add(sb10.toString());
        }
        byte[] bArrB4 = p10.b();
        contentValues = new ContentValues();
        contentValues.put(str10, str);
        contentValues.put(str3, bArrB4);
        contentValues.put("upload_uri", str2);
        contentValues.put("upload_headers", TextUtils.join("\r\n", arrayList2));
        contentValues.put("upload_type", Integer.valueOf(zzhcVar.zza()));
        C1178s3 c1178s9 = c1178s3;
        p370x5.b bVar4 = c1178s9.f7585k;
        n12 = c1178s9.f7580f;
        bVar4.getClass();
        contentValues.put("creation_timestamp", Long.valueOf(System.currentTimeMillis()));
        contentValues.put("retry_count", Integer.valueOf(i10));
        if (l9 != null) {
            contentValues.put("associated_row_id", l9);
        }
        try {
            jInsert = Z().insert(str4, null, contentValues);
            if (jInsert == -1) {
                return jInsert;
            }
            C1178s3.m(n12);
            n12.f6995f.b(str, "Failed to insert MeasurementBatch (got -1) to upload_queue. appId");
            return -1L;
        } catch (SQLiteException e22) {
            C1178s3.m(n12);
            n12.f6995f.c(str, e22, "Error storing MeasurementBatch to upload_queue. appId");
            return -1L;
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00f1  */
    public final List q(String str, S5.V5 v10, int i10) throws Throwable {
        List listEmptyList;
        g();
        i();
        Cursor cursorQuery = null;
        try {
            StringBuilder sb2 = new StringBuilder();
            ArrayList arrayList = new ArrayList();
            if (TextUtils.isEmpty(str)) {
                sb2.append("1=1");
            } else {
                sb2.append("app_id=?");
                arrayList.add(str);
            }
            sb2.append(K(v10.f7131a));
            sb2.append(" AND NOT ");
            sb2.append(J());
            cursorQuery = Z().query("upload_queue", new String[]{"rowId", HiAnalyticsConstant.BI_KEY_APP_ID, "measurement_batch", "upload_uri", "upload_headers", "upload_type", "retry_count", "creation_timestamp", "associated_row_id", "last_upload_timestamp"}, sb2.toString(), (String[]) arrayList.toArray(new String[0]), null, null, "creation_timestamp ASC", i10 > 0 ? String.valueOf(i10) : null);
            ArrayList arrayList2 = new ArrayList();
            while (cursorQuery.moveToNext()) {
                long j10 = cursorQuery.getLong(0);
                String string = cursorQuery.getString(1);
                C3247p.h(string);
                S5.s6 s6VarI = I(j10, string, cursorQuery.getBlob(2), cursorQuery.getString(3), cursorQuery.getString(4), cursorQuery.getInt(5), cursorQuery.getInt(6), cursorQuery.getLong(7), cursorQuery.getLong(8), cursorQuery.getLong(9));
                if (s6VarI != null) {
                    arrayList2.add(s6VarI);
                }
            }
            listEmptyList = arrayList2;
        } catch (SQLiteException e10) {
            try {
                S5.N2 n10 = this.f7124a.f7580f;
                C1178s3.m(n10);
                n10.f6995f.c(str, e10, "Error when querying MeasurementBatch from upload_queue. appId");
                listEmptyList = Collections.emptyList();
            } catch (Throwable th) {
                th = th;
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return listEmptyList;
    }

    public final boolean r(String str) {
        zzhc[] zzhcVarArr = {zzhc.GOOGLE_SIGNAL};
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(Integer.valueOf(zzhcVarArr[0].zza()));
        String strK = K(arrayList);
        String strJ = J();
        return B(C1443e.o(new StringBuilder((strK.length() + 61) + strJ.length()), "SELECT COUNT(1) > 0 FROM upload_queue WHERE app_id=?", strK, " AND NOT ", strJ), new String[]{str}) != 0;
    }

    public final void s(Long l9) {
        C1178s3 c1178s3 = this.f7124a;
        g();
        i();
        try {
            if (Z().delete("upload_queue", "rowid=?", new String[]{l9.toString()}) != 1) {
                S5.N2 n10 = c1178s3.f7580f;
                C1178s3.m(n10);
                n10.f6998i.a("Deleted fewer rows from upload_queue than expected");
            }
        } catch (SQLiteException e10) {
            S5.N2 n11 = c1178s3.f7580f;
            C1178s3.m(n11);
            n11.f6995f.b(e10, "Failed to delete a MeasurementBatch in a upload_queue table");
            throw e10;
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003d  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v3 */
    public final String t() throws Throwable {
        SQLiteException e10;
        Cursor cursorRawQuery;
        SQLiteDatabase sQLiteDatabaseZ = Z();
        ?? r10 = 0;
        try {
            try {
                cursorRawQuery = sQLiteDatabaseZ.rawQuery("select app_id from queue order by has_realtime desc, rowid asc limit 1;", null);
                try {
                    if (cursorRawQuery.moveToFirst()) {
                        String string = cursorRawQuery.getString(0);
                        cursorRawQuery.close();
                        return string;
                    }
                } catch (SQLiteException e11) {
                    e10 = e11;
                    S5.N2 n10 = this.f7124a.f7580f;
                    C1178s3.m(n10);
                    n10.f6995f.b(e10, "Database error getting next bundle app id");
                }
            } catch (Throwable th) {
                r10 = sQLiteDatabaseZ;
                th = th;
                if (r10 != 0) {
                    r10.close();
                }
                throw th;
            }
        } catch (SQLiteException e12) {
            e10 = e12;
            cursorRawQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (r10 != 0) {
                r10.close();
            }
            throw th;
        }
        if (cursorRawQuery != null) {
            cursorRawQuery.close();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x0114  */
    /* JADX WARN: Code duplicated, block: B:64:0x013f A[LOOP:1: B:62:0x0139->B:64:0x013f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:67:0x0167  */
    /* JADX WARN: Code duplicated, block: B:80:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v11, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v3, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v6 */
    public final void u() throws Throwable {
        int iDelete;
        S5.N2 n10;
        ?? Q10;
        Cursor cursorQuery;
        g();
        i();
        if (V()) {
            S5.p6 p6Var = this.f7088b;
            long jA = p6Var.f7513i.f6958e.a();
            C1178s3 c1178s3 = this.f7124a;
            c1178s3.f7585k.getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            HashMap map = null;
            ?? r10 = 0;
            if (Math.abs(jElapsedRealtime - jA) > ((Long) C1198v2.f7706W.a(null)).longValue()) {
                p6Var.f7513i.f6958e.b(jElapsedRealtime);
                g();
                i();
                if (V()) {
                    SQLiteDatabase sQLiteDatabaseZ = Z();
                    c1178s3.f7585k.getClass();
                    String[] strArr = {String.valueOf(System.currentTimeMillis()), String.valueOf(((Long) C1198v2.f7718b0.a(null)).longValue())};
                    C1191u2 c1191u2 = C1198v2.f7695Q0;
                    C1133m c1133m = c1178s3.f7578d;
                    boolean zQ = c1133m.q(null, c1191u2);
                    S5.N2 n11 = c1178s3.f7580f;
                    int iDelete2 = 0;
                    if (zQ && (Q10 = c1133m.q(null, C1198v2.f7707W0)) != 0) {
                        sQLiteDatabaseZ.beginTransaction();
                        try {
                            try {
                                cursorQuery = sQLiteDatabaseZ.query("queue", new String[]{HiAnalyticsConstant.BI_KEY_APP_ID, "events_count"}, "ABS(bundle_end_timestamp - ?) > CAST(? AS INTEGER)", strArr, null, null, null);
                                try {
                                    HashMap map2 = new HashMap();
                                    if (cursorQuery != null && cursorQuery.moveToFirst()) {
                                        do {
                                            String string = cursorQuery.getString(0);
                                            if (string != null) {
                                                long j10 = cursorQuery.getLong(1);
                                                long jLongValue = 0;
                                                if (j10 <= 0) {
                                                    j10 = 1;
                                                }
                                                Long l9 = (Long) map2.get(string);
                                                if (l9 != null) {
                                                    jLongValue = l9.longValue();
                                                }
                                                map2.put(string, Long.valueOf(jLongValue + j10));
                                            }
                                        } while (cursorQuery.moveToNext());
                                    }
                                    iDelete = sQLiteDatabaseZ.delete("queue", "ABS(bundle_end_timestamp - ?) > CAST(? AS INTEGER)", strArr);
                                    sQLiteDatabaseZ.setTransactionSuccessful();
                                    if (cursorQuery != null) {
                                        cursorQuery.close();
                                    }
                                    sQLiteDatabaseZ.endTransaction();
                                    map = map2;
                                } catch (SQLiteException e10) {
                                    e = e10;
                                    C1178s3.m(n11);
                                    n11.f6995f.b(e, "Error querying or deleting stale bundles for diagnostics");
                                    if (cursorQuery != null) {
                                        cursorQuery.close();
                                    }
                                    sQLiteDatabaseZ.endTransaction();
                                    iDelete = iDelete2;
                                }
                            } catch (Throwable th) {
                                th = th;
                                r10 = Q10;
                                if (r10 != 0) {
                                    r10.close();
                                }
                                sQLiteDatabaseZ.endTransaction();
                                throw th;
                            }
                        } catch (SQLiteException e11) {
                            e = e11;
                            cursorQuery = null;
                        } catch (Throwable th2) {
                            th = th2;
                            if (r10 != 0) {
                                r10.close();
                            }
                            sQLiteDatabaseZ.endTransaction();
                            throw th;
                        }
                        if (map != null && iDelete > 0) {
                            for (Map.Entry entry : map.entrySet()) {
                                R((String) entry.getKey(), "event_dropped_count", "expired", ((Long) entry.getValue()).longValue(), 0L);
                                n11 = n11;
                            }
                        }
                        n10 = n11;
                        if (iDelete > 0) {
                            C1178s3.m(n10);
                            n10.f7003n.b(Integer.valueOf(iDelete), "Deleted stale rows. rowsDeleted");
                        }
                    }
                    try {
                        iDelete2 = sQLiteDatabaseZ.delete("queue", "ABS(bundle_end_timestamp - ?) > CAST(? AS INTEGER)", strArr);
                    } catch (SQLiteException e12) {
                        C1178s3.m(n11);
                        n11.f6995f.b(e12, "Error deleting stale bundles");
                    }
                    iDelete = iDelete2;
                    if (map != null) {
                        while (r10.hasNext()) {
                            R((String) entry.getKey(), "event_dropped_count", "expired", ((Long) entry.getValue()).longValue(), 0L);
                            n11 = n11;
                        }
                    }
                    n10 = n11;
                    if (iDelete > 0) {
                        C1178s3.m(n10);
                        n10.f7003n.b(Integer.valueOf(iDelete), "Deleted stale rows. rowsDeleted");
                    }
                }
            }
        }
    }

    public final void v(ArrayList arrayList) {
        g();
        i();
        C3247p.h(arrayList);
        if (arrayList.size() == 0) {
            throw new IllegalArgumentException("Given Integer is zero");
        }
        if (V()) {
            String strJoin = TextUtils.join(",", arrayList);
            StringBuilder sb2 = new StringBuilder(String.valueOf(strJoin).length() + 2);
            sb2.append('(');
            sb2.append(strJoin);
            sb2.append(')');
            String string = sb2.toString();
            long jB = B(Dc.a.m(new StringBuilder(string.length() + 80), "SELECT COUNT(1) FROM queue WHERE rowid IN ", string, " AND retry_count =  2147483647 LIMIT 1"), null);
            C1178s3 c1178s3 = this.f7124a;
            if (jB > 0) {
                S5.N2 n10 = c1178s3.f7580f;
                C1178s3.m(n10);
                n10.f6998i.a("The number of upload retries exceeds the limit. Will remain unchanged.");
            }
            try {
                SQLiteDatabase sQLiteDatabaseZ = Z();
                StringBuilder sb3 = new StringBuilder(string.length() + 127);
                sb3.append("UPDATE queue SET retry_count = IFNULL(retry_count, 0) + 1 WHERE rowid IN ");
                sb3.append(string);
                sb3.append(" AND (retry_count IS NULL OR retry_count < 2147483647)");
                sQLiteDatabaseZ.execSQL(sb3.toString());
            } catch (SQLiteException e10) {
                S5.N2 n11 = c1178s3.f7580f;
                C1178s3.m(n11);
                n11.f6995f.b(e10, "Error incrementing retry count. error");
            }
        }
    }

    public final void w(Long l9) {
        g();
        i();
        if (V()) {
            StringBuilder sb2 = new StringBuilder(l9.toString().length() + 86);
            sb2.append("SELECT COUNT(1) FROM upload_queue WHERE rowid = ");
            sb2.append(l9);
            sb2.append(" AND retry_count =  2147483647 LIMIT 1");
            long jB = B(sb2.toString(), null);
            C1178s3 c1178s3 = this.f7124a;
            if (jB > 0) {
                S5.N2 n10 = c1178s3.f7580f;
                C1178s3.m(n10);
                n10.f6998i.a("The number of upload retries exceeds the limit. Will remain unchanged.");
            }
            try {
                SQLiteDatabase sQLiteDatabaseZ = Z();
                c1178s3.f7585k.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                StringBuilder sb3 = new StringBuilder(String.valueOf(jCurrentTimeMillis).length() + 60);
                sb3.append(" SET retry_count = retry_count + 1, last_upload_timestamp = ");
                sb3.append(jCurrentTimeMillis);
                String string = sb3.toString();
                StringBuilder sb4 = new StringBuilder(string.length() + 34 + l9.toString().length() + 29);
                sb4.append("UPDATE upload_queue");
                sb4.append(string);
                sb4.append(" WHERE rowid = ");
                sb4.append(l9);
                sb4.append(" AND retry_count < 2147483647");
                sQLiteDatabaseZ.execSQL(sb4.toString());
            } catch (SQLiteException e10) {
                S5.N2 n11 = c1178s3.f7580f;
                C1178s3.m(n11);
                n11.f6995f.b(e10, "Error incrementing retry count. error");
            }
        }
    }

    public final Object x(Cursor cursor, int i10) {
        int type = cursor.getType(i10);
        C1178s3 c1178s3 = this.f7124a;
        if (type == 0) {
            S5.N2 n10 = c1178s3.f7580f;
            C1178s3.m(n10);
            n10.f6995f.a("Loaded invalid null value from database");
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
        if (type == 4) {
            S5.N2 n11 = c1178s3.f7580f;
            C1178s3.m(n11);
            n11.f6995f.a("Loaded invalid blob type value, ignoring it");
            return null;
        }
        S5.N2 n12 = c1178s3.f7580f;
        C1178s3.m(n12);
        n12.f6995f.b(Integer.valueOf(type), "Loaded invalid unknown value type, ignoring it");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x009d A[Catch: all -> 0x0077, SQLiteException -> 0x00ae, TryCatch #1 {all -> 0x0077, blocks: (B:3:0x0024, B:6:0x0044, B:8:0x0063, B:15:0x007c, B:17:0x009d, B:20:0x00b0, B:23:0x00b9), top: B:28:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:20:0x00b0 A[Catch: all -> 0x0077, SQLiteException -> 0x00ae, TRY_LEAVE, TryCatch #1 {all -> 0x0077, blocks: (B:3:0x0024, B:6:0x0044, B:8:0x0063, B:15:0x007c, B:17:0x009d, B:20:0x00b0, B:23:0x00b9), top: B:28:0x0024 }] */
    public final long y(String str) {
        ContentValues contentValues;
        C1178s3 c1178s3 = this.f7124a;
        C3247p.e(str);
        g();
        i();
        C3247p.e(str);
        C3247p.e("first_open_count");
        g();
        i();
        SQLiteDatabase sQLiteDatabaseZ = Z();
        sQLiteDatabaseZ.beginTransaction();
        long j10 = 0;
        try {
            try {
                StringBuilder sb2 = new StringBuilder(48);
                sb2.append("select first_open_count from app2 where app_id=?");
                long jC = C(sb2.toString(), new String[]{str}, -1L);
                if (jC == -1) {
                    ContentValues contentValues2 = new ContentValues();
                    contentValues2.put(HiAnalyticsConstant.BI_KEY_APP_ID, str);
                    contentValues2.put("first_open_count", (Integer) 0);
                    contentValues2.put("previous_install_count", (Integer) 0);
                    if (sQLiteDatabaseZ.insertWithOnConflict("app2", null, contentValues2, 5) == -1) {
                        S5.N2 n10 = c1178s3.f7580f;
                        C1178s3.m(n10);
                        n10.f6995f.c(S5.N2.p(str), "first_open_count", "Failed to insert column (got -1). appId");
                    } else {
                        jC = 0;
                        try {
                            contentValues = new ContentValues();
                            contentValues.put(HiAnalyticsConstant.BI_KEY_APP_ID, str);
                            contentValues.put("first_open_count", Long.valueOf(1 + jC));
                            if (sQLiteDatabaseZ.update("app2", contentValues, "app_id = ?", new String[]{str}) == 0) {
                                sQLiteDatabaseZ.setTransactionSuccessful();
                                return jC;
                            }
                            S5.N2 n11 = c1178s3.f7580f;
                            C1178s3.m(n11);
                            n11.f6995f.c(S5.N2.p(str), "first_open_count", "Failed to update column (got 0). appId");
                        } catch (SQLiteException e10) {
                            e = e10;
                            j10 = jC;
                            S5.N2 n12 = c1178s3.f7580f;
                            C1178s3.m(n12);
                            n12.f6995f.d("Error inserting column. appId", S5.N2.p(str), "first_open_count", e);
                            return j10;
                        }
                    }
                } else {
                    contentValues = new ContentValues();
                    contentValues.put(HiAnalyticsConstant.BI_KEY_APP_ID, str);
                    contentValues.put("first_open_count", Long.valueOf(1 + jC));
                    if (sQLiteDatabaseZ.update("app2", contentValues, "app_id = ?", new String[]{str}) == 0) {
                        sQLiteDatabaseZ.setTransactionSuccessful();
                        return jC;
                    }
                    S5.N2 n13 = c1178s3.f7580f;
                    C1178s3.m(n13);
                    n13.f6995f.c(S5.N2.p(str), "first_open_count", "Failed to update column (got 0). appId");
                }
                return -1L;
            } catch (SQLiteException e11) {
                e = e11;
            }
        } finally {
            sQLiteDatabaseZ.endTransaction();
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00f6 A[Catch: all -> 0x0077, SQLiteException -> 0x007a, TryCatch #0 {SQLiteException -> 0x007a, blocks: (B:19:0x006f, B:40:0x00c7, B:42:0x00f6, B:43:0x0108, B:44:0x010c, B:45:0x011c, B:47:0x0122, B:48:0x0132, B:59:0x0160, B:62:0x0168, B:63:0x0174, B:65:0x0196, B:66:0x01a4, B:67:0x01ae, B:72:0x01ec, B:71:0x01dc, B:75:0x01f3, B:53:0x014d, B:77:0x0205), top: B:88:0x006f }] */
    /* JADX WARN: Code duplicated, block: B:43:0x0108 A[Catch: all -> 0x0077, SQLiteException -> 0x007a, TRY_LEAVE, TryCatch #0 {SQLiteException -> 0x007a, blocks: (B:19:0x006f, B:40:0x00c7, B:42:0x00f6, B:43:0x0108, B:44:0x010c, B:45:0x011c, B:47:0x0122, B:48:0x0132, B:59:0x0160, B:62:0x0168, B:63:0x0174, B:65:0x0196, B:66:0x01a4, B:67:0x01ae, B:72:0x01ec, B:71:0x01dc, B:75:0x01f3, B:53:0x014d, B:77:0x0205), top: B:88:0x006f }] */
    /* JADX WARN: Code duplicated, block: B:47:0x0122 A[Catch: all -> 0x0077, SQLiteException -> 0x007a, TryCatch #0 {SQLiteException -> 0x007a, blocks: (B:19:0x006f, B:40:0x00c7, B:42:0x00f6, B:43:0x0108, B:44:0x010c, B:45:0x011c, B:47:0x0122, B:48:0x0132, B:59:0x0160, B:62:0x0168, B:63:0x0174, B:65:0x0196, B:66:0x01a4, B:67:0x01ae, B:72:0x01ec, B:71:0x01dc, B:75:0x01f3, B:53:0x014d, B:77:0x0205), top: B:88:0x006f }] */
    /* JADX WARN: Code duplicated, block: B:50:0x0147  */
    /* JADX WARN: Code duplicated, block: B:52:0x014b  */
    /* JADX WARN: Code duplicated, block: B:53:0x014d A[Catch: all -> 0x0077, SQLiteException -> 0x007a, TryCatch #0 {SQLiteException -> 0x007a, blocks: (B:19:0x006f, B:40:0x00c7, B:42:0x00f6, B:43:0x0108, B:44:0x010c, B:45:0x011c, B:47:0x0122, B:48:0x0132, B:59:0x0160, B:62:0x0168, B:63:0x0174, B:65:0x0196, B:66:0x01a4, B:67:0x01ae, B:72:0x01ec, B:71:0x01dc, B:75:0x01f3, B:53:0x014d, B:77:0x0205), top: B:88:0x006f }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0156  */
    /* JADX WARN: Code duplicated, block: B:60:0x0165 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x0167  */
    /* JADX WARN: Code duplicated, block: B:65:0x0196 A[Catch: all -> 0x0077, SQLiteException -> 0x007a, LOOP:0: B:65:0x0196->B:100:?, LOOP_START, TRY_LEAVE, TryCatch #0 {SQLiteException -> 0x007a, blocks: (B:19:0x006f, B:40:0x00c7, B:42:0x00f6, B:43:0x0108, B:44:0x010c, B:45:0x011c, B:47:0x0122, B:48:0x0132, B:59:0x0160, B:62:0x0168, B:63:0x0174, B:65:0x0196, B:66:0x01a4, B:67:0x01ae, B:72:0x01ec, B:71:0x01dc, B:75:0x01f3, B:53:0x014d, B:77:0x0205), top: B:88:0x006f }] */
    /* JADX WARN: Code duplicated, block: B:72:0x01ec A[Catch: all -> 0x0077, SQLiteException -> 0x007a, TryCatch #0 {SQLiteException -> 0x007a, blocks: (B:19:0x006f, B:40:0x00c7, B:42:0x00f6, B:43:0x0108, B:44:0x010c, B:45:0x011c, B:47:0x0122, B:48:0x0132, B:59:0x0160, B:62:0x0168, B:63:0x0174, B:65:0x0196, B:66:0x01a4, B:67:0x01ae, B:72:0x01ec, B:71:0x01dc, B:75:0x01f3, B:53:0x014d, B:77:0x0205), top: B:88:0x006f }] */
    /* JADX WARN: Code duplicated, block: B:75:0x01f3 A[Catch: all -> 0x0077, SQLiteException -> 0x007a, TryCatch #0 {SQLiteException -> 0x007a, blocks: (B:19:0x006f, B:40:0x00c7, B:42:0x00f6, B:43:0x0108, B:44:0x010c, B:45:0x011c, B:47:0x0122, B:48:0x0132, B:59:0x0160, B:62:0x0168, B:63:0x0174, B:65:0x0196, B:66:0x01a4, B:67:0x01ae, B:72:0x01ec, B:71:0x01dc, B:75:0x01f3, B:53:0x014d, B:77:0x0205), top: B:88:0x006f }] */
    /* JADX WARN: Code duplicated, block: B:98:0x01da A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v28 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    public final void z(String str, long j10, long j11, C1777n7 c1777n7) {
        ?? IsEmpty;
        ?? string;
        String[] strArr;
        String str2;
        String string2;
        ?? r10;
        long jC;
        long j12;
        String[] strArr2;
        String str3;
        long j13;
        E8 e10;
        C1178s3 c1178s3 = this.f7124a;
        g();
        i();
        Cursor cursorRawQuery = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseZ = Z();
                IsEmpty = TextUtils.isEmpty(str);
                if (IsEmpty != 0) {
                    String[] strArr3 = j11 != -1 ? new String[]{String.valueOf(j11), String.valueOf(j10)} : new String[]{String.valueOf(j10)};
                    str2 = j11 != -1 ? "rowid <= ? and " : "";
                    StringBuilder sb2 = new StringBuilder(str2.length() + 148);
                    sb2.append("select app_id, metadata_fingerprint from raw_events where ");
                    sb2.append(str2);
                    sb2.append("app_id in (select app_id from apps where config_fetched_time >= ?) order by rowid limit 1;");
                    cursorRawQuery = sQLiteDatabaseZ.rawQuery(sb2.toString(), strArr3);
                    try {
                        if (cursorRawQuery.moveToFirst()) {
                            string = cursorRawQuery.getString(0);
                            try {
                                string2 = cursorRawQuery.getString(1);
                                cursorRawQuery.close();
                                r10 = string;
                                cursorRawQuery = sQLiteDatabaseZ.query("raw_events_metadata", new String[]{"metadata"}, "app_id = ? and metadata_fingerprint = ?", new String[]{r10, string2}, null, null, "rowid", "2");
                                if (cursorRawQuery.moveToFirst()) {
                                    try {
                                        R8 r11 = (R8) ((Q8) S5.t6.T(R8.e0(), cursorRawQuery.getBlob(0))).p();
                                        if (cursorRawQuery.moveToNext()) {
                                            S5.N2 n10 = c1178s3.f7580f;
                                            C1178s3.m(n10);
                                            n10.f6998i.b(S5.N2.p(r10), "Get multiple raw event metadata records, expected one. appId");
                                        }
                                        cursorRawQuery.close();
                                        c1777n7.f18178a = r11;
                                        jC = C("select (rowid - 1) as max_rowid from raw_events where app_id = ? and metadata_fingerprint != ? order by rowid limit 1;", new String[]{r10, string2}, -1L);
                                        if (j11 == -1) {
                                            if (jC != -1) {
                                                j12 = -1;
                                            } else {
                                                strArr2 = new String[]{r10, string2};
                                                str3 = "app_id = ? and metadata_fingerprint = ?";
                                            }
                                            cursorRawQuery = sQLiteDatabaseZ.query("raw_events", new String[]{"rowid", Constants.NAME, io.flutter.plugins.firebase.crashlytics.Constants.TIMESTAMP, "data", "elapsed_time"}, str3, strArr2, null, null, "rowid", null);
                                            if (cursorRawQuery.moveToFirst()) {
                                                do {
                                                    j13 = cursorRawQuery.getLong(0);
                                                    byte[] blob = cursorRawQuery.getBlob(3);
                                                    long j14 = cursorRawQuery.getLong(4);
                                                    try {
                                                        e10 = (E8) S5.t6.T(F8.P(), blob);
                                                        e10.z(cursorRawQuery.getString(1));
                                                        long j15 = cursorRawQuery.getLong(2);
                                                        e10.m();
                                                        ((F8) e10.f17495b).W(j15);
                                                        e10.m();
                                                        ((F8) e10.f17495b).y(j14);
                                                        if (!c1777n7.a(j13, (F8) e10.p())) {
                                                            break;
                                                        }
                                                    } catch (IOException e11) {
                                                        S5.N2 n11 = c1178s3.f7580f;
                                                        C1178s3.m(n11);
                                                        n11.f6995f.c(S5.N2.p(r10), e11, "Data loss. Failed to merge raw event. appId");
                                                    }
                                                } while (cursorRawQuery.moveToNext());
                                            } else {
                                                S5.N2 n12 = c1178s3.f7580f;
                                                C1178s3.m(n12);
                                                n12.f6998i.b(S5.N2.p(r10), "Raw event data disappeared while in transaction. appId");
                                            }
                                        } else {
                                            j12 = j11;
                                        }
                                        if (j12 == -1 && jC != -1) {
                                            jC = Math.min(j12, jC);
                                        } else if (j12 != -1) {
                                            jC = j12;
                                        }
                                        strArr2 = new String[]{r10, string2, String.valueOf(jC)};
                                        str3 = "app_id = ? and metadata_fingerprint = ? and rowid <= ?";
                                        cursorRawQuery = sQLiteDatabaseZ.query("raw_events", new String[]{"rowid", Constants.NAME, io.flutter.plugins.firebase.crashlytics.Constants.TIMESTAMP, "data", "elapsed_time"}, str3, strArr2, null, null, "rowid", null);
                                        if (cursorRawQuery.moveToFirst()) {
                                            do {
                                                j13 = cursorRawQuery.getLong(0);
                                                byte[] blob2 = cursorRawQuery.getBlob(3);
                                                long j16 = cursorRawQuery.getLong(4);
                                                e10 = (E8) S5.t6.T(F8.P(), blob2);
                                                e10.z(cursorRawQuery.getString(1));
                                                long j17 = cursorRawQuery.getLong(2);
                                                e10.m();
                                                ((F8) e10.f17495b).W(j17);
                                                e10.m();
                                                ((F8) e10.f17495b).y(j16);
                                                if (!c1777n7.a(j13, (F8) e10.p())) {
                                                    break;
                                                    break;
                                                }
                                            } while (cursorRawQuery.moveToNext());
                                        } else {
                                            S5.N2 n13 = c1178s3.f7580f;
                                            C1178s3.m(n13);
                                            n13.f6998i.b(S5.N2.p(r10), "Raw event data disappeared while in transaction. appId");
                                        }
                                    } catch (IOException e12) {
                                        S5.N2 n14 = c1178s3.f7580f;
                                        C1178s3.m(n14);
                                        n14.f6995f.c(S5.N2.p(r10), e12, "Data loss. Failed to merge raw event metadata. appId");
                                    }
                                } else {
                                    S5.N2 n15 = c1178s3.f7580f;
                                    C1178s3.m(n15);
                                    n15.f6995f.b(S5.N2.p(r10), "Raw event metadata record is missing. appId");
                                }
                            } catch (SQLiteException e13) {
                                e = e13;
                                S5.N2 n16 = c1178s3.f7580f;
                                C1178s3.m(n16);
                                n16.f6995f.c(S5.N2.p(string), e, "Data loss. Error selecting raw event. appId");
                            }
                        }
                    } catch (SQLiteException e14) {
                        e = e14;
                        string = str;
                    }
                } else {
                    try {
                        if (j11 != -1) {
                            String str4 = str;
                            strArr = new String[]{str4, String.valueOf(j11)};
                            IsEmpty = str4;
                        } else {
                            IsEmpty = str;
                            strArr = new String[]{str};
                        }
                        str2 = j11 != -1 ? " and rowid <= ?" : "";
                        StringBuilder sb3 = new StringBuilder(str2.length() + 84);
                        sb3.append("select metadata_fingerprint from raw_events where app_id = ?");
                        sb3.append(str2);
                        sb3.append(" order by rowid limit 1;");
                        cursorRawQuery = sQLiteDatabaseZ.rawQuery(sb3.toString(), strArr);
                        if (cursorRawQuery.moveToFirst()) {
                            string2 = cursorRawQuery.getString(0);
                            cursorRawQuery.close();
                            r10 = IsEmpty;
                            cursorRawQuery = sQLiteDatabaseZ.query("raw_events_metadata", new String[]{"metadata"}, "app_id = ? and metadata_fingerprint = ?", new String[]{r10, string2}, null, null, "rowid", "2");
                            if (cursorRawQuery.moveToFirst()) {
                                S5.N2 n17 = c1178s3.f7580f;
                                C1178s3.m(n17);
                                n17.f6995f.b(S5.N2.p(r10), "Raw event metadata record is missing. appId");
                            } else {
                                R8 r12 = (R8) ((Q8) S5.t6.T(R8.e0(), cursorRawQuery.getBlob(0))).p();
                                if (cursorRawQuery.moveToNext()) {
                                    S5.N2 n18 = c1178s3.f7580f;
                                    C1178s3.m(n18);
                                    n18.f6998i.b(S5.N2.p(r10), "Get multiple raw event metadata records, expected one. appId");
                                }
                                cursorRawQuery.close();
                                c1777n7.f18178a = r12;
                                jC = C("select (rowid - 1) as max_rowid from raw_events where app_id = ? and metadata_fingerprint != ? order by rowid limit 1;", new String[]{r10, string2}, -1L);
                                if (j11 == -1) {
                                    if (jC != -1) {
                                        j12 = -1;
                                    } else {
                                        strArr2 = new String[]{r10, string2};
                                        str3 = "app_id = ? and metadata_fingerprint = ?";
                                    }
                                    cursorRawQuery = sQLiteDatabaseZ.query("raw_events", new String[]{"rowid", Constants.NAME, io.flutter.plugins.firebase.crashlytics.Constants.TIMESTAMP, "data", "elapsed_time"}, str3, strArr2, null, null, "rowid", null);
                                    if (cursorRawQuery.moveToFirst()) {
                                        do {
                                            j13 = cursorRawQuery.getLong(0);
                                            byte[] blob3 = cursorRawQuery.getBlob(3);
                                            long j18 = cursorRawQuery.getLong(4);
                                            e10 = (E8) S5.t6.T(F8.P(), blob3);
                                            e10.z(cursorRawQuery.getString(1));
                                            long j19 = cursorRawQuery.getLong(2);
                                            e10.m();
                                            ((F8) e10.f17495b).W(j19);
                                            e10.m();
                                            ((F8) e10.f17495b).y(j18);
                                            if (!c1777n7.a(j13, (F8) e10.p())) {
                                                break;
                                                break;
                                            }
                                        } while (cursorRawQuery.moveToNext());
                                    } else {
                                        S5.N2 n19 = c1178s3.f7580f;
                                        C1178s3.m(n19);
                                        n19.f6998i.b(S5.N2.p(r10), "Raw event data disappeared while in transaction. appId");
                                    }
                                } else {
                                    j12 = j11;
                                }
                                if (j12 == -1) {
                                    if (j12 != -1) {
                                        jC = j12;
                                    }
                                } else if (j12 != -1) {
                                    jC = j12;
                                }
                                strArr2 = new String[]{r10, string2, String.valueOf(jC)};
                                str3 = "app_id = ? and metadata_fingerprint = ? and rowid <= ?";
                                cursorRawQuery = sQLiteDatabaseZ.query("raw_events", new String[]{"rowid", Constants.NAME, io.flutter.plugins.firebase.crashlytics.Constants.TIMESTAMP, "data", "elapsed_time"}, str3, strArr2, null, null, "rowid", null);
                                if (cursorRawQuery.moveToFirst()) {
                                    do {
                                        j13 = cursorRawQuery.getLong(0);
                                        byte[] blob4 = cursorRawQuery.getBlob(3);
                                        long j110 = cursorRawQuery.getLong(4);
                                        e10 = (E8) S5.t6.T(F8.P(), blob4);
                                        e10.z(cursorRawQuery.getString(1));
                                        long j111 = cursorRawQuery.getLong(2);
                                        e10.m();
                                        ((F8) e10.f17495b).W(j111);
                                        e10.m();
                                        ((F8) e10.f17495b).y(j110);
                                        if (!c1777n7.a(j13, (F8) e10.p())) {
                                            break;
                                            break;
                                        }
                                    } while (cursorRawQuery.moveToNext());
                                } else {
                                    S5.N2 n110 = c1178s3.f7580f;
                                    C1178s3.m(n110);
                                    n110.f6998i.b(S5.N2.p(r10), "Raw event data disappeared while in transaction. appId");
                                }
                            }
                        }
                    } catch (SQLiteException e15) {
                        e = e15;
                        string = IsEmpty;
                        S5.N2 n111 = c1178s3.f7580f;
                        C1178s3.m(n111);
                        n111.f6995f.c(S5.N2.p(string), e, "Data loss. Error selecting raw event. appId");
                    }
                }
            } catch (SQLiteException e16) {
                e = e16;
                IsEmpty = str;
            }
        } finally {
            if (0 != 0) {
                cursorRawQuery.close();
            }
        }
    }
}
