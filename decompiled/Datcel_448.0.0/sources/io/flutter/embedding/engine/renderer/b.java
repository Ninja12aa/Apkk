package io.flutter.embedding.engine.renderer;

import io.flutter.view.o;

/* loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12657a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o f12658b;

    public /* synthetic */ b(o oVar, int i9) {
        this.f12657a = i9;
        this.f12658b = oVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f12657a) {
            case 0:
                ((FlutterRenderer$ImageReaderSurfaceProducer) this.f12658b).lambda$dequeueImage$0();
                break;
            default:
                ((g) this.f12658b).getClass();
                break;
        }
    }
}
