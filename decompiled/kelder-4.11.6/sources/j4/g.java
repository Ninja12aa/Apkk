package j4;

import android.os.Handler;
import android.os.HandlerThread;

/* loaded from: classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final String f10306a;

    /* renamed from: b, reason: collision with root package name */
    public final int f10307b;

    /* renamed from: c, reason: collision with root package name */
    public HandlerThread f10308c;

    /* renamed from: d, reason: collision with root package name */
    public Handler f10309d;

    /* renamed from: e, reason: collision with root package name */
    public e.c f10310e;

    /* renamed from: f, reason: collision with root package name */
    public f f10311f;

    public g(String str, int i5) {
        this.f10306a = str;
        this.f10307b = i5;
    }

    public final synchronized void a(e.c cVar) {
        HandlerThread handlerThread = new HandlerThread(this.f10306a, this.f10307b);
        this.f10308c = handlerThread;
        handlerThread.start();
        this.f10309d = new Handler(this.f10308c.getLooper());
        this.f10310e = cVar;
    }
}
