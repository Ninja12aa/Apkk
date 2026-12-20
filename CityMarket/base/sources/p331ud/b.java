package p331ud;

import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.J;
import p174kotlin.reflect.c;
import p174kotlin.reflect.e;
import p174kotlin.reflect.jvm.internal.S0;
import p174kotlin.reflect.jvm.internal.W0;
import p174kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import p174kotlin.reflect.n;
import p174kotlin.reflect.o;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3366d;

/* JADX INFO: compiled from: KTypesJvm.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class b {
    @NotNull
    public static final c<?> a(@NotNull e eVar) {
        Object obj;
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        if (eVar instanceof c) {
            return (c) eVar;
        }
        if (!(eVar instanceof o)) {
            throw new W0("Cannot calculate JVM erasure for type: " + eVar);
        }
        List<n> upperBounds = ((o) eVar).getUpperBounds();
        Iterator<T> it = upperBounds.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            n nVar = (n) next;
            Intrinsics.d(nVar, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KTypeImpl");
            InterfaceC3366d interfaceC3366dQ = ((S0) nVar).f31356a.M0().q();
            InterfaceC3364b interfaceC3364b = interfaceC3366dQ instanceof InterfaceC3364b ? (InterfaceC3364b) interfaceC3366dQ : null;
            if (interfaceC3364b != null && interfaceC3364b.f() != ClassKind.INTERFACE && interfaceC3364b.f() != ClassKind.ANNOTATION_CLASS) {
                obj = next;
                break;
            }
        }
        n nVar2 = (n) obj;
        if (nVar2 == null) {
            nVar2 = (n) CollectionsKt.firstOrNull(upperBounds);
        }
        return nVar2 != null ? b(nVar2) : J.f31221a.b(Object.class);
    }

    @NotNull
    public static final c<?> b(@NotNull n nVar) {
        Intrinsics.checkNotNullParameter(nVar, "<this>");
        e f31233a = nVar.getF31233a();
        if (f31233a != null) {
            return a(f31233a);
        }
        throw new W0("Cannot calculate JVM erasure for type: " + nVar);
    }
}
