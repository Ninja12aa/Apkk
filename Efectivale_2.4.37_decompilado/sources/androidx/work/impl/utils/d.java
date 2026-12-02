package androidx.work.impl.utils;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.work.impl.WorkDatabase;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    private final WorkDatabase f5241a;

    public d(WorkDatabase workDatabase) {
        this.f5241a = workDatabase;
    }

    public static void a(Context context, SupportSQLiteDatabase supportSQLiteDatabase) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("androidx.work.util.id", 0);
        if (!sharedPreferences.contains("next_job_scheduler_id") && !sharedPreferences.contains("next_job_scheduler_id")) {
            return;
        }
        int i6 = sharedPreferences.getInt("next_job_scheduler_id", 0);
        int i7 = sharedPreferences.getInt("next_alarm_manager_id", 0);
        supportSQLiteDatabase.d();
        try {
            supportSQLiteDatabase.F("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"next_job_scheduler_id", Integer.valueOf(i6)});
            supportSQLiteDatabase.F("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"next_alarm_manager_id", Integer.valueOf(i7)});
            sharedPreferences.edit().clear().apply();
            supportSQLiteDatabase.E();
        } finally {
            supportSQLiteDatabase.L();
        }
    }

    private int c(String str) {
        int i6;
        this.f5241a.c();
        try {
            Long a7 = this.f5241a.x().a(str);
            int i7 = 0;
            if (a7 != null) {
                i6 = a7.intValue();
            } else {
                i6 = 0;
            }
            if (i6 != Integer.MAX_VALUE) {
                i7 = i6 + 1;
            }
            e(str, i7);
            this.f5241a.r();
            this.f5241a.g();
            return i6;
        } catch (Throwable th) {
            this.f5241a.g();
            throw th;
        }
    }

    private void e(String str, int i6) {
        this.f5241a.x().b(new androidx.work.impl.model.c(str, i6));
    }

    public int b() {
        int c7;
        synchronized (d.class) {
            c7 = c("next_alarm_manager_id");
        }
        return c7;
    }

    public int d(int i6, int i7) {
        synchronized (d.class) {
            int c7 = c("next_job_scheduler_id");
            if (c7 >= i6 && c7 <= i7) {
                i6 = c7;
            }
            e("next_job_scheduler_id", i6 + 1);
        }
        return i6;
    }
}
