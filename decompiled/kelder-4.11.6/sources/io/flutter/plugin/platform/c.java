package io.flutter.plugin.platform;

import android.view.View;
import io.flutter.embedding.engine.systemchannels.PlatformViewCreationRequest;

/* loaded from: classes.dex */
public final /* synthetic */ class c implements View.OnFocusChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10053a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PlatformViewsController f10054b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ PlatformViewCreationRequest f10055c;

    public /* synthetic */ c(PlatformViewsController platformViewsController, PlatformViewCreationRequest platformViewCreationRequest, int i5) {
        this.f10053a = i5;
        this.f10054b = platformViewsController;
        this.f10055c = platformViewCreationRequest;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z2) {
        switch (this.f10053a) {
            case 0:
                this.f10054b.lambda$configureForTextureLayerComposition$1(this.f10055c, view, z2);
                break;
            default:
                this.f10054b.lambda$configureForVirtualDisplay$0(this.f10055c, view, z2);
                break;
        }
    }
}
