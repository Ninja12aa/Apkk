package q;

import android.view.ViewTreeObserver;
import android.widget.PopupWindow;
import p.ViewTreeObserverOnGlobalLayoutListenerC1052d;

/* loaded from: classes.dex */
public final class K implements PopupWindow.OnDismissListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewTreeObserverOnGlobalLayoutListenerC1052d f15165a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ L f15166b;

    public K(L l, ViewTreeObserverOnGlobalLayoutListenerC1052d viewTreeObserverOnGlobalLayoutListenerC1052d) {
        this.f15166b = l;
        this.f15165a = viewTreeObserverOnGlobalLayoutListenerC1052d;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        ViewTreeObserver viewTreeObserver = this.f15166b.f15171T.getViewTreeObserver();
        if (viewTreeObserver != null) {
            viewTreeObserver.removeGlobalOnLayoutListener(this.f15165a);
        }
    }
}
