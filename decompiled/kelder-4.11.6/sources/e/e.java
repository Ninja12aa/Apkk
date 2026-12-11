package e;

import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.EnumC0689n;
import androidx.lifecycle.InterfaceC0693s;
import androidx.lifecycle.InterfaceC0695u;
import w0.C1826k;
import w0.InterfaceC1827l;

/* loaded from: classes.dex */
public final /* synthetic */ class e implements InterfaceC0693s {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f8470S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ Object f8471T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ Object f8472U;

    public /* synthetic */ e(int i5, Object obj, Object obj2) {
        this.f8470S = i5;
        this.f8471T = obj;
        this.f8472U = obj2;
    }

    @Override // androidx.lifecycle.InterfaceC0693s
    public final void c(InterfaceC0695u interfaceC0695u, EnumC0689n enumC0689n) {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        switch (this.f8470S) {
            case 0:
                if (enumC0689n == EnumC0689n.ON_CREATE) {
                    onBackInvokedDispatcher = ((m) this.f8472U).getOnBackInvokedDispatcher();
                    kotlin.jvm.internal.l.e(onBackInvokedDispatcher, "getOnBackInvokedDispatcher(...)");
                    ((w) this.f8471T).c(onBackInvokedDispatcher);
                    break;
                }
                break;
            default:
                EnumC0689n enumC0689n2 = EnumC0689n.ON_DESTROY;
                C1826k c1826k = (C1826k) this.f8471T;
                if (enumC0689n != enumC0689n2) {
                    c1826k.getClass();
                    break;
                } else {
                    c1826k.b((InterfaceC1827l) this.f8472U);
                    break;
                }
        }
    }
}
