package Ob;

import com.medallia.digital.mobilesdk.S0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;
import p041c9.h;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CustomEventMetadata.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0001\u000bBC\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"LOb/d;", "", "", "deviceType", "sdk", "appVersion", S0.f24292a, "deviceModel", "deviceOS", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "a", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final String f5551a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f5552b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final String f5553c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final String f5554d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final String f5555e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public final String f5556f;

    /* JADX INFO: compiled from: CustomEventMetadata.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0006¨\u0006\f"}, d2 = {"LOb/d$a;", "", "<init>", "()V", "", "APP_VERSION", "Ljava/lang/String;", "DEVICE_MODEL", "DEVICE_OS", "DEVICE_TYPE", "SDK", "TYPE", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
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

    public d(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6) {
        this.f5551a = str;
        this.f5552b = str2;
        this.f5553c = str3;
        this.f5554d = str4;
        this.f5555e = str5;
        this.f5556f = str6;
    }

    @NotNull
    public final JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        h.c(this.f5552b, "sdk", jSONObject);
        h.c(this.f5553c, "app_version", jSONObject);
        h.c(this.f5554d, S0.f24292a, jSONObject);
        h.c(this.f5551a, "device_type", jSONObject);
        h.c(this.f5555e, "device_model", jSONObject);
        h.c(this.f5556f, "device_os", jSONObject);
        return jSONObject;
    }

    @NotNull
    public final String toString() {
        String string = a().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
