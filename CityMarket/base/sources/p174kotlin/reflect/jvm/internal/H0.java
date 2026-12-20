package p174kotlin.reflect.jvm.internal;

import B.l;
import androidx.datastore.preferences.protobuf.C1443e;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.TreeMap;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.name.f;
import p174kotlin.text.MatchResult;
import p174kotlin.text.MatcherMatchResult;
import p394yd.AbstractC3377o;
import p394yd.M;

/* JADX INFO: loaded from: classes3.dex */
public class H0 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final I0 f31302a;

    public H0(I0 i10) {
        this.f31302a = i10;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        I0 i10 = this.f31302a;
        KDeclarationContainerImpl kDeclarationContainerImpl = i10.f31305g;
        kDeclarationContainerImpl.getClass();
        String name = i10.f31306h;
        Intrinsics.checkNotNullParameter(name, "name");
        String signature = i10.f31307i;
        Intrinsics.checkNotNullParameter(signature, "signature");
        MatcherMatchResult matcherMatchResultB = KDeclarationContainerImpl.f31325c.b(signature);
        if (matcherMatchResultB != null) {
            String str = new MatchResult.a(matcherMatchResultB).f32939a.a().get(1);
            M mX = kDeclarationContainerImpl.x(Integer.parseInt(str));
            if (mX != null) {
                return mX;
            }
            StringBuilder sbQ = C1443e.q("Local property #", str, " not found in ");
            sbQ.append(kDeclarationContainerImpl.k());
            throw new W0(sbQ.toString());
        }
        f fVarJ = f.j(name);
        Intrinsics.checkNotNullExpressionValue(fVarJ, "identifier(...)");
        Collection<M> collectionA = kDeclarationContainerImpl.A(fVarJ);
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionA) {
            d1.f31445a.getClass();
            if (Intrinsics.a(d1.b((M) obj).getF32887f(), signature)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            StringBuilder sbM = l.m("Property '", name, "' (JVM signature: ", signature, ") not resolved in ");
            sbM.append(kDeclarationContainerImpl);
            throw new W0(sbM.toString());
        }
        if (arrayList.size() == 1) {
            return (M) CollectionsKt.Z(arrayList);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj2 : arrayList) {
            AbstractC3377o visibility = ((M) obj2).getVisibility();
            Object arrayList2 = linkedHashMap.get(visibility);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(visibility, arrayList2);
            }
            ((List) arrayList2).add(obj2);
        }
        C2988a0 comparator = new C2988a0(Z.f31392a);
        Intrinsics.checkNotNullParameter(linkedHashMap, "<this>");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        TreeMap treeMap = new TreeMap(comparator);
        treeMap.putAll(linkedHashMap);
        Collection collectionValues = treeMap.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        List list = (List) CollectionsKt.O(collectionValues);
        if (list.size() == 1) {
            return (M) CollectionsKt.I(list);
        }
        f fVarJ2 = f.j(name);
        Intrinsics.checkNotNullExpressionValue(fVarJ2, "identifier(...)");
        String strN = CollectionsKt.N(kDeclarationContainerImpl.A(fVarJ2), "\n", null, null, 0, C2990b0.f31395a, 30);
        StringBuilder sbM2 = l.m("Property '", name, "' (JVM signature: ", signature, ") not resolved in ");
        sbM2.append(kDeclarationContainerImpl);
        sbM2.append(':');
        sbM2.append(strN.length() == 0 ? " no members found" : "\n".concat(strN));
        throw new W0(sbM2.toString());
    }
}
