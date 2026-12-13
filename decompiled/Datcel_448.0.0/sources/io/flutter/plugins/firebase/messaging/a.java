package io.flutter.plugins.firebase.messaging;

import C6.c;
import a1.C0355g;
import android.app.Service;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import i7.AbstractC0832o;
import i7.C0826i;
import i7.C0827j;
import i7.C0831n;
import i7.JobServiceEngineC0830m;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import s3.k;

/* loaded from: classes.dex */
public abstract class a extends Service {

    /* renamed from: f, reason: collision with root package name */
    public static final Object f12868f = new Object();

    /* renamed from: t, reason: collision with root package name */
    public static final HashMap f12869t = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    public JobServiceEngineC0830m f12870a;

    /* renamed from: b, reason: collision with root package name */
    public AbstractC0832o f12871b;

    /* renamed from: c, reason: collision with root package name */
    public k f12872c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f12873d = false;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f12874e = new ArrayList();

    public static AbstractC0832o b(Context context, ComponentName componentName, boolean z8, int i9, boolean z9) {
        AbstractC0832o c0826i;
        C0355g c0355g = new C0355g(22);
        HashMap hashMap = f12869t;
        AbstractC0832o abstractC0832o = (AbstractC0832o) hashMap.get(c0355g);
        if (abstractC0832o != null) {
            return abstractC0832o;
        }
        if (Build.VERSION.SDK_INT < 26 || z9) {
            c0826i = new C0826i(context, componentName);
        } else {
            if (!z8) {
                throw new IllegalArgumentException("Can't be here without a job id");
            }
            c0826i = new C0831n(context, componentName, i9);
        }
        hashMap.put(c0355g, c0826i);
        return c0826i;
    }

    public final void a(boolean z8) {
        if (this.f12872c == null) {
            this.f12872c = new k(this);
            AbstractC0832o abstractC0832o = this.f12871b;
            if (abstractC0832o != null && z8) {
                abstractC0832o.d();
            }
            k kVar = this.f12872c;
            ((ExecutorService) kVar.f16021b).execute(new c(kVar, 18));
        }
    }

    public final void c() {
        ArrayList arrayList = this.f12874e;
        if (arrayList != null) {
            synchronized (arrayList) {
                try {
                    this.f12872c = null;
                    ArrayList arrayList2 = this.f12874e;
                    if (arrayList2 != null && arrayList2.size() > 0) {
                        a(false);
                    } else if (!this.f12873d) {
                        this.f12871b.c();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        IBinder binder;
        JobServiceEngineC0830m jobServiceEngineC0830m = this.f12870a;
        if (jobServiceEngineC0830m == null) {
            return null;
        }
        binder = jobServiceEngineC0830m.getBinder();
        return binder;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        if (Build.VERSION.SDK_INT >= 26) {
            this.f12870a = new JobServiceEngineC0830m(this);
            this.f12871b = null;
        }
        this.f12871b = b(this, new ComponentName(this, getClass()), false, 0, true);
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        k kVar = this.f12872c;
        if (kVar != null) {
            ((a) kVar.f16023d).c();
        }
        synchronized (this.f12874e) {
            this.f12873d = true;
            this.f12871b.c();
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i9, int i10) {
        this.f12871b.e();
        synchronized (this.f12874e) {
            ArrayList arrayList = this.f12874e;
            if (intent == null) {
                intent = new Intent();
            }
            arrayList.add(new C0827j(this, intent, i10));
            a(true);
        }
        return 3;
    }
}
