package defpackage;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import defpackage.MemoryError;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import okio.ByteString;

/* compiled from: MemoryError.kt */
/* loaded from: classes.dex */
public final class MemoryError extends Message {
    public static final ProtoAdapter ADAPTER;
    public static final Companion Companion = new Companion(null);
    private final HeapObject heap;
    private final Tool tool;
    private final Type type;

    public final Tool getTool() {
        return this.tool;
    }

    public final Type getType() {
        return this.type;
    }

    public final HeapObject getHeap() {
        return this.heap;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MemoryError(Tool tool, Type type, HeapObject heapObject, ByteString unknownFields) {
        super(ADAPTER, unknownFields);
        Intrinsics.checkNotNullParameter(tool, "tool");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(unknownFields, "unknownFields");
        this.tool = tool;
        this.type = type;
        this.heap = heapObject;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MemoryError)) {
            return false;
        }
        MemoryError memoryError = (MemoryError) obj;
        return Intrinsics.areEqual(unknownFields(), memoryError.unknownFields()) && this.tool == memoryError.tool && this.type == memoryError.type && Intrinsics.areEqual(this.heap, memoryError.heap);
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i != 0) {
            return i;
        }
        int hashCode = ((((unknownFields().hashCode() * 37) + this.tool.hashCode()) * 37) + this.type.hashCode()) * 37;
        HeapObject heapObject = this.heap;
        int hashCode2 = hashCode + (heapObject != null ? heapObject.hashCode() : 0);
        this.hashCode = hashCode2;
        return hashCode2;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("tool=" + this.tool);
        arrayList.add("type=" + this.type);
        if (this.heap != null) {
            arrayList.add("heap=" + this.heap);
        }
        return CollectionsKt.joinToString$default(arrayList, ", ", "MemoryError{", "}", 0, null, null, 56, null);
    }

    /* compiled from: MemoryError.kt */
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
        final KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(MemoryError.class);
        final Syntax syntax = Syntax.PROTO_3;
        ADAPTER = new ProtoAdapter(fieldEncoding, orCreateKotlinClass, syntax) { // from class: MemoryError$Companion$ADAPTER$1
            @Override // com.squareup.wire.ProtoAdapter
            public int encodedSize(MemoryError value) {
                Intrinsics.checkNotNullParameter(value, "value");
                int size = value.unknownFields().size();
                if (value.getTool() != MemoryError.Tool.GWP_ASAN) {
                    size += MemoryError.Tool.ADAPTER.encodedSizeWithTag(1, value.getTool());
                }
                if (value.getType() != MemoryError.Type.UNKNOWN) {
                    size += MemoryError.Type.ADAPTER.encodedSizeWithTag(2, value.getType());
                }
                return size + HeapObject.ADAPTER.encodedSizeWithTag(3, value.getHeap());
            }

            @Override // com.squareup.wire.ProtoAdapter
            public void encode(ProtoWriter writer, MemoryError value) {
                Intrinsics.checkNotNullParameter(writer, "writer");
                Intrinsics.checkNotNullParameter(value, "value");
                if (value.getTool() != MemoryError.Tool.GWP_ASAN) {
                    MemoryError.Tool.ADAPTER.encodeWithTag(writer, 1, value.getTool());
                }
                if (value.getType() != MemoryError.Type.UNKNOWN) {
                    MemoryError.Type.ADAPTER.encodeWithTag(writer, 2, value.getType());
                }
                HeapObject.ADAPTER.encodeWithTag(writer, 3, value.getHeap());
                writer.writeBytes(value.unknownFields());
            }

            @Override // com.squareup.wire.ProtoAdapter
            public MemoryError decode(ProtoReader reader) {
                Intrinsics.checkNotNullParameter(reader, "reader");
                Object obj = MemoryError.Tool.GWP_ASAN;
                Object obj2 = MemoryError.Type.UNKNOWN;
                long beginMessage = reader.beginMessage();
                Object obj3 = null;
                while (true) {
                    int nextTag = reader.nextTag();
                    if (nextTag == -1) {
                        return new MemoryError((MemoryError.Tool) obj, (MemoryError.Type) obj2, (HeapObject) obj3, reader.endMessageAndGetUnknownFields(beginMessage));
                    }
                    if (nextTag == 1) {
                        try {
                            obj = MemoryError.Tool.ADAPTER.decode(reader);
                        } catch (ProtoAdapter.EnumConstantNotFoundException e) {
                            reader.addUnknownField(nextTag, FieldEncoding.VARINT, Long.valueOf(e.value));
                        }
                    } else if (nextTag == 2) {
                        try {
                            obj2 = MemoryError.Type.ADAPTER.decode(reader);
                        } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                            reader.addUnknownField(nextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        }
                    } else if (nextTag == 3) {
                        obj3 = HeapObject.ADAPTER.decode(reader);
                    } else {
                        reader.readUnknownField(nextTag);
                    }
                }
            }
        };
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: MemoryError.kt */
    /* loaded from: classes.dex */
    public static final class Tool implements WireEnum {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Tool[] $VALUES;
        public static final ProtoAdapter ADAPTER;
        public static final Companion Companion;
        public static final Tool GWP_ASAN;
        public static final Tool SCUDO;
        private final int value;

        private static final /* synthetic */ Tool[] $values() {
            return new Tool[]{GWP_ASAN, SCUDO};
        }

        private Tool(String str, int i, int i2) {
            this.value = i2;
        }

        @Override // com.squareup.wire.WireEnum
        public int getValue() {
            return this.value;
        }

        static {
            final Tool tool = new Tool("GWP_ASAN", 0, 0);
            GWP_ASAN = tool;
            SCUDO = new Tool("SCUDO", 1, 1);
            Tool[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
            Companion = new Companion(null);
            final KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Tool.class);
            final Syntax syntax = Syntax.PROTO_3;
            ADAPTER = new EnumAdapter(orCreateKotlinClass, syntax, tool) { // from class: MemoryError$Tool$Companion$ADAPTER$1
                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.squareup.wire.EnumAdapter
                public MemoryError.Tool fromValue(int i) {
                    return MemoryError.Tool.Companion.fromValue(i);
                }
            };
        }

        /* compiled from: MemoryError.kt */
        /* loaded from: classes.dex */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final Tool fromValue(int i) {
                if (i == 0) {
                    return Tool.GWP_ASAN;
                }
                if (i != 1) {
                    return null;
                }
                return Tool.SCUDO;
            }
        }

        public static Tool valueOf(String str) {
            return (Tool) Enum.valueOf(Tool.class, str);
        }

        public static Tool[] values() {
            return (Tool[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: MemoryError.kt */
    /* loaded from: classes.dex */
    public static final class Type implements WireEnum {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Type[] $VALUES;
        public static final ProtoAdapter ADAPTER;
        public static final Type BUFFER_OVERFLOW;
        public static final Type BUFFER_UNDERFLOW;
        public static final Companion Companion;
        public static final Type DOUBLE_FREE;
        public static final Type INVALID_FREE;
        public static final Type UNKNOWN;
        public static final Type USE_AFTER_FREE;
        private final int value;

        private static final /* synthetic */ Type[] $values() {
            return new Type[]{UNKNOWN, USE_AFTER_FREE, DOUBLE_FREE, INVALID_FREE, BUFFER_OVERFLOW, BUFFER_UNDERFLOW};
        }

        private Type(String str, int i, int i2) {
            this.value = i2;
        }

        @Override // com.squareup.wire.WireEnum
        public int getValue() {
            return this.value;
        }

        static {
            final Type type = new Type("UNKNOWN", 0, 0);
            UNKNOWN = type;
            USE_AFTER_FREE = new Type("USE_AFTER_FREE", 1, 1);
            DOUBLE_FREE = new Type("DOUBLE_FREE", 2, 2);
            INVALID_FREE = new Type("INVALID_FREE", 3, 3);
            BUFFER_OVERFLOW = new Type("BUFFER_OVERFLOW", 4, 4);
            BUFFER_UNDERFLOW = new Type("BUFFER_UNDERFLOW", 5, 5);
            Type[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
            Companion = new Companion(null);
            final KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Type.class);
            final Syntax syntax = Syntax.PROTO_3;
            ADAPTER = new EnumAdapter(orCreateKotlinClass, syntax, type) { // from class: MemoryError$Type$Companion$ADAPTER$1
                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.squareup.wire.EnumAdapter
                public MemoryError.Type fromValue(int i) {
                    return MemoryError.Type.Companion.fromValue(i);
                }
            };
        }

        /* compiled from: MemoryError.kt */
        /* loaded from: classes.dex */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final Type fromValue(int i) {
                if (i == 0) {
                    return Type.UNKNOWN;
                }
                if (i == 1) {
                    return Type.USE_AFTER_FREE;
                }
                if (i == 2) {
                    return Type.DOUBLE_FREE;
                }
                if (i == 3) {
                    return Type.INVALID_FREE;
                }
                if (i == 4) {
                    return Type.BUFFER_OVERFLOW;
                }
                if (i != 5) {
                    return null;
                }
                return Type.BUFFER_UNDERFLOW;
            }
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }
    }
}
