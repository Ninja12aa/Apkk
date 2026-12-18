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

/* compiled from: StackHistoryBuffer.kt */
/* loaded from: classes.dex */
public final class StackHistoryBuffer extends Message {
    public static final ProtoAdapter ADAPTER;
    public static final Companion Companion = new Companion(null);
    private final List entries;
    private final long tid;

    public final long getTid() {
        return this.tid;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StackHistoryBuffer(long j, List entries, ByteString unknownFields) {
        super(ADAPTER, unknownFields);
        Intrinsics.checkNotNullParameter(entries, "entries");
        Intrinsics.checkNotNullParameter(unknownFields, "unknownFields");
        this.tid = j;
        this.entries = Internal.immutableCopyOf("entries", entries);
    }

    public final List getEntries() {
        return this.entries;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof StackHistoryBuffer)) {
            return false;
        }
        StackHistoryBuffer stackHistoryBuffer = (StackHistoryBuffer) obj;
        return Intrinsics.areEqual(unknownFields(), stackHistoryBuffer.unknownFields()) && this.tid == stackHistoryBuffer.tid && Intrinsics.areEqual(this.entries, stackHistoryBuffer.entries);
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i != 0) {
            return i;
        }
        int hashCode = (((unknownFields().hashCode() * 37) + Long.hashCode(this.tid)) * 37) + this.entries.hashCode();
        this.hashCode = hashCode;
        return hashCode;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("tid=" + this.tid);
        if (!this.entries.isEmpty()) {
            arrayList.add("entries=" + this.entries);
        }
        return CollectionsKt.joinToString$default(arrayList, ", ", "StackHistoryBuffer{", "}", 0, null, null, 56, null);
    }

    /* compiled from: StackHistoryBuffer.kt */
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
        final KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(StackHistoryBuffer.class);
        final Syntax syntax = Syntax.PROTO_3;
        ADAPTER = new ProtoAdapter(fieldEncoding, orCreateKotlinClass, syntax) { // from class: StackHistoryBuffer$Companion$ADAPTER$1
            @Override // com.squareup.wire.ProtoAdapter
            public int encodedSize(StackHistoryBuffer value) {
                Intrinsics.checkNotNullParameter(value, "value");
                int size = value.unknownFields().size();
                if (value.getTid() != 0) {
                    size += ProtoAdapter.UINT64.encodedSizeWithTag(1, Long.valueOf(value.getTid()));
                }
                return size + StackHistoryBufferEntry.ADAPTER.asRepeated().encodedSizeWithTag(2, value.getEntries());
            }

            @Override // com.squareup.wire.ProtoAdapter
            public void encode(ProtoWriter writer, StackHistoryBuffer value) {
                Intrinsics.checkNotNullParameter(writer, "writer");
                Intrinsics.checkNotNullParameter(value, "value");
                if (value.getTid() != 0) {
                    ProtoAdapter.UINT64.encodeWithTag(writer, 1, Long.valueOf(value.getTid()));
                }
                StackHistoryBufferEntry.ADAPTER.asRepeated().encodeWithTag(writer, 2, value.getEntries());
                writer.writeBytes(value.unknownFields());
            }

            @Override // com.squareup.wire.ProtoAdapter
            public StackHistoryBuffer decode(ProtoReader reader) {
                Intrinsics.checkNotNullParameter(reader, "reader");
                ArrayList arrayList = new ArrayList();
                long beginMessage = reader.beginMessage();
                long j = 0;
                while (true) {
                    int nextTag = reader.nextTag();
                    if (nextTag == -1) {
                        return new StackHistoryBuffer(j, arrayList, reader.endMessageAndGetUnknownFields(beginMessage));
                    }
                    if (nextTag == 1) {
                        j = ((Number) ProtoAdapter.UINT64.decode(reader)).longValue();
                    } else if (nextTag == 2) {
                        arrayList.add(StackHistoryBufferEntry.ADAPTER.decode(reader));
                    } else {
                        reader.readUnknownField(nextTag);
                    }
                }
            }
        };
    }
}
