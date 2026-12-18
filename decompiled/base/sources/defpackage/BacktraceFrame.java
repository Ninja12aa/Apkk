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

/* compiled from: BacktraceFrame.kt */
/* loaded from: classes.dex */
public final class BacktraceFrame extends Message {
    public static final ProtoAdapter ADAPTER;
    public static final Companion Companion = new Companion(null);
    private final String build_id;
    private final long file_map_offset;
    private final String file_name;
    private final String function_name;
    private final long function_offset;
    private final long pc;
    private final long rel_pc;
    private final long sp;

    public final long getRel_pc() {
        return this.rel_pc;
    }

    public final long getPc() {
        return this.pc;
    }

    public final long getSp() {
        return this.sp;
    }

    public final String getFunction_name() {
        return this.function_name;
    }

    public final long getFunction_offset() {
        return this.function_offset;
    }

    public final String getFile_name() {
        return this.file_name;
    }

    public final long getFile_map_offset() {
        return this.file_map_offset;
    }

    public final String getBuild_id() {
        return this.build_id;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BacktraceFrame(long j, long j2, long j3, String function_name, long j4, String file_name, long j5, String build_id, ByteString unknownFields) {
        super(ADAPTER, unknownFields);
        Intrinsics.checkNotNullParameter(function_name, "function_name");
        Intrinsics.checkNotNullParameter(file_name, "file_name");
        Intrinsics.checkNotNullParameter(build_id, "build_id");
        Intrinsics.checkNotNullParameter(unknownFields, "unknownFields");
        this.rel_pc = j;
        this.pc = j2;
        this.sp = j3;
        this.function_name = function_name;
        this.function_offset = j4;
        this.file_name = file_name;
        this.file_map_offset = j5;
        this.build_id = build_id;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BacktraceFrame)) {
            return false;
        }
        BacktraceFrame backtraceFrame = (BacktraceFrame) obj;
        return Intrinsics.areEqual(unknownFields(), backtraceFrame.unknownFields()) && this.rel_pc == backtraceFrame.rel_pc && this.pc == backtraceFrame.pc && this.sp == backtraceFrame.sp && Intrinsics.areEqual(this.function_name, backtraceFrame.function_name) && this.function_offset == backtraceFrame.function_offset && Intrinsics.areEqual(this.file_name, backtraceFrame.file_name) && this.file_map_offset == backtraceFrame.file_map_offset && Intrinsics.areEqual(this.build_id, backtraceFrame.build_id);
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i != 0) {
            return i;
        }
        int hashCode = (((((((((((((((unknownFields().hashCode() * 37) + Long.hashCode(this.rel_pc)) * 37) + Long.hashCode(this.pc)) * 37) + Long.hashCode(this.sp)) * 37) + this.function_name.hashCode()) * 37) + Long.hashCode(this.function_offset)) * 37) + this.file_name.hashCode()) * 37) + Long.hashCode(this.file_map_offset)) * 37) + this.build_id.hashCode();
        this.hashCode = hashCode;
        return hashCode;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("rel_pc=" + this.rel_pc);
        arrayList.add("pc=" + this.pc);
        arrayList.add("sp=" + this.sp);
        arrayList.add("function_name=" + Internal.sanitize(this.function_name));
        arrayList.add("function_offset=" + this.function_offset);
        arrayList.add("file_name=" + Internal.sanitize(this.file_name));
        arrayList.add("file_map_offset=" + this.file_map_offset);
        arrayList.add("build_id=" + Internal.sanitize(this.build_id));
        return CollectionsKt.joinToString$default(arrayList, ", ", "BacktraceFrame{", "}", 0, null, null, 56, null);
    }

    /* compiled from: BacktraceFrame.kt */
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
        final KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(BacktraceFrame.class);
        final Syntax syntax = Syntax.PROTO_3;
        ADAPTER = new ProtoAdapter(fieldEncoding, orCreateKotlinClass, syntax) { // from class: BacktraceFrame$Companion$ADAPTER$1
            @Override // com.squareup.wire.ProtoAdapter
            public int encodedSize(BacktraceFrame value) {
                Intrinsics.checkNotNullParameter(value, "value");
                int size = value.unknownFields().size();
                if (value.getRel_pc() != 0) {
                    size += ProtoAdapter.UINT64.encodedSizeWithTag(1, Long.valueOf(value.getRel_pc()));
                }
                if (value.getPc() != 0) {
                    size += ProtoAdapter.UINT64.encodedSizeWithTag(2, Long.valueOf(value.getPc()));
                }
                if (value.getSp() != 0) {
                    size += ProtoAdapter.UINT64.encodedSizeWithTag(3, Long.valueOf(value.getSp()));
                }
                if (!Intrinsics.areEqual(value.getFunction_name(), "")) {
                    size += ProtoAdapter.STRING.encodedSizeWithTag(4, value.getFunction_name());
                }
                if (value.getFunction_offset() != 0) {
                    size += ProtoAdapter.UINT64.encodedSizeWithTag(5, Long.valueOf(value.getFunction_offset()));
                }
                if (!Intrinsics.areEqual(value.getFile_name(), "")) {
                    size += ProtoAdapter.STRING.encodedSizeWithTag(6, value.getFile_name());
                }
                if (value.getFile_map_offset() != 0) {
                    size += ProtoAdapter.UINT64.encodedSizeWithTag(7, Long.valueOf(value.getFile_map_offset()));
                }
                return !Intrinsics.areEqual(value.getBuild_id(), "") ? size + ProtoAdapter.STRING.encodedSizeWithTag(8, value.getBuild_id()) : size;
            }

            @Override // com.squareup.wire.ProtoAdapter
            public void encode(ProtoWriter writer, BacktraceFrame value) {
                Intrinsics.checkNotNullParameter(writer, "writer");
                Intrinsics.checkNotNullParameter(value, "value");
                if (value.getRel_pc() != 0) {
                    ProtoAdapter.UINT64.encodeWithTag(writer, 1, Long.valueOf(value.getRel_pc()));
                }
                if (value.getPc() != 0) {
                    ProtoAdapter.UINT64.encodeWithTag(writer, 2, Long.valueOf(value.getPc()));
                }
                if (value.getSp() != 0) {
                    ProtoAdapter.UINT64.encodeWithTag(writer, 3, Long.valueOf(value.getSp()));
                }
                if (!Intrinsics.areEqual(value.getFunction_name(), "")) {
                    ProtoAdapter.STRING.encodeWithTag(writer, 4, value.getFunction_name());
                }
                if (value.getFunction_offset() != 0) {
                    ProtoAdapter.UINT64.encodeWithTag(writer, 5, Long.valueOf(value.getFunction_offset()));
                }
                if (!Intrinsics.areEqual(value.getFile_name(), "")) {
                    ProtoAdapter.STRING.encodeWithTag(writer, 6, value.getFile_name());
                }
                if (value.getFile_map_offset() != 0) {
                    ProtoAdapter.UINT64.encodeWithTag(writer, 7, Long.valueOf(value.getFile_map_offset()));
                }
                if (!Intrinsics.areEqual(value.getBuild_id(), "")) {
                    ProtoAdapter.STRING.encodeWithTag(writer, 8, value.getBuild_id());
                }
                writer.writeBytes(value.unknownFields());
            }

            @Override // com.squareup.wire.ProtoAdapter
            public BacktraceFrame decode(ProtoReader reader) {
                Intrinsics.checkNotNullParameter(reader, "reader");
                long beginMessage = reader.beginMessage();
                Object obj = "";
                long j = 0;
                long j2 = 0;
                long j3 = 0;
                long j4 = 0;
                long j5 = 0;
                Object obj2 = "";
                Object obj3 = obj2;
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
                                obj = ProtoAdapter.STRING.decode(reader);
                                break;
                            case 5:
                                j4 = ((Number) ProtoAdapter.UINT64.decode(reader)).longValue();
                                break;
                            case 6:
                                obj2 = ProtoAdapter.STRING.decode(reader);
                                break;
                            case 7:
                                j5 = ((Number) ProtoAdapter.UINT64.decode(reader)).longValue();
                                break;
                            case 8:
                                obj3 = ProtoAdapter.STRING.decode(reader);
                                break;
                            default:
                                reader.readUnknownField(nextTag);
                                break;
                        }
                    } else {
                        return new BacktraceFrame(j, j2, j3, (String) obj, j4, (String) obj2, j5, (String) obj3, reader.endMessageAndGetUnknownFields(beginMessage));
                    }
                }
            }
        };
    }
}
