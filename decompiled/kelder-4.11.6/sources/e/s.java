package e;

import androidx.lifecycle.InterfaceC0695u;

/* loaded from: classes.dex */
public final class s extends S0.e {

    /* renamed from: a, reason: collision with root package name */
    public final r f8500a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC0695u f8501b;

    public s(InterfaceC0695u interfaceC0695u, r callback) {
        kotlin.jvm.internal.l.f(callback, "callback");
        this.f8500a = callback;
        this.f8501b = interfaceC0695u;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return kotlin.jvm.internal.l.a(this.f8500a, sVar.f8500a) && kotlin.jvm.internal.l.a(this.f8501b, sVar.f8501b);
    }

    public final int hashCode() {
        int hashCode = this.f8500a.hashCode() * 31;
        InterfaceC0695u interfaceC0695u = this.f8501b;
        return hashCode + (interfaceC0695u == null ? 0 : interfaceC0695u.hashCode());
    }

    public final String toString() {
        return "OnBackPressedCallbackInfo(callback=" + this.f8500a + ", owner=" + this.f8501b + ')';
    }
}
