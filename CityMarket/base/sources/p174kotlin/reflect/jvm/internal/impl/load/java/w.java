package p174kotlin.reflect.jvm.internal.impl.load.java;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Pair;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.descriptors.e;
import p174kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor;
import p174kotlin.reflect.jvm.internal.impl.load.kotlin.t;
import p174kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition;
import p394yd.f0;

/* JADX INFO: compiled from: JavaIncompatibilityRulesOverridabilityCondition.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class w implements ExternalOverridabilityCondition {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f31701a = new a(null);

    /* JADX INFO: compiled from: JavaIncompatibilityRulesOverridabilityCondition.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static boolean a(@NotNull p174kotlin.reflect.jvm.internal.impl.descriptors.a superDescriptor, @NotNull p174kotlin.reflect.jvm.internal.impl.descriptors.a subDescriptor) {
            Intrinsics.checkNotNullParameter(superDescriptor, "superDescriptor");
            Intrinsics.checkNotNullParameter(subDescriptor, "subDescriptor");
            if ((subDescriptor instanceof JavaMethodDescriptor) && (superDescriptor instanceof e)) {
                JavaMethodDescriptor javaMethodDescriptor = (JavaMethodDescriptor) subDescriptor;
                javaMethodDescriptor.h().size();
                e eVar = (e) superDescriptor;
                eVar.h().size();
                List<f0> listH = javaMethodDescriptor.G0().h();
                Intrinsics.checkNotNullExpressionValue(listH, "getValueParameters(...)");
                List<f0> listH2 = eVar.G0().h();
                Intrinsics.checkNotNullExpressionValue(listH2, "getValueParameters(...)");
                for (Pair pair : CollectionsKt.n0(listH, listH2)) {
                    f0 f0Var = (f0) pair.f31174a;
                    f0 f0Var2 = (f0) pair.f31175b;
                    Intrinsics.c(f0Var);
                    boolean z10 = b((e) subDescriptor, f0Var) instanceof t.d;
                    Intrinsics.c(f0Var2);
                    if (z10 != (b(eVar, f0Var2) instanceof t.d)) {
                        return true;
                    }
                }
            }
            return false;
        }

        /* JADX WARN: Code duplicated, block: B:34:0x00bf  */
        /* JADX WARN: Code duplicated, block: B:37:0x00ca  */
        /* JADX WARN: Code duplicated, block: B:39:0x00d2  */
        /* JADX WARN: Code duplicated, block: B:40:0x00d5  */
        /* JADX WARN: Code duplicated, block: B:43:0x00d9  */
        /* JADX WARN: Code duplicated, block: B:45:0x00f6  */
        /* JADX WARN: Code duplicated, block: B:48:0x00fc  */
        /* JADX WARN: Code duplicated, block: B:50:0x0102  */
        /* JADX WARN: Code restructure failed: missing block: B:51:0x010e, code lost:
        
            if (Wd.e.g(r2).equals(Wd.e.g(r0)) != false) goto L52;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static p174kotlin.reflect.jvm.internal.impl.load.kotlin.t b(p174kotlin.reflect.jvm.internal.impl.descriptors.e r7, p394yd.f0 r8) {
            /*
                Method dump skipped, instruction units count: 300
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.load.java.w.a.b(kotlin.reflect.jvm.internal.impl.descriptors.e, yd.f0):kotlin.reflect.jvm.internal.impl.load.kotlin.t");
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x004c  */
    /* JADX WARN: Code duplicated, block: B:16:0x0057  */
    /* JADX WARN: Code duplicated, block: B:17:0x005b  */
    /* JADX WARN: Code duplicated, block: B:28:0x0076  */
    /* JADX WARN: Code duplicated, block: B:37:0x008a A[ADDED_TO_REGION] */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00ad, code lost:
    
        if (p174kotlin.jvm.internal.Intrinsics.a(r0, p174kotlin.reflect.jvm.internal.impl.load.kotlin.C.a(r1, 2)) != false) goto L45;
     */
    @Override // p174kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition.Result a(@org.jetbrains.annotations.NotNull p174kotlin.reflect.jvm.internal.impl.descriptors.a r6, @org.jetbrains.annotations.NotNull p174kotlin.reflect.jvm.internal.impl.descriptors.a r7, @org.jetbrains.annotations.Nullable p394yd.InterfaceC3364b r8) {
        /*
            r5 = this;
            java.lang.String r0 = "superDescriptor"
            p174kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "subDescriptor"
            p174kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            boolean r0 = r6 instanceof p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor
            if (r0 == 0) goto Lb3
            boolean r0 = r7 instanceof p174kotlin.reflect.jvm.internal.impl.descriptors.e
            if (r0 == 0) goto Lb3
            boolean r0 = p378xd.j.A(r7)
            if (r0 == 0) goto L1a
            goto Lb3
        L1a:
            kotlin.reflect.jvm.internal.impl.load.java.h r0 = p174kotlin.reflect.jvm.internal.impl.load.java.C3012h.f31671m
            r1 = r7
            kotlin.reflect.jvm.internal.impl.descriptors.e r1 = (p174kotlin.reflect.jvm.internal.impl.descriptors.e) r1
            kotlin.reflect.jvm.internal.impl.name.f r2 = r1.getName()
            java.lang.String r3 = "getName(...)"
            p174kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)
            r0.getClass()
            boolean r0 = p174kotlin.reflect.jvm.internal.impl.load.java.C3012h.b(r2)
            if (r0 != 0) goto L4c
            kotlin.reflect.jvm.internal.impl.load.java.SpecialGenericSignatures$a r0 = p174kotlin.reflect.jvm.internal.impl.load.java.SpecialGenericSignatures.f31635a
            kotlin.reflect.jvm.internal.impl.name.f r2 = r1.getName()
            p174kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)
            r0.getClass()
            java.lang.String r0 = "<this>"
            p174kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.util.HashSet r0 = p174kotlin.reflect.jvm.internal.impl.load.java.SpecialGenericSignatures.f31645k
            boolean r0 = r0.contains(r2)
            if (r0 != 0) goto L4c
            goto Lb3
        L4c:
            r0 = r6
            kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor r0 = (p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor) r0
            kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor r0 = p174kotlin.reflect.jvm.internal.impl.load.java.N.c(r0)
            boolean r2 = r6 instanceof p174kotlin.reflect.jvm.internal.impl.descriptors.e
            if (r2 == 0) goto L5b
            r3 = r6
            kotlin.reflect.jvm.internal.impl.descriptors.e r3 = (p174kotlin.reflect.jvm.internal.impl.descriptors.e) r3
            goto L5c
        L5b:
            r3 = 0
        L5c:
            if (r3 == 0) goto L69
            boolean r4 = r1.w0()
            boolean r3 = r3.w0()
            if (r4 != r3) goto L69
            goto L72
        L69:
            if (r0 == 0) goto Lb0
            boolean r3 = r1.w0()
            if (r3 != 0) goto L72
            goto Lb0
        L72:
            boolean r3 = r8 instanceof p174kotlin.reflect.jvm.internal.impl.load.java.descriptors.c
            if (r3 == 0) goto Lb3
            kotlin.reflect.jvm.internal.impl.descriptors.e r3 = r1.e0()
            if (r3 == 0) goto L7d
            goto Lb3
        L7d:
            if (r0 == 0) goto Lb3
            boolean r8 = p174kotlin.reflect.jvm.internal.impl.load.java.N.d(r8, r0)
            if (r8 == 0) goto L86
            goto Lb3
        L86:
            boolean r8 = r0 instanceof p174kotlin.reflect.jvm.internal.impl.descriptors.e
            if (r8 == 0) goto Lb0
            if (r2 == 0) goto Lb0
            kotlin.reflect.jvm.internal.impl.descriptors.e r0 = (p174kotlin.reflect.jvm.internal.impl.descriptors.e) r0
            kotlin.reflect.jvm.internal.impl.descriptors.e r8 = p174kotlin.reflect.jvm.internal.impl.load.java.C3012h.a(r0)
            if (r8 == 0) goto Lb0
            r8 = 2
            java.lang.String r0 = p174kotlin.reflect.jvm.internal.impl.load.kotlin.C.a(r1, r8)
            r1 = r6
            kotlin.reflect.jvm.internal.impl.descriptors.e r1 = (p174kotlin.reflect.jvm.internal.impl.descriptors.e) r1
            kotlin.reflect.jvm.internal.impl.descriptors.e r1 = r1.G0()
            java.lang.String r2 = "getOriginal(...)"
            p174kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            java.lang.String r8 = p174kotlin.reflect.jvm.internal.impl.load.kotlin.C.a(r1, r8)
            boolean r8 = p174kotlin.jvm.internal.Intrinsics.a(r0, r8)
            if (r8 == 0) goto Lb0
            goto Lb3
        Lb0:
            kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition$Result r6 = kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition.Result.INCOMPATIBLE
            return r6
        Lb3:
            kotlin.reflect.jvm.internal.impl.load.java.w$a r8 = p174kotlin.reflect.jvm.internal.impl.load.java.w.f31701a
            r8.getClass()
            boolean r6 = kotlin.reflect.jvm.internal.impl.load.java.w.a.a(r6, r7)
            if (r6 == 0) goto Lc1
            kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition$Result r6 = kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition.Result.INCOMPATIBLE
            return r6
        Lc1:
            kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition$Result r6 = kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition.Result.UNKNOWN
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p174kotlin.reflect.jvm.internal.impl.load.java.w.a(kotlin.reflect.jvm.internal.impl.descriptors.a, kotlin.reflect.jvm.internal.impl.descriptors.a, yd.b):kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition$Result");
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition
    @NotNull
    public ExternalOverridabilityCondition.Contract b() {
        return ExternalOverridabilityCondition.Contract.CONFLICTS_ONLY;
    }
}
