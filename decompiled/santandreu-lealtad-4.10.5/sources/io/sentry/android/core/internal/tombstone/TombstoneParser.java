package io.sentry.android.core.internal.tombstone;

import com.abovevacant.epitaph.core.BacktraceFrame;
import com.abovevacant.epitaph.core.MemoryMapping;
import com.abovevacant.epitaph.core.Register;
import com.abovevacant.epitaph.core.Signal;
import com.abovevacant.epitaph.core.Tombstone;
import com.abovevacant.epitaph.core.TombstoneThread;
import com.abovevacant.epitaph.wire.TombstoneDecoder;
import io.sentry.SentryEvent;
import io.sentry.SentryLevel;
import io.sentry.SentryStackTraceFactory;
import io.sentry.android.core.internal.util.NativeEventUtils;
import io.sentry.protocol.DebugImage;
import io.sentry.protocol.DebugMeta;
import io.sentry.protocol.Mechanism;
import io.sentry.protocol.Message;
import io.sentry.protocol.SentryException;
import io.sentry.protocol.SentryStackFrame;
import io.sentry.protocol.SentryStackTrace;
import io.sentry.protocol.SentryThread;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import kotlin.UByte$$ExternalSyntheticBackport0;

/* loaded from: classes4.dex */
public class TombstoneParser implements Closeable {
    private final Map<String, String> excTypeValueMap;
    private final List<String> inAppExcludes;
    private final List<String> inAppIncludes;
    private final String nativeLibraryDir;
    private final InputStream tombstoneStream;

    /* JADX INFO: Access modifiers changed from: private */
    public static String formatHex(long j) {
        return String.format("0x%x", Long.valueOf(j));
    }

    public TombstoneParser(List<String> list, List<String> list2, String str) {
        this(null, list, list2, str);
    }

    public TombstoneParser(InputStream inputStream, List<String> list, List<String> list2, String str) {
        HashMap hashMap = new HashMap();
        this.excTypeValueMap = hashMap;
        this.tombstoneStream = inputStream;
        this.inAppIncludes = list;
        this.inAppExcludes = list2;
        this.nativeLibraryDir = str;
        hashMap.put("SIGILL", "IllegalInstruction");
        hashMap.put("SIGTRAP", "Trap");
        hashMap.put("SIGABRT", "Abort");
        hashMap.put("SIGBUS", "BusError");
        hashMap.put("SIGFPE", "FloatingPointException");
        hashMap.put("SIGSEGV", "Segfault");
    }

    public SentryEvent parse() throws IOException {
        InputStream inputStream = this.tombstoneStream;
        if (inputStream == null) {
            throw new IOException("No InputStream provided; use parse(Tombstone) instead.");
        }
        return parse(TombstoneDecoder.decode(inputStream));
    }

    public SentryEvent parse(Tombstone tombstone) {
        SentryEvent sentryEvent = new SentryEvent();
        sentryEvent.setLevel(SentryLevel.FATAL);
        sentryEvent.setPlatform("native");
        sentryEvent.setMessage(constructMessage(tombstone));
        sentryEvent.setDebugMeta(createDebugMeta(tombstone));
        sentryEvent.setExceptions(createException(tombstone));
        sentryEvent.setThreads(createThreads(tombstone, (SentryException) ((List) Objects.requireNonNull(sentryEvent.getExceptions())).get(0)));
        return sentryEvent;
    }

    private List<SentryThread> createThreads(Tombstone tombstone, SentryException sentryException) {
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<Integer, TombstoneThread>> it = tombstone.threads.entrySet().iterator();
        while (it.hasNext()) {
            TombstoneThread value = it.next().getValue();
            SentryThread sentryThread = new SentryThread();
            sentryThread.setId(Long.valueOf(r2.getKey().intValue()));
            sentryThread.setName(value.name);
            SentryStackTrace createStackTrace = createStackTrace(value);
            sentryThread.setStacktrace(createStackTrace);
            if (tombstone.tid == value.id) {
                sentryThread.setCrashed(true);
                sentryException.setStacktrace(createStackTrace);
            }
            if (tombstone.pid == value.id) {
                sentryThread.setName(SentryThread.JsonKeys.MAIN);
                sentryThread.setMain(true);
            }
            arrayList.add(sentryThread);
        }
        return arrayList;
    }

