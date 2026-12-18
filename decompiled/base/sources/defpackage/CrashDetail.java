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

/* compiled from: CrashDetail.kt */
/* loaded from: classes.dex */
public final class CrashDetail extends Message {
    public static final ProtoAdapter ADAPTER;
    public static final Companion Companion = new Companion(null);
    private final ByteString data_;
    private final ByteString name;

    public final ByteString getName() {
        return this.name;
    }

    public final ByteString getData_() {
        return this.data_;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CrashDetail(ByteString name, ByteString data_, ByteString unknownFields) {
        super(ADAPTER, unknownFields);
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(data_, "data_");
        Intrinsics.checkNotNullParameter(unknownFields, "unknownFields");
        this.name = name;
        this.data_ = data_;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashDetail)) {
            return false;
        }
        CrashDetail crashDetail = (CrashDetail) obj;
        return Intrinsics.areEqual(unknownFields(), crashDetail.unknownFields()) && Intrinsics.areEqual(this.name, crashDetail.name) && Intrinsics.areEqual(this.data_, crashDetail.data_);
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i != 0) {
            return i;
        }
        int hashCode = (((unknownFields().hashCode() * 37) + this.name.hashCode()) * 37) + this.data_.hashCode();
        this.hashCode = hashCode;
        return hashCode;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("name=" + this.name);
        arrayList.add("data_=" + this.data_);
        return CollectionsKt.joinToString$default(arrayList, ", ", "CrashDetail{", "}", 0, null, null, 56, null);
    }

    /* compiled from: CrashDetail.kt */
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
        final KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(CrashDetail.class);
        final Syntax syntax = Syntax.PROTO_3;
        ADAPTER = new ProtoAdapter(fieldEncoding, orCreateKotlinClass, syntax) { // from class: CrashDetail$Companion$ADAPTER$1
            @Override // com.squareup.wire.ProtoAdapter
            public int encodedSize(CrashDetail value) {
                Intrinsics.checkNotNullParameter(value, "value");
                int size = value.unknownFields().size();
                ByteString name = value.getName();
                ByteString byteString = ByteString.EMPTY;
                if (!Intrinsics.areEqual(name, byteString)) {
                    size += ProtoAdapter.BYTES.encodedSizeWithTag(1, value.getName());
                }
                return !Intrinsics.areEqual(value.getData_(), byteString) ? size + ProtoAdapter.BYTES.encodedSizeWithTag(2, value.getData_()) : size;
            }

            @Override // com.squareup.wire.ProtoAdapter
            public void encode(ProtoWriter writer, CrashDetail value) {
                Intrinsics.checkNotNullParameter(writer, "writer");
                Intrinsics.checkNotNullParameter(value, "value");
                ByteString name = value.getName();
                ByteString byteString = ByteString.EMPTY;
                if (!Intrinsics.areEqual(name, byteString)) {
                    ProtoAdapter.BYTES.encodeWithTag(writer, 1, value.getName());
                }
                if (!Intrinsics.areEqual(value.getData_(), byteString)) {
                    ProtoAdapter.BYTES.encodeWithTag(writer, 2, value.getData_());
                }
                writer.writeBytes(value.unknownFields());
            }

            @Override // com.squareup.wire.ProtoAdapter
            public CrashDetail decode(ProtoReader reader) {
                Intrinsics.checkNotNullParameter(reader, "reader");
                Object obj = ByteString.EMPTY;
                long beginMessage = reader.beginMessage();
                Object obj2 = obj;
                while (true) {
                    int nextTag = reader.nextTag();
                    if (nextTag == -1) {
                        return new CrashDetail((ByteString) obj, (ByteString) obj2, reader.endMessageAndGetUnknownFields(beginMessage));
                    }
                    if (nextTag == 1) {
                        obj = ProtoAdapter.BYTES.decode(reader);
                    } else if (nextTag == 2) {
                        obj2 = ProtoAdapter.BYTES.decode(reader);
                    } else {
                        reader.readUnknownField(nextTag);
                    }
                }
            }
        };
    }
}
