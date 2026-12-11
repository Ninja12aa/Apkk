package io.flutter.embedding.android;

import io.flutter.embedding.android.FlutterMeasureSpec;
import io.flutter.embedding.android.KeyboardManager;
import io.flutter.embedding.engine.systemchannels.KeyEventChannel;

/* loaded from: classes.dex */
public final /* synthetic */ class b implements FlutterMeasureSpec.MeasureCallback, KeyEventChannel.EventResponseHandler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10018a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f10019b;

    public /* synthetic */ b(int i5, Object obj) {
        this.f10018a = i5;
        this.f10019b = obj;
    }

    @Override // io.flutter.embedding.engine.systemchannels.KeyEventChannel.EventResponseHandler
    public void onFrameworkResponse(boolean z2) {
        ((KeyboardManager.Responder.OnKeyEventHandledCallback) this.f10019b).onKeyEventHandled(z2);
    }

    @Override // io.flutter.embedding.android.FlutterMeasureSpec.MeasureCallback
    public void onMeasure(int i5, int i6) {
        switch (this.f10018a) {
            case 0:
                ((FlutterImageView) this.f10019b).setMeasuredDimension(i5, i6);
                break;
            case 1:
                ((FlutterSurfaceView) this.f10019b).setMeasuredDimension(i5, i6);
                break;
            default:
                ((FlutterTextureView) this.f10019b).setMeasuredDimension(i5, i6);
                break;
        }
    }
}
