package M4;

import B.RunnableC0004c;
import android.os.Handler;
import android.os.HandlerThread;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final String f2138a;

    /* renamed from: b, reason: collision with root package name */
    public final int f2139b;

    /* renamed from: c, reason: collision with root package name */
    public HandlerThread f2140c;

    /* renamed from: d, reason: collision with root package name */
    public Handler f2141d;

    /* renamed from: e, reason: collision with root package name */
    public RunnableC0004c f2142e;

    /* renamed from: f, reason: collision with root package name */
    public f f2143f;

    public g(String str, int i6) {
        this.f2138a = str;
        this.f2139b = i6;
    }

    public final synchronized void a(RunnableC0004c runnableC0004c) {
        HandlerThread handlerThread = new HandlerThread(this.f2138a, this.f2139b);
        this.f2140c = handlerThread;
        handlerThread.start();
        this.f2141d = new Handler(this.f2140c.getLooper());
        this.f2142e = runnableC0004c;
    }
}
