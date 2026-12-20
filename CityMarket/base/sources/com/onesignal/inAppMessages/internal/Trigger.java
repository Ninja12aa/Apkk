package com.onesignal.inAppMessages.internal;

import com.huawei.hms.android.SystemUtils;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;
import p092fd.a;
import p092fd.b;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.n;

/* JADX INFO: compiled from: Trigger.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0002\u0006\u0007B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\b"}, d2 = {"Lcom/onesignal/inAppMessages/internal/Trigger;", "", "Lorg/json/JSONObject;", "json", "<init>", "(Lorg/json/JSONObject;)V", "OSTriggerKind", "OSTriggerOperator", "com.onesignal.inAppMessages"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class Trigger {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f25814a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final OSTriggerKind f25815b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final String f25816c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final OSTriggerOperator f25817d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final Object f25818e;

    /* JADX INFO: compiled from: Trigger.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/onesignal/inAppMessages/internal/Trigger$OSTriggerKind;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "toString", "()Ljava/lang/String;", "Ljava/lang/String;", "Companion", "a", "TIME_SINCE_LAST_IN_APP", "SESSION_TIME", "CUSTOM", GrsBaseInfo.CountryCodeSource.UNKNOWN, "com.onesignal.inAppMessages"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public enum OSTriggerKind {
        TIME_SINCE_LAST_IN_APP("min_time_since"),
        SESSION_TIME("session_time"),
        CUSTOM("custom"),
        UNKNOWN(SystemUtils.UNKNOWN);


        @NotNull
        private final String value;
        private static final /* synthetic */ a $ENTRIES = b.a(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: com.onesignal.inAppMessages.internal.Trigger$OSTriggerKind$a, reason: from kotlin metadata */
        /* JADX INFO: compiled from: Trigger.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/onesignal/inAppMessages/internal/Trigger$OSTriggerKind$a;", "", "<init>", "()V", "com.onesignal.inAppMessages"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        OSTriggerKind(String str) {
            this.value = str;
        }

        @NotNull
        public static a<OSTriggerKind> getEntries() {
            return $ENTRIES;
        }

        @Override // java.lang.Enum
        @NotNull
        public String toString() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: Trigger.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\rB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000bj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016¨\u0006\u0017"}, d2 = {"Lcom/onesignal/inAppMessages/internal/Trigger$OSTriggerOperator;", "", "", "text", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "checksEquality", "()Z", "Ljava/lang/String;", "Companion", "a", "GREATER_THAN", "LESS_THAN", "EQUAL_TO", "NOT_EQUAL_TO", "LESS_THAN_OR_EQUAL_TO", "GREATER_THAN_OR_EQUAL_TO", "EXISTS", "NOT_EXISTS", "CONTAINS", "com.onesignal.inAppMessages"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public enum OSTriggerOperator {
        GREATER_THAN("greater"),
        LESS_THAN("less"),
        EQUAL_TO("equal"),
        NOT_EQUAL_TO("not_equal"),
        LESS_THAN_OR_EQUAL_TO("less_or_equal"),
        GREATER_THAN_OR_EQUAL_TO("greater_or_equal"),
        EXISTS("exists"),
        NOT_EXISTS("not_exists"),
        CONTAINS("in");


        @NotNull
        private final String text;
        private static final /* synthetic */ a $ENTRIES = b.a(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: com.onesignal.inAppMessages.internal.Trigger$OSTriggerOperator$a, reason: from kotlin metadata */
        /* JADX INFO: compiled from: Trigger.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/onesignal/inAppMessages/internal/Trigger$OSTriggerOperator$a;", "", "<init>", "()V", "com.onesignal.inAppMessages"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        OSTriggerOperator(String str) {
            this.text = str;
        }

        @NotNull
        public static a<OSTriggerOperator> getEntries() {
            return $ENTRIES;
        }

        public final boolean checksEquality() {
            return this == EQUAL_TO || this == NOT_EQUAL_TO;
        }

        @Override // java.lang.Enum
        @NotNull
        public String toString() {
            return this.text;
        }
    }

    public Trigger(@NotNull JSONObject json) throws JSONException {
        OSTriggerKind oSTriggerKind;
        Intrinsics.checkNotNullParameter(json, "json");
        String string = json.getString("id");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.f25814a = string;
        OSTriggerKind.Companion companion = OSTriggerKind.INSTANCE;
        String string2 = json.getString("kind");
        companion.getClass();
        OSTriggerKind[] oSTriggerKindArrValues = OSTriggerKind.values();
        int length = oSTriggerKindArrValues.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                oSTriggerKind = OSTriggerKind.UNKNOWN;
                break;
            }
            oSTriggerKind = oSTriggerKindArrValues[i10];
            if (n.j(oSTriggerKind.value, string2, true)) {
                break;
            } else {
                i10++;
            }
        }
        this.f25815b = oSTriggerKind;
        this.f25816c = json.optString("property", null);
        OSTriggerOperator.Companion companion2 = OSTriggerOperator.INSTANCE;
        String string3 = json.getString("operator");
        companion2.getClass();
        for (OSTriggerOperator oSTriggerOperator : OSTriggerOperator.values()) {
            if (n.j(oSTriggerOperator.text, string3, true)) {
                this.f25817d = oSTriggerOperator;
                this.f25818e = json.opt("value");
            }
        }
        oSTriggerOperator = OSTriggerOperator.EQUAL_TO;
        this.f25817d = oSTriggerOperator;
        this.f25818e = json.opt("value");
    }

    @NotNull
    public final String toString() {
        return "Trigger{triggerId='" + this.f25814a + "', kind=" + this.f25815b + ", property='" + this.f25816c + "', operatorType=" + this.f25817d + ", value=" + this.f25818e + '}';
    }
}
