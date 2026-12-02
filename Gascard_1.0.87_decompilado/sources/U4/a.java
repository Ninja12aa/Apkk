package U4;

import G2.g;
import java.util.concurrent.ThreadFactory;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class a implements ThreadFactory {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4488a;

    /* renamed from: b, reason: collision with root package name */
    public int f4489b;

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.f4488a) {
            case 0:
                Thread thread = new Thread(runnable);
                StringBuilder sb = new StringBuilder("flutter-worker-");
                int i6 = this.f4489b;
                this.f4489b = i6 + 1;
                sb.append(i6);
                thread.setName(sb.toString());
                return thread;
            case 1:
                StringBuilder sb2 = new StringBuilder("SentryHostnameCache-");
                int i7 = this.f4489b;
                this.f4489b = i7 + 1;
                sb2.append(i7);
                Thread thread2 = new Thread(runnable, sb2.toString());
                thread2.setDaemon(true);
                return thread2;
            case 2:
                StringBuilder sb3 = new StringBuilder("SentryExecutorServiceThreadFactory-");
                int i8 = this.f4489b;
                this.f4489b = i8 + 1;
                sb3.append(i8);
                g gVar = new g(runnable, sb3.toString());
                gVar.setDaemon(true);
                return gVar;
            default:
                StringBuilder sb4 = new StringBuilder("SentryAsyncConnection-");
                int i9 = this.f4489b;
                this.f4489b = i9 + 1;
                sb4.append(i9);
                Thread thread3 = new Thread(runnable, sb4.toString());
                thread3.setDaemon(true);
                return thread3;
        }
    }
}
