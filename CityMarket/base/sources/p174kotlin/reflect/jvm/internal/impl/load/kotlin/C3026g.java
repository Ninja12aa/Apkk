package p174kotlin.reflect.jvm.internal.impl.load.kotlin;

import Qd.c;
import Qd.e;
import Rd.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.metadata.g;
import p174kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import p174kotlin.reflect.jvm.internal.impl.protobuf.h;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractBinaryClassAnnotationLoader.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C3026g {
    @Nullable
    public static final A a(@NotNull g proto, @NotNull c nameResolver, @NotNull Qd.g typeTable, boolean z10, boolean z11, boolean z12) {
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        h.f<g, JvmProtoBuf.d> propertySignature = JvmProtoBuf.f32272d;
        Intrinsics.checkNotNullExpressionValue(propertySignature, "propertySignature");
        JvmProtoBuf.d dVar = (JvmProtoBuf.d) e.a(proto, propertySignature);
        if (dVar == null) {
            return null;
        }
        if (z10) {
            Rd.h.f6633a.getClass();
            d.a aVarB = Rd.h.b(proto, nameResolver, typeTable, z12);
            if (aVarB == null) {
                return null;
            }
            A.f31711b.getClass();
            return A.a.b(aVarB);
        }
        if (!z11 || (dVar.f32340b & 2) != 2) {
            return null;
        }
        A.a aVar = A.f31711b;
        JvmProtoBuf.c cVar = dVar.f32342d;
        Intrinsics.checkNotNullExpressionValue(cVar, "getSyntheticMethod(...)");
        aVar.getClass();
        return A.a.c(nameResolver, cVar);
    }
}
