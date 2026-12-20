package p174kotlin.reflect.jvm.internal.impl.builtins.jvm;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.j;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p220ne.b;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3366d;

/* JADX INFO: loaded from: classes3.dex */
public class s implements b.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final JvmBuiltInsCustomizer f31563a;

    public s(JvmBuiltInsCustomizer jvmBuiltInsCustomizer) {
        this.f31563a = jvmBuiltInsCustomizer;
    }

    @Override // ne.b.c
    public final Iterable a(Object obj) {
        j<Object>[] jVarArr = JvmBuiltInsCustomizer.f31504i;
        Collection<P> collectionN = ((InterfaceC3364b) obj).k().n();
        Intrinsics.checkNotNullExpressionValue(collectionN, "getSupertypes(...)");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = collectionN.iterator();
        while (it.hasNext()) {
            InterfaceC3366d interfaceC3366dQ = ((P) it.next()).M0().q();
            InterfaceC3364b interfaceC3364bF = null;
            InterfaceC3366d interfaceC3366dG0 = interfaceC3366dQ != null ? interfaceC3366dQ.G0() : null;
            InterfaceC3364b interfaceC3364b = interfaceC3366dG0 instanceof InterfaceC3364b ? (InterfaceC3364b) interfaceC3366dG0 : null;
            if (interfaceC3364b != null && (interfaceC3364bF = this.f31563a.f(interfaceC3364b)) == null) {
                interfaceC3364bF = interfaceC3364b;
            }
            if (interfaceC3364bF != null) {
                arrayList.add(interfaceC3364bF);
            }
        }
        return arrayList;
    }
}
