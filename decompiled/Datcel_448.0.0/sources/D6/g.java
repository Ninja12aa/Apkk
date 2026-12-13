package D6;

import android.os.Handler;
import android.os.HandlerThread;

/* loaded from: classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final String f1547a;

    /* renamed from: b, reason: collision with root package name */
    public final int f1548b;

    /* renamed from: c, reason: collision with root package name */
    public HandlerThread f1549c;

    /* renamed from: d, reason: collision with root package name */
    public Handler f1550d;

    /* renamed from: e, reason: collision with root package name */
    public A6.l f1551e;

    /* renamed from: f, reason: collision with root package name */
    public f f1552f;

    public g(String str, int i9) {
        this.f1547a = str;
        this.f1548b = i9;
    }

    public final synchronized void a(A6.l lVar) {
        HandlerThread handlerThread = new HandlerThread(this.f1547a, this.f1548b);
        this.f1549c = handlerThread;
        handlerThread.start();
        this.f1550d = new Handler(this.f1549c.getLooper());
        this.f1551e = lVar;
    }
}
