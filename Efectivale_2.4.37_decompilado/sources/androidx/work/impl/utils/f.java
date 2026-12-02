package androidx.work.impl.utils;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.work.impl.WorkDatabase;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    private final WorkDatabase f5243a;

    public f(WorkDatabase workDatabase) {
        this.f5243a = workDatabase;
    }

    public static void b(Context context, SupportSQLiteDatabase supportSQLiteDatabase) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("androidx.work.util.preferences", 0);
        if (!sharedPreferences.contains("reschedule_needed") && !sharedPreferences.contains("last_cancel_all_time_ms")) {
            return;
        }
        long j6 = 0;
        long j7 = sharedPreferences.getLong("last_cancel_all_time_ms", 0L);
        if (sharedPreferences.getBoolean("reschedule_needed", false)) {
            j6 = 1;
        }
        supportSQLiteDatabase.d();
        try {
            supportSQLiteDatabase.F("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"last_cancel_all_time_ms", Long.valueOf(j7)});
            supportSQLiteDatabase.F("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"reschedule_needed", Long.valueOf(j6)});
            sharedPreferences.edit().clear().apply();
            supportSQLiteDatabase.E();
        } finally {
            supportSQLiteDatabase.L();
        }
    }

    public boolean a() {
        Long a7 = this.f5243a.x().a("reschedule_needed");
        if (a7 != null && a7.longValue() == 1) {
            return true;
        }
        return false;
    }

    public void c(boolean z6) {
        this.f5243a.x().b(new androidx.work.impl.model.c("reschedule_needed", z6));
    }
}
