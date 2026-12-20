package io.flutter.embedding.android;

import io.flutter.embedding.engine.systemchannels.KeyEventChannel;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements FlutterMeasureSpec.MeasureCallback, KeyEventChannel.EventResponseHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f28933a;

    public /* synthetic */ b(Object obj) {
        this.f28933a = obj;
    }

    @Override // io.flutter.embedding.engine.systemchannels.KeyEventChannel.EventResponseHandler
    public void onFrameworkResponse(boolean z10) {
        ((KeyboardManager.Responder.OnKeyEventHandledCallback) this.f28933a).onKeyEventHandled(z10);
    }

    @Override // io.flutter.embedding.android.FlutterMeasureSpec.MeasureCallback
    public void onMeasure(int i10, int i11) {
        ((FlutterImageView) this.f28933a).setMeasuredDimension(i10, i11);
    }
}
