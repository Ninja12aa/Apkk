package m;

import android.view.View;
import android.view.ViewTreeObserver;

/* renamed from: m.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ViewOnAttachStateChangeListenerC1565d implements View.OnAttachStateChangeListener {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f10750S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ AbstractC1572k f10751T;

    public /* synthetic */ ViewOnAttachStateChangeListenerC1565d(AbstractC1572k abstractC1572k, int i5) {
        this.f10750S = i5;
        this.f10751T = abstractC1572k;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        int i5 = this.f10750S;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        switch (this.f10750S) {
            case 0:
                ViewOnKeyListenerC1567f viewOnKeyListenerC1567f = (ViewOnKeyListenerC1567f) this.f10751T;
                ViewTreeObserver viewTreeObserver = viewOnKeyListenerC1567f.p0;
                if (viewTreeObserver != null) {
                    if (!viewTreeObserver.isAlive()) {
                        viewOnKeyListenerC1567f.p0 = view.getViewTreeObserver();
                    }
                    viewOnKeyListenerC1567f.p0.removeGlobalOnLayoutListener(viewOnKeyListenerC1567f.f10762a0);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
            default:
                r rVar = (r) this.f10751T;
                ViewTreeObserver viewTreeObserver2 = rVar.f10855g0;
                if (viewTreeObserver2 != null) {
                    if (!viewTreeObserver2.isAlive()) {
                        rVar.f10855g0 = view.getViewTreeObserver();
                    }
                    rVar.f10855g0.removeGlobalOnLayoutListener(rVar.f10849a0);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
        }
    }

    private final void a(View view) {
    }

    private final void b(View view) {
    }
}
