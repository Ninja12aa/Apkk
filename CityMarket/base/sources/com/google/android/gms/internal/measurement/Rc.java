package com.google.android.gms.internal.measurement;

import android.os.Process;
import android.util.Log;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class Rc implements Uc {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f17671d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.common.base.A f17672a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f17673b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Qc f17674c;

    public Rc(com.google.common.base.A a10, int i10) {
        Qc qc2 = Qc.f17654a;
        this.f17672a = a10;
        this.f17673b = Math.max(5, 10);
        this.f17674c = qc2;
    }

    @Override // com.google.android.gms.internal.measurement.Uc
    public final void zza() {
        synchronized (Rc.class) {
            try {
                if (!f17671d) {
                    Runnable runnable = new Runnable() { // from class: com.google.android.gms.internal.measurement.Pc
                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            if (((Boolean) this.f17638a.f17674c.get()).booleanValue()) {
                                Log.i("PhenotypeProcessReaper", "Killing process to refresh experiment configuration");
                                Process.killProcess(Process.myPid());
                                System.exit(0);
                            }
                        }
                    };
                    long j10 = this.f17673b;
                    TimeUnit timeUnit = TimeUnit.MINUTES;
                    com.google.common.util.concurrent.A a10 = (com.google.common.util.concurrent.A) this.f17672a.get();
                    com.google.common.util.concurrent.C.b.a aVarSchedule = a10.schedule((Runnable) new Oc(this, runnable, a10, j10, timeUnit), j10, timeUnit);
                    aVarSchedule.c(new Fc(aVarSchedule), com.google.common.util.concurrent.C.a());
                    f17671d = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
