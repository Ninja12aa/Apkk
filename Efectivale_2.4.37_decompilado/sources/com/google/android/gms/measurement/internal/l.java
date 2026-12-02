package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.zzeg;
import com.google.android.gms.internal.measurement.zzeh;
import com.google.android.gms.internal.measurement.zzej;
import com.google.android.gms.internal.measurement.zzek;
import com.google.android.gms.internal.measurement.zzel;
import com.google.android.gms.internal.measurement.zzer;
import com.google.android.gms.internal.measurement.zzes;
import com.google.android.gms.internal.measurement.zzfr;
import com.google.android.gms.internal.measurement.zzfs;
import com.google.android.gms.internal.measurement.zzfw;
import com.google.android.gms.internal.measurement.zzgb;
import com.google.android.gms.internal.measurement.zzgc;
import com.google.android.gms.internal.measurement.zzns;
import com.google.android.gms.internal.measurement.zzoz;
import com.onesignal.outcomes.OSOutcomeConstants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class l extends i9 {

    /* renamed from: f, reason: collision with root package name */
    private static final String[] f8392f = {"last_bundled_timestamp", "ALTER TABLE events ADD COLUMN last_bundled_timestamp INTEGER;", "last_bundled_day", "ALTER TABLE events ADD COLUMN last_bundled_day INTEGER;", "last_sampled_complex_event_id", "ALTER TABLE events ADD COLUMN last_sampled_complex_event_id INTEGER;", "last_sampling_rate", "ALTER TABLE events ADD COLUMN last_sampling_rate INTEGER;", "last_exempt_from_sampling", "ALTER TABLE events ADD COLUMN last_exempt_from_sampling INTEGER;", "current_session_count", "ALTER TABLE events ADD COLUMN current_session_count INTEGER;"};

    /* renamed from: g, reason: collision with root package name */
    private static final String[] f8393g = {"origin", "ALTER TABLE user_attributes ADD COLUMN origin TEXT;"};

    /* renamed from: h, reason: collision with root package name */
    private static final String[] f8394h = {"app_version", "ALTER TABLE apps ADD COLUMN app_version TEXT;", "app_store", "ALTER TABLE apps ADD COLUMN app_store TEXT;", "gmp_version", "ALTER TABLE apps ADD COLUMN gmp_version INTEGER;", "dev_cert_hash", "ALTER TABLE apps ADD COLUMN dev_cert_hash INTEGER;", "measurement_enabled", "ALTER TABLE apps ADD COLUMN measurement_enabled INTEGER;", "last_bundle_start_timestamp", "ALTER TABLE apps ADD COLUMN last_bundle_start_timestamp INTEGER;", "day", "ALTER TABLE apps ADD COLUMN day INTEGER;", "daily_public_events_count", "ALTER TABLE apps ADD COLUMN daily_public_events_count INTEGER;", "daily_events_count", "ALTER TABLE apps ADD COLUMN daily_events_count INTEGER;", "daily_conversions_count", "ALTER TABLE apps ADD COLUMN daily_conversions_count INTEGER;", "remote_config", "ALTER TABLE apps ADD COLUMN remote_config BLOB;", "config_fetched_time", "ALTER TABLE apps ADD COLUMN config_fetched_time INTEGER;", "failed_config_fetch_time", "ALTER TABLE apps ADD COLUMN failed_config_fetch_time INTEGER;", "app_version_int", "ALTER TABLE apps ADD COLUMN app_version_int INTEGER;", "firebase_instance_id", "ALTER TABLE apps ADD COLUMN firebase_instance_id TEXT;", "daily_error_events_count", "ALTER TABLE apps ADD COLUMN daily_error_events_count INTEGER;", "daily_realtime_events_count", "ALTER TABLE apps ADD COLUMN daily_realtime_events_count INTEGER;", "health_monitor_sample", "ALTER TABLE apps ADD COLUMN health_monitor_sample TEXT;", "android_id", "ALTER TABLE apps ADD COLUMN android_id INTEGER;", "adid_reporting_enabled", "ALTER TABLE apps ADD COLUMN adid_reporting_enabled INTEGER;", "ssaid_reporting_enabled", "ALTER TABLE apps ADD COLUMN ssaid_reporting_enabled INTEGER;", "admob_app_id", "ALTER TABLE apps ADD COLUMN admob_app_id TEXT;", "linked_admob_app_id", "ALTER TABLE apps ADD COLUMN linked_admob_app_id TEXT;", "dynamite_version", "ALTER TABLE apps ADD COLUMN dynamite_version INTEGER;", "safelisted_events", "ALTER TABLE apps ADD COLUMN safelisted_events TEXT;", "ga_app_id", "ALTER TABLE apps ADD COLUMN ga_app_id TEXT;", "config_last_modified_time", "ALTER TABLE apps ADD COLUMN config_last_modified_time TEXT;", "e_tag", "ALTER TABLE apps ADD COLUMN e_tag TEXT;", "session_stitching_token", "ALTER TABLE apps ADD COLUMN session_stitching_token TEXT;"};

    /* renamed from: i, reason: collision with root package name */
    private static final String[] f8395i = {"realtime", "ALTER TABLE raw_events ADD COLUMN realtime INTEGER;"};

    /* renamed from: j, reason: collision with root package name */
    private static final String[] f8396j = {"has_realtime", "ALTER TABLE queue ADD COLUMN has_realtime INTEGER;", "retry_count", "ALTER TABLE queue ADD COLUMN retry_count INTEGER;"};

    /* renamed from: k, reason: collision with root package name */
    private static final String[] f8397k = {"session_scoped", "ALTER TABLE event_filters ADD COLUMN session_scoped BOOLEAN;"};

    /* renamed from: l, reason: collision with root package name */
    private static final String[] f8398l = {"session_scoped", "ALTER TABLE property_filters ADD COLUMN session_scoped BOOLEAN;"};

    /* renamed from: m, reason: collision with root package name */
    private static final String[] f8399m = {"previous_install_count", "ALTER TABLE app2 ADD COLUMN previous_install_count INTEGER;"};

    /* renamed from: d, reason: collision with root package name */
    private final k f8400d;

    /* renamed from: e, reason: collision with root package name */
    private final e9 f8401e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public l(u9 u9Var) {
        super(u9Var);
        this.f8401e = new e9(this.f8546a.c());
        this.f8546a.z();
        this.f8400d = new k(this, this.f8546a.f(), "google_app_measurement.db");
    }

    static final void H(ContentValues contentValues, String str, Object obj) {
        t1.e.g("value");
        t1.e.m(obj);
        if (obj instanceof String) {
            contentValues.put("value", (String) obj);
        } else if (obj instanceof Long) {
            contentValues.put("value", (Long) obj);
        } else {
            if (obj instanceof Double) {
                contentValues.put("value", (Double) obj);
                return;
            }
            throw new IllegalArgumentException("Invalid value type");
        }
    }

    private final long I(String str, String[] strArr) {
        Cursor cursor = null;
        try {
            try {
                Cursor rawQuery = P().rawQuery(str, strArr);
                if (rawQuery.moveToFirst()) {
                    long j6 = rawQuery.getLong(0);
                    rawQuery.close();
                    return j6;
                }
                throw new SQLiteException("Database returned empty set");
            } catch (SQLiteException e6) {
                this.f8546a.b().r().c("Database error", str, e6);
                throw e6;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    private final long K(String str, String[] strArr, long j6) {
        Cursor cursor = null;
        try {
            try {
                cursor = P().rawQuery(str, strArr);
                if (cursor.moveToFirst()) {
                    long j7 = cursor.getLong(0);
                    cursor.close();
                    return j7;
                }
                cursor.close();
                return j6;
            } catch (SQLiteException e6) {
                this.f8546a.b().r().c("Database error", str, e6);
                throw e6;
            }
        } catch (Throwable th) {
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v41, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v2, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v34, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v37, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v38 */
    /* JADX WARN: Type inference failed for: r5v39 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v9 */
    public final void G(String str, long j6, long j7, r9 r9Var) {
        ?? r52;
        String[] strArr;
        String string;
        String str2;
        String[] strArr2;
        String[] strArr3;
        t1.e.m(r9Var);
        h();
        i();
        Cursor cursor = null;
        r3 = null;
        r3 = null;
        String str3 = null;
        try {
            try {
                SQLiteDatabase P = P();
                r52 = "";
                try {
                    if (TextUtils.isEmpty(null)) {
                        if (j7 != -1) {
                            strArr3 = new String[]{String.valueOf(j7), String.valueOf(j6)};
                        } else {
                            strArr3 = new String[]{String.valueOf(j6)};
                        }
                        if (j7 != -1) {
                            r52 = "rowid <= ? and ";
                        }
                        Cursor rawQuery = P.rawQuery("select app_id, metadata_fingerprint from raw_events where " + r52 + "app_id in (select app_id from apps where config_fetched_time >= ?) order by rowid limit 1;", strArr3);
                        if (!rawQuery.moveToFirst()) {
                            rawQuery.close();
                            return;
                        }
                        str3 = rawQuery.getString(0);
                        string = rawQuery.getString(1);
                        rawQuery.close();
                        r52 = rawQuery;
                    } else {
                        if (j7 != -1) {
                            strArr = new String[]{null, String.valueOf(j7)};
                        } else {
                            strArr = new String[]{null};
                        }
                        if (j7 != -1) {
                            r52 = " and rowid <= ?";
                        }
                        Cursor rawQuery2 = P.rawQuery("select metadata_fingerprint from raw_events where app_id = ?" + r52 + " order by rowid limit 1;", strArr);
                        if (!rawQuery2.moveToFirst()) {
                            rawQuery2.close();
                            return;
                        } else {
                            string = rawQuery2.getString(0);
                            rawQuery2.close();
                            r52 = rawQuery2;
                        }
                    }
                    Cursor cursor2 = r52;
                    try {
                        Cursor query = P.query("raw_events_metadata", new String[]{"metadata"}, "app_id = ? and metadata_fingerprint = ?", new String[]{str3, string}, null, null, "rowid", "2");
                        try {
                            if (!query.moveToFirst()) {
                                this.f8546a.b().r().b("Raw event metadata record is missing. appId", m3.z(str3));
                                query.close();
                                return;
                            }
                            try {
                                zzgc zzgcVar = (zzgc) ((zzgb) x9.C(zzgc.zzt(), query.getBlob(0))).zzaE();
                                if (query.moveToNext()) {
                                    this.f8546a.b().w().b("Get multiple raw event metadata records, expected one. appId", m3.z(str3));
                                }
                                query.close();
                                t1.e.m(zzgcVar);
                                r9Var.f8614a = zzgcVar;
                                if (j7 != -1) {
                                    str2 = "app_id = ? and metadata_fingerprint = ? and rowid <= ?";
                                    strArr2 = new String[]{str3, string, String.valueOf(j7)};
                                } else {
                                    str2 = "app_id = ? and metadata_fingerprint = ?";
                                    strArr2 = new String[]{str3, string};
                                }
                                Cursor query2 = P.query("raw_events", new String[]{"rowid", "name", "timestamp", "data"}, str2, strArr2, null, null, "rowid", null);
                                try {
                                    if (!query2.moveToFirst()) {
                                        this.f8546a.b().w().b("Raw event data disappeared while in transaction. appId", m3.z(str3));
                                        query2.close();
                                        return;
                                    }
                                    do {
                                        long j8 = query2.getLong(0);
                                        try {
                                            zzfr zzfrVar = (zzfr) x9.C(zzfs.zze(), query2.getBlob(3));
                                            zzfrVar.zzi(query2.getString(1));
                                            zzfrVar.zzm(query2.getLong(2));
                                            if (!r9Var.a(j8, (zzfs) zzfrVar.zzaE())) {
                                                query2.close();
                                                return;
                                            }
                                        } catch (IOException e6) {
                                            this.f8546a.b().r().c("Data loss. Failed to merge raw event. appId", m3.z(str3), e6);
                                        }
                                    } while (query2.moveToNext());
                                    query2.close();
                                } catch (SQLiteException e7) {
                                    e = e7;
                                    r52 = query2;
                                    this.f8546a.b().r().c("Data loss. Error selecting raw event. appId", m3.z(str3), e);
                                    if (r52 != 0) {
                                        r52.close();
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    cursor = query2;
                                    if (cursor != null) {
                                        cursor.close();
                                    }
                                    throw th;
                                }
                            } catch (IOException e8) {
                                this.f8546a.b().r().c("Data loss. Failed to merge raw event metadata. appId", m3.z(str3), e8);
                                query.close();
                            }
                        } catch (SQLiteException e9) {
                            e = e9;
                            r52 = query;
                        } catch (Throwable th2) {
                            th = th2;
                            cursor = query;
                        }
                    } catch (SQLiteException e10) {
                        e = e10;
                        r52 = cursor2;
                    } catch (Throwable th3) {
                        th = th3;
                        cursor = cursor2;
                    }
                } catch (SQLiteException e11) {
                    e = e11;
                }
            } catch (Throwable th4) {
                th = th4;
                cursor = r52;
            }
        } catch (SQLiteException e12) {
            e = e12;
            r52 = 0;
        } catch (Throwable th5) {
            th = th5;
        }
    }

    public final int J(String str, String str2) {
        t1.e.g(str);
        t1.e.g(str2);
        h();
        i();
        try {
            return P().delete("conditional_properties", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e6) {
            this.f8546a.b().r().d("Error deleting conditional property", m3.z(str), this.f8546a.D().f(str2), e6);
            return 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final long L(String str, String str2) {
        SQLiteException e6;
        long j6;
        t1.e.g(str);
        t1.e.g("first_open_count");
        h();
        i();
        SQLiteDatabase P = P();
        P.beginTransaction();
        try {
            try {
                j6 = K("select first_open_count from app2 where app_id=?", new String[]{str}, -1L);
                if (j6 == -1) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put(OSOutcomeConstants.APP_ID, str);
                    contentValues.put("first_open_count", (Integer) 0);
                    contentValues.put("previous_install_count", (Integer) 0);
                    if (P.insertWithOnConflict("app2", null, contentValues, 5) == -1) {
                        this.f8546a.b().r().c("Failed to insert column (got -1). appId", m3.z(str), "first_open_count");
                        return -1L;
                    }
                    j6 = 0;
                }
            } catch (SQLiteException e7) {
                e6 = e7;
                j6 = 0;
            }
            try {
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put(OSOutcomeConstants.APP_ID, str);
                contentValues2.put("first_open_count", Long.valueOf(1 + j6));
                if (P.update("app2", contentValues2, "app_id = ?", new String[]{str}) == 0) {
                    this.f8546a.b().r().c("Failed to update column (got 0). appId", m3.z(str), "first_open_count");
                    return -1L;
                }
                P.setTransactionSuccessful();
                return j6;
            } catch (SQLiteException e8) {
                e6 = e8;
                this.f8546a.b().r().d("Error inserting column. appId", m3.z(str), "first_open_count", e6);
                return j6;
            }
        } finally {
            P.endTransaction();
        }
    }

    public final long M() {
        return K("select max(bundle_end_timestamp) from queue", null, 0L);
    }

    public final long N() {
        return K("select max(timestamp) from raw_events", null, 0L);
    }

    public final long O(String str) {
        t1.e.g(str);
        return K("select count(1) from events where app_id=? and name not like '!_%' escape '!'", new String[]{str}, 0L);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final SQLiteDatabase P() {
        h();
        try {
            return this.f8400d.getWritableDatabase();
        } catch (SQLiteException e6) {
            this.f8546a.b().w().b("Error opening database", e6);
            throw e6;
        }
    }

    /* JADX WARN: Not initialized variable reg: 1, insn: 0x00bf: MOVE (r0 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]) (LINE:192), block:B:58:0x00bf */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00dc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Bundle Q(String str) {
        Cursor cursor;
        Cursor cursor2;
        h();
        i();
        Cursor cursor3 = null;
        try {
            try {
                cursor = P().rawQuery("select parameters from default_event_params where app_id=?", new String[]{str});
                try {
                    if (!cursor.moveToFirst()) {
                        this.f8546a.b().v().a("Default event parameters not found");
                        cursor.close();
                        return null;
                    }
                    try {
                        zzfs zzfsVar = (zzfs) ((zzfr) x9.C(zzfs.zze(), cursor.getBlob(0))).zzaE();
                        this.f8317b.g0();
                        List<zzfw> zzi = zzfsVar.zzi();
                        Bundle bundle = new Bundle();
                        for (zzfw zzfwVar : zzi) {
                            String zzg = zzfwVar.zzg();
                            if (zzfwVar.zzu()) {
                                bundle.putDouble(zzg, zzfwVar.zza());
                            } else if (zzfwVar.zzv()) {
                                bundle.putFloat(zzg, zzfwVar.zzb());
                            } else if (zzfwVar.zzy()) {
                                bundle.putString(zzg, zzfwVar.zzh());
                            } else if (zzfwVar.zzw()) {
                                bundle.putLong(zzg, zzfwVar.zzd());
                            }
                        }
                        cursor.close();
                        return bundle;
                    } catch (IOException e6) {
                        this.f8546a.b().r().c("Failed to retrieve default event parameters. appId", m3.z(str), e6);
                        cursor.close();
                        return null;
                    }
                } catch (SQLiteException e7) {
                    e = e7;
                    this.f8546a.b().r().b("Error selecting default event parameters", e);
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
        } catch (SQLiteException e8) {
            e = e8;
            cursor = null;
        } catch (Throwable th2) {
            th = th2;
            if (cursor3 != null) {
            }
            throw th;
        }
    }

    public final v5 R(String str) {
        String str2;
        Cursor cursor;
        boolean z6;
        long j6;
        long j7;
        t1.e.g(str);
        h();
        i();
        Cursor cursor2 = null;
        try {
            cursor = P().query("apps", new String[]{"app_instance_id", "gmp_app_id", "resettable_device_id_hash", "last_bundle_index", "last_bundle_start_timestamp", "last_bundle_end_timestamp", "app_version", "app_store", "gmp_version", "dev_cert_hash", "measurement_enabled", "day", "daily_public_events_count", "daily_events_count", "daily_conversions_count", "config_fetched_time", "failed_config_fetch_time", "app_version_int", "firebase_instance_id", "daily_error_events_count", "daily_realtime_events_count", "health_monitor_sample", "android_id", "adid_reporting_enabled", "admob_app_id", "dynamite_version", "safelisted_events", "ga_app_id", "session_stitching_token"}, "app_id=?", new String[]{str}, null, null, null);
            try {
                try {
                    if (!cursor.moveToFirst()) {
                        cursor.close();
                        return null;
                    }
                    str2 = str;
                    try {
                        v5 v5Var = new v5(this.f8317b.c0(), str2);
                        boolean z7 = false;
                        v5Var.h(cursor.getString(0));
                        v5Var.w(cursor.getString(1));
                        v5Var.F(cursor.getString(2));
                        v5Var.B(cursor.getLong(3));
                        v5Var.C(cursor.getLong(4));
                        v5Var.z(cursor.getLong(5));
                        v5Var.j(cursor.getString(6));
                        v5Var.i(cursor.getString(7));
                        v5Var.x(cursor.getLong(8));
                        v5Var.s(cursor.getLong(9));
                        if (cursor.isNull(10) || cursor.getInt(10) != 0) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        v5Var.D(z6);
                        v5Var.r(cursor.getLong(11));
                        v5Var.p(cursor.getLong(12));
                        v5Var.o(cursor.getLong(13));
                        v5Var.m(cursor.getLong(14));
                        v5Var.l(cursor.getLong(15));
                        v5Var.u(cursor.getLong(16));
                        if (cursor.isNull(17)) {
                            j6 = -2147483648L;
                        } else {
                            j6 = cursor.getInt(17);
                        }
                        v5Var.k(j6);
                        v5Var.v(cursor.getString(18));
                        v5Var.n(cursor.getLong(19));
                        v5Var.q(cursor.getLong(20));
                        v5Var.y(cursor.getString(21));
                        if (cursor.isNull(23) || cursor.getInt(23) != 0) {
                            z7 = true;
                        }
                        v5Var.g(z7);
                        v5Var.f(cursor.getString(24));
                        if (cursor.isNull(25)) {
                            j7 = 0;
                        } else {
                            j7 = cursor.getLong(25);
                        }
                        v5Var.t(j7);
                        if (!cursor.isNull(26)) {
                            v5Var.G(Arrays.asList(cursor.getString(26).split(",", -1)));
                        }
                        zzoz.zzc();
                        if (this.f8546a.z().B(null, b3.f8101t0)) {
                            v5Var.H(cursor.getString(28));
                        }
                        v5Var.d();
                        if (cursor.moveToNext()) {
                            this.f8546a.b().r().b("Got multiple records for app, expected one. appId", m3.z(str2));
                        }
                        cursor.close();
                        return v5Var;
                    } catch (SQLiteException e6) {
                        e = e6;
                        this.f8546a.b().r().c("Error querying app. appId", m3.z(str2), e);
                        if (cursor != null) {
                            cursor.close();
                        }
                        return null;
                    }
                } catch (SQLiteException e7) {
                    e = e7;
                    str2 = str;
                }
            } catch (Throwable th) {
                th = th;
                cursor2 = cursor;
                if (cursor2 != null) {
                    cursor2.close();
                }
                throw th;
            }
        } catch (SQLiteException e8) {
            e = e8;
            str2 = str;
            cursor = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x012a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final zzac S(String str, String str2) {
        String str3;
        Cursor cursor;
        boolean z6;
        t1.e.g(str);
        t1.e.g(str2);
        h();
        i();
        Cursor cursor2 = null;
        try {
            cursor = P().query("conditional_properties", new String[]{"origin", "value", "active", "trigger_event_name", "trigger_timeout", "timed_out_event", "creation_timestamp", "triggered_event", "triggered_timestamp", "time_to_live", "expired_event"}, "app_id=? and name=?", new String[]{str, str2}, null, null, null);
            try {
                try {
                    if (!cursor.moveToFirst()) {
                        cursor.close();
                        return null;
                    }
                    String string = cursor.getString(0);
                    if (string == null) {
                        string = "";
                    }
                    String str4 = string;
                    Object Y = Y(cursor, 1);
                    if (cursor.getInt(2) != 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    String string2 = cursor.getString(3);
                    long j6 = cursor.getLong(4);
                    x9 g02 = this.f8317b.g0();
                    byte[] blob = cursor.getBlob(5);
                    Parcelable.Creator<zzaw> creator = zzaw.CREATOR;
                    zzaw zzawVar = (zzaw) g02.z(blob, creator);
                    long j7 = cursor.getLong(6);
                    zzaw zzawVar2 = (zzaw) this.f8317b.g0().z(cursor.getBlob(7), creator);
                    long j8 = cursor.getLong(8);
                    long j9 = cursor.getLong(9);
                    zzaw zzawVar3 = (zzaw) this.f8317b.g0().z(cursor.getBlob(10), creator);
                    str3 = str2;
                    try {
                        zzac zzacVar = new zzac(str, str4, new zzlc(str3, j8, Y, str4), j7, z6, string2, zzawVar, j6, zzawVar2, j9, zzawVar3);
                        if (cursor.moveToNext()) {
                            this.f8546a.b().r().c("Got multiple records for conditional property, expected one", m3.z(str), this.f8546a.D().f(str3));
                        }
                        cursor.close();
                        return zzacVar;
                    } catch (SQLiteException e6) {
                        e = e6;
                        this.f8546a.b().r().d("Error querying conditional property", m3.z(str), this.f8546a.D().f(str3), e);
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
            } catch (SQLiteException e7) {
                e = e7;
                str3 = str2;
            }
        } catch (SQLiteException e8) {
            e = e8;
            str3 = str2;
            cursor = null;
        } catch (Throwable th2) {
            th = th2;
            if (cursor2 != null) {
            }
            throw th;
        }
    }

    public final j T(long j6, String str, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10) {
        return U(j6, str, 1L, false, false, z8, false, z10);
    }

    public final j U(long j6, String str, long j7, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10) {
        t1.e.g(str);
        h();
        i();
        String[] strArr = {str};
        j jVar = new j();
        Cursor cursor = null;
        try {
            try {
                SQLiteDatabase P = P();
                Cursor query = P.query("apps", new String[]{"day", "daily_events_count", "daily_public_events_count", "daily_conversions_count", "daily_error_events_count", "daily_realtime_events_count"}, "app_id=?", new String[]{str}, null, null, null);
                if (!query.moveToFirst()) {
                    this.f8546a.b().w().b("Not updating daily counts, app is not known. appId", m3.z(str));
                    query.close();
                    return jVar;
                }
                if (query.getLong(0) == j6) {
                    jVar.f8341b = query.getLong(1);
                    jVar.f8340a = query.getLong(2);
                    jVar.f8342c = query.getLong(3);
                    jVar.f8343d = query.getLong(4);
                    jVar.f8344e = query.getLong(5);
                }
                if (z6) {
                    jVar.f8341b += j7;
                }
                if (z7) {
                    jVar.f8340a += j7;
                }
                if (z8) {
                    jVar.f8342c += j7;
                }
                if (z9) {
                    jVar.f8343d += j7;
                }
                if (z10) {
                    jVar.f8344e += j7;
                }
                ContentValues contentValues = new ContentValues();
                contentValues.put("day", Long.valueOf(j6));
                contentValues.put("daily_public_events_count", Long.valueOf(jVar.f8340a));
                contentValues.put("daily_events_count", Long.valueOf(jVar.f8341b));
                contentValues.put("daily_conversions_count", Long.valueOf(jVar.f8342c));
                contentValues.put("daily_error_events_count", Long.valueOf(jVar.f8343d));
                contentValues.put("daily_realtime_events_count", Long.valueOf(jVar.f8344e));
                P.update("apps", contentValues, "app_id=?", strArr);
                query.close();
                return jVar;
            } catch (SQLiteException e6) {
                this.f8546a.b().r().c("Error updating daily counts. appId", m3.z(str), e6);
                if (0 != 0) {
                    cursor.close();
                }
                return jVar;
            }
        } finally {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0133  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final r V(String str, String str2) {
        Cursor cursor;
        long j6;
        Long valueOf;
        Long valueOf2;
        Long valueOf3;
        Boolean bool;
        t1.e.g(str);
        t1.e.g(str2);
        h();
        i();
        SQLiteCursor sQLiteCursor = 0;
        try {
            try {
                boolean z6 = false;
                cursor = P().query("events", (String[]) new ArrayList(Arrays.asList("lifetime_count", "current_bundle_count", "last_fire_timestamp", "last_bundled_timestamp", "last_bundled_day", "last_sampled_complex_event_id", "last_sampling_rate", "last_exempt_from_sampling", "current_session_count")).toArray(new String[0]), "app_id=? and name=?", new String[]{str, str2}, null, null, null);
                try {
                    if (!cursor.moveToFirst()) {
                        cursor.close();
                        return null;
                    }
                    long j7 = cursor.getLong(0);
                    long j8 = cursor.getLong(1);
                    long j9 = cursor.getLong(2);
                    long j10 = 0;
                    if (cursor.isNull(3)) {
                        j6 = 0;
                    } else {
                        j6 = cursor.getLong(3);
                    }
                    if (cursor.isNull(4)) {
                        valueOf = null;
                    } else {
                        valueOf = Long.valueOf(cursor.getLong(4));
                    }
                    if (cursor.isNull(5)) {
                        valueOf2 = null;
                    } else {
                        valueOf2 = Long.valueOf(cursor.getLong(5));
                    }
                    if (cursor.isNull(6)) {
                        valueOf3 = null;
                    } else {
                        valueOf3 = Long.valueOf(cursor.getLong(6));
                    }
                    if (!cursor.isNull(7)) {
                        if (cursor.getLong(7) == 1) {
                            z6 = true;
                        }
                        bool = Boolean.valueOf(z6);
                    } else {
                        bool = null;
                    }
                    if (!cursor.isNull(8)) {
                        j10 = cursor.getLong(8);
                    }
                    r rVar = new r(str, str2, j7, j8, j10, j9, j6, valueOf, valueOf2, valueOf3, bool);
                    if (cursor.moveToNext()) {
                        this.f8546a.b().r().b("Got multiple records for event aggregates, expected one. appId", m3.z(str));
                    }
                    cursor.close();
                    return rVar;
                } catch (SQLiteException e6) {
                    e = e6;
                    this.f8546a.b().r().d("Error querying events. appId", m3.z(str), this.f8546a.D().d(str2), e);
                    if (cursor != null) {
                        cursor.close();
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                sQLiteCursor = "current_bundle_count";
                if (sQLiteCursor != 0) {
                    sQLiteCursor.close();
                }
                throw th;
            }
        } catch (SQLiteException e7) {
            e = e7;
            cursor = null;
        } catch (Throwable th2) {
            th = th2;
            if (sQLiteCursor != 0) {
            }
            throw th;
        }
    }

    public final z9 X(String str, String str2) {
        Throwable th;
        String str3;
        String str4;
        SQLiteException sQLiteException;
        Cursor cursor;
        t1.e.g(str);
        t1.e.g(str2);
        h();
        i();
        Cursor cursor2 = null;
        try {
            cursor = P().query("user_attributes", new String[]{"set_timestamp", "value", "origin"}, "app_id=? and name=?", new String[]{str, str2}, null, null, null);
            try {
                try {
                    if (!cursor.moveToFirst()) {
                        cursor.close();
                        return null;
                    }
                    long j6 = cursor.getLong(0);
                    Object Y = Y(cursor, 1);
                    if (Y == null) {
                        cursor.close();
                        return null;
                    }
                    str3 = str;
                    str4 = str2;
                    try {
                        z9 z9Var = new z9(str3, cursor.getString(2), str4, j6, Y);
                        if (cursor.moveToNext()) {
                            this.f8546a.b().r().b("Got multiple records for user property, expected one. appId", m3.z(str3));
                        }
                        cursor.close();
                        return z9Var;
                    } catch (SQLiteException e6) {
                        e = e6;
                        sQLiteException = e;
                        this.f8546a.b().r().d("Error querying user property. appId", m3.z(str3), this.f8546a.D().f(str4), sQLiteException);
                        if (cursor != null) {
                            cursor.close();
                        }
                        return null;
                    }
                } catch (SQLiteException e7) {
                    e = e7;
                    str3 = str;
                    str4 = str2;
                }
            } catch (Throwable th2) {
                th = th2;
                cursor2 = cursor;
                if (cursor2 != null) {
                    cursor2.close();
                    throw th;
                }
                throw th;
            }
        } catch (SQLiteException e8) {
            str3 = str;
            str4 = str2;
            sQLiteException = e8;
            cursor = null;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    final Object Y(Cursor cursor, int i6) {
        int type = cursor.getType(i6);
        if (type != 0) {
            if (type != 1) {
                if (type != 2) {
                    if (type != 3) {
                        if (type != 4) {
                            this.f8546a.b().r().b("Loaded invalid unknown value type, ignoring it", Integer.valueOf(type));
                            return null;
                        }
                        this.f8546a.b().r().a("Loaded invalid blob type value, ignoring it");
                        return null;
                    }
                    return cursor.getString(i6);
                }
                return Double.valueOf(cursor.getDouble(i6));
            }
            return Long.valueOf(cursor.getLong(i6));
        }
        this.f8546a.b().r().a("Loaded invalid null value from database");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0042  */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String Z() {
        SQLiteException e6;
        Cursor cursor;
        SQLiteDatabase P = P();
        ?? r12 = 0;
        try {
            try {
                cursor = P.rawQuery("select app_id from queue order by has_realtime desc, rowid asc limit 1;", null);
                try {
                    if (cursor.moveToFirst()) {
                        String string = cursor.getString(0);
                        cursor.close();
                        return string;
                    }
                    cursor.close();
                    return null;
                } catch (SQLiteException e7) {
                    e6 = e7;
                    this.f8546a.b().r().b("Database error getting next bundle app id", e6);
                    if (cursor != null) {
                        cursor.close();
                    }
                    return null;
                }
            } catch (Throwable th) {
                r12 = P;
                th = th;
                if (r12 != 0) {
                    r12.close();
                }
                throw th;
            }
        } catch (SQLiteException e8) {
            e6 = e8;
            cursor = null;
        } catch (Throwable th2) {
            th = th2;
            if (r12 != 0) {
            }
            throw th;
        }
    }

    public final List a0(String str, String str2, String str3) {
        t1.e.g(str);
        h();
        i();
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
        return b0(sb.toString(), (String[]) arrayList.toArray(new String[arrayList.size()]));
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0058, code lost:
    
        r2 = r27.f8546a.b().r();
        r27.f8546a.z();
        r2.b("Read more than the max allowed conditional properties, ignoring extra", 1000);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List b0(String str, String[] strArr) {
        boolean z6;
        h();
        i();
        ArrayList arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            try {
                SQLiteDatabase P = P();
                String[] strArr2 = {OSOutcomeConstants.APP_ID, "origin", "name", "value", "active", "trigger_event_name", "trigger_timeout", "timed_out_event", "creation_timestamp", "triggered_event", "triggered_timestamp", "time_to_live", "expired_event"};
                this.f8546a.z();
                cursor = P.query("conditional_properties", strArr2, str, strArr, null, null, "rowid", "1001");
                if (!cursor.moveToFirst()) {
                    cursor.close();
                    return arrayList;
                }
                while (true) {
                    int size = arrayList.size();
                    this.f8546a.z();
                    if (size >= 1000) {
                        break;
                    }
                    String string = cursor.getString(0);
                    String string2 = cursor.getString(1);
                    String string3 = cursor.getString(2);
                    Object Y = Y(cursor, 3);
                    if (cursor.getInt(4) != 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    String string4 = cursor.getString(5);
                    long j6 = cursor.getLong(6);
                    x9 g02 = this.f8317b.g0();
                    byte[] blob = cursor.getBlob(7);
                    Parcelable.Creator<zzaw> creator = zzaw.CREATOR;
                    zzaw zzawVar = (zzaw) g02.z(blob, creator);
                    arrayList.add(new zzac(string, string2, new zzlc(string3, cursor.getLong(10), Y, string2), cursor.getLong(8), z6, string4, zzawVar, j6, (zzaw) this.f8317b.g0().z(cursor.getBlob(9), creator), cursor.getLong(11), (zzaw) this.f8317b.g0().z(cursor.getBlob(12), creator)));
                    if (!cursor.moveToNext()) {
                        break;
                    }
                }
                cursor.close();
                return arrayList;
            } catch (SQLiteException e6) {
                this.f8546a.b().r().b("Error querying conditional user property value", e6);
                List list = Collections.EMPTY_LIST;
                if (cursor != null) {
                    cursor.close();
                }
                return list;
            }
        } catch (Throwable th) {
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
    }

    public final List c0(String str) {
        String str2;
        t1.e.g(str);
        h();
        i();
        ArrayList arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            try {
                this.f8546a.z();
                cursor = P().query("user_attributes", new String[]{"name", "origin", "set_timestamp", "value"}, "app_id=?", new String[]{str}, null, null, "rowid", "1000");
                try {
                    if (!cursor.moveToFirst()) {
                        cursor.close();
                        return arrayList;
                    }
                    while (true) {
                        String string = cursor.getString(0);
                        String string2 = cursor.getString(1);
                        if (string2 == null) {
                            string2 = "";
                        }
                        String str3 = string2;
                        long j6 = cursor.getLong(2);
                        Object Y = Y(cursor, 3);
                        if (Y == null) {
                            this.f8546a.b().r().b("Read invalid user property value, ignoring it. appId", m3.z(str));
                            str2 = str;
                        } else {
                            str2 = str;
                            try {
                                arrayList.add(new z9(str2, str3, string, j6, Y));
                            } catch (SQLiteException e6) {
                                e = e6;
                                this.f8546a.b().r().c("Error querying user properties. appId", m3.z(str2), e);
                                List list = Collections.EMPTY_LIST;
                                if (cursor != null) {
                                    cursor.close();
                                }
                                return list;
                            }
                        }
                        if (!cursor.moveToNext()) {
                            cursor.close();
                            return arrayList;
                        }
                        str = str2;
                    }
                } catch (SQLiteException e7) {
                    e = e7;
                    str2 = str;
                }
            } finally {
            }
        } catch (SQLiteException e8) {
            e = e8;
            str2 = str;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x00a6, code lost:
    
        r0 = r17.f8546a.b().r();
        r17.f8546a.z();
        r0.b("Read more than the max allowed user properties, ignoring excess", 1000);
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0121  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List d0(String str, String str2, String str3) {
        String str4;
        t1.e.g(str);
        h();
        i();
        ArrayList arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            try {
                ArrayList arrayList2 = new ArrayList(3);
                String str5 = str;
                arrayList2.add(str5);
                StringBuilder sb = new StringBuilder("app_id=?");
                if (!TextUtils.isEmpty(str2)) {
                    str4 = str2;
                    try {
                        arrayList2.add(str4);
                        sb.append(" and origin=?");
                    } catch (SQLiteException e6) {
                        e = e6;
                        this.f8546a.b().r().d("(2)Error querying user properties", m3.z(str), str4, e);
                        List list = Collections.EMPTY_LIST;
                        if (cursor != null) {
                        }
                        return list;
                    }
                } else {
                    str4 = str2;
                }
                if (!TextUtils.isEmpty(str3)) {
                    arrayList2.add(str3 + "*");
                    sb.append(" and name glob ?");
                }
                String[] strArr = (String[]) arrayList2.toArray(new String[arrayList2.size()]);
                String sb2 = sb.toString();
                this.f8546a.z();
                cursor = P().query("user_attributes", new String[]{"name", "set_timestamp", "value", "origin"}, sb2, strArr, null, null, "rowid", "1001");
                if (!cursor.moveToFirst()) {
                    cursor.close();
                    return arrayList;
                }
                while (true) {
                    int size = arrayList.size();
                    this.f8546a.z();
                    if (size < 1000) {
                        String string = cursor.getString(0);
                        long j6 = cursor.getLong(1);
                        Object Y = Y(cursor, 2);
                        String string2 = cursor.getString(3);
                        if (Y == null) {
                            try {
                                this.f8546a.b().r().d("(2)Read invalid user property value, ignoring it", m3.z(str5), string2, str3);
                            } catch (SQLiteException e7) {
                                e = e7;
                                str4 = string2;
                                this.f8546a.b().r().d("(2)Error querying user properties", m3.z(str), str4, e);
                                List list2 = Collections.EMPTY_LIST;
                                if (cursor != null) {
                                    cursor.close();
                                }
                                return list2;
                            }
                        } else {
                            arrayList.add(new z9(str5, string2, string, j6, Y));
                        }
                        if (!cursor.moveToNext()) {
                            break;
                        }
                        str5 = str;
                        str4 = string2;
                    } else {
                        break;
                    }
                }
                cursor.close();
                return arrayList;
            } catch (SQLiteException e8) {
                e = e8;
                str4 = str2;
            }
        } catch (Throwable th) {
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
    }

    public final void e0() {
        i();
        P().beginTransaction();
    }

    public final void f0() {
        i();
        P().endTransaction();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void g0(List list) {
        h();
        i();
        t1.e.m(list);
        t1.e.o(list.size());
        if (!u()) {
            return;
        }
        String str = "(" + TextUtils.join(",", list) + ")";
        if (I("SELECT COUNT(1) FROM queue WHERE rowid IN " + str + " AND retry_count =  2147483647 LIMIT 1", null) > 0) {
            this.f8546a.b().w().a("The number of upload retries exceeds the limit. Will remain unchanged.");
        }
        try {
            P().execSQL("UPDATE queue SET retry_count = IFNULL(retry_count, 0) + 1 WHERE rowid IN " + str + " AND (retry_count IS NULL OR retry_count < 2147483647)");
        } catch (SQLiteException e6) {
            this.f8546a.b().r().b("Error incrementing retry count. error", e6);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void h0() {
        h();
        i();
        if (u()) {
            long a7 = this.f8317b.e0().f8554e.a();
            long b7 = this.f8546a.c().b();
            long abs = Math.abs(b7 - a7);
            this.f8546a.z();
            if (abs > ((Long) b3.f8112z.a(null)).longValue()) {
                this.f8317b.e0().f8554e.b(b7);
                h();
                i();
                if (u()) {
                    SQLiteDatabase P = P();
                    String valueOf = String.valueOf(this.f8546a.c().a());
                    this.f8546a.z();
                    int delete = P.delete("queue", "abs(bundle_end_timestamp - ?) > cast(? as integer)", new String[]{valueOf, String.valueOf(f.i())});
                    if (delete > 0) {
                        this.f8546a.b().v().b("Deleted stale rows. rowsDeleted", Integer.valueOf(delete));
                    }
                }
            }
        }
    }

    @Override // com.google.android.gms.measurement.internal.i9
    protected final boolean l() {
        return false;
    }

    public final void m(String str, String str2) {
        t1.e.g(str);
        t1.e.g(str2);
        h();
        i();
        try {
            P().delete("user_attributes", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e6) {
            this.f8546a.b().r().d("Error deleting user property. appId", m3.z(str), this.f8546a.D().f(str2), e6);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x0287, code lost:
    
        r22.f8546a.b().r().c("Error storing event filter. appId", com.google.android.gms.measurement.internal.m3.z(r23), r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x037e, code lost:
    
        i();
        h();
        t1.e.g(r23);
        r0 = P();
        r0.delete("property_filters", "app_id=? and audience_id=?", new java.lang.String[]{r23, java.lang.String.valueOf(r10)});
        r0.delete("event_filters", "app_id=? and audience_id=?", new java.lang.String[]{r23, java.lang.String.valueOf(r10)});
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x03a1, code lost:
    
        r7 = r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0256, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x023a, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0237, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0483, code lost:
    
        r20.endTransaction();
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0486, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x01e1, code lost:
    
        r0 = r22.f8546a.b().w();
        r11 = com.google.android.gms.measurement.internal.m3.z(r23);
        r13 = java.lang.Integer.valueOf(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x01f9, code lost:
    
        if (r12.zzp() == false) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x01fb, code lost:
    
        r16 = java.lang.Integer.valueOf(r12.zzb());
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0208, code lost:
    
        r0.d("Event filter had no event name. Audience definition ignored. appId, audienceId, filterId", r11, r13, java.lang.String.valueOf(r16));
        r20 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0206, code lost:
    
        r16 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x029c, code lost:
    
        r20 = r7;
        r3 = r19.zzh().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x02aa, code lost:
    
        if (r3.hasNext() == false) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x02ac, code lost:
    
        r7 = (com.google.android.gms.internal.measurement.zzes) r3.next();
        i();
        h();
        t1.e.g(r23);
        t1.e.m(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x02c6, code lost:
    
        if (r7.zze().isEmpty() == false) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x02f8, code lost:
    
        r11 = r7.zzbv();
        r12 = new android.content.ContentValues();
        r12.put(r0, r23);
        r19 = r0;
        r12.put("audience_id", java.lang.Integer.valueOf(r10));
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x0311, code lost:
    
        if (r7.zzj() == false) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x0313, code lost:
    
        r0 = java.lang.Integer.valueOf(r7.zza());
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x031d, code lost:
    
        r12.put("filter_id", r0);
        r21 = r3;
        r12.put("property_name", r7.zze());
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x032f, code lost:
    
        if (r7.zzk() == false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x0331, code lost:
    
        r0 = java.lang.Boolean.valueOf(r7.zzi());
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x033b, code lost:
    
        r12.put("session_scoped", r0);
        r12.put("data", r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x034d, code lost:
    
        if (P().insertWithOnConflict("property_filters", null, r12, 5) != (-1)) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x0365, code lost:
    
        r0 = r19;
        r3 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x034f, code lost:
    
        r22.f8546a.b().r().b("Failed to insert property filter (got -1). appId", com.google.android.gms.measurement.internal.m3.z(r23));
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x0363, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x036b, code lost:
    
        r22.f8546a.b().r().c("Error storing property filter. appId", com.google.android.gms.measurement.internal.m3.z(r23), r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x033a, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x031c, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x02c8, code lost:
    
        r0 = r22.f8546a.b().w();
        r9 = com.google.android.gms.measurement.internal.m3.z(r23);
        r11 = java.lang.Integer.valueOf(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x02e0, code lost:
    
        if (r7.zzj() == false) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x02e2, code lost:
    
        r16 = java.lang.Integer.valueOf(r7.zza());
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x02ef, code lost:
    
        r0.d("Property filter had no property name. Audience definition ignored. appId, audienceId, filterId", r9, r11, java.lang.String.valueOf(r16));
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x02ed, code lost:
    
        r16 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0176, code lost:
    
        r11 = r0.zzh().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0182, code lost:
    
        if (r11.hasNext() == false) goto L168;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x018e, code lost:
    
        if (((com.google.android.gms.internal.measurement.zzes) r11.next()).zzj() != false) goto L177;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0190, code lost:
    
        r22.f8546a.b().w().c("Property filter with no ID. Audience definition ignored. appId, audienceId", com.google.android.gms.measurement.internal.m3.z(r23), java.lang.Integer.valueOf(r10));
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x01a9, code lost:
    
        r11 = r0.zzg().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01b1, code lost:
    
        r12 = r11.hasNext();
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x01b5, code lost:
    
        r19 = r0;
        r0 = com.onesignal.outcomes.OSOutcomeConstants.APP_ID;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x01c3, code lost:
    
        if (r12 == false) goto L178;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x01c5, code lost:
    
        r12 = (com.google.android.gms.internal.measurement.zzej) r11.next();
        i();
        h();
        t1.e.g(r23);
        t1.e.m(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01df, code lost:
    
        if (r12.zzg().isEmpty() == false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0213, code lost:
    
        r3 = r12.zzbv();
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0217, code lost:
    
        r20 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0219, code lost:
    
        r7 = new android.content.ContentValues();
        r7.put(com.onesignal.outcomes.OSOutcomeConstants.APP_ID, r23);
        r7.put("audience_id", java.lang.Integer.valueOf(r10));
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x022c, code lost:
    
        if (r12.zzp() == false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x022e, code lost:
    
        r0 = java.lang.Integer.valueOf(r12.zzb());
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x023b, code lost:
    
        r7.put("filter_id", r0);
        r7.put("event_name", r12.zzg());
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x024b, code lost:
    
        if (r12.zzq() == false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x024d, code lost:
    
        r0 = java.lang.Boolean.valueOf(r12.zzn());
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0257, code lost:
    
        r7.put("session_scoped", r0);
        r7.put("data", r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0269, code lost:
    
        if (P().insertWithOnConflict("event_filters", null, r7, 5) != (-1)) goto L181;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x026b, code lost:
    
        r22.f8546a.b().r().b("Failed to insert event filter (got -1). appId", com.google.android.gms.measurement.internal.m3.z(r23));
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x027e, code lost:
    
        r0 = r19;
        r7 = r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0286, code lost:
    
        r0 = move-exception;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n(String str, List list) {
        SQLiteDatabase sQLiteDatabase;
        Integer num;
        boolean z6;
        t1.e.m(list);
        for (int i6 = 0; i6 < list.size(); i6++) {
            zzeg zzegVar = (zzeg) ((zzeh) list.get(i6)).zzby();
            if (zzegVar.zza() != 0) {
                for (int i7 = 0; i7 < zzegVar.zza(); i7++) {
                    com.google.android.gms.internal.measurement.zzei zzeiVar = (com.google.android.gms.internal.measurement.zzei) zzegVar.zze(i7).zzby();
                    com.google.android.gms.internal.measurement.zzei zzeiVar2 = (com.google.android.gms.internal.measurement.zzei) zzeiVar.clone();
                    String b7 = s5.b(zzeiVar.zze());
                    if (b7 != null) {
                        zzeiVar2.zzb(b7);
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    int i8 = 0;
                    while (i8 < zzeiVar.zza()) {
                        zzel zzd = zzeiVar.zzd(i8);
                        com.google.android.gms.internal.measurement.zzei zzeiVar3 = zzeiVar;
                        boolean z7 = z6;
                        String a7 = e7.a(zzd.zze(), t5.f8659a, t5.f8660b);
                        if (a7 != null) {
                            zzek zzekVar = (zzek) zzd.zzby();
                            zzekVar.zza(a7);
                            zzeiVar2.zzc(i8, (zzel) zzekVar.zzaE());
                            z6 = true;
                        } else {
                            z6 = z7;
                        }
                        i8++;
                        zzeiVar = zzeiVar3;
                    }
                    if (z6) {
                        zzegVar.zzc(i7, zzeiVar2);
                        list.set(i6, (zzeh) zzegVar.zzaE());
                    }
                }
            }
            if (zzegVar.zzb() != 0) {
                for (int i9 = 0; i9 < zzegVar.zzb(); i9++) {
                    zzes zzf = zzegVar.zzf(i9);
                    String a8 = e7.a(zzf.zze(), u5.f8684a, u5.f8685b);
                    if (a8 != null) {
                        zzer zzerVar = (zzer) zzf.zzby();
                        zzerVar.zza(a8);
                        zzegVar.zzd(i9, zzerVar);
                        list.set(i6, (zzeh) zzegVar.zzaE());
                    }
                }
            }
        }
        i();
        h();
        t1.e.g(str);
        t1.e.m(list);
        SQLiteDatabase P = P();
        P.beginTransaction();
        try {
            i();
            h();
            t1.e.g(str);
            SQLiteDatabase P2 = P();
            P2.delete("property_filters", "app_id=?", new String[]{str});
            P2.delete("event_filters", "app_id=?", new String[]{str});
            Iterator it = list.iterator();
            while (it.hasNext()) {
                zzeh zzehVar = (zzeh) it.next();
                i();
                h();
                t1.e.g(str);
                t1.e.m(zzehVar);
                if (!zzehVar.zzk()) {
                    this.f8546a.b().w().b("Audience with no ID. appId", m3.z(str));
                } else {
                    int zza = zzehVar.zza();
                    Iterator it2 = zzehVar.zzg().iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (!((zzej) it2.next()).zzp()) {
                                this.f8546a.b().w().c("Event filter with no ID. Audience definition ignored. appId, audienceId", m3.z(str), Integer.valueOf(zza));
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                }
            }
            sQLiteDatabase = P;
            ArrayList arrayList = new ArrayList();
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                zzeh zzehVar2 = (zzeh) it3.next();
                if (zzehVar2.zzk()) {
                    num = Integer.valueOf(zzehVar2.zza());
                } else {
                    num = null;
                }
                arrayList.add(num);
            }
            t1.e.g(str);
            i();
            h();
            SQLiteDatabase P3 = P();
            try {
                long I = I("select count(1) from audience_filter_values where app_id=?", new String[]{str});
                int i10 = 0;
                int max = Math.max(0, Math.min(2000, this.f8546a.z().o(str, b3.G)));
                if (I > max) {
                    ArrayList arrayList2 = new ArrayList();
                    while (true) {
                        if (i10 < arrayList.size()) {
                            Integer num2 = (Integer) arrayList.get(i10);
                            if (num2 == null) {
                                break;
                            }
                            arrayList2.add(Integer.toString(num2.intValue()));
                            i10++;
                        } else {
                            String join = TextUtils.join(",", arrayList2);
                            StringBuilder sb = new StringBuilder();
                            sb.append("audience_id in (select audience_id from audience_filter_values where app_id=? and audience_id not in ");
                            sb.append("(" + join + ")");
                            sb.append(" order by rowid desc limit -1 offset ?)");
                            P3.delete("audience_filter_values", sb.toString(), new String[]{str, Integer.toString(max)});
                            break;
                        }
                    }
                }
            } catch (SQLiteException e6) {
                this.f8546a.b().r().c("Database error querying filters. appId", m3.z(str), e6);
            }
            sQLiteDatabase.setTransactionSuccessful();
            sQLiteDatabase.endTransaction();
        } catch (Throwable th) {
            th = th;
            sQLiteDatabase = P;
        }
    }

    public final void o() {
        i();
        P().setTransactionSuccessful();
    }

    public final void p(v5 v5Var) {
        t1.e.m(v5Var);
        h();
        i();
        String d02 = v5Var.d0();
        t1.e.m(d02);
        ContentValues contentValues = new ContentValues();
        contentValues.put(OSOutcomeConstants.APP_ID, d02);
        contentValues.put("app_instance_id", v5Var.e0());
        contentValues.put("gmp_app_id", v5Var.i0());
        contentValues.put("resettable_device_id_hash", v5Var.a());
        contentValues.put("last_bundle_index", Long.valueOf(v5Var.Y()));
        contentValues.put("last_bundle_start_timestamp", Long.valueOf(v5Var.Z()));
        contentValues.put("last_bundle_end_timestamp", Long.valueOf(v5Var.X()));
        contentValues.put("app_version", v5Var.g0());
        contentValues.put("app_store", v5Var.f0());
        contentValues.put("gmp_version", Long.valueOf(v5Var.W()));
        contentValues.put("dev_cert_hash", Long.valueOf(v5Var.T()));
        contentValues.put("measurement_enabled", Boolean.valueOf(v5Var.J()));
        contentValues.put("day", Long.valueOf(v5Var.S()));
        contentValues.put("daily_public_events_count", Long.valueOf(v5Var.Q()));
        contentValues.put("daily_events_count", Long.valueOf(v5Var.P()));
        contentValues.put("daily_conversions_count", Long.valueOf(v5Var.N()));
        contentValues.put("config_fetched_time", Long.valueOf(v5Var.M()));
        contentValues.put("failed_config_fetch_time", Long.valueOf(v5Var.V()));
        contentValues.put("app_version_int", Long.valueOf(v5Var.L()));
        contentValues.put("firebase_instance_id", v5Var.h0());
        contentValues.put("daily_error_events_count", Long.valueOf(v5Var.O()));
        contentValues.put("daily_realtime_events_count", Long.valueOf(v5Var.R()));
        contentValues.put("health_monitor_sample", v5Var.j0());
        v5Var.A();
        contentValues.put("android_id", (Long) 0L);
        contentValues.put("adid_reporting_enabled", Boolean.valueOf(v5Var.I()));
        contentValues.put("admob_app_id", v5Var.b0());
        contentValues.put("dynamite_version", Long.valueOf(v5Var.U()));
        contentValues.put("session_stitching_token", v5Var.b());
        List c7 = v5Var.c();
        if (c7 != null) {
            if (c7.isEmpty()) {
                this.f8546a.b().w().b("Safelisted events should not be an empty list. appId", d02);
            } else {
                contentValues.put("safelisted_events", TextUtils.join(",", c7));
            }
        }
        zzns.zzc();
        if (this.f8546a.z().B(null, b3.f8083k0) && !contentValues.containsKey("safelisted_events")) {
            contentValues.put("safelisted_events", (String) null);
        }
        try {
            SQLiteDatabase P = P();
            if (P.update("apps", contentValues, "app_id = ?", new String[]{d02}) == 0 && P.insertWithOnConflict("apps", null, contentValues, 5) == -1) {
                this.f8546a.b().r().b("Failed to insert/update app (got -1). appId", m3.z(d02));
            }
        } catch (SQLiteException e6) {
            this.f8546a.b().r().c("Error storing app. appId", m3.z(d02), e6);
        }
    }

    public final void q(r rVar) {
        Long l6;
        t1.e.m(rVar);
        h();
        i();
        ContentValues contentValues = new ContentValues();
        contentValues.put(OSOutcomeConstants.APP_ID, rVar.f8587a);
        contentValues.put("name", rVar.f8588b);
        contentValues.put("lifetime_count", Long.valueOf(rVar.f8589c));
        contentValues.put("current_bundle_count", Long.valueOf(rVar.f8590d));
        contentValues.put("last_fire_timestamp", Long.valueOf(rVar.f8592f));
        contentValues.put("last_bundled_timestamp", Long.valueOf(rVar.f8593g));
        contentValues.put("last_bundled_day", rVar.f8594h);
        contentValues.put("last_sampled_complex_event_id", rVar.f8595i);
        contentValues.put("last_sampling_rate", rVar.f8596j);
        contentValues.put("current_session_count", Long.valueOf(rVar.f8591e));
        Boolean bool = rVar.f8597k;
        if (bool != null && bool.booleanValue()) {
            l6 = 1L;
        } else {
            l6 = null;
        }
        contentValues.put("last_exempt_from_sampling", l6);
        try {
            if (P().insertWithOnConflict("events", null, contentValues, 5) == -1) {
                this.f8546a.b().r().b("Failed to insert/update event aggregates (got -1). appId", m3.z(rVar.f8587a));
            }
        } catch (SQLiteException e6) {
            this.f8546a.b().r().c("Error storing event aggregates. appId", m3.z(rVar.f8587a), e6);
        }
    }

    public final boolean r() {
        if (I("select count(1) > 0 from raw_events", null) != 0) {
            return true;
        }
        return false;
    }

    public final boolean s() {
        if (I("select count(1) > 0 from queue where has_realtime = 1", null) != 0) {
            return true;
        }
        return false;
    }

    public final boolean t() {
        if (I("select count(1) > 0 from raw_events where realtime = 1", null) != 0) {
            return true;
        }
        return false;
    }

    protected final boolean u() {
        Context f6 = this.f8546a.f();
        this.f8546a.z();
        return f6.getDatabasePath("google_app_measurement.db").exists();
    }

    public final boolean v(String str, Long l6, long j6, zzfs zzfsVar) {
        h();
        i();
        t1.e.m(zzfsVar);
        t1.e.g(str);
        t1.e.m(l6);
        byte[] zzbv = zzfsVar.zzbv();
        this.f8546a.b().v().c("Saving complex main event, appId, data size", this.f8546a.D().d(str), Integer.valueOf(zzbv.length));
        ContentValues contentValues = new ContentValues();
        contentValues.put(OSOutcomeConstants.APP_ID, str);
        contentValues.put("event_id", l6);
        contentValues.put("children_to_process", Long.valueOf(j6));
        contentValues.put("main_event", zzbv);
        try {
            if (P().insertWithOnConflict("main_event_params", null, contentValues, 5) == -1) {
                this.f8546a.b().r().b("Failed to insert complex main event (got -1). appId", m3.z(str));
                return false;
            }
            return true;
        } catch (SQLiteException e6) {
            this.f8546a.b().r().c("Error storing complex main event. appId", m3.z(str), e6);
            return false;
        }
    }

    public final boolean w(zzac zzacVar) {
        t1.e.m(zzacVar);
        h();
        i();
        String str = zzacVar.f8888b;
        t1.e.m(str);
        if (X(str, zzacVar.f8890f.f8905e) == null) {
            long I = I("SELECT COUNT(1) FROM conditional_properties WHERE app_id=?", new String[]{str});
            this.f8546a.z();
            if (I >= 1000) {
                return false;
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put(OSOutcomeConstants.APP_ID, str);
        contentValues.put("origin", zzacVar.f8889e);
        contentValues.put("name", zzacVar.f8890f.f8905e);
        H(contentValues, "value", t1.e.m(zzacVar.f8890f.t0()));
        contentValues.put("active", Boolean.valueOf(zzacVar.f8892h));
        contentValues.put("trigger_event_name", zzacVar.f8893i);
        contentValues.put("trigger_timeout", Long.valueOf(zzacVar.f8895k));
        contentValues.put("timed_out_event", this.f8546a.N().c0(zzacVar.f8894j));
        contentValues.put("creation_timestamp", Long.valueOf(zzacVar.f8891g));
        contentValues.put("triggered_event", this.f8546a.N().c0(zzacVar.f8896l));
        contentValues.put("triggered_timestamp", Long.valueOf(zzacVar.f8890f.f8906f));
        contentValues.put("time_to_live", Long.valueOf(zzacVar.f8897m));
        contentValues.put("expired_event", this.f8546a.N().c0(zzacVar.f8898n));
        try {
            if (P().insertWithOnConflict("conditional_properties", null, contentValues, 5) == -1) {
                this.f8546a.b().r().b("Failed to insert/update conditional user property (got -1)", m3.z(str));
                return true;
            }
            return true;
        } catch (SQLiteException e6) {
            this.f8546a.b().r().c("Error storing conditional user property", m3.z(str), e6);
            return true;
        }
    }

    public final boolean x(z9 z9Var) {
        t1.e.m(z9Var);
        h();
        i();
        if (X(z9Var.f8883a, z9Var.f8885c) == null) {
            if (ba.X(z9Var.f8885c)) {
                if (I("select count(1) from user_attributes where app_id=? and name not like '!_%' escape '!'", new String[]{z9Var.f8883a}) >= this.f8546a.z().p(z9Var.f8883a, b3.H, 25, 100)) {
                    return false;
                }
            } else if (!"_npa".equals(z9Var.f8885c)) {
                long I = I("select count(1) from user_attributes where app_id=? and origin=? AND name like '!_%' escape '!'", new String[]{z9Var.f8883a, z9Var.f8884b});
                this.f8546a.z();
                if (I >= 25) {
                    return false;
                }
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put(OSOutcomeConstants.APP_ID, z9Var.f8883a);
        contentValues.put("origin", z9Var.f8884b);
        contentValues.put("name", z9Var.f8885c);
        contentValues.put("set_timestamp", Long.valueOf(z9Var.f8886d));
        H(contentValues, "value", z9Var.f8887e);
        try {
            if (P().insertWithOnConflict("user_attributes", null, contentValues, 5) == -1) {
                this.f8546a.b().r().b("Failed to insert/update user property (got -1). appId", m3.z(z9Var.f8883a));
                return true;
            }
            return true;
        } catch (SQLiteException e6) {
            this.f8546a.b().r().c("Error storing user property. appId", m3.z(z9Var.f8883a), e6);
            return true;
        }
    }
}
