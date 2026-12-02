package a5;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import c0.AbstractC0747F;
import io.sentry.android.replay.capture.n;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: a5.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0677a implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f5501H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ d f5502L;

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ Context f5503M;

    /* renamed from: Q, reason: collision with root package name */
    public final /* synthetic */ Handler f5504Q;

    /* renamed from: X, reason: collision with root package name */
    public final /* synthetic */ n f5505X;

    public /* synthetic */ RunnableC0677a(d dVar, Context context, Handler handler, n nVar, int i6) {
        this.f5501H = i6;
        this.f5502L = dVar;
        this.f5503M = context;
        this.f5504Q = handler;
        this.f5505X = nVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f5501H) {
            case 0:
                d dVar = this.f5502L;
                try {
                    AbstractC0747F.d(Looper.getMainLooper()).post(new RunnableC0677a(dVar, this.f5503M, this.f5504Q, this.f5505X, 1));
                    return;
                } catch (Exception e5) {
                    Log.e("FlutterLoader", "Flutter initialization failed.", e5);
                    throw new RuntimeException(e5);
                }
            default:
                this.f5502L.a(this.f5503M.getApplicationContext(), null);
                this.f5504Q.post(this.f5505X);
                return;
        }
    }
}
