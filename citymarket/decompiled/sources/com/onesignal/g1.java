package com.onesignal;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import com.onesignal.w3;
import java.util.Iterator;

/* loaded from: classes3.dex */
abstract class g1 {

    /* renamed from: c, reason: collision with root package name */
    protected static final Object f25135c = new Object();

    /* renamed from: a, reason: collision with root package name */
    protected boolean f25136a = false;

    /* renamed from: b, reason: collision with root package name */
    private Thread f25137b;

    g1() {
    }

    private boolean g(Context context) {
        return h.a(context, "android.permission.RECEIVE_BOOT_COMPLETED") == 0;
    }

    private boolean h(Context context) {
        Thread thread;
        Iterator<JobInfo> it = ((JobScheduler) context.getSystemService("jobscheduler")).getAllPendingJobs().iterator();
        while (it.hasNext()) {
            if (it.next().getId() == e() && (thread = this.f25137b) != null && thread.isAlive()) {
                return true;
            }
        }
        return false;
    }

    private void j(Context context, long j10) {
        w3.a(w3.w.VERBOSE, getClass().getSimpleName() + " scheduleServiceSyncTask:atTime: " + j10);
        ((AlarmManager) context.getSystemService("alarm")).set(0, w3.z0().getCurrentTimeMillis() + j10, m(context));
    }

    private void k(Context context, long j10) {
        w3.w wVar = w3.w.VERBOSE;
        w3.a(wVar, "OSBackgroundSync scheduleSyncServiceAsJob:atTime: " + j10);
        if (h(context)) {
            w3.a(wVar, "OSBackgroundSync scheduleSyncServiceAsJob Scheduler already running!");
            this.f25136a = true;
            return;
        }
        JobInfo.Builder builder = new JobInfo.Builder(e(), new ComponentName(context, (Class<?>) c()));
        builder.setMinimumLatency(j10).setRequiredNetworkType(1);
        if (g(context)) {
            builder.setPersisted(true);
        }
        try {
            int schedule = ((JobScheduler) context.getSystemService("jobscheduler")).schedule(builder.build());
            w3.a(w3.w.INFO, "OSBackgroundSync scheduleSyncServiceAsJob:result: " + schedule);
        } catch (NullPointerException e10) {
            w3.b(w3.w.ERROR, "scheduleSyncServiceAsJob called JobScheduler.jobScheduler which triggered an internal null Android error. Skipping job.", e10);
        }
    }

    private PendingIntent m(Context context) {
        return PendingIntent.getService(context, e(), new Intent(context, (Class<?>) d()), 201326592);
    }

    private static boolean n() {
        return true;
    }

    protected void a(Context context) {
        w3.g1(w3.w.DEBUG, getClass().getSimpleName() + " cancel background sync");
        synchronized (f25135c) {
            try {
                if (n()) {
                    ((JobScheduler) context.getSystemService("jobscheduler")).cancel(e());
                } else {
                    ((AlarmManager) context.getSystemService("alarm")).cancel(m(context));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void b(Context context, Runnable runnable) {
        w3.g1(w3.w.DEBUG, "OSBackground sync, calling initWithContext");
        w3.O0(context);
        Thread thread = new Thread(runnable, f());
        this.f25137b = thread;
        thread.start();
    }

    protected abstract Class c();

    protected abstract Class d();

    protected abstract int e();

    protected abstract String f();

    protected void i(Context context, long j10) {
        synchronized (f25135c) {
            try {
                if (n()) {
                    k(context, j10);
                } else {
                    j(context, j10);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    boolean l() {
        Thread thread = this.f25137b;
        if (thread == null || !thread.isAlive()) {
            return false;
        }
        this.f25137b.interrupt();
        return true;
    }
}
