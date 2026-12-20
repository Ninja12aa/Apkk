package com.google.firebase.messaging;

import android.content.Context;
import android.content.SharedPreferences;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledThreadPoolExecutor;

/* JADX INFO: compiled from: TopicsStore.java */
/* JADX INFO: loaded from: classes.dex */
public final class I {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static WeakReference<I> f22258d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f22259a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public D f22260b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Executor f22261c;

    private I(SharedPreferences sharedPreferences, Executor executor) {
        this.f22261c = executor;
        this.f22259a = sharedPreferences;
    }

    public static synchronized I a(Context context, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        I i10;
        try {
            WeakReference<I> weakReference = f22258d;
            i10 = weakReference != null ? weakReference.get() : null;
            if (i10 == null) {
                i10 = new I(context.getSharedPreferences("com.google.android.gms.appid", 0), scheduledThreadPoolExecutor);
                synchronized (i10) {
                    i10.f22260b = D.a(i10.f22259a, i10.f22261c);
                }
                f22258d = new WeakReference<>(i10);
            }
        } catch (Throwable th) {
            throw th;
        }
        return i10;
    }

    public final synchronized G b() {
        String strPeek;
        D d10 = this.f22260b;
        synchronized (d10.f22218d) {
            strPeek = d10.f22218d.peek();
        }
        return G.a(strPeek);
    }

    public final synchronized void c(G g10) {
        D d10 = this.f22260b;
        String str = g10.f22254c;
        synchronized (d10.f22218d) {
            if (d10.f22218d.remove(str)) {
                d10.f22219e.execute(new F.E(d10, 24));
            }
        }
    }
}
