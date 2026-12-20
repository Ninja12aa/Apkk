package p238p0;

import android.app.Application;

/* JADX INFO: renamed from: p0.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityRecreator.java */
/* JADX INFO: loaded from: classes.dex */
public class RunnableC3147d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Application f34239a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C3149f.a f34240b;

    public RunnableC3147d(Application application, C3149f.a aVar) {
        this.f34239a = application;
        this.f34240b = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f34239a.unregisterActivityLifecycleCallbacks(this.f34240b);
    }
}
