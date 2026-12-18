package defpackage;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.Syntax;
import com.squareup.wire.internal.Internal;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import okio.ByteString;

/* compiled from: MemoryMapping.kt */
/* loaded from: classes.dex */
public final class MemoryMapping extends Message {
    public static final ProtoAdapter ADAPTER;
    public static final Companion Companion = new Companion(null);
    private final long begin_address;
    private final String build_id;
    private final long end_address;
    private final boolean execute;
    private final long load_bias;
    private final String mapping_name;
    private final long offset;
    private final boolean read;
    private final boolean write;

    public final long getBegin_address() {
        return this.begin_address;
    }

    public final long getEnd_address() {
        return this.end_address;
    }

    public final long getOffset() {
        return this.offset;
    }

    public final boolean getRead() {
        return this.read;
    }

    public final boolean getWrite() {
        return this.write;
    }

    public final boolean getExecute() {
        return this.execute;
    }

    public final String getMapping_name() {
        return this.mapping_name;
    }

    public final String getBuild_id() {
        return this.build_id;
    }

    public final long getLoad_bias() {
        return this.load_bias;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MemoryMapping(long j, long j2, long j3, boolean z, boolean z2, boolean z3, String mapping_name, String build_id, long j4, ByteString unknownFields) {
        super(ADAPTER, unknownFields);
        Intrinsics.checkNotNullParameter(mapping_name, "mapping_name");
        Intrinsics.checkNotNullParameter(build_id, "build_id");
        Intrinsics.checkNotNullParameter(unknownFields, "unknownFields");
        this.begin_address = j;
        this.end_address = j2;
        this.offset = j3;
        this.read = z;
        this.write = z2;
        this.execute = z3;
        this.mapping_name = mapping_name;
        this.build_id = build_id;
        this.load_bias = j4;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MemoryMapping)) {
            return false;
        }
        MemoryMapping memoryMapping = (MemoryMapping) obj;
        return Intrinsics.areEqual(unknownFields(), memoryMapping.unknownFields()) && this.begin_address == memoryMapping.begin_address && this.end_address == memoryMapping.end_address && this.offset == memoryMapping.offset && this.read == memoryMapping.read && this.write == memoryMapping.write && this.execute == memoryMapping.execute && Intrinsics.areEqual(this.mapping_name, memoryMapping.mapping_name) && Intrinsics.areEqual(this.build_id, memoryMapping.build_id) && this.load_bias == memoryMapping.load_bias;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i != 0) {
            return i;
        }
        int hashCode = (((((((((((((((((unknownFields().hashCode() * 37) + Long.hashCode(this.begin_address)) * 37) + Long.hashCode(this.end_address)) * 37) + Long.hashCode(this.offset)) * 37) + Boolean.hashCode(this.read)) * 37) + Boolean.hashCode(this.write)) * 37) + Boolean.hashCode(this.execute)) * 37) + this.mapping_name.hashCode()) * 37) + this.build_id.hashCode()) * 37) + Long.hashCode(this.load_bias);
        this.hashCode = hashCode;
        return hashCode;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("begin_address=" + this.begin_address);
        arrayList.add("end_address=" + this.end_address);
        arrayList.add("offset=" + this.offset);
        arrayList.add("read=" + this.read);
        arrayList.add("write=" + this.write);
        arrayList.add("execute=" + this.execute);
        arrayList.add("mapping_name=" + Internal.sanitize(this.mapping_name));
        arrayList.add("build_id=" + Internal.sanitize(this.build_id));
        arrayList.add("load_bias=" + this.load_bias);
        return CollectionsKt.joinToString$default(arrayList, ", ", "MemoryMapping{", "}", 0, null, null, 56, null);
    }

    /* compiled from: MemoryMapping.kt */
    /* loaded from: classes.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    static {
        final FieldEncoding fieldEncoding = FieldEncoding.LENGTH_DELIMITED;
        final KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(MemoryMapping.class);
        final Syntax syntax = Syntax.PROTO_3;
        ADAPTER = new ProtoAdapter(fieldEncoding, orCreateKotlinClass, syntax) { // from class: MemoryMapping$Companion$ADAPTER$1
            @Override // com.squareup.wire.ProtoAdapter
            public int encodedSize(MemoryMapping value) {
                Intrinsics.checkNotNullParameter(value, "value");
                int size = value.unknownFields().size();
                if (value.getBegin_address() != 0) {
                    size += ProtoAdapter.UINT64.encodedSizeWithTag(1, Long.valueOf(value.getBegin_address()));
                }
                if (value.getEnd_address() != 0) {
                    size += ProtoAdapter.UINT64.encodedSizeWithTag(2, Long.valueOf(value.getEnd_address()));
                }
                if (value.getOffset() != 0) {
                    size += ProtoAdapter.UINT64.encodedSizeWithTag(3, Long.valueOf(value.getOffset()));
                }
                if (value.getRead()) {
                    size += ProtoAdapter.BOOL.encodedSizeWithTag(4, Boolean.valueOf(value.getRead()));
                }
                if (value.getWrite()) {
                    size += ProtoAdapter.BOOL.encodedSizeWithTag(5, Boolean.valueOf(value.getWrite()));
                }
                if (value.getExecute()) {
                    size += ProtoAdapter.BOOL.encodedSizeWithTag(6, Boolean.valueOf(value.getExecute()));
                }
                if (!Intrinsics.areEqual(value.getMapping_name(), "")) {
                    size += ProtoAdapter.STRING.encodedSizeWithTag(7, value.getMapping_name());
                }
                if (!Intrinsics.areEqual(value.getBuild_id(), "")) {
                    size += ProtoAdapter.STRING.encodedSizeWithTag(8, value.getBuild_id());
                }
                return value.getLoad_bias() != 0 ? size + ProtoAdapter.UINT64.encodedSizeWithTag(9, Long.valueOf(value.getLoad_bias())) : size;
            }

            @Override // com.squareup.wire.ProtoAdapter
            public void encode(ProtoWriter writer, MemoryMapping value) {
                Intrinsics.checkNotNullParameter(writer, "writer");
                Intrinsics.checkNotNullParameter(value, "value");
                if (value.getBegin_address() != 0) {
                    ProtoAdapter.UINT64.encodeWithTag(writer, 1, Long.valueOf(value.getBegin_address()));
                }
                if (value.getEnd_address() != 0) {
                    ProtoAdapter.UINT64.encodeWithTag(writer, 2, Long.valueOf(value.getEnd_address()));
                }
                if (value.getOffset() != 0) {
                    ProtoAdapter.UINT64.encodeWithTag(writer, 3, Long.valueOf(value.getOffset()));
                }
                if (value.getRead()) {
                    ProtoAdapter.BOOL.encodeWithTag(writer, 4, Boolean.valueOf(value.getRead()));
                }
                if (value.getWrite()) {
                    ProtoAdapter.BOOL.encodeWithTag(writer, 5, Boolean.valueOf(value.getWrite()));
                }
                if (value.getExecute()) {
                    ProtoAdapter.BOOL.encodeWithTag(writer, 6, Boolean.valueOf(value.getExecute()));
                }
                if (!Intrinsics.areEqual(value.getMapping_name(), "")) {
                    ProtoAdapter.STRING.encodeWithTag(writer, 7, value.getMapping_name());
                }
                if (!Intrinsics.areEqual(value.getBuild_id(), "")) {
                    ProtoAdapter.STRING.encodeWithTag(writer, 8, value.getBuild_id());
                }
                if (value.getLoad_bias() != 0) {
                    ProtoAdapter.UINT64.encodeWithTag(writer, 9, Long.valueOf(value.getLoad_bias()));
                }
                writer.writeBytes(value.unknownFields());
            }

            @Override // com.squareup.wire.ProtoAdapter
            public MemoryMapping decode(ProtoReader reader) {
                Intrinsics.checkNotNullParameter(reader, "reader");
                long beginMessage = reader.beginMessage();
                Object obj = "";
                long j = 0;
                long j2 = 0;
                long j3 = 0;
                long j4 = 0;
                boolean z = false;
                boolean z2 = false;
                boolean z3 = false;
                Object obj2 = "";
                while (true) {
                    int nextTag = reader.nextTag();
                    if (nextTag != -1) {
                        switch (nextTag) {
                            case 1:
                                j = ((Number) ProtoAdapter.UINT64.decode(reader)).longValue();
                                break;
                            case 2:
                                j2 = ((Number) ProtoAdapter.UINT64.decode(reader)).longValue();
                                break;
                            case 3:
                                j3 = ((Number) ProtoAdapter.UINT64.decode(reader)).longValue();
                                break;
                            case 4:
                                z = ((Boolean) ProtoAdapter.BOOL.decode(reader)).booleanValue();
                                break;
                            case 5:
                                z2 = ((Boolean) ProtoAdapter.BOOL.decode(reader)).booleanValue();
                                break;
                            case 6:
                                z3 = ((Boolean) ProtoAdapter.BOOL.decode(reader)).booleanValue();
                                break;
                            case 7:
                                obj = ProtoAdapter.STRING.decode(reader);
                                break;
                            case 8:
                                obj2 = ProtoAdapter.STRING.decode(reader);
                                break;
                            case 9:
                                j4 = ((Number) ProtoAdapter.UINT64.decode(reader)).longValue();
                                break;
                            default:
                                reader.readUnknownField(nextTag);
                                break;
                        }
                    } else {
                        return new MemoryMapping(j, j2, j3, z, z2, z3, (String) obj, (String) obj2, j4, reader.endMessageAndGetUnknownFields(beginMessage));
                    }
                }
            }
        };
    }
}
