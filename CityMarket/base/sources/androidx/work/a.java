package androidx.work;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: Configuration.java */
/* JADX INFO: loaded from: classes.dex */
public class a implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicInteger f16042a = new AtomicInteger(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f16043b;

    public a(b bVar, boolean z10) {
        this.f16043b = z10;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        StringBuilder sbN = android.support.v4.media.session.c.n(this.f16043b ? "WM.task-" : "androidx.work-");
        sbN.append(this.f16042a.incrementAndGet());
        return new Thread(runnable, sbN.toString());
    }
}
