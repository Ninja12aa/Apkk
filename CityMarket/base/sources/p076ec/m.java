package p076ec;

import android.os.Handler;
import android.os.HandlerThread;

/* JADX INFO: compiled from: DatabaseWorkerPool.java */
/* JADX INFO: loaded from: classes3.dex */
public class m implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26954a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f26955b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public HandlerThread f26956c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Handler f26957d;

    public m(String str, int i10) {
        this.f26954a = str;
        this.f26955b = i10;
    }

    @Override // p076ec.j
    public final void a(h hVar) {
        this.f26957d.post(hVar.f26939b);
    }

    @Override // p076ec.j
    public final void c() {
        HandlerThread handlerThread = this.f26956c;
        if (handlerThread != null) {
            handlerThread.quit();
            this.f26956c = null;
            this.f26957d = null;
        }
    }

    @Override // p076ec.j
    public final void start() {
        HandlerThread handlerThread = new HandlerThread(this.f26954a, this.f26955b);
        this.f26956c = handlerThread;
        handlerThread.start();
        this.f26957d = new Handler(this.f26956c.getLooper());
    }
}
