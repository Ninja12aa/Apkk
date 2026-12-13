package M5;

import Y4.InterfaceC0323a;
import android.content.Context;
import android.os.SystemClock;
import android.util.Log;
import java.util.Random;
import z5.C1563d;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: f, reason: collision with root package name */
    public static final Random f4394f = new Random();

    /* renamed from: g, reason: collision with root package name */
    public static final C1563d f4395g = new C1563d(11);

    /* renamed from: h, reason: collision with root package name */
    public static final B3.a f4396h = B3.a.f423a;

    /* renamed from: a, reason: collision with root package name */
    public final Context f4397a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC0323a f4398b;

    /* renamed from: c, reason: collision with root package name */
    public final W4.b f4399c;

    /* renamed from: d, reason: collision with root package name */
    public final long f4400d;

    /* renamed from: e, reason: collision with root package name */
    public volatile boolean f4401e;

    public e(Context context, InterfaceC0323a interfaceC0323a, W4.b bVar, long j9) {
        this.f4397a = context;
        this.f4398b = interfaceC0323a;
        this.f4399c = bVar;
        this.f4400d = j9;
    }

    public final void a(N5.c cVar, boolean z8) {
        f4396h.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime() + this.f4400d;
        if (z8) {
            cVar.n(this.f4397a, p8.a.i(this.f4398b), p8.a.h(this.f4399c));
        } else {
            cVar.p(p8.a.i(this.f4398b), p8.a.h(this.f4399c));
        }
        int i9 = 1000;
        while (true) {
            f4396h.getClass();
            if (SystemClock.elapsedRealtime() + i9 > elapsedRealtime || cVar.l()) {
                return;
            }
            int i10 = cVar.f4756e;
            if ((i10 < 500 || i10 >= 600) && i10 != -2 && i10 != 429 && i10 != 408) {
                return;
            }
            try {
                C1563d c1563d = f4395g;
                int nextInt = f4394f.nextInt(250) + i9;
                c1563d.getClass();
                Thread.sleep(nextInt);
                if (i9 < 30000) {
                    if (cVar.f4756e != -2) {
                        i9 *= 2;
                        Log.w("ExponenentialBackoff", "network error occurred, backing off/sleeping.");
                    } else {
                        Log.w("ExponenentialBackoff", "network unavailable, sleeping.");
                        i9 = 1000;
                    }
                }
                if (this.f4401e) {
                    return;
                }
                cVar.f4752a = null;
                cVar.f4756e = 0;
                if (z8) {
                    cVar.n(this.f4397a, p8.a.i(this.f4398b), p8.a.h(this.f4399c));
                } else {
                    cVar.p(p8.a.i(this.f4398b), p8.a.h(this.f4399c));
                }
            } catch (InterruptedException unused) {
                Log.w("ExponenentialBackoff", "thread interrupted during exponential backoff.");
                Thread.currentThread().interrupt();
                return;
            }
        }
    }
}
