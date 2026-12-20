package androidx.core.app;

import android.app.Service;
import android.app.job.JobInfo;
import android.app.job.JobParameters;
import android.app.job.JobScheduler;
import android.app.job.JobServiceEngine;
import android.app.job.JobWorkItem;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Build;
import android.os.IBinder;
import android.os.PowerManager;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes.dex */
public abstract class h extends Service {

    /* renamed from: h, reason: collision with root package name */
    static final Object f2615h = new Object();

    /* renamed from: i, reason: collision with root package name */
    static final HashMap f2616i = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    b f2617a;

    /* renamed from: b, reason: collision with root package name */
    AbstractC0025h f2618b;

    /* renamed from: c, reason: collision with root package name */
    a f2619c;

    /* renamed from: d, reason: collision with root package name */
    boolean f2620d = false;

    /* renamed from: e, reason: collision with root package name */
    boolean f2621e = false;

    /* renamed from: f, reason: collision with root package name */
    boolean f2622f = false;

    /* renamed from: g, reason: collision with root package name */
    final ArrayList f2623g;

    final class a extends AsyncTask {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void doInBackground(Void... voidArr) {
            while (true) {
                e a10 = h.this.a();
                if (a10 == null) {
                    return null;
                }
                h.this.g(a10.getIntent());
                a10.complete();
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onCancelled(Void r12) {
            h.this.i();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Void r12) {
            h.this.i();
        }
    }

    interface b {
        IBinder compatGetBinder();

        e dequeueWork();
    }

    static final class c extends AbstractC0025h {

        /* renamed from: d, reason: collision with root package name */
        private final Context f2625d;

        /* renamed from: e, reason: collision with root package name */
        private final PowerManager.WakeLock f2626e;

        /* renamed from: f, reason: collision with root package name */
        private final PowerManager.WakeLock f2627f;

        /* renamed from: g, reason: collision with root package name */
        boolean f2628g;

        /* renamed from: h, reason: collision with root package name */
        boolean f2629h;

        c(Context context, ComponentName componentName) {
            super(componentName);
            this.f2625d = context.getApplicationContext();
            PowerManager powerManager = (PowerManager) context.getSystemService("power");
            PowerManager.WakeLock newWakeLock = powerManager.newWakeLock(1, componentName.getClassName() + ":launch");
            this.f2626e = newWakeLock;
            newWakeLock.setReferenceCounted(false);
            PowerManager.WakeLock newWakeLock2 = powerManager.newWakeLock(1, componentName.getClassName() + ":run");
            this.f2627f = newWakeLock2;
            newWakeLock2.setReferenceCounted(false);
        }

        @Override // androidx.core.app.h.AbstractC0025h
        void a(Intent intent) {
            Intent intent2 = new Intent(intent);
            intent2.setComponent(this.f2640a);
            if (this.f2625d.startService(intent2) != null) {
                synchronized (this) {
                    try {
                        if (!this.f2628g) {
                            this.f2628g = true;
                            if (!this.f2629h) {
                                this.f2626e.acquire(60000L);
                            }
                        }
                    } finally {
                    }
                }
            }
        }

