package defpackage;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.Syntax;
import com.squareup.wire.internal.Internal;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import okio.ByteString;

/* compiled from: HeapObject.kt */
/* loaded from: classes.dex */
public final class HeapObject extends Message {
    public static final ProtoAdapter ADAPTER;
    public static final Companion Companion = new Companion(null);
    private final long address;
    private final List allocation_backtrace;
    private final long allocation_tid;
    private final List deallocation_backtrace;
    private final long deallocation_tid;
    private final long size;

    public final long getAddress() {
        return this.address;
    }

    public final long getSize() {
        return this.size;
    }

    public final long getAllocation_tid() {
        return this.allocation_tid;
    }

    public final long getDeallocation_tid() {
        return this.deallocation_tid;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeapObject(long j, long j2, long j3, List allocation_backtrace, long j4, List deallocation_backtrace, ByteString unknownFields) {
        super(ADAPTER, unknownFields);
        Intrinsics.checkNotNullParameter(allocation_backtrace, "allocation_backtrace");
        Intrinsics.checkNotNullParameter(deallocation_backtrace, "deallocation_backtrace");
        Intrinsics.checkNotNullParameter(unknownFields, "unknownFields");
        this.address = j;
        this.size = j2;
        this.allocation_tid = j3;
        this.deallocation_tid = j4;
        this.allocation_backtrace = Internal.immutableCopyOf("allocation_backtrace", allocation_backtrace);
        this.deallocation_backtrace = Internal.immutableCopyOf("deallocation_backtrace", deallocation_backtrace);
    }

    public final List getAllocation_backtrace() {
        return this.allocation_backtrace;
    }

    public final List getDeallocation_backtrace() {
        return this.deallocation_backtrace;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof HeapObject)) {
            return false;
        }
        HeapObject heapObject = (HeapObject) obj;
        return Intrinsics.areEqual(unknownFields(), heapObject.unknownFields()) && this.address == heapObject.address && this.size == heapObject.size && this.allocation_tid == heapObject.allocation_tid && Intrinsics.areEqual(this.allocation_backtrace, heapObject.allocation_backtrace) && this.deallocation_tid == heapObject.deallocation_tid && Intrinsics.areEqual(this.deallocation_backtrace, heapObject.deallocation_backtrace);
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i != 0) {
            return i;
        }
        int hashCode = (((((((((((unknownFields().hashCode() * 37) + Long.hashCode(this.address)) * 37) + Long.hashCode(this.size)) * 37) + Long.hashCode(this.allocation_tid)) * 37) + this.allocation_backtrace.hashCode()) * 37) + Long.hashCode(this.deallocation_tid)) * 37) + this.deallocation_backtrace.hashCode();
        this.hashCode = hashCode;
        return hashCode;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("address=" + this.address);
        arrayList.add("size=" + this.size);
        arrayList.add("allocation_tid=" + this.allocation_tid);
        if (!this.allocation_backtrace.isEmpty()) {
            arrayList.add("allocation_backtrace=" + this.allocation_backtrace);
        }
        arrayList.add("deallocation_tid=" + this.deallocation_tid);
        if (!this.deallocation_backtrace.isEmpty()) {
            arrayList.add("deallocation_backtrace=" + this.deallocation_backtrace);
        }
        return CollectionsKt.joinToString$default(arrayList, ", ", "HeapObject{", "}", 0, null, null, 56, null);
    }

    /* compiled from: HeapObject.kt */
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
        final KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(HeapObject.class);
        final Syntax syntax = Syntax.PROTO_3;
        ADAPTER = new ProtoAdapter(fieldEncoding, orCreateKotlinClass, syntax) { // from class: HeapObject$Companion$ADAPTER$1
            @Override // com.squareup.wire.ProtoAdapter
            public int encodedSize(HeapObject value) {
                Intrinsics.checkNotNullParameter(value, "value");
                int size = value.unknownFields().size();
                if (value.getAddress() != 0) {
                    size += ProtoAdapter.UINT64.encodedSizeWithTag(1, Long.valueOf(value.getAddress()));
                }
                if (value.getSize() != 0) {
                    size += ProtoAdapter.UINT64.encodedSizeWithTag(2, Long.valueOf(value.getSize()));
                }
                if (value.getAllocation_tid() != 0) {
                    size += ProtoAdapter.UINT64.encodedSizeWithTag(3, Long.valueOf(value.getAllocation_tid()));
                }
                ProtoAdapter protoAdapter = BacktraceFrame.ADAPTER;
                int encodedSizeWithTag = size + protoAdapter.asRepeated().encodedSizeWithTag(4, value.getAllocation_backtrace());
                if (value.getDeallocation_tid() != 0) {
                    encodedSizeWithTag += ProtoAdapter.UINT64.encodedSizeWithTag(5, Long.valueOf(value.getDeallocation_tid()));
                }
                return encodedSizeWithTag + protoAdapter.asRepeated().encodedSizeWithTag(6, value.getDeallocation_backtrace());
            }

            @Override // com.squareup.wire.ProtoAdapter
            public void encode(ProtoWriter writer, HeapObject value) {
                Intrinsics.checkNotNullParameter(writer, "writer");
                Intrinsics.checkNotNullParameter(value, "value");
                if (value.getAddress() != 0) {
                    ProtoAdapter.UINT64.encodeWithTag(writer, 1, Long.valueOf(value.getAddress()));
                }
                if (value.getSize() != 0) {
                    ProtoAdapter.UINT64.encodeWithTag(writer, 2, Long.valueOf(value.getSize()));
                }
                if (value.getAllocation_tid() != 0) {
                    ProtoAdapter.UINT64.encodeWithTag(writer, 3, Long.valueOf(value.getAllocation_tid()));
                }
                ProtoAdapter protoAdapter = BacktraceFrame.ADAPTER;
                protoAdapter.asRepeated().encodeWithTag(writer, 4, value.getAllocation_backtrace());
                if (value.getDeallocation_tid() != 0) {
                    ProtoAdapter.UINT64.encodeWithTag(writer, 5, Long.valueOf(value.getDeallocation_tid()));
                }
                protoAdapter.asRepeated().encodeWithTag(writer, 6, value.getDeallocation_backtrace());
                writer.writeBytes(value.unknownFields());
            }

            @Override // com.squareup.wire.ProtoAdapter
            public HeapObject decode(ProtoReader reader) {
                Intrinsics.checkNotNullParameter(reader, "reader");
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                long beginMessage = reader.beginMessage();
                long j = 0;
                long j2 = 0;
                long j3 = 0;
                long j4 = 0;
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
                                arrayList.add(BacktraceFrame.ADAPTER.decode(reader));
                                break;
                            case 5:
                                j4 = ((Number) ProtoAdapter.UINT64.decode(reader)).longValue();
                                break;
                            case 6:
                                arrayList2.add(BacktraceFrame.ADAPTER.decode(reader));
                                break;
                            default:
                                reader.readUnknownField(nextTag);
                                break;
                        }
                    } else {
                        return new HeapObject(j, j2, j3, arrayList, j4, arrayList2, reader.endMessageAndGetUnknownFields(beginMessage));
                    }
                }
            }
        };
    }
}
