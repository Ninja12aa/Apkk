package X9;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InAppMessageRedisplayStats.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B!\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u000bB\u0019\b\u0016\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u000e¨\u0006\u0010"}, d2 = {"LX9/h;", "", "LN9/a;", "_time", "<init>", "(LN9/a;)V", "", "displayQuantity", "", "lastDisplayTime", CrashHianalyticsData.TIME, "(IJLN9/a;)V", "Lorg/json/JSONObject;", "json", "(Lorg/json/JSONObject;LN9/a;)V", "a", "com.onesignal.inAppMessages"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final N9.a f9660a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f9661b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9662c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f9663d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f9664e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f9665f;

    /* JADX INFO: compiled from: InAppMessageRedisplayStats.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"LX9/h$a;", "", "<init>", "()V", "", "DISPLAY_DELAY", "Ljava/lang/String;", "DISPLAY_LIMIT", "com.onesignal.inAppMessages"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public h(int i10, long j10, @NotNull N9.a time) {
        this(time);
        Intrinsics.checkNotNullParameter(time, "time");
        this.f9662c = i10;
        this.f9661b = j10;
    }

    public h(@NotNull N9.a _time) {
        Intrinsics.checkNotNullParameter(_time, "_time");
        this.f9660a = _time;
        this.f9661b = -1L;
        this.f9663d = 1;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public h(@NotNull JSONObject json, @NotNull N9.a time) throws JSONException {
        this(time);
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(time, "time");
        this.f9665f = true;
        Object obj = json.get("limit");
        Object obj2 = json.get("delay");
        if (obj instanceof Integer) {
            this.f9663d = ((Number) obj).intValue();
        }
        if (obj2 instanceof Long) {
            this.f9664e = ((Number) obj2).longValue();
        } else if (obj2 instanceof Integer) {
            this.f9664e = ((Number) obj2).intValue();
        }
    }

    @NotNull
    public final String toString() {
        return "OSInAppMessageDisplayStats{lastDisplayTime=" + this.f9661b + ", displayQuantity=" + this.f9662c + ", displayLimit=" + this.f9663d + ", displayDelay=" + this.f9664e + '}';
    }
}
