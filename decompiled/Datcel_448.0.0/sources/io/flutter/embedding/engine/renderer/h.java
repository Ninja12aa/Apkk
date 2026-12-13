package io.flutter.embedding.engine.renderer;

import io.flutter.embedding.engine.FlutterJNI;

/* loaded from: classes.dex */
public final class h implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final long f12672a;

    /* renamed from: b, reason: collision with root package name */
    public final FlutterJNI f12673b;

    public h(long j9, FlutterJNI flutterJNI) {
        this.f12672a = j9;
        this.f12673b = flutterJNI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FlutterJNI flutterJNI = this.f12673b;
        if (flutterJNI.isAttached()) {
            flutterJNI.unregisterTexture(this.f12672a);
        }
    }
}
