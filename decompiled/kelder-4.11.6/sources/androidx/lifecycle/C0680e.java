package androidx.lifecycle;

import java.util.HashMap;

/* renamed from: androidx.lifecycle.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0680e implements InterfaceC0693s {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f6177S;

    /* renamed from: T, reason: collision with root package name */
    public final Object f6178T;

    public /* synthetic */ C0680e(int i5, Object obj) {
        this.f6177S = i5;
        this.f6178T = obj;
    }

    @Override // androidx.lifecycle.InterfaceC0693s
    public final void c(InterfaceC0695u interfaceC0695u, EnumC0689n enumC0689n) {
        switch (this.f6177S) {
            case 0:
                new HashMap();
                InterfaceC0684i[] interfaceC0684iArr = (InterfaceC0684i[]) this.f6178T;
                if (interfaceC0684iArr.length > 0) {
                    InterfaceC0684i interfaceC0684i = interfaceC0684iArr[0];
                    throw null;
                }
                if (interfaceC0684iArr.length <= 0) {
                    return;
                }
                InterfaceC0684i interfaceC0684i2 = interfaceC0684iArr[0];
                throw null;
            default:
                if (enumC0689n == EnumC0689n.ON_CREATE) {
                    interfaceC0695u.getLifecycle().b(this);
                    ((U) this.f6178T).b();
                    return;
                } else {
                    throw new IllegalStateException(("Next event must be ON_CREATE, it was " + enumC0689n).toString());
                }
        }
    }
}