        @Override // androidx.core.app.h.AbstractC0025h
        public void c() {
            synchronized (this) {
                try {
                    if (this.f2629h) {
                        if (this.f2628g) {
                            this.f2626e.acquire(60000L);
                        }
                        this.f2629h = false;
                        this.f2627f.release();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.core.app.h.AbstractC0025h
        public void d() {
            synchronized (this) {
                try {
                    if (!this.f2629h) {
                        this.f2629h = true;
                        this.f2627f.acquire(600000L);
                        this.f2626e.release();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.core.app.h.AbstractC0025h
        public void e() {
            synchronized (this) {
                this.f2628g = false;
            }
        }
    }

    final class d implements e {

        /* renamed from: a, reason: collision with root package name */
        final Intent f2630a;

        /* renamed from: b, reason: collision with root package name */
        final int f2631b;

        d(Intent intent, int i10) {
            this.f2630a = intent;
            this.f2631b = i10;
        }

        @Override // androidx.core.app.h.e
        public void complete() {
            h.this.stopSelf(this.f2631b);
        }

        @Override // androidx.core.app.h.e
        public Intent getIntent() {
            return this.f2630a;
        }
    }

    interface e {
        void complete();

        Intent getIntent();
    }

    static final class f extends JobServiceEngine implements b {

        /* renamed from: a, reason: collision with root package name */
        final h f2633a;

        /* renamed from: b, reason: collision with root package name */
        final Object f2634b;

        /* renamed from: c, reason: collision with root package name */
        JobParameters f2635c;

        final class a implements e {

            /* renamed from: a, reason: collision with root package name */
            final JobWorkItem f2636a;

            a(JobWorkItem jobWorkItem) {
                this.f2636a = jobWorkItem;
            }

            @Override // androidx.core.app.h.e
            public void complete() {
                synchronized (f.this.f2634b) {
                    try {
                        JobParameters jobParameters = f.this.f2635c;
                        if (jobParameters != null) {
                            jobParameters.completeWork(this.f2636a);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }

            @Override // androidx.core.app.h.e
            public Intent getIntent() {
                Intent intent;
                intent = this.f2636a.getIntent();
                return intent;
            }
        }

        f(h hVar) {
            super(hVar);
            this.f2634b = new Object();
            this.f2633a = hVar;
        }

        @Override // androidx.core.app.h.b
        public IBinder compatGetBinder() {
            IBinder binder;
            binder = getBinder();
            return binder;
        }

        @Override // androidx.core.app.h.b
        public e dequeueWork() {
            JobWorkItem dequeueWork;
            Intent intent;
            synchronized (this.f2634b) {
                try {
                    JobParameters jobParameters = this.f2635c;
                    if (jobParameters == null) {
                        return null;
                    }
                    dequeueWork = jobParameters.dequeueWork();
                    if (dequeueWork == null) {
                        return null;
                    }
                    intent = dequeueWork.getIntent();
                    intent.setExtrasClassLoader(this.f2633a.getClassLoader());
                    return new a(dequeueWork);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // android.app.job.JobServiceEngine
        public boolean onStartJob(JobParameters jobParameters) {
            this.f2635c = jobParameters;
            this.f2633a.e(false);
            return true;
        }

        @Override // android.app.job.JobServiceEngine
        public boolean onStopJob(JobParameters jobParameters) {
            boolean b10 = this.f2633a.b();
            synchronized (this.f2634b) {
                this.f2635c = null;
            }
            return b10;
        }
    }

    static final class g extends AbstractC0025h {

        /* renamed from: d, reason: collision with root package name */
        private final JobInfo f2638d;

        /* renamed from: e, reason: collision with root package name */
        private final JobScheduler f2639e;

        g(Context context, ComponentName componentName, int i10) {
            super(componentName);
            b(i10);
            this.f2638d = new JobInfo.Builder(i10, this.f2640a).setOverrideDeadline(0L).build();
            this.f2639e = (JobScheduler) context.getApplicationContext().getSystemService("jobscheduler");
        }

        @Override // androidx.core.app.h.AbstractC0025h
        void a(Intent intent) {
            this.f2639e.enqueue(this.f2638d, n.a(intent));
        }
    }

    /* renamed from: androidx.core.app.h$h, reason: collision with other inner class name */
    static abstract class AbstractC0025h {

        /* renamed from: a, reason: collision with root package name */
        final ComponentName f2640a;

        /* renamed from: b, reason: collision with root package name */
        boolean f2641b;

        /* renamed from: c, reason: collision with root package name */
        int f2642c;

        AbstractC0025h(ComponentName componentName) {
            this.f2640a = componentName;
        }

        abstract void a(Intent intent);

        void b(int i10) {
            if (!this.f2641b) {
                this.f2641b = true;
                this.f2642c = i10;
            } else {
                if (this.f2642c == i10) {
                    return;
                }
                throw new IllegalArgumentException("Given job ID " + i10 + " is different than previous " + this.f2642c);
            }
        }

        public void c() {
        }

        public void d() {
        }

        public void e() {
        }
    }

    public h() {
        this.f2623g = Build.VERSION.SDK_INT >= 26 ? null : new ArrayList();
    }

    public static void c(Context context, ComponentName componentName, int i10, Intent intent) {
        if (intent == null) {
            throw new IllegalArgumentException("work must not be null");
        }
        synchronized (f2615h) {
            AbstractC0025h f10 = f(context, componentName, true, i10);
            f10.b(i10);
            f10.a(intent);
        }
    }

    public static void d(Context context, Class cls, int i10, Intent intent) {
        c(context, new ComponentName(context, (Class<?>) cls), i10, intent);
    }

    static AbstractC0025h f(Context context, ComponentName componentName, boolean z10, int i10) {
        AbstractC0025h cVar;
        HashMap hashMap = f2616i;
        AbstractC0025h abstractC0025h = (AbstractC0025h) hashMap.get(componentName);
        if (abstractC0025h == null) {
            if (Build.VERSION.SDK_INT < 26) {
                cVar = new c(context, componentName);
            } else {
                if (!z10) {
                    throw new IllegalArgumentException("Can't be here without a job id");
                }
                cVar = new g(context, componentName, i10);
            }
            abstractC0025h = cVar;
            hashMap.put(componentName, abstractC0025h);
        }
        return abstractC0025h;
    }

    e a() {
        b bVar = this.f2617a;
        if (bVar != null) {
            return bVar.dequeueWork();
        }
        synchronized (this.f2623g) {
            try {
                if (this.f2623g.size() <= 0) {
                    return null;
                }
                return (e) this.f2623g.remove(0);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    boolean b() {
        a aVar = this.f2619c;
        if (aVar != null) {
            aVar.cancel(this.f2620d);
        }
        this.f2621e = true;
        return h();
    }

    void e(boolean z10) {
        if (this.f2619c == null) {
            this.f2619c = new a();
            AbstractC0025h abstractC0025h = this.f2618b;
            if (abstractC0025h != null && z10) {
                abstractC0025h.d();
            }
            this.f2619c.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        }
    }

    protected abstract void g(Intent intent);

    public boolean h() {
        return true;
    }

    void i() {
        ArrayList arrayList = this.f2623g;
        if (arrayList != null) {
            synchronized (arrayList) {
                try {
                    this.f2619c = null;
                    ArrayList arrayList2 = this.f2623g;
                    if (arrayList2 != null && arrayList2.size() > 0) {
                        e(false);
                    } else if (!this.f2622f) {
                        this.f2618b.c();
                    }
                } finally {
                }
            }
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        b bVar = this.f2617a;
        if (bVar != null) {
            return bVar.compatGetBinder();
        }
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        if (Build.VERSION.SDK_INT >= 26) {
            this.f2617a = new f(this);
            this.f2618b = null;
        } else {
            this.f2617a = null;
            this.f2618b = f(this, new ComponentName(this, getClass()), false, 0);
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        ArrayList arrayList = this.f2623g;
        if (arrayList != null) {
            synchronized (arrayList) {
                this.f2622f = true;
                this.f2618b.c();
            }
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i10, int i11) {
        if (this.f2623g == null) {
            return 2;
        }
        this.f2618b.e();
        synchronized (this.f2623g) {
            ArrayList arrayList = this.f2623g;
            if (intent == null) {
                intent = new Intent();
            }
            arrayList.add(new d(intent, i11));
            e(true);
        }
        return 3;
    }
}
