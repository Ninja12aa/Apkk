package io.flutter.view;

import android.view.Choreographer;
import g5.C0765h;
import io.flutter.embedding.engine.FlutterJNI;

/* loaded from: classes.dex */
public final class q implements Choreographer.FrameCallback {

    /* renamed from: a, reason: collision with root package name */
    public long f13002a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0765h f13003b;

    public q(C0765h c0765h, long j9) {
        this.f13003b = c0765h;
        this.f13002a = j9;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j9) {
        long nanoTime = System.nanoTime() - j9;
        long j10 = nanoTime < 0 ? 0L : nanoTime;
        C0765h c0765h = this.f13003b;
        ((FlutterJNI) c0765h.f12199b).onVsync(j10, c0765h.f12200c, this.f13002a);
        c0765h.f12201d = this;
    }
}
