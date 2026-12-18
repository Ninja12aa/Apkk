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

/* compiled from: MemoryDump.kt */
/* loaded from: classes.dex */
public final class MemoryDump extends Message {
    public static final ProtoAdapter ADAPTER;
    public static final Companion Companion = new Companion(null);
    private final ArmMTEMetadata arm_mte_metadata;
    private final long begin_address;
    private final String mapping_name;
    private final ByteString memory;
    private final String register_name;

    public final String getRegister_name() {
        return this.register_name;
    }

    public final String getMapping_name() {
        return this.mapping_name;
    }

    public final long getBegin_address() {
        return this.begin_address;
    }

    public final ByteString getMemory() {
        return this.memory;
    }

    public final ArmMTEMetadata getArm_mte_metadata() {
        return this.arm_mte_metadata;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MemoryDump(String register_name, String mapping_name, long j, ByteString memory, ArmMTEMetadata armMTEMetadata, ByteString unknownFields) {
        super(ADAPTER, unknownFields);
        Intrinsics.checkNotNullParameter(register_name, "register_name");
        Intrinsics.checkNotNullParameter(mapping_name, "mapping_name");
        Intrinsics.checkNotNullParameter(memory, "memory");
        Intrinsics.checkNotNullParameter(unknownFields, "unknownFields");
        this.register_name = register_name;
        this.mapping_name = mapping_name;
        this.begin_address = j;
        this.memory = memory;
        this.arm_mte_metadata = armMTEMetadata;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MemoryDump)) {
            return false;
        }
        MemoryDump memoryDump = (MemoryDump) obj;
        return Intrinsics.areEqual(unknownFields(), memoryDump.unknownFields()) && Intrinsics.areEqual(this.register_name, memoryDump.register_name) && Intrinsics.areEqual(this.mapping_name, memoryDump.mapping_name) && this.begin_address == memoryDump.begin_address && Intrinsics.areEqual(this.memory, memoryDump.memory) && Intrinsics.areEqual(this.arm_mte_metadata, memoryDump.arm_mte_metadata);
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i != 0) {
            return i;
        }
        int hashCode = ((((((((unknownFields().hashCode() * 37) + this.register_name.hashCode()) * 37) + this.mapping_name.hashCode()) * 37) + Long.hashCode(this.begin_address)) * 37) + this.memory.hashCode()) * 37;
        ArmMTEMetadata armMTEMetadata = this.arm_mte_metadata;
        int hashCode2 = hashCode + (armMTEMetadata != null ? armMTEMetadata.hashCode() : 0);
        this.hashCode = hashCode2;
        return hashCode2;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("register_name=" + Internal.sanitize(this.register_name));
        arrayList.add("mapping_name=" + Internal.sanitize(this.mapping_name));
        arrayList.add("begin_address=" + this.begin_address);
        arrayList.add("memory=" + this.memory);
        if (this.arm_mte_metadata != null) {
            arrayList.add("arm_mte_metadata=" + this.arm_mte_metadata);
        }
        return CollectionsKt.joinToString$default(arrayList, ", ", "MemoryDump{", "}", 0, null, null, 56, null);
    }

    /* compiled from: MemoryDump.kt */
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
        final KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(MemoryDump.class);
        final Syntax syntax = Syntax.PROTO_3;
        ADAPTER = new ProtoAdapter(fieldEncoding, orCreateKotlinClass, syntax) { // from class: MemoryDump$Companion$ADAPTER$1
            @Override // com.squareup.wire.ProtoAdapter
            public int encodedSize(MemoryDump value) {
                Intrinsics.checkNotNullParameter(value, "value");
                int size = value.unknownFields().size();
                if (!Intrinsics.areEqual(value.getRegister_name(), "")) {
                    size += ProtoAdapter.STRING.encodedSizeWithTag(1, value.getRegister_name());
                }
                if (!Intrinsics.areEqual(value.getMapping_name(), "")) {
                    size += ProtoAdapter.STRING.encodedSizeWithTag(2, value.getMapping_name());
                }
                if (value.getBegin_address() != 0) {
                    size += ProtoAdapter.UINT64.encodedSizeWithTag(3, Long.valueOf(value.getBegin_address()));
                }
                if (!Intrinsics.areEqual(value.getMemory(), ByteString.EMPTY)) {
                    size += ProtoAdapter.BYTES.encodedSizeWithTag(4, value.getMemory());
                }
                return size + ArmMTEMetadata.ADAPTER.encodedSizeWithTag(6, value.getArm_mte_metadata());
            }

            @Override // com.squareup.wire.ProtoAdapter
            public void encode(ProtoWriter writer, MemoryDump value) {
                Intrinsics.checkNotNullParameter(writer, "writer");
                Intrinsics.checkNotNullParameter(value, "value");
                if (!Intrinsics.areEqual(value.getRegister_name(), "")) {
                    ProtoAdapter.STRING.encodeWithTag(writer, 1, value.getRegister_name());
                }
                if (!Intrinsics.areEqual(value.getMapping_name(), "")) {
                    ProtoAdapter.STRING.encodeWithTag(writer, 2, value.getMapping_name());
                }
                if (value.getBegin_address() != 0) {
                    ProtoAdapter.UINT64.encodeWithTag(writer, 3, Long.valueOf(value.getBegin_address()));
                }
                if (!Intrinsics.areEqual(value.getMemory(), ByteString.EMPTY)) {
                    ProtoAdapter.BYTES.encodeWithTag(writer, 4, value.getMemory());
                }
                ArmMTEMetadata.ADAPTER.encodeWithTag(writer, 6, value.getArm_mte_metadata());
                writer.writeBytes(value.unknownFields());
            }

            @Override // com.squareup.wire.ProtoAdapter
            public MemoryDump decode(ProtoReader reader) {
                Intrinsics.checkNotNullParameter(reader, "reader");
                Object obj = ByteString.EMPTY;
                long beginMessage = reader.beginMessage();
                Object obj2 = "";
                Object obj3 = null;
                long j = 0;
                Object obj4 = "";
                while (true) {
                    int nextTag = reader.nextTag();
                    if (nextTag == -1) {
                        return new MemoryDump((String) obj2, (String) obj4, j, (ByteString) obj, (ArmMTEMetadata) obj3, reader.endMessageAndGetUnknownFields(beginMessage));
                    }
                    if (nextTag == 1) {
                        obj2 = ProtoAdapter.STRING.decode(reader);
                    } else if (nextTag == 2) {
                        obj4 = ProtoAdapter.STRING.decode(reader);
                    } else if (nextTag == 3) {
                        j = ((Number) ProtoAdapter.UINT64.decode(reader)).longValue();
                    } else if (nextTag == 4) {
                        obj = ProtoAdapter.BYTES.decode(reader);
                    } else if (nextTag == 6) {
                        obj3 = ArmMTEMetadata.ADAPTER.decode(reader);
                    } else {
                        reader.readUnknownField(nextTag);
                    }
                }
            }
        };
    }
}
