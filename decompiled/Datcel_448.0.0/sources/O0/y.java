package O0;

import android.os.Handler;
import android.os.HandlerThread;
import java.io.Closeable;
import java.io.OutputStream;
import java.util.Objects;

/* loaded from: classes.dex */
public final class y implements Closeable {

    /* renamed from: a, reason: collision with root package name */
    public final OutputStream f4962a;

    /* renamed from: b, reason: collision with root package name */
    public final HandlerThread f4963b;

    /* renamed from: c, reason: collision with root package name */
    public final Handler f4964c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f4965d;

    public y(z zVar, OutputStream outputStream) {
        this.f4965d = zVar;
        this.f4962a = outputStream;
        HandlerThread handlerThread = new HandlerThread("ExoPlayer:RtspMessageChannel:Sender");
        this.f4963b = handlerThread;
        handlerThread.start();
        this.f4964c = new Handler(handlerThread.getLooper());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Handler handler = this.f4964c;
        HandlerThread handlerThread = this.f4963b;
        Objects.requireNonNull(handlerThread);
        handler.post(new A6.m(handlerThread, 18));
        try {
            handlerThread.join();
        } catch (InterruptedException unused) {
            handlerThread.interrupt();
        }
    }
}
