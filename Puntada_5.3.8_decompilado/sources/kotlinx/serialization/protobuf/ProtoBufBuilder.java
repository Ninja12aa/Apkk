package kotlinx.serialization.protobuf;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.modules.SerializersModule;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes2.dex */
public final class ProtoBufBuilder {
    private boolean encodeDefaults;
    private SerializersModule serializersModule;

    public ProtoBufBuilder(ProtoBuf proto) {
        Intrinsics.checkNotNullParameter(proto, "proto");
        this.encodeDefaults = proto.getEncodeDefaults$kotlinx_serialization_protobuf();
        this.serializersModule = proto.getSerializersModule();
    }

    public final boolean getEncodeDefaults() {
        return this.encodeDefaults;
    }

    public final void setEncodeDefaults(boolean z) {
        this.encodeDefaults = z;
    }

    @NotNull
    public final SerializersModule getSerializersModule() {
        return this.serializersModule;
    }

    public final void setSerializersModule(@NotNull SerializersModule serializersModule) {
        Intrinsics.checkNotNullParameter(serializersModule, "<set-?>");
        this.serializersModule = serializersModule;
    }
}
