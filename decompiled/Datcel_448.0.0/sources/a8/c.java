package a8;

import android.hardware.Camera;

/* loaded from: classes.dex */
public final class c implements Camera.AutoFocusCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f8483a;

    public c(d dVar) {
        this.f8483a = dVar;
    }

    @Override // android.hardware.Camera.AutoFocusCallback
    public final void onAutoFocus(boolean z8, Camera camera) {
        d dVar = this.f8483a;
        dVar.f8485b.postDelayed(dVar.f8492v, 1000L);
    }
}
