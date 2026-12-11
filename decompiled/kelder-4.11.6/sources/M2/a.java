package M2;

import F2.C;
import G.j;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* loaded from: classes.dex */
public final class a implements ThreadFactory {

    /* renamed from: a, reason: collision with root package name */
    public final String f2471a;

    /* renamed from: b, reason: collision with root package name */
    public final ThreadFactory f2472b = Executors.defaultThreadFactory();

    public a(String str) {
        C.i(str, "Name must not be null");
        this.f2471a = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread newThread = this.f2472b.newThread(new j(runnable, 1));
        newThread.setName(this.f2471a);
        return newThread;
    }
}
