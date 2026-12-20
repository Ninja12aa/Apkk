package Wd;

import Td.i;
import java.util.Collection;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.collections.C2978n;
import p174kotlin.collections.C2979o;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.C2986p;
import p174kotlin.jvm.internal.I;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import p174kotlin.reflect.jvm.internal.impl.types.checker.g;
import p174kotlin.sequences.Sequence;
import p252pe.p;
import p252pe.t;
import p378xd.j;
import p394yd.C;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3366d;
import p394yd.InterfaceC3367e;
import p394yd.InterfaceC3369g;
import p394yd.InterfaceC3370h;
import p394yd.InterfaceC3385x;
import p394yd.M;
import p394yd.f0;

/* JADX INFO: compiled from: DescriptorUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f9182a = 0;

    /* JADX INFO: compiled from: DescriptorUtils.kt */
    public /* synthetic */ class a extends C2986p implements Function1<f0, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f9183a = new a();

        public a() {
            super(1, f0.class, "declaresDefaultValue", "declaresDefaultValue()Z", 0);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Boolean invoke(f0 f0Var) {
            f0 p10 = f0Var;
            Intrinsics.checkNotNullParameter(p10, "p0");
            return Boolean.valueOf(p10.u0());
        }
    }

    static {
        Intrinsics.checkNotNullExpressionValue(p174kotlin.reflect.jvm.internal.impl.name.f.j("value"), "identifier(...)");
    }

    public static final boolean a(@NotNull f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "<this>");
        Boolean boolD = p220ne.b.d(C2979o.c(f0Var), Wd.a.f9178a, a.f9183a);
        Intrinsics.checkNotNullExpressionValue(boolD, "ifAny(...)");
        return boolD.booleanValue();
    }

    public static CallableMemberDescriptor b(CallableMemberDescriptor callableMemberDescriptor, Function1 predicate) {
        Intrinsics.checkNotNullParameter(callableMemberDescriptor, "<this>");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        return (CallableMemberDescriptor) p220ne.b.b(C2979o.c(callableMemberDescriptor), new c(false), new f(new I(), predicate));
    }

    @Nullable
    public static final p174kotlin.reflect.jvm.internal.impl.name.c c(@NotNull InterfaceC3370h interfaceC3370h) {
        Intrinsics.checkNotNullParameter(interfaceC3370h, "<this>");
        p174kotlin.reflect.jvm.internal.impl.name.d dVarH = h(interfaceC3370h);
        if (!dVarH.d()) {
            dVarH = null;
        }
        if (dVarH != null) {
            return dVarH.g();
        }
        return null;
    }

    @Nullable
    public static final InterfaceC3364b d(@NotNull p409zd.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        InterfaceC3366d interfaceC3366dQ = cVar.getType().M0().q();
        if (interfaceC3366dQ instanceof InterfaceC3364b) {
            return (InterfaceC3364b) interfaceC3366dQ;
        }
        return null;
    }

    @NotNull
    public static final j e(@NotNull InterfaceC3369g interfaceC3369g) {
        Intrinsics.checkNotNullParameter(interfaceC3369g, "<this>");
        return j(interfaceC3369g).p();
    }

    @Nullable
    public static final p174kotlin.reflect.jvm.internal.impl.name.b f(@Nullable InterfaceC3366d interfaceC3366d) {
        InterfaceC3369g interfaceC3369gE;
        p174kotlin.reflect.jvm.internal.impl.name.b bVarF;
        if (interfaceC3366d == null || (interfaceC3369gE = interfaceC3366d.e()) == null) {
            return null;
        }
        if (interfaceC3369gE instanceof C) {
            p174kotlin.reflect.jvm.internal.impl.name.c cVarD = ((C) interfaceC3369gE).d();
            p174kotlin.reflect.jvm.internal.impl.name.f name = interfaceC3366d.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            return new p174kotlin.reflect.jvm.internal.impl.name.b(cVarD, name);
        }
        if (!(interfaceC3369gE instanceof InterfaceC3367e) || (bVarF = f((InterfaceC3366d) interfaceC3369gE)) == null) {
            return null;
        }
        p174kotlin.reflect.jvm.internal.impl.name.f name2 = interfaceC3366d.getName();
        Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
        return bVarF.d(name2);
    }

    @NotNull
    public static final p174kotlin.reflect.jvm.internal.impl.name.c g(@NotNull InterfaceC3369g interfaceC3369g) {
        Intrinsics.checkNotNullParameter(interfaceC3369g, "<this>");
        if (interfaceC3369g == null) {
            i.a(3);
            throw null;
        }
        p174kotlin.reflect.jvm.internal.impl.name.c cVarH = i.h(interfaceC3369g);
        if (cVarH == null) {
            cVarH = i.g(interfaceC3369g.e()).a(interfaceC3369g.getName()).g();
        }
        Intrinsics.checkNotNullExpressionValue(cVarH, "getFqNameSafe(...)");
        return cVarH;
    }

    @NotNull
    public static final p174kotlin.reflect.jvm.internal.impl.name.d h(@NotNull InterfaceC3369g interfaceC3369g) {
        Intrinsics.checkNotNullParameter(interfaceC3369g, "<this>");
        p174kotlin.reflect.jvm.internal.impl.name.d dVarG = i.g(interfaceC3369g);
        Intrinsics.checkNotNullExpressionValue(dVarG, "getFqName(...)");
        return dVarG;
    }

    @NotNull
    public static final g.a i(@NotNull InterfaceC3385x interfaceC3385x) {
        Intrinsics.checkNotNullParameter(interfaceC3385x, "<this>");
        return g.a.f32756a;
    }

    @NotNull
    public static final InterfaceC3385x j(@NotNull InterfaceC3369g interfaceC3369g) {
        Intrinsics.checkNotNullParameter(interfaceC3369g, "<this>");
        InterfaceC3385x interfaceC3385xD = i.d(interfaceC3369g);
        Intrinsics.checkNotNullExpressionValue(interfaceC3385xD, "getContainingModule(...)");
        return interfaceC3385xD;
    }

    @NotNull
    public static final CallableMemberDescriptor k(@NotNull CallableMemberDescriptor callableMemberDescriptor) {
        Intrinsics.checkNotNullParameter(callableMemberDescriptor, "<this>");
        if (!(callableMemberDescriptor instanceof p174kotlin.reflect.jvm.internal.impl.descriptors.f)) {
            return callableMemberDescriptor;
        }
        M mB0 = ((p174kotlin.reflect.jvm.internal.impl.descriptors.f) callableMemberDescriptor).B0();
        Intrinsics.checkNotNullExpressionValue(mB0, "getCorrespondingProperty(...)");
        return mB0;
    }

    @NotNull
    public static final p252pe.f l(@NotNull CallableMemberDescriptor callableMemberDescriptor, boolean z10) {
        Intrinsics.checkNotNullParameter(callableMemberDescriptor, "<this>");
        if (z10) {
            callableMemberDescriptor = callableMemberDescriptor.G0();
        }
        CallableMemberDescriptor[] elements = {callableMemberDescriptor};
        Intrinsics.checkNotNullParameter(elements, "elements");
        Sequence sequenceL = C2978n.l(elements);
        Collection<? extends CallableMemberDescriptor> collectionQ = callableMemberDescriptor.q();
        Intrinsics.checkNotNullExpressionValue(collectionQ, "getOverriddenDescriptors(...)");
        p252pe.f elements2 = t.j(CollectionsKt.A(collectionQ), new d(z10));
        Intrinsics.checkNotNullParameter(sequenceL, "<this>");
        Intrinsics.checkNotNullParameter(elements2, "elements");
        Sequence[] elements3 = {sequenceL, elements2};
        Intrinsics.checkNotNullParameter(elements3, "elements");
        return p.c(C2978n.l(elements3));
    }
}
