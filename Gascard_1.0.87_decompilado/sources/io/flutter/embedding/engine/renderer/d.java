package io.flutter.embedding.engine.renderer;

import io.flutter.view.s;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class d implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f7752H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ s f7753L;

    public /* synthetic */ d(s sVar, int i6) {
        this.f7752H = i6;
        this.f7753L = sVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f7752H) {
            case 0:
                FlutterRenderer$ImageReaderSurfaceProducer.a((FlutterRenderer$ImageReaderSurfaceProducer) this.f7753L);
                return;
            default:
                ((i) this.f7753L).getClass();
                return;
        }
    }
}
