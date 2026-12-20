package p194m4;

import Y3.c;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.medallia.digital.mobilesdk.S0;
import io.flutter.plugins.firebase.analytics.Constants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p210n4.g;

/* JADX INFO: compiled from: ActionCommandFactory.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0002\u0010\u0012J\u001a\u0010\u0013\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0012J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0012J#\u0010\u001a\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0012¢\u0006\u0002\u0010\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0092\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/emarsys/mobileengage/notification/ActionCommandFactory;", "", "context", "Landroid/content/Context;", "eventServiceInternal", "Lcom/emarsys/mobileengage/event/EventServiceInternal;", "cacheableEventHandler", "Lcom/emarsys/mobileengage/event/CacheableEventHandler;", "concurrentHandlerHolder", "Lcom/emarsys/core/handler/ConcurrentHandlerHolder;", "<init>", "(Landroid/content/Context;Lcom/emarsys/mobileengage/event/EventServiceInternal;Lcom/emarsys/mobileengage/event/CacheableEventHandler;Lcom/emarsys/core/handler/ConcurrentHandlerHolder;)V", "createActionCommand", "Ljava/lang/Runnable;", "action", "Lorg/json/JSONObject;", "triggerTimestamp", "", "(Lorg/json/JSONObject;Ljava/lang/Long;)Ljava/lang/Runnable;", "findActionWithId", "actions", "Lorg/json/JSONArray;", "actionId", "", "createAppEventCommand", "createOpenExternalUrlCommand", "createCustomEventCommand", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Context f33371a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final c f33372b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Y3.a f33373c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final J2.a f33374d;

    public a(@NotNull Context context, @NotNull c eventServiceInternal, @NotNull Y3.a cacheableEventHandler, @NotNull J2.a concurrentHandlerHolder) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eventServiceInternal, "eventServiceInternal");
        Intrinsics.checkNotNullParameter(cacheableEventHandler, "cacheableEventHandler");
        Intrinsics.checkNotNullParameter(concurrentHandlerHolder, "concurrentHandlerHolder");
        this.f33371a = context;
        this.f33372b = eventServiceInternal;
        this.f33373c = cacheableEventHandler;
        this.f33374d = concurrentHandlerHolder;
    }

    @Nullable
    public final Runnable a(@NotNull JSONObject action, @Nullable Long l9) {
        Runnable gVar;
        Intrinsics.checkNotNullParameter(action, "action");
        Runnable runnable = null;
        try {
            String string = action.getString(S0.f24292a);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            if ("MEAppEvent".equals(string)) {
                String string2 = action.getString(Constants.NAME);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                gVar = new p210n4.a(this.f33371a, this.f33373c, this.f33374d, string2, action.optJSONObject("payload"));
            } else {
                gVar = null;
            }
            try {
                if ("OpenExternalUrl".equals(string)) {
                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(action.getString("url")));
                    intent.addFlags(268435456);
                    gVar = new g(intent, this.f33371a);
                }
                if (!"MECustomEvent".equals(string)) {
                    return gVar;
                }
                String string3 = action.getString(Constants.NAME);
                JSONObject jSONObjectOptJSONObject = action.optJSONObject("payload");
                return new p210n4.c(this.f33372b, string3, jSONObjectOptJSONObject != null ? p051d3.g.d(jSONObjectOptJSONObject) : null, l9);
            } catch (JSONException unused) {
                runnable = gVar;
                return runnable;
            }
        } catch (JSONException unused2) {
        }
    }
}
