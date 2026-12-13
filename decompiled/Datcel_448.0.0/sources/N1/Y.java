package N1;

import U.C0277b;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class Y extends C0277b {

    /* renamed from: d, reason: collision with root package name */
    public final Z f4508d;

    /* renamed from: e, reason: collision with root package name */
    public final WeakHashMap f4509e = new WeakHashMap();

    public Y(Z z8) {
        this.f4508d = z8;
    }

    @Override // U.C0277b
    public final boolean a(View view, AccessibilityEvent accessibilityEvent) {
        C0277b c0277b = (C0277b) this.f4509e.get(view);
        return c0277b != null ? c0277b.a(view, accessibilityEvent) : this.f6665a.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    @Override // U.C0277b
    public final D0.n b(View view) {
        C0277b c0277b = (C0277b) this.f4509e.get(view);
        return c0277b != null ? c0277b.b(view) : super.b(view);
    }

    @Override // U.C0277b
    public final void c(View view, AccessibilityEvent accessibilityEvent) {
        C0277b c0277b = (C0277b) this.f4509e.get(view);
        if (c0277b != null) {
            c0277b.c(view, accessibilityEvent);
        } else {
            super.c(view, accessibilityEvent);
        }
    }

    @Override // U.C0277b
    public final void d(View view, V.g gVar) {
        Z z8 = this.f4508d;
        boolean K8 = z8.f4510d.K();
        View.AccessibilityDelegate accessibilityDelegate = this.f6665a;
        AccessibilityNodeInfo accessibilityNodeInfo = gVar.f6901a;
        if (!K8) {
            RecyclerView recyclerView = z8.f4510d;
            if (recyclerView.getLayoutManager() != null) {
                recyclerView.getLayoutManager().T(view, gVar);
                C0277b c0277b = (C0277b) this.f4509e.get(view);
                if (c0277b != null) {
                    c0277b.d(view, gVar);
                    return;
                } else {
                    accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                    return;
                }
            }
        }
        accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
    }

    @Override // U.C0277b
    public final void e(View view, AccessibilityEvent accessibilityEvent) {
        C0277b c0277b = (C0277b) this.f4509e.get(view);
        if (c0277b != null) {
            c0277b.e(view, accessibilityEvent);
        } else {
            super.e(view, accessibilityEvent);
        }
    }

    @Override // U.C0277b
    public final boolean f(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        C0277b c0277b = (C0277b) this.f4509e.get(viewGroup);
        return c0277b != null ? c0277b.f(viewGroup, view, accessibilityEvent) : this.f6665a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    @Override // U.C0277b
    public final boolean g(View view, int i9, Bundle bundle) {
        Z z8 = this.f4508d;
        if (!z8.f4510d.K()) {
            RecyclerView recyclerView = z8.f4510d;
            if (recyclerView.getLayoutManager() != null) {
                C0277b c0277b = (C0277b) this.f4509e.get(view);
                if (c0277b != null) {
                    if (c0277b.g(view, i9, bundle)) {
                        return true;
                    }
                } else if (super.g(view, i9, bundle)) {
                    return true;
                }
                O o8 = recyclerView.getLayoutManager().f4434b.f9232b;
                return false;
            }
        }
        return super.g(view, i9, bundle);
    }

    @Override // U.C0277b
    public final void h(View view, int i9) {
        C0277b c0277b = (C0277b) this.f4509e.get(view);
        if (c0277b != null) {
            c0277b.h(view, i9);
        } else {
            super.h(view, i9);
        }
    }

    @Override // U.C0277b
    public final void i(View view, AccessibilityEvent accessibilityEvent) {
        C0277b c0277b = (C0277b) this.f4509e.get(view);
        if (c0277b != null) {
            c0277b.i(view, accessibilityEvent);
        } else {
            super.i(view, accessibilityEvent);
        }
    }
}
