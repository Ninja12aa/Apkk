package g0;

import java.util.concurrent.ThreadFactory;

/* renamed from: g0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class ThreadFactoryC0728a implements ThreadFactory {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12044a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f12045b;

    public /* synthetic */ ThreadFactoryC0728a(String str, int i9) {
        this.f12044a = i9;
        this.f12045b = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.f12044a) {
            case 0:
                Thread thread = new Thread(runnable, this.f12045b);
                thread.setPriority(10);
                return thread;
            default:
                return new Thread(runnable, this.f12045b);
        }
    }
}
