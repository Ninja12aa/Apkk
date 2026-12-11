package com.onesignal.logger.otlp;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.onesignal.logger.LogSeverity;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OtlpLogEncoder.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000b0\u0007¢\u0006\u0002\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\u0015\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0007HÆ\u0003J\t\u0010\u0019\u001a\u00020\tHÆ\u0003J\u0015\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000b0\u0007HÆ\u0003JS\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000b0\u0007HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u000b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0005HÖ\u0001R\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001d\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006!"}, d2 = {"Lcom/onesignal/logger/otlp/EncodableRecord;", "", SDKConstants.PARAM_DEBUG_MESSAGE_SEVERITY, "Lcom/onesignal/logger/LogSeverity;", "body", "", "attributes", "", "timeUnixNanos", "", "boolAttributes", "", "(Lcom/onesignal/logger/LogSeverity;Ljava/lang/String;Ljava/util/Map;JLjava/util/Map;)V", "getAttributes", "()Ljava/util/Map;", "getBody", "()Ljava/lang/String;", "getBoolAttributes", "getSeverity", "()Lcom/onesignal/logger/LogSeverity;", "getTimeUnixNanos", "()J", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "kmp_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class EncodableRecord {
    private final Map<String, String> attributes;
    private final String body;
    private final Map<String, Boolean> boolAttributes;
    private final LogSeverity severity;
    private final long timeUnixNanos;

    public static /* synthetic */ EncodableRecord copy$default(EncodableRecord encodableRecord, LogSeverity logSeverity, String str, Map map, long j, Map map2, int i, Object obj) {
        if ((i & 1) != 0) {
            logSeverity = encodableRecord.severity;
        }
        if ((i & 2) != 0) {
            str = encodableRecord.body;
        }
        if ((i & 4) != 0) {
            map = encodableRecord.attributes;
        }
        if ((i & 8) != 0) {
            j = encodableRecord.timeUnixNanos;
        }
        if ((i & 16) != 0) {
            map2 = encodableRecord.boolAttributes;
        }
        Map map3 = map2;
        Map map4 = map;
        return encodableRecord.copy(logSeverity, str, map4, j, map3);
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

    /* renamed from: component4, reason: from getter */
    public final long getTimeUnixNanos() {
        return this.timeUnixNanos;
    }

    public final Map<String, Boolean> component5() {
        return this.boolAttributes;
    }

    public final EncodableRecord copy(LogSeverity severity, String body, Map<String, String> attributes, long timeUnixNanos, Map<String, Boolean> boolAttributes) {
        Intrinsics.checkNotNullParameter(severity, "severity");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        Intrinsics.checkNotNullParameter(boolAttributes, "boolAttributes");
        return new EncodableRecord(severity, body, attributes, timeUnixNanos, boolAttributes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EncodableRecord)) {
            return false;
        }
        EncodableRecord encodableRecord = (EncodableRecord) other;
        return this.severity == encodableRecord.severity && Intrinsics.areEqual(this.body, encodableRecord.body) && Intrinsics.areEqual(this.attributes, encodableRecord.attributes) && this.timeUnixNanos == encodableRecord.timeUnixNanos && Intrinsics.areEqual(this.boolAttributes, encodableRecord.boolAttributes);
    }

    public int hashCode() {
        return (((((((this.severity.hashCode() * 31) + this.body.hashCode()) * 31) + this.attributes.hashCode()) * 31) + Long.hashCode(this.timeUnixNanos)) * 31) + this.boolAttributes.hashCode();
    }

    public String toString() {
        return "EncodableRecord(severity=" + this.severity + ", body=" + this.body + ", attributes=" + this.attributes + ", timeUnixNanos=" + this.timeUnixNanos + ", boolAttributes=" + this.boolAttributes + ')';
    }

    public EncodableRecord(LogSeverity severity, String body, Map<String, String> attributes, long j, Map<String, Boolean> boolAttributes) {
        Intrinsics.checkNotNullParameter(severity, "severity");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        Intrinsics.checkNotNullParameter(boolAttributes, "boolAttributes");
        this.severity = severity;
        this.body = body;
        this.attributes = attributes;
        this.timeUnixNanos = j;
        this.boolAttributes = boolAttributes;
    }

    public final LogSeverity getSeverity() {
        return this.severity;
    }

    public final String getBody() {
        return this.body;
    }

    public final Map<String, String> getAttributes() {
        return this.attributes;
    }

    public final long getTimeUnixNanos() {
        return this.timeUnixNanos;
    }

    public /* synthetic */ EncodableRecord(LogSeverity logSeverity, String str, Map map, long j, Map map2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(logSeverity, str, map, j, (i & 16) != 0 ? MapsKt.emptyMap() : map2);
    }

    public final Map<String, Boolean> getBoolAttributes() {
        return this.boolAttributes;
    }
}
