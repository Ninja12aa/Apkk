package com.onesignal.logger;

import io.opentelemetry.semconv.HttpAttributes;
import io.opentelemetry.semconv.OtelAttributes;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: LogSeverity.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u0000 \u00112\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0011B\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0012"}, d2 = {"Lcom/onesignal/logger/LogSeverity;", "", "severityNumber", "", "severityText", "", "(Ljava/lang/String;IILjava/lang/String;)V", "getSeverityNumber", "()I", "getSeverityText", "()Ljava/lang/String;", HttpAttributes.HttpRequestMethodValues.TRACE, "DEBUG", "INFO", "WARN", OtelAttributes.OtelStatusCodeValues.ERROR, "FATAL", "Companion", "kmp_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class LogSeverity {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ LogSeverity[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final int severityNumber;
    private final String severityText;
    public static final LogSeverity TRACE = new LogSeverity(HttpAttributes.HttpRequestMethodValues.TRACE, 0, 1, HttpAttributes.HttpRequestMethodValues.TRACE);
    public static final LogSeverity DEBUG = new LogSeverity("DEBUG", 1, 5, "DEBUG");
    public static final LogSeverity INFO = new LogSeverity("INFO", 2, 9, "INFO");
    public static final LogSeverity WARN = new LogSeverity("WARN", 3, 13, "WARN");
    public static final LogSeverity ERROR = new LogSeverity(OtelAttributes.OtelStatusCodeValues.ERROR, 4, 17, OtelAttributes.OtelStatusCodeValues.ERROR);
    public static final LogSeverity FATAL = new LogSeverity("FATAL", 5, 21, "FATAL");

    private static final /* synthetic */ LogSeverity[] $values() {
        return new LogSeverity[]{TRACE, DEBUG, INFO, WARN, ERROR, FATAL};
    }

    public static EnumEntries<LogSeverity> getEntries() {
        return $ENTRIES;
    }

    public static LogSeverity valueOf(String str) {
        return (LogSeverity) Enum.valueOf(LogSeverity.class, str);
    }

    public static LogSeverity[] values() {
        return (LogSeverity[]) $VALUES.clone();
    }

    private LogSeverity(String str, int i, int i2, String str2) {
        this.severityNumber = i2;
        this.severityText = str2;
    }

    public final int getSeverityNumber() {
        return this.severityNumber;
    }

    public final String getSeverityText() {
        return this.severityText;
    }

    static {
        LogSeverity[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
        INSTANCE = new Companion(null);
    }

    /* compiled from: LogSeverity.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/onesignal/logger/LogSeverity$Companion;", "", "()V", "fromLevelName", "Lcom/onesignal/logger/LogSeverity;", "level", "", "kmp_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final LogSeverity fromLevelName(String level) {
            Intrinsics.checkNotNullParameter(level, "level");
            String upperCase = level.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            switch (upperCase.hashCode()) {
                case 2251950:
                    if (upperCase.equals("INFO")) {
                        return LogSeverity.INFO;
                    }
                    break;
                case 2656902:
                    if (upperCase.equals("WARN")) {
                        return LogSeverity.WARN;
                    }
                    break;
                case 64921139:
                    if (upperCase.equals("DEBUG")) {
                        return LogSeverity.DEBUG;
                    }
                    break;
                case 66247144:
                    if (upperCase.equals(OtelAttributes.OtelStatusCodeValues.ERROR)) {
                        return LogSeverity.ERROR;
                    }
                    break;
                case 66665700:
                    if (upperCase.equals("FATAL")) {
                        return LogSeverity.FATAL;
                    }
                    break;
                case 1069090146:
                    if (upperCase.equals("VERBOSE")) {
                        return LogSeverity.TRACE;
                    }
                    break;
            }
            return LogSeverity.INFO;
        }
    }
}
