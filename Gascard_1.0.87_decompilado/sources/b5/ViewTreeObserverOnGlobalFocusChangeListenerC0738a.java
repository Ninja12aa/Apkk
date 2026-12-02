package b5;

import O2.AbstractC0381w7;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import io.flutter.plugin.platform.l;
import o0.C1492b;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: b5.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ViewTreeObserverOnGlobalFocusChangeListenerC0738a implements ViewTreeObserver.OnGlobalFocusChangeListener {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f6262H = 0;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ View.OnFocusChangeListener f6263L;

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f6264M;

    public ViewTreeObserverOnGlobalFocusChangeListenerC0738a(View.OnFocusChangeListener onFocusChangeListener, b bVar) {
        this.f6263L = onFocusChangeListener;
        this.f6264M = bVar;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
    public final void onGlobalFocusChanged(View view, View view2) {
        switch (this.f6262H) {
            case 0:
                b bVar = (b) this.f6264M;
                this.f6263L.onFocusChange(bVar, AbstractC0381w7.c(bVar, new C1492b(6)));
                return;
            default:
                l lVar = (l) this.f6264M;
                this.f6263L.onFocusChange(lVar, AbstractC0381w7.c(lVar, new C1492b(6)));
                return;
        }
    }

    public ViewTreeObserverOnGlobalFocusChangeListenerC0738a(l lVar, View.OnFocusChangeListener onFocusChangeListener) {
        this.f6264M = lVar;
        this.f6263L = onFocusChangeListener;
    }
}
