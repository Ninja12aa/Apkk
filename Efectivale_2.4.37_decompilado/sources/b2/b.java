package b2;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import t1.e;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class b implements ThreadFactory {

    /* renamed from: b, reason: collision with root package name */
    private final String f5379b;

    /* renamed from: e, reason: collision with root package name */
    private final ThreadFactory f5380e = Executors.defaultThreadFactory();

    public b(String str) {
        e.n(str, "Name must not be null");
        this.f5379b = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread newThread = this.f5380e.newThread(new d(runnable, 0));
        newThread.setName(this.f5379b);
        return newThread;
    }
}
