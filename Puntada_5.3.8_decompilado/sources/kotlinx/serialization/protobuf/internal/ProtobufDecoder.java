package kotlinx.serialization.protobuf.internal;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.PolymorphicKind;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialKind;
import kotlinx.serialization.descriptors.StructureKind;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.internal.AbstractCollectionSerializer;
import kotlinx.serialization.internal.ElementMarker;
import kotlinx.serialization.internal.MapLikeSerializer;
import kotlinx.serialization.modules.SerializersModule;
import kotlinx.serialization.protobuf.ProtoBuf;
import kotlinx.serialization.protobuf.ProtoIntegerType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes2.dex */
public class ProtobufDecoder extends ProtobufTaggedDecoder {
    protected final SerialDescriptor descriptor;
    private final ElementMarker elementMarker;
    private int[] indexCache;
    private boolean nullValue;
    protected final ProtoBuf proto;
    protected final ProtobufReader reader;
    private Map sparseIndexCache;

    @Override // kotlinx.serialization.protobuf.internal.ProtobufTaggedDecoder, kotlinx.serialization.encoding.CompositeDecoder
    public void endStructure(SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
    }

    public ProtobufDecoder(@NotNull ProtoBuf proto, @NotNull ProtobufReader reader, @NotNull SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        this.proto = proto;
        this.reader = reader;
        this.descriptor = descriptor;
        this.elementMarker = new ElementMarker(descriptor, new ProtobufDecoder$elementMarker$1(this));
        populateCache(descriptor);
    }

    @Override // kotlinx.serialization.encoding.Decoder, kotlinx.serialization.encoding.CompositeDecoder
    @NotNull
    public SerializersModule getSerializersModule() {
        return this.proto.getSerializersModule();
    }

    public final void populateCache(@NotNull SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        int elementsCount = descriptor.getElementsCount();
        if (elementsCount < 32) {
            int[] iArr = new int[elementsCount + 1];
            for (int i = 0; i < elementsCount; i++) {
                int extractProtoId = HelpersKt.extractProtoId(descriptor, i, false);
                if (extractProtoId <= elementsCount) {
                    iArr[extractProtoId] = i;
                } else {
                    populateCacheMap(descriptor, elementsCount);
                    return;
                }
            }
            this.indexCache = iArr;
            return;
        }
        populateCacheMap(descriptor, elementsCount);
    }

    private final void populateCacheMap(SerialDescriptor serialDescriptor, int i) {
        HashMap hashMap = new HashMap(i);
        for (int i2 = 0; i2 < i; i2++) {
            hashMap.put(Integer.valueOf(HelpersKt.extractProtoId(serialDescriptor, i2, false)), Integer.valueOf(i2));
        }
        this.sparseIndexCache = hashMap;
    }

    private final int getIndexByTag(int i) {
        int[] iArr = this.indexCache;
        if (iArr != null) {
            if (i < 0 || i > ArraysKt.getLastIndex(iArr)) {
                return -1;
            }
            return iArr[i];
        }
        return getIndexByTagSlowPath(i);
    }

    private final int getIndexByTagSlowPath(int i) {
        Map map = this.sparseIndexCache;
        Intrinsics.checkNotNull(map);
        Object obj = map.get(Integer.valueOf(i));
        if (obj == null) {
            obj = -1;
        }
        return ((Number) obj).intValue();
    }

    private final int findIndexByTag(SerialDescriptor serialDescriptor, int i) {
        return (i >= serialDescriptor.getElementsCount() || i < 0 || HelpersKt.extractProtoId(serialDescriptor, i, true) != i) ? findIndexByTagSlowPath(serialDescriptor, i) : i;
    }

