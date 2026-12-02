package androidx.datastore.preferences.protobuf;

/* loaded from: classes.dex */
public interface Parser<MessageType> {
    Object parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite);

    Object parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite);
}
