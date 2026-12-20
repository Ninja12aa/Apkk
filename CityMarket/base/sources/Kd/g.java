package Kd;

import J5.w5;
import Zd.l;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Pair;
import p174kotlin.collections.C2979o;
import p174kotlin.collections.q;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.load.java.lazy.types.JavaTypeFlexibility;
import p174kotlin.reflect.jvm.internal.impl.types.A;
import p174kotlin.reflect.jvm.internal.impl.types.J;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p174kotlin.reflect.jvm.internal.impl.types.T;
import p174kotlin.reflect.jvm.internal.impl.types.TypeUsage;
import p174kotlin.reflect.jvm.internal.impl.types.Variance;
import p174kotlin.reflect.jvm.internal.impl.types.Y;
import p174kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import p174kotlin.reflect.jvm.internal.impl.types.o0;
import p174kotlin.reflect.jvm.internal.impl.types.p0;
import p174kotlin.reflect.jvm.internal.impl.types.v0;
import p174kotlin.reflect.jvm.internal.impl.types.w0;
import p174kotlin.reflect.jvm.internal.impl.types.y0;
import p174kotlin.reflect.jvm.internal.impl.types.z0;
import p378xd.j;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3366d;

/* JADX INFO: compiled from: RawSubstitution.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class g extends z0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final Kd.a f4414d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final Kd.a f4415e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final e f4416b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final v0 f4417c;

    /* JADX INFO: compiled from: RawSubstitution.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new a(null);
        TypeUsage typeUsage = TypeUsage.COMMON;
        f4414d = w5.g(typeUsage, false, true, null, 5).f(JavaTypeFlexibility.FLEXIBLE_LOWER_BOUND);
        f4415e = w5.g(typeUsage, false, true, null, 5).f(JavaTypeFlexibility.FLEXIBLE_UPPER_BOUND);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public g() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public g(@Nullable v0 v0Var) {
        e eVar = new e();
        this.f4416b = eVar;
        if (v0Var == null) {
            v0Var = new v0(eVar, null, 2, 0 == true ? 1 : 0);
        }
        this.f4417c = v0Var;
    }

    public /* synthetic */ g(v0 v0Var, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : v0Var);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.z0
    public final w0 e(P key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return new y0(i(key, new Kd.a(TypeUsage.COMMON, null, false, false, null, null, 62, null)));
    }

    public final Pair<Y, Boolean> h(Y y10, InterfaceC3364b interfaceC3364b, Kd.a aVar) {
        if (y10.M0().getParameters().isEmpty()) {
            return new Pair<>(y10, Boolean.FALSE);
        }
        if (j.z(y10)) {
            w0 w0Var = y10.K0().get(0);
            Variance varianceA = w0Var.a();
            P type = w0Var.getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            return new Pair<>(T.e(y10.L0(), y10.M0(), C2979o.c(new y0(varianceA, i(type, aVar))), y10.N0(), null), Boolean.FALSE);
        }
        if (A.d(y10)) {
            return new Pair<>(p093fe.i.c(ErrorTypeKind.ERROR_RAW_TYPE, y10.M0().toString()), Boolean.FALSE);
        }
        l lVarB0 = interfaceC3364b.b0(this);
        Intrinsics.checkNotNullExpressionValue(lVarB0, "getMemberScope(...)");
        o0 o0VarL0 = y10.L0();
        p0 p0VarK = interfaceC3364b.k();
        Intrinsics.checkNotNullExpressionValue(p0VarK, "getTypeConstructor(...)");
        List<p394yd.Y> parameters = interfaceC3364b.k().getParameters();
        Intrinsics.checkNotNullExpressionValue(parameters, "getParameters(...)");
        List<p394yd.Y> list = parameters;
        ArrayList arrayList = new ArrayList(q.m(list, 10));
        for (p394yd.Y y11 : list) {
            Intrinsics.c(y11);
            v0 v0Var = this.f4417c;
            arrayList.add(this.f4416b.a(y11, aVar, v0Var, v0Var.b(y11, aVar)));
        }
        return new Pair<>(T.f(o0VarL0, p0VarK, arrayList, y10.N0(), lVarB0, new f(interfaceC3364b, this, y10, aVar)), Boolean.TRUE);
    }

    public final P i(P p10, Kd.a aVar) {
        InterfaceC3366d interfaceC3366dQ = p10.M0().q();
        if (interfaceC3366dQ instanceof p394yd.Y) {
            aVar.getClass();
            return i(this.f4417c.b((p394yd.Y) interfaceC3366dQ, Kd.a.e(aVar, null, true, null, null, 59)), aVar);
        }
        if (!(interfaceC3366dQ instanceof InterfaceC3364b)) {
            throw new IllegalStateException(("Unexpected declaration kind: " + interfaceC3366dQ).toString());
        }
        InterfaceC3366d interfaceC3366dQ2 = J.d(p10).M0().q();
        if (interfaceC3366dQ2 instanceof InterfaceC3364b) {
            Pair<Y, Boolean> pairH = h(J.b(p10), (InterfaceC3364b) interfaceC3366dQ, f4414d);
            Y y10 = pairH.f31174a;
            boolean zBooleanValue = pairH.f31175b.booleanValue();
            Pair<Y, Boolean> pairH2 = h(J.d(p10), (InterfaceC3364b) interfaceC3366dQ2, f4415e);
            Y y11 = pairH2.f31174a;
            return (zBooleanValue || pairH2.f31175b.booleanValue()) ? new i(y10, y11) : T.b(y10, y11);
        }
        throw new IllegalStateException(("For some reason declaration for upper bound is not a class but \"" + interfaceC3366dQ2 + "\" while for lower it's \"" + interfaceC3366dQ + '\"').toString());
    }
}
