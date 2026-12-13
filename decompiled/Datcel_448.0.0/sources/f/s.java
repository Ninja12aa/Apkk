package f;

import O6.C0207h;
import androidx.lifecycle.AbstractC0404o;
import androidx.lifecycle.EnumC0402m;
import androidx.lifecycle.InterfaceC0408t;

/* loaded from: classes.dex */
public final class s implements androidx.lifecycle.r, b {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC0404o f11901a;

    /* renamed from: b, reason: collision with root package name */
    public final C0207h f11902b;

    /* renamed from: c, reason: collision with root package name */
    public t f11903c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f11904d;

    public s(v vVar, AbstractC0404o abstractC0404o, C0207h onBackPressedCallback) {
        kotlin.jvm.internal.k.f(onBackPressedCallback, "onBackPressedCallback");
        this.f11904d = vVar;
        this.f11901a = abstractC0404o;
        this.f11902b = onBackPressedCallback;
        abstractC0404o.a(this);
    }

    @Override // f.b
    public final void cancel() {
        this.f11901a.b(this);
        this.f11902b.f5088b.remove(this);
        t tVar = this.f11903c;
        if (tVar != null) {
            tVar.cancel();
        }
        this.f11903c = null;
    }

    @Override // androidx.lifecycle.r
    public final void d(InterfaceC0408t interfaceC0408t, EnumC0402m enumC0402m) {
        if (enumC0402m != EnumC0402m.ON_START) {
            if (enumC0402m != EnumC0402m.ON_STOP) {
                if (enumC0402m == EnumC0402m.ON_DESTROY) {
                    cancel();
                    return;
                }
                return;
            } else {
                t tVar = this.f11903c;
                if (tVar != null) {
                    tVar.cancel();
                    return;
                }
                return;
            }
        }
        v vVar = this.f11904d;
        vVar.getClass();
        C0207h onBackPressedCallback = this.f11902b;
        kotlin.jvm.internal.k.f(onBackPressedCallback, "onBackPressedCallback");
        vVar.f11909b.addLast(onBackPressedCallback);
        t tVar2 = new t(vVar, onBackPressedCallback);
        onBackPressedCallback.f5088b.add(tVar2);
        vVar.e();
        onBackPressedCallback.f5089c = new u(0, vVar, v.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, 1);
        this.f11903c = tVar2;
    }
}
