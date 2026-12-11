package e;

import android.view.View;
import android.view.Window;
import androidx.fragment.app.M;
import androidx.lifecycle.EnumC0689n;
import androidx.lifecycle.InterfaceC0693s;
import androidx.lifecycle.InterfaceC0695u;

/* loaded from: classes.dex */
public final /* synthetic */ class f implements InterfaceC0693s {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f8473S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ Object f8474T;

    public /* synthetic */ f(int i5, Object obj) {
        this.f8473S = i5;
        this.f8474T = obj;
    }

    @Override // androidx.lifecycle.InterfaceC0693s
    public final void c(InterfaceC0695u interfaceC0695u, EnumC0689n enumC0689n) {
        Window window;
        View peekDecorView;
        switch (this.f8473S) {
            case 0:
                if (enumC0689n == EnumC0689n.ON_STOP && (window = ((M) this.f8474T).getWindow()) != null && (peekDecorView = window.peekDecorView()) != null) {
                    peekDecorView.cancelPendingInputEvents();
                    break;
                }
                break;
            case 1:
                m.c((M) this.f8474T, interfaceC0695u, enumC0689n);
                break;
            default:
                b1.e this$0 = (b1.e) this.f8474T;
                kotlin.jvm.internal.l.f(this$0, "this$0");
                if (enumC0689n != EnumC0689n.ON_START) {
                    if (enumC0689n == EnumC0689n.ON_STOP) {
                        this$0.f6336f = false;
                        break;
                    }
                } else {
                    this$0.f6336f = true;
                    break;
                }
                break;
        }
    }
}
