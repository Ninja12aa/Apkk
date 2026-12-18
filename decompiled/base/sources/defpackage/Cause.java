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

/* compiled from: Cause.kt */
/* loaded from: classes.dex */
public final class Cause extends Message {
    public static final ProtoAdapter ADAPTER;
    public static final Companion Companion = new Companion(null);
    private final String human_readable;
    private final MemoryError memory_error;

    public final String getHuman_readable() {
        return this.human_readable;
    }

    public final MemoryError getMemory_error() {
        return this.memory_error;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Cause(String human_readable, MemoryError memoryError, ByteString unknownFields) {
        super(ADAPTER, unknownFields);
        Intrinsics.checkNotNullParameter(human_readable, "human_readable");
        Intrinsics.checkNotNullParameter(unknownFields, "unknownFields");
        this.human_readable = human_readable;
        this.memory_error = memoryError;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Cause)) {
            return false;
        }
        Cause cause = (Cause) obj;
        return Intrinsics.areEqual(unknownFields(), cause.unknownFields()) && Intrinsics.areEqual(this.human_readable, cause.human_readable) && Intrinsics.areEqual(this.memory_error, cause.memory_error);
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i != 0) {
            return i;
        }
        int hashCode = ((unknownFields().hashCode() * 37) + this.human_readable.hashCode()) * 37;
        MemoryError memoryError = this.memory_error;
        int hashCode2 = hashCode + (memoryError != null ? memoryError.hashCode() : 0);
        this.hashCode = hashCode2;
        return hashCode2;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("human_readable=" + Internal.sanitize(this.human_readable));
        if (this.memory_error != null) {
            arrayList.add("memory_error=" + this.memory_error);
        }
        return CollectionsKt.joinToString$default(arrayList, ", ", "Cause{", "}", 0, null, null, 56, null);
    }

    /* compiled from: Cause.kt */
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
        final KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Cause.class);
        final Syntax syntax = Syntax.PROTO_3;
        ADAPTER = new ProtoAdapter(fieldEncoding, orCreateKotlinClass, syntax) { // from class: Cause$Companion$ADAPTER$1
            @Override // com.squareup.wire.ProtoAdapter
            public int encodedSize(Cause value) {
                Intrinsics.checkNotNullParameter(value, "value");
                int size = value.unknownFields().size();
                if (!Intrinsics.areEqual(value.getHuman_readable(), "")) {
                    size += ProtoAdapter.STRING.encodedSizeWithTag(1, value.getHuman_readable());
                }
                return size + MemoryError.ADAPTER.encodedSizeWithTag(2, value.getMemory_error());
            }

            @Override // com.squareup.wire.ProtoAdapter
            public void encode(ProtoWriter writer, Cause value) {
                Intrinsics.checkNotNullParameter(writer, "writer");
                Intrinsics.checkNotNullParameter(value, "value");
                if (!Intrinsics.areEqual(value.getHuman_readable(), "")) {
                    ProtoAdapter.STRING.encodeWithTag(writer, 1, value.getHuman_readable());
                }
                MemoryError.ADAPTER.encodeWithTag(writer, 2, value.getMemory_error());
                writer.writeBytes(value.unknownFields());
            }

            @Override // com.squareup.wire.ProtoAdapter
            public Cause decode(ProtoReader reader) {
                Intrinsics.checkNotNullParameter(reader, "reader");
                long beginMessage = reader.beginMessage();
                Object obj = "";
                Object obj2 = null;
                while (true) {
                    int nextTag = reader.nextTag();
                    if (nextTag == -1) {
                        return new Cause((String) obj, (MemoryError) obj2, reader.endMessageAndGetUnknownFields(beginMessage));
                    }
                    if (nextTag == 1) {
                        obj = ProtoAdapter.STRING.decode(reader);
                    } else if (nextTag == 2) {
                        obj2 = MemoryError.ADAPTER.decode(reader);
                    } else {
                        reader.readUnknownField(nextTag);
                    }
                }
            }
        };
    }
}
