package C3;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* loaded from: classes.dex */
public final class a implements ThreadFactory {

    /* renamed from: a, reason: collision with root package name */
    public final String f1080a;

    /* renamed from: b, reason: collision with root package name */
    public final ThreadFactory f1081b = Executors.defaultThreadFactory();

    public a(String str) {
        this.f1080a = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread newThread = this.f1081b.newThread(new b(runnable, 0));
        newThread.setName(this.f1080a);
        return newThread;
    }
}
