package e;

import androidx.lifecycle.AbstractC0691p;
import androidx.lifecycle.EnumC0689n;
import androidx.lifecycle.InterfaceC0693s;
import androidx.lifecycle.InterfaceC0695u;

/* loaded from: classes.dex */
public final class v implements InterfaceC0693s, AutoCloseable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ q f8506S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ AbstractC0691p f8507T;

    public v(q qVar, w wVar, AbstractC0691p abstractC0691p) {
        this.f8506S = qVar;
        this.f8507T = abstractC0691p;
    }

    @Override // androidx.lifecycle.InterfaceC0693s
    public final void c(InterfaceC0695u interfaceC0695u, EnumC0689n enumC0689n) {
        EnumC0689n enumC0689n2 = EnumC0689n.ON_START;
        q qVar = this.f8506S;
        if (enumC0689n == enumC0689n2) {
            qVar.b(true);
        } else if (enumC0689n == EnumC0689n.ON_STOP) {
            qVar.b(false);
        }
        if (enumC0689n == EnumC0689n.ON_DESTROY) {
            qVar.a();
            this.f8507T.b(this);
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.f8507T.b(this);
    }
}
