package O6;

import android.view.ViewTreeObserver;

/* renamed from: O6.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ViewTreeObserverOnWindowFocusChangeListenerC0206g implements ViewTreeObserver.OnWindowFocusChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ComponentCallbacks2C0210k f5086a;

    public ViewTreeObserverOnWindowFocusChangeListenerC0206g(ComponentCallbacks2C0210k componentCallbacks2C0210k) {
        this.f5086a = componentCallbacks2C0210k;
    }

    @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
    public final void onWindowFocusChanged(boolean z8) {
        int i9 = ComponentCallbacks2C0210k.f5111o0;
        ComponentCallbacks2C0210k componentCallbacks2C0210k = this.f5086a;
        if (componentCallbacks2C0210k.d0("onWindowFocusChanged")) {
            C0203d c0203d = componentCallbacks2C0210k.f5113l0;
            c0203d.c();
            c0203d.f5075a.getClass();
            P6.b bVar = c0203d.f5076b;
            if (bVar != null) {
                O0.k kVar = bVar.f5325g;
                if (z8) {
                    kVar.e(kVar.f4879a, true);
                } else {
                    kVar.e(kVar.f4879a, false);
                }
            }
        }
    }
}
