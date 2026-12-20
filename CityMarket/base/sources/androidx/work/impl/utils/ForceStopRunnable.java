package androidx.work.impl.utils;

import E0.B;
import N1.C;
import N1.t;
import N1.y;
import Q1.b;
import V1.d;
import V1.k;
import V1.p;
import V1.r;
import V1.s;
import W1.m;
import W1.n;
import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.app.AlarmManager;
import android.app.ApplicationExitInfo;
import android.app.PendingIntent;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.database.sqlite.SQLiteAccessPermException;
import android.database.sqlite.SQLiteCantOpenDatabaseException;
import android.database.sqlite.SQLiteConstraintException;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteDiskIOException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteTableLockedException;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.work.WorkInfo$State;
import androidx.work.impl.WorkDatabase;
import androidx.work.l;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class ForceStopRunnable implements Runnable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f16120e = l.g("ForceStopRunnable");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final long f16121f = TimeUnit.DAYS.toMillis(3650);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f16122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C f16123b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m f16124c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f16125d = 0;

    public static class BroadcastReceiver extends android.content.BroadcastReceiver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final String f16126a = l.g("ForceStopRunnable$Rcvr");

        @Override // android.content.BroadcastReceiver
        public final void onReceive(@NonNull Context context, Intent intent) {
            if (intent == null || !"ACTION_FORCE_STOP_RESCHEDULE".equals(intent.getAction())) {
                return;
            }
            if (((l.a) l.e()).f16166c <= 2) {
                Log.v(f16126a, "Rescheduling alarm that keeps track of force-stops.");
            }
            ForceStopRunnable.c(context);
        }
    }

    public ForceStopRunnable(@NonNull Context context, @NonNull C c10) {
        this.f16122a = context.getApplicationContext();
        this.f16123b = c10;
        this.f16124c = c10.f4887g;
    }

    @SuppressLint({"ClassVerificationFailure"})
    public static void c(Context context) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        int i10 = Build.VERSION.SDK_INT >= 31 ? 167772160 : 134217728;
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(context, (Class<?>) BroadcastReceiver.class));
        intent.setAction("ACTION_FORCE_STOP_RESCHEDULE");
        PendingIntent broadcast = PendingIntent.getBroadcast(context, -1, intent, i10);
        long jCurrentTimeMillis = System.currentTimeMillis() + f16121f;
        if (alarmManager != null) {
            alarmManager.setExact(0, jCurrentTimeMillis, broadcast);
        }
    }

    /* JADX WARN: Code duplicated, block: B:119:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x01b7  */
    public final void a() {
        boolean z10;
        m mVar = this.f16124c;
        String str = b.f6106e;
        Context context = this.f16122a;
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        ArrayList<JobInfo> arrayListD = b.d(context, jobScheduler);
        C c10 = this.f16123b;
        ArrayList arrayListA = c10.f4883c.s().a();
        HashSet hashSet = new HashSet(arrayListD != null ? arrayListD.size() : 0);
        if (arrayListD != null && !arrayListD.isEmpty()) {
            for (JobInfo jobInfo : arrayListD) {
                k kVarE = b.e(jobInfo);
                if (kVarE != null) {
                    hashSet.add(kVarE.f8436a);
                } else {
                    b.b(jobScheduler, jobInfo.getId());
                }
            }
        }
        Iterator it = arrayListA.iterator();
        while (true) {
            if (it.hasNext()) {
                if (!hashSet.contains((String) it.next())) {
                    l.e().a(b.f6106e, "Reconciling jobs");
                    z10 = true;
                    break;
                }
            } else {
                z10 = false;
                break;
            }
        }
        if (z10) {
            WorkDatabase workDatabase = c10.f4883c;
            workDatabase.c();
            try {
                s sVarV = workDatabase.v();
                Iterator it2 = arrayListA.iterator();
                while (it2.hasNext()) {
                    sVarV.d(-1L, (String) it2.next());
                }
                workDatabase.o();
                workDatabase.f();
            } catch (Throwable th) {
                workDatabase.f();
                throw th;
            }
        }
        WorkDatabase workDatabase2 = c10.f4883c;
        s sVarV2 = workDatabase2.v();
        p pVarU = workDatabase2.u();
        workDatabase2.c();
        try {
            ArrayList<r> arrayListM = sVarV2.m();
            boolean zIsEmpty = arrayListM.isEmpty();
            if (!zIsEmpty) {
                for (r rVar : arrayListM) {
                    sVarV2.l(rVar.f8449a, WorkInfo$State.ENQUEUED);
                    sVarV2.d(-1L, rVar.f8449a);
                }
            }
            pVarU.c();
            workDatabase2.o();
            workDatabase2.f();
            boolean z11 = !zIsEmpty || z10;
            Long lA = c10.f4887g.f8761a.r().a("reschedule_needed");
            String str2 = f16120e;
            if (lA != null && lA.longValue() == 1) {
                l.e().a(str2, "Rescheduling Workers.");
                c10.f();
                m mVar2 = c10.f4887g;
                mVar2.getClass();
                mVar2.f8761a.r().b(new d("reschedule_needed", false));
                return;
            }
            try {
                int i10 = Build.VERSION.SDK_INT;
                int i11 = i10 >= 31 ? 570425344 : 536870912;
                Intent intent = new Intent();
                intent.setComponent(new ComponentName(context, (Class<?>) BroadcastReceiver.class));
                intent.setAction("ACTION_FORCE_STOP_RESCHEDULE");
                PendingIntent broadcast = PendingIntent.getBroadcast(context, -1, intent, i11);
                if (i10 < 30) {
                    if (broadcast == null) {
                        c(context);
                        l.e().a(str2, "Application was force-stopped, rescheduling.");
                        c10.f();
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        mVar.getClass();
                        mVar.f8761a.r().b(new d("last_force_stop_ms", Long.valueOf(jCurrentTimeMillis)));
                        return;
                    }
                    if (z11) {
                        l.e().a(str2, "Found unfinished work, scheduling it.");
                        t.a(c10.f4882b, c10.f4883c, c10.f4885e);
                    }
                }
                if (broadcast != null) {
                    broadcast.cancel();
                }
                List historicalProcessExitReasons = ((ActivityManager) context.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
                if (historicalProcessExitReasons != null && !historicalProcessExitReasons.isEmpty()) {
                    Long lA2 = mVar.f8761a.r().a("last_force_stop_ms");
                    long jLongValue = lA2 != null ? lA2.longValue() : 0L;
                    for (int i12 = 0; i12 < historicalProcessExitReasons.size(); i12++) {
                        ApplicationExitInfo applicationExitInfoF = B.f(historicalProcessExitReasons.get(i12));
                        if (applicationExitInfoF.getReason() == 10 && applicationExitInfoF.getTimestamp() >= jLongValue) {
                            l.e().a(str2, "Application was force-stopped, rescheduling.");
                            c10.f();
                            long jCurrentTimeMillis2 = System.currentTimeMillis();
                            mVar.getClass();
                            mVar.f8761a.r().b(new d("last_force_stop_ms", Long.valueOf(jCurrentTimeMillis2)));
                            return;
                        }
                    }
                }
                if (z11) {
                    l.e().a(str2, "Found unfinished work, scheduling it.");
                    t.a(c10.f4882b, c10.f4883c, c10.f4885e);
                }
            } catch (IllegalArgumentException e10) {
                e = e10;
                l.e().i(str2, "Ignoring exception", e);
            } catch (SecurityException e11) {
                e = e11;
                l.e().i(str2, "Ignoring exception", e);
            }
        } catch (Throwable th2) {
            workDatabase2.f();
            throw th2;
        }
    }

    public final boolean b() {
        androidx.work.b bVar = this.f16123b.f4882b;
        bVar.getClass();
        boolean zIsEmpty = TextUtils.isEmpty(null);
        String str = f16120e;
        if (zIsEmpty) {
            l.e().a(str, "The default process name was not specified.");
            return true;
        }
        boolean zA = n.a(this.f16122a, bVar);
        l.e().a(str, "Is default app process = " + zA);
        return zA;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = f16120e;
        C c10 = this.f16123b;
        try {
            if (!b()) {
                c10.e();
                return;
            }
            while (true) {
                try {
                    y.a(this.f16122a);
                    l.e().a(str, "Performing cleanup operations.");
                    try {
                        a();
                        c10.e();
                        return;
                    } catch (SQLiteAccessPermException | SQLiteCantOpenDatabaseException | SQLiteConstraintException | SQLiteDatabaseCorruptException | SQLiteDatabaseLockedException | SQLiteDiskIOException | SQLiteTableLockedException e10) {
                        int i10 = this.f16125d + 1;
                        this.f16125d = i10;
                        if (i10 >= 3) {
                            l.e().d(str, "The file system on the device is in a bad state. WorkManager cannot access the app's internal data store.", e10);
                            IllegalStateException illegalStateException = new IllegalStateException("The file system on the device is in a bad state. WorkManager cannot access the app's internal data store.", e10);
                            c10.f4882b.getClass();
                            throw illegalStateException;
                        }
                        l.e().b(str, "Retrying after " + (((long) i10) * 300), e10);
                        try {
                            Thread.sleep(((long) this.f16125d) * 300);
                        } catch (InterruptedException unused) {
                        }
                    }
                } catch (SQLiteException e11) {
                    l.e().c(str, "Unexpected SQLite exception during migrations");
                    IllegalStateException illegalStateException2 = new IllegalStateException("Unexpected SQLite exception during migrations", e11);
                    c10.f4882b.getClass();
                    throw illegalStateException2;
                }
            }
        } catch (Throwable th) {
            c10.e();
            throw th;
        }
    }
}
