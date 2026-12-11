package androidx.fragment.app;

import android.util.Log;
import android.view.View;
import androidx.lifecycle.InterfaceC0695u;

/* renamed from: androidx.fragment.app.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0669t implements androidx.lifecycle.F {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DialogInterfaceOnCancelListenerC0671v f6074a;

    public C0669t(DialogInterfaceOnCancelListenerC0671v dialogInterfaceOnCancelListenerC0671v) {
        this.f6074a = dialogInterfaceOnCancelListenerC0671v;
    }

    @Override // androidx.lifecycle.F
    public final void a(Object obj) {
        if (((InterfaceC0695u) obj) != null) {
            DialogInterfaceOnCancelListenerC0671v dialogInterfaceOnCancelListenerC0671v = this.f6074a;
            if (dialogInterfaceOnCancelListenerC0671v.f6086X) {
                View requireView = dialogInterfaceOnCancelListenerC0671v.requireView();
                if (requireView.getParent() != null) {
                    throw new IllegalStateException("DialogFragment can not be attached to a container view");
                }
                if (dialogInterfaceOnCancelListenerC0671v.f6090b0 != null) {
                    if (j0.J(3)) {
                        Log.d("FragmentManager", "DialogFragment " + this + " setting the content view on " + dialogInterfaceOnCancelListenerC0671v.f6090b0);
                    }
                    dialogInterfaceOnCancelListenerC0671v.f6090b0.setContentView(requireView);
                }
            }
        }
    }
}
