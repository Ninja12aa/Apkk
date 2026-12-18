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

/* compiled from: Thread.kt */
/* loaded from: classes.dex */
public final class Thread extends Message {
    public static final ProtoAdapter ADAPTER;
    public static final Companion Companion = new Companion(null);
    private final List backtrace_note;
    private final List current_backtrace;
    private final int id;
    private final List memory_dump;
    private final String name;
    private final long pac_enabled_keys;
    private final List registers;
    private final long tagged_addr_ctrl;
    private final List unreadable_elf_files;

    public final int getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final long getTagged_addr_ctrl() {
        return this.tagged_addr_ctrl;
    }

    public final long getPac_enabled_keys() {
        return this.pac_enabled_keys;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Thread(int i, String name, List registers, List backtrace_note, List unreadable_elf_files, List current_backtrace, List memory_dump, long j, long j2, ByteString unknownFields) {
        super(ADAPTER, unknownFields);
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(registers, "registers");
        Intrinsics.checkNotNullParameter(backtrace_note, "backtrace_note");
        Intrinsics.checkNotNullParameter(unreadable_elf_files, "unreadable_elf_files");
        Intrinsics.checkNotNullParameter(current_backtrace, "current_backtrace");
        Intrinsics.checkNotNullParameter(memory_dump, "memory_dump");
        Intrinsics.checkNotNullParameter(unknownFields, "unknownFields");
        this.id = i;
        this.name = name;
        this.tagged_addr_ctrl = j;
        this.pac_enabled_keys = j2;
        this.registers = Internal.immutableCopyOf("registers", registers);
        this.backtrace_note = Internal.immutableCopyOf("backtrace_note", backtrace_note);
        this.unreadable_elf_files = Internal.immutableCopyOf("unreadable_elf_files", unreadable_elf_files);
        this.current_backtrace = Internal.immutableCopyOf("current_backtrace", current_backtrace);
        this.memory_dump = Internal.immutableCopyOf("memory_dump", memory_dump);
    }

    public final List getRegisters() {
        return this.registers;
    }

    public final List getBacktrace_note() {
        return this.backtrace_note;
    }

    public final List getUnreadable_elf_files() {
        return this.unreadable_elf_files;
    }

    public final List getCurrent_backtrace() {
        return this.current_backtrace;
    }

    public final List getMemory_dump() {
        return this.memory_dump;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Thread)) {
            return false;
        }
        Thread thread = (Thread) obj;
        return Intrinsics.areEqual(unknownFields(), thread.unknownFields()) && this.id == thread.id && Intrinsics.areEqual(this.name, thread.name) && Intrinsics.areEqual(this.registers, thread.registers) && Intrinsics.areEqual(this.backtrace_note, thread.backtrace_note) && Intrinsics.areEqual(this.unreadable_elf_files, thread.unreadable_elf_files) && Intrinsics.areEqual(this.current_backtrace, thread.current_backtrace) && Intrinsics.areEqual(this.memory_dump, thread.memory_dump) && this.tagged_addr_ctrl == thread.tagged_addr_ctrl && this.pac_enabled_keys == thread.pac_enabled_keys;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i != 0) {
            return i;
        }
        int hashCode = (((((((((((((((((unknownFields().hashCode() * 37) + Integer.hashCode(this.id)) * 37) + this.name.hashCode()) * 37) + this.registers.hashCode()) * 37) + this.backtrace_note.hashCode()) * 37) + this.unreadable_elf_files.hashCode()) * 37) + this.current_backtrace.hashCode()) * 37) + this.memory_dump.hashCode()) * 37) + Long.hashCode(this.tagged_addr_ctrl)) * 37) + Long.hashCode(this.pac_enabled_keys);
        this.hashCode = hashCode;
        return hashCode;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("id=" + this.id);
        arrayList.add("name=" + Internal.sanitize(this.name));
        if (!this.registers.isEmpty()) {
            arrayList.add("registers=" + this.registers);
        }
        if (!this.backtrace_note.isEmpty()) {
            arrayList.add("backtrace_note=" + Internal.sanitize(this.backtrace_note));
        }
        if (!this.unreadable_elf_files.isEmpty()) {
            arrayList.add("unreadable_elf_files=" + Internal.sanitize(this.unreadable_elf_files));
        }
        if (!this.current_backtrace.isEmpty()) {
            arrayList.add("current_backtrace=" + this.current_backtrace);
        }
        if (!this.memory_dump.isEmpty()) {
            arrayList.add("memory_dump=" + this.memory_dump);
        }
        arrayList.add("tagged_addr_ctrl=" + this.tagged_addr_ctrl);
        arrayList.add("pac_enabled_keys=" + this.pac_enabled_keys);
        return CollectionsKt.joinToString$default(arrayList, ", ", "Thread{", "}", 0, null, null, 56, null);
    }

    /* compiled from: Thread.kt */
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
        final KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Thread.class);
        final Syntax syntax = Syntax.PROTO_3;
        ADAPTER = new ProtoAdapter(fieldEncoding, orCreateKotlinClass, syntax) { // from class: Thread$Companion$ADAPTER$1
            @Override // com.squareup.wire.ProtoAdapter
            public int encodedSize(Thread value) {
                Intrinsics.checkNotNullParameter(value, "value");
                int size = value.unknownFields().size();
                if (value.getId() != 0) {
                    size += ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(value.getId()));
                }
                if (!Intrinsics.areEqual(value.getName(), "")) {
                    size += ProtoAdapter.STRING.encodedSizeWithTag(2, value.getName());
                }
                int encodedSizeWithTag = size + Register.ADAPTER.asRepeated().encodedSizeWithTag(3, value.getRegisters());
                ProtoAdapter protoAdapter = ProtoAdapter.STRING;
                int encodedSizeWithTag2 = encodedSizeWithTag + protoAdapter.asRepeated().encodedSizeWithTag(7, value.getBacktrace_note()) + protoAdapter.asRepeated().encodedSizeWithTag(9, value.getUnreadable_elf_files()) + BacktraceFrame.ADAPTER.asRepeated().encodedSizeWithTag(4, value.getCurrent_backtrace()) + MemoryDump.ADAPTER.asRepeated().encodedSizeWithTag(5, value.getMemory_dump());
                if (value.getTagged_addr_ctrl() != 0) {
                    encodedSizeWithTag2 += ProtoAdapter.INT64.encodedSizeWithTag(6, Long.valueOf(value.getTagged_addr_ctrl()));
                }
                return value.getPac_enabled_keys() != 0 ? encodedSizeWithTag2 + ProtoAdapter.INT64.encodedSizeWithTag(8, Long.valueOf(value.getPac_enabled_keys())) : encodedSizeWithTag2;
            }

            @Override // com.squareup.wire.ProtoAdapter
            public void encode(ProtoWriter writer, Thread value) {
                Intrinsics.checkNotNullParameter(writer, "writer");
                Intrinsics.checkNotNullParameter(value, "value");
                if (value.getId() != 0) {
                    ProtoAdapter.INT32.encodeWithTag(writer, 1, Integer.valueOf(value.getId()));
                }
                if (!Intrinsics.areEqual(value.getName(), "")) {
                    ProtoAdapter.STRING.encodeWithTag(writer, 2, value.getName());
                }
                Register.ADAPTER.asRepeated().encodeWithTag(writer, 3, value.getRegisters());
                ProtoAdapter protoAdapter = ProtoAdapter.STRING;
                protoAdapter.asRepeated().encodeWithTag(writer, 7, value.getBacktrace_note());
                protoAdapter.asRepeated().encodeWithTag(writer, 9, value.getUnreadable_elf_files());
                BacktraceFrame.ADAPTER.asRepeated().encodeWithTag(writer, 4, value.getCurrent_backtrace());
                MemoryDump.ADAPTER.asRepeated().encodeWithTag(writer, 5, value.getMemory_dump());
                if (value.getTagged_addr_ctrl() != 0) {
                    ProtoAdapter.INT64.encodeWithTag(writer, 6, Long.valueOf(value.getTagged_addr_ctrl()));
                }
                if (value.getPac_enabled_keys() != 0) {
                    ProtoAdapter.INT64.encodeWithTag(writer, 8, Long.valueOf(value.getPac_enabled_keys()));
                }
                writer.writeBytes(value.unknownFields());
            }

            @Override // com.squareup.wire.ProtoAdapter
            public Thread decode(ProtoReader reader) {
                Intrinsics.checkNotNullParameter(reader, "reader");
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList();
                long beginMessage = reader.beginMessage();
                int i = 0;
                Object obj = "";
                long j = 0;
                long j2 = 0;
                while (true) {
                    int nextTag = reader.nextTag();
                    if (nextTag != -1) {
                        switch (nextTag) {
                            case 1:
                                i = ((Number) ProtoAdapter.INT32.decode(reader)).intValue();
                                break;
                            case 2:
                                obj = ProtoAdapter.STRING.decode(reader);
                                break;
                            case 3:
                                arrayList.add(Register.ADAPTER.decode(reader));
                                break;
                            case 4:
                                arrayList4.add(BacktraceFrame.ADAPTER.decode(reader));
                                break;
                            case 5:
                                arrayList5.add(MemoryDump.ADAPTER.decode(reader));
                                break;
                            case 6:
                                j = ((Number) ProtoAdapter.INT64.decode(reader)).longValue();
                                break;
                            case 7:
                                arrayList2.add(ProtoAdapter.STRING.decode(reader));
                                break;
                            case 8:
                                j2 = ((Number) ProtoAdapter.INT64.decode(reader)).longValue();
                                break;
                            case 9:
                                arrayList3.add(ProtoAdapter.STRING.decode(reader));
                                break;
                            default:
                                reader.readUnknownField(nextTag);
                                break;
                        }
                    } else {
                        return new Thread(i, (String) obj, arrayList, arrayList2, arrayList3, arrayList4, arrayList5, j, j2, reader.endMessageAndGetUnknownFields(beginMessage));
                    }
                }
            }
        };
    }
}
