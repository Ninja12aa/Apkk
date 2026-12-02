package B0;

import android.util.Log;
import android.view.View;
import androidx.lifecycle.InterfaceC0722u;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: B0.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0055s implements androidx.lifecycle.E {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DialogInterfaceOnCancelListenerC0057u f615a;

    public C0055s(DialogInterfaceOnCancelListenerC0057u dialogInterfaceOnCancelListenerC0057u) {
        this.f615a = dialogInterfaceOnCancelListenerC0057u;
    }

    @Override // androidx.lifecycle.E
    public final void a(Object obj) {
        if (((InterfaceC0722u) obj) != null) {
            DialogInterfaceOnCancelListenerC0057u dialogInterfaceOnCancelListenerC0057u = this.f615a;
            if (dialogInterfaceOnCancelListenerC0057u.U0) {
                View O6 = dialogInterfaceOnCancelListenerC0057u.O();
                if (O6.getParent() == null) {
                    if (dialogInterfaceOnCancelListenerC0057u.f626Y0 != null) {
                        if (Y.K(3)) {
                            Log.d("FragmentManager", "DialogFragment " + this + " setting the content view on " + dialogInterfaceOnCancelListenerC0057u.f626Y0);
                        }
                        dialogInterfaceOnCancelListenerC0057u.f626Y0.setContentView(O6);
                        return;
                    }
                    return;
                }
                throw new IllegalStateException("DialogFragment can not be attached to a container view");
            }
        }
    }
}
