package io.flutter.view;

import B.G;
import android.view.Choreographer;
import io.flutter.embedding.engine.FlutterJNI;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class v implements Choreographer.FrameCallback {

    /* renamed from: a, reason: collision with root package name */
    public long f8463a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ G f8464b;

    public v(G g6, long j) {
        this.f8464b = g6;
        this.f8463a = j;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        long j6;
        long nanoTime = System.nanoTime() - j;
        if (nanoTime < 0) {
            j6 = 0;
        } else {
            j6 = nanoTime;
        }
        G g6 = this.f8464b;
        ((FlutterJNI) g6.f123b).onVsync(j6, g6.f122a, this.f8463a);
        g6.f124c = this;
    }
}
