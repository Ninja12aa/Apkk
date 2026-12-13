package L0;

import android.os.HandlerThread;

/* loaded from: classes.dex */
public final /* synthetic */ class c implements w4.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4145a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f4146b;

    public /* synthetic */ c(int i9, int i10) {
        this.f4145a = i10;
        this.f4146b = i9;
    }

    @Override // w4.h
    public final Object get() {
        switch (this.f4145a) {
            case 0:
                return new HandlerThread(d.b(this.f4146b, "ExoPlayer:MediaCodecAsyncAdapter:"));
            default:
                return new HandlerThread(d.b(this.f4146b, "ExoPlayer:MediaCodecQueueingThread:"));
        }
    }
}
