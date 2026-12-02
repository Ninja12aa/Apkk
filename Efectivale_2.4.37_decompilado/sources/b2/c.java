package b2;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import t1.e;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class c implements ThreadFactory {

    /* renamed from: b, reason: collision with root package name */
    private final String f5381b;

    /* renamed from: e, reason: collision with root package name */
    private final AtomicInteger f5382e = new AtomicInteger();

    /* renamed from: f, reason: collision with root package name */
    private final ThreadFactory f5383f = Executors.defaultThreadFactory();

    public c(String str) {
        e.n(str, "Name must not be null");
        this.f5381b = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread newThread = this.f5383f.newThread(new d(runnable, 0));
        newThread.setName(this.f5381b + "[" + this.f5382e.getAndIncrement() + "]");
        return newThread;
    }
}
