package com.abovevacant.epitaph.wire;

import com.abovevacant.epitaph.core.Architecture;
import com.abovevacant.epitaph.core.ArmMTEMetadata;
import com.abovevacant.epitaph.core.BacktraceFrame;
import com.abovevacant.epitaph.core.Cause;
import com.abovevacant.epitaph.core.CrashDetail;
import com.abovevacant.epitaph.core.FD;
import com.abovevacant.epitaph.core.HeapObject;
import com.abovevacant.epitaph.core.LogBuffer;
import com.abovevacant.epitaph.core.LogMessage;
import com.abovevacant.epitaph.core.MemoryDump;
import com.abovevacant.epitaph.core.MemoryError;
import com.abovevacant.epitaph.core.MemoryMapping;
import com.abovevacant.epitaph.core.Register;
import com.abovevacant.epitaph.core.Signal;
import com.abovevacant.epitaph.core.StackHistoryBuffer;
import com.abovevacant.epitaph.core.StackHistoryBufferEntry;
import com.abovevacant.epitaph.core.Tombstone;
import com.abovevacant.epitaph.core.TombstoneThread;
import com.abovevacant.epitaph.io.WireReader;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public final class TombstoneDecoder {
    private static final int ARM_MTE_MEMORY_TAGS = 1;
    private static final int CAUSE_HUMAN_READABLE = 1;
    private static final int CAUSE_MEMORY_ERROR = 2;
    private static final int CRASH_DETAIL_DATA = 2;
    private static final int CRASH_DETAIL_NAME = 1;
    private static final int FD_FD = 1;
    private static final int FD_OWNER = 3;
    private static final int FD_PATH = 2;
    private static final int FD_TAG = 4;
    private static final int FRAME_BUILD_ID = 8;
    private static final int FRAME_FILE_MAP_OFFSET = 7;
    private static final int FRAME_FILE_NAME = 6;
    private static final int FRAME_FUNCTION_NAME = 4;
    private static final int FRAME_FUNCTION_OFFSET = 5;
    private static final int FRAME_PC = 2;
    private static final int FRAME_REL_PC = 1;
    private static final int FRAME_SP = 3;
    private static final int HEAP_OBJECT_ADDRESS = 1;
    private static final int HEAP_OBJECT_ALLOCATION_BACKTRACE = 4;
    private static final int HEAP_OBJECT_ALLOCATION_TID = 3;
    private static final int HEAP_OBJECT_DEALLOCATION_BACKTRACE = 6;
    private static final int HEAP_OBJECT_DEALLOCATION_TID = 5;
    private static final int HEAP_OBJECT_SIZE = 2;
    private static final int LOG_BUFFER_LOGS = 2;
    private static final int LOG_BUFFER_NAME = 1;
    private static final int LOG_MESSAGE_MESSAGE = 6;
    private static final int LOG_MESSAGE_PID = 2;
    private static final int LOG_MESSAGE_PRIORITY = 4;
    private static final int LOG_MESSAGE_TAG = 5;
    private static final int LOG_MESSAGE_TID = 3;
    private static final int LOG_MESSAGE_TIMESTAMP = 1;
    private static final int MAPPING_BEGIN_ADDRESS = 1;
    private static final int MAPPING_BUILD_ID = 8;
    private static final int MAPPING_END_ADDRESS = 2;
    private static final int MAPPING_EXECUTE = 6;
    private static final int MAPPING_LOAD_BIAS = 9;
    private static final int MAPPING_NAME = 7;
    private static final int MAPPING_OFFSET = 3;
    private static final int MAPPING_READ = 4;
    private static final int MAPPING_WRITE = 5;
    private static final int MAP_KEY = 1;
    private static final int MAP_VALUE = 2;
    private static final int MEMORY_DUMP_ARM_MTE_METADATA = 6;
    private static final int MEMORY_DUMP_BEGIN_ADDRESS = 3;
    private static final int MEMORY_DUMP_MAPPING_NAME = 2;
    private static final int MEMORY_DUMP_MEMORY = 4;
    private static final int MEMORY_DUMP_REGISTER_NAME = 1;
    private static final int MEMORY_ERROR_HEAP = 3;
    private static final int MEMORY_ERROR_TOOL = 1;
    private static final int MEMORY_ERROR_TYPE = 2;
    private static final int REGISTER_NAME = 1;
    private static final int REGISTER_U64 = 2;
    private static final int SIGNAL_CODE = 3;
    private static final int SIGNAL_CODE_NAME = 4;
    private static final int SIGNAL_FAULT_ADDRESS = 9;
    private static final int SIGNAL_FAULT_ADJACENT_METADATA = 10;
    private static final int SIGNAL_HAS_FAULT_ADDRESS = 8;
    private static final int SIGNAL_HAS_SENDER = 5;
    private static final int SIGNAL_NAME = 2;
    private static final int SIGNAL_NUMBER = 1;
    private static final int SIGNAL_SENDER_PID = 7;
    private static final int SIGNAL_SENDER_UID = 6;
    private static final int STACK_HISTORY_BUFFER_ENTRIES = 2;
    private static final int STACK_HISTORY_BUFFER_ENTRY_ADDR = 1;
    private static final int STACK_HISTORY_BUFFER_ENTRY_FP = 2;
    private static final int STACK_HISTORY_BUFFER_ENTRY_TAG = 3;
    private static final int STACK_HISTORY_BUFFER_TID = 1;
    private static final int THREAD_BACKTRACE_NOTE = 7;
    private static final int THREAD_CURRENT_BACKTRACE = 4;
    private static final int THREAD_ID = 1;
    private static final int THREAD_MEMORY_DUMP = 5;
    private static final int THREAD_NAME = 2;
    private static final int THREAD_PAC_ENABLED_KEYS = 8;
    private static final int THREAD_REGISTERS = 3;
    private static final int THREAD_TAGGED_ADDR_CTRL = 6;
    private static final int THREAD_UNREADABLE_ELF_FILES = 9;
    private static final int TOMBSTONE_ABORT_MESSAGE = 14;
    private static final int TOMBSTONE_ARCH = 1;
    private static final int TOMBSTONE_BUILD_FINGERPRINT = 2;
    private static final int TOMBSTONE_CAUSES = 15;
    private static final int TOMBSTONE_COMMAND_LINE = 9;
    private static final int TOMBSTONE_CRASH_DETAILS = 21;
    private static final int TOMBSTONE_GUEST_ARCH = 24;
    private static final int TOMBSTONE_GUEST_THREADS = 25;
    private static final int TOMBSTONE_HAS_BEEN_16KB_MODE = 23;
    private static final int TOMBSTONE_LOG_BUFFERS = 18;
    private static final int TOMBSTONE_MEMORY_MAPPINGS = 17;
    private static final int TOMBSTONE_OPEN_FDS = 19;
    private static final int TOMBSTONE_PAGE_SIZE = 22;
    private static final int TOMBSTONE_PID = 5;
    private static final int TOMBSTONE_PROCESS_UPTIME = 20;
    private static final int TOMBSTONE_REVISION = 3;
    private static final int TOMBSTONE_SELINUX_LABEL = 8;
    private static final int TOMBSTONE_SIGNAL_INFO = 10;
    private static final int TOMBSTONE_STACK_HISTORY_BUFFER = 26;
    private static final int TOMBSTONE_THREADS = 16;
    private static final int TOMBSTONE_TID = 6;
    private static final int TOMBSTONE_TIMESTAMP = 4;
    private static final int TOMBSTONE_UID = 7;

    private TombstoneDecoder() {
    }

    private static void expectVarint(final int fieldNumber, final int wireType) throws IOException {
        WireReader.expectWireType(fieldNumber, 0, wireType);
    }

    private static void expectBytes(final int fieldNumber, final int wireType) throws IOException {
        WireReader.expectWireType(fieldNumber, 2, wireType);
    }

    public static Tombstone decode(final InputStream input) throws IOException {
        return decode(WireReader.fromInputStream(input));
    }

    public static Tombstone decode(final byte[] data) throws IOException {
        return decode(new WireReader(data));
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0055. Please report as an issue. */
    private static Tombstone decode(final WireReader reader) throws IOException {
        Architecture architecture = Architecture.NONE;
        Architecture architecture2 = Architecture.NONE;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        String str = "";
        String str2 = "";
        String str3 = str2;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        boolean z = false;
        Signal signal = null;
        StackHistoryBuffer stackHistoryBuffer = null;
        String str4 = str3;
        String str5 = str4;
        while (true) {
            int readTag = reader.readTag();
            if (readTag != 0) {
                Architecture architecture3 = architecture;
                int fieldNumber = WireReader.getFieldNumber(readTag);
                Architecture architecture4 = architecture2;
                int wireType = WireReader.getWireType(readTag);
                switch (fieldNumber) {
                    case 1:
                        expectVarint(fieldNumber, wireType);
                        architecture3 = Architecture.fromValue(reader.readVarInt32());
                        architecture2 = architecture4;
                        break;
                    case 2:
                        expectBytes(fieldNumber, wireType);
                        str = reader.readString();
                        architecture2 = architecture4;
                        break;
                    case 3:
                        expectBytes(fieldNumber, wireType);
                        str4 = reader.readString();
                        architecture2 = architecture4;
                        break;
                    case 4:
                        expectBytes(fieldNumber, wireType);
                        str5 = reader.readString();
                        architecture2 = architecture4;
                        break;
                    case 5:
                        expectVarint(fieldNumber, wireType);
                        i = reader.readVarInt32();
                        architecture2 = architecture4;
                        break;
                    case 6:
                        expectVarint(fieldNumber, wireType);
                        i2 = reader.readVarInt32();
                        architecture2 = architecture4;
                        break;
                    case 7:
                        expectVarint(fieldNumber, wireType);
                        i3 = reader.readVarInt32();
                        architecture2 = architecture4;
                        break;
                    case 8:
                        expectBytes(fieldNumber, wireType);
                        str2 = reader.readString();
                        architecture2 = architecture4;
                        break;
                    case 9:
                        expectBytes(fieldNumber, wireType);
                        arrayList.add(reader.readString());
                        architecture2 = architecture4;
                        break;
                    case 10:
                        expectBytes(fieldNumber, wireType);
                        signal = decodeSignal(reader.readMessage());
                        architecture2 = architecture4;
                        break;
                    case 11:
                    case 12:
                    case 13:
                    default:
                        reader.skipField(wireType);
                        architecture2 = architecture4;
                        break;
                    case 14:
                        expectBytes(fieldNumber, wireType);
                        str3 = reader.readString();
                        architecture2 = architecture4;
                        break;
                    case 15:
                        expectBytes(fieldNumber, wireType);
                        arrayList3.add(decodeCause(reader.readMessage()));
                        architecture2 = architecture4;
                        break;
                    case 16:
                        expectBytes(fieldNumber, wireType);
                        decodeThreadMapEntry(reader.readMessage(), hashMap);
                        architecture2 = architecture4;
                        break;
                    case 17:
                        expectBytes(fieldNumber, wireType);
                        arrayList4.add(decodeMemoryMapping(reader.readMessage()));
                        architecture2 = architecture4;
                        break;
                    case 18:
                        expectBytes(fieldNumber, wireType);
                        arrayList5.add(decodeLogBuffer(reader.readMessage()));
                        architecture2 = architecture4;
                        break;
                    case 19:
                        expectBytes(fieldNumber, wireType);
                        arrayList6.add(decodeFD(reader.readMessage()));
                        architecture2 = architecture4;
                        break;
                    case 20:
                        expectVarint(fieldNumber, wireType);
                        i4 = reader.readVarInt32();
                        architecture2 = architecture4;
                        break;
                    case 21:
                        expectBytes(fieldNumber, wireType);
                        arrayList2.add(decodeCrashDetail(reader.readMessage()));
                        architecture2 = architecture4;
                        break;
                    case 22:
                        expectVarint(fieldNumber, wireType);
                        i5 = reader.readVarInt32();
                        architecture2 = architecture4;
                        break;
                    case 23:
                        expectVarint(fieldNumber, wireType);
                        z = reader.readBool();
                        architecture2 = architecture4;
                        break;
                    case 24:
                        expectVarint(fieldNumber, wireType);
                        architecture2 = Architecture.fromValue(reader.readVarInt32());
                        break;
                    case 25:
                        expectBytes(fieldNumber, wireType);
                        decodeThreadMapEntry(reader.readMessage(), hashMap2);
                        architecture2 = architecture4;
                        break;
                    case 26:
                        expectBytes(fieldNumber, wireType);
                        stackHistoryBuffer = decodeStackHistoryBuffer(reader.readMessage());
                        architecture2 = architecture4;
                        break;
                }
                architecture = architecture3;
            } else {
                return new Tombstone(architecture, architecture2, str, str4, str5, i, i2, i3, str2, arrayList, i4, signal, str3, arrayList2, arrayList3, hashMap, hashMap2, arrayList4, arrayList5, arrayList6, i5, z, stackHistoryBuffer);
            }
        }
    }

    static Signal decodeSignal(final WireReader reader) throws IOException {
        int i = 0;
        int i2 = 0;
        boolean z = false;
        int i3 = 0;
        int i4 = 0;
        boolean z2 = false;
        String str = "";
        String str2 = str;
        long j = 0;
        MemoryDump memoryDump = null;
        while (true) {
            int readTag = reader.readTag();
            if (readTag != 0) {
                int fieldNumber = WireReader.getFieldNumber(readTag);
                int wireType = WireReader.getWireType(readTag);
                switch (fieldNumber) {
                    case 1:
                        expectVarint(fieldNumber, wireType);
                        i = reader.readVarInt32();
                        break;
                    case 2:
                        expectBytes(fieldNumber, wireType);
                        str = reader.readString();
                        break;
                    case 3:
                        expectVarint(fieldNumber, wireType);
                        i2 = reader.readVarInt32();
                        break;
                    case 4:
                        expectBytes(fieldNumber, wireType);
                        str2 = reader.readString();
                        break;
                    case 5:
                        expectVarint(fieldNumber, wireType);
                        z = reader.readBool();
                        break;
                    case 6:
                        expectVarint(fieldNumber, wireType);
                        i3 = reader.readVarInt32();
                        break;
                    case 7:
                        expectVarint(fieldNumber, wireType);
                        i4 = reader.readVarInt32();
                        break;
                    case 8:
                        expectVarint(fieldNumber, wireType);
                        z2 = reader.readBool();
                        break;
                    case 9:
                        expectVarint(fieldNumber, wireType);
                        j = reader.readVarInt();
                        break;
                    case 10:
                        expectBytes(fieldNumber, wireType);
                        memoryDump = decodeMemoryDump(reader.readMessage());
                        break;
                    default:
                        reader.skipField(wireType);
                        break;
                }
            } else {
                return new Signal(i, str, i2, str2, z, i3, i4, z2, j, memoryDump);
            }
        }
    }

    static void decodeThreadMapEntry(final WireReader reader, final Map<Integer, TombstoneThread> threads) throws IOException {
        int i = 0;
        TombstoneThread tombstoneThread = null;
        while (true) {
            int readTag = reader.readTag();
            if (readTag == 0) {
                break;
            }
            int fieldNumber = WireReader.getFieldNumber(readTag);
            int wireType = WireReader.getWireType(readTag);
            if (fieldNumber == 1) {
                expectVarint(fieldNumber, wireType);
                i = reader.readVarInt32();
            } else if (fieldNumber == 2) {
                expectBytes(fieldNumber, wireType);
                tombstoneThread = decodeThread(reader.readMessage());
            } else {
                reader.skipField(wireType);
            }
        }
        if (tombstoneThread != null) {
            threads.put(Integer.valueOf(i), tombstoneThread);
        }
    }

    static TombstoneThread decodeThread(final WireReader reader) throws IOException {
        int fieldNumber;
        int wireType;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        int i = 0;
        long j = 0;
        String str = "";
        long j2 = 0;
        while (true) {
            int i2 = i;
            while (true) {
                int readTag = reader.readTag();
                if (readTag != 0) {
                    fieldNumber = WireReader.getFieldNumber(readTag);
                    wireType = WireReader.getWireType(readTag);
                    switch (fieldNumber) {
                        case 1:
                            break;
                        case 2:
                            expectBytes(fieldNumber, wireType);
                            str = reader.readString();
                            break;
                        case 3:
                            expectBytes(fieldNumber, wireType);
                            arrayList.add(decodeRegister(reader.readMessage()));
                            break;
                        case 4:
                            expectBytes(fieldNumber, wireType);
                            arrayList4.add(decodeBacktraceFrame(reader.readMessage()));
                            break;
                        case 5:
                            expectBytes(fieldNumber, wireType);
                            arrayList5.add(decodeMemoryDump(reader.readMessage()));
                            break;
                        case 6:
                            expectVarint(fieldNumber, wireType);
                            j = reader.readVarInt();
                            break;
                        case 7:
                            expectBytes(fieldNumber, wireType);
                            arrayList2.add(reader.readString());
                            break;
                        case 8:
                            expectVarint(fieldNumber, wireType);
                            j2 = reader.readVarInt();
                            break;
                        case 9:
                            expectBytes(fieldNumber, wireType);
                            arrayList3.add(reader.readString());
                            break;
                        default:
                            reader.skipField(wireType);
                            break;
                    }
                } else {
                    return new TombstoneThread(i2, str, arrayList, arrayList2, arrayList3, arrayList4, arrayList5, j, j2);
                }
            }
            expectVarint(fieldNumber, wireType);
            i = reader.readVarInt32();
        }
    }

    static BacktraceFrame decodeBacktraceFrame(final WireReader reader) throws IOException {
        long j = 0;
        long j2 = 0;
        long j3 = 0;
        long j4 = 0;
        long j5 = 0;
        String str = "";
        String str2 = str;
        String str3 = str2;
        while (true) {
            int readTag = reader.readTag();
            if (readTag != 0) {
                int fieldNumber = WireReader.getFieldNumber(readTag);
                int wireType = WireReader.getWireType(readTag);
                switch (fieldNumber) {
                    case 1:
                        expectVarint(fieldNumber, wireType);
                        j = reader.readVarInt();
                        break;
                    case 2:
                        expectVarint(fieldNumber, wireType);
                        j2 = reader.readVarInt();
                        break;
                    case 3:
                        expectVarint(fieldNumber, wireType);
                        j3 = reader.readVarInt();
                        break;
                    case 4:
                        expectBytes(fieldNumber, wireType);
                        str = reader.readString();
                        continue;
                    case 5:
                        expectVarint(fieldNumber, wireType);
                        j4 = reader.readVarInt();
                        break;
                    case 6:
                        expectBytes(fieldNumber, wireType);
                        str2 = reader.readString();
                        continue;
                    case 7:
                        expectVarint(fieldNumber, wireType);
                        j5 = reader.readVarInt();
                        break;
                    case 8:
                        expectBytes(fieldNumber, wireType);
                        str3 = reader.readString();
                        continue;
                    default:
                        reader.skipField(wireType);
                        continue;
                }
            } else {
                return new BacktraceFrame(j, j2, j3, str, j4, str2, j5, str3);
            }
        }
    }

    static Register decodeRegister(final WireReader reader) throws IOException {
        String str = "";
        long j = 0;
        while (true) {
            int readTag = reader.readTag();
            if (readTag != 0) {
                int fieldNumber = WireReader.getFieldNumber(readTag);
                int wireType = WireReader.getWireType(readTag);
                if (fieldNumber == 1) {
                    expectBytes(fieldNumber, wireType);
                    str = reader.readString();
                } else if (fieldNumber == 2) {
                    expectVarint(fieldNumber, wireType);
                    j = reader.readVarInt();
                } else {
                    reader.skipField(wireType);
                }
            } else {
                return new Register(str, j);
            }
        }
    }

    static MemoryMapping decodeMemoryMapping(final WireReader reader) throws IOException {
        long j = 0;
        long j2 = 0;
        long j3 = 0;
        long j4 = 0;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        String str = "";
        String str2 = str;
        while (true) {
            int readTag = reader.readTag();
            if (readTag != 0) {
                int fieldNumber = WireReader.getFieldNumber(readTag);
                int wireType = WireReader.getWireType(readTag);
                switch (fieldNumber) {
                    case 1:
                        expectVarint(fieldNumber, wireType);
                        j = reader.readVarInt();
                        break;
                    case 2:
                        expectVarint(fieldNumber, wireType);
                        j2 = reader.readVarInt();
                        break;
                    case 3:
                        expectVarint(fieldNumber, wireType);
                        j3 = reader.readVarInt();
                        break;
                    case 4:
                        expectVarint(fieldNumber, wireType);
                        z = reader.readBool();
                        continue;
                    case 5:
                        expectVarint(fieldNumber, wireType);
                        z2 = reader.readBool();
                        continue;
                    case 6:
                        expectVarint(fieldNumber, wireType);
                        z3 = reader.readBool();
                        continue;
                    case 7:
                        expectBytes(fieldNumber, wireType);
                        str = reader.readString();
                        continue;
                    case 8:
                        expectBytes(fieldNumber, wireType);
                        str2 = reader.readString();
                        continue;
                    case 9:
                        expectVarint(fieldNumber, wireType);
                        j4 = reader.readVarInt();
                        break;
                    default:
                        reader.skipField(wireType);
                        continue;
                }
            } else {
                return new MemoryMapping(j, j2, j3, z, z2, z3, str, str2, j4);
            }
        }
    }

    static MemoryDump decodeMemoryDump(final WireReader reader) throws IOException {
        byte[] bArr = new byte[0];
        String str = "";
        String str2 = str;
        long j = 0;
        ArmMTEMetadata armMTEMetadata = null;
        while (true) {
            int readTag = reader.readTag();
            if (readTag != 0) {
                int fieldNumber = WireReader.getFieldNumber(readTag);
                int wireType = WireReader.getWireType(readTag);
                if (fieldNumber == 1) {
                    expectBytes(fieldNumber, wireType);
                    str = reader.readString();
                } else if (fieldNumber == 2) {
                    expectBytes(fieldNumber, wireType);
                    str2 = reader.readString();
                } else if (fieldNumber == 3) {
                    expectVarint(fieldNumber, wireType);
                    j = reader.readVarInt();
                } else if (fieldNumber == 4) {
                    expectBytes(fieldNumber, wireType);
                    bArr = reader.readBytes();
                } else if (fieldNumber == 6) {
                    expectBytes(fieldNumber, wireType);
                    armMTEMetadata = decodeArmMTEMetadata(reader.readMessage());
                } else {
                    reader.skipField(wireType);
                }
            } else {
                return new MemoryDump(str, str2, j, bArr, armMTEMetadata);
            }
        }
    }

    static ArmMTEMetadata decodeArmMTEMetadata(final WireReader reader) throws IOException {
        byte[] bArr = new byte[0];
        while (true) {
            int readTag = reader.readTag();
            if (readTag != 0) {
                int fieldNumber = WireReader.getFieldNumber(readTag);
                int wireType = WireReader.getWireType(readTag);
                if (fieldNumber == 1) {
                    expectBytes(fieldNumber, wireType);
                    bArr = reader.readBytes();
                } else {
                    reader.skipField(wireType);
                }
            } else {
                return new ArmMTEMetadata(bArr);
            }
        }
    }

    static Cause decodeCause(final WireReader reader) throws IOException {
        String str = "";
        MemoryError memoryError = null;
        while (true) {
            int readTag = reader.readTag();
            if (readTag != 0) {
                int fieldNumber = WireReader.getFieldNumber(readTag);
                int wireType = WireReader.getWireType(readTag);
                if (fieldNumber == 1) {
                    expectBytes(fieldNumber, wireType);
                    str = reader.readString();
                } else if (fieldNumber == 2) {
                    expectBytes(fieldNumber, wireType);
                    memoryError = decodeMemoryError(reader.readMessage());
                } else {
                    reader.skipField(wireType);
                }
            } else {
                return new Cause(str, memoryError);
            }
        }
    }

    static MemoryError decodeMemoryError(final WireReader reader) throws IOException {
        MemoryError.Tool tool = MemoryError.Tool.GWP_ASAN;
        MemoryError.Type type = MemoryError.Type.UNKNOWN;
        HeapObject heapObject = null;
        while (true) {
            int readTag = reader.readTag();
            if (readTag != 0) {
                int fieldNumber = WireReader.getFieldNumber(readTag);
                int wireType = WireReader.getWireType(readTag);
                if (fieldNumber == 1) {
                    expectVarint(fieldNumber, wireType);
                    tool = MemoryError.Tool.fromValue(reader.readVarInt32());
                } else if (fieldNumber == 2) {
                    expectVarint(fieldNumber, wireType);
                    type = MemoryError.Type.fromValue(reader.readVarInt32());
                } else if (fieldNumber == 3) {
                    expectBytes(fieldNumber, wireType);
                    heapObject = decodeHeapObject(reader.readMessage());
                } else {
                    reader.skipField(wireType);
                }
            } else {
                return new MemoryError(tool, type, heapObject);
            }
        }
    }

    static HeapObject decodeHeapObject(final WireReader reader) throws IOException {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        long j = 0;
        long j2 = 0;
        long j3 = 0;
        long j4 = 0;
        while (true) {
            int readTag = reader.readTag();
            if (readTag != 0) {
                int fieldNumber = WireReader.getFieldNumber(readTag);
                int wireType = WireReader.getWireType(readTag);
                switch (fieldNumber) {
                    case 1:
                        expectVarint(fieldNumber, wireType);
                        j4 = reader.readVarInt();
                        break;
                    case 2:
                        expectVarint(fieldNumber, wireType);
                        j = reader.readVarInt();
                        break;
                    case 3:
                        expectVarint(fieldNumber, wireType);
                        j2 = reader.readVarInt();
                        break;
                    case 4:
                        expectBytes(fieldNumber, wireType);
                        arrayList.add(decodeBacktraceFrame(reader.readMessage()));
                        break;
                    case 5:
                        expectVarint(fieldNumber, wireType);
                        j3 = reader.readVarInt();
                        break;
                    case 6:
                        expectBytes(fieldNumber, wireType);
                        arrayList2.add(decodeBacktraceFrame(reader.readMessage()));
                        break;
                    default:
                        reader.skipField(wireType);
                        break;
                }
            } else {
                return new HeapObject(j4, j, j2, arrayList, j3, arrayList2);
            }
        }
    }

    static FD decodeFD(final WireReader reader) throws IOException {
        int i = 0;
        String str = "";
        String str2 = str;
        long j = 0;
        while (true) {
            int readTag = reader.readTag();
            if (readTag != 0) {
                int fieldNumber = WireReader.getFieldNumber(readTag);
                int wireType = WireReader.getWireType(readTag);
                if (fieldNumber == 1) {
                    expectVarint(fieldNumber, wireType);
                    i = reader.readVarInt32();
                } else if (fieldNumber == 2) {
                    expectBytes(fieldNumber, wireType);
                    str = reader.readString();
                } else if (fieldNumber == 3) {
                    expectBytes(fieldNumber, wireType);
                    str2 = reader.readString();
                } else if (fieldNumber == 4) {
                    expectVarint(fieldNumber, wireType);
                    j = reader.readVarInt();
                } else {
                    reader.skipField(wireType);
                }
            } else {
                return new FD(i, str, str2, j);
            }
        }
    }

    static LogBuffer decodeLogBuffer(final WireReader reader) throws IOException {
        ArrayList arrayList = new ArrayList();
        String str = "";
        while (true) {
            int readTag = reader.readTag();
            if (readTag != 0) {
                int fieldNumber = WireReader.getFieldNumber(readTag);
                int wireType = WireReader.getWireType(readTag);
                if (fieldNumber == 1) {
                    expectBytes(fieldNumber, wireType);
                    str = reader.readString();
                } else if (fieldNumber == 2) {
                    expectBytes(fieldNumber, wireType);
                    arrayList.add(decodeLogMessage(reader.readMessage()));
                } else {
                    reader.skipField(wireType);
                }
            } else {
                return new LogBuffer(str, arrayList);
            }
        }
    }

    static LogMessage decodeLogMessage(final WireReader reader) throws IOException {
        String str = "";
        String str2 = str;
        String str3 = str2;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int readTag = reader.readTag();
            if (readTag != 0) {
                int fieldNumber = WireReader.getFieldNumber(readTag);
                int wireType = WireReader.getWireType(readTag);
                switch (fieldNumber) {
                    case 1:
                        expectBytes(fieldNumber, wireType);
                        str = reader.readString();
                        break;
                    case 2:
                        expectVarint(fieldNumber, wireType);
                        i = reader.readVarInt32();
                        break;
                    case 3:
                        expectVarint(fieldNumber, wireType);
                        i2 = reader.readVarInt32();
                        break;
                    case 4:
                        expectVarint(fieldNumber, wireType);
                        i3 = reader.readVarInt32();
                        break;
                    case 5:
                        expectBytes(fieldNumber, wireType);
                        str2 = reader.readString();
                        break;
                    case 6:
                        expectBytes(fieldNumber, wireType);
                        str3 = reader.readString();
                        break;
                    default:
                        reader.skipField(wireType);
                        break;
                }
            } else {
                return new LogMessage(str, i, i2, i3, str2, str3);
            }
        }
    }

    static CrashDetail decodeCrashDetail(final WireReader reader) throws IOException {
        byte[] bArr = new byte[0];
        byte[] bArr2 = new byte[0];
        while (true) {
            int readTag = reader.readTag();
            if (readTag != 0) {
                int fieldNumber = WireReader.getFieldNumber(readTag);
                int wireType = WireReader.getWireType(readTag);
                if (fieldNumber == 1) {
                    expectBytes(fieldNumber, wireType);
                    bArr = reader.readBytes();
                } else if (fieldNumber == 2) {
                    expectBytes(fieldNumber, wireType);
                    bArr2 = reader.readBytes();
                } else {
                    reader.skipField(wireType);
                }
            } else {
                return new CrashDetail(bArr, bArr2);
            }
        }
    }

    static StackHistoryBuffer decodeStackHistoryBuffer(final WireReader reader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long j = 0;
        while (true) {
            int readTag = reader.readTag();
            if (readTag != 0) {
                int fieldNumber = WireReader.getFieldNumber(readTag);
                int wireType = WireReader.getWireType(readTag);
                if (fieldNumber == 1) {
                    expectVarint(fieldNumber, wireType);
                    j = reader.readVarInt();
                } else if (fieldNumber == 2) {
                    expectBytes(fieldNumber, wireType);
                    arrayList.add(decodeStackHistoryBufferEntry(reader.readMessage()));
                } else {
                    reader.skipField(wireType);
                }
            } else {
                return new StackHistoryBuffer(j, arrayList);
            }
        }
    }

    static StackHistoryBufferEntry decodeStackHistoryBufferEntry(final WireReader reader) throws IOException {
        BacktraceFrame backtraceFrame = null;
        long j = 0;
        long j2 = 0;
        while (true) {
            int readTag = reader.readTag();
            if (readTag != 0) {
                int fieldNumber = WireReader.getFieldNumber(readTag);
                int wireType = WireReader.getWireType(readTag);
                if (fieldNumber == 1) {
                    expectBytes(fieldNumber, wireType);
                    backtraceFrame = decodeBacktraceFrame(reader.readMessage());
                } else if (fieldNumber == 2) {
                    expectVarint(fieldNumber, wireType);
                    j = reader.readVarInt();
                } else if (fieldNumber == 3) {
                    expectVarint(fieldNumber, wireType);
                    j2 = reader.readVarInt();
                } else {
                    reader.skipField(wireType);
                }
            } else {
                return new StackHistoryBufferEntry(backtraceFrame, j, j2);
            }
        }
    }
}
