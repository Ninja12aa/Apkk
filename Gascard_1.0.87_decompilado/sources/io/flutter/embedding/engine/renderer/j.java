package io.flutter.embedding.engine.renderer;

import io.flutter.embedding.engine.FlutterJNI;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class j implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final long f7767H;

    /* renamed from: L, reason: collision with root package name */
    public final FlutterJNI f7768L;

    public j(long j, FlutterJNI flutterJNI) {
        this.f7767H = j;
        this.f7768L = flutterJNI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FlutterJNI flutterJNI = this.f7768L;
        if (!flutterJNI.isAttached()) {
            return;
        }
        flutterJNI.unregisterTexture(this.f7767H);
    }
}
