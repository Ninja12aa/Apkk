package androidx.work.impl.utils;

import a1.f;
import a1.h;
import a1.j;
import android.app.ActivityManager;
import android.app.AlarmManager;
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
import androidx.core.os.a;
import androidx.work.b;
import androidx.work.impl.WorkDatabase;
import androidx.work.l;
import androidx.work.u;
import c1.m;
import h1.n;
import h1.p;
import h1.q;
import i1.d;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public class ForceStopRunnable implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    private static final String f5138d = l.f("ForceStopRunnable");

    /* renamed from: e, reason: collision with root package name */
    private static final long f5139e = TimeUnit.DAYS.toMillis(3650);

    /* renamed from: a, reason: collision with root package name */
    private final Context f5140a;

    /* renamed from: b, reason: collision with root package name */
    private final j f5141b;

    /* renamed from: c, reason: collision with root package name */
    private int f5142c = 0;

    public static class BroadcastReceiver extends android.content.BroadcastReceiver {

        /* renamed from: a, reason: collision with root package name */
        private static final String f5143a = l.f("ForceStopRunnable$Rcvr");

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null || !"ACTION_FORCE_STOP_RESCHEDULE".equals(intent.getAction())) {
                return;
            }
            l.c().g(f5143a, "Rescheduling alarm that keeps track of force-stops.", new Throwable[0]);
            ForceStopRunnable.g(context);
        }
    }

    public ForceStopRunnable(Context context, j jVar) {
        this.f5140a = context.getApplicationContext();
        this.f5141b = jVar;
    }

    static Intent c(Context context) {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(context, (Class<?>) BroadcastReceiver.class));
        intent.setAction("ACTION_FORCE_STOP_RESCHEDULE");
        return intent;
    }

    private static PendingIntent d(Context context, int i10) {
        return PendingIntent.getBroadcast(context, -1, c(context), i10);
    }

    static void g(Context context) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        PendingIntent d10 = d(context, a.c() ? 167772160 : 134217728);
        long currentTimeMillis = System.currentTimeMillis() + f5139e;
        if (alarmManager != null) {
            alarmManager.setExact(0, currentTimeMillis, d10);
        }
    }

    public boolean a() {
        boolean i10 = Build.VERSION.SDK_INT >= 23 ? m.i(this.f5140a, this.f5141b) : false;
        WorkDatabase q10 = this.f5141b.q();
        q B = q10.B();
        n A = q10.A();
        q10.c();
        try {
            List<p> i11 = B.i();
            boolean z10 = (i11 == null || i11.isEmpty()) ? false : true;
            if (z10) {
                for (p pVar : i11) {
                    B.a(u.ENQUEUED, pVar.f28359a);
                    B.b(pVar.f28359a, -1L);
                }
            }
            A.b();
            q10.r();
            q10.g();
            return z10 || i10;
        } catch (Throwable th) {
            q10.g();
            throw th;
        }
    }

    public void b() {
        boolean a10 = a();
        if (h()) {
            l.c().a(f5138d, "Rescheduling Workers.", new Throwable[0]);
            this.f5141b.u();
            this.f5141b.n().c(false);
        } else if (e()) {
            l.c().a(f5138d, "Application was force-stopped, rescheduling.", new Throwable[0]);
            this.f5141b.u();
        } else if (a10) {
            l.c().a(f5138d, "Found unfinished work, scheduling it.", new Throwable[0]);
            f.b(this.f5141b.k(), this.f5141b.q(), this.f5141b.p());
        }
    }

    public boolean e() {
        List historicalProcessExitReasons;
        int reason;
        try {
            PendingIntent d10 = d(this.f5140a, a.c() ? 570425344 : 536870912);
            if (Build.VERSION.SDK_INT >= 30) {
                if (d10 != null) {
                    d10.cancel();
                }
                historicalProcessExitReasons = ((ActivityManager) this.f5140a.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
                if (historicalProcessExitReasons != null && !historicalProcessExitReasons.isEmpty()) {
                    for (int i10 = 0; i10 < historicalProcessExitReasons.size(); i10++) {
                        reason = d.a(historicalProcessExitReasons.get(i10)).getReason();
                        if (reason == 10) {
                            return true;
                        }
                    }
                }
            } else if (d10 == null) {
                g(this.f5140a);
                return true;
            }
            return false;
        } catch (IllegalArgumentException e10) {
            e = e10;
            l.c().h(f5138d, "Ignoring exception", e);
            return true;
        } catch (SecurityException e11) {
            e = e11;
            l.c().h(f5138d, "Ignoring exception", e);
            return true;
        }
    }

    public boolean f() {
        b k10 = this.f5141b.k();
        if (TextUtils.isEmpty(k10.c())) {
            l.c().a(f5138d, "The default process name was not specified.", new Throwable[0]);
            return true;
        }
        boolean b10 = i1.j.b(this.f5140a, k10);
        l.c().a(f5138d, String.format("Is default app process = %s", Boolean.valueOf(b10)), new Throwable[0]);
        return b10;
    }

    boolean h() {
        return this.f5141b.n().a();
    }

    public void i(long j10) {
        try {
            Thread.sleep(j10);
        } catch (InterruptedException unused) {
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        int i10;
        try {
            if (!f()) {
                return;
            }
            while (true) {
                h.e(this.f5140a);
                l.c().a(f5138d, "Performing cleanup operations.", new Throwable[0]);
                try {
                    b();
                    return;
                } catch (SQLiteAccessPermException | SQLiteCantOpenDatabaseException | SQLiteConstraintException | SQLiteDatabaseCorruptException | SQLiteDatabaseLockedException | SQLiteTableLockedException e10) {
                    i10 = this.f5142c + 1;
                    this.f5142c = i10;
                    if (i10 >= 3) {
                        l.c().b(f5138d, "The file system on the device is in a bad state. WorkManager cannot access the app's internal data store.", e10);
                        IllegalStateException illegalStateException = new IllegalStateException("The file system on the device is in a bad state. WorkManager cannot access the app's internal data store.", e10);
                        this.f5141b.k().d();
                        throw illegalStateException;
                    }
                    l.c().a(f5138d, String.format("Retrying after %s", Long.valueOf(i10 * 300)), e10);
                    i(this.f5142c * 300);
                }
                l.c().a(f5138d, String.format("Retrying after %s", Long.valueOf(i10 * 300)), e10);
                i(this.f5142c * 300);
            }
        } finally {
            this.f5141b.t();
        }
    }
}
