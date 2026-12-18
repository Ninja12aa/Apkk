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

/* compiled from: FD.kt */
/* loaded from: classes.dex */
public final class FD extends Message {
    public static final ProtoAdapter ADAPTER;
    public static final Companion Companion = new Companion(null);
    private final int fd;
    private final String owner;
    private final String path;
    private final long tag;

    public final int getFd() {
        return this.fd;
    }

    public final String getPath() {
        return this.path;
    }

    public final String getOwner() {
        return this.owner;
    }

    public final long getTag() {
        return this.tag;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FD(int i, String path, String owner, long j, ByteString unknownFields) {
        super(ADAPTER, unknownFields);
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(unknownFields, "unknownFields");
        this.fd = i;
        this.path = path;
        this.owner = owner;
        this.tag = j;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FD)) {
            return false;
        }
        FD fd = (FD) obj;
        return Intrinsics.areEqual(unknownFields(), fd.unknownFields()) && this.fd == fd.fd && Intrinsics.areEqual(this.path, fd.path) && Intrinsics.areEqual(this.owner, fd.owner) && this.tag == fd.tag;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i != 0) {
            return i;
        }
        int hashCode = (((((((unknownFields().hashCode() * 37) + Integer.hashCode(this.fd)) * 37) + this.path.hashCode()) * 37) + this.owner.hashCode()) * 37) + Long.hashCode(this.tag);
        this.hashCode = hashCode;
        return hashCode;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("fd=" + this.fd);
        arrayList.add("path=" + Internal.sanitize(this.path));
        arrayList.add("owner=" + Internal.sanitize(this.owner));
        arrayList.add("tag=" + this.tag);
        return CollectionsKt.joinToString$default(arrayList, ", ", "FD{", "}", 0, null, null, 56, null);
    }

    /* compiled from: FD.kt */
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
        final KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(FD.class);
        final Syntax syntax = Syntax.PROTO_3;
        ADAPTER = new ProtoAdapter(fieldEncoding, orCreateKotlinClass, syntax) { // from class: FD$Companion$ADAPTER$1
            @Override // com.squareup.wire.ProtoAdapter
            public int encodedSize(FD value) {
                Intrinsics.checkNotNullParameter(value, "value");
                int size = value.unknownFields().size();
                if (value.getFd() != 0) {
                    size += ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(value.getFd()));
                }
                if (!Intrinsics.areEqual(value.getPath(), "")) {
                    size += ProtoAdapter.STRING.encodedSizeWithTag(2, value.getPath());
                }
                if (!Intrinsics.areEqual(value.getOwner(), "")) {
                    size += ProtoAdapter.STRING.encodedSizeWithTag(3, value.getOwner());
                }
                return value.getTag() != 0 ? size + ProtoAdapter.UINT64.encodedSizeWithTag(4, Long.valueOf(value.getTag())) : size;
            }

            @Override // com.squareup.wire.ProtoAdapter
            public void encode(ProtoWriter writer, FD value) {
                Intrinsics.checkNotNullParameter(writer, "writer");
                Intrinsics.checkNotNullParameter(value, "value");
                if (value.getFd() != 0) {
                    ProtoAdapter.INT32.encodeWithTag(writer, 1, Integer.valueOf(value.getFd()));
                }
                if (!Intrinsics.areEqual(value.getPath(), "")) {
                    ProtoAdapter.STRING.encodeWithTag(writer, 2, value.getPath());
                }
                if (!Intrinsics.areEqual(value.getOwner(), "")) {
                    ProtoAdapter.STRING.encodeWithTag(writer, 3, value.getOwner());
                }
                if (value.getTag() != 0) {
                    ProtoAdapter.UINT64.encodeWithTag(writer, 4, Long.valueOf(value.getTag()));
                }
                writer.writeBytes(value.unknownFields());
            }

            @Override // com.squareup.wire.ProtoAdapter
            public FD decode(ProtoReader reader) {
                Intrinsics.checkNotNullParameter(reader, "reader");
                long beginMessage = reader.beginMessage();
                Object obj = "";
                long j = 0;
                int i = 0;
                Object obj2 = "";
                while (true) {
                    long j2 = j;
                    while (true) {
                        int nextTag = reader.nextTag();
                        if (nextTag == -1) {
                            return new FD(i, (String) obj, (String) obj2, j2, reader.endMessageAndGetUnknownFields(beginMessage));
                        }
                        if (nextTag == 1) {
                            i = ((Number) ProtoAdapter.INT32.decode(reader)).intValue();
                        } else if (nextTag == 2) {
                            obj = ProtoAdapter.STRING.decode(reader);
                        } else if (nextTag == 3) {
                            obj2 = ProtoAdapter.STRING.decode(reader);
                        } else if (nextTag != 4) {
                            reader.readUnknownField(nextTag);
                        }
                    }
                    j = ((Number) ProtoAdapter.UINT64.decode(reader)).longValue();
                }
            }
        };
    }
}
