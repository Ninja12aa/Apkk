package defpackage;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.internal.Internal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import okio.ByteString;

/* compiled from: Tombstone.kt */
/* loaded from: classes.dex */
public final class Tombstone extends Message {
    private final String abort_message;
    private final Architecture arch;
    private final String build_fingerprint;
    private final List causes;
    private final List command_line;
    private final List crash_details;
    private final Architecture guest_arch;
    private final Map guest_threads;
    private final boolean has_been_16kb_mode;
    private final List log_buffers;
    private final List memory_mappings;
    private final List open_fds;
    private final int page_size;
    private final int pid;
    private final int process_uptime;
    private final String revision;
    private final String selinux_label;
    private final Signal signal_info;
    private final StackHistoryBuffer stack_history_buffer;
    private final Map threads;
    private final int tid;
    private final String timestamp;
    private final int uid;
    public static final Companion Companion = new Companion(null);
    public static final ProtoAdapter ADAPTER = new Tombstone$Companion$ADAPTER$1(FieldEncoding.LENGTH_DELIMITED, Reflection.getOrCreateKotlinClass(Tombstone.class), Syntax.PROTO_3);

    public final Architecture getArch() {
        return this.arch;
    }

    public final Architecture getGuest_arch() {
        return this.guest_arch;
    }

    public final String getBuild_fingerprint() {
        return this.build_fingerprint;
    }

    public final String getRevision() {
        return this.revision;
    }

    public final String getTimestamp() {
        return this.timestamp;
    }

    public final int getPid() {
        return this.pid;
    }

    public final int getTid() {
        return this.tid;
    }

    public final int getUid() {
        return this.uid;
    }

    public final String getSelinux_label() {
        return this.selinux_label;
    }

    public final int getProcess_uptime() {
        return this.process_uptime;
    }

    public final Signal getSignal_info() {
        return this.signal_info;
    }

    public final String getAbort_message() {
        return this.abort_message;
    }

    public final int getPage_size() {
        return this.page_size;
    }

    public final boolean getHas_been_16kb_mode() {
        return this.has_been_16kb_mode;
    }

