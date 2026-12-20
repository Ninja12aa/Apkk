package p078ee;

import Bd.AbstractC0535c;
import Wd.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;
import p046ce.C1516o;
import p046ce.K;
import p046ce.N;
import p174kotlin.collections.C2979o;
import p174kotlin.collections.q;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type;
import p174kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeParameter;
import p174kotlin.reflect.jvm.internal.impl.name.f;
import p174kotlin.reflect.jvm.internal.impl.storage.n;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p174kotlin.reflect.jvm.internal.impl.types.Variance;
import p394yd.T;
import p394yd.W;
import p409zd.g;

/* JADX INFO: compiled from: DeserializedTypeParameterDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class J extends AbstractC0535c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public final C1516o f27038k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public final ProtoBuf$TypeParameter f27039l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    public final C2689a f27040m;

    /* JADX WARN: Illegal instructions before constructor call */
    public J(@NotNull C1516o c10, @NotNull ProtoBuf$TypeParameter proto, int i10) {
        Variance variance;
        Intrinsics.checkNotNullParameter(c10, "c");
        Intrinsics.checkNotNullParameter(proto, "proto");
        n nVar = c10.f16823a.f16802a;
        g.f38359k3.getClass();
        g.a.C0515a c0515a = g.a.f38361b;
        f fVarB = K.b(c10.f16824b, proto.f32057e);
        N n10 = N.f16753a;
        ProtoBuf$TypeParameter.Variance variance2 = proto.f32059g;
        Intrinsics.checkNotNullExpressionValue(variance2, "getVariance(...)");
        n10.getClass();
        Intrinsics.checkNotNullParameter(variance2, "variance");
        int i11 = N.a.f16756c[variance2.ordinal()];
        if (i11 == 1) {
            variance = Variance.IN_VARIANCE;
        } else if (i11 == 2) {
            variance = Variance.OUT_VARIANCE;
        } else {
            if (i11 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            variance = Variance.INVARIANT;
        }
        Variance variance3 = variance;
        super(nVar, c10.f16825c, c0515a, fVarB, variance3, proto.f32058f, i10, T.f38018a, W.a.f38020a);
        this.f27038k = c10;
        this.f27039l = proto;
        this.f27040m = new C2689a(c10.f16823a.f16802a, new I(this));
    }

    @Override // Bd.AbstractC0541i
    public final void K0(P type) {
        Intrinsics.checkNotNullParameter(type, "type");
        throw new IllegalStateException("There should be no cycles for deserialized type parameters, but found for: " + this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.List] */
    @Override // Bd.AbstractC0541i
    @NotNull
    public final List<P> L0() {
        C1516o c1516o = this.f27038k;
        Qd.g typeTable = c1516o.f16826d;
        ProtoBuf$TypeParameter protoBuf$TypeParameter = this.f27039l;
        Intrinsics.checkNotNullParameter(protoBuf$TypeParameter, "<this>");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        List<ProtoBuf$Type> list = protoBuf$TypeParameter.f32060h;
        boolean zIsEmpty = list.isEmpty();
        ?? arrayList = list;
        if (zIsEmpty) {
            arrayList = 0;
        }
        if (arrayList == 0) {
            List<Integer> list2 = protoBuf$TypeParameter.f32061i;
            Intrinsics.checkNotNullExpressionValue(list2, "getUpperBoundIdList(...)");
            List<Integer> list3 = list2;
            arrayList = new ArrayList(q.m(list3, 10));
            for (Integer num : list3) {
                Intrinsics.c(num);
                arrayList.add(typeTable.a(num.intValue()));
            }
        }
        if (arrayList.isEmpty()) {
            return C2979o.c(e.e(this).n());
        }
        Iterable iterable = (Iterable) arrayList;
        ArrayList arrayList2 = new ArrayList(q.m(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList2.add(c1516o.f16830h.g((ProtoBuf$Type) it.next()));
        }
        return arrayList2;
    }

    @Override // p409zd.b, p409zd.a
    public final g getAnnotations() {
        return this.f27040m;
    }
}
