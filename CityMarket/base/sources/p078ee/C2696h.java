package p078ee;

import Qd.c;
import Qd.g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p046ce.C1516o;
import p046ce.K;
import p125he.f;
import p174kotlin.Pair;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.q;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.descriptors.b;
import p174kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Class;
import p174kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type;
import p174kotlin.reflect.jvm.internal.impl.types.Y;
import p394yd.C3386y;
import p394yd.f0;
import p394yd.r;

/* JADX INFO: renamed from: ee.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2696h implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f27052a;

    public C2696h(n nVar) {
        this.f27052a = nVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.List<kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type>] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v9, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v0, types: [ee.s, java.lang.Object] */
    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object rVar;
        f fVar;
        ?? arrayList;
        int i10 = n.f27058z;
        n nVar = this.f27052a;
        if (!nVar.isInline() && !nVar.n()) {
            return null;
        }
        C1516o c1516o = nVar.f27066m;
        c nameResolver = c1516o.f16824b;
        ?? typeDeserializer = new s(c1516o.f16830h);
        t typeOfPublicProperty = new t(nVar);
        ProtoBuf$Class protoBuf$Class = nVar.f27059f;
        Intrinsics.checkNotNullParameter(protoBuf$Class, "<this>");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        g typeTable = c1516o.f16826d;
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        Intrinsics.checkNotNullParameter(typeDeserializer, "typeDeserializer");
        Intrinsics.checkNotNullParameter(typeOfPublicProperty, "typeOfPublicProperty");
        if (protoBuf$Class.f31921z.size() > 0) {
            List<Integer> list = protoBuf$Class.f31921z;
            Intrinsics.checkNotNullExpressionValue(list, "getMultiFieldValueClassUnderlyingNameList(...)");
            List<Integer> list2 = list;
            ArrayList arrayList2 = new ArrayList(q.m(list2, 10));
            for (Integer num : list2) {
                Intrinsics.c(num);
                arrayList2.add(K.b(nameResolver, num.intValue()));
            }
            Pair pair = new Pair(Integer.valueOf(protoBuf$Class.f31890C.size()), Integer.valueOf(protoBuf$Class.f31889B.size()));
            if (pair.equals(new Pair(Integer.valueOf(arrayList2.size()), 0))) {
                List<Integer> list3 = protoBuf$Class.f31890C;
                Intrinsics.checkNotNullExpressionValue(list3, "getMultiFieldValueClassUnderlyingTypeIdList(...)");
                List<Integer> list4 = list3;
                arrayList = new ArrayList(q.m(list4, 10));
                for (Integer num2 : list4) {
                    Intrinsics.c(num2);
                    arrayList.add(typeTable.a(num2.intValue()));
                }
            } else {
                if (!pair.equals(new Pair(0, Integer.valueOf(arrayList2.size())))) {
                    throw new IllegalStateException(("class " + K.b(nameResolver, protoBuf$Class.f31900e) + " has illegal multi-field value class representation").toString());
                }
                arrayList = protoBuf$Class.f31889B;
            }
            Intrinsics.c(arrayList);
            Iterable iterable = (Iterable) arrayList;
            ArrayList arrayList3 = new ArrayList(q.m(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList3.add(typeDeserializer.invoke(it.next()));
            }
            rVar = new C3386y(CollectionsKt.n0(arrayList2, arrayList3));
        } else if ((protoBuf$Class.f31898c & 8) == 8) {
            p174kotlin.reflect.jvm.internal.impl.name.f fVarB = K.b(nameResolver, protoBuf$Class.f31918w);
            Intrinsics.checkNotNullParameter(protoBuf$Class, "<this>");
            Intrinsics.checkNotNullParameter(typeTable, "typeTable");
            int i11 = protoBuf$Class.f31898c;
            ProtoBuf$Type protoBuf$TypeA = (i11 & 16) == 16 ? protoBuf$Class.f31919x : (i11 & 32) == 32 ? typeTable.a(protoBuf$Class.f31920y) : null;
            if ((protoBuf$TypeA == null || (fVar = (f) typeDeserializer.invoke(protoBuf$TypeA)) == null) && (fVar = (f) typeOfPublicProperty.invoke(fVarB)) == null) {
                throw new IllegalStateException(("cannot determine underlying type for value class " + K.b(nameResolver, protoBuf$Class.f31900e) + " with property " + fVarB).toString());
            }
            rVar = new r(fVarB, fVar);
        } else {
            rVar = null;
        }
        if (rVar != null) {
            return rVar;
        }
        if (nVar.f27060g.a(1, 5, 1)) {
            return null;
        }
        b bVarR = nVar.R();
        if (bVarR == null) {
            throw new IllegalStateException(("Inline class has no primary constructor: " + nVar).toString());
        }
        List<f0> listH = bVarR.h();
        Intrinsics.checkNotNullExpressionValue(listH, "getValueParameters(...)");
        p174kotlin.reflect.jvm.internal.impl.name.f name = ((f0) CollectionsKt.I(listH)).getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        Y yL0 = nVar.L0(name);
        if (yL0 != null) {
            return new r(name, yL0);
        }
        throw new IllegalStateException(("Value class has no underlying property: " + nVar).toString());
    }
}
