package p076ec;

import android.os.Handler;
import android.os.HandlerThread;
import com.google.firebase.crashlytics.internal.common.A;

/* JADX INFO: compiled from: DatabaseWorker.java */
/* JADX INFO: loaded from: classes3.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26940a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f26941b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public HandlerThread f26942c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Handler f26943d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public A f26944e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public h f26945f;

    public i(String str, int i10) {
        this.f26940a = str;
        this.f26941b = i10;
    }

    public final synchronized void a(A a10) {
        HandlerThread handlerThread = new HandlerThread(this.f26940a, this.f26941b);
        this.f26942c = handlerThread;
        handlerThread.start();
        this.f26943d = new Handler(this.f26942c.getLooper());
        this.f26944e = a10;
    }
}
