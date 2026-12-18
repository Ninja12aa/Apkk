package defpackage;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.Syntax;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* compiled from: Tombstone.kt */
/* loaded from: classes.dex */
public final class Tombstone$Companion$ADAPTER$1 extends ProtoAdapter {
    private final Lazy guest_threadsAdapter$delegate;
    private final Lazy threadsAdapter$delegate;

    /* JADX INFO: Access modifiers changed from: package-private */
    public Tombstone$Companion$ADAPTER$1(FieldEncoding fieldEncoding, KClass kClass, Syntax syntax) {
        super(fieldEncoding, kClass, "type.googleapis.com/Tombstone", syntax, null, "tombstone.proto");
        this.threadsAdapter$delegate = LazyKt.lazy(new Function0() { // from class: Tombstone$Companion$ADAPTER$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ProtoAdapter threadsAdapter_delegate$lambda$0;
                threadsAdapter_delegate$lambda$0 = Tombstone$Companion$ADAPTER$1.threadsAdapter_delegate$lambda$0();
                return threadsAdapter_delegate$lambda$0;
            }
        });
        this.guest_threadsAdapter$delegate = LazyKt.lazy(new Function0() { // from class: Tombstone$Companion$ADAPTER$1$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ProtoAdapter guest_threadsAdapter_delegate$lambda$1;
                guest_threadsAdapter_delegate$lambda$1 = Tombstone$Companion$ADAPTER$1.guest_threadsAdapter_delegate$lambda$1();
                return guest_threadsAdapter_delegate$lambda$1;
            }
        });
    }

    private final ProtoAdapter getThreadsAdapter() {
        return (ProtoAdapter) this.threadsAdapter$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProtoAdapter threadsAdapter_delegate$lambda$0() {
        return ProtoAdapter.Companion.newMapAdapter(ProtoAdapter.UINT32, Thread.ADAPTER);
    }

    private final ProtoAdapter getGuest_threadsAdapter() {
        return (ProtoAdapter) this.guest_threadsAdapter$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProtoAdapter guest_threadsAdapter_delegate$lambda$1() {
        return ProtoAdapter.Companion.newMapAdapter(ProtoAdapter.UINT32, Thread.ADAPTER);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(Tombstone value) {
        Intrinsics.checkNotNullParameter(value, "value");
        int size = value.unknownFields().size();
        Architecture arch = value.getArch();
        Architecture architecture = Architecture.ARM32;
        if (arch != architecture) {
            size += Architecture.ADAPTER.encodedSizeWithTag(1, value.getArch());
        }
        if (value.getGuest_arch() != architecture) {
            size += Architecture.ADAPTER.encodedSizeWithTag(24, value.getGuest_arch());
        }
        if (!Intrinsics.areEqual(value.getBuild_fingerprint(), "")) {
            size += ProtoAdapter.STRING.encodedSizeWithTag(2, value.getBuild_fingerprint());
        }
        if (!Intrinsics.areEqual(value.getRevision(), "")) {
            size += ProtoAdapter.STRING.encodedSizeWithTag(3, value.getRevision());
        }
        if (!Intrinsics.areEqual(value.getTimestamp(), "")) {
            size += ProtoAdapter.STRING.encodedSizeWithTag(4, value.getTimestamp());
        }
        if (value.getPid() != 0) {
            size += ProtoAdapter.UINT32.encodedSizeWithTag(5, Integer.valueOf(value.getPid()));
        }
        if (value.getTid() != 0) {
            size += ProtoAdapter.UINT32.encodedSizeWithTag(6, Integer.valueOf(value.getTid()));
        }
        if (value.getUid() != 0) {
            size += ProtoAdapter.UINT32.encodedSizeWithTag(7, Integer.valueOf(value.getUid()));
        }
        if (!Intrinsics.areEqual(value.getSelinux_label(), "")) {
            size += ProtoAdapter.STRING.encodedSizeWithTag(8, value.getSelinux_label());
        }
        ProtoAdapter protoAdapter = ProtoAdapter.STRING;
        int encodedSizeWithTag = size + protoAdapter.asRepeated().encodedSizeWithTag(9, value.getCommand_line());
        if (value.getProcess_uptime() != 0) {
            encodedSizeWithTag += ProtoAdapter.UINT32.encodedSizeWithTag(20, Integer.valueOf(value.getProcess_uptime()));
        }
        if (value.getSignal_info() != null) {
            encodedSizeWithTag += Signal.ADAPTER.encodedSizeWithTag(10, value.getSignal_info());
        }
        if (!Intrinsics.areEqual(value.getAbort_message(), "")) {
            encodedSizeWithTag += protoAdapter.encodedSizeWithTag(14, value.getAbort_message());
        }
        int encodedSizeWithTag2 = encodedSizeWithTag + CrashDetail.ADAPTER.asRepeated().encodedSizeWithTag(21, value.getCrash_details()) + Cause.ADAPTER.asRepeated().encodedSizeWithTag(15, value.getCauses()) + getThreadsAdapter().encodedSizeWithTag(16, value.getThreads()) + getGuest_threadsAdapter().encodedSizeWithTag(25, value.getGuest_threads()) + MemoryMapping.ADAPTER.asRepeated().encodedSizeWithTag(17, value.getMemory_mappings()) + LogBuffer.ADAPTER.asRepeated().encodedSizeWithTag(18, value.getLog_buffers()) + FD.ADAPTER.asRepeated().encodedSizeWithTag(19, value.getOpen_fds());
        if (value.getPage_size() != 0) {
            encodedSizeWithTag2 += ProtoAdapter.UINT32.encodedSizeWithTag(22, Integer.valueOf(value.getPage_size()));
        }
        if (value.getHas_been_16kb_mode()) {
            encodedSizeWithTag2 += ProtoAdapter.BOOL.encodedSizeWithTag(23, Boolean.valueOf(value.getHas_been_16kb_mode()));
        }
        return value.getStack_history_buffer() != null ? encodedSizeWithTag2 + StackHistoryBuffer.ADAPTER.encodedSizeWithTag(26, value.getStack_history_buffer()) : encodedSizeWithTag2;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter writer, Tombstone value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(value, "value");
        Architecture arch = value.getArch();
        Architecture architecture = Architecture.ARM32;
        if (arch != architecture) {
            Architecture.ADAPTER.encodeWithTag(writer, 1, value.getArch());
        }
        if (value.getGuest_arch() != architecture) {
            Architecture.ADAPTER.encodeWithTag(writer, 24, value.getGuest_arch());
        }
        if (!Intrinsics.areEqual(value.getBuild_fingerprint(), "")) {
            ProtoAdapter.STRING.encodeWithTag(writer, 2, value.getBuild_fingerprint());
        }
        if (!Intrinsics.areEqual(value.getRevision(), "")) {
            ProtoAdapter.STRING.encodeWithTag(writer, 3, value.getRevision());
        }
        if (!Intrinsics.areEqual(value.getTimestamp(), "")) {
            ProtoAdapter.STRING.encodeWithTag(writer, 4, value.getTimestamp());
        }
        if (value.getPid() != 0) {
            ProtoAdapter.UINT32.encodeWithTag(writer, 5, Integer.valueOf(value.getPid()));
        }
        if (value.getTid() != 0) {
            ProtoAdapter.UINT32.encodeWithTag(writer, 6, Integer.valueOf(value.getTid()));
        }
        if (value.getUid() != 0) {
            ProtoAdapter.UINT32.encodeWithTag(writer, 7, Integer.valueOf(value.getUid()));
        }
        if (!Intrinsics.areEqual(value.getSelinux_label(), "")) {
            ProtoAdapter.STRING.encodeWithTag(writer, 8, value.getSelinux_label());
        }
        ProtoAdapter protoAdapter = ProtoAdapter.STRING;
        protoAdapter.asRepeated().encodeWithTag(writer, 9, value.getCommand_line());
        if (value.getProcess_uptime() != 0) {
            ProtoAdapter.UINT32.encodeWithTag(writer, 20, Integer.valueOf(value.getProcess_uptime()));
        }
        if (value.getSignal_info() != null) {
            Signal.ADAPTER.encodeWithTag(writer, 10, value.getSignal_info());
        }
        if (!Intrinsics.areEqual(value.getAbort_message(), "")) {
            protoAdapter.encodeWithTag(writer, 14, value.getAbort_message());
        }
        CrashDetail.ADAPTER.asRepeated().encodeWithTag(writer, 21, value.getCrash_details());
        Cause.ADAPTER.asRepeated().encodeWithTag(writer, 15, value.getCauses());
        getThreadsAdapter().encodeWithTag(writer, 16, value.getThreads());
        getGuest_threadsAdapter().encodeWithTag(writer, 25, value.getGuest_threads());
        MemoryMapping.ADAPTER.asRepeated().encodeWithTag(writer, 17, value.getMemory_mappings());
        LogBuffer.ADAPTER.asRepeated().encodeWithTag(writer, 18, value.getLog_buffers());
        FD.ADAPTER.asRepeated().encodeWithTag(writer, 19, value.getOpen_fds());
        if (value.getPage_size() != 0) {
            ProtoAdapter.UINT32.encodeWithTag(writer, 22, Integer.valueOf(value.getPage_size()));
        }
        if (value.getHas_been_16kb_mode()) {
            ProtoAdapter.BOOL.encodeWithTag(writer, 23, Boolean.valueOf(value.getHas_been_16kb_mode()));
        }
        if (value.getStack_history_buffer() != null) {
            StackHistoryBuffer.ADAPTER.encodeWithTag(writer, 26, value.getStack_history_buffer());
        }
        writer.writeBytes(value.unknownFields());
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x005d. Please report as an issue. */
    @Override // com.squareup.wire.ProtoAdapter
    public Tombstone decode(ProtoReader reader) {
        LinkedHashMap linkedHashMap;
        Object obj;
        Object obj2;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Object obj3 = Architecture.ARM32;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        long beginMessage = reader.beginMessage();
        Object obj4 = obj3;
        Object obj5 = "";
        Object obj6 = obj5;
        Object obj7 = obj6;
        Object obj8 = obj7;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        boolean z = false;
        Object obj9 = null;
        Object obj10 = null;
        Object obj11 = obj4;
        Object obj12 = obj8;
        while (true) {
            int nextTag = reader.nextTag();
            if (nextTag == -1) {
                return new Tombstone((Architecture) obj4, (Architecture) obj11, (String) obj12, (String) obj5, (String) obj6, i, i2, i3, (String) obj7, arrayList, i4, (Signal) obj9, (String) obj8, arrayList2, arrayList3, linkedHashMap2, linkedHashMap3, arrayList4, arrayList5, arrayList6, i5, z, (StackHistoryBuffer) obj10, reader.endMessageAndGetUnknownFields(beginMessage));
            }
            switch (nextTag) {
                case 1:
                    linkedHashMap = linkedHashMap3;
                    obj = obj11;
                    obj2 = obj12;
                    try {
                        obj4 = Architecture.ADAPTER.decode(reader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e) {
                        reader.addUnknownField(nextTag, FieldEncoding.VARINT, Long.valueOf(e.value));
                    }
                    obj12 = obj2;
                    obj11 = obj;
                    break;
                case 2:
                    linkedHashMap = linkedHashMap3;
                    obj12 = ProtoAdapter.STRING.decode(reader);
                    break;
                case 3:
                    linkedHashMap = linkedHashMap3;
                    obj5 = ProtoAdapter.STRING.decode(reader);
                    break;
                case 4:
                    linkedHashMap = linkedHashMap3;
                    obj6 = ProtoAdapter.STRING.decode(reader);
                    break;
                case 5:
                    linkedHashMap = linkedHashMap3;
                    i = ((Number) ProtoAdapter.UINT32.decode(reader)).intValue();
                    break;
                case 6:
                    linkedHashMap = linkedHashMap3;
                    i2 = ((Number) ProtoAdapter.UINT32.decode(reader)).intValue();
                    break;
                case 7:
                    linkedHashMap = linkedHashMap3;
                    i3 = ((Number) ProtoAdapter.UINT32.decode(reader)).intValue();
                    break;
                case 8:
                    linkedHashMap = linkedHashMap3;
                    obj7 = ProtoAdapter.STRING.decode(reader);
                    break;
                case 9:
                    linkedHashMap = linkedHashMap3;
                    obj = obj11;
                    obj2 = obj12;
                    arrayList.add(ProtoAdapter.STRING.decode(reader));
                    obj12 = obj2;
                    obj11 = obj;
                    break;
                case 10:
                    linkedHashMap = linkedHashMap3;
                    obj9 = Signal.ADAPTER.decode(reader);
                    break;
                case 11:
                case 12:
                case 13:
                default:
                    reader.readUnknownField(nextTag);
                    linkedHashMap = linkedHashMap3;
                    obj = obj11;
                    obj2 = obj12;
                    obj12 = obj2;
                    obj11 = obj;
                    break;
                case 14:
                    linkedHashMap = linkedHashMap3;
                    obj8 = ProtoAdapter.STRING.decode(reader);
                    break;
                case 15:
                    linkedHashMap = linkedHashMap3;
                    obj = obj11;
                    obj2 = obj12;
                    arrayList3.add(Cause.ADAPTER.decode(reader));
                    obj12 = obj2;
                    obj11 = obj;
                    break;
                case 16:
                    linkedHashMap = linkedHashMap3;
                    obj = obj11;
                    obj2 = obj12;
                    linkedHashMap2.putAll((Map) getThreadsAdapter().decode(reader));
                    obj12 = obj2;
                    obj11 = obj;
                    break;
                case 17:
                    linkedHashMap = linkedHashMap3;
                    obj = obj11;
                    obj2 = obj12;
                    arrayList4.add(MemoryMapping.ADAPTER.decode(reader));
                    obj12 = obj2;
                    obj11 = obj;
                    break;
                case 18:
                    linkedHashMap = linkedHashMap3;
                    obj = obj11;
                    obj2 = obj12;
                    arrayList5.add(LogBuffer.ADAPTER.decode(reader));
                    obj12 = obj2;
                    obj11 = obj;
                    break;
                case 19:
                    linkedHashMap = linkedHashMap3;
                    obj = obj11;
                    obj2 = obj12;
                    arrayList6.add(FD.ADAPTER.decode(reader));
                    obj12 = obj2;
                    obj11 = obj;
                    break;
                case 20:
                    linkedHashMap = linkedHashMap3;
                    i4 = ((Number) ProtoAdapter.UINT32.decode(reader)).intValue();
                    break;
                case 21:
                    linkedHashMap = linkedHashMap3;
                    obj = obj11;
                    obj2 = obj12;
                    arrayList2.add(CrashDetail.ADAPTER.decode(reader));
                    obj12 = obj2;
                    obj11 = obj;
                    break;
                case 22:
                    linkedHashMap = linkedHashMap3;
                    i5 = ((Number) ProtoAdapter.UINT32.decode(reader)).intValue();
                    break;
                case 23:
                    linkedHashMap = linkedHashMap3;
                    z = ((Boolean) ProtoAdapter.BOOL.decode(reader)).booleanValue();
                    break;
                case 24:
                    try {
                        obj11 = Architecture.ADAPTER.decode(reader);
                        linkedHashMap = linkedHashMap3;
                        break;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        linkedHashMap = linkedHashMap3;
                        obj = obj11;
                        obj2 = obj12;
                        reader.addUnknownField(nextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        break;
                    }
                case 25:
                    linkedHashMap3.putAll((Map) getGuest_threadsAdapter().decode(reader));
                    linkedHashMap = linkedHashMap3;
                    obj = obj11;
                    obj2 = obj12;
                    obj12 = obj2;
                    obj11 = obj;
                    break;
                case 26:
                    obj10 = StackHistoryBuffer.ADAPTER.decode(reader);
                    linkedHashMap = linkedHashMap3;
                    break;
            }
            linkedHashMap3 = linkedHashMap;
        }
    }
}
