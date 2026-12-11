package g3;

import B.AbstractC0020i;
import Y2.U7;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.os.SystemClock;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.C1005y4;
import com.google.android.gms.internal.measurement.D4;
import com.google.android.gms.internal.measurement.E4;
import com.google.android.gms.internal.measurement.F4;
import com.google.android.gms.internal.measurement.G4;
import com.google.android.gms.internal.measurement.H3;
import com.google.android.gms.internal.measurement.I3;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.flutter.plugins.firebase.analytics.Constants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import u.AbstractC1781v;

/* renamed from: g3.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1383m extends G1 {

    /* renamed from: X, reason: collision with root package name */
    public static final String[] f9639X = {"last_bundled_timestamp", "ALTER TABLE events ADD COLUMN last_bundled_timestamp INTEGER;", "last_bundled_day", "ALTER TABLE events ADD COLUMN last_bundled_day INTEGER;", "last_sampled_complex_event_id", "ALTER TABLE events ADD COLUMN last_sampled_complex_event_id INTEGER;", "last_sampling_rate", "ALTER TABLE events ADD COLUMN last_sampling_rate INTEGER;", "last_exempt_from_sampling", "ALTER TABLE events ADD COLUMN last_exempt_from_sampling INTEGER;", "current_session_count", "ALTER TABLE events ADD COLUMN current_session_count INTEGER;"};

    /* renamed from: Y, reason: collision with root package name */
    public static final String[] f9640Y = {"associated_row_id", "ALTER TABLE upload_queue ADD COLUMN associated_row_id INTEGER;", "last_upload_timestamp", "ALTER TABLE upload_queue ADD COLUMN last_upload_timestamp INTEGER;"};

    /* renamed from: Z, reason: collision with root package name */
    public static final String[] f9641Z = {FirebaseAnalytics.Param.ORIGIN, "ALTER TABLE user_attributes ADD COLUMN origin TEXT;"};

    /* renamed from: a0, reason: collision with root package name */
    public static final String[] f9642a0 = {"app_version", "ALTER TABLE apps ADD COLUMN app_version TEXT;", "app_store", "ALTER TABLE apps ADD COLUMN app_store TEXT;", "gmp_version", "ALTER TABLE apps ADD COLUMN gmp_version INTEGER;", "dev_cert_hash", "ALTER TABLE apps ADD COLUMN dev_cert_hash INTEGER;", "measurement_enabled", "ALTER TABLE apps ADD COLUMN measurement_enabled INTEGER;", "last_bundle_start_timestamp", "ALTER TABLE apps ADD COLUMN last_bundle_start_timestamp INTEGER;", "day", "ALTER TABLE apps ADD COLUMN day INTEGER;", "daily_public_events_count", "ALTER TABLE apps ADD COLUMN daily_public_events_count INTEGER;", "daily_events_count", "ALTER TABLE apps ADD COLUMN daily_events_count INTEGER;", "daily_conversions_count", "ALTER TABLE apps ADD COLUMN daily_conversions_count INTEGER;", "remote_config", "ALTER TABLE apps ADD COLUMN remote_config BLOB;", "config_fetched_time", "ALTER TABLE apps ADD COLUMN config_fetched_time INTEGER;", "failed_config_fetch_time", "ALTER TABLE apps ADD COLUMN failed_config_fetch_time INTEGER;", "app_version_int", "ALTER TABLE apps ADD COLUMN app_version_int INTEGER;", "firebase_instance_id", "ALTER TABLE apps ADD COLUMN firebase_instance_id TEXT;", "daily_error_events_count", "ALTER TABLE apps ADD COLUMN daily_error_events_count INTEGER;", "daily_realtime_events_count", "ALTER TABLE apps ADD COLUMN daily_realtime_events_count INTEGER;", "health_monitor_sample", "ALTER TABLE apps ADD COLUMN health_monitor_sample TEXT;", "android_id", "ALTER TABLE apps ADD COLUMN android_id INTEGER;", "adid_reporting_enabled", "ALTER TABLE apps ADD COLUMN adid_reporting_enabled INTEGER;", "ssaid_reporting_enabled", "ALTER TABLE apps ADD COLUMN ssaid_reporting_enabled INTEGER;", "admob_app_id", "ALTER TABLE apps ADD COLUMN admob_app_id TEXT;", "linked_admob_app_id", "ALTER TABLE apps ADD COLUMN linked_admob_app_id TEXT;", "dynamite_version", "ALTER TABLE apps ADD COLUMN dynamite_version INTEGER;", "safelisted_events", "ALTER TABLE apps ADD COLUMN safelisted_events TEXT;", "ga_app_id", "ALTER TABLE apps ADD COLUMN ga_app_id TEXT;", "config_last_modified_time", "ALTER TABLE apps ADD COLUMN config_last_modified_time TEXT;", "e_tag", "ALTER TABLE apps ADD COLUMN e_tag TEXT;", "session_stitching_token", "ALTER TABLE apps ADD COLUMN session_stitching_token TEXT;", "sgtm_upload_enabled", "ALTER TABLE apps ADD COLUMN sgtm_upload_enabled INTEGER;", "target_os_version", "ALTER TABLE apps ADD COLUMN target_os_version INTEGER;", "session_stitching_token_hash", "ALTER TABLE apps ADD COLUMN session_stitching_token_hash INTEGER;", "ad_services_version", "ALTER TABLE apps ADD COLUMN ad_services_version INTEGER;", "unmatched_first_open_without_ad_id", "ALTER TABLE apps ADD COLUMN unmatched_first_open_without_ad_id INTEGER;", "npa_metadata_value", "ALTER TABLE apps ADD COLUMN npa_metadata_value INTEGER;", "attribution_eligibility_status", "ALTER TABLE apps ADD COLUMN attribution_eligibility_status INTEGER;", "sgtm_preview_key", "ALTER TABLE apps ADD COLUMN sgtm_preview_key TEXT;", "dma_consent_state", "ALTER TABLE apps ADD COLUMN dma_consent_state INTEGER;", "daily_realtime_dcu_count", "ALTER TABLE apps ADD COLUMN daily_realtime_dcu_count INTEGER;", "bundle_delivery_index", "ALTER TABLE apps ADD COLUMN bundle_delivery_index INTEGER;", "serialized_npa_metadata", "ALTER TABLE apps ADD COLUMN serialized_npa_metadata TEXT;", "unmatched_pfo", "ALTER TABLE apps ADD COLUMN unmatched_pfo INTEGER;", "unmatched_uwa", "ALTER TABLE apps ADD COLUMN unmatched_uwa INTEGER;", "ad_campaign_info", "ALTER TABLE apps ADD COLUMN ad_campaign_info BLOB;", "daily_registered_triggers_count", "ALTER TABLE apps ADD COLUMN daily_registered_triggers_count INTEGER;", "client_upload_eligibility", "ALTER TABLE apps ADD COLUMN client_upload_eligibility INTEGER;", "gmp_version_for_remote_config", "ALTER TABLE apps ADD COLUMN gmp_version_for_remote_config INTEGER;", "last_diagnostics_signal_upload_timestamp", "ALTER TABLE apps ADD COLUMN last_diagnostics_signal_upload_timestamp INTEGER;"};

    /* renamed from: b0, reason: collision with root package name */
    public static final String[] f9643b0 = {"realtime", "ALTER TABLE raw_events ADD COLUMN realtime INTEGER;", "elapsed_time", "ALTER TABLE raw_events ADD COLUMN elapsed_time INTEGER;"};

    /* renamed from: c0, reason: collision with root package name */
    public static final String[] f9644c0 = {"has_realtime", "ALTER TABLE queue ADD COLUMN has_realtime INTEGER;", "retry_count", "ALTER TABLE queue ADD COLUMN retry_count INTEGER;"};

    /* renamed from: d0, reason: collision with root package name */
    public static final String[] f9645d0 = {"session_scoped", "ALTER TABLE event_filters ADD COLUMN session_scoped BOOLEAN;"};

    /* renamed from: e0, reason: collision with root package name */
    public static final String[] f9646e0 = {"session_scoped", "ALTER TABLE property_filters ADD COLUMN session_scoped BOOLEAN;"};

    /* renamed from: f0, reason: collision with root package name */
    public static final String[] f9647f0 = {"previous_install_count", "ALTER TABLE app2 ADD COLUMN previous_install_count INTEGER;"};

    /* renamed from: g0, reason: collision with root package name */
    public static final String[] f9648g0 = {"consent_source", "ALTER TABLE consent_settings ADD COLUMN consent_source INTEGER;", "dma_consent_settings", "ALTER TABLE consent_settings ADD COLUMN dma_consent_settings TEXT;", "storage_consent_at_bundling", "ALTER TABLE consent_settings ADD COLUMN storage_consent_at_bundling TEXT;"};

    /* renamed from: h0, reason: collision with root package name */
    public static final String[] f9649h0 = {"idempotent", "CREATE INDEX IF NOT EXISTS trigger_uris_index ON trigger_uris (app_id);"};

    /* renamed from: V, reason: collision with root package name */
    public final C1380l f9650V;

    /* renamed from: W, reason: collision with root package name */
    public final U7 f9651W;

    public C1383m(N1 n12) {
        super(n12);
        this.f9651W = new U7(((C1396q0) this.f2277S).f9718c0);
        ((C1396q0) this.f2277S).getClass();
        this.f9650V = new C1380l(this, ((C1396q0) this.f2277S).f9708S);
    }

    public static final String h0(ArrayList arrayList) {
        return arrayList.isEmpty() ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING : AbstractC0020i.j(" AND (upload_type IN (", TextUtils.join(", ", arrayList), "))");
    }

    public static final void p0(ContentValues contentValues, Object obj) {
        F2.C.e("value");
        F2.C.h(obj);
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

    /* JADX WARN: Code restructure failed: missing block: B:46:0x00b1, code lost:
    
        g3.C1396q0.i(r8);
        r8.f9395X.b(1000, "Read more than the max allowed user properties, ignoring excess");
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x012d  */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List A0(java.lang.String r23, java.lang.String r24, java.lang.String r25) {
        /*
            Method dump skipped, instructions count: 312
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: g3.C1383m.A0(java.lang.String, java.lang.String, java.lang.String):java.util.List");
    }

    public final boolean B0(C1359e c1359e) {
        C();
        D();
        String str = c1359e.f9515S;
        F2.C.h(str);
        R1 y02 = y0(str, c1359e.f9517U.f9292T);
        C1396q0 c1396q0 = (C1396q0) this.f2277S;
        if (y02 == null) {
            long Y3 = Y("SELECT COUNT(1) FROM conditional_properties WHERE app_id=?", new String[]{str});
            c1396q0.getClass();
            if (Y3 >= 1000) {
                return false;
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put(FirebaseAnalytics.Param.ORIGIN, c1359e.f9516T);
        contentValues.put(Constants.NAME, c1359e.f9517U.f9292T);
        Object a3 = c1359e.f9517U.a();
        F2.C.h(a3);
        p0(contentValues, a3);
        contentValues.put("active", Boolean.valueOf(c1359e.f9519W));
        contentValues.put("trigger_event_name", c1359e.f9520X);
        contentValues.put("trigger_timeout", Long.valueOf(c1359e.f9522Z));
        T1 t12 = c1396q0.f9716a0;
        X x6 = c1396q0.f9713X;
        C1396q0.g(t12);
        contentValues.put("timed_out_event", T1.l0(c1359e.f9521Y));
        contentValues.put("creation_timestamp", Long.valueOf(c1359e.f9518V));
        C1396q0.g(c1396q0.f9716a0);
        contentValues.put("triggered_event", T1.l0(c1359e.f9523a0));
        contentValues.put("triggered_timestamp", Long.valueOf(c1359e.f9517U.f9293U));
        contentValues.put("time_to_live", Long.valueOf(c1359e.f9524b0));
        contentValues.put("expired_event", T1.l0(c1359e.f9525c0));
        try {
            if (t0().insertWithOnConflict("conditional_properties", null, contentValues, 5) != -1) {
                return true;
            }
            C1396q0.i(x6);
            x6.f9395X.b(X.K(str), "Failed to insert/update conditional user property (got -1)");
            return true;
        } catch (SQLiteException e6) {
            C1396q0.i(x6);
            x6.f9395X.c(X.K(str), "Error storing conditional user property", e6);
            return true;
        }
    }

    /* JADX WARN: Not initialized variable reg: 10, insn: 0x00f6: MOVE (r9 I:??[OBJECT, ARRAY]) = (r10 I:??[OBJECT, ARRAY]) (LINE:247), block:B:37:0x00f6 */
    /* JADX WARN: Removed duplicated region for block: B:39:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0116  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final g3.C1359e C0(java.lang.String r27, java.lang.String r28) {
        /*
            Method dump skipped, instructions count: 288
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: g3.C1383m.C0(java.lang.String, java.lang.String):g3.e");
    }

    public final void D0(String str, String str2) {
        F2.C.e(str);
        F2.C.e(str2);
        C();
        D();
        try {
            t0().delete("conditional_properties", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e6) {
            C1396q0 c1396q0 = (C1396q0) this.f2277S;
            X x6 = c1396q0.f9713X;
            C1396q0.i(x6);
            x6.f9395X.d("Error deleting conditional property", X.K(str), c1396q0.f9717b0.c(str2), e6);
        }
    }

    public final List E0(String str, String str2, String str3) {
        F2.C.e(str);
        C();
        D();
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(str);
        StringBuilder sb = new StringBuilder("app_id=?");
        if (!TextUtils.isEmpty(str2)) {
            arrayList.add(str2);
            sb.append(" and origin=?");
        }
        if (!TextUtils.isEmpty(str3)) {
            arrayList.add(String.valueOf(str3).concat("*"));
            sb.append(" and name glob ?");
        }
        return F0(sb.toString(), (String[]) arrayList.toArray(new String[arrayList.size()]));
    }

    @Override // g3.G1
    public final void F() {
        C1396q0 c1396q0 = (C1396q0) this.f2277S;
        if (c1396q0.f9711V.N(null, G.f9124e1)) {
            C1390o0 c1390o0 = c1396q0.f9714Y;
            C1396q0.i(c1390o0);
            c1390o0.L(new A3.a(14, this));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0056, code lost:
    
        r3 = r2.f9713X;
        g3.C1396q0.i(r3);
        r3.f9395X.b(1000, "Read more than the max allowed conditional properties, ignoring extra");
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List F0(java.lang.String r29, java.lang.String[] r30) {
        /*
            Method dump skipped, instructions count: 278
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: g3.C1383m.F0(java.lang.String, java.lang.String[]):java.util.List");
    }

    public final long G(String str, E4 e42, String str2, Map map, EnumC1349a1 enumC1349a1, Long l6) {
        int delete;
        C();
        D();
        F2.C.h(e42);
        F2.C.e(str);
        C();
        D();
        boolean n02 = n0();
        C1396q0 c1396q0 = (C1396q0) this.f2277S;
        if (n02) {
            N1 n12 = this.f9019T;
            long a3 = n12.f9226a0.f9738X.a();
            c1396q0.f9718c0.getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (Math.abs(elapsedRealtime - a3) > ((Long) G.f9083M.a(null)).longValue()) {
                n12.f9226a0.f9738X.b(elapsedRealtime);
                C();
                D();
                boolean n03 = n0();
                X x6 = c1396q0.f9713X;
                if (n03 && (delete = t0().delete("upload_queue", g0(), new String[0])) > 0) {
                    C1396q0.i(x6);
                    x6.f9403f0.b(Integer.valueOf(delete), "Deleted stale MeasurementBatch rows from upload_queue. rowsDeleted");
                }
                F2.C.e(str);
                C();
                D();
                try {
                    int L5 = c1396q0.f9711V.L(str, G.f9060A);
                    if (L5 > 0) {
                        t0().delete("upload_queue", "rowid in (SELECT rowid FROM upload_queue WHERE app_id=? ORDER BY rowid DESC LIMIT -1 OFFSET ?)", new String[]{str, String.valueOf(L5)});
                    }
                } catch (SQLiteException e6) {
                    C1396q0.i(x6);
                    x6.f9395X.c(X.K(str), "Error deleting over the limit queued batches. appId", e6);
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            String str3 = (String) entry.getKey();
            String str4 = (String) entry.getValue();
            StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str4).length());
            sb.append(str3);
            sb.append("=");
            sb.append(str4);
            arrayList.add(sb.toString());
        }
        byte[] a6 = e42.a();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("measurement_batch", a6);
        contentValues.put("upload_uri", str2);
        contentValues.put("upload_headers", TextUtils.join("\r\n", arrayList));
        contentValues.put("upload_type", Integer.valueOf(enumC1349a1.f9434S));
        L2.c cVar = c1396q0.f9718c0;
        X x7 = c1396q0.f9713X;
        cVar.getClass();
        contentValues.put("creation_timestamp", Long.valueOf(System.currentTimeMillis()));
        contentValues.put("retry_count", (Integer) 0);
        if (l6 != null) {
            contentValues.put("associated_row_id", l6);
        }
        try {
            long insert = t0().insert("upload_queue", null, contentValues);
            if (insert != -1) {
                return insert;
            }
            C1396q0.i(x7);
            x7.f9395X.b(str, "Failed to insert MeasurementBatch (got -1) to upload_queue. appId");
            return -1L;
        } catch (SQLiteException e7) {
            C1396q0.i(x7);
            x7.f9395X.c(str, "Error storing MeasurementBatch to upload_queue. appId", e7);
            return -1L;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:131:0x0408  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0402  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final g3.C1354c0 G0(java.lang.String r54) {
        /*
            Method dump skipped, instructions count: 1036
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: g3.C1383m.G0(java.lang.String):g3.c0");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00de  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List H(java.lang.String r19, g3.E1 r20, int r21) {
        /*
            r18 = this;
            F2.C.e(r19)
            r18.C()
            r18.D()
            java.lang.String r0 = " AND NOT "
            java.lang.String r1 = "app_id=?"
            r2 = 0
            android.database.sqlite.SQLiteDatabase r3 = r18.t0()     // Catch: java.lang.Throwable -> Lb5 android.database.sqlite.SQLiteException -> Lb7
            java.lang.String r4 = "upload_queue"
            java.lang.String r5 = "rowId"
            java.lang.String r6 = "app_id"
            java.lang.String r7 = "measurement_batch"
            java.lang.String r8 = "upload_uri"
            java.lang.String r9 = "upload_headers"
            java.lang.String r10 = "upload_type"
            java.lang.String r11 = "retry_count"
            java.lang.String r12 = "creation_timestamp"
            java.lang.String r13 = "associated_row_id"
            java.lang.String r14 = "last_upload_timestamp"
            java.lang.String[] r5 = new java.lang.String[]{r5, r6, r7, r8, r9, r10, r11, r12, r13, r14}     // Catch: java.lang.Throwable -> Lb5 android.database.sqlite.SQLiteException -> Lb7
            r6 = r20
            java.util.ArrayList r6 = r6.f9052S     // Catch: java.lang.Throwable -> Lb5 android.database.sqlite.SQLiteException -> Lb7
            java.lang.String r6 = h0(r6)     // Catch: java.lang.Throwable -> Lb5 android.database.sqlite.SQLiteException -> Lb7
            java.lang.String r7 = r18.g0()     // Catch: java.lang.Throwable -> Lb5 android.database.sqlite.SQLiteException -> Lb7
            int r8 = r6.length()     // Catch: java.lang.Throwable -> Lb5 android.database.sqlite.SQLiteException -> Lb7
            int r8 = r8 + 17
            int r9 = r7.length()     // Catch: java.lang.Throwable -> Lb5 android.database.sqlite.SQLiteException -> Lb7
            int r8 = r8 + r9
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lb5 android.database.sqlite.SQLiteException -> Lb7
            r9.<init>(r8)     // Catch: java.lang.Throwable -> Lb5 android.database.sqlite.SQLiteException -> Lb7
            r9.append(r1)     // Catch: java.lang.Throwable -> Lb5 android.database.sqlite.SQLiteException -> Lb7
            r9.append(r6)     // Catch: java.lang.Throwable -> Lb5 android.database.sqlite.SQLiteException -> Lb7
            r9.append(r0)     // Catch: java.lang.Throwable -> Lb5 android.database.sqlite.SQLiteException -> Lb7
            r9.append(r7)     // Catch: java.lang.Throwable -> Lb5 android.database.sqlite.SQLiteException -> Lb7
            java.lang.String r6 = r9.toString()     // Catch: java.lang.Throwable -> Lb5 android.database.sqlite.SQLiteException -> Lb7
            java.lang.String[] r7 = new java.lang.String[]{r19}     // Catch: java.lang.Throwable -> Lb5 android.database.sqlite.SQLiteException -> Lb7
            java.lang.String r10 = "creation_timestamp ASC"
            if (r21 <= 0) goto L66
            java.lang.String r0 = java.lang.String.valueOf(r21)     // Catch: java.lang.Throwable -> Lb5 android.database.sqlite.SQLiteException -> Lb7
            r11 = r0
            goto L67
        L66:
            r11 = r2
        L67:
            r8 = 0
            r9 = 0
            android.database.Cursor r2 = r3.query(r4, r5, r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> Lb5 android.database.sqlite.SQLiteException -> Lb7
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Throwable -> Lb5 android.database.sqlite.SQLiteException -> Lb7
            r0.<init>()     // Catch: java.lang.Throwable -> Lb5 android.database.sqlite.SQLiteException -> Lb7
        L72:
            boolean r1 = r2.moveToNext()     // Catch: java.lang.Throwable -> Lb5 android.database.sqlite.SQLiteException -> Lb7
            if (r1 == 0) goto Lb9
            r1 = 0
            long r5 = r2.getLong(r1)     // Catch: java.lang.Throwable -> Lb5 android.database.sqlite.SQLiteException -> Lb7
            r1 = 2
            byte[] r7 = r2.getBlob(r1)     // Catch: java.lang.Throwable -> Lb5 android.database.sqlite.SQLiteException -> Lb7
            r1 = 3
            java.lang.String r8 = r2.getString(r1)     // Catch: java.lang.Throwable -> Lb5 android.database.sqlite.SQLiteException -> Lb7
            r1 = 4
            java.lang.String r9 = r2.getString(r1)     // Catch: java.lang.Throwable -> Lb5 android.database.sqlite.SQLiteException -> Lb7
            r1 = 5
            int r10 = r2.getInt(r1)     // Catch: java.lang.Throwable -> Lb5 android.database.sqlite.SQLiteException -> Lb7
            r1 = 6
            int r11 = r2.getInt(r1)     // Catch: java.lang.Throwable -> Lb5 android.database.sqlite.SQLiteException -> Lb7
            r1 = 7
            long r12 = r2.getLong(r1)     // Catch: java.lang.Throwable -> Lb5 android.database.sqlite.SQLiteException -> Lb7
            r1 = 8
            long r14 = r2.getLong(r1)     // Catch: java.lang.Throwable -> Lb5 android.database.sqlite.SQLiteException -> Lb7
            r1 = 9
            long r16 = r2.getLong(r1)     // Catch: java.lang.Throwable -> Lb5 android.database.sqlite.SQLiteException -> Lb7
            r3 = r18
            r4 = r19
            g3.O1 r1 = r3.f0(r4, r5, r7, r8, r9, r10, r11, r12, r14, r16)     // Catch: java.lang.Throwable -> Lb5 android.database.sqlite.SQLiteException -> Lb7
            if (r1 == 0) goto L72
            r0.add(r1)     // Catch: java.lang.Throwable -> Lb5 android.database.sqlite.SQLiteException -> Lb7
            goto L72
        Lb5:
            r0 = move-exception
            goto Lbc
        Lb7:
            r0 = move-exception
            goto Lbf
        Lb9:
            r3 = r18
            goto Ld5
        Lbc:
            r3 = r18
            goto Ldc
        Lbf:
            r3 = r18
            java.lang.Object r1 = r3.f2277S     // Catch: java.lang.Throwable -> Ldb
            g3.q0 r1 = (g3.C1396q0) r1     // Catch: java.lang.Throwable -> Ldb
            g3.X r1 = r1.f9713X     // Catch: java.lang.Throwable -> Ldb
            g3.C1396q0.i(r1)     // Catch: java.lang.Throwable -> Ldb
            g3.V r1 = r1.f9395X     // Catch: java.lang.Throwable -> Ldb
            java.lang.String r4 = "Error to querying MeasurementBatch from upload_queue. appId"
            r5 = r19
            r1.c(r5, r4, r0)     // Catch: java.lang.Throwable -> Ldb
            java.util.List r0 = java.util.Collections.EMPTY_LIST     // Catch: java.lang.Throwable -> Ldb
        Ld5:
            if (r2 == 0) goto Lda
            r2.close()
        Lda:
            return r0
        Ldb:
            r0 = move-exception
        Ldc:
            if (r2 == 0) goto Le1
            r2.close()
        Le1:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: g3.C1383m.H(java.lang.String, g3.E1, int):java.util.List");
    }

    public final void H0(C1354c0 c1354c0, boolean z2) {
        C();
        D();
        String E5 = c1354c0.E();
        F2.C.h(E5);
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", E5);
        B0 b02 = B0.ANALYTICS_STORAGE;
        N1 n12 = this.f9019T;
        if (z2) {
            contentValues.put("app_instance_id", (String) null);
        } else if (n12.a(E5).i(b02)) {
            contentValues.put("app_instance_id", c1354c0.F());
        }
        contentValues.put("gmp_app_id", c1354c0.H());
        boolean i5 = n12.a(E5).i(B0.AD_STORAGE);
        C1396q0 c1396q0 = c1354c0.f9477a;
        if (i5) {
            C1390o0 c1390o0 = c1396q0.f9714Y;
            C1396q0.i(c1390o0);
            c1390o0.C();
            contentValues.put("resettable_device_id_hash", c1354c0.f9481e);
        }
        C1390o0 c1390o02 = c1396q0.f9714Y;
        C1396q0.i(c1390o02);
        c1390o02.C();
        contentValues.put("last_bundle_index", Long.valueOf(c1354c0.f9483g));
        C1390o0 c1390o03 = c1396q0.f9714Y;
        C1396q0.i(c1390o03);
        c1390o03.C();
        contentValues.put("last_bundle_start_timestamp", Long.valueOf(c1354c0.f9484h));
        C1390o0 c1390o04 = c1396q0.f9714Y;
        C1396q0.i(c1390o04);
        c1390o04.C();
        contentValues.put("last_bundle_end_timestamp", Long.valueOf(c1354c0.f9485i));
        contentValues.put("app_version", c1354c0.O());
        C1390o0 c1390o05 = c1396q0.f9714Y;
        C1396q0.i(c1390o05);
        c1390o05.C();
        contentValues.put("app_store", c1354c0.f9487l);
        C1390o0 c1390o06 = c1396q0.f9714Y;
        C1396q0.i(c1390o06);
        c1390o06.C();
        contentValues.put("gmp_version", Long.valueOf(c1354c0.f9488m));
        C1390o0 c1390o07 = c1396q0.f9714Y;
        C1396q0.i(c1390o07);
        c1390o07.C();
        contentValues.put("dev_cert_hash", Long.valueOf(c1354c0.f9489n));
        C1390o0 c1390o08 = c1396q0.f9714Y;
        C1396q0.i(c1390o08);
        c1390o08.C();
        contentValues.put("measurement_enabled", Boolean.valueOf(c1354c0.f9490o));
        C1390o0 c1390o09 = c1396q0.f9714Y;
        C1396q0.i(c1390o09);
        c1390o09.C();
        contentValues.put("day", Long.valueOf(c1354c0.f9467K));
        C1390o0 c1390o010 = c1396q0.f9714Y;
        C1396q0.i(c1390o010);
        c1390o010.C();
        contentValues.put("daily_public_events_count", Long.valueOf(c1354c0.f9468L));
        C1396q0.i(c1390o010);
        c1390o010.C();
        contentValues.put("daily_events_count", Long.valueOf(c1354c0.f9469M));
        C1396q0.i(c1390o010);
        c1390o010.C();
        contentValues.put("daily_conversions_count", Long.valueOf(c1354c0.f9470N));
        C1390o0 c1390o011 = c1396q0.f9714Y;
        C1396q0.i(c1390o011);
        c1390o011.C();
        contentValues.put("config_fetched_time", Long.valueOf(c1354c0.f9475S));
        C1390o0 c1390o012 = c1396q0.f9714Y;
        C1396q0.i(c1390o012);
        c1390o012.C();
        contentValues.put("failed_config_fetch_time", Long.valueOf(c1354c0.f9476T));
        contentValues.put("app_version_int", Long.valueOf(c1354c0.Q()));
        contentValues.put("firebase_instance_id", c1354c0.K());
        C1396q0.i(c1390o010);
        c1390o010.C();
        contentValues.put("daily_error_events_count", Long.valueOf(c1354c0.f9471O));
        C1396q0.i(c1390o010);
        c1390o010.C();
        contentValues.put("daily_realtime_events_count", Long.valueOf(c1354c0.f9472P));
        C1396q0.i(c1390o010);
        c1390o010.C();
        contentValues.put("health_monitor_sample", c1354c0.f9473Q);
        contentValues.put("android_id", (Long) 0L);
        C1390o0 c1390o013 = c1396q0.f9714Y;
        C1396q0.i(c1390o013);
        c1390o013.C();
        contentValues.put("adid_reporting_enabled", Boolean.valueOf(c1354c0.f9491p));
        contentValues.put("dynamite_version", Long.valueOf(c1354c0.b()));
        if (n12.a(E5).i(b02)) {
            C1390o0 c1390o014 = c1396q0.f9714Y;
            C1396q0.i(c1390o014);
            c1390o014.C();
            contentValues.put("session_stitching_token", c1354c0.f9495t);
        }
        contentValues.put("sgtm_upload_enabled", Boolean.valueOf(c1354c0.z()));
        C1390o0 c1390o015 = c1396q0.f9714Y;
        C1396q0.i(c1390o015);
        c1390o015.C();
        contentValues.put("target_os_version", Long.valueOf(c1354c0.f9497v));
        C1390o0 c1390o016 = c1396q0.f9714Y;
        C1396q0.i(c1390o016);
        c1390o016.C();
        contentValues.put("session_stitching_token_hash", Long.valueOf(c1354c0.f9498w));
        com.google.android.gms.internal.measurement.U1.a();
        C1396q0 c1396q02 = (C1396q0) this.f2277S;
        if (c1396q02.f9711V.N(E5, G.f9088O0)) {
            C1390o0 c1390o017 = c1396q0.f9714Y;
            C1396q0.i(c1390o017);
            c1390o017.C();
            contentValues.put("ad_services_version", Integer.valueOf(c1354c0.f9499x));
            C1390o0 c1390o018 = c1396q0.f9714Y;
            C1396q0.i(c1390o018);
            c1390o018.C();
            contentValues.put("attribution_eligibility_status", Long.valueOf(c1354c0.f9458B));
        }
        C1390o0 c1390o019 = c1396q0.f9714Y;
        C1396q0.i(c1390o019);
        c1390o019.C();
        contentValues.put("unmatched_first_open_without_ad_id", Boolean.valueOf(c1354c0.f9500y));
        contentValues.put("npa_metadata_value", c1354c0.x());
        C1390o0 c1390o020 = c1396q0.f9714Y;
        C1396q0.i(c1390o020);
        c1390o020.C();
        contentValues.put("bundle_delivery_index", Long.valueOf(c1354c0.f9462F));
        contentValues.put("sgtm_preview_key", c1354c0.D());
        C1396q0.i(c1390o010);
        c1390o010.C();
        contentValues.put("dma_consent_state", Integer.valueOf(c1354c0.f9460D));
        C1396q0.i(c1390o010);
        c1390o010.C();
        contentValues.put("daily_realtime_dcu_count", Integer.valueOf(c1354c0.f9461E));
        contentValues.put("serialized_npa_metadata", c1354c0.s());
        contentValues.put("client_upload_eligibility", Integer.valueOf(c1354c0.t()));
        C1390o0 c1390o021 = c1396q0.f9714Y;
        C1396q0.i(c1390o021);
        c1390o021.C();
        ArrayList arrayList = c1354c0.f9494s;
        X x6 = c1396q02.f9713X;
        if (arrayList != null) {
            if (arrayList.isEmpty()) {
                C1396q0.i(x6);
                x6.f9398a0.b(E5, "Safelisted events should not be an empty list. appId");
            } else {
                contentValues.put("safelisted_events", TextUtils.join(",", arrayList));
            }
        }
        F f6 = G.f9080K0;
        C1365g c1365g = c1396q02.f9711V;
        if (c1365g.N(null, f6) && !contentValues.containsKey("safelisted_events")) {
            contentValues.put("safelisted_events", (String) null);
        }
        C1390o0 c1390o022 = c1396q0.f9714Y;
        C1396q0.i(c1390o022);
        c1390o022.C();
        contentValues.put("unmatched_pfo", c1354c0.f9501z);
        C1390o0 c1390o023 = c1396q0.f9714Y;
        C1396q0.i(c1390o023);
        c1390o023.C();
        contentValues.put("unmatched_uwa", c1354c0.f9457A);
        C1390o0 c1390o024 = c1396q0.f9714Y;
        C1396q0.i(c1390o024);
        c1390o024.C();
        contentValues.put("ad_campaign_info", c1354c0.f9464H);
        if (c1365g.N(E5, G.f9138j1)) {
            C1390o0 c1390o025 = c1396q0.f9714Y;
            C1396q0.i(c1390o025);
            c1390o025.C();
            contentValues.put("last_diagnostics_signal_upload_timestamp", Long.valueOf(c1354c0.f9466J));
        }
        try {
            SQLiteDatabase t02 = t0();
            if (t02.update("apps", contentValues, "app_id = ?", new String[]{E5}) == 0 && t02.insertWithOnConflict("apps", null, contentValues, 5) == -1) {
                C1396q0.i(x6);
                x6.f9395X.b(X.K(E5), "Failed to insert/update app (got -1). appId");
            }
        } catch (SQLiteException e6) {
            C1396q0.i(x6);
            x6.f9395X.c(X.K(E5), "Error storing app. appId", e6);
        }
    }

    public final boolean I(String str) {
        EnumC1349a1[] enumC1349a1Arr = {EnumC1349a1.GOOGLE_SIGNAL};
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(Integer.valueOf(enumC1349a1Arr[0].f9434S));
        String h02 = h0(arrayList);
        String g02 = g0();
        StringBuilder sb = new StringBuilder(h02.length() + 61 + g02.length());
        sb.append("SELECT COUNT(1) > 0 FROM upload_queue WHERE app_id=?");
        sb.append(h02);
        sb.append(" AND NOT ");
        sb.append(g02);
        return Y(sb.toString(), new String[]{str}) != 0;
    }

    public final C1374j I0(long j, String str, boolean z2, boolean z6, boolean z7, boolean z8) {
        return J0(j, str, 1L, false, false, z2, false, z6, z7, z8);
    }

    public final void J(Long l6) {
        C1396q0 c1396q0 = (C1396q0) this.f2277S;
        C();
        D();
        try {
            if (t0().delete("upload_queue", "rowid=?", new String[]{l6.toString()}) != 1) {
                X x6 = c1396q0.f9713X;
                C1396q0.i(x6);
                x6.f9398a0.a("Deleted fewer rows from upload_queue than expected");
            }
        } catch (SQLiteException e6) {
            X x7 = c1396q0.f9713X;
            C1396q0.i(x7);
            x7.f9395X.b(e6, "Failed to delete a MeasurementBatch in a upload_queue table");
            throw e6;
        }
    }

    public final C1374j J0(long j, String str, long j6, boolean z2, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11) {
        C1396q0 c1396q0 = (C1396q0) this.f2277S;
        F2.C.e(str);
        C();
        D();
        String[] strArr = {str};
        C1374j c1374j = new C1374j();
        Cursor cursor = null;
        try {
            try {
                SQLiteDatabase t02 = t0();
                cursor = t02.query("apps", new String[]{"day", "daily_events_count", "daily_public_events_count", "daily_conversions_count", "daily_error_events_count", "daily_realtime_events_count", "daily_realtime_dcu_count", "daily_registered_triggers_count"}, "app_id=?", new String[]{str}, null, null, null);
                if (cursor.moveToFirst()) {
                    if (cursor.getLong(0) == j) {
                        c1374j.f9602b = cursor.getLong(1);
                        c1374j.f9601a = cursor.getLong(2);
                        c1374j.f9603c = cursor.getLong(3);
                        c1374j.f9604d = cursor.getLong(4);
                        c1374j.f9605e = cursor.getLong(5);
                        c1374j.f9606f = cursor.getLong(6);
                        c1374j.f9607g = cursor.getLong(7);
                    }
                    if (z2) {
                        c1374j.f9602b += j6;
                    }
                    if (z6) {
                        c1374j.f9601a += j6;
                    }
                    if (z7) {
                        c1374j.f9603c += j6;
                    }
                    if (z8) {
                        c1374j.f9604d += j6;
                    }
                    if (z9) {
                        c1374j.f9605e += j6;
                    }
                    if (z10) {
                        c1374j.f9606f += j6;
                    }
                    if (z11) {
                        c1374j.f9607g += j6;
                    }
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("day", Long.valueOf(j));
                    contentValues.put("daily_public_events_count", Long.valueOf(c1374j.f9601a));
                    contentValues.put("daily_events_count", Long.valueOf(c1374j.f9602b));
                    contentValues.put("daily_conversions_count", Long.valueOf(c1374j.f9603c));
                    contentValues.put("daily_error_events_count", Long.valueOf(c1374j.f9604d));
                    contentValues.put("daily_realtime_events_count", Long.valueOf(c1374j.f9605e));
                    contentValues.put("daily_realtime_dcu_count", Long.valueOf(c1374j.f9606f));
                    contentValues.put("daily_registered_triggers_count", Long.valueOf(c1374j.f9607g));
                    t02.update("apps", contentValues, "app_id=?", strArr);
                } else {
                    X x6 = c1396q0.f9713X;
                    C1396q0.i(x6);
                    x6.f9398a0.b(X.K(str), "Not updating daily counts, app is not known. appId");
                }
            } catch (SQLiteException e6) {
                X x7 = c1396q0.f9713X;
                C1396q0.i(x7);
                x7.f9395X.c(X.K(str), "Error updating daily counts. appId", e6);
            }
            if (cursor != null) {
                cursor.close();
            }
            return c1374j;
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003f  */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String K() {
        /*
            r6 = this;
            android.database.sqlite.SQLiteDatabase r0 = r6.t0()
            r1 = 0
            java.lang.String r2 = "select app_id from queue order by has_realtime desc, rowid asc limit 1;"
            android.database.Cursor r0 = r0.rawQuery(r2, r1)     // Catch: java.lang.Throwable -> L22 android.database.sqlite.SQLiteException -> L24
            boolean r2 = r0.moveToFirst()     // Catch: java.lang.Throwable -> L1a android.database.sqlite.SQLiteException -> L1c
            if (r2 == 0) goto L37
            r2 = 0
            java.lang.String r1 = r0.getString(r2)     // Catch: java.lang.Throwable -> L1a android.database.sqlite.SQLiteException -> L1c
            r0.close()
            return r1
        L1a:
            r1 = move-exception
            goto L1e
        L1c:
            r2 = move-exception
            goto L27
        L1e:
            r5 = r1
            r1 = r0
            r0 = r5
            goto L3d
        L22:
            r0 = move-exception
            goto L3d
        L24:
            r0 = move-exception
            r2 = r0
            r0 = r1
        L27:
            java.lang.Object r3 = r6.f2277S     // Catch: java.lang.Throwable -> L1a
            g3.q0 r3 = (g3.C1396q0) r3     // Catch: java.lang.Throwable -> L1a
            g3.X r3 = r3.f9713X     // Catch: java.lang.Throwable -> L1a
            g3.C1396q0.i(r3)     // Catch: java.lang.Throwable -> L1a
            g3.V r3 = r3.f9395X     // Catch: java.lang.Throwable -> L1a
            java.lang.String r4 = "Database error getting next bundle app id"
            r3.b(r2, r4)     // Catch: java.lang.Throwable -> L1a
        L37:
            if (r0 == 0) goto L3c
            r0.close()
        L3c:
            return r1
        L3d:
            if (r1 == 0) goto L42
            r1.close()
        L42:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: g3.C1383m.K():java.lang.String");
    }

    /* JADX WARN: Not initialized variable reg: 3, insn: 0x006c: MOVE (r2 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]) (LINE:109), block:B:27:0x006c */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final B.B0 K0(java.lang.String r12) {
        /*
            r11 = this;
            java.lang.Object r0 = r11.f2277S
            r1 = r0
            g3.q0 r1 = (g3.C1396q0) r1
            F2.C.e(r12)
            r11.C()
            r11.D()
            r2 = 0
            android.database.sqlite.SQLiteDatabase r3 = r11.t0()     // Catch: java.lang.Throwable -> L6e android.database.sqlite.SQLiteException -> L71
            java.lang.String r4 = "apps"
            java.lang.String r0 = "remote_config"
            java.lang.String r5 = "config_last_modified_time"
            java.lang.String r6 = "e_tag"
            java.lang.String[] r5 = new java.lang.String[]{r0, r5, r6}     // Catch: java.lang.Throwable -> L6e android.database.sqlite.SQLiteException -> L71
            java.lang.String r6 = "app_id=?"
            java.lang.String[] r7 = new java.lang.String[]{r12}     // Catch: java.lang.Throwable -> L6e android.database.sqlite.SQLiteException -> L71
            r10 = 0
            r8 = 0
            r9 = 0
            android.database.Cursor r3 = r3.query(r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L6e android.database.sqlite.SQLiteException -> L71
            boolean r0 = r3.moveToFirst()     // Catch: java.lang.Throwable -> L59 android.database.sqlite.SQLiteException -> L5c
            if (r0 != 0) goto L33
            goto L83
        L33:
            r0 = 0
            byte[] r0 = r3.getBlob(r0)     // Catch: java.lang.Throwable -> L59 android.database.sqlite.SQLiteException -> L5c
            r4 = 1
            java.lang.String r4 = r3.getString(r4)     // Catch: java.lang.Throwable -> L59 android.database.sqlite.SQLiteException -> L5c
            r5 = 2
            java.lang.String r5 = r3.getString(r5)     // Catch: java.lang.Throwable -> L59 android.database.sqlite.SQLiteException -> L5c
            boolean r6 = r3.moveToNext()     // Catch: java.lang.Throwable -> L59 android.database.sqlite.SQLiteException -> L5c
            if (r6 == 0) goto L5e
            g3.X r6 = r1.f9713X     // Catch: java.lang.Throwable -> L59 android.database.sqlite.SQLiteException -> L5c
            g3.C1396q0.i(r6)     // Catch: java.lang.Throwable -> L59 android.database.sqlite.SQLiteException -> L5c
            g3.V r6 = r6.f9395X     // Catch: java.lang.Throwable -> L59 android.database.sqlite.SQLiteException -> L5c
            java.lang.String r7 = "Got multiple records for app config, expected one. appId"
            g3.W r8 = g3.X.K(r12)     // Catch: java.lang.Throwable -> L59 android.database.sqlite.SQLiteException -> L5c
            r6.b(r8, r7)     // Catch: java.lang.Throwable -> L59 android.database.sqlite.SQLiteException -> L5c
            goto L5e
        L59:
            r0 = move-exception
            r12 = r0
            goto L6c
        L5c:
            r0 = move-exception
            goto L73
        L5e:
            if (r0 != 0) goto L61
            goto L83
        L61:
            B.B0 r6 = new B.B0     // Catch: java.lang.Throwable -> L59 android.database.sqlite.SQLiteException -> L5c
            r7 = 27
            r6.<init>(r0, r4, r5, r7)     // Catch: java.lang.Throwable -> L59 android.database.sqlite.SQLiteException -> L5c
            r3.close()
            return r6
        L6c:
            r2 = r3
            goto L89
        L6e:
            r0 = move-exception
            r12 = r0
            goto L89
        L71:
            r0 = move-exception
            r3 = r2
        L73:
            g3.X r1 = r1.f9713X     // Catch: java.lang.Throwable -> L59
            g3.C1396q0.i(r1)     // Catch: java.lang.Throwable -> L59
            g3.V r1 = r1.f9395X     // Catch: java.lang.Throwable -> L59
            java.lang.String r4 = "Error querying remote config. appId"
            g3.W r12 = g3.X.K(r12)     // Catch: java.lang.Throwable -> L59
            r1.c(r12, r4, r0)     // Catch: java.lang.Throwable -> L59
        L83:
            if (r3 == 0) goto L88
            r3.close()
        L88:
            return r2
        L89:
            if (r2 == 0) goto L8e
            r2.close()
        L8e:
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: g3.C1383m.K0(java.lang.String):B.B0");
    }

    public final void L(long j) {
        C();
        D();
        try {
            if (t0().delete("queue", "rowid=?", new String[]{String.valueOf(j)}) == 1) {
            } else {
                throw new SQLiteException("Deleted fewer rows from queue than expected");
            }
        } catch (SQLiteException e6) {
            X x6 = ((C1396q0) this.f2277S).f9713X;
            C1396q0.i(x6);
            x6.f9395X.b(e6, "Failed to delete a bundle in a queue table");
            throw e6;
        }
    }

    public final void L0(G4 g42, boolean z2) {
        C();
        D();
        F2.C.e(g42.t());
        F2.C.j(g42.g2());
        M();
        C1396q0 c1396q0 = (C1396q0) this.f2277S;
        c1396q0.f9718c0.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        long h22 = g42.h2();
        F f6 = G.f9093R;
        long longValue = currentTimeMillis - ((Long) f6.a(null)).longValue();
        X x6 = c1396q0.f9713X;
        if (h22 < longValue || g42.h2() > ((Long) f6.a(null)).longValue() + currentTimeMillis) {
            C1396q0.i(x6);
            x6.f9398a0.d("Storing bundle outside of the max uploading time span. appId, now, timestamp", X.K(g42.t()), Long.valueOf(currentTimeMillis), Long.valueOf(g42.h2()));
        }
        byte[] a3 = g42.a();
        try {
            P1 p12 = this.f9019T.f9224Y;
            N1.T(p12);
            byte[] m0 = p12.m0(a3);
            C1396q0.i(x6);
            x6.f9403f0.b(Integer.valueOf(m0.length), "Saving bundle, size");
            ContentValues contentValues = new ContentValues();
            contentValues.put("app_id", g42.t());
            contentValues.put("bundle_end_timestamp", Long.valueOf(g42.h2()));
            contentValues.put(Constants.ScionAnalytics.MessageType.DATA_MESSAGE, m0);
            contentValues.put("has_realtime", Integer.valueOf(z2 ? 1 : 0));
            if (g42.t0()) {
                contentValues.put("retry_count", Integer.valueOf(g42.u0()));
            }
            try {
                if (t0().insert("queue", null, contentValues) == -1) {
                    C1396q0.i(x6);
                    x6.f9395X.b(X.K(g42.t()), "Failed to insert bundle (got -1). appId");
                }
            } catch (SQLiteException e6) {
                C1396q0.i(x6);
                x6.f9395X.c(X.K(g42.t()), "Error storing bundle. appId", e6);
            }
        } catch (IOException e7) {
            C1396q0.i(x6);
            x6.f9395X.c(X.K(g42.t()), "Data loss. Failed to serialize bundle. appId", e7);
        }
    }

    public final void M() {
        C();
        D();
        if (n0()) {
            N1 n12 = this.f9019T;
            long a3 = n12.f9226a0.f9737W.a();
            C1396q0 c1396q0 = (C1396q0) this.f2277S;
            c1396q0.f9718c0.getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (Math.abs(elapsedRealtime - a3) > ((Long) G.f9083M.a(null)).longValue()) {
                n12.f9226a0.f9737W.b(elapsedRealtime);
                C();
                D();
                if (n0()) {
                    SQLiteDatabase t02 = t0();
                    c1396q0.f9718c0.getClass();
                    int delete = t02.delete("queue", "abs(bundle_end_timestamp - ?) > cast(? as integer)", new String[]{String.valueOf(System.currentTimeMillis()), String.valueOf(((Long) G.f9093R.a(null)).longValue())});
                    if (delete > 0) {
                        X x6 = c1396q0.f9713X;
                        C1396q0.i(x6);
                        x6.f9403f0.b(Integer.valueOf(delete), "Deleted stale rows. rowsDeleted");
                    }
                }
            }
        }
    }

    public final void N(ArrayList arrayList) {
        C();
        D();
        F2.C.h(arrayList);
        if (arrayList.size() == 0) {
            throw new IllegalArgumentException("Given Integer is zero");
        }
        if (n0()) {
            String join = TextUtils.join(",", arrayList);
            String f6 = AbstractC1781v.f(new StringBuilder(String.valueOf(join).length() + 2), "(", join, ")");
            long Y3 = Y(AbstractC1781v.f(new StringBuilder(f6.length() + 80), "SELECT COUNT(1) FROM queue WHERE rowid IN ", f6, " AND retry_count =  2147483647 LIMIT 1"), null);
            C1396q0 c1396q0 = (C1396q0) this.f2277S;
            if (Y3 > 0) {
                X x6 = c1396q0.f9713X;
                C1396q0.i(x6);
                x6.f9398a0.a("The number of upload retries exceeds the limit. Will remain unchanged.");
            }
            try {
                SQLiteDatabase t02 = t0();
                StringBuilder sb = new StringBuilder(f6.length() + 127);
                sb.append("UPDATE queue SET retry_count = IFNULL(retry_count, 0) + 1 WHERE rowid IN ");
                sb.append(f6);
                sb.append(" AND (retry_count IS NULL OR retry_count < 2147483647)");
                t02.execSQL(sb.toString());
            } catch (SQLiteException e6) {
                X x7 = c1396q0.f9713X;
                C1396q0.i(x7);
                x7.f9395X.b(e6, "Error incrementing retry count. error");
            }
        }
    }

    public final void O(Long l6) {
        C();
        D();
        if (n0()) {
            StringBuilder sb = new StringBuilder(l6.toString().length() + 86);
            sb.append("SELECT COUNT(1) FROM upload_queue WHERE rowid = ");
            sb.append(l6);
            sb.append(" AND retry_count =  2147483647 LIMIT 1");
            long Y3 = Y(sb.toString(), null);
            C1396q0 c1396q0 = (C1396q0) this.f2277S;
            if (Y3 > 0) {
                X x6 = c1396q0.f9713X;
                C1396q0.i(x6);
                x6.f9398a0.a("The number of upload retries exceeds the limit. Will remain unchanged.");
            }
            try {
                SQLiteDatabase t02 = t0();
                c1396q0.f9718c0.getClass();
                long currentTimeMillis = System.currentTimeMillis();
                StringBuilder sb2 = new StringBuilder(String.valueOf(currentTimeMillis).length() + 60);
                sb2.append(" SET retry_count = retry_count + 1, last_upload_timestamp = ");
                sb2.append(currentTimeMillis);
                String sb3 = sb2.toString();
                StringBuilder sb4 = new StringBuilder(sb3.length() + 34 + l6.toString().length() + 29);
                sb4.append("UPDATE upload_queue");
                sb4.append(sb3);
                sb4.append(" WHERE rowid = ");
                sb4.append(l6);
                sb4.append(" AND retry_count < 2147483647");
                t02.execSQL(sb4.toString());
            } catch (SQLiteException e6) {
                X x7 = c1396q0.f9713X;
                C1396q0.i(x7);
                x7.f9395X.b(e6, "Error incrementing retry count. error");
            }
        }
    }

    public final Object P(Cursor cursor, int i5) {
        int type = cursor.getType(i5);
        C1396q0 c1396q0 = (C1396q0) this.f2277S;
        if (type == 0) {
            X x6 = c1396q0.f9713X;
            C1396q0.i(x6);
            x6.f9395X.a("Loaded invalid null value from database");
            return null;
        }
        if (type == 1) {
            return Long.valueOf(cursor.getLong(i5));
        }
        if (type == 2) {
            return Double.valueOf(cursor.getDouble(i5));
        }
        if (type == 3) {
            return cursor.getString(i5);
        }
        if (type == 4) {
            X x7 = c1396q0.f9713X;
            C1396q0.i(x7);
            x7.f9395X.a("Loaded invalid blob type value, ignoring it");
            return null;
        }
        X x8 = c1396q0.f9713X;
        C1396q0.i(x8);
        x8.f9395X.b(Integer.valueOf(type), "Loaded invalid unknown value type, ignoring it");
        return null;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:(3:2|3|4)|(2:6|(3:8|9|10)(1:13))|14|15|(1:17)(2:20|21)|18|9|10) */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00a4, code lost:
    
        r1 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00ab, code lost:
    
        r4 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00ac, code lost:
    
        r0 = r0.f9713X;
        g3.C1396q0.i(r0);
        r0.f9395X.d("Error inserting column. appId", g3.X.K(r14), "first_open_count", r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00bc, code lost:
    
        r7 = r4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long Q(java.lang.String r14) {
        /*
            r13 = this;
            java.lang.Object r0 = r13.f2277S
            g3.q0 r0 = (g3.C1396q0) r0
            java.lang.String r1 = "select first_open_count from app2 where app_id=?"
            F2.C.e(r14)
            java.lang.String r2 = "first_open_count"
            F2.C.e(r2)
            r13.C()
            r13.D()
            android.database.sqlite.SQLiteDatabase r3 = r13.t0()
            r3.beginTransaction()
            r4 = 0
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> L6f
            r7 = 48
            r6.<init>(r7)     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> L6f
            r6.append(r1)     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> L6f
            java.lang.String r1 = r6.toString()     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> L6f
            java.lang.String[] r6 = new java.lang.String[]{r14}     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> L6f
            r7 = -1
            long r9 = r13.Z(r1, r6, r7)     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> L6f
            int r1 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            java.lang.String r6 = "app2"
            java.lang.String r11 = "app_id"
            if (r1 != 0) goto L72
            android.content.ContentValues r1 = new android.content.ContentValues     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> L6f
            r1.<init>()     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> L6f
            r1.put(r11, r14)     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> L6f
            r9 = 0
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> L6f
            r1.put(r2, r9)     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> L6f
            java.lang.String r10 = "previous_install_count"
            r1.put(r10, r9)     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> L6f
            r9 = 0
            r10 = 5
            long r9 = r3.insertWithOnConflict(r6, r9, r1, r10)     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> L6f
            int r1 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r1 != 0) goto L71
            g3.X r1 = r0.f9713X     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> L6f
            g3.C1396q0.i(r1)     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> L6f
            g3.V r1 = r1.f9395X     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> L6f
            java.lang.String r6 = "Failed to insert column (got -1). appId"
            g3.W r9 = g3.X.K(r14)     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> L6f
            r1.c(r9, r6, r2)     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> L6f
            goto Lbd
        L6d:
            r14 = move-exception
            goto Lc1
        L6f:
            r1 = move-exception
            goto Lac
        L71:
            r9 = r4
        L72:
            android.content.ContentValues r1 = new android.content.ContentValues     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> La4
            r1.<init>()     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> La4
            r1.put(r11, r14)     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> La4
            r11 = 1
            long r11 = r11 + r9
            java.lang.Long r11 = java.lang.Long.valueOf(r11)     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> La4
            r1.put(r2, r11)     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> La4
            java.lang.String r11 = "app_id = ?"
            java.lang.String[] r12 = new java.lang.String[]{r14}     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> La4
            int r1 = r3.update(r6, r1, r11, r12)     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> La4
            long r11 = (long) r1     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> La4
            int r1 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r1 != 0) goto La6
            g3.X r1 = r0.f9713X     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> La4
            g3.C1396q0.i(r1)     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> La4
            g3.V r1 = r1.f9395X     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> La4
            java.lang.String r4 = "Failed to update column (got 0). appId"
            g3.W r5 = g3.X.K(r14)     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> La4
            r1.c(r5, r4, r2)     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> La4
            goto Lbd
        La4:
            r1 = move-exception
            goto Lab
        La6:
            r3.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> La4
            r7 = r9
            goto Lbd
        Lab:
            r4 = r9
        Lac:
            g3.X r0 = r0.f9713X     // Catch: java.lang.Throwable -> L6d
            g3.C1396q0.i(r0)     // Catch: java.lang.Throwable -> L6d
            g3.V r0 = r0.f9395X     // Catch: java.lang.Throwable -> L6d
            java.lang.String r6 = "Error inserting column. appId"
            g3.W r14 = g3.X.K(r14)     // Catch: java.lang.Throwable -> L6d
            r0.d(r6, r14, r2, r1)     // Catch: java.lang.Throwable -> L6d
            r7 = r4
        Lbd:
            r3.endTransaction()
            return r7
        Lc1:
            r3.endTransaction()
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: g3.C1383m.Q(java.lang.String):long");
    }

    public final boolean R(String str, String str2) {
        return Y("select count(1) from raw_events where app_id = ? and name = ?", new String[]{str, str2}) > 0;
    }

    public final void S(ArrayList arrayList) {
        F2.C.h(arrayList);
        C();
        D();
        StringBuilder sb = new StringBuilder("rowid in (");
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            if (i5 != 0) {
                sb.append(",");
            }
            sb.append(((Long) arrayList.get(i5)).longValue());
        }
        sb.append(")");
        int delete = t0().delete("raw_events", sb.toString(), null);
        if (delete != arrayList.size()) {
            X x6 = ((C1396q0) this.f2277S).f9713X;
            C1396q0.i(x6);
            x6.f9395X.c(Integer.valueOf(delete), "Deleted fewer rows from raw events table than expected", Integer.valueOf(arrayList.size()));
        }
    }

    public final long T(String str) {
        F2.C.e(str);
        return Z("select count(1) from events where app_id=? and name not like '!_%' escape '!'", new String[]{str}, 0L);
    }

    public final void U(String str, Long l6, long j, C1005y4 c1005y4) {
        C();
        D();
        F2.C.h(c1005y4);
        F2.C.e(str);
        byte[] a3 = c1005y4.a();
        C1396q0 c1396q0 = (C1396q0) this.f2277S;
        X x6 = c1396q0.f9713X;
        X x7 = c1396q0.f9713X;
        C1396q0.i(x6);
        x6.f9403f0.c(c1396q0.f9717b0.a(str), "Saving complex main event, appId, data size", Integer.valueOf(a3.length));
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("event_id", l6);
        contentValues.put("children_to_process", Long.valueOf(j));
        contentValues.put("main_event", a3);
        try {
            if (t0().insertWithOnConflict("main_event_params", null, contentValues, 5) == -1) {
                C1396q0.i(x7);
                x7.f9395X.b(X.K(str), "Failed to insert complex main event (got -1). appId");
            }
        } catch (SQLiteException e6) {
            C1396q0.i(x7);
            x7.f9395X.c(X.K(str), "Error storing complex main event. appId", e6);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0116 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x02a5 A[Catch: SQLiteException -> 0x02c1, TRY_LEAVE, TryCatch #7 {SQLiteException -> 0x02c1, blocks: (B:78:0x028a, B:80:0x02a5), top: B:77:0x028a }] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01da  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void V(java.lang.String r26, java.lang.Long r27, java.lang.String r28, android.os.Bundle r29) {
        /*
            Method dump skipped, instructions count: 734
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: g3.C1383m.V(java.lang.String, java.lang.Long, java.lang.String, android.os.Bundle):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0059, code lost:
    
        if (r5 == 0) goto L23;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0064  */
    /* JADX WARN: Type inference failed for: r3v1, types: [android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v8, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r5v9, types: [android.database.Cursor] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final g3.C0 W(java.lang.String r5) {
        /*
            r4 = this;
            java.lang.Object r0 = r4.f2277S
            g3.q0 r0 = (g3.C1396q0) r0
            F2.C.h(r5)
            r4.C()
            r4.D()
            java.lang.String[] r5 = new java.lang.String[]{r5}
            java.lang.String r1 = "select consent_state, consent_source from consent_settings where app_id=? limit 1;"
            r2 = 0
            android.database.sqlite.SQLiteDatabase r3 = r4.t0()     // Catch: java.lang.Throwable -> L47 android.database.sqlite.SQLiteException -> L4a
            android.database.Cursor r5 = r3.rawQuery(r1, r5)     // Catch: java.lang.Throwable -> L47 android.database.sqlite.SQLiteException -> L4a
            boolean r1 = r5.moveToFirst()     // Catch: java.lang.Throwable -> L32 android.database.sqlite.SQLiteException -> L34
            if (r1 != 0) goto L36
            g3.X r1 = r0.f9713X     // Catch: java.lang.Throwable -> L32 android.database.sqlite.SQLiteException -> L34
            g3.C1396q0.i(r1)     // Catch: java.lang.Throwable -> L32 android.database.sqlite.SQLiteException -> L34
            g3.V r1 = r1.f9403f0     // Catch: java.lang.Throwable -> L32 android.database.sqlite.SQLiteException -> L34
            java.lang.String r3 = "No data found"
            r1.a(r3)     // Catch: java.lang.Throwable -> L32 android.database.sqlite.SQLiteException -> L34
        L2e:
            r5.close()
            goto L5c
        L32:
            r0 = move-exception
            goto L45
        L34:
            r1 = move-exception
            goto L4d
        L36:
            r1 = 0
            java.lang.String r1 = r5.getString(r1)     // Catch: java.lang.Throwable -> L32 android.database.sqlite.SQLiteException -> L34
            r3 = 1
            int r3 = r5.getInt(r3)     // Catch: java.lang.Throwable -> L32 android.database.sqlite.SQLiteException -> L34
            g3.C0 r2 = g3.C0.c(r3, r1)     // Catch: java.lang.Throwable -> L32 android.database.sqlite.SQLiteException -> L34
            goto L2e
        L45:
            r2 = r5
            goto L62
        L47:
            r5 = move-exception
            r0 = r5
            goto L62
        L4a:
            r5 = move-exception
            r1 = r5
            r5 = r2
        L4d:
            g3.X r0 = r0.f9713X     // Catch: java.lang.Throwable -> L32
            g3.C1396q0.i(r0)     // Catch: java.lang.Throwable -> L32
            g3.V r0 = r0.f9395X     // Catch: java.lang.Throwable -> L32
            java.lang.String r3 = "Error querying database."
            r0.b(r1, r3)     // Catch: java.lang.Throwable -> L32
            if (r5 == 0) goto L5c
            goto L2e
        L5c:
            if (r2 != 0) goto L61
            g3.C0 r5 = g3.C0.f9016c
            return r5
        L61:
            return r2
        L62:
            if (r2 == 0) goto L67
            r2.close()
        L67:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: g3.C1383m.W(java.lang.String):g3.C0");
    }

    public final void X(String str, A1 a12) {
        C();
        D();
        F2.C.e(str);
        C1396q0 c1396q0 = (C1396q0) this.f2277S;
        c1396q0.f9718c0.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        F f6 = G.f9157u0;
        long longValue = currentTimeMillis - ((Long) f6.a(null)).longValue();
        long j = a12.f8979T;
        X x6 = c1396q0.f9713X;
        if (j < longValue || j > ((Long) f6.a(null)).longValue() + currentTimeMillis) {
            C1396q0.i(x6);
            x6.f9398a0.d("Storing trigger URI outside of the max retention time span. appId, now, timestamp", X.K(str), Long.valueOf(currentTimeMillis), Long.valueOf(j));
        }
        C1396q0.i(x6);
        x6.f9403f0.a("Saving trigger URI");
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("trigger_uri", a12.f8978S);
        contentValues.put("source", Integer.valueOf(a12.f8980U));
        contentValues.put("timestamp_millis", Long.valueOf(j));
        try {
            if (t0().insert("trigger_uris", null, contentValues) == -1) {
                C1396q0.i(x6);
                x6.f9395X.b(X.K(str), "Failed to insert trigger URI (got -1). appId");
            }
        } catch (SQLiteException e6) {
            C1396q0.i(x6);
            x6.f9395X.c(X.K(str), "Error storing trigger URI. appId", e6);
        }
    }

    public final long Y(String str, String[] strArr) {
        Cursor cursor = null;
        try {
            try {
                Cursor rawQuery = t0().rawQuery(str, strArr);
                if (!rawQuery.moveToFirst()) {
                    throw new SQLiteException("Database returned empty set");
                }
                long j = rawQuery.getLong(0);
                rawQuery.close();
                return j;
            } catch (SQLiteException e6) {
                X x6 = ((C1396q0) this.f2277S).f9713X;
                C1396q0.i(x6);
                x6.f9395X.c(str, "Database error", e6);
                throw e6;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    public final long Z(String str, String[] strArr, long j) {
        Cursor cursor = null;
        try {
            try {
                cursor = t0().rawQuery(str, strArr);
                if (cursor.moveToFirst()) {
                    j = cursor.getLong(0);
                }
                cursor.close();
                return j;
            } catch (SQLiteException e6) {
                X x6 = ((C1396q0) this.f2277S).f9713X;
                C1396q0.i(x6);
                x6.f9395X.c(str, "Database error", e6);
                throw e6;
            }
        } catch (Throwable th) {
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
    }

    public final String a0(String str, String[] strArr) {
        Cursor cursor = null;
        try {
            try {
                cursor = t0().rawQuery(str, strArr);
                if (!cursor.moveToFirst()) {
                    cursor.close();
                    return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
                }
                String string = cursor.getString(0);
                cursor.close();
                return string;
            } catch (SQLiteException e6) {
                X x6 = ((C1396q0) this.f2277S).f9713X;
                C1396q0.i(x6);
                x6.f9395X.c(str, "Database error", e6);
                throw e6;
            }
        } catch (Throwable th) {
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
    }

    public final void b0(ContentValues contentValues) {
        C1396q0 c1396q0 = (C1396q0) this.f2277S;
        try {
            SQLiteDatabase t02 = t0();
            if (contentValues.getAsString("app_id") == null) {
                X x6 = c1396q0.f9713X;
                C1396q0.i(x6);
                x6.f9397Z.b(X.K("app_id"), "Value of the primary key is not set.");
                return;
            }
            new StringBuilder(10).append("app_id = ?");
            if (t02.update("consent_settings", contentValues, r6.toString(), new String[]{r5}) == 0 && t02.insertWithOnConflict("consent_settings", null, contentValues, 5) == -1) {
                X x7 = c1396q0.f9713X;
                C1396q0.i(x7);
                x7.f9395X.c(X.K("consent_settings"), "Failed to insert/update table (got -1). key", X.K("app_id"));
            }
        } catch (SQLiteException e6) {
            X x8 = c1396q0.f9713X;
            C1396q0.i(x8);
            x8.f9395X.d("Error storing into table. key", X.K("consent_settings"), X.K("app_id"), e6);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0127  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final g3.r c0(java.lang.String r31, java.lang.String r32, java.lang.String r33) {
        /*
            Method dump skipped, instructions count: 305
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: g3.C1383m.c0(java.lang.String, java.lang.String, java.lang.String):g3.r");
    }

    public final void d0(String str, r rVar) {
        C1396q0 c1396q0 = (C1396q0) this.f2277S;
        F2.C.h(rVar);
        C();
        D();
        ContentValues contentValues = new ContentValues();
        String str2 = rVar.f9743a;
        contentValues.put("app_id", str2);
        contentValues.put(io.flutter.plugins.firebase.analytics.Constants.NAME, rVar.f9744b);
        contentValues.put("lifetime_count", Long.valueOf(rVar.f9745c));
        contentValues.put("current_bundle_count", Long.valueOf(rVar.f9746d));
        contentValues.put("last_fire_timestamp", Long.valueOf(rVar.f9748f));
        contentValues.put("last_bundled_timestamp", Long.valueOf(rVar.f9749g));
        contentValues.put("last_bundled_day", rVar.f9750h);
        contentValues.put("last_sampled_complex_event_id", rVar.f9751i);
        contentValues.put("last_sampling_rate", rVar.j);
        contentValues.put("current_session_count", Long.valueOf(rVar.f9747e));
        Boolean bool = rVar.f9752k;
        contentValues.put("last_exempt_from_sampling", (bool == null || !bool.booleanValue()) ? null : 1L);
        try {
            if (t0().insertWithOnConflict(str, null, contentValues, 5) == -1) {
                X x6 = c1396q0.f9713X;
                C1396q0.i(x6);
                x6.f9395X.b(X.K(str2), "Failed to insert/update event aggregates (got -1). appId");
            }
        } catch (SQLiteException e6) {
            X x7 = c1396q0.f9713X;
            C1396q0.i(x7);
            x7.f9395X.c(X.K(str2), "Error storing event aggregates. appId", e6);
        }
    }

    public final void e0(String str, String str2) {
        F2.C.e(str2);
        C();
        D();
        try {
            t0().delete(str, "app_id=?", new String[]{str2});
        } catch (SQLiteException e6) {
            X x6 = ((C1396q0) this.f2277S).f9713X;
            C1396q0.i(x6);
            x6.f9395X.c(X.K(str2), "Error deleting snapshot. appId", e6);
        }
    }

    public final O1 f0(String str, long j, byte[] bArr, String str2, String str3, int i5, int i6, long j6, long j7, long j8) {
        O1 o12;
        C1396q0 c1396q0;
        EnumC1349a1 enumC1349a1;
        boolean isEmpty = TextUtils.isEmpty(str2);
        C1396q0 c1396q02 = (C1396q0) this.f2277S;
        if (isEmpty) {
            X x6 = c1396q02.f9713X;
            C1396q0.i(x6);
            x6.f9402e0.a("Upload uri is null or empty. Destination is unknown. Dropping batch. ");
            return null;
        }
        try {
            D4 d4 = (D4) P1.n0(E4.A(), bArr);
            EnumC1349a1[] values = EnumC1349a1.values();
            int length = values.length;
            int i7 = 0;
            while (true) {
                if (i7 >= length) {
                    enumC1349a1 = EnumC1349a1.UNKNOWN;
                    break;
                }
                enumC1349a1 = values[i7];
                if (enumC1349a1.f9434S == i5) {
                    break;
                }
                i7++;
            }
            EnumC1349a1 enumC1349a12 = enumC1349a1;
            if (enumC1349a12 != EnumC1349a1.GOOGLE_SIGNAL && enumC1349a12 != EnumC1349a1.GOOGLE_SIGNAL_PENDING && i6 > 0) {
                ArrayList arrayList = new ArrayList();
                Iterator it = Collections.unmodifiableList(((E4) d4.f7348T).t()).iterator();
                while (it.hasNext()) {
                    F4 f42 = (F4) ((G4) it.next()).k();
                    f42.e();
                    ((G4) f42.f7348T).X0(i6);
                    arrayList.add((G4) f42.h());
                }
                d4.e();
                ((E4) d4.f7348T).F();
                d4.e();
                ((E4) d4.f7348T).E(arrayList);
            }
            HashMap hashMap = new HashMap();
            if (str3 != null) {
                String[] split = str3.split("\r\n");
                int length2 = split.length;
                int i8 = 0;
                while (true) {
                    if (i8 >= length2) {
                        break;
                    }
                    String str4 = split[i8];
                    if (str4.isEmpty()) {
                        break;
                    }
                    String[] split2 = str4.split("=", 2);
                    if (split2.length != 2) {
                        X x7 = c1396q02.f9713X;
                        C1396q0.i(x7);
                        x7.f9395X.b(str4, "Invalid upload header: ");
                        break;
                    }
                    hashMap.put(split2[0], split2[1]);
                    i8++;
                }
            }
            o12 = null;
            c1396q0 = c1396q02;
            try {
                return new O1(j, (E4) d4.h(), str2, hashMap, enumC1349a12, j6, j7, j8, i6);
            } catch (IOException e6) {
                e = e6;
                X x8 = c1396q0.f9713X;
                C1396q0.i(x8);
                x8.f9395X.c(str, "Failed to queued MeasurementBatch from upload_queue. appId", e);
                return o12;
            }
        } catch (IOException e7) {
            e = e7;
            o12 = null;
            c1396q0 = c1396q02;
        }
    }

    public final String g0() {
        ((C1396q0) this.f2277S).f9718c0.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        Locale locale = Locale.US;
        Long l6 = (Long) G.f9095S.a(null);
        l6.getClass();
        String str = "(upload_type = 1 AND ABS(creation_timestamp - " + currentTimeMillis + ") > " + l6 + ")";
        long longValue = ((Long) G.f9093R.a(null)).longValue();
        StringBuilder sb = new StringBuilder("(upload_type != 1 AND ABS(creation_timestamp - ");
        sb.append(currentTimeMillis);
        sb.append(") > ");
        String o6 = android.support.v4.media.session.a.o(sb, longValue, ")");
        StringBuilder sb2 = new StringBuilder(str.length() + 5 + o6.length() + 1);
        sb2.append("(");
        sb2.append(str);
        sb2.append(" OR ");
        sb2.append(o6);
        sb2.append(")");
        return sb2.toString();
    }

    public final void i0(String str, C0 c02) {
        F2.C.h(str);
        F2.C.h(c02);
        C();
        D();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("consent_state", c02.g());
        contentValues.put("consent_source", Integer.valueOf(c02.f9018b));
        b0(contentValues);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.List] */
    public final List j0(String str) {
        ArrayList arrayList;
        String string;
        C1396q0 c1396q0 = (C1396q0) this.f2277S;
        C();
        D();
        ArrayList arrayList2 = new ArrayList();
        try {
            SQLiteDatabase t02 = t0();
            t02.beginTransaction();
            Cursor cursor = null;
            try {
                try {
                    cursor = t02.query("diagnostic_signals", new String[]{"signal_name", "metadata", "count"}, "app_id=?", new String[]{str}, null, null, "rowid", null);
                    if (cursor.moveToFirst()) {
                        boolean isEmpty = str.isEmpty();
                        do {
                            String string2 = cursor.getString(0);
                            if (cursor.isNull(1)) {
                                string = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
                            } else {
                                string = cursor.getString(1);
                                F2.C.h(string);
                            }
                            if (string2 == null) {
                                X x6 = c1396q0.f9713X;
                                C1396q0.i(x6);
                                x6.f9395X.b(X.K(str), "Read null value from diagnostic signals table, ignoring it. appId");
                            } else {
                                long j = cursor.getLong(2);
                                H3 t3 = I3.t();
                                t3.e();
                                ((I3) t3.f7348T).u(string2);
                                t3.e();
                                ((I3) t3.f7348T).x(j);
                                t3.e();
                                ((I3) t3.f7348T).w(string);
                                if (isEmpty) {
                                    t3.e();
                                    ((I3) t3.f7348T).v();
                                }
                                arrayList2.add((I3) t3.h());
                            }
                        } while (cursor.moveToNext());
                        t02.delete("diagnostic_signals", "app_id=?", new String[]{str});
                        t02.setTransactionSuccessful();
                        arrayList = arrayList2;
                    } else {
                        t02.setTransactionSuccessful();
                        arrayList = arrayList2;
                    }
                } catch (SQLiteException e6) {
                    X x7 = c1396q0.f9713X;
                    C1396q0.i(x7);
                    x7.f9395X.c(X.K(str), "Error querying or deleting diagnostic signals. appId", e6);
                    arrayList = Collections.EMPTY_LIST;
                }
                if (cursor != null) {
                    cursor.close();
                }
                t02.endTransaction();
                return arrayList;
            } catch (Throwable th) {
                if (0 != 0) {
                    cursor.close();
                }
                t02.endTransaction();
                throw th;
            }
        } catch (SQLiteException e7) {
            X x8 = c1396q0.f9713X;
            C1396q0.i(x8);
            x8.f9395X.c(X.K(str), "Error opening database for diagnostic signals. appId", e7);
            return Collections.EMPTY_LIST;
        }
    }

    public final void k0(String str, C0 c02) {
        F2.C.h(str);
        C();
        D();
        i0(str, W(str));
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("storage_consent_at_bundling", c02.g());
        b0(contentValues);
    }

    public final C0 l0(String str) {
        F2.C.h(str);
        C();
        D();
        return C0.c(100, a0("select storage_consent_at_bundling from consent_settings where app_id=? limit 1;", new String[]{str}));
    }

    public final r m0(String str, C1005y4 c1005y4, String str2) {
        r c02 = c0("events", str, c1005y4.y());
        if (c02 != null) {
            long j = c02.f9747e + 1;
            long j6 = c02.f9746d + 1;
            return new r(c02.f9743a, c02.f9744b, c02.f9745c + 1, j6, j, c02.f9748f, c02.f9749g, c02.f9750h, c02.f9751i, c02.j, c02.f9752k);
        }
        C1396q0 c1396q0 = (C1396q0) this.f2277S;
        X x6 = c1396q0.f9713X;
        C1396q0.i(x6);
        x6.f9398a0.c(X.K(str), "Event aggregate wasn't created during raw event logging. appId, event", c1396q0.f9717b0.a(str2));
        return new r(str, c1005y4.y(), 1L, 1L, 1L, c1005y4.A(), 0L, null, null, null, null);
    }

    public final boolean n0() {
        return ((C1396q0) this.f2277S).f9708S.getDatabasePath("google_app_measurement.db").exists();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0221 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x018d A[Catch: all -> 0x007a, SQLiteException -> 0x007d, LOOP:0: B:48:0x018d->B:57:?, LOOP_START, TRY_LEAVE, TryCatch #3 {all -> 0x007a, blocks: (B:3:0x0018, B:8:0x002c, B:11:0x004a, B:13:0x0066, B:21:0x006e, B:24:0x0072, B:25:0x00ca, B:27:0x00f0, B:28:0x0102, B:30:0x0106, B:31:0x0116, B:33:0x011c, B:34:0x012c, B:43:0x015a, B:44:0x0162, B:46:0x016d, B:48:0x018d, B:50:0x019b, B:51:0x01a5, B:53:0x01e3, B:62:0x01d3, B:63:0x01ea, B:66:0x0147, B:70:0x01fc, B:72:0x020f, B:75:0x003e, B:79:0x0089, B:81:0x008f, B:84:0x009e, B:87:0x00c2, B:90:0x0094), top: B:2:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01ea A[Catch: all -> 0x007a, SQLiteException -> 0x007d, TryCatch #3 {all -> 0x007a, blocks: (B:3:0x0018, B:8:0x002c, B:11:0x004a, B:13:0x0066, B:21:0x006e, B:24:0x0072, B:25:0x00ca, B:27:0x00f0, B:28:0x0102, B:30:0x0106, B:31:0x0116, B:33:0x011c, B:34:0x012c, B:43:0x015a, B:44:0x0162, B:46:0x016d, B:48:0x018d, B:50:0x019b, B:51:0x01a5, B:53:0x01e3, B:62:0x01d3, B:63:0x01ea, B:66:0x0147, B:70:0x01fc, B:72:0x020f, B:75:0x003e, B:79:0x0089, B:81:0x008f, B:84:0x009e, B:87:0x00c2, B:90:0x0094), top: B:2:0x0018 }] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Type inference failed for: r9v26 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void o0(java.lang.String r21, long r22, long r24, e0.C1280c r26) {
        /*
            Method dump skipped, instructions count: 555
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: g3.C1383m.o0(java.lang.String, long, long, e0.c):void");
    }

    public final void q0() {
        D();
        t0().beginTransaction();
    }

    public final void r0() {
        D();
        t0().setTransactionSuccessful();
    }

    public final void s0() {
        D();
        t0().endTransaction();
    }

    public final SQLiteDatabase t0() {
        C();
        try {
            return this.f9650V.getWritableDatabase();
        } catch (SQLiteException e6) {
            X x6 = ((C1396q0) this.f2277S).f9713X;
            C1396q0.i(x6);
            x6.f9398a0.b(e6, "Error opening database");
            throw e6;
        }
    }

    public final void u0(String str) {
        r c02;
        e0("events_snapshot", str);
        Cursor cursor = null;
        try {
            try {
                cursor = t0().query("events", (String[]) Collections.singletonList(io.flutter.plugins.firebase.analytics.Constants.NAME).toArray(new String[0]), "app_id=?", new String[]{str}, null, null, null);
                if (cursor.moveToFirst()) {
                    do {
                        String string = cursor.getString(0);
                        if (string != null && (c02 = c0("events", str, string)) != null) {
                            d0("events_snapshot", c02);
                        }
                    } while (cursor.moveToNext());
                }
            } catch (SQLiteException e6) {
                X x6 = ((C1396q0) this.f2277S).f9713X;
                C1396q0.i(x6);
                x6.f9395X.c(X.K(str), "Error creating snapshot. appId", e6);
            }
            if (cursor != null) {
                cursor.close();
            }
        } finally {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0059, code lost:
    
        if (r8 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x005b, code lost:
    
        d0("events", r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00c1, code lost:
    
        if (r8 != null) goto L9;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void v0(java.lang.String r20) {
        /*
            Method dump skipped, instructions count: 226
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: g3.C1383m.v0(java.lang.String):void");
    }

    public final void w0(String str, String str2) {
        F2.C.e(str);
        F2.C.e(str2);
        C();
        D();
        try {
            t0().delete("user_attributes", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e6) {
            C1396q0 c1396q0 = (C1396q0) this.f2277S;
            X x6 = c1396q0.f9713X;
            C1396q0.i(x6);
            x6.f9395X.d("Error deleting user property. appId", X.K(str), c1396q0.f9717b0.c(str2), e6);
        }
    }

    public final boolean x0(R1 r12) {
        C();
        D();
        String str = r12.f9299a;
        String str2 = r12.f9301c;
        R1 y02 = y0(str, str2);
        C1396q0 c1396q0 = (C1396q0) this.f2277S;
        String str3 = r12.f9300b;
        if (y02 == null) {
            if (T1.C0(str2)) {
                if (Y("select count(1) from user_attributes where app_id=? and name not like '!_%' escape '!'", new String[]{str}) >= Math.max(Math.min(c1396q0.f9711V.L(str, G.f9101V), 100), 25)) {
                    return false;
                }
            } else if (!"_npa".equals(str2)) {
                long Y3 = Y("select count(1) from user_attributes where app_id=? and origin=? AND name like '!_%' escape '!'", new String[]{str, str3});
                c1396q0.getClass();
                if (Y3 >= 25) {
                    return false;
                }
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put(FirebaseAnalytics.Param.ORIGIN, str3);
        contentValues.put(io.flutter.plugins.firebase.analytics.Constants.NAME, str2);
        contentValues.put("set_timestamp", Long.valueOf(r12.f9302d));
        p0(contentValues, r12.f9303e);
        try {
            if (t0().insertWithOnConflict("user_attributes", null, contentValues, 5) != -1) {
                return true;
            }
            X x6 = c1396q0.f9713X;
            C1396q0.i(x6);
            x6.f9395X.b(X.K(str), "Failed to insert/update user property (got -1). appId");
            return true;
        } catch (SQLiteException e6) {
            X x7 = c1396q0.f9713X;
            C1396q0.i(x7);
            x7.f9395X.c(X.K(str), "Error storing user property. appId", e6);
            return true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0097  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final g3.R1 y0(java.lang.String r12, java.lang.String r13) {
        /*
            r11 = this;
            java.lang.Object r0 = r11.f2277S
            r1 = r0
            g3.q0 r1 = (g3.C1396q0) r1
            F2.C.e(r12)
            F2.C.e(r13)
            r11.C()
            r11.D()
            r2 = 0
            android.database.sqlite.SQLiteDatabase r3 = r11.t0()     // Catch: java.lang.Throwable -> L77 android.database.sqlite.SQLiteException -> L7a
            java.lang.String r4 = "user_attributes"
            java.lang.String r0 = "set_timestamp"
            java.lang.String r5 = "value"
            java.lang.String r6 = "origin"
            java.lang.String[] r5 = new java.lang.String[]{r0, r5, r6}     // Catch: java.lang.Throwable -> L77 android.database.sqlite.SQLiteException -> L7a
            java.lang.String r6 = "app_id=? and name=?"
            java.lang.String[] r7 = new java.lang.String[]{r12, r13}     // Catch: java.lang.Throwable -> L77 android.database.sqlite.SQLiteException -> L7a
            r10 = 0
            r8 = 0
            r9 = 0
            android.database.Cursor r3 = r3.query(r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L77 android.database.sqlite.SQLiteException -> L7a
            boolean r0 = r3.moveToFirst()     // Catch: java.lang.Throwable -> L67 android.database.sqlite.SQLiteException -> L71
            if (r0 != 0) goto L37
            goto L95
        L37:
            r0 = 0
            long r8 = r3.getLong(r0)     // Catch: java.lang.Throwable -> L67 android.database.sqlite.SQLiteException -> L71
            r0 = 1
            java.lang.Object r10 = r11.P(r3, r0)     // Catch: java.lang.Throwable -> L67 android.database.sqlite.SQLiteException -> L71
            if (r10 != 0) goto L44
            goto L95
        L44:
            r0 = 2
            java.lang.String r6 = r3.getString(r0)     // Catch: java.lang.Throwable -> L67 android.database.sqlite.SQLiteException -> L71
            g3.R1 r4 = new g3.R1     // Catch: java.lang.Throwable -> L67 android.database.sqlite.SQLiteException -> L71
            r5 = r12
            r7 = r13
            r4.<init>(r5, r6, r7, r8, r10)     // Catch: java.lang.Throwable -> L67 android.database.sqlite.SQLiteException -> L6a
            boolean r12 = r3.moveToNext()     // Catch: java.lang.Throwable -> L67 android.database.sqlite.SQLiteException -> L6a
            if (r12 == 0) goto L6d
            g3.X r12 = r1.f9713X     // Catch: java.lang.Throwable -> L67 android.database.sqlite.SQLiteException -> L6a
            g3.C1396q0.i(r12)     // Catch: java.lang.Throwable -> L67 android.database.sqlite.SQLiteException -> L6a
            g3.V r12 = r12.f9395X     // Catch: java.lang.Throwable -> L67 android.database.sqlite.SQLiteException -> L6a
            java.lang.String r13 = "Got multiple records for user property, expected one. appId"
            g3.W r0 = g3.X.K(r5)     // Catch: java.lang.Throwable -> L67 android.database.sqlite.SQLiteException -> L6a
            r12.b(r0, r13)     // Catch: java.lang.Throwable -> L67 android.database.sqlite.SQLiteException -> L6a
            goto L6d
        L67:
            r0 = move-exception
            r12 = r0
            goto L75
        L6a:
            r0 = move-exception
        L6b:
            r12 = r0
            goto L7f
        L6d:
            r3.close()
            return r4
        L71:
            r0 = move-exception
            r5 = r12
            r7 = r13
            goto L6b
        L75:
            r2 = r3
            goto L9b
        L77:
            r0 = move-exception
            r12 = r0
            goto L9b
        L7a:
            r0 = move-exception
            r5 = r12
            r7 = r13
            r12 = r0
            r3 = r2
        L7f:
            g3.X r13 = r1.f9713X     // Catch: java.lang.Throwable -> L67
            g3.C1396q0.i(r13)     // Catch: java.lang.Throwable -> L67
            g3.V r13 = r13.f9395X     // Catch: java.lang.Throwable -> L67
            java.lang.String r0 = "Error querying user property. appId"
            g3.W r4 = g3.X.K(r5)     // Catch: java.lang.Throwable -> L67
            g3.S r1 = r1.f9717b0     // Catch: java.lang.Throwable -> L67
            java.lang.String r1 = r1.c(r7)     // Catch: java.lang.Throwable -> L67
            r13.d(r0, r4, r1, r12)     // Catch: java.lang.Throwable -> L67
        L95:
            if (r3 == 0) goto L9a
            r3.close()
        L9a:
            return r2
        L9b:
            if (r2 == 0) goto La0
            r2.close()
        La0:
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: g3.C1383m.y0(java.lang.String, java.lang.String):g3.R1");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009e  */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List z0(java.lang.String r13) {
        /*
            r12 = this;
            java.lang.Object r0 = r12.f2277S
            r1 = r0
            g3.q0 r1 = (g3.C1396q0) r1
            F2.C.e(r13)
            r12.C()
            r12.D()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.lang.String r10 = "1000"
            r11 = 0
            android.database.sqlite.SQLiteDatabase r2 = r12.t0()     // Catch: java.lang.Throwable -> L70 android.database.sqlite.SQLiteException -> L87
            java.lang.String r3 = "user_attributes"
            java.lang.String r4 = "name"
            java.lang.String r5 = "origin"
            java.lang.String r6 = "set_timestamp"
            java.lang.String r7 = "value"
            java.lang.String[] r4 = new java.lang.String[]{r4, r5, r6, r7}     // Catch: java.lang.Throwable -> L70 android.database.sqlite.SQLiteException -> L87
            java.lang.String r5 = "app_id=?"
            java.lang.String[] r6 = new java.lang.String[]{r13}     // Catch: java.lang.Throwable -> L70 android.database.sqlite.SQLiteException -> L87
            java.lang.String r9 = "rowid"
            r1.getClass()     // Catch: java.lang.Throwable -> L70 android.database.sqlite.SQLiteException -> L87
            r7 = 0
            r8 = 0
            android.database.Cursor r11 = r2.query(r3, r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L70 android.database.sqlite.SQLiteException -> L87
            boolean r2 = r11.moveToFirst()     // Catch: android.database.sqlite.SQLiteException -> L4f java.lang.Throwable -> L70
            if (r2 == 0) goto L9c
        L3f:
            r2 = 0
            java.lang.String r6 = r11.getString(r2)     // Catch: android.database.sqlite.SQLiteException -> L4f java.lang.Throwable -> L70
            r2 = 1
            java.lang.String r2 = r11.getString(r2)     // Catch: android.database.sqlite.SQLiteException -> L4f java.lang.Throwable -> L70
            if (r2 != 0) goto L4d
            java.lang.String r2 = ""
        L4d:
            r5 = r2
            goto L52
        L4f:
            r0 = move-exception
            r4 = r13
            goto L8a
        L52:
            r2 = 2
            long r7 = r11.getLong(r2)     // Catch: android.database.sqlite.SQLiteException -> L4f java.lang.Throwable -> L70
            r2 = 3
            java.lang.Object r9 = r12.P(r11, r2)     // Catch: android.database.sqlite.SQLiteException -> L4f java.lang.Throwable -> L70
            if (r9 != 0) goto L73
            g3.X r2 = r1.f9713X     // Catch: android.database.sqlite.SQLiteException -> L4f java.lang.Throwable -> L70
            g3.C1396q0.i(r2)     // Catch: android.database.sqlite.SQLiteException -> L4f java.lang.Throwable -> L70
            g3.V r2 = r2.f9395X     // Catch: android.database.sqlite.SQLiteException -> L4f java.lang.Throwable -> L70
            java.lang.String r3 = "Read invalid user property value, ignoring it. appId"
            g3.W r4 = g3.X.K(r13)     // Catch: android.database.sqlite.SQLiteException -> L4f java.lang.Throwable -> L70
            r2.b(r4, r3)     // Catch: android.database.sqlite.SQLiteException -> L4f java.lang.Throwable -> L70
            r4 = r13
            goto L7c
        L70:
            r0 = move-exception
            r13 = r0
            goto La2
        L73:
            g3.R1 r3 = new g3.R1     // Catch: android.database.sqlite.SQLiteException -> L4f java.lang.Throwable -> L70
            r4 = r13
            r3.<init>(r4, r5, r6, r7, r9)     // Catch: java.lang.Throwable -> L70 android.database.sqlite.SQLiteException -> L85
            r0.add(r3)     // Catch: java.lang.Throwable -> L70 android.database.sqlite.SQLiteException -> L85
        L7c:
            boolean r13 = r11.moveToNext()     // Catch: java.lang.Throwable -> L70 android.database.sqlite.SQLiteException -> L85
            if (r13 != 0) goto L83
            goto L9c
        L83:
            r13 = r4
            goto L3f
        L85:
            r0 = move-exception
            goto L8a
        L87:
            r0 = move-exception
            r4 = r13
            r13 = r0
        L8a:
            g3.X r13 = r1.f9713X     // Catch: java.lang.Throwable -> L70
            g3.C1396q0.i(r13)     // Catch: java.lang.Throwable -> L70
            g3.V r13 = r13.f9395X     // Catch: java.lang.Throwable -> L70
            java.lang.String r1 = "Error querying user properties. appId"
            g3.W r2 = g3.X.K(r4)     // Catch: java.lang.Throwable -> L70
            r13.c(r2, r1, r0)     // Catch: java.lang.Throwable -> L70
            java.util.List r0 = java.util.Collections.EMPTY_LIST     // Catch: java.lang.Throwable -> L70
        L9c:
            if (r11 == 0) goto La1
            r11.close()
        La1:
            return r0
        La2:
            if (r11 == 0) goto La7
            r11.close()
        La7:
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: g3.C1383m.z0(java.lang.String):java.util.List");
    }
}
