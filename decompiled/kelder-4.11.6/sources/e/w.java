package e;

import X2.AbstractC0317s;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.AbstractC0691p;
import androidx.lifecycle.C0697w;
import androidx.lifecycle.EnumC0690o;
import androidx.lifecycle.InterfaceC0695u;

/* loaded from: classes.dex */
public final class w {

    /* renamed from: a, reason: collision with root package name */
    public final Runnable f8508a;

    /* renamed from: b, reason: collision with root package name */
    public final F4.l f8509b = AbstractC0317s.b(new t(0, this));

    public w(Runnable runnable) {
        this.f8508a = runnable;
    }

    public final void a(InterfaceC0695u interfaceC0695u, r onBackPressedCallback) {
        kotlin.jvm.internal.l.f(onBackPressedCallback, "onBackPressedCallback");
        AbstractC0691p lifecycle = interfaceC0695u.getLifecycle();
        if (((C0697w) lifecycle).f6195c == EnumC0690o.f6184S) {
            return;
        }
        q createNavigationEventHandler$activity = onBackPressedCallback.createNavigationEventHandler$activity(new s(interfaceC0695u, onBackPressedCallback));
        createNavigationEventHandler$activity.b(false);
        S0.c cVar = b().f8504c;
        cVar.getClass();
        if (cVar.f3010c.add(createNavigationEventHandler$activity)) {
            S0.g gVar = cVar.f3009b;
            gVar.getClass();
            if (createNavigationEventHandler$activity.f8497e != null) {
                throw new IllegalArgumentException(("Handler '" + createNavigationEventHandler$activity + "' is already registered with a dispatcher").toString());
            }
            gVar.f3020e.addFirst(createNavigationEventHandler$activity);
            createNavigationEventHandler$activity.f8497e = cVar;
            gVar.b();
        }
        v vVar = new v(createNavigationEventHandler$activity, this, lifecycle);
        lifecycle.a(vVar);
        onBackPressedCallback.addCloseable$activity(vVar);
    }

    public final u b() {
        return (u) this.f8509b.getValue();
    }

    public final void c(OnBackInvokedDispatcher onBackInvokedDispatcher) {
        b().f8504c.b(new S0.k(onBackInvokedDispatcher, 0), 1);
        b().f8504c.b(new S0.k(onBackInvokedDispatcher, 1000000), 0);
    }
}
