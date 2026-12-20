package p275r5;

import F5.h;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class I implements Handler.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final H f35479a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final h f35486h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f35480b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f35481c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f35482d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile boolean f35483e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicInteger f35484f = new AtomicInteger(0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f35485g = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f35487i = new Object();

    public I(Looper looper, H h10) {
        this.f35479a = h10;
        this.f35486h = new h(looper, this);
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i10 = message.what;
        if (i10 != 1) {
            Log.wtf("GmsClientEvents", p183l7.h.i(new StringBuilder(String.valueOf(i10).length() + 34), "Don't know how to handle message: ", i10), new Exception());
            return false;
        }
        p5.h.b bVar = (p5.h.b) message.obj;
        synchronized (this.f35487i) {
            try {
                if (this.f35483e && this.f35479a.isConnected() && this.f35480b.contains(bVar)) {
                    bVar.M3(null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return true;
    }
}
