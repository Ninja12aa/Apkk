package f;

import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.EnumC0402m;
import androidx.lifecycle.InterfaceC0408t;

/* loaded from: classes.dex */
public final /* synthetic */ class e implements androidx.lifecycle.r {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v f11846a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l f11847b;

    public /* synthetic */ e(v vVar, l lVar) {
        this.f11846a = vVar;
        this.f11847b = lVar;
    }

    @Override // androidx.lifecycle.r
    public final void d(InterfaceC0408t interfaceC0408t, EnumC0402m enumC0402m) {
        if (enumC0402m == EnumC0402m.ON_CREATE) {
            OnBackInvokedDispatcher a2 = Q.a.a(this.f11847b);
            v vVar = this.f11846a;
            vVar.f11912e = a2;
            vVar.d(vVar.f11914g);
        }
    }
}
