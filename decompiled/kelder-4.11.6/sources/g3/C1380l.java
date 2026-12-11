package g3;

import Y2.U7;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.SystemClock;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.Objects;

/* renamed from: g3.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1380l extends SQLiteOpenHelper {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f9633S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ K3.e f9634T;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1380l(C1383m c1383m, Context context) {
        this(context, "google_app_measurement.db");
        this.f9633S = 0;
        Objects.requireNonNull(c1383m);
        this.f9634T = c1383m;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final SQLiteDatabase getWritableDatabase() {
        switch (this.f9633S) {
            case 0:
                C1383m c1383m = (C1383m) this.f9634T;
                ((C1396q0) c1383m.f2277S).getClass();
                U7 u7 = c1383m.f9651W;
                if (u7.f4605T != 0) {
                    ((L2.c) u7.f4606U).getClass();
                    if (SystemClock.elapsedRealtime() - u7.f4605T < 3600000) {
                        throw new SQLiteException("Database open failed");
                    }
                }
                try {
                    return super.getWritableDatabase();
                } catch (SQLiteException unused) {
                    ((L2.c) u7.f4606U).getClass();
                    u7.f4605T = SystemClock.elapsedRealtime();
                    C1396q0 c1396q0 = (C1396q0) c1383m.f2277S;
                    X x6 = c1396q0.f9713X;
                    C1396q0.i(x6);
                    x6.f9395X.a("Opening the database failed, dropping and recreating it");
                    if (!c1396q0.f9708S.getDatabasePath("google_app_measurement.db").delete()) {
                        X x7 = c1396q0.f9713X;
                        C1396q0.i(x7);
                        x7.f9395X.b("google_app_measurement.db", "Failed to delete corrupted db file");
                    }
                    try {
                        SQLiteDatabase writableDatabase = super.getWritableDatabase();
                        u7.f4605T = 0L;
                        return writableDatabase;
                    } catch (SQLiteException e6) {
                        X x8 = c1396q0.f9713X;
                        C1396q0.i(x8);
                        x8.f9395X.b(e6, "Failed to open freshly created database");
                        throw e6;
                    }
                }
            default:
                try {
                    return super.getWritableDatabase();
                } catch (SQLiteDatabaseLockedException e7) {
                    throw e7;
                } catch (SQLiteException unused2) {
                    Q q2 = (Q) this.f9634T;
                    C1396q0 c1396q02 = (C1396q0) q2.f2277S;
                    X x9 = c1396q02.f9713X;
                    C1396q0.i(x9);
                    x9.f9395X.a("Opening the local database failed, dropping and recreating it");
                    if (!c1396q02.f9708S.getDatabasePath("google_app_measurement_local.db").delete()) {
                        X x10 = c1396q02.f9713X;
                        C1396q0.i(x10);
                        x10.f9395X.b("google_app_measurement_local.db", "Failed to delete corrupted local db file");
                    }
                    try {
                        return super.getWritableDatabase();
                    } catch (SQLiteException e8) {
                        X x11 = ((C1396q0) q2.f2277S).f9713X;
                        C1396q0.i(x11);
                        x11.f9395X.b(e8, "Failed to open local database. Events will bypass local storage");
                        return null;
                    }
                }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        switch (this.f9633S) {
            case 0:
                X x6 = ((C1396q0) ((C1383m) this.f9634T).f2277S).f9713X;
                C1396q0.i(x6);
                D0.f(x6, sQLiteDatabase);
                break;
            default:
                X x7 = ((C1396q0) ((Q) this.f9634T).f2277S).f9713X;
                C1396q0.i(x7);
                D0.f(x7, sQLiteDatabase);
                break;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i5, int i6) {
        int i7 = this.f9633S;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onOpen(SQLiteDatabase sQLiteDatabase) {
        switch (this.f9633S) {
            case 0:
                String[] strArr = C1383m.f9639X;
                C1396q0 c1396q0 = (C1396q0) ((C1383m) this.f9634T).f2277S;
                X x6 = c1396q0.f9713X;
                C1396q0.i(x6);
                D0.d(x6, sQLiteDatabase, "events", "CREATE TABLE IF NOT EXISTS events ( app_id TEXT NOT NULL, name TEXT NOT NULL, lifetime_count INTEGER NOT NULL, current_bundle_count INTEGER NOT NULL, last_fire_timestamp INTEGER NOT NULL, PRIMARY KEY (app_id, name)) ;", "app_id,name,lifetime_count,current_bundle_count,last_fire_timestamp", strArr);
                X x7 = c1396q0.f9713X;
                C1396q0.i(x7);
                D0.d(x7, sQLiteDatabase, "events_snapshot", "CREATE TABLE IF NOT EXISTS events_snapshot ( app_id TEXT NOT NULL, name TEXT NOT NULL, lifetime_count INTEGER NOT NULL, current_bundle_count INTEGER NOT NULL, last_fire_timestamp INTEGER NOT NULL, last_bundled_timestamp INTEGER, last_bundled_day INTEGER, last_sampled_complex_event_id INTEGER, last_sampling_rate INTEGER, last_exempt_from_sampling INTEGER, current_session_count INTEGER, PRIMARY KEY (app_id, name)) ;", "app_id,name,lifetime_count,current_bundle_count,last_fire_timestamp,last_bundled_timestamp,last_bundled_day,last_sampled_complex_event_id,last_sampling_rate,last_exempt_from_sampling,current_session_count", null);
                C1396q0.i(x7);
                D0.d(x7, sQLiteDatabase, "conditional_properties", "CREATE TABLE IF NOT EXISTS conditional_properties ( app_id TEXT NOT NULL, origin TEXT NOT NULL, name TEXT NOT NULL, value BLOB NOT NULL, creation_timestamp INTEGER NOT NULL, active INTEGER NOT NULL, trigger_event_name TEXT, trigger_timeout INTEGER NOT NULL, timed_out_event BLOB,triggered_event BLOB, triggered_timestamp INTEGER NOT NULL, time_to_live INTEGER NOT NULL, expired_event BLOB, PRIMARY KEY (app_id, name)) ;", "app_id,origin,name,value,active,trigger_event_name,trigger_timeout,creation_timestamp,timed_out_event,triggered_event,triggered_timestamp,time_to_live,expired_event", null);
                String[] strArr2 = C1383m.f9641Z;
                C1396q0.i(x7);
                D0.d(x7, sQLiteDatabase, "user_attributes", "CREATE TABLE IF NOT EXISTS user_attributes ( app_id TEXT NOT NULL, name TEXT NOT NULL, set_timestamp INTEGER NOT NULL, value BLOB NOT NULL, PRIMARY KEY (app_id, name)) ;", "app_id,name,set_timestamp,value", strArr2);
                String[] strArr3 = C1383m.f9642a0;
                C1396q0.i(x7);
                D0.d(x7, sQLiteDatabase, "apps", "CREATE TABLE IF NOT EXISTS apps ( app_id TEXT NOT NULL, app_instance_id TEXT, gmp_app_id TEXT, resettable_device_id_hash TEXT, last_bundle_index INTEGER NOT NULL, last_bundle_end_timestamp INTEGER NOT NULL, PRIMARY KEY (app_id)) ;", "app_id,app_instance_id,gmp_app_id,resettable_device_id_hash,last_bundle_index,last_bundle_end_timestamp", strArr3);
                String[] strArr4 = C1383m.f9644c0;
                C1396q0.i(x7);
                D0.d(x7, sQLiteDatabase, "queue", "CREATE TABLE IF NOT EXISTS queue ( app_id TEXT NOT NULL, bundle_end_timestamp INTEGER NOT NULL, data BLOB NOT NULL);", "app_id,bundle_end_timestamp,data", strArr4);
                C1396q0.i(x7);
                D0.d(x7, sQLiteDatabase, "raw_events_metadata", "CREATE TABLE IF NOT EXISTS raw_events_metadata ( app_id TEXT NOT NULL, metadata_fingerprint INTEGER NOT NULL, metadata BLOB NOT NULL, PRIMARY KEY (app_id, metadata_fingerprint));", "app_id,metadata_fingerprint,metadata", null);
                String[] strArr5 = C1383m.f9643b0;
                C1396q0.i(x7);
                D0.d(x7, sQLiteDatabase, "raw_events", "CREATE TABLE IF NOT EXISTS raw_events ( app_id TEXT NOT NULL, name TEXT NOT NULL, timestamp INTEGER NOT NULL, metadata_fingerprint INTEGER NOT NULL, data BLOB NOT NULL);", "app_id,name,timestamp,metadata_fingerprint,data", strArr5);
                String[] strArr6 = C1383m.f9645d0;
                C1396q0.i(x7);
                D0.d(x7, sQLiteDatabase, "event_filters", "CREATE TABLE IF NOT EXISTS event_filters ( app_id TEXT NOT NULL, audience_id INTEGER NOT NULL, filter_id INTEGER NOT NULL, event_name TEXT NOT NULL, data BLOB NOT NULL, PRIMARY KEY (app_id, event_name, audience_id, filter_id));", "app_id,audience_id,filter_id,event_name,data", strArr6);
                String[] strArr7 = C1383m.f9646e0;
                C1396q0.i(x7);
                D0.d(x7, sQLiteDatabase, "property_filters", "CREATE TABLE IF NOT EXISTS property_filters ( app_id TEXT NOT NULL, audience_id INTEGER NOT NULL, filter_id INTEGER NOT NULL, property_name TEXT NOT NULL, data BLOB NOT NULL, PRIMARY KEY (app_id, property_name, audience_id, filter_id));", "app_id,audience_id,filter_id,property_name,data", strArr7);
                C1396q0.i(x7);
                D0.d(x7, sQLiteDatabase, "audience_filter_values", "CREATE TABLE IF NOT EXISTS audience_filter_values ( app_id TEXT NOT NULL, audience_id INTEGER NOT NULL, current_results BLOB, PRIMARY KEY (app_id, audience_id));", "app_id,audience_id,current_results", null);
                String[] strArr8 = C1383m.f9647f0;
                C1396q0.i(x7);
                D0.d(x7, sQLiteDatabase, "app2", "CREATE TABLE IF NOT EXISTS app2 ( app_id TEXT NOT NULL, first_open_count INTEGER NOT NULL, PRIMARY KEY (app_id));", "app_id,first_open_count", strArr8);
                C1396q0.i(x7);
                D0.d(x7, sQLiteDatabase, "main_event_params", "CREATE TABLE IF NOT EXISTS main_event_params ( app_id TEXT NOT NULL, event_id TEXT NOT NULL, children_to_process INTEGER NOT NULL, main_event BLOB NOT NULL, PRIMARY KEY (app_id));", "app_id,event_id,children_to_process,main_event", null);
                C1396q0.i(x7);
                D0.d(x7, sQLiteDatabase, "default_event_params", "CREATE TABLE IF NOT EXISTS default_event_params ( app_id TEXT NOT NULL, parameters BLOB NOT NULL, PRIMARY KEY (app_id));", "app_id,parameters", null);
                String[] strArr9 = C1383m.f9648g0;
                C1396q0.i(x7);
                D0.d(x7, sQLiteDatabase, "consent_settings", "CREATE TABLE IF NOT EXISTS consent_settings ( app_id TEXT NOT NULL, consent_state TEXT NOT NULL, PRIMARY KEY (app_id));", "app_id,consent_state", strArr9);
                com.google.android.gms.internal.measurement.U1.a();
                String[] strArr10 = C1383m.f9649h0;
                C1396q0.i(x7);
                D0.d(x7, sQLiteDatabase, "trigger_uris", "CREATE TABLE IF NOT EXISTS trigger_uris ( app_id TEXT NOT NULL, trigger_uri TEXT NOT NULL, timestamp_millis INTEGER NOT NULL, source INTEGER NOT NULL);", "app_id,trigger_uri,source,timestamp_millis", strArr10);
                C1396q0.i(x7);
                D0.d(x7, sQLiteDatabase, "upload_queue", "CREATE TABLE IF NOT EXISTS upload_queue ( app_id TEXT NOT NULL, upload_uri TEXT NOT NULL, upload_headers TEXT NOT NULL, upload_type INTEGER NOT NULL, measurement_batch BLOB NOT NULL, retry_count INTEGER NOT NULL, creation_timestamp INTEGER NOT NULL );", "app_id,upload_uri,upload_headers,upload_type,measurement_batch,retry_count,creation_timestamp", C1383m.f9640Y);
                C1396q0.i(x7);
                D0.d(x7, sQLiteDatabase, "diagnostic_signals", "CREATE TABLE IF NOT EXISTS diagnostic_signals ( app_id TEXT NOT NULL, signal_name TEXT NOT NULL, metadata TEXT NOT NULL, count INTEGER NOT NULL, last_increment_timestamp INTEGER NOT NULL);", "app_id,signal_name,metadata,count,last_increment_timestamp", null);
                C1396q0.i(x7);
                D0.d(x7, sQLiteDatabase, "no_data_mode_events", "CREATE TABLE IF NOT EXISTS no_data_mode_events ( app_id TEXT NOT NULL, name TEXT NOT NULL, data BLOB NOT NULL, timestamp_millis INTEGER NOT NULL);", "app_id,name,data,timestamp_millis", null);
                break;
            default:
                String[] strArr11 = Q.f9287W;
                X x8 = ((C1396q0) ((Q) this.f9634T).f2277S).f9713X;
                C1396q0.i(x8);
                D0.d(x8, sQLiteDatabase, "messages", "create table if not exists messages ( type INTEGER NOT NULL, entry BLOB NOT NULL)", "type,entry", strArr11);
                break;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i5, int i6) {
        int i7 = this.f9633S;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1380l(Q q2, Context context) {
        this(context, "google_app_measurement_local.db");
        this.f9633S = 1;
        Objects.requireNonNull(q2);
        this.f9634T = q2;
    }

    public C1380l(Context context, String str) {
        super(context, true == str.equals(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING) ? null : str, (SQLiteDatabase.CursorFactory) null, 1);
    }

    private final void a(SQLiteDatabase sQLiteDatabase, int i5, int i6) {
    }

    private final void c(SQLiteDatabase sQLiteDatabase, int i5, int i6) {
    }

    private final void d(SQLiteDatabase sQLiteDatabase, int i5, int i6) {
    }

    private final void f(SQLiteDatabase sQLiteDatabase, int i5, int i6) {
    }
}
