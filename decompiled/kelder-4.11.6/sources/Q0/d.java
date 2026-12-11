package Q0;

import B.B0;
import androidx.lifecycle.InterfaceC0695u;
import androidx.lifecycle.d0;
import h0.C1440k;
import java.io.PrintWriter;

/* loaded from: classes.dex */
public final class d extends a {

    /* renamed from: a, reason: collision with root package name */
    public final Object f2934a;

    /* renamed from: b, reason: collision with root package name */
    public final c f2935b;

    public d(InterfaceC0695u interfaceC0695u, d0 d0Var) {
        this.f2934a = interfaceC0695u;
        B0 b02 = new B0(d0Var, c.f2932e);
        String canonicalName = c.class.getCanonicalName();
        if (canonicalName == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        this.f2935b = (c) b02.l(c.class, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(canonicalName));
    }

    public final void b(String str, PrintWriter printWriter) {
        C1440k c1440k = this.f2935b.f2933d;
        if (c1440k.f9902U > 0) {
            printWriter.print(str);
            printWriter.println("Loaders:");
            if (c1440k.f9902U <= 0) {
                return;
            }
            if (c1440k.f9901T[0] != null) {
                throw new ClassCastException();
            }
            printWriter.print(str);
            printWriter.print("  #");
            printWriter.print(c1440k.f9900S[0]);
            printWriter.print(": ");
            throw null;
        }
    }

    public final String toString() {
        int lastIndexOf;
        StringBuilder sb = new StringBuilder(128);
        sb.append("LoaderManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        Object obj = this.f2934a;
        String simpleName = obj.getClass().getSimpleName();
        if (simpleName.length() <= 0 && (lastIndexOf = (simpleName = obj.getClass().getName()).lastIndexOf(46)) > 0) {
            simpleName = simpleName.substring(lastIndexOf + 1);
        }
        sb.append(simpleName);
        sb.append('{');
        sb.append(Integer.toHexString(System.identityHashCode(obj)));
        sb.append("}}");
        return sb.toString();
    }
}
