package com.dynatrace.agent.events;

import com.dynatrace.android.agent.util.Utility;
import java.util.Locale;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;

/* compiled from: TraceparentHeader.kt */
/* loaded from: classes.dex */
public final class TraceparentHeader {
    public static final Companion Companion = new Companion(null);
    private static final Regex pattern = new Regex("^00-([0-9a-f]{32})-([0-9a-f]{16})-(0[01])$");
    private final String parentId;
    private final String traceFlags;
    private final String traceId;
    private final String version;

    public /* synthetic */ TraceparentHeader(String str, String str2, String str3, String str4, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4);
    }

    private TraceparentHeader(String str, String str2, String str3, String str4) {
        this.version = str;
        this.traceId = str2;
        this.parentId = str3;
        this.traceFlags = str4;
    }

    public final String getTraceId() {
        return this.traceId;
    }

    public final String getParentId() {
        return this.parentId;
    }

    /* compiled from: TraceparentHeader.kt */
    /* loaded from: classes.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final TraceparentHeader parse(String traceparent) {
            Intrinsics.checkNotNullParameter(traceparent, "traceparent");
            Regex regex = TraceparentHeader.pattern;
            String lowerCase = traceparent.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            MatchResult matchEntire = regex.matchEntire(lowerCase);
            if (matchEntire == null) {
                Utility.devLog("dtxEventGeneration", "The provided traceparent header does not match the format:'00-<trace-id-32-HEXDIG>-<parent-id-16-HEXDIG>-<trace-flags-2-HEXDIG>'");
                return null;
            }
            MatchResult.Destructured destructured = matchEntire.getDestructured();
            String str = (String) destructured.getMatch().getGroupValues().get(1);
            String str2 = (String) destructured.getMatch().getGroupValues().get(2);
            String str3 = (String) destructured.getMatch().getGroupValues().get(3);
            for (int i = 0; i < str.length(); i++) {
                if (str.charAt(i) != '0') {
                    for (int i2 = 0; i2 < str2.length(); i2++) {
                        if (str2.charAt(i2) != '0') {
                            return new TraceparentHeader("00", str, str2, str3, null);
                        }
                    }
                    Utility.devLog("dtxEventGeneration", "Parent ID in traceparent header must not be all zeros");
                    return null;
                }
            }
            Utility.devLog("dtxEventGeneration", "Trace ID in traceparent header must not be all zeros");
            return null;
        }
    }
}