    private SentryStackTrace createStackTrace(TombstoneThread tombstoneThread) {
        Boolean isInApp;
        ArrayList arrayList = new ArrayList();
        for (BacktraceFrame backtraceFrame : tombstoneThread.backtrace) {
            if (!backtraceFrame.fileName.endsWith("libart.so") && (!backtraceFrame.fileName.startsWith("<anonymous") || !backtraceFrame.functionName.isEmpty())) {
                SentryStackFrame sentryStackFrame = new SentryStackFrame();
                sentryStackFrame.setPackage(backtraceFrame.fileName);
                sentryStackFrame.setFunction(backtraceFrame.functionName);
                sentryStackFrame.setInstructionAddr(formatHex(backtraceFrame.pc));
                if (!backtraceFrame.buildId.isEmpty() && backtraceFrame.pc >= backtraceFrame.relPc) {
                    sentryStackFrame.setImageAddr(formatHex(backtraceFrame.pc - backtraceFrame.relPc));
                }
                String str = backtraceFrame.functionName;
                if (str.isEmpty()) {
                    isInApp = Boolean.FALSE;
                } else {
                    isInApp = SentryStackTraceFactory.isInApp(str, this.inAppIncludes, this.inAppExcludes);
                }
                boolean z = true;
                boolean z2 = this.nativeLibraryDir != null && backtraceFrame.fileName.startsWith(this.nativeLibraryDir);
                if ((isInApp == null || !isInApp.booleanValue()) && !z2) {
                    z = false;
                }
                sentryStackFrame.setInApp(Boolean.valueOf(z));
                arrayList.add(0, sentryStackFrame);
            }
        }
        SentryStackTrace sentryStackTrace = new SentryStackTrace();
        sentryStackTrace.setFrames(arrayList);
        sentryStackTrace.setInstructionAddressAdjustment(SentryStackTrace.InstructionAddressAdjustment.NONE);
        HashMap hashMap = new HashMap();
        for (Register register : tombstoneThread.registers) {
            hashMap.put(register.name, formatHex(register.value));
        }
        sentryStackTrace.setRegisters(hashMap);
        return sentryStackTrace;
    }

    private List<SentryException> createException(Tombstone tombstone) {
        SentryException sentryException = new SentryException();
        if (tombstone.hasSignal()) {
            Signal signal = tombstone.signal;
            sentryException.setType(signal.name);
            sentryException.setValue(this.excTypeValueMap.get(signal.name));
            sentryException.setMechanism(createMechanismFromSignalInfo(signal));
        }
        sentryException.setThreadId(Long.valueOf(tombstone.tid));
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(sentryException);
        return arrayList;
    }

    private static Mechanism createMechanismFromSignalInfo(Signal signal) {
        Mechanism mechanism = new Mechanism();
        mechanism.setType(NativeExceptionMechanism.TOMBSTONE.getValue());
        mechanism.setHandled(false);
        mechanism.setSynthetic(true);
        HashMap hashMap = new HashMap();
        hashMap.put("number", Integer.valueOf(signal.number));
        hashMap.put("name", signal.name);
        hashMap.put("code", Integer.valueOf(signal.code));
        hashMap.put("code_name", signal.codeName);
        mechanism.setMeta(hashMap);
        return mechanism;
    }

    private Message constructMessage(Tombstone tombstone) {
        Message message = new Message();
        Signal signal = tombstone.signal;
        String m = UByte$$ExternalSyntheticBackport0.m(" ", tombstone.commandLine);
        if (tombstone.hasSignal()) {
            String str = tombstone.abortMessage;
            message.setFormatted(String.format(Locale.ROOT, "%sFatal signal %s (%d), %s (%d), pid = %d (%s)", !str.isEmpty() ? str + ": " : "", signal.name, Integer.valueOf(signal.number), signal.codeName, Integer.valueOf(signal.code), Integer.valueOf(tombstone.pid), m));
            return message;
        }
        message.setFormatted(String.format(Locale.ROOT, "Fatal exit pid = %d (%s)", Integer.valueOf(tombstone.pid), m));
        return message;
    }

