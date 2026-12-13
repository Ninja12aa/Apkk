package Y0;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.view.Choreographer;
import y0.AbstractC1506a;
import y0.AbstractC1527v;

/* loaded from: classes.dex */
public final class x implements Choreographer.FrameCallback, Handler.Callback {

    /* renamed from: e, reason: collision with root package name */
    public static final x f7784e = new x();

    /* renamed from: a, reason: collision with root package name */
    public volatile long f7785a = -9223372036854775807L;

    /* renamed from: b, reason: collision with root package name */
    public final Handler f7786b;

    /* renamed from: c, reason: collision with root package name */
    public Choreographer f7787c;

    /* renamed from: d, reason: collision with root package name */
    public int f7788d;

    public x() {
        HandlerThread handlerThread = new HandlerThread("ExoPlayer:FrameReleaseChoreographer");
        handlerThread.start();
        Looper looper = handlerThread.getLooper();
        String str = AbstractC1527v.f17731a;
        Handler handler = new Handler(looper, this);
        this.f7786b = handler;
        handler.sendEmptyMessage(1);
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j9) {
        this.f7785a = j9;
        Choreographer choreographer = this.f7787c;
        choreographer.getClass();
        choreographer.postFrameCallbackDelayed(this, 500L);
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i9 = message.what;
        if (i9 == 1) {
            try {
                this.f7787c = Choreographer.getInstance();
            } catch (RuntimeException e9) {
                AbstractC1506a.B("VideoFrameReleaseHelper", "Vsync sampling disabled due to platform error", e9);
            }
            return true;
        }
        if (i9 == 2) {
            Choreographer choreographer = this.f7787c;
            if (choreographer != null) {
                int i10 = this.f7788d + 1;
                this.f7788d = i10;
                if (i10 == 1) {
                    choreographer.postFrameCallback(this);
                }
            }
            return true;
        }
        if (i9 != 3) {
            return false;
        }
        Choreographer choreographer2 = this.f7787c;
        if (choreographer2 != null) {
            int i11 = this.f7788d - 1;
            this.f7788d = i11;
            if (i11 == 0) {
                choreographer2.removeFrameCallback(this);
                this.f7785a = -9223372036854775807L;
            }
        }
        return true;
    }
}
