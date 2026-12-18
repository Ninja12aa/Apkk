package com.rrapp.spamshield;

import android.app.role.RoleManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import androidx.activity.result.ActivityResult;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationCompat;
import com.facebook.internal.ServerProtocol;
import com.getcapacitor.Bridge$$ExternalSyntheticApiModelOutline0;
import com.getcapacitor.JSArray;
import com.getcapacitor.JSObject;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.ActivityCallback;
import com.getcapacitor.annotation.CapacitorPlugin;
import com.google.firebase.messaging.Constants;
import com.rrapp.spamshield.SpamShieldStorage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* compiled from: CapacitorSpamShieldPlugin.kt */
@CapacitorPlugin(name = "SpamShield")
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0018\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\rH\u0003J\u0010\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0002¨\u0006\u0018"}, d2 = {"Lcom/rrapp/spamshield/CapacitorSpamShieldPlugin;", "Lcom/getcapacitor/Plugin;", "<init>", "()V", "refreshBlocklist", "", NotificationCompat.CATEGORY_CALL, "Lcom/getcapacitor/PluginCall;", "getStatus", "openSettings", "requestRole", "handleRoleRequestResult", "result", "Landroidx/activity/result/ActivityResult;", "getBlocklistCount", "flushBlockedEvents", "clearBlocklist", "setAuth", "getDiagnostics", "getPluginVersion", "currentStatusString", "", "ctx", "Landroid/content/Context;", "rrapp-capacitor-spam-shield_release"}, k = 1, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes3.dex */
public final class CapacitorSpamShieldPlugin extends Plugin {
    @PluginMethod
    public final void refreshBlocklist(PluginCall call) {
        Intrinsics.checkNotNullParameter(call, "call");
        JSArray array = call.getArray("numbers", new JSArray());
        JSObject object = call.getObject("meta", new JSObject());
        ArrayList arrayList = new ArrayList();
        Intrinsics.checkNotNull(array);
        int length = array.length();
        for (int i = 0; i < length; i++) {
            String optString = array.optString(i, null);
            if (optString != null) {
                arrayList.add(optString);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<String> keys = object != null ? object.keys() : null;
        while (keys != null && keys.hasNext()) {
            String next = keys.next();
            JSONObject optJSONObject = object.optJSONObject(next);
            if (optJSONObject != null) {
                String optString2 = optJSONObject.optString("verdict", "block");
                Intrinsics.checkNotNullExpressionValue(optString2, "optString(...)");
                linkedHashMap.put(next, new SpamShieldStorage.ReputationMeta(optString2, optJSONObject.isNull(Constants.ScionAnalytics.PARAM_LABEL) ? null : optJSONObject.optString(Constants.ScionAnalytics.PARAM_LABEL, ""), optJSONObject.optInt("risk_score", 0)));
            }
        }
        Context context = getContext();
        if (context == null) {
            call.reject("no_context");
            return;
        }
        SpamShieldStorage spamShieldStorage = SpamShieldStorage.INSTANCE.get(context);
        spamShieldStorage.setBlocklist(arrayList, linkedHashMap);
        JSObject jSObject = new JSObject();
        jSObject.put("count", spamShieldStorage.size());
        jSObject.put("status", currentStatusString(context));
        call.resolve(jSObject);
    }

    @PluginMethod
    public final void getStatus(PluginCall call) {
        Intrinsics.checkNotNullParameter(call, "call");
        Context context = getContext();
        if (context == null) {
            call.reject("no_context");
            return;
        }
        String currentStatusString = currentStatusString(context);
        JSObject jSObject = new JSObject();
        jSObject.put("status", currentStatusString);
        jSObject.put("canReload", Intrinsics.areEqual(currentStatusString, "enabled"));
        call.resolve(jSObject);
    }

    @PluginMethod
    public final void openSettings(PluginCall call) {
        Intrinsics.checkNotNullParameter(call, "call");
        Context context = getContext();
        if (context == null) {
            call.reject("no_context");
            return;
        }
        try {
            Intent intent = new Intent("android.settings.MANAGE_DEFAULT_APPS_SETTINGS");
            if (Build.VERSION.SDK_INT >= 29) {
                intent.putExtra("android.intent.extra.ROLE_NAME", "android.app.role.CALL_SCREENING");
            }
            intent.addFlags(268435456);
            context.startActivity(intent);
            call.resolve();
        } catch (Exception unused) {
            Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent2.setData(Uri.parse("package:" + context.getPackageName()));
            intent2.addFlags(268435456);
            try {
                context.startActivity(intent2);
                call.resolve();
            } catch (Exception unused2) {
                call.reject("settings_open_unsupported");
            }
        }
    }

    @PluginMethod
    public final void requestRole(PluginCall call) {
        boolean isRoleAvailable;
        boolean isRoleHeld;
        Intent createRequestRoleIntent;
        Intrinsics.checkNotNullParameter(call, "call");
        if (Build.VERSION.SDK_INT < 29) {
            call.reject("unsupported_android_version");
            return;
        }
        AppCompatActivity activity = getActivity();
        if (activity == null) {
            call.reject("no_activity");
            return;
        }
        Object systemService = activity.getSystemService("role");
        RoleManager m468m = Bridge$$ExternalSyntheticApiModelOutline0.m481m(systemService) ? Bridge$$ExternalSyntheticApiModelOutline0.m468m(systemService) : null;
        if (m468m == null) {
            call.reject("role_service_unavailable");
            return;
        }
        isRoleAvailable = m468m.isRoleAvailable("android.app.role.CALL_SCREENING");
        if (!isRoleAvailable) {
            call.reject("role_not_available");
            return;
        }
        isRoleHeld = m468m.isRoleHeld("android.app.role.CALL_SCREENING");
        if (isRoleHeld) {
            JSObject jSObject = new JSObject();
            jSObject.put("granted", true);
            call.resolve(jSObject);
        } else {
            createRequestRoleIntent = m468m.createRequestRoleIntent("android.app.role.CALL_SCREENING");
            Intrinsics.checkNotNullExpressionValue(createRequestRoleIntent, "createRequestRoleIntent(...)");
            startActivityForResult(call, createRequestRoleIntent, "handleRoleRequestResult");
        }
    }

    @ActivityCallback
    private final void handleRoleRequestResult(PluginCall call, ActivityResult result) {
        boolean z = result.getResultCode() == -1;
        JSObject jSObject = new JSObject();
        jSObject.put("granted", z);
        call.resolve(jSObject);
    }

    @PluginMethod
    public final void getBlocklistCount(PluginCall call) {
        Intrinsics.checkNotNullParameter(call, "call");
        Context context = getContext();
        if (context == null) {
            call.reject("no_context");
            return;
        }
        JSObject jSObject = new JSObject();
        jSObject.put("count", SpamShieldStorage.INSTANCE.get(context).size());
        call.resolve(jSObject);
    }

    @PluginMethod
    public final void flushBlockedEvents(PluginCall call) {
        Intrinsics.checkNotNullParameter(call, "call");
        Context context = getContext();
        if (context == null) {
            call.reject("no_context");
            return;
        }
        List<JSONObject> drainPendingEvents = SpamShieldStorage.INSTANCE.get(context).drainPendingEvents();
        JSArray jSArray = new JSArray();
        Iterator<JSONObject> it = drainPendingEvents.iterator();
        while (it.hasNext()) {
            jSArray.put(new JSObject(it.next().toString()));
        }
        JSObject jSObject = new JSObject();
        jSObject.put("events", (Object) jSArray);
        jSObject.put("count", drainPendingEvents.size());
        call.resolve(jSObject);
    }

    @PluginMethod
    public final void clearBlocklist(PluginCall call) {
        Intrinsics.checkNotNullParameter(call, "call");
        Context context = getContext();
        if (context == null) {
            call.reject("no_context");
            return;
        }
        SpamShieldStorage spamShieldStorage = SpamShieldStorage.INSTANCE.get(context);
        spamShieldStorage.clearBlocklist();
        JSObject jSObject = new JSObject();
        jSObject.put("count", spamShieldStorage.size());
        call.resolve(jSObject);
    }

    @PluginMethod
    public final void setAuth(PluginCall call) {
        Intrinsics.checkNotNullParameter(call, "call");
        String string = call.getString("token", "");
        if (string == null) {
            string = "";
        }
        String string2 = call.getString("baseUrl", "");
        String str = string2 != null ? string2 : "";
        Context context = getContext();
        if (context == null) {
            call.reject("no_context");
            return;
        }
        SpamShieldStorage spamShieldStorage = SpamShieldStorage.INSTANCE.get(context);
        if (string.length() == 0 || str.length() == 0) {
            spamShieldStorage.clearAuth();
        } else {
            spamShieldStorage.setAuth(string, str);
        }
        call.resolve();
    }

    @PluginMethod
    public final void getDiagnostics(PluginCall call) {
        Intrinsics.checkNotNullParameter(call, "call");
        Context context = getContext();
        if (context == null) {
            call.reject("no_context");
            return;
        }
        SpamShieldStorage spamShieldStorage = SpamShieldStorage.INSTANCE.get(context);
        JSObject jSObject = new JSObject();
        jSObject.put("blocklistCount", spamShieldStorage.size());
        jSObject.put("pendingEventCount", spamShieldStorage.pendingEventCount());
        jSObject.put("status", currentStatusString(context));
        jSObject.put("sdkInt", Build.VERSION.SDK_INT);
        jSObject.put("roleSupported", Build.VERSION.SDK_INT >= 29);
        call.resolve(jSObject);
    }

    @PluginMethod
    public final void getPluginVersion(PluginCall call) {
        Intrinsics.checkNotNullParameter(call, "call");
        JSObject jSObject = new JSObject();
        jSObject.put(ServerProtocol.FALLBACK_DIALOG_PARAM_VERSION, "0.1.0-android");
        call.resolve(jSObject);
    }

    private final String currentStatusString(Context ctx) {
        boolean isRoleAvailable;
        boolean isRoleHeld;
        if (Build.VERSION.SDK_INT < 29) {
            return "unknown";
        }
        Object systemService = ctx.getSystemService("role");
        RoleManager m468m = Bridge$$ExternalSyntheticApiModelOutline0.m481m(systemService) ? Bridge$$ExternalSyntheticApiModelOutline0.m468m(systemService) : null;
        if (m468m == null) {
            return "unknown";
        }
        isRoleAvailable = m468m.isRoleAvailable("android.app.role.CALL_SCREENING");
        if (!isRoleAvailable) {
            return "unknown";
        }
        isRoleHeld = m468m.isRoleHeld("android.app.role.CALL_SCREENING");
        return isRoleHeld ? "enabled" : "disabled";
    }
}
