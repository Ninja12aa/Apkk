package p174kotlin.reflect.jvm.internal;

import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.l;
import kotlin.m;
import p174kotlin.LazyThreadSafetyMode;
import p174kotlin.collections.EmptyList;
import p174kotlin.collections.p;
import p174kotlin.collections.q;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.KTypeProjection;
import p174kotlin.reflect.KVariance;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p174kotlin.reflect.jvm.internal.impl.types.w0;

/* JADX INFO: loaded from: classes3.dex */
public class P0 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final S0 f31346a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Function0 f31347b;

    public P0(S0 s10, Function0 function0) {
        this.f31346a = s10;
        this.f31347b = function0;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        KTypeProjection kTypeProjection;
        S0 s10 = this.f31346a;
        List<w0> listK0 = s10.f31356a.K0();
        if (listK0.isEmpty()) {
            return EmptyList.f31207a;
        }
        l lVarA = m.a(LazyThreadSafetyMode.PUBLICATION, new Q0(s10));
        List<w0> list = listK0;
        ArrayList arrayList = new ArrayList(q.m(list, 10));
        int i10 = 0;
        for (Object obj : list) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                p.l();
                throw null;
            }
            w0 w0Var = (w0) obj;
            if (w0Var.c()) {
                KTypeProjection.f31267c.getClass();
                kTypeProjection = KTypeProjection.f31268d;
            } else {
                P type = w0Var.getType();
                Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                S0 type2 = new S0(type, this.f31347b != null ? new R0(s10, i10, lVarA) : null);
                int i12 = S0.a.f31360a[w0Var.a().ordinal()];
                if (i12 == 1) {
                    KTypeProjection.f31267c.getClass();
                    Intrinsics.checkNotNullParameter(type2, "type");
                    kTypeProjection = new KTypeProjection(KVariance.INVARIANT, type2);
                } else if (i12 == 2) {
                    KTypeProjection.f31267c.getClass();
                    Intrinsics.checkNotNullParameter(type2, "type");
                    kTypeProjection = new KTypeProjection(KVariance.IN, type2);
                } else {
                    if (i12 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    KTypeProjection.f31267c.getClass();
                    Intrinsics.checkNotNullParameter(type2, "type");
                    kTypeProjection = new KTypeProjection(KVariance.OUT, type2);
                }
            }
            arrayList.add(kTypeProjection);
            i10 = i11;
        }
        return arrayList;
    }
}