    private static class ModuleAccumulator {
        private static final long PAGE_SIZE_16KIB = 16384;
        private static final long PAGE_SIZE_4KIB = 4096;
        long beginAddress;
        String buildId;
        long endAddress;
        String mappingName;
        long previousBeginAddress;
        long previousEndAddress;
        long previousOffset;

        ModuleAccumulator(MemoryMapping memoryMapping) {
            this.mappingName = memoryMapping.mappingName;
            this.buildId = memoryMapping.buildId;
            this.beginAddress = memoryMapping.beginAddress;
            this.endAddress = memoryMapping.endAddress;
            this.previousBeginAddress = memoryMapping.beginAddress;
            this.previousEndAddress = memoryMapping.endAddress;
            this.previousOffset = memoryMapping.offset;
        }

        boolean isSameModule(MemoryMapping memoryMapping) {
            return this.mappingName.equals(memoryMapping.mappingName) && this.buildId.equals(memoryMapping.buildId);
        }

        boolean canExtendTo(MemoryMapping memoryMapping, long j) {
            if (this.mappingName.equals(memoryMapping.mappingName) && memoryMapping.beginAddress >= this.previousEndAddress && memoryMapping.offset >= this.previousOffset) {
                long j2 = (memoryMapping.beginAddress - this.previousEndAddress) - (memoryMapping.offset - (this.previousOffset + (this.previousEndAddress - this.previousBeginAddress)));
                if (j <= 0) {
                    j = 4096;
                }
                long max = Math.max(j, 16384L);
                if (j2 >= (-max) && j2 <= max) {
                    return true;
                }
            }
            return false;
        }

        void extendTo(MemoryMapping memoryMapping) {
            this.endAddress = Math.max(this.endAddress, memoryMapping.endAddress);
            this.previousBeginAddress = memoryMapping.beginAddress;
            this.previousEndAddress = memoryMapping.endAddress;
            this.previousOffset = memoryMapping.offset;
        }

        DebugImage toDebugImage() {
            if (this.buildId.isEmpty()) {
                return null;
            }
            DebugImage debugImage = new DebugImage();
            debugImage.setCodeId(this.buildId);
            debugImage.setCodeFile(this.mappingName);
            String buildIdToDebugId = NativeEventUtils.buildIdToDebugId(this.buildId);
            if (buildIdToDebugId == null) {
                buildIdToDebugId = this.buildId;
            }
            debugImage.setDebugId(buildIdToDebugId);
            debugImage.setImageAddr(TombstoneParser.formatHex(this.beginAddress));
            debugImage.setImageSize(this.endAddress - this.beginAddress);
            debugImage.setType("elf");
            return debugImage;
        }
    }

    private DebugMeta createDebugMeta(Tombstone tombstone) {
        DebugImage debugImage;
        DebugImage debugImage2;
        ArrayList arrayList = new ArrayList();
        ModuleAccumulator moduleAccumulator = null;
        for (MemoryMapping memoryMapping : tombstone.memoryMappings) {
            if (memoryMapping.read) {
                String str = memoryMapping.mappingName;
                if (!str.isEmpty() && !str.startsWith("/dev/")) {
                    if (!memoryMapping.buildId.isEmpty()) {
                        if (moduleAccumulator != null && moduleAccumulator.isSameModule(memoryMapping)) {
                            moduleAccumulator.extendTo(memoryMapping);
                        } else {
                            if (moduleAccumulator != null && (debugImage2 = moduleAccumulator.toDebugImage()) != null) {
                                arrayList.add(debugImage2);
                            }
                            moduleAccumulator = new ModuleAccumulator(memoryMapping);
                        }
                    } else if (moduleAccumulator != null && moduleAccumulator.canExtendTo(memoryMapping, tombstone.pageSize)) {
                        moduleAccumulator.extendTo(memoryMapping);
                    }
                }
            }
        }
        if (moduleAccumulator != null && (debugImage = moduleAccumulator.toDebugImage()) != null) {
            arrayList.add(debugImage);
        }
        DebugMeta debugMeta = new DebugMeta();
        debugMeta.setImages(arrayList);
        return debugMeta;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        InputStream inputStream = this.tombstoneStream;
        if (inputStream != null) {
            inputStream.close();
        }
    }
}
