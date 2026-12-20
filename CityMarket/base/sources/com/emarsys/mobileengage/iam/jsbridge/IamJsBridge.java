package com.emarsys.mobileengage.iam.jsbridge;

import android.os.Looper;
import android.webkit.JavascriptInterface;
import com.google.firebase.crashlytics.internal.common.A;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.Arrays;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;
import p051d3.g;
import p068e4.b;
import p068e4.c;
import p174kotlin.Metadata;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: renamed from: com.emarsys.mobileengage.iam.jsbridge.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: IamJsBridge.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0017\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0017J\u0010\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0017J\u0010\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0017J\u0010\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0017J\u0010\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0017J\u0010\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0017JR\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u001128\u0010\u0019\u001a4\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u0018\u0012\u0013\u0012\u00110\u001d¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u001e\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u001aH\u0012J\u001c\u0010\u001f\u001a\u00020\u000f2\b\u0010 \u001a\u0004\u0018\u00010\u00112\b\u0010!\u001a\u0004\u0018\u00010\u001dH\u0016J\u001c\u0010\"\u001a\u00020\u000f2\b\u0010 \u001a\u0004\u0018\u00010\u00112\b\u0010#\u001a\u0004\u0018\u00010\u0011H\u0016J\u0010\u0010$\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020\u001dH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006&"}, d2 = {"Lcom/emarsys/mobileengage/iam/jsbridge/IamJsBridge;", "", "concurrentHandlerHolder", "Lcom/emarsys/core/handler/ConcurrentHandlerHolder;", "jsCommandFactory", "Lcom/emarsys/mobileengage/iam/jsbridge/JSCommandFactory;", "<init>", "(Lcom/emarsys/core/handler/ConcurrentHandlerHolder;Lcom/emarsys/mobileengage/iam/jsbridge/JSCommandFactory;)V", "iamWebView", "Lcom/emarsys/mobileengage/iam/webview/IamWebView;", "getIamWebView", "()Lcom/emarsys/mobileengage/iam/webview/IamWebView;", "setIamWebView", "(Lcom/emarsys/mobileengage/iam/webview/IamWebView;)V", "close", "", "jsonString", "", "triggerAppEvent", "triggerMEEvent", "buttonClicked", "openExternalLink", "copyToClipboard", "handleJsBridgeEvent", "property", "jsBridgeEventAction", "Lkotlin/Function2;", "Lkotlin/ParameterName;", Constants.NAME, "Lorg/json/JSONObject;", "json", "sendSuccess", "id", "resultPayload", "sendError", "error", "sendResult", "payload", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class IamJsBridge {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final J2.a f17018a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final JSCommandFactory f17019b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public p163k4.a f17020c;

    public IamJsBridge(@NotNull J2.a concurrentHandlerHolder, @NotNull JSCommandFactory jsCommandFactory) {
        Intrinsics.checkNotNullParameter(concurrentHandlerHolder, "concurrentHandlerHolder");
        Intrinsics.checkNotNullParameter(jsCommandFactory, "jsCommandFactory");
        this.f17018a = concurrentHandlerHolder;
        this.f17019b = jsCommandFactory;
    }

    public final void a(String str, String str2, Function2<? super String, ? super JSONObject, ? extends JSONObject> function2) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("id");
            if (jSONObject.has(str2)) {
                String string2 = jSONObject.getString(str2);
                try {
                    Intrinsics.c(string2);
                    c(g.c(new JSONObject().put("id", string).put("success", true), function2.invoke(string2, jSONObject)));
                } catch (Exception e10) {
                    b(string, e10.getMessage());
                }
            } else {
                StringCompanionObject stringCompanionObject = StringCompanionObject.f31225a;
                String str3 = String.format("Missing %s!", Arrays.copyOf(new Object[]{str2}, 1));
                Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                b(string, str3);
            }
        } catch (JSONException unused) {
        }
    }

    public final void b(@Nullable String str, @Nullable String str2) {
        try {
            JSONObject jSONObjectPut = new JSONObject().put("id", str).put("success", false).put("error", str2);
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
            c(jSONObjectPut);
        } catch (JSONException unused) {
        }
    }

    @JavascriptInterface
    public void buttonClicked(@NotNull String jsonString) {
        Intrinsics.checkNotNullParameter(jsonString, "jsonString");
        a(jsonString, "buttonId", new c(this, 0));
    }

    public final void c(@NotNull JSONObject payload) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        if (!payload.has("id")) {
            throw new IllegalArgumentException("Payload must have an id!");
        }
        if (!Intrinsics.a(Looper.myLooper(), Looper.getMainLooper())) {
            this.f17018a.b(new A(3, this, payload));
        } else {
            p163k4.a aVar = this.f17020c;
            if (aVar != null) {
                aVar.b(payload);
            }
        }
    }

    @JavascriptInterface
    public void close(@NotNull String jsonString) {
        Intrinsics.checkNotNullParameter(jsonString, "jsonString");
        this.f17019b.a(JSCommandFactory.CommandType.ON_CLOSE).invoke(null, new JSONObject());
    }

    @JavascriptInterface
    public void copyToClipboard(@NotNull String jsonString) {
        Intrinsics.checkNotNullParameter(jsonString, "jsonString");
        a(jsonString, "text", new p068e4.a(this, 0));
    }

    @JavascriptInterface
    public void openExternalLink(@NotNull String jsonString) {
        Intrinsics.checkNotNullParameter(jsonString, "jsonString");
        a(jsonString, "url", new b(this, 0));
    }

    @JavascriptInterface
    public void triggerAppEvent(@NotNull String jsonString) {
        Intrinsics.checkNotNullParameter(jsonString, "jsonString");
        a(jsonString, Constants.NAME, new b(this, 1));
    }

    @JavascriptInterface
    public void triggerMEEvent(@NotNull String jsonString) {
        Intrinsics.checkNotNullParameter(jsonString, "jsonString");
        a(jsonString, Constants.NAME, new p068e4.a(this, 1));
    }
}
