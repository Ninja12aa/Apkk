package androidx.work.impl.utils;

import android.app.ActivityManager;
import android.app.AlarmManager;
import android.app.ApplicationExitInfo;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.database.sqlite.SQLiteAccessPermException;
import android.database.sqlite.SQLiteCantOpenDatabaseException;
import android.database.sqlite.SQLiteConstraintException;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteTableLockedException;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.RestrictTo;
import androidx.core.os.BuildCompat;
import androidx.work.Configuration;
import androidx.work.InitializationExceptionHandler;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.model.WorkProgressDao;
import androidx.work.impl.model.WorkSpecDao;
import androidx.work.o;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class ForceStopRunnable implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private static final String f5214g = androidx.work.i.f("ForceStopRunnable");

    /* renamed from: h, reason: collision with root package name */
    private static final long f5215h = TimeUnit.DAYS.toMillis(3650);

    /* renamed from: b, reason: collision with root package name */
    private final Context f5216b;

    /* renamed from: e, reason: collision with root package name */
    private final k0.g f5217e;

    /* renamed from: f, reason: collision with root package name */
    private int f5218f = 0;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @RestrictTo
    /* loaded from: classes.dex */
    public static class BroadcastReceiver extends android.content.BroadcastReceiver {

        /* renamed from: a, reason: collision with root package name */
        private static final String f5219a = androidx.work.i.f("ForceStopRunnable$Rcvr");

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent != null && "ACTION_FORCE_STOP_RESCHEDULE".equals(intent.getAction())) {
                androidx.work.i.c().g(f5219a, "Rescheduling alarm that keeps track of force-stops.", new Throwable[0]);
                ForceStopRunnable.g(context);
            }
        }
    }

    public ForceStopRunnable(Context context, k0.g gVar) {
        this.f5216b = context.getApplicationContext();
        this.f5217e = gVar;
    }

    static Intent c(Context context) {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(context, (Class<?>) BroadcastReceiver.class));
        intent.setAction("ACTION_FORCE_STOP_RESCHEDULE");
        return intent;
    }

    private static PendingIntent d(Context context, int i6) {
        return PendingIntent.getBroadcast(context, -1, c(context), i6);
    }

    static void g(Context context) {
        int i6;
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        if (BuildCompat.c()) {
            i6 = 167772160;
        } else {
            i6 = 134217728;
        }
        PendingIntent d6 = d(context, i6);
        long currentTimeMillis = System.currentTimeMillis() + f5215h;
        if (alarmManager != null) {
            alarmManager.setExact(0, currentTimeMillis, d6);
        }
    }

    public boolean a() {
        boolean z6;
        boolean i6 = androidx.work.impl.background.systemjob.d.i(this.f5216b, this.f5217e);
        WorkDatabase q6 = this.f5217e.q();
        WorkSpecDao B = q6.B();
        WorkProgressDao A = q6.A();
        q6.c();
        try {
            List<androidx.work.impl.model.k> j6 = B.j();
            if (j6 != null && !j6.isEmpty()) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (z6) {
                for (androidx.work.impl.model.k kVar : j6) {
                    B.b(o.ENQUEUED, kVar.f5170a);
                    B.c(kVar.f5170a, -1L);
                }
            }
            A.b();
            q6.r();
            q6.g();
            if (!z6 && !i6) {
                return false;
            }
            return true;
        } catch (Throwable th) {
            q6.g();
            throw th;
        }
    }

    public void b() {
        boolean a7 = a();
        if (h()) {
            androidx.work.i.c().a(f5214g, "Rescheduling Workers.", new Throwable[0]);
            this.f5217e.u();
            this.f5217e.n().c(false);
        } else if (e()) {
            androidx.work.i.c().a(f5214g, "Application was force-stopped, rescheduling.", new Throwable[0]);
            this.f5217e.u();
        } else if (a7) {
            androidx.work.i.c().a(f5214g, "Found unfinished work, scheduling it.", new Throwable[0]);
            k0.d.b(this.f5217e.k(), this.f5217e.q(), this.f5217e.p());
        }
    }

    public boolean e() {
        int i6;
        try {
            if (BuildCompat.c()) {
                i6 = 570425344;
            } else {
                i6 = 536870912;
            }
            PendingIntent d6 = d(this.f5216b, i6);
            if (Build.VERSION.SDK_INT >= 30) {
                if (d6 != null) {
                    d6.cancel();
                }
                List<ApplicationExitInfo> historicalProcessExitReasons = ((ActivityManager) this.f5216b.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
                if (historicalProcessExitReasons != null && !historicalProcessExitReasons.isEmpty()) {
                    for (int i7 = 0; i7 < historicalProcessExitReasons.size(); i7++) {
                        if (c.a(historicalProcessExitReasons.get(i7)).getReason() == 10) {
                            return true;
                        }
                    }
                }
            } else if (d6 == null) {
                g(this.f5216b);
                return true;
            }
            return false;
        } catch (IllegalArgumentException e6) {
            e = e6;
            androidx.work.i.c().h(f5214g, "Ignoring exception", e);
            return true;
        } catch (SecurityException e7) {
            e = e7;
            androidx.work.i.c().h(f5214g, "Ignoring exception", e);
            return true;
        }
    }

    public boolean f() {
        Configuration k6 = this.f5217e.k();
        if (TextUtils.isEmpty(k6.c())) {
            androidx.work.i.c().a(f5214g, "The default process name was not specified.", new Throwable[0]);
            return true;
        }
        boolean b7 = g.b(this.f5216b, k6);
        androidx.work.i.c().a(f5214g, String.format("Is default app process = %s", Boolean.valueOf(b7)), new Throwable[0]);
        return b7;
    }

    boolean h() {
        return this.f5217e.n().a();
    }

    public void i(long j6) {
        try {
            Thread.sleep(j6);
        } catch (InterruptedException unused) {
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        int i6;
        try {
            if (f()) {
                while (true) {
                    k0.f.e(this.f5216b);
                    androidx.work.i.c().a(f5214g, "Performing cleanup operations.", new Throwable[0]);
                    try {
                        b();
                        break;
                    } catch (SQLiteAccessPermException | SQLiteCantOpenDatabaseException | SQLiteConstraintException | SQLiteDatabaseCorruptException | SQLiteDatabaseLockedException | SQLiteTableLockedException e6) {
                        i6 = this.f5218f + 1;
                        this.f5218f = i6;
                        if (i6 >= 3) {
                            androidx.work.i c7 = androidx.work.i.c();
                            String str = f5214g;
                            c7.b(str, "The file system on the device is in a bad state. WorkManager cannot access the app's internal data store.", e6);
                            IllegalStateException illegalStateException = new IllegalStateException("The file system on the device is in a bad state. WorkManager cannot access the app's internal data store.", e6);
                            InitializationExceptionHandler d6 = this.f5217e.k().d();
                            if (d6 != null) {
                                androidx.work.i.c().a(str, "Routing exception to the specified exception handler", illegalStateException);
                                d6.a(illegalStateException);
                            } else {
                                throw illegalStateException;
                            }
                        } else {
                            androidx.work.i.c().a(f5214g, String.format("Retrying after %s", Long.valueOf(i6 * 300)), e6);
                            i(this.f5218f * 300);
                        }
                    }
                    androidx.work.i.c().a(f5214g, String.format("Retrying after %s", Long.valueOf(i6 * 300)), e6);
                    i(this.f5218f * 300);
                }
            }
        } finally {
            this.f5217e.t();
        }
    }
}