    private final int findIndexByTagSlowPath(SerialDescriptor serialDescriptor, int i) {
        int elementsCount = serialDescriptor.getElementsCount();
        for (int i2 = 0; i2 < elementsCount; i2++) {
            if (HelpersKt.extractProtoId(serialDescriptor, i2, true) == i) {
                return i2;
            }
        }
        throw new ProtobufDecodingException(i + " is not among valid " + this.descriptor.getSerialName() + " enum proto numbers");
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufTaggedDecoder, kotlinx.serialization.encoding.Decoder
    public CompositeDecoder beginStructure(SerialDescriptor descriptor) {
        ProtobufReader makeDelimitedForced;
        ProtobufReader makeDelimited;
        ProtobufReader makeDelimited2;
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        SerialKind kind = descriptor.getKind();
        StructureKind.LIST list = StructureKind.LIST.INSTANCE;
        if (Intrinsics.areEqual(kind, list)) {
            long currentTagOrDefault = getCurrentTagOrDefault();
            if (Intrinsics.areEqual(this.descriptor.getKind(), list) && currentTagOrDefault != 19500 && !Intrinsics.areEqual(this.descriptor, descriptor)) {
                makeDelimited2 = ProtobufDecodingKt.makeDelimited(this.reader, currentTagOrDefault);
                makeDelimited2.readTag();
                return new RepeatedDecoder(this.proto, makeDelimited2, ProtoIntegerType.DEFAULT.getSignature$kotlinx_serialization_protobuf() | 1, descriptor);
            }
            if (this.reader.currentType == 2 && HelpersKt.isPackable(descriptor.getElementDescriptor(0))) {
                return new PackedArrayDecoder(this.proto, new ProtobufReader(this.reader.objectInput()), descriptor);
            }
            return new RepeatedDecoder(this.proto, this.reader, currentTagOrDefault, descriptor);
        }
        if (Intrinsics.areEqual(kind, StructureKind.CLASS.INSTANCE) ? true : Intrinsics.areEqual(kind, StructureKind.OBJECT.INSTANCE) ? true : kind instanceof PolymorphicKind) {
            long currentTagOrDefault2 = getCurrentTagOrDefault();
            if (currentTagOrDefault2 == 19500 && Intrinsics.areEqual(this.descriptor, descriptor)) {
                return this;
            }
            ProtoBuf protoBuf = this.proto;
            makeDelimited = ProtobufDecodingKt.makeDelimited(this.reader, currentTagOrDefault2);
            return new ProtobufDecoder(protoBuf, makeDelimited, descriptor);
        }
        if (Intrinsics.areEqual(kind, StructureKind.MAP.INSTANCE)) {
            ProtoBuf protoBuf2 = this.proto;
            makeDelimitedForced = ProtobufDecodingKt.makeDelimitedForced(this.reader, getCurrentTagOrDefault());
            return new MapEntryReader(protoBuf2, makeDelimitedForced, getCurrentTagOrDefault(), descriptor);
        }
        throw new SerializationException("Primitives are not supported at top-level");
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufTaggedDecoder
    protected boolean decodeTaggedBoolean(long j) {
        int decodeTaggedInt = decodeTaggedInt(j);
        if (decodeTaggedInt == 0) {
            return false;
        }
        if (decodeTaggedInt == 1) {
            return true;
        }
        throw new SerializationException("Unexpected boolean value: " + decodeTaggedInt);
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufTaggedDecoder
    protected byte decodeTaggedByte(long j) {
        return (byte) decodeTaggedInt(j);
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufTaggedDecoder
    protected short decodeTaggedShort(long j) {
        return (short) decodeTaggedInt(j);
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufTaggedDecoder
    protected int decodeTaggedInt(long j) {
        if (j == 19500) {
            return this.reader.readInt32NoTag();
        }
        return this.reader.readInt(HelpersKt.getIntegerType(j));
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufTaggedDecoder
    protected long decodeTaggedLong(long j) {
        if (j == 19500) {
            return this.reader.readLongNoTag();
        }
        return this.reader.readLong(HelpersKt.getIntegerType(j));
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufTaggedDecoder
    protected float decodeTaggedFloat(long j) {
        if (j == 19500) {
            return this.reader.readFloatNoTag();
        }
        return this.reader.readFloat();
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufTaggedDecoder
    protected double decodeTaggedDouble(long j) {
        if (j == 19500) {
            return this.reader.readDoubleNoTag();
        }
        return this.reader.readDouble();
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufTaggedDecoder
    protected char decodeTaggedChar(long j) {
        return (char) decodeTaggedInt(j);
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufTaggedDecoder
    @NotNull
    protected String decodeTaggedString(long j) {
        if (j == 19500) {
            return this.reader.readStringNoTag();
        }
        return this.reader.readString();
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufTaggedDecoder
    protected int decodeTaggedEnum(long j, @NotNull SerialDescriptor enumDescription) {
        Intrinsics.checkNotNullParameter(enumDescription, "enumDescription");
        return findIndexByTag(enumDescription, decodeTaggedInt(j));
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufTaggedDecoder, kotlinx.serialization.encoding.Decoder
    public <T> T decodeSerializableValue(@NotNull DeserializationStrategy<? extends T> deserializer) {
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        return (T) decodeSerializableValue(deserializer, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.protobuf.internal.ProtobufTaggedDecoder
    protected <T> T decodeSerializableValue(@NotNull DeserializationStrategy<? extends T> deserializer, @Nullable T t) {
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        if (deserializer instanceof MapLikeSerializer) {
            return (T) deserializeMap(deserializer, t);
        }
        if (Intrinsics.areEqual(deserializer.getDescriptor(), BuiltinSerializersKt.ByteArraySerializer().getDescriptor())) {
            return (T) deserializeByteArray((byte[]) t);
        }
        if (deserializer instanceof AbstractCollectionSerializer) {
            return (T) ((AbstractCollectionSerializer) deserializer).merge(this, t);
        }
        return deserializer.deserialize(this);
    }

    private final byte[] deserializeByteArray(byte[] bArr) {
        byte[] readByteArray;
        if (getCurrentTagOrDefault() == 19500) {
            readByteArray = this.reader.readByteArrayNoTag();
        } else {
            readByteArray = this.reader.readByteArray();
        }
        return bArr == null ? readByteArray : ArraysKt.plus(bArr, readByteArray);
    }

    private final Object deserializeMap(DeserializationStrategy deserializationStrategy, Object obj) {
        Intrinsics.checkNotNull(deserializationStrategy, "null cannot be cast to non-null type kotlinx.serialization.internal.MapLikeSerializer<kotlin.Any?, kotlin.Any?, T of kotlinx.serialization.protobuf.internal.ProtobufDecoder.deserializeMap, *>");
        MapLikeSerializer mapLikeSerializer = (MapLikeSerializer) deserializationStrategy;
        KSerializer MapEntrySerializer = BuiltinSerializersKt.MapEntrySerializer(mapLikeSerializer.getKeySerializer(), mapLikeSerializer.getValueSerializer());
        Map map = obj instanceof Map ? (Map) obj : null;
        Set entrySet = map != null ? map.entrySet() : null;
        KSerializer SetSerializer = BuiltinSerializersKt.SetSerializer(MapEntrySerializer);
        Intrinsics.checkNotNull(SetSerializer, "null cannot be cast to non-null type kotlinx.serialization.internal.AbstractCollectionSerializer<kotlin.collections.Map.Entry<kotlin.Any?, kotlin.Any?>, kotlin.collections.Set<kotlin.collections.Map.Entry<kotlin.Any?, kotlin.Any?>>, *>");
        Set<Map.Entry> set = (Set) ((AbstractCollectionSerializer) SetSerializer).merge(this, entrySet);
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(set, 10)), 16));
        for (Map.Entry entry : set) {
            linkedHashMap.put(entry.getKey(), entry.getValue());
        }
        return linkedHashMap;
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufTaggedDecoder
    protected long getTag(@NotNull SerialDescriptor serialDescriptor, int i) {
        Intrinsics.checkNotNullParameter(serialDescriptor, "<this>");
        return HelpersKt.extractParameters(serialDescriptor, i);
    }

    public int decodeElementIndex(@NotNull SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        while (true) {
            int readTag = this.reader.readTag();
            if (readTag == -1) {
                return this.elementMarker.nextUnmarkedIndex();
            }
            int indexByTag = getIndexByTag(readTag);
            if (indexByTag == -1) {
                this.reader.skipElement();
            } else {
                this.elementMarker.mark(indexByTag);
                return indexByTag;
            }
        }
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufTaggedDecoder, kotlinx.serialization.encoding.Decoder
    public boolean decodeNotNullMark() {
        return !this.nullValue;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean readIfAbsent(SerialDescriptor serialDescriptor, int i) {
        if (!serialDescriptor.isElementOptional(i)) {
            SerialDescriptor elementDescriptor = serialDescriptor.getElementDescriptor(i);
            SerialKind kind = elementDescriptor.getKind();
            if (Intrinsics.areEqual(kind, StructureKind.MAP.INSTANCE) || Intrinsics.areEqual(kind, StructureKind.LIST.INSTANCE)) {
                this.nullValue = false;
                return true;
            }
            if (elementDescriptor.isNullable()) {
                this.nullValue = true;
                return true;
            }
        }
        return false;
    }
}
