package j5;

import java.lang.Thread;

/* renamed from: j5.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0865c implements Thread.UncaughtExceptionHandler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ThreadFactoryC0866d f13387a;

    public C0865c(ThreadFactoryC0866d threadFactoryC0866d) {
        this.f13387a = threadFactoryC0866d;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        ((p2.b) this.f13387a.f13389b).u(th);
    }
}
