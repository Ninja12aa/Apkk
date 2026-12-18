package com.dynatrace.agent.events.error;

import com.dynatrace.android.agent.util.Utility;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.nio.charset.StandardCharsets;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class ErrorEvent {
    public static JSONObject crashEvent(Throwable th) {
        try {
            JSONObject generateBaseErrorEvent = generateBaseErrorEvent(th, false);
            generateBaseErrorEvent.put("characteristics.has_crash", true);
            generateBaseErrorEvent.put("error.is_fatal", true);
            Utility.devLog("dtxEventGeneration", "crash event: " + generateBaseErrorEvent);
            return generateBaseErrorEvent;
        } catch (JSONException unused) {
            Utility.devLog("dtxEventGeneration", "crash event can't be generated");
            return null;
        }
    }

    public static JSONObject errorExceptionEvent(Throwable th, String str, boolean z) {
        try {
            JSONObject generateBaseErrorEvent = generateBaseErrorEvent(th, true);
            generateBaseErrorEvent.put("error.name", str);
            generateBaseErrorEvent.put("error.has_custom_name", true);
            generateBaseErrorEvent.put("characteristics.has_exception", true);
            if (z) {
                generateBaseErrorEvent.put("dt.support.is_legacy_api_reported", true);
            }
            Utility.devLog("dtxEventGeneration", "error event: " + generateBaseErrorEvent);
            return generateBaseErrorEvent;
        } catch (JSONException unused) {
            Utility.devLog("dtxEventGeneration", "error event can't be generated");
            return null;
        }
    }

    public static JSONObject generateErrorEvent(String str, int i, boolean z) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("error.name", str);
            jSONObject.put("error.has_custom_name", true);
            jSONObject.put("characteristics.has_error", true);
            jSONObject.put("error.code", i);
            if (z) {
                jSONObject.put("dt.support.is_legacy_api_reported", true);
            }
            Utility.devLog("dtxEventGeneration", "error code event: " + jSONObject);
            return jSONObject;
        } catch (JSONException unused) {
            Utility.devLog("dtxEventGeneration", "error code event can't be generated");
            return null;
        }
    }

    private static JSONObject generateBaseErrorEvent(Throwable th, boolean z) {
        ExceptionInfo parseThrowable;
        if (z) {
            parseThrowable = parseThrowable(th, 224000, 24000);
        } else {
            parseThrowable = parseThrowable(th);
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("characteristics.has_error", true);
        if (parseThrowable.getMessage() != null) {
            jSONObject.put("exception.message", parseThrowable.getMessage());
        }
        if (parseThrowable.getClassName() != null) {
            jSONObject.put("exception.type", parseThrowable.getClassName());
        }
        if (parseThrowable.getStacktrace() != null) {
            jSONObject.put("exception.stack_trace", parseThrowable.getStacktrace());
        }
        return jSONObject;
    }

    /* loaded from: classes.dex */
    public static class ExceptionInfo {
        private String className;
        private String message;
        private String stacktrace;

        public ExceptionInfo(String str, String str2, String str3) {
            this.className = str;
            this.message = str2;
            this.stacktrace = str3;
        }

        public String getClassName() {
            return this.className;
        }

        public String getMessage() {
            return this.message;
        }

        public String getStacktrace() {
            return this.stacktrace;
        }
    }

    public static ExceptionInfo parseThrowable(Throwable th, int i, int i2) {
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        return new ExceptionInfo(th.getClass().getName(), th.getMessage() != null ? sanitizeThrowableMessage(th.getMessage(), i2) : null, th.getStackTrace().length > 0 ? sanitizeStackTrace(stringWriter.toString(), i) : null);
    }

    public static ExceptionInfo parseThrowable(Throwable th) {
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        return new ExceptionInfo(th.getClass().getName(), th.getMessage(), stringWriter.toString());
    }

    private static String sanitizeThrowableMessage(String str, int i) {
        byte[] bytes = str.getBytes();
        if (bytes.length <= i) {
            return str;
        }
        return new String(bytes, 0, i) + "...";
    }

    private static String sanitizeStackTrace(String str, int i) {
        return str.getBytes().length > i ? truncateAtLineBoundary(str, i) : str;
    }

    private static String truncateAtLineBoundary(String str, int i) {
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        for (String str2 : str.split("\n")) {
            i2 += str2.getBytes(StandardCharsets.UTF_8).length + 1;
            if (i2 > i) {
                sb.append("...");
                return sb.toString();
            }
            sb.append(str2);
            sb.append("\n");
        }
        sb.append("...");
        return sb.toString();
    }
}
