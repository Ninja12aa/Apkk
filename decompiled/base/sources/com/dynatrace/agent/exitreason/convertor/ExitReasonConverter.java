package com.dynatrace.agent.exitreason.convertor;

import android.app.ApplicationExitInfo;
import com.dynatrace.android.agent.util.Utility;
import defpackage.BacktraceFrame;
import defpackage.Cause;
import defpackage.Signal;
import defpackage.Thread;
import defpackage.Tombstone;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;
import kotlin.text.HexExtensionsKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: ExitReasonConverter.kt */
/* loaded from: classes.dex */
public final class ExitReasonConverter {
    public final JSONObject convertAnr(ApplicationExitInfo applicationExitInfo) {
        String description;
        InputStream traceInputStream;
        String description2;
        Intrinsics.checkNotNullParameter(applicationExitInfo, "applicationExitInfo");
        Utility.devLog("dtxCrashTracker", "anr " + applicationExitInfo);
        try {
            JSONObject generateBaseJson = generateBaseJson();
            generateBaseJson.put("characteristics.has_anr", true);
            description = applicationExitInfo.getDescription();
            if (description != null) {
                description2 = applicationExitInfo.getDescription();
                generateBaseJson.put("exception.message", description2);
            }
            traceInputStream = applicationExitInfo.getTraceInputStream();
            if (traceInputStream == null) {
                return generateBaseJson;
            }
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(traceInputStream, Charsets.UTF_8), 8192);
            try {
                String readText = TextStreamsKt.readText(bufferedReader);
                CloseableKt.closeFinally(bufferedReader, null);
                String extractThreadsInfo = extractThreadsInfo(readText);
                if (extractThreadsInfo.length() > 0) {
                    generateBaseJson.put("exception.stack_trace", extractThreadsInfo);
                    return generateBaseJson;
                }
                Utility.devLog("dtxCrashTracker", "anr threads don't match pattern");
                return generateBaseJson;
            } finally {
            }
        } catch (JSONException unused) {
            Utility.devLog("dtxCrashTracker", "anr event cannot be created");
            return null;
        }
    }

    public final JSONObject convertNativeCrash(ApplicationExitInfo applicationExitInfo) {
        InputStream traceInputStream;
        String description;
        String description2;
        Intrinsics.checkNotNullParameter(applicationExitInfo, "applicationExitInfo");
        Utility.devLog("dtxCrashTracker", "native crash " + applicationExitInfo);
        try {
            traceInputStream = applicationExitInfo.getTraceInputStream();
            Tombstone tombstone = traceInputStream != null ? (Tombstone) Tombstone.ADAPTER.decode(traceInputStream) : null;
            if (tombstone != null) {
                description2 = applicationExitInfo.getDescription();
                return parseNativeCrash$com_dynatrace_agent_release(tombstone, description2);
            }
            JSONObject generateBaseJson = generateBaseJson();
            generateBaseJson.put("characteristics.has_crash", true);
            description = applicationExitInfo.getDescription();
            putOptional(generateBaseJson, "exception.message", description, "applicationExitInfo.description is null");
            return generateBaseJson;
        } catch (Exception unused) {
            Utility.devLog("dtxCrashTracker", "native crash event cannot be created");
            return null;
        }
    }

    public final JSONObject parseNativeCrash$com_dynatrace_agent_release(Tombstone tombstone, String str) {
        Intrinsics.checkNotNullParameter(tombstone, "tombstone");
        JSONObject generateBaseJson = generateBaseJson();
        generateBaseJson.put("characteristics.has_crash", true);
        putMessage(generateBaseJson, tombstone, str);
        putSignalCrashName(generateBaseJson, tombstone);
        putExceptionType(generateBaseJson, tombstone);
        putStackTrace(generateBaseJson, tombstone);
        return generateBaseJson;
    }

    private final void putMessage(JSONObject jSONObject, Tombstone tombstone, String str) {
        String name;
        if (tombstone.getAbort_message().length() > 0) {
            str = tombstone.getAbort_message();
        } else if (tombstone.getCauses().isEmpty()) {
            Signal signal_info = tombstone.getSignal_info();
            if (signal_info != null && (name = signal_info.getName()) != null && name.length() > 0) {
                str = tombstone.getSignal_info().getName();
            } else if (tombstone.getSignal_info() != null && tombstone.getSignal_info().getNumber() != 0) {
                str = "signal " + tombstone.getSignal_info().getNumber();
            }
        } else {
            str = CollectionsKt.joinToString$default(tombstone.getCauses(), ". ", null, null, 0, null, new Function1() { // from class: com.dynatrace.agent.exitreason.convertor.ExitReasonConverter$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    CharSequence putMessage$lambda$4;
                    putMessage$lambda$4 = ExitReasonConverter.putMessage$lambda$4((Cause) obj);
                    return putMessage$lambda$4;
                }
            }, 30, null);
        }
        putOptional$default(this, jSONObject, "exception.message", str, null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence putMessage$lambda$4(Cause cause) {
        Intrinsics.checkNotNullParameter(cause, "cause");
        return cause.getHuman_readable();
    }

    private final void putSignalCrashName(JSONObject jSONObject, Tombstone tombstone) {
        Signal signal_info = tombstone.getSignal_info();
        String str = null;
        if (signal_info != null) {
            if (signal_info.getName().length() > 0) {
                str = signal_info.getName();
            } else if (signal_info.getNumber() != 0) {
                str = "signal " + signal_info.getNumber();
            }
        }
        putOptional$default(this, jSONObject, "exception.crash_signal_name", str, null, 4, null);
    }

    private final void putExceptionType(JSONObject jSONObject, Tombstone tombstone) {
        String abort_message = tombstone.getAbort_message();
        String str = null;
        if (abort_message.length() <= 0 || !StringsKt.startsWith$default(abort_message, "terminating with uncaught exception of type ", false, 2, (Object) null)) {
            abort_message = null;
        }
        if (abort_message != null) {
            String substring = abort_message.substring(44);
            Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
            if (substring != null) {
                str = StringsKt.substringBefore$default(substring, ": ", (String) null, 2, (Object) null);
            }
        }
        putOptional$default(this, jSONObject, "exception.type", str, null, 4, null);
    }

    private final void putStackTrace(JSONObject jSONObject, Tombstone tombstone) {
        putOptional(jSONObject, "exception.stack_trace", extractNativeThreadsInfo(tombstone), "native crash threads cannot be extracted");
    }

    static /* synthetic */ void putOptional$default(ExitReasonConverter exitReasonConverter, JSONObject jSONObject, String str, String str2, String str3, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = "key " + str + " dropped because extracted value is 'null'";
        }
        exitReasonConverter.putOptional(jSONObject, str, str2, str3);
    }

    private final void putOptional(JSONObject jSONObject, String str, String str2, String str3) {
        if (str2 == null) {
            Utility.devLog("dtxCrashTracker", str3);
        } else {
            jSONObject.put(str, str2);
        }
    }

    private final String extractNativeThreadsInfo(Tombstone tombstone) {
        Map threads = tombstone.getThreads();
        if (threads.isEmpty()) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("*** *** *** *** *** *** *** *** *** *** *** *** *** *** *** ***");
        sb.append("\n");
        sb.append("ABI: " + tombstone.getArch().name());
        sb.append("\n");
        sb.append("Process uptime: " + tombstone.getProcess_uptime() + 's');
        sb.append("\n");
        if (!tombstone.getCommand_line().isEmpty()) {
            sb.append("Cmdline: " + tombstone.getCommand_line());
            sb.append("\n");
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("pid: ");
        sb2.append(tombstone.getPid());
        sb2.append(", tid: ");
        sb2.append(tombstone.getTid());
        sb2.append(", name: ");
        Thread thread = (Thread) threads.get(Integer.valueOf(tombstone.getTid()));
        sb2.append(thread != null ? thread.getName() : null);
        sb.append(sb2.toString());
        sb.append("\n");
        Signal signal_info = tombstone.getSignal_info();
        if (signal_info != null) {
            sb.append("signal " + signal_info.getNumber() + " (" + signal_info.getName() + "), code " + signal_info.getCode() + " (" + signal_info.getCode_name() + "), fault addr " + HexExtensionsKt.toHexString$default(signal_info.getFault_address(), null, 1, null));
            sb.append("\n");
        }
        Iterator it = moveRootThreadToTop(MapsKt.toMutableMap(threads), tombstone.getTid()).entrySet().iterator();
        while (it.hasNext()) {
            Thread thread2 = (Thread) ((Map.Entry) it.next()).getValue();
            sb.append(thread2.getName() + ':');
            sb.append("\n");
            int i = 0;
            for (Object obj : thread2.getCurrent_backtrace()) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                BacktraceFrame backtraceFrame = (BacktraceFrame) obj;
                sb.append("      #" + StringsKt.padStart(String.valueOf(i), 2, '0') + " pc " + HexExtensionsKt.toHexString$default(backtraceFrame.getRel_pc(), null, 1, null) + ' ' + backtraceFrame.getFile_name() + " (" + backtraceFrame.getFunction_name() + '+' + backtraceFrame.getFunction_offset() + ") (BuildId: " + backtraceFrame.getBuild_id() + ')');
                sb.append("\n");
                i = i2;
            }
            sb.append("\n");
        }
        return sb.toString();
    }

    private final Map moveRootThreadToTop(Map map, int i) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Thread thread = (Thread) map.get(Integer.valueOf(i));
        if (thread != null) {
            linkedHashMap.put(Integer.valueOf(i), thread);
        }
        for (Map.Entry entry : map.entrySet()) {
            int intValue = ((Number) entry.getKey()).intValue();
            Thread thread2 = (Thread) entry.getValue();
            if (intValue != i) {
                linkedHashMap.put(Integer.valueOf(intValue), thread2);
            }
        }
        return linkedHashMap;
    }

    private final String extractThreadsInfo(String str) {
        return SequencesKt.joinToString$default(SequencesKt.map(Regex.findAll$default(new Regex("(?ms)^\".*?(?=\\n\\s*(?:DumpLatency|\\s*$))"), str, 0, 2, null), new Function1() { // from class: com.dynatrace.agent.exitreason.convertor.ExitReasonConverter$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                String extractThreadsInfo$lambda$10;
                extractThreadsInfo$lambda$10 = ExitReasonConverter.extractThreadsInfo$lambda$10((MatchResult) obj);
                return extractThreadsInfo$lambda$10;
            }
        }), "\n\n", null, null, 0, null, null, 62, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String extractThreadsInfo$lambda$10(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getValue();
    }

    private final JSONObject generateBaseJson() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("characteristics.has_error", true);
        jSONObject.put("error.is_fatal", true);
        return jSONObject;
    }
}
