package X9;

import com.onesignal.inAppMessages.internal.display.impl.WebViewManager;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InAppMessageContent.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0010\u0018\u00002\u00020\u0001:\u0001\u0006B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"LX9/d;", "", "Lorg/json/JSONObject;", "jsonObject", "<init>", "(Lorg/json/JSONObject;)V", "a", "com.onesignal.inAppMessages"}, k = 1, mv = {1, 9, 0}, xi = 48)
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public String f9648a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f9649b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f9650c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f9651d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public WebViewManager.Position f9652e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public final Double f9653f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f9654g;

    /* JADX INFO: compiled from: InAppMessageContent.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0006¨\u0006\u000b"}, d2 = {"LX9/d$a;", "", "<init>", "()V", "", "DISPLAY_DURATION", "Ljava/lang/String;", "HTML", "REMOVE_HEIGHT_MARGIN", "REMOVE_WIDTH_MARGIN", "STYLES", "com.onesignal.inAppMessages"}, k = 1, mv = {1, 9, 0}, xi = 48)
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

    public d(@NotNull JSONObject jsonObject) {
        Boolean boolD;
        Boolean boolD2;
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        this.f9649b = true;
        this.f9650c = true;
        this.f9648a = p041c9.h.i("html", jsonObject);
        this.f9653f = p041c9.h.e("display_duration", jsonObject);
        JSONObject jSONObjectG = p041c9.h.g("styles", jsonObject);
        boolean zBooleanValue = false;
        boolean zBooleanValue2 = (jSONObjectG == null || (boolD2 = p041c9.h.d("remove_height_margin", jSONObjectG)) == null) ? false : boolD2.booleanValue();
        this.f9649b = !zBooleanValue2;
        if (jSONObjectG != null && (boolD = p041c9.h.d("remove_width_margin", jSONObjectG)) != null) {
            zBooleanValue = boolD.booleanValue();
        }
        this.f9650c = !zBooleanValue;
        this.f9651d = zBooleanValue2;
    }
}
