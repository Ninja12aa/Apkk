package com.onesignal.logger;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LogRecord.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0007\u0012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t0\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\fJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\u0015\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0007HÆ\u0003J\u0015\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t0\u0007HÆ\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u0015JZ\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00072\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t0\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0002\u0010\u001dJ\u0013\u0010\u001e\u001a\u00020\t2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0005HÖ\u0001R\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015¨\u0006#"}, d2 = {"Lcom/onesignal/logger/LogRecord;", "", SDKConstants.PARAM_DEBUG_MESSAGE_SEVERITY, "Lcom/onesignal/logger/LogSeverity;", "body", "", "attributes", "", "boolAttributes", "", "timestampNanos", "", "(Lcom/onesignal/logger/LogSeverity;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/lang/Long;)V", "getAttributes", "()Ljava/util/Map;", "getBody", "()Ljava/lang/String;", "getBoolAttributes", "getSeverity", "()Lcom/onesignal/logger/LogSeverity;", "getTimestampNanos", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "component3", "component4", "component5", "copy", "(Lcom/onesignal/logger/LogSeverity;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/lang/Long;)Lcom/onesignal/logger/LogRecord;", "equals", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "kmp_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class LogRecord {
    private final Map<String, String> attributes;
    private final String body;
    private final Map<String, Boolean> boolAttributes;
    private final LogSeverity severity;
    private final Long timestampNanos;

    public static /* synthetic */ LogRecord copy$default(LogRecord logRecord, LogSeverity logSeverity, String str, Map map, Map map2, Long l, int i, Object obj) {
        if ((i & 1) != 0) {
            logSeverity = logRecord.severity;
        }
        if ((i & 2) != 0) {
            str = logRecord.body;
        }
        if ((i & 4) != 0) {
            map = logRecord.attributes;
        }
        if ((i & 8) != 0) {
            map2 = logRecord.boolAttributes;
        }
        if ((i & 16) != 0) {
            l = logRecord.timestampNanos;
        }
        Long l2 = l;
        Map map3 = map;
        return logRecord.copy(logSeverity, str, map3, map2, l2);
    }

    /* renamed from: component1, reason: from getter */
    public final LogSeverity getSeverity() {
        return this.severity;
    }

    /* renamed from: component2, reason: from getter */
    public final String getBody() {
        return this.body;
    }

    public final Map<String, String> component3() {
        return this.attributes;
    }

    public final Map<String, Boolean> component4() {
        return this.boolAttributes;
    }

    /* renamed from: component5, reason: from getter */
    public final Long getTimestampNanos() {
        return this.timestampNanos;
    }

    public final LogRecord copy(LogSeverity severity, String body, Map<String, String> attributes, Map<String, Boolean> boolAttributes, Long timestampNanos) {
        Intrinsics.checkNotNullParameter(severity, "severity");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        Intrinsics.checkNotNullParameter(boolAttributes, "boolAttributes");
        return new LogRecord(severity, body, attributes, boolAttributes, timestampNanos);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LogRecord)) {
            return false;
        }
        LogRecord logRecord = (LogRecord) other;
        return this.severity == logRecord.severity && Intrinsics.areEqual(this.body, logRecord.body) && Intrinsics.areEqual(this.attributes, logRecord.attributes) && Intrinsics.areEqual(this.boolAttributes, logRecord.boolAttributes) && Intrinsics.areEqual(this.timestampNanos, logRecord.timestampNanos);
    }

    public int hashCode() {
        int hashCode = ((((((this.severity.hashCode() * 31) + this.body.hashCode()) * 31) + this.attributes.hashCode()) * 31) + this.boolAttributes.hashCode()) * 31;
        Long l = this.timestampNanos;
        return hashCode + (l == null ? 0 : l.hashCode());
    }

    public String toString() {
        return "LogRecord(severity=" + this.severity + ", body=" + this.body + ", attributes=" + this.attributes + ", boolAttributes=" + this.boolAttributes + ", timestampNanos=" + this.timestampNanos + ')';
    }

    public LogRecord(LogSeverity severity, String body, Map<String, String> attributes, Map<String, Boolean> boolAttributes, Long l) {
        Intrinsics.checkNotNullParameter(severity, "severity");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        Intrinsics.checkNotNullParameter(boolAttributes, "boolAttributes");
        this.severity = severity;
        this.body = body;
        this.attributes = attributes;
        this.boolAttributes = boolAttributes;
        this.timestampNanos = l;
    }

    public final LogSeverity getSeverity() {
        return this.severity;
    }

    public final String getBody() {
        return this.body;
    }

    public /* synthetic */ LogRecord(LogSeverity logSeverity, String str, Map map, Map map2, Long l, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(logSeverity, str, (i & 4) != 0 ? MapsKt.emptyMap() : map, (i & 8) != 0 ? MapsKt.emptyMap() : map2, (i & 16) != 0 ? null : l);
    }

    public final Map<String, String> getAttributes() {
        return this.attributes;
    }

    public final Map<String, Boolean> getBoolAttributes() {
        return this.boolAttributes;
    }

    public final Long getTimestampNanos() {
        return this.timestampNanos;
    }
}
