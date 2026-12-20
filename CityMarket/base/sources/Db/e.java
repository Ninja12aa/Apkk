package Db;

import com.onesignal.session.internal.influence.InfluenceType;
import io.flutter.plugins.firebase.analytics.Constants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OutcomeEvent.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\u000fB9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"LDb/e;", "", "Lcom/onesignal/session/internal/influence/InfluenceType;", "session", "Lorg/json/JSONArray;", "notificationIds", "", Constants.NAME, "", io.flutter.plugins.firebase.crashlytics.Constants.TIMESTAMP, "sessionTime", "", "weight", "<init>", "(Lcom/onesignal/session/internal/influence/InfluenceType;Lorg/json/JSONArray;Ljava/lang/String;JJF)V", "a", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class e {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public static final a f1204g = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final InfluenceType f1205a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final JSONArray f1206b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f1207c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f1208d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f1209e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f1210f;

    /* JADX INFO: compiled from: OutcomeEvent.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0006¨\u0006\f"}, d2 = {"LDb/e$a;", "", "<init>", "()V", "", "NOTIFICATION_IDS", "Ljava/lang/String;", "OUTCOME_ID", "SESSION", "SESSION_TIME", "TIMESTAMP", "WEIGHT", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:12:0x002d  */
        /* JADX WARN: Code duplicated, block: B:19:0x004d  */
        @NotNull
        public static e a(@NotNull f outcomeEventParams) {
            JSONArray jSONArray;
            A a10;
            Intrinsics.checkNotNullParameter(outcomeEventParams, "outcomeEventParams");
            InfluenceType influenceType = InfluenceType.UNATTRIBUTED;
            z zVar = outcomeEventParams.f1212b;
            if (zVar == null) {
                jSONArray = null;
            } else {
                A a11 = zVar.f1294a;
                if (a11 == null || a11.f1200a == null) {
                    a10 = zVar.f1295b;
                    if (a10 != null || a10.f1200a == null) {
                        jSONArray = null;
                    } else {
                        Intrinsics.c(a10);
                        JSONArray jSONArray2 = a10.f1200a;
                        Intrinsics.c(jSONArray2);
                        if (jSONArray2.length() > 0) {
                            influenceType = InfluenceType.INDIRECT;
                            A a12 = zVar.f1295b;
                            Intrinsics.c(a12);
                            jSONArray = a12.f1200a;
                        } else {
                            jSONArray = null;
                        }
                    }
                } else {
                    Intrinsics.c(a11);
                    JSONArray jSONArray3 = a11.f1200a;
                    Intrinsics.c(jSONArray3);
                    if (jSONArray3.length() > 0) {
                        influenceType = InfluenceType.DIRECT;
                        A a13 = zVar.f1294a;
                        Intrinsics.c(a13);
                        jSONArray = a13.f1200a;
                    } else {
                        a10 = zVar.f1295b;
                        if (a10 != null) {
                            jSONArray = null;
                        } else {
                            jSONArray = null;
                        }
                    }
                }
            }
            return new e(influenceType, jSONArray, outcomeEventParams.f1211a, outcomeEventParams.f1215e, outcomeEventParams.f1214d, outcomeEventParams.f1213c);
        }
    }

    public e(@NotNull InfluenceType session, @Nullable JSONArray jSONArray, @NotNull String name, long j10, long j11, float f10) {
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(name, "name");
        this.f1205a = session;
        this.f1206b = jSONArray;
        this.f1207c = name;
        this.f1208d = j10;
        this.f1209e = j11;
        this.f1210f = f10;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !e.class.equals(obj.getClass())) {
            return false;
        }
        e eVar = (e) obj;
        return this.f1205a == eVar.f1205a && Intrinsics.a(this.f1206b, eVar.f1206b) && Intrinsics.a(this.f1207c, eVar.f1207c) && this.f1208d == eVar.f1208d && this.f1209e == eVar.f1209e && this.f1210f == eVar.f1210f;
    }

    public final int hashCode() {
        Object[] objArr = {this.f1205a, this.f1206b, this.f1207c, Long.valueOf(this.f1208d), Long.valueOf(this.f1209e), Float.valueOf(this.f1210f)};
        int iHashCode = 1;
        for (int i10 = 0; i10 < 6; i10++) {
            Object obj = objArr[i10];
            iHashCode = (iHashCode * 31) + (obj != null ? obj.hashCode() : 0);
        }
        return iHashCode;
    }

    @NotNull
    public final String toString() {
        return "OutcomeEvent{session=" + this.f1205a + ", notificationIds=" + this.f1206b + ", name='" + this.f1207c + "', timestamp=" + this.f1208d + ", sessionTime=" + this.f1209e + ", weight=" + this.f1210f + '}';
    }
}
