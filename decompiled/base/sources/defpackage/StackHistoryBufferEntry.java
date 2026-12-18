package defpackage;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.Syntax;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import okio.ByteString;

/* compiled from: StackHistoryBufferEntry.kt */
/* loaded from: classes.dex */
public final class StackHistoryBufferEntry extends Message {
    public static final ProtoAdapter ADAPTER;
    public static final Companion Companion = new Companion(null);
    private final BacktraceFrame addr;
    private final long fp;
    private final long tag;

    public final BacktraceFrame getAddr() {
        return this.addr;
    }

    public final long getFp() {
        return this.fp;
    }

    public final long getTag() {
        return this.tag;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StackHistoryBufferEntry(BacktraceFrame backtraceFrame, long j, long j2, ByteString unknownFields) {
        super(ADAPTER, unknownFields);
        Intrinsics.checkNotNullParameter(unknownFields, "unknownFields");
        this.addr = backtraceFrame;
        this.fp = j;
        this.tag = j2;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof StackHistoryBufferEntry)) {
            return false;
        }
        StackHistoryBufferEntry stackHistoryBufferEntry = (StackHistoryBufferEntry) obj;
        return Intrinsics.areEqual(unknownFields(), stackHistoryBufferEntry.unknownFields()) && Intrinsics.areEqual(this.addr, stackHistoryBufferEntry.addr) && this.fp == stackHistoryBufferEntry.fp && this.tag == stackHistoryBufferEntry.tag;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i != 0) {
            return i;
        }
        int hashCode = unknownFields().hashCode() * 37;
        BacktraceFrame backtraceFrame = this.addr;
        int hashCode2 = ((((hashCode + (backtraceFrame != null ? backtraceFrame.hashCode() : 0)) * 37) + Long.hashCode(this.fp)) * 37) + Long.hashCode(this.tag);
        this.hashCode = hashCode2;
        return hashCode2;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList();
        if (this.addr != null) {
            arrayList.add("addr=" + this.addr);
        }
        arrayList.add("fp=" + this.fp);
        arrayList.add("tag=" + this.tag);
        return CollectionsKt.joinToString$default(arrayList, ", ", "StackHistoryBufferEntry{", "}", 0, null, null, 56, null);
    }

    /* compiled from: StackHistoryBufferEntry.kt */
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
        final KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(StackHistoryBufferEntry.class);
        final Syntax syntax = Syntax.PROTO_3;
        ADAPTER = new ProtoAdapter(fieldEncoding, orCreateKotlinClass, syntax) { // from class: StackHistoryBufferEntry$Companion$ADAPTER$1
            @Override // com.squareup.wire.ProtoAdapter
            public int encodedSize(StackHistoryBufferEntry value) {
                Intrinsics.checkNotNullParameter(value, "value");
                int size = value.unknownFields().size();
                if (value.getAddr() != null) {
                    size += BacktraceFrame.ADAPTER.encodedSizeWithTag(1, value.getAddr());
                }
                if (value.getFp() != 0) {
                    size += ProtoAdapter.UINT64.encodedSizeWithTag(2, Long.valueOf(value.getFp()));
                }
                return value.getTag() != 0 ? size + ProtoAdapter.UINT64.encodedSizeWithTag(3, Long.valueOf(value.getTag())) : size;
            }

            @Override // com.squareup.wire.ProtoAdapter
            public void encode(ProtoWriter writer, StackHistoryBufferEntry value) {
                Intrinsics.checkNotNullParameter(writer, "writer");
                Intrinsics.checkNotNullParameter(value, "value");
                if (value.getAddr() != null) {
                    BacktraceFrame.ADAPTER.encodeWithTag(writer, 1, value.getAddr());
                }
                if (value.getFp() != 0) {
                    ProtoAdapter.UINT64.encodeWithTag(writer, 2, Long.valueOf(value.getFp()));
                }
                if (value.getTag() != 0) {
                    ProtoAdapter.UINT64.encodeWithTag(writer, 3, Long.valueOf(value.getTag()));
                }
                writer.writeBytes(value.unknownFields());
            }

            @Override // com.squareup.wire.ProtoAdapter
            public StackHistoryBufferEntry decode(ProtoReader reader) {
                Intrinsics.checkNotNullParameter(reader, "reader");
                long beginMessage = reader.beginMessage();
                Object obj = null;
                long j = 0;
                long j2 = 0;
                while (true) {
                    int nextTag = reader.nextTag();
                    if (nextTag == -1) {
                        return new StackHistoryBufferEntry((BacktraceFrame) obj, j, j2, reader.endMessageAndGetUnknownFields(beginMessage));
                    }
                    if (nextTag == 1) {
                        obj = BacktraceFrame.ADAPTER.decode(reader);
                    } else if (nextTag == 2) {
                        j = ((Number) ProtoAdapter.UINT64.decode(reader)).longValue();
                    } else if (nextTag == 3) {
                        j2 = ((Number) ProtoAdapter.UINT64.decode(reader)).longValue();
                    } else {
                        reader.readUnknownField(nextTag);
                    }
                }
            }
        };
    }
}
