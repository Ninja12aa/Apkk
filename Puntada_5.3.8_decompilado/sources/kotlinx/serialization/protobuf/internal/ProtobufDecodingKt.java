package kotlinx.serialization.protobuf.internal;

/* loaded from: classes2.dex */
public final class ProtobufDecodingKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final ProtobufReader makeDelimited(ProtobufReader protobufReader, long j) {
        return new ProtobufReader(j == 19500 ? protobufReader.objectTaglessInput() : protobufReader.objectInput());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProtobufReader makeDelimitedForced(ProtobufReader protobufReader, long j) {
        return new ProtobufReader(j == 19500 ? protobufReader.objectTaglessInput() : protobufReader.objectInput());
    }
}
