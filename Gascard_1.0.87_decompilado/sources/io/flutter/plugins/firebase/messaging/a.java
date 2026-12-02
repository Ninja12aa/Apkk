package io.flutter.plugins.firebase.messaging;

import B0.RunnableC0053p;
import android.app.Service;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import e3.m;
import io.sentry.hints.j;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import m5.h;
import m5.i;
import m5.l;
import m5.n;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class a extends Service {

    /* renamed from: Y, reason: collision with root package name */
    public static final Object f7999Y = new Object();

    /* renamed from: Z, reason: collision with root package name */
    public static final HashMap f8000Z = new HashMap();

    /* renamed from: H, reason: collision with root package name */
    public l f8001H;

    /* renamed from: L, reason: collision with root package name */
    public n f8002L;

    /* renamed from: M, reason: collision with root package name */
    public m f8003M;

    /* renamed from: Q, reason: collision with root package name */
    public boolean f8004Q = false;

    /* renamed from: X, reason: collision with root package name */
    public final ArrayList f8005X = new ArrayList();

    public static n b(Context context, ComponentName componentName, boolean z3, int i6, boolean z4) {
        n hVar;
        j jVar = new j(13);
        HashMap hashMap = f8000Z;
        n nVar = (n) hashMap.get(jVar);
        if (nVar == null) {
            if (Build.VERSION.SDK_INT >= 26 && !z4) {
                if (z3) {
                    hVar = new m5.m(context, componentName, i6);
                } else {
                    throw new IllegalArgumentException("Can't be here without a job id");
                }
            } else {
                hVar = new h(context, componentName);
            }
            hashMap.put(jVar, hVar);
            return hVar;
        }
        return nVar;
    }

    public final void a(boolean z3) {
        if (this.f8003M == null) {
            this.f8003M = new m(this);
            n nVar = this.f8002L;
            if (nVar != null && z3) {
                nVar.d();
            }
            m mVar = this.f8003M;
            ((ExecutorService) mVar.f7337M).execute(new RunnableC0053p(27, mVar));
        }
    }

    public final void c() {
        ArrayList arrayList = this.f8005X;
        if (arrayList != null) {
            synchronized (arrayList) {
                try {
                    this.f8003M = null;
                    ArrayList arrayList2 = this.f8005X;
                    if (arrayList2 != null && arrayList2.size() > 0) {
                        a(false);
                    } else if (!this.f8004Q) {
                        this.f8002L.c();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        l lVar = this.f8001H;
        if (lVar != null) {
            return lVar.a();
        }
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        if (Build.VERSION.SDK_INT >= 26) {
            this.f8001H = new l(this);
            this.f8002L = null;
        }
        this.f8002L = b(this, new ComponentName(this, getClass()), false, 0, true);
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        m mVar = this.f8003M;
        if (mVar != null) {
            ((a) mVar.f7336L).c();
        }
        synchronized (this.f8005X) {
            this.f8004Q = true;
            this.f8002L.c();
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i6, int i7) {
        this.f8002L.e();
        synchronized (this.f8005X) {
            ArrayList arrayList = this.f8005X;
            if (intent == null) {
                intent = new Intent();
            }
            arrayList.add(new i(this, intent, i7));
            a(true);
        }
        return 3;
    }
}
