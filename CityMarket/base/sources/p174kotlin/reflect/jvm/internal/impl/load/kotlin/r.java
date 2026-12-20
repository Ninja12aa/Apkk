package p174kotlin.reflect.jvm.internal.impl.load.kotlin;

import Kd.i;
import org.jetbrains.annotations.NotNull;
import p046ce.InterfaceC1523w;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type;
import p174kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p174kotlin.reflect.jvm.internal.impl.types.T;
import p174kotlin.reflect.jvm.internal.impl.types.Y;
import p174kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;

/* JADX INFO: compiled from: JavaFlexibleTypeDeserializer.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class r implements InterfaceC1523w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final r f31814a = new r();

    private r() {
    }

    @Override // p046ce.InterfaceC1523w
    @NotNull
    public final P a(@NotNull ProtoBuf$Type proto, @NotNull String flexibleId, @NotNull Y lowerBound, @NotNull Y upperBound) {
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(flexibleId, "flexibleId");
        Intrinsics.checkNotNullParameter(lowerBound, "lowerBound");
        Intrinsics.checkNotNullParameter(upperBound, "upperBound");
        if (Intrinsics.a(flexibleId, "kotlin.jvm.PlatformType")) {
            return proto.m(JvmProtoBuf.f32275g) ? new i(lowerBound, upperBound) : T.b(lowerBound, upperBound);
        }
        return p093fe.i.c(ErrorTypeKind.ERROR_FLEXIBLE_TYPE, flexibleId, lowerBound.toString(), upperBound.toString());
    }
}
