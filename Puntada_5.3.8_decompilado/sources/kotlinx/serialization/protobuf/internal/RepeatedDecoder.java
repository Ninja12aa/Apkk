package kotlinx.serialization.protobuf.internal;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.protobuf.ProtoBuf;

/* loaded from: classes2.dex */
final class RepeatedDecoder extends ProtobufDecoder {
    private int index;
    private final long tagOrSize;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RepeatedDecoder(ProtoBuf proto, ProtobufReader decoder, long j, SerialDescriptor descriptor) {
        super(proto, decoder, descriptor);
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        this.index = -1;
        if (j == 19500) {
            int readInt32NoTag = this.reader.readInt32NoTag();
            if (readInt32NoTag < 0) {
                throw new IllegalArgumentException(("Expected positive length for " + descriptor + ", but got " + readInt32NoTag).toString());
            }
            j = -readInt32NoTag;
        }
        this.tagOrSize = j;
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufDecoder, kotlinx.serialization.encoding.CompositeDecoder
    public int decodeElementIndex(SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (this.tagOrSize > 0) {
            return decodeTaggedListIndex();
        }
        return decodeListIndexNoTag();
    }

    private final int decodeListIndexNoTag() {
        long j = -this.tagOrSize;
        int i = this.index + 1;
        this.index = i;
        if (i == j || this.reader.getEof()) {
            return -1;
        }
        return i;
    }

    private final int decodeTaggedListIndex() {
        int readTag;
        if (this.index == -1) {
            readTag = this.reader.currentId;
        } else {
            readTag = this.reader.readTag();
        }
        if (readTag == ((int) (this.tagOrSize & 2147483647L))) {
            int i = this.index + 1;
            this.index = i;
            return i;
        }
        this.reader.pushBackTag();
        return -1;
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufDecoder, kotlinx.serialization.protobuf.internal.ProtobufTaggedDecoder
    protected long getTag(SerialDescriptor serialDescriptor, int i) {
        Intrinsics.checkNotNullParameter(serialDescriptor, "<this>");
        long j = this.tagOrSize;
        if (j > 0) {
            return j;
        }
        return 19500L;
    }
}
