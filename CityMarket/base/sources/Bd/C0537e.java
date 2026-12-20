package Bd;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import p174kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import p174kotlin.reflect.jvm.internal.impl.types.C3040c0;
import p174kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import p174kotlin.reflect.jvm.internal.impl.types.Variance;
import p394yd.InterfaceC3364b;
import p394yd.f0;

/* JADX INFO: renamed from: Bd.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C0537e implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC0540h f745a;

    public C0537e(AbstractC0540h abstractC0540h) {
        this.f745a = abstractC0540h;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        p174kotlin.reflect.jvm.internal.impl.descriptors.b bVarB;
        TypeSubstitutor typeSubstitutor;
        W w10;
        Q qH;
        List list;
        p174kotlin.reflect.j<Object>[] jVarArr = AbstractC0540h.f748i;
        AbstractC0540h typeAliasDescriptor = this.f745a;
        typeAliasDescriptor.getClass();
        p078ee.H h10 = (p078ee.H) typeAliasDescriptor;
        InterfaceC3364b interfaceC3364bT = h10.t();
        if (interfaceC3364bT == null) {
            return EmptyList.f31207a;
        }
        Collection<p174kotlin.reflect.jvm.internal.impl.descriptors.b> collectionM = interfaceC3364bT.m();
        Intrinsics.checkNotNullExpressionValue(collectionM, "getConstructors(...)");
        ArrayList arrayList = new ArrayList();
        for (p174kotlin.reflect.jvm.internal.impl.descriptors.b constructor : collectionM) {
            W.a aVar = W.f714I;
            Intrinsics.c(constructor);
            aVar.getClass();
            p174kotlin.reflect.jvm.internal.impl.storage.n storageManager = typeAliasDescriptor.f749e;
            Intrinsics.checkNotNullParameter(storageManager, "storageManager");
            Intrinsics.checkNotNullParameter(typeAliasDescriptor, "typeAliasDescriptor");
            Intrinsics.checkNotNullParameter(constructor, "constructor");
            W w11 = null;
            TypeSubstitutor typeSubstitutorD = h10.t() == null ? null : TypeSubstitutor.d(h10.W());
            if (typeSubstitutorD != null && (bVarB = constructor.b(typeSubstitutorD)) != null) {
                p409zd.g annotations = constructor.getAnnotations();
                CallableMemberDescriptor.Kind kindF = constructor.f();
                Intrinsics.checkNotNullExpressionValue(kindF, "getKind(...)");
                p394yd.T tJ = typeAliasDescriptor.j();
                Intrinsics.checkNotNullExpressionValue(tJ, "getSource(...)");
                TypeSubstitutor typeSubstitutor2 = typeSubstitutorD;
                W w12 = new W(storageManager, typeAliasDescriptor, bVarB, null, annotations, kindF, tJ, null);
                List<f0> listH = constructor.h();
                if (listH == null) {
                    AbstractC0555x.H(28);
                    throw null;
                }
                ArrayList arrayListM0 = AbstractC0555x.M0(w12, listH, typeSubstitutor2, false, false, null);
                if (arrayListM0 != null) {
                    p174kotlin.reflect.jvm.internal.impl.types.Y yB = p174kotlin.reflect.jvm.internal.impl.types.J.b(bVarB.getReturnType().P0());
                    p174kotlin.reflect.jvm.internal.impl.types.Y yU = h10.u();
                    Intrinsics.checkNotNullExpressionValue(yU, "getDefaultType(...)");
                    p174kotlin.reflect.jvm.internal.impl.types.Y yC = C3040c0.c(yB, yU);
                    p394yd.P pF0 = constructor.f0();
                    if (pF0 != null) {
                        typeSubstitutor = typeSubstitutor2;
                        p174kotlin.reflect.jvm.internal.impl.types.P pH = typeSubstitutor.h(Variance.INVARIANT, pF0.getType());
                        p409zd.g.f38359k3.getClass();
                        w10 = w12;
                        qH = Td.h.h(w10, pH, zd.g.a.f38361b);
                    } else {
                        typeSubstitutor = typeSubstitutor2;
                        w10 = w12;
                        qH = null;
                    }
                    InterfaceC3364b interfaceC3364bT2 = h10.t();
                    if (interfaceC3364bT2 != null) {
                        List<p394yd.P> listR0 = constructor.r0();
                        Intrinsics.checkNotNullExpressionValue(listR0, "getContextReceiverParameters(...)");
                        List<p394yd.P> list2 = listR0;
                        ArrayList arrayList2 = new ArrayList(p174kotlin.collections.q.m(list2, 10));
                        int i10 = 0;
                        for (Iterator it = list2.iterator(); it.hasNext(); it = it) {
                            Object next = it.next();
                            int i11 = i10 + 1;
                            if (i10 < 0) {
                                p174kotlin.collections.p.l();
                                throw null;
                            }
                            p394yd.P p10 = (p394yd.P) next;
                            p174kotlin.reflect.jvm.internal.impl.types.P pH2 = typeSubstitutor.h(Variance.INVARIANT, p10.getType());
                            p014ae.g value = p10.getValue();
                            Intrinsics.d(value, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.scopes.receivers.ImplicitContextReceiver");
                            p174kotlin.reflect.jvm.internal.impl.name.f fVarA = ((p014ae.f) value).a();
                            p409zd.g.f38359k3.getClass();
                            zd.g.a.C0515a c0515a = zd.g.a.f38361b;
                            if (c0515a == null) {
                                Td.h.a(35);
                                throw null;
                            }
                            arrayList2.add(new Q(interfaceC3364bT2, new p014ae.b(interfaceC3364bT2, pH2, fVarA, null), c0515a, p174kotlin.reflect.jvm.internal.impl.name.g.a(i10)));
                            i10 = i11;
                        }
                        list = arrayList2;
                    } else {
                        list = EmptyList.f31207a;
                    }
                    w10.N0(qH, null, list, typeAliasDescriptor.v(), arrayListM0, yC, Modality.FINAL, typeAliasDescriptor.f750f);
                    w11 = w10;
                }
            }
            if (w11 != null) {
                arrayList.add(w11);
            }
        }
        return arrayList;
    }
}
