package p174kotlin.reflect.jvm.internal.impl.load.kotlin;

import Rd.e;
import Rd.f;
import Rd.h;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p046ce.C1509h;
import p046ce.C1514m;
import p046ce.C1524x;
import p078ee.E;
import p174kotlin.Pair;
import p174kotlin.collections.C2978n;
import p174kotlin.collections.M;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;
import p174kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Class;
import p174kotlin.reflect.jvm.internal.impl.protobuf.j;
import p174kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedContainerAbiStability;
import p220ne.c;
import p394yd.C;

/* JADX INFO: compiled from: DeserializedDescriptorResolver.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final a f31806b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final Set<KotlinClassHeader.Kind> f31807c = M.b(KotlinClassHeader.Kind.CLASS);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final Set<KotlinClassHeader.Kind> f31808d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final e f31809e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public static final e f31810f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C1514m f31811a;

    /* JADX INFO: compiled from: DeserializedDescriptorResolver.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        KotlinClassHeader.Kind[] elements = {KotlinClassHeader.Kind.FILE_FACADE, KotlinClassHeader.Kind.MULTIFILE_CLASS_PART};
        Intrinsics.checkNotNullParameter(elements, "elements");
        f31808d = C2978n.I(elements);
        new e(1, 1, 2);
        f31809e = new e(1, 1, 11);
        f31810f = new e(1, 1, 13);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0024  */
    @Nullable
    public final E a(@NotNull C descriptor, @NotNull x kotlinClass) {
        String[] strArr;
        Pair<f, p174kotlin.reflect.jvm.internal.impl.metadata.e> pairH;
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(kotlinClass, "kotlinClass");
        KotlinClassHeader kotlinClassHeaderA = kotlinClass.a();
        String[] strArr2 = kotlinClassHeaderA.f31751c;
        if (strArr2 == null) {
            strArr2 = kotlinClassHeaderA.f31752d;
        }
        if (strArr2 == null) {
            strArr2 = null;
        } else if (!f31808d.contains(kotlinClassHeaderA.f31749a)) {
            strArr2 = null;
        }
        if (strArr2 == null || (strArr = kotlinClass.a().f31753e) == null) {
            return null;
        }
        try {
            try {
                pairH = h.h(strArr2, strArr);
            } catch (j e10) {
                throw new IllegalStateException("Could not read data from " + kotlinClass.getLocation(), e10);
            }
        } catch (Throwable th) {
            c().f16804c.getClass();
            if (kotlinClass.a().f31750b.b(c.a(c().f16804c))) {
                throw th;
            }
            pairH = null;
        }
        if (pairH == null) {
            return null;
        }
        f fVar = pairH.f31174a;
        p174kotlin.reflect.jvm.internal.impl.metadata.e eVar = pairH.f31175b;
        s sVar = new s(kotlinClass, eVar, fVar, d(kotlinClass), e(kotlinClass), b(kotlinClass));
        return new E(descriptor, eVar, fVar, kotlinClass.a().f31750b, sVar, c(), "scope for " + sVar + " in " + descriptor, o.f31805a);
    }

    public final DeserializedContainerAbiStability b(x xVar) {
        c().f16804c.getClass();
        int i10 = xVar.a().f31755g;
        return ((i10 & 16) == 0 || (i10 & 32) != 0) ? DeserializedContainerAbiStability.STABLE : DeserializedContainerAbiStability.UNSTABLE;
    }

    @NotNull
    public final C1514m c() {
        C1514m c1514m = this.f31811a;
        if (c1514m != null) {
            return c1514m;
        }
        Intrinsics.l("components");
        throw null;
    }

    public final C1524x<e> d(x xVar) {
        c().f16804c.getClass();
        if (xVar.a().f31750b.b(c.a(c().f16804c))) {
            return null;
        }
        e eVar = xVar.a().f31750b;
        e eVar2 = e.f6625g;
        e eVarA = c.a(c().f16804c);
        e eVarA2 = c.a(c().f16804c);
        boolean z10 = xVar.a().f31750b.f6627f;
        eVarA2.getClass();
        e eVar3 = z10 ? eVar2 : e.f6626h;
        eVar3.getClass();
        int i10 = eVarA2.f6358b;
        int i11 = eVar3.f6358b;
        if (i11 <= i10 && (i11 < i10 || eVar3.f6359c <= eVarA2.f6359c)) {
            eVar3 = eVarA2;
        }
        return new C1524x<>(eVar, eVar2, eVarA, eVar3, xVar.getLocation(), xVar.f());
    }

    public final boolean e(x xVar) {
        c().f16804c.getClass();
        c().f16804c.getClass();
        return (xVar.a().f31755g & 2) != 0 && Intrinsics.a(xVar.a().f31750b, f31809e);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001f  */
    @Nullable
    public final C1509h f(@NotNull x kotlinClass) {
        Pair<f, ProtoBuf$Class> pairF;
        Intrinsics.checkNotNullParameter(kotlinClass, "kotlinClass");
        KotlinClassHeader kotlinClassHeaderA = kotlinClass.a();
        String[] strArr = kotlinClassHeaderA.f31751c;
        if (strArr == null) {
            strArr = kotlinClassHeaderA.f31752d;
        }
        if (strArr != null) {
            if (!f31807c.contains(kotlinClassHeaderA.f31749a)) {
                strArr = null;
            }
        } else {
            strArr = null;
        }
        if (strArr == null) {
            return null;
        }
        String[] strArr2 = kotlinClass.a().f31753e;
        try {
            if (strArr2 == null) {
                return null;
            }
            try {
                pairF = h.f(strArr, strArr2);
            } catch (j e10) {
                throw new IllegalStateException("Could not read data from " + kotlinClass.getLocation(), e10);
            }
        } catch (Throwable th) {
            c().f16804c.getClass();
            if (kotlinClass.a().f31750b.b(c.a(c().f16804c))) {
                throw th;
            }
            pairF = null;
        }
        if (pairF == null) {
            return null;
        }
        return new C1509h(pairF.f31174a, pairF.f31175b, kotlinClass.a().f31750b, new z(kotlinClass, d(kotlinClass), e(kotlinClass), b(kotlinClass)));
    }
}
