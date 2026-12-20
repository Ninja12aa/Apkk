package com.onesignal.logger;

import org.jetbrains.annotations.NotNull;
import p092fd.b;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: LogSeverity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0086\u0081\u0002\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000fB\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\rj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u0016"}, d2 = {"Lcom/onesignal/logger/LogSeverity;", "", "", "severityNumber", "", "severityText", "<init>", "(Ljava/lang/String;IILjava/lang/String;)V", "I", "getSeverityNumber", "()I", "Ljava/lang/String;", "getSeverityText", "()Ljava/lang/String;", "Companion", "a", "TRACE", "DEBUG", "INFO", "WARN", "ERROR", "FATAL", "kmp_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public enum LogSeverity {
    TRACE(1, "TRACE"),
    DEBUG(5, "DEBUG"),
    INFO(9, "INFO"),
    WARN(13, "WARN"),
    ERROR(17, "ERROR"),
    FATAL(21, "FATAL");

    private final int severityNumber;

    @NotNull
    private final String severityText;
    private static final /* synthetic */ p092fd.a $ENTRIES = b.a(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: com.onesignal.logger.LogSeverity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: LogSeverity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/onesignal/logger/LogSeverity$a;", "", "<init>", "()V", "kmp_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    LogSeverity(int i10, String str) {
        this.severityNumber = i10;
        this.severityText = str;
    }

    @NotNull
    public static p092fd.a<LogSeverity> getEntries() {
        return $ENTRIES;
    }

    public final int getSeverityNumber() {
        return this.severityNumber;
    }

    @NotNull
    public final String getSeverityText() {
        return this.severityText;
    }
}
