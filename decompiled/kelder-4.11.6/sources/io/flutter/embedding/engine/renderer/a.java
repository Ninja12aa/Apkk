package io.flutter.embedding.engine.renderer;

import io.flutter.embedding.engine.renderer.FlutterRenderer;

/* loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f10043S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ Object f10044T;

    public /* synthetic */ a(int i5, Object obj) {
        this.f10043S = i5;
        this.f10044T = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f10043S) {
            case 0:
                ((FlutterRenderer.ImageReaderSurfaceProducer) this.f10044T).lambda$dequeueImage$0();
                break;
            default:
                ((FlutterRenderer.SurfaceTextureRegistryEntry) this.f10044T).lambda$new$0();
                break;
        }
    }
}
