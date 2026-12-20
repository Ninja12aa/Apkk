package p174kotlin.reflect.jvm.internal.impl.load.kotlin;

import Xd.c;
import com.medallia.digital.mobilesdk.W0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p046ce.C1524x;
import p078ee.u;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;
import p174kotlin.reflect.jvm.internal.impl.metadata.e;
import p174kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import p174kotlin.reflect.jvm.internal.impl.name.b;
import p174kotlin.reflect.jvm.internal.impl.name.f;
import p174kotlin.reflect.jvm.internal.impl.protobuf.h;
import p174kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedContainerAbiStability;
import p174kotlin.text.StringsKt;
import p394yd.U;

/* JADX INFO: compiled from: JvmPackagePartSource.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class s implements u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final c f31815b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final c f31816c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final x f31817d;

    public s(@NotNull c className, @Nullable c cVar, @NotNull e packageProto, @NotNull Qd.c nameResolver, @Nullable C1524x<Rd.e> c1524x, boolean z10, @NotNull DeserializedContainerAbiStability abiStability, @Nullable x xVar) {
        Intrinsics.checkNotNullParameter(className, "className");
        Intrinsics.checkNotNullParameter(packageProto, "packageProto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(abiStability, "abiStability");
        this.f31815b = className;
        this.f31816c = cVar;
        this.f31817d = xVar;
        h.f<e, Integer> packageModuleName = JvmProtoBuf.f32281m;
        Intrinsics.checkNotNullExpressionValue(packageModuleName, "packageModuleName");
        Integer num = (Integer) Qd.e.a(packageProto, packageModuleName);
        if (num != null) {
            nameResolver.getString(num.intValue());
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public s(@NotNull x kotlinClass, @NotNull e packageProto, @NotNull Qd.c nameResolver, @Nullable C1524x<Rd.e> c1524x, boolean z10, @NotNull DeserializedContainerAbiStability abiStability) {
        Intrinsics.checkNotNullParameter(kotlinClass, "kotlinClass");
        Intrinsics.checkNotNullParameter(packageProto, "packageProto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(abiStability, "abiStability");
        c cVarB = c.b(kotlinClass.f());
        Intrinsics.checkNotNullExpressionValue(cVarB, "byClassId(...)");
        KotlinClassHeader kotlinClassHeaderA = kotlinClass.a();
        c cVarD = null;
        String str = kotlinClassHeaderA.f31749a == KotlinClassHeader.Kind.MULTIFILE_CLASS_PART ? kotlinClassHeaderA.f31754f : null;
        if (str != null && str.length() > 0) {
            cVarD = c.d(str);
        }
        this(cVarB, cVarD, packageProto, nameResolver, c1524x, z10, abiStability, kotlinClass);
    }

    @Override // p394yd.T
    @NotNull
    public final U.a a() {
        U.a NO_SOURCE_FILE = U.f38019a;
        Intrinsics.checkNotNullExpressionValue(NO_SOURCE_FILE, "NO_SOURCE_FILE");
        return NO_SOURCE_FILE;
    }

    @Override // p078ee.u
    @NotNull
    public final String c() {
        return p183l7.h.h(new StringBuilder("Class '"), d().a().f32390a.f32394a, '\'');
    }

    @NotNull
    public final b d() {
        p174kotlin.reflect.jvm.internal.impl.name.c cVar;
        c cVar2 = this.f31815b;
        String str = cVar2.f9850a;
        int iLastIndexOf = str.lastIndexOf(W0.f24417c);
        if (iLastIndexOf == -1) {
            cVar = p174kotlin.reflect.jvm.internal.impl.name.c.f32389d;
            if (cVar == null) {
                c.a(9);
                throw null;
            }
        } else {
            cVar = new p174kotlin.reflect.jvm.internal.impl.name.c(str.substring(0, iLastIndexOf).replace('/', '.'));
        }
        Intrinsics.checkNotNullExpressionValue(cVar, "getPackageFqName(...)");
        String strE = cVar2.e();
        Intrinsics.checkNotNullExpressionValue(strE, "getInternalName(...)");
        f fVarJ = f.j(StringsKt.S('/', strE, strE));
        Intrinsics.checkNotNullExpressionValue(fVarJ, "identifier(...)");
        return new b(cVar, fVarJ);
    }

    @NotNull
    public final String toString() {
        return s.class.getSimpleName() + ": " + this.f31815b;
    }
}
