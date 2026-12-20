package X9;

import com.onesignal.inAppMessages.InAppMessageActionUrlType;
import com.onesignal.inAppMessages.internal.prompt.impl.InAppMessagePrompt;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InAppMessageClickResult.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"LX9/c;", "", "Lorg/json/JSONObject;", "json", "Lja/a;", "promptFactory", "<init>", "(Lorg/json/JSONObject;Lja/a;)V", "a", "com.onesignal.inAppMessages"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final String f9639a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f9640b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final InAppMessageActionUrlType f9641c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final String f9642d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final ArrayList f9643e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final ArrayList f9644f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public final i f9645g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f9646h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f9647i;

    /* JADX INFO: compiled from: InAppMessageClickResult.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0006R\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u0006R\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u0006R\u0014\u0010\u000e\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u0006R\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0006R\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0006R\u0014\u0010\u0011\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0006R\u0014\u0010\u0012\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0006¨\u0006\u0013"}, d2 = {"LX9/c$a;", "", "<init>", "()V", "", "CLICK_NAME", "Ljava/lang/String;", "CLICK_URL", "CLOSE", "CLOSES_MESSAGE", "FIRST_CLICK", "ID", "NAME", "OUTCOMES", "PAGE_ID", "PROMPTS", "TAGS", "URL", "URL_TARGET", "com.onesignal.inAppMessages"}, k = 1, mv = {1, 9, 0}, xi = 48)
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

    public c(@NotNull JSONObject json, @NotNull p153ja.a promptFactory) throws JSONException {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(promptFactory, "promptFactory");
        this.f9643e = new ArrayList();
        this.f9644f = new ArrayList();
        InAppMessageActionUrlType inAppMessageActionUrlType = null;
        this.f9639a = json.optString("id", null);
        this.f9640b = json.optString(Constants.NAME, null);
        this.f9642d = json.optString("url", null);
        json.optString("pageId", null);
        InAppMessageActionUrlType.Companion companion = InAppMessageActionUrlType.INSTANCE;
        String strOptString = json.optString("url_target", null);
        companion.getClass();
        for (InAppMessageActionUrlType inAppMessageActionUrlType2 : InAppMessageActionUrlType.values()) {
            if (p174kotlin.text.n.j(inAppMessageActionUrlType2.text, strOptString, true)) {
                inAppMessageActionUrlType = inAppMessageActionUrlType2;
                break;
            }
        }
        this.f9641c = inAppMessageActionUrlType;
        if (inAppMessageActionUrlType == null) {
            this.f9641c = InAppMessageActionUrlType.IN_APP_WEBVIEW;
        }
        this.f9647i = json.optBoolean("close", true);
        if (json.has("outcomes")) {
            JSONArray jSONArray = json.getJSONArray("outcomes");
            int length = jSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                Object obj = jSONArray.get(i10);
                Intrinsics.d(obj, "null cannot be cast to non-null type org.json.JSONObject");
                this.f9643e.add(new f((JSONObject) obj));
            }
        }
        if (json.has("tags")) {
            JSONObject jSONObject = json.getJSONObject("tags");
            Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(...)");
            this.f9645g = new i(jSONObject);
        }
        if (json.has("prompts")) {
            JSONArray jSONArray2 = json.getJSONArray("prompts");
            int length2 = jSONArray2.length();
            for (int i11 = 0; i11 < length2; i11++) {
                String string = jSONArray2.getString(i11);
                Intrinsics.c(string);
                InAppMessagePrompt inAppMessagePromptA = promptFactory.a(string);
                if (inAppMessagePromptA != null) {
                    this.f9644f.add(inAppMessagePromptA);
                }
            }
        }
    }
}
