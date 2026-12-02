package kotlinx.serialization.protobuf;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes2.dex */
public final class ProtoBufKt {
    @NotNull
    public static final ProtoBuf ProtoBuf(@NotNull ProtoBuf from, @NotNull Function1<? super ProtoBufBuilder, Unit> builderAction) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(builderAction, "builderAction");
        ProtoBufBuilder protoBufBuilder = new ProtoBufBuilder(from);
        builderAction.invoke(protoBufBuilder);
        return new ProtoBufImpl(protoBufBuilder.getEncodeDefaults(), protoBufBuilder.getSerializersModule());
    }
}
