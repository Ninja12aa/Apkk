package kotlinx.serialization.protobuf.internal;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.protobuf.ProtoBuf;

/* loaded from: classes2.dex */
class ObjectEncoder extends ProtobufEncoder {
    protected final long parentTag;
    protected final ProtobufWriter parentWriter;
    protected final ByteArrayOutput stream;

    public /* synthetic */ ObjectEncoder(ProtoBuf protoBuf, long j, ProtobufWriter protobufWriter, ByteArrayOutput byteArrayOutput, SerialDescriptor serialDescriptor, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(protoBuf, j, protobufWriter, (i & 8) != 0 ? new ByteArrayOutput() : byteArrayOutput, serialDescriptor);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ObjectEncoder(ProtoBuf proto, long j, ProtobufWriter parentWriter, ByteArrayOutput stream, SerialDescriptor descriptor) {
        super(proto, new ProtobufWriter(stream), descriptor);
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(parentWriter, "parentWriter");
        Intrinsics.checkNotNullParameter(stream, "stream");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        this.parentTag = j;
        this.parentWriter = parentWriter;
        this.stream = stream;
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufTaggedEncoder
    protected void endEncode(SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        long j = this.parentTag;
        if (j != 19500) {
            this.parentWriter.writeOutput(this.stream, (int) (j & 2147483647L));
        } else {
            this.parentWriter.writeOutput(this.stream);
        }
    }
}
