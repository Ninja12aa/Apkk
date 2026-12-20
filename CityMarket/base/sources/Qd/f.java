package Qd;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type;
import p174kotlin.reflect.jvm.internal.impl.metadata.k;

/* JADX INFO: compiled from: protoTypeTableUtil.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class f {
    @Nullable
    public static final ProtoBuf$Type a(@NotNull ProtoBuf$Type protoBuf$Type, @NotNull g typeTable) {
        Intrinsics.checkNotNullParameter(protoBuf$Type, "<this>");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        int i10 = protoBuf$Type.f32007c;
        if ((i10 & 256) == 256) {
            return protoBuf$Type.f32017m;
        }
        if ((i10 & 512) == 512) {
            return typeTable.a(protoBuf$Type.f32018n);
        }
        return null;
    }

    @Nullable
    public static final ProtoBuf$Type b(@NotNull p174kotlin.reflect.jvm.internal.impl.metadata.d dVar, @NotNull g typeTable) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        if (dVar.r()) {
            return dVar.f32131j;
        }
        if ((dVar.f32124c & 64) == 64) {
            return typeTable.a(dVar.f32132k);
        }
        return null;
    }

    @NotNull
    public static final ProtoBuf$Type c(@NotNull p174kotlin.reflect.jvm.internal.impl.metadata.d dVar, @NotNull g typeTable) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        int i10 = dVar.f32124c;
        if ((i10 & 8) == 8) {
            ProtoBuf$Type protoBuf$Type = dVar.f32128g;
            Intrinsics.checkNotNullExpressionValue(protoBuf$Type, "getReturnType(...)");
            return protoBuf$Type;
        }
        if ((i10 & 16) == 16) {
            return typeTable.a(dVar.f32129h);
        }
        throw new IllegalStateException("No returnType in ProtoBuf.Function");
    }

    @NotNull
    public static final ProtoBuf$Type d(@NotNull p174kotlin.reflect.jvm.internal.impl.metadata.g gVar, @NotNull g typeTable) {
        Intrinsics.checkNotNullParameter(gVar, "<this>");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        int i10 = gVar.f32192c;
        if ((i10 & 8) == 8) {
            ProtoBuf$Type protoBuf$Type = gVar.f32196g;
            Intrinsics.checkNotNullExpressionValue(protoBuf$Type, "getReturnType(...)");
            return protoBuf$Type;
        }
        if ((i10 & 16) == 16) {
            return typeTable.a(gVar.f32197h);
        }
        throw new IllegalStateException("No returnType in ProtoBuf.Property");
    }

    @NotNull
    public static final ProtoBuf$Type e(@NotNull k kVar, @NotNull g typeTable) {
        Intrinsics.checkNotNullParameter(kVar, "<this>");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        int i10 = kVar.f32357c;
        if ((i10 & 4) == 4) {
            ProtoBuf$Type protoBuf$Type = kVar.f32360f;
            Intrinsics.checkNotNullExpressionValue(protoBuf$Type, "getType(...)");
            return protoBuf$Type;
        }
        if ((i10 & 8) == 8) {
            return typeTable.a(kVar.f32361g);
        }
        throw new IllegalStateException("No type in ProtoBuf.ValueParameter");
    }
}
