package defpackage;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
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

/* compiled from: Signal.kt */
/* loaded from: classes.dex */
public final class Signal extends Message {
    public static final ProtoAdapter ADAPTER;
    public static final Companion Companion = new Companion(null);
    private final int code;
    private final String code_name;
    private final long fault_address;
    private final MemoryDump fault_adjacent_metadata;
    private final boolean has_fault_address;
    private final boolean has_sender;
    private final String name;
    private final int number;
    private final int sender_pid;
    private final int sender_uid;

    public final int getNumber() {
        return this.number;
    }

    public final String getName() {
        return this.name;
    }

    public final int getCode() {
        return this.code;
    }

    public final String getCode_name() {
        return this.code_name;
    }

    public final boolean getHas_sender() {
        return this.has_sender;
    }

    public final int getSender_uid() {
        return this.sender_uid;
    }

    public final int getSender_pid() {
        return this.sender_pid;
    }

    public final boolean getHas_fault_address() {
        return this.has_fault_address;
    }

    public final long getFault_address() {
        return this.fault_address;
    }

    public final MemoryDump getFault_adjacent_metadata() {
        return this.fault_adjacent_metadata;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Signal(int i, String name, int i2, String code_name, boolean z, int i3, int i4, boolean z2, long j, MemoryDump memoryDump, ByteString unknownFields) {
        super(ADAPTER, unknownFields);
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(code_name, "code_name");
        Intrinsics.checkNotNullParameter(unknownFields, "unknownFields");
        this.number = i;
        this.name = name;
        this.code = i2;
        this.code_name = code_name;
        this.has_sender = z;
        this.sender_uid = i3;
        this.sender_pid = i4;
        this.has_fault_address = z2;
        this.fault_address = j;
        this.fault_adjacent_metadata = memoryDump;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Signal)) {
            return false;
        }
        Signal signal = (Signal) obj;
        return Intrinsics.areEqual(unknownFields(), signal.unknownFields()) && this.number == signal.number && Intrinsics.areEqual(this.name, signal.name) && this.code == signal.code && Intrinsics.areEqual(this.code_name, signal.code_name) && this.has_sender == signal.has_sender && this.sender_uid == signal.sender_uid && this.sender_pid == signal.sender_pid && this.has_fault_address == signal.has_fault_address && this.fault_address == signal.fault_address && Intrinsics.areEqual(this.fault_adjacent_metadata, signal.fault_adjacent_metadata);
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i != 0) {
            return i;
        }
        int hashCode = ((((((((((((((((((unknownFields().hashCode() * 37) + Integer.hashCode(this.number)) * 37) + this.name.hashCode()) * 37) + Integer.hashCode(this.code)) * 37) + this.code_name.hashCode()) * 37) + Boolean.hashCode(this.has_sender)) * 37) + Integer.hashCode(this.sender_uid)) * 37) + Integer.hashCode(this.sender_pid)) * 37) + Boolean.hashCode(this.has_fault_address)) * 37) + Long.hashCode(this.fault_address)) * 37;
        MemoryDump memoryDump = this.fault_adjacent_metadata;
        int hashCode2 = hashCode + (memoryDump != null ? memoryDump.hashCode() : 0);
        this.hashCode = hashCode2;
        return hashCode2;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("number=" + this.number);
        arrayList.add("name=" + Internal.sanitize(this.name));
        arrayList.add("code=" + this.code);
        arrayList.add("code_name=" + Internal.sanitize(this.code_name));
        arrayList.add("has_sender=" + this.has_sender);
        arrayList.add("sender_uid=" + this.sender_uid);
        arrayList.add("sender_pid=" + this.sender_pid);
        arrayList.add("has_fault_address=" + this.has_fault_address);
        arrayList.add("fault_address=" + this.fault_address);
        if (this.fault_adjacent_metadata != null) {
            arrayList.add("fault_adjacent_metadata=" + this.fault_adjacent_metadata);
        }
        return CollectionsKt.joinToString$default(arrayList, ", ", "Signal{", "}", 0, null, null, 56, null);
    }

    /* compiled from: Signal.kt */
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
        final KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Signal.class);
        final Syntax syntax = Syntax.PROTO_3;
        ADAPTER = new ProtoAdapter(fieldEncoding, orCreateKotlinClass, syntax) { // from class: Signal$Companion$ADAPTER$1
            @Override // com.squareup.wire.ProtoAdapter
            public int encodedSize(Signal value) {
                Intrinsics.checkNotNullParameter(value, "value");
                int size = value.unknownFields().size();
                if (value.getNumber() != 0) {
                    size += ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(value.getNumber()));
                }
                if (!Intrinsics.areEqual(value.getName(), "")) {
                    size += ProtoAdapter.STRING.encodedSizeWithTag(2, value.getName());
                }
                if (value.getCode() != 0) {
                    size += ProtoAdapter.INT32.encodedSizeWithTag(3, Integer.valueOf(value.getCode()));
                }
                if (!Intrinsics.areEqual(value.getCode_name(), "")) {
                    size += ProtoAdapter.STRING.encodedSizeWithTag(4, value.getCode_name());
                }
                if (value.getHas_sender()) {
                    size += ProtoAdapter.BOOL.encodedSizeWithTag(5, Boolean.valueOf(value.getHas_sender()));
                }
                if (value.getSender_uid() != 0) {
                    size += ProtoAdapter.INT32.encodedSizeWithTag(6, Integer.valueOf(value.getSender_uid()));
                }
                if (value.getSender_pid() != 0) {
                    size += ProtoAdapter.INT32.encodedSizeWithTag(7, Integer.valueOf(value.getSender_pid()));
                }
                if (value.getHas_fault_address()) {
                    size += ProtoAdapter.BOOL.encodedSizeWithTag(8, Boolean.valueOf(value.getHas_fault_address()));
                }
                if (value.getFault_address() != 0) {
                    size += ProtoAdapter.UINT64.encodedSizeWithTag(9, Long.valueOf(value.getFault_address()));
                }
                return value.getFault_adjacent_metadata() != null ? size + MemoryDump.ADAPTER.encodedSizeWithTag(10, value.getFault_adjacent_metadata()) : size;
            }

            @Override // com.squareup.wire.ProtoAdapter
            public void encode(ProtoWriter writer, Signal value) {
                Intrinsics.checkNotNullParameter(writer, "writer");
                Intrinsics.checkNotNullParameter(value, "value");
                if (value.getNumber() != 0) {
                    ProtoAdapter.INT32.encodeWithTag(writer, 1, Integer.valueOf(value.getNumber()));
                }
                if (!Intrinsics.areEqual(value.getName(), "")) {
                    ProtoAdapter.STRING.encodeWithTag(writer, 2, value.getName());
                }
                if (value.getCode() != 0) {
                    ProtoAdapter.INT32.encodeWithTag(writer, 3, Integer.valueOf(value.getCode()));
                }
                if (!Intrinsics.areEqual(value.getCode_name(), "")) {
                    ProtoAdapter.STRING.encodeWithTag(writer, 4, value.getCode_name());
                }
                if (value.getHas_sender()) {
                    ProtoAdapter.BOOL.encodeWithTag(writer, 5, Boolean.valueOf(value.getHas_sender()));
                }
                if (value.getSender_uid() != 0) {
                    ProtoAdapter.INT32.encodeWithTag(writer, 6, Integer.valueOf(value.getSender_uid()));
                }
                if (value.getSender_pid() != 0) {
                    ProtoAdapter.INT32.encodeWithTag(writer, 7, Integer.valueOf(value.getSender_pid()));
                }
                if (value.getHas_fault_address()) {
                    ProtoAdapter.BOOL.encodeWithTag(writer, 8, Boolean.valueOf(value.getHas_fault_address()));
                }
                if (value.getFault_address() != 0) {
                    ProtoAdapter.UINT64.encodeWithTag(writer, 9, Long.valueOf(value.getFault_address()));
                }
                if (value.getFault_adjacent_metadata() != null) {
                    MemoryDump.ADAPTER.encodeWithTag(writer, 10, value.getFault_adjacent_metadata());
                }
                writer.writeBytes(value.unknownFields());
            }

            /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Failed to find switch 'out' block (already processed)
                	at jadx.core.dex.visitors.regions.RegionMaker.calcSwitchOut(RegionMaker.java:923)
                	at jadx.core.dex.visitors.regions.RegionMaker.processSwitch(RegionMaker.java:797)
                	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:157)
                	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:91)
                	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:735)
                	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:152)
                	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:91)
                	at jadx.core.dex.visitors.regions.RegionMaker.makeEndlessLoop(RegionMaker.java:411)
                	at jadx.core.dex.visitors.regions.RegionMaker.processLoop(RegionMaker.java:201)
                	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:135)
                	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:91)
                	at jadx.core.dex.visitors.regions.RegionMaker.makeEndlessLoop(RegionMaker.java:411)
                	at jadx.core.dex.visitors.regions.RegionMaker.processLoop(RegionMaker.java:201)
                	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:135)
                	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:91)
                	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:52)
                */
            /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0022. Please report as an issue. */
            @Override // com.squareup.wire.ProtoAdapter
            public defpackage.Signal decode(com.squareup.wire.ProtoReader r22) {
                /*
                    r21 = this;
                    r0 = r22
                    java.lang.String r1 = "reader"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
                    long r1 = r0.beginMessage()
                    r3 = 0
                    java.lang.String r4 = ""
                    r5 = 0
                    r7 = 0
                    r9 = r3
                    r11 = r9
                    r13 = r11
                    r14 = r13
                    r15 = r14
                    r16 = r15
                    r3 = r4
                L19:
                    r17 = r5
                L1b:
                    int r5 = r0.nextTag()
                    r6 = -1
                    if (r5 == r6) goto La2
                    switch(r5) {
                        case 1: goto L93;
                        case 2: goto L8c;
                        case 3: goto L7e;
                        case 4: goto L77;
                        case 5: goto L69;
                        case 6: goto L5b;
                        case 7: goto L4d;
                        case 8: goto L3e;
                        case 9: goto L31;
                        case 10: goto L29;
                        default: goto L25;
                    }
                L25:
                    r0.readUnknownField(r5)
                    goto L1b
                L29:
                    com.squareup.wire.ProtoAdapter r5 = defpackage.MemoryDump.ADAPTER
                    java.lang.Object r5 = r5.decode(r0)
                    r7 = r5
                    goto L1b
                L31:
                    com.squareup.wire.ProtoAdapter r5 = com.squareup.wire.ProtoAdapter.UINT64
                    java.lang.Object r5 = r5.decode(r0)
                    java.lang.Number r5 = (java.lang.Number) r5
                    long r5 = r5.longValue()
                    goto L19
                L3e:
                    com.squareup.wire.ProtoAdapter r5 = com.squareup.wire.ProtoAdapter.BOOL
                    java.lang.Object r5 = r5.decode(r0)
                    java.lang.Boolean r5 = (java.lang.Boolean) r5
                    boolean r5 = r5.booleanValue()
                    r16 = r5
                    goto L1b
                L4d:
                    com.squareup.wire.ProtoAdapter r5 = com.squareup.wire.ProtoAdapter.INT32
                    java.lang.Object r5 = r5.decode(r0)
                    java.lang.Number r5 = (java.lang.Number) r5
                    int r5 = r5.intValue()
                    r15 = r5
                    goto L1b
                L5b:
                    com.squareup.wire.ProtoAdapter r5 = com.squareup.wire.ProtoAdapter.INT32
                    java.lang.Object r5 = r5.decode(r0)
                    java.lang.Number r5 = (java.lang.Number) r5
                    int r5 = r5.intValue()
                    r14 = r5
                    goto L1b
                L69:
                    com.squareup.wire.ProtoAdapter r5 = com.squareup.wire.ProtoAdapter.BOOL
                    java.lang.Object r5 = r5.decode(r0)
                    java.lang.Boolean r5 = (java.lang.Boolean) r5
                    boolean r5 = r5.booleanValue()
                    r13 = r5
                    goto L1b
                L77:
                    com.squareup.wire.ProtoAdapter r3 = com.squareup.wire.ProtoAdapter.STRING
                    java.lang.Object r3 = r3.decode(r0)
                    goto L1b
                L7e:
                    com.squareup.wire.ProtoAdapter r5 = com.squareup.wire.ProtoAdapter.INT32
                    java.lang.Object r5 = r5.decode(r0)
                    java.lang.Number r5 = (java.lang.Number) r5
                    int r5 = r5.intValue()
                    r11 = r5
                    goto L1b
                L8c:
                    com.squareup.wire.ProtoAdapter r4 = com.squareup.wire.ProtoAdapter.STRING
                    java.lang.Object r4 = r4.decode(r0)
                    goto L1b
                L93:
                    com.squareup.wire.ProtoAdapter r5 = com.squareup.wire.ProtoAdapter.INT32
                    java.lang.Object r5 = r5.decode(r0)
                    java.lang.Number r5 = (java.lang.Number) r5
                    int r5 = r5.intValue()
                    r9 = r5
                    goto L1b
                La2:
                    okio.ByteString r20 = r0.endMessageAndGetUnknownFields(r1)
                    Signal r8 = new Signal
                    r10 = r4
                    java.lang.String r10 = (java.lang.String) r10
                    r12 = r3
                    java.lang.String r12 = (java.lang.String) r12
                    r19 = r7
                    MemoryDump r19 = (defpackage.MemoryDump) r19
                    r8.<init>(r9, r10, r11, r12, r13, r14, r15, r16, r17, r19, r20)
                    return r8
                */
                throw new UnsupportedOperationException("Method not decompiled: defpackage.Signal$Companion$ADAPTER$1.decode(com.squareup.wire.ProtoReader):Signal");
            }
        };
    }
}
