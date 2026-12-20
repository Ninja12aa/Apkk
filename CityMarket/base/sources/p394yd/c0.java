package p394yd;

import Wd.b;
import Wd.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p093fe.i;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.EmptyList;
import p174kotlin.collections.q;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.descriptors.a;
import p174kotlin.reflect.jvm.internal.impl.types.Y;
import p174kotlin.reflect.jvm.internal.impl.types.p0;
import p174kotlin.reflect.jvm.internal.impl.types.w0;
import p174kotlin.sequences.Sequence;
import p252pe.p;
import p252pe.t;
import p252pe.u;

/* JADX INFO: compiled from: typeParameterUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class c0 {
    public static final L a(Y y10, InterfaceC3367e interfaceC3367e, int i10) {
        if (interfaceC3367e == null || i.f(interfaceC3367e)) {
            return null;
        }
        int size = interfaceC3367e.v().size() + i10;
        if (interfaceC3367e.M()) {
            List<w0> listSubList = y10.K0().subList(i10, size);
            InterfaceC3369g interfaceC3369gE = interfaceC3367e.e();
            return new L(interfaceC3367e, listSubList, a(y10, interfaceC3369gE instanceof InterfaceC3367e ? (InterfaceC3367e) interfaceC3369gE : null, size));
        }
        if (size != y10.K0().size()) {
            Td.i.o(interfaceC3367e);
        }
        return new L(interfaceC3367e, y10.K0().subList(i10, y10.K0().size()), null);
    }

    @NotNull
    public static final List<Y> b(@NotNull InterfaceC3367e interfaceC3367e) {
        List<Y> parameters;
        Object next;
        p0 p0VarK;
        Intrinsics.checkNotNullParameter(interfaceC3367e, "<this>");
        List<Y> listV = interfaceC3367e.v();
        Intrinsics.checkNotNullExpressionValue(listV, "getDeclaredTypeParameters(...)");
        if (!interfaceC3367e.M() && !(interfaceC3367e.e() instanceof a)) {
            return listV;
        }
        int i10 = e.f9182a;
        Intrinsics.checkNotNullParameter(interfaceC3367e, "<this>");
        Intrinsics.checkNotNullParameter(interfaceC3367e, "<this>");
        b bVar = b.f9179a;
        Sequence sequenceG = t.g(p.d(interfaceC3367e, bVar), 1);
        Z predicate = Z.f38021a;
        Intrinsics.checkNotNullParameter(sequenceG, "<this>");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        List listM = t.m(t.j(t.h(new u(sequenceG, predicate), a0.f38025a), b0.f38026a));
        Intrinsics.checkNotNullParameter(interfaceC3367e, "<this>");
        Intrinsics.checkNotNullParameter(interfaceC3367e, "<this>");
        Iterator it = t.g(p.d(interfaceC3367e, bVar), 1).iterator();
        do {
            parameters = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!(next instanceof InterfaceC3364b));
        InterfaceC3364b interfaceC3364b = (InterfaceC3364b) next;
        if (interfaceC3364b != null && (p0VarK = interfaceC3364b.k()) != null) {
            parameters = p0VarK.getParameters();
        }
        if (parameters == null) {
            parameters = EmptyList.f31207a;
        }
        if (listM.isEmpty() && parameters.isEmpty()) {
            List<Y> listV2 = interfaceC3367e.v();
            Intrinsics.checkNotNullExpressionValue(listV2, "getDeclaredTypeParameters(...)");
            return listV2;
        }
        ArrayList<Y> arrayListV = CollectionsKt.V(parameters, listM);
        ArrayList arrayList = new ArrayList(q.m(arrayListV, 10));
        for (Y y10 : arrayListV) {
            Intrinsics.c(y10);
            arrayList.add(new C3363a(y10, interfaceC3367e, listV.size()));
        }
        return CollectionsKt.V(arrayList, listV);
    }
}
