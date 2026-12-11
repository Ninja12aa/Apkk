package m4;

import java.util.concurrent.ThreadFactory;

/* loaded from: classes.dex */
public final class t implements ThreadFactory {

    /* renamed from: a, reason: collision with root package name */
    public static final String f10997a = n.class.getCanonicalName();

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable);
        thread.setUncaughtExceptionHandler(new s());
        return thread;
    }
}