    public final StackHistoryBuffer getStack_history_buffer() {
        return this.stack_history_buffer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Tombstone(Architecture arch, Architecture guest_arch, String build_fingerprint, String revision, String timestamp, int i, int i2, int i3, String selinux_label, List command_line, int i4, Signal signal, String abort_message, List crash_details, List causes, Map threads, Map guest_threads, List memory_mappings, List log_buffers, List open_fds, int i5, boolean z, StackHistoryBuffer stackHistoryBuffer, ByteString unknownFields) {
        super(ADAPTER, unknownFields);
        Intrinsics.checkNotNullParameter(arch, "arch");
        Intrinsics.checkNotNullParameter(guest_arch, "guest_arch");
        Intrinsics.checkNotNullParameter(build_fingerprint, "build_fingerprint");
        Intrinsics.checkNotNullParameter(revision, "revision");
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        Intrinsics.checkNotNullParameter(selinux_label, "selinux_label");
        Intrinsics.checkNotNullParameter(command_line, "command_line");
        Intrinsics.checkNotNullParameter(abort_message, "abort_message");
        Intrinsics.checkNotNullParameter(crash_details, "crash_details");
        Intrinsics.checkNotNullParameter(causes, "causes");
        Intrinsics.checkNotNullParameter(threads, "threads");
        Intrinsics.checkNotNullParameter(guest_threads, "guest_threads");
        Intrinsics.checkNotNullParameter(memory_mappings, "memory_mappings");
        Intrinsics.checkNotNullParameter(log_buffers, "log_buffers");
        Intrinsics.checkNotNullParameter(open_fds, "open_fds");
        Intrinsics.checkNotNullParameter(unknownFields, "unknownFields");
        this.arch = arch;
        this.guest_arch = guest_arch;
        this.build_fingerprint = build_fingerprint;
        this.revision = revision;
        this.timestamp = timestamp;
        this.pid = i;
        this.tid = i2;
        this.uid = i3;
        this.selinux_label = selinux_label;
        this.process_uptime = i4;
        this.signal_info = signal;
        this.abort_message = abort_message;
        this.page_size = i5;
        this.has_been_16kb_mode = z;
        this.stack_history_buffer = stackHistoryBuffer;
        this.command_line = Internal.immutableCopyOf("command_line", command_line);
        this.crash_details = Internal.immutableCopyOf("crash_details", crash_details);
        this.causes = Internal.immutableCopyOf("causes", causes);
        this.threads = Internal.immutableCopyOf("threads", threads);
        this.guest_threads = Internal.immutableCopyOf("guest_threads", guest_threads);
        this.memory_mappings = Internal.immutableCopyOf("memory_mappings", memory_mappings);
        this.log_buffers = Internal.immutableCopyOf("log_buffers", log_buffers);
        this.open_fds = Internal.immutableCopyOf("open_fds", open_fds);
    }

    public final List getCommand_line() {
        return this.command_line;
    }

    public final List getCrash_details() {
        return this.crash_details;
    }

    public final List getCauses() {
        return this.causes;
    }

    public final Map getThreads() {
        return this.threads;
    }

    public final Map getGuest_threads() {
        return this.guest_threads;
    }

    public final List getMemory_mappings() {
        return this.memory_mappings;
    }

    public final List getLog_buffers() {
        return this.log_buffers;
    }

    public final List getOpen_fds() {
        return this.open_fds;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Tombstone)) {
            return false;
        }
        Tombstone tombstone = (Tombstone) obj;
        return Intrinsics.areEqual(unknownFields(), tombstone.unknownFields()) && this.arch == tombstone.arch && this.guest_arch == tombstone.guest_arch && Intrinsics.areEqual(this.build_fingerprint, tombstone.build_fingerprint) && Intrinsics.areEqual(this.revision, tombstone.revision) && Intrinsics.areEqual(this.timestamp, tombstone.timestamp) && this.pid == tombstone.pid && this.tid == tombstone.tid && this.uid == tombstone.uid && Intrinsics.areEqual(this.selinux_label, tombstone.selinux_label) && Intrinsics.areEqual(this.command_line, tombstone.command_line) && this.process_uptime == tombstone.process_uptime && Intrinsics.areEqual(this.signal_info, tombstone.signal_info) && Intrinsics.areEqual(this.abort_message, tombstone.abort_message) && Intrinsics.areEqual(this.crash_details, tombstone.crash_details) && Intrinsics.areEqual(this.causes, tombstone.causes) && Intrinsics.areEqual(this.threads, tombstone.threads) && Intrinsics.areEqual(this.guest_threads, tombstone.guest_threads) && Intrinsics.areEqual(this.memory_mappings, tombstone.memory_mappings) && Intrinsics.areEqual(this.log_buffers, tombstone.log_buffers) && Intrinsics.areEqual(this.open_fds, tombstone.open_fds) && this.page_size == tombstone.page_size && this.has_been_16kb_mode == tombstone.has_been_16kb_mode && Intrinsics.areEqual(this.stack_history_buffer, tombstone.stack_history_buffer);
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i != 0) {
            return i;
        }
        int hashCode = ((((((((((((((((((((((unknownFields().hashCode() * 37) + this.arch.hashCode()) * 37) + this.guest_arch.hashCode()) * 37) + this.build_fingerprint.hashCode()) * 37) + this.revision.hashCode()) * 37) + this.timestamp.hashCode()) * 37) + Integer.hashCode(this.pid)) * 37) + Integer.hashCode(this.tid)) * 37) + Integer.hashCode(this.uid)) * 37) + this.selinux_label.hashCode()) * 37) + this.command_line.hashCode()) * 37) + Integer.hashCode(this.process_uptime)) * 37;
        Signal signal = this.signal_info;
        int hashCode2 = (((((((((((((((((((((hashCode + (signal != null ? signal.hashCode() : 0)) * 37) + this.abort_message.hashCode()) * 37) + this.crash_details.hashCode()) * 37) + this.causes.hashCode()) * 37) + this.threads.hashCode()) * 37) + this.guest_threads.hashCode()) * 37) + this.memory_mappings.hashCode()) * 37) + this.log_buffers.hashCode()) * 37) + this.open_fds.hashCode()) * 37) + Integer.hashCode(this.page_size)) * 37) + Boolean.hashCode(this.has_been_16kb_mode)) * 37;
        StackHistoryBuffer stackHistoryBuffer = this.stack_history_buffer;
        int hashCode3 = hashCode2 + (stackHistoryBuffer != null ? stackHistoryBuffer.hashCode() : 0);
        this.hashCode = hashCode3;
        return hashCode3;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("arch=" + this.arch);
        arrayList.add("guest_arch=" + this.guest_arch);
        arrayList.add("build_fingerprint=" + Internal.sanitize(this.build_fingerprint));
        arrayList.add("revision=" + Internal.sanitize(this.revision));
        arrayList.add("timestamp=" + Internal.sanitize(this.timestamp));
        arrayList.add("pid=" + this.pid);
        arrayList.add("tid=" + this.tid);
        arrayList.add("uid=" + this.uid);
        arrayList.add("selinux_label=" + Internal.sanitize(this.selinux_label));
        if (!this.command_line.isEmpty()) {
            arrayList.add("command_line=" + Internal.sanitize(this.command_line));
        }
        arrayList.add("process_uptime=" + this.process_uptime);
        if (this.signal_info != null) {
            arrayList.add("signal_info=" + this.signal_info);
        }
        arrayList.add("abort_message=" + Internal.sanitize(this.abort_message));
        if (!this.crash_details.isEmpty()) {
            arrayList.add("crash_details=" + this.crash_details);
        }
        if (!this.causes.isEmpty()) {
            arrayList.add("causes=" + this.causes);
        }
        if (!this.threads.isEmpty()) {
            arrayList.add("threads=" + this.threads);
        }
        if (!this.guest_threads.isEmpty()) {
            arrayList.add("guest_threads=" + this.guest_threads);
        }
        if (!this.memory_mappings.isEmpty()) {
            arrayList.add("memory_mappings=" + this.memory_mappings);
        }
        if (!this.log_buffers.isEmpty()) {
            arrayList.add("log_buffers=" + this.log_buffers);
        }
        if (!this.open_fds.isEmpty()) {
            arrayList.add("open_fds=" + this.open_fds);
        }
        arrayList.add("page_size=" + this.page_size);
        arrayList.add("has_been_16kb_mode=" + this.has_been_16kb_mode);
        if (this.stack_history_buffer != null) {
            arrayList.add("stack_history_buffer=" + this.stack_history_buffer);
        }
        return CollectionsKt.joinToString$default(arrayList, ", ", "Tombstone{", "}", 0, null, null, 56, null);
    }

    /* compiled from: Tombstone.kt */
    /* loaded from: classes.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
