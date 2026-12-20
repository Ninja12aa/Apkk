package Xa;

import Ya.d;
import Ya.f;
import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import android.app.NotificationManager;
import android.content.Context;
import android.net.Uri;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.n;
import p215n9.e;

/* JADX INFO: compiled from: NotificationChannelManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"LXa/a;", "LWa/a;", "Ln9/e;", "_applicationService", "LC9/a;", "_languageContext", "<init>", "(Ln9/e;LC9/a;)V", "a", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class a implements Wa.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final e f9818a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final C9.a f9819b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Pattern f9820c;

    /* JADX INFO: renamed from: Xa.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: NotificationChannelManager.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"LXa/a$a;", "", "<init>", "()V", "", "CHANNEL_PREFIX", "Ljava/lang/String;", "DEFAULT_CHANNEL_ID", "RESTORE_CHANNEL_ID", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class C0133a {
        private C0133a() {
        }

        public /* synthetic */ C0133a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new C0133a(null);
    }

    public a(@NotNull e _applicationService, @NotNull C9.a _languageContext) {
        Intrinsics.checkNotNullParameter(_applicationService, "_applicationService");
        Intrinsics.checkNotNullParameter(_languageContext, "_languageContext");
        this.f9818a = _applicationService;
        this.f9819b = _languageContext;
        this.f9820c = Pattern.compile("^([A-Fa-f0-9]{8})$");
    }

    @Override // Wa.a
    @NotNull
    public final String a(@NotNull d notificationJob) {
        Intrinsics.checkNotNullParameter(notificationJob, "notificationJob");
        Context contextF = this.f9818a.f();
        JSONObject jSONObject = notificationJob.f10111a;
        Intrinsics.c(jSONObject);
        Ya.e.f10116a.getClass();
        NotificationManager notificationManagerE = Ya.e.e(contextF);
        if (notificationJob.f10113c) {
            notificationManagerE.createNotificationChannel(new NotificationChannel("restored_OS_notifications", "Restored", 2));
            return "restored_OS_notifications";
        }
        if (jSONObject.has("oth_chnl")) {
            String strOptString = jSONObject.optString("oth_chnl");
            if (notificationManagerE.getNotificationChannel(strOptString) != null) {
                Intrinsics.c(strOptString);
                return strOptString;
            }
        }
        if (jSONObject.has("chnl")) {
            try {
                return c(contextF, notificationManagerE, jSONObject);
            } catch (JSONException e10) {
                S9.a.c("Could not create notification channel due to JSON payload error!", e10);
                return "fcm_fallback_notification_channel";
            }
        }
        NotificationChannel notificationChannel = new NotificationChannel("fcm_fallback_notification_channel", "Miscellaneous", 3);
        notificationChannel.enableLights(true);
        notificationChannel.enableVibration(true);
        notificationManagerE.createNotificationChannel(notificationChannel);
        return "fcm_fallback_notification_channel";
    }

    @Override // Wa.a
    public final void b(@Nullable JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() == 0) {
            return;
        }
        Ya.e eVar = Ya.e.f10116a;
        e eVar2 = this.f9818a;
        Context contextF = eVar2.f();
        eVar.getClass();
        NotificationManager notificationManagerE = Ya.e.e(contextF);
        HashSet hashSet = new HashSet();
        int length = jSONArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            try {
                Context contextF2 = eVar2.f();
                JSONObject jSONObject = jSONArray.getJSONObject(i10);
                Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(...)");
                hashSet.add(c(contextF2, notificationManagerE, jSONObject));
            } catch (JSONException e10) {
                S9.a.c("Could not create notification channel due to JSON payload error!", e10);
            }
        }
        if (hashSet.isEmpty()) {
            return;
        }
        List<NotificationChannel> arrayList = new ArrayList<>();
        try {
            List<NotificationChannel> notificationChannels = notificationManagerE.getNotificationChannels();
            Intrinsics.checkNotNullExpressionValue(notificationChannels, "getNotificationChannels(...)");
            arrayList = notificationChannels;
        } catch (NullPointerException e11) {
            S9.a.i("Error when trying to delete notification channel: " + e11.getMessage(), null);
        }
        Iterator<NotificationChannel> it = arrayList.iterator();
        while (it.hasNext()) {
            String id2 = it.next().getId();
            Intrinsics.c(id2);
            if (n.q(id2, "OS_", false) && !hashSet.contains(id2)) {
                notificationManagerE.deleteNotificationChannel(id2);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0049  */
    public final String c(Context context, NotificationManager notificationManager, JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2;
        JSONObject jSONObjectOptJSONObject;
        Object objOpt = jSONObject.opt("chnl");
        if (objOpt instanceof String) {
            jSONObject2 = new JSONObject((String) objOpt);
        } else {
            Intrinsics.d(objOpt, "null cannot be cast to non-null type org.json.JSONObject");
            jSONObject2 = (JSONObject) objOpt;
        }
        String strOptString = jSONObject2.optString("id", "fcm_fallback_notification_channel");
        String str = Intrinsics.a(strOptString, "miscellaneous") ? "fcm_fallback_notification_channel" : strOptString;
        if (jSONObject2.has("langs")) {
            JSONObject jSONObject3 = jSONObject2.getJSONObject("langs");
            String language = this.f9819b.getLanguage();
            if (jSONObject3.has(language)) {
                jSONObjectOptJSONObject = jSONObject3.optJSONObject(language);
            } else {
                jSONObjectOptJSONObject = jSONObject2;
            }
        } else {
            jSONObjectOptJSONObject = jSONObject2;
        }
        Intrinsics.c(jSONObjectOptJSONObject);
        String strOptString2 = jSONObjectOptJSONObject.optString("nm", "Miscellaneous");
        int iOptInt = jSONObject.optInt("pri", 6);
        f.f10117a.getClass();
        int i10 = 5;
        if (iOptInt < 9) {
            if (iOptInt >= 7) {
                i10 = 4;
            } else if (iOptInt >= 5) {
                i10 = 3;
            } else if (iOptInt >= 3) {
                i10 = 2;
            } else {
                i10 = iOptInt >= 1 ? 1 : 0;
            }
        }
        NotificationChannel notificationChannel = new NotificationChannel(str, strOptString2, i10);
        notificationChannel.setDescription(jSONObjectOptJSONObject.optString("dscr", null));
        if (jSONObject2.has("grp_id")) {
            String strOptString3 = jSONObject2.optString("grp_id");
            String strOptString4 = jSONObjectOptJSONObject.optString("grp_nm");
            Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
            notificationManager.createNotificationChannelGroup(new NotificationChannelGroup(strOptString3, strOptString4));
            notificationChannel.setGroup(strOptString3);
        }
        if (jSONObject.has("ledc")) {
            String strOptString5 = jSONObject.optString("ledc");
            if (!this.f9820c.matcher(strOptString5).matches()) {
                S9.a.i("OneSignal LED Color Settings: ARGB Hex value incorrect format (E.g: FF9900FF)", null);
                strOptString5 = "FFFFFFFF";
            }
            try {
                notificationChannel.setLightColor(new BigInteger(strOptString5, 16).intValue());
            } catch (Throwable th) {
                S9.a.i("Couldn't convert ARGB Hex value to BigInteger:", th);
            }
        }
        notificationChannel.enableLights(jSONObject.optInt("led", 1) == 1);
        if (jSONObject.has("vib_pt")) {
            Ya.e.f10116a.getClass();
            long[] jArrH = Ya.e.h(jSONObject);
            if (jArrH != null) {
                notificationChannel.setVibrationPattern(jArrH);
            }
        }
        notificationChannel.enableVibration(jSONObject.optInt("vib", 1) == 1);
        if (jSONObject.has("sound")) {
            String strOptString6 = jSONObject.optString("sound", null);
            Ya.e.f10116a.getClass();
            Uri uriF = Ya.e.f(context, strOptString6);
            if (uriF != null) {
                notificationChannel.setSound(uriF, null);
            } else if ("null".equals(strOptString6) || "nil".equals(strOptString6)) {
                notificationChannel.setSound(null, null);
            }
        }
        notificationChannel.setLockscreenVisibility(jSONObject.optInt("vis", 0));
        notificationChannel.setShowBadge(jSONObject.optInt("bdg", 1) == 1);
        notificationChannel.setBypassDnd(jSONObject.optInt("bdnd", 0) == 1);
        S9.a.h("Creating notification channel with channel:\n" + notificationChannel);
        try {
            notificationManager.createNotificationChannel(notificationChannel);
        } catch (IllegalArgumentException e10) {
            e10.printStackTrace();
        }
        Intrinsics.c(str);
        return str;
    }
}
