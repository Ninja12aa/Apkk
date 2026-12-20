package p043cb;

import Ya.d;
import Ya.f;
import android.R;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import com.onesignal.common.AndroidUtils;
import com.onesignal.notifications.receivers.NotificationDismissReceiver;
import java.lang.reflect.Field;
import java.math.BigInteger;
import java.net.URL;
import java.util.Arrays;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.n;
import p215n9.e;
import p238p0.p;
import p238p0.t;
import p238p0.u;
import p238p0.w;

/* JADX INFO: compiled from: NotificationDisplayBuilder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcb/b;", "Lbb/a;", "Ln9/e;", "_applicationService", "LWa/a;", "_notificationChannelManager", "<init>", "(Ln9/e;LWa/a;)V", "a", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class b implements p027bb.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final e f16654a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Wa.a f16655b;

    /* JADX INFO: compiled from: NotificationDisplayBuilder.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcb/b$a;", "", "<init>", "()V", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public w f16656a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f16657b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public String f16658c;
    }

    public b(@NotNull e _applicationService, @NotNull Wa.a _notificationChannelManager) {
        Intrinsics.checkNotNullParameter(_applicationService, "_applicationService");
        Intrinsics.checkNotNullParameter(_notificationChannelManager, "_notificationChannelManager");
        this.f16654a = _applicationService;
        this.f16655b = _notificationChannelManager;
    }

    @Override // p027bb.a
    @Nullable
    public final Bitmap a() {
        return o(l("ic_onesignal_large_icon_default"));
    }

    @Override // p027bb.a
    public final void b(@Nullable w wVar) {
        Intrinsics.c(wVar);
        wVar.d(8, true);
        wVar.c(0);
        wVar.g(null);
        wVar.f34311N.vibrate = null;
        wVar.i(null);
    }

    @Override // p027bb.a
    public final void c(int i10, @NotNull p043cb.a intentGenerator, @Nullable String str, @NotNull JSONObject fcmJson, @Nullable w wVar) {
        int iN;
        Intrinsics.checkNotNullParameter(fcmJson, "fcmJson");
        Intrinsics.checkNotNullParameter(intentGenerator, "intentGenerator");
        try {
            JSONObject jSONObject = new JSONObject(fcmJson.optString("custom"));
            if (jSONObject.has("a")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("a");
                if (jSONObject2.has("actionButtons")) {
                    JSONArray jSONArray = jSONObject2.getJSONArray("actionButtons");
                    int length = jSONArray.length();
                    for (int i11 = 0; i11 < length; i11++) {
                        JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i11);
                        JSONObject jSONObject3 = new JSONObject(fcmJson.toString());
                        Intent intentB = intentGenerator.b(i10);
                        intentB.setAction("" + i11);
                        intentB.putExtra("action_button", true);
                        jSONObject3.put("actionId", jSONObjectOptJSONObject.optString("id"));
                        intentB.putExtra("onesignalData", jSONObject3.toString());
                        if (str != null) {
                            intentB.putExtra("summary", str);
                        } else if (fcmJson.has("grp")) {
                            intentB.putExtra("grp", fcmJson.optString("grp"));
                        }
                        PendingIntent pendingIntentA = intentGenerator.a(i10, intentB);
                        if (jSONObjectOptJSONObject.has("icon")) {
                            try {
                                iN = n(jSONObjectOptJSONObject.optString("icon"));
                            } catch (Throwable th) {
                                th = th;
                            }
                        } else {
                            iN = 0;
                        }
                        Intrinsics.c(wVar);
                        wVar.f34316b.add(new p(iN, jSONObjectOptJSONObject.optString("text"), pendingIntentA));
                    }
                    return;
                }
                return;
            }
            return;
        } catch (Throwable th2) {
            th = th2;
        }
        th.printStackTrace();
    }

    @Override // p027bb.a
    @NotNull
    public final CharSequence d(@NotNull JSONObject fcmJson) {
        Intrinsics.checkNotNullParameter(fcmJson, "fcmJson");
        String strOptString = fcmJson.optString("title", null);
        if (strOptString != null) {
            return strOptString;
        }
        e eVar = this.f16654a;
        CharSequence applicationLabel = eVar.f().getPackageManager().getApplicationLabel(eVar.f().getApplicationInfo());
        Intrinsics.checkNotNullExpressionValue(applicationLabel, "getApplicationLabel(...)");
        return applicationLabel;
    }

    @Override // p027bb.a
    @NotNull
    public final a e(@NotNull d notificationJob) {
        int i10;
        int i11;
        Intrinsics.checkNotNullParameter(notificationJob, "notificationJob");
        JSONObject jSONObject = notificationJob.f10111a;
        Intrinsics.c(jSONObject);
        a aVar = new a();
        String strA = this.f16655b.a(notificationJob);
        aVar.f16658c = strA;
        e eVar = this.f16654a;
        w wVar = new w(eVar.f(), strA);
        String strOptString = jSONObject.optString("alert", null);
        wVar.d(16, true);
        int iN = n(jSONObject.optString("sicon", null));
        if (iN == 0) {
            iN = g();
        }
        wVar.f34311N.icon = iN;
        u uVar = new u();
        uVar.f34283e = w.b(strOptString);
        wVar.h(uVar);
        wVar.f34320f = w.b(strOptString);
        wVar.i(strOptString);
        if (!Intrinsics.a(jSONObject.optString("title"), "")) {
            wVar.f34319e = w.b(d(jSONObject));
        }
        try {
            BigInteger bigIntegerJ = j(jSONObject);
            if (bigIntegerJ != null) {
                wVar.f34300C = bigIntegerJ.intValue();
            }
        } catch (Throwable unused) {
        }
        try {
            if (jSONObject.has("vis")) {
                String strOptString2 = jSONObject.optString("vis");
                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                i11 = Integer.parseInt(strOptString2);
            } else {
                i11 = 1;
            }
            wVar.f34301D = i11;
        } catch (Throwable unused2) {
        }
        Bitmap bitmapK = k(jSONObject.optString("licon"));
        if (bitmapK == null) {
            bitmapK = l("ic_onesignal_large_icon_default");
        }
        Bitmap bitmapO = bitmapK == null ? null : o(bitmapK);
        if (bitmapO != null) {
            aVar.f16657b = true;
            wVar.e(bitmapO);
        }
        Bitmap bitmapK2 = k(jSONObject.optString("bicon", null));
        if (bitmapK2 != null) {
            t tVar = new t();
            tVar.f34279e = IconCompat.c(bitmapK2);
            tVar.f34176c = w.b(strOptString);
            tVar.f34177d = true;
            wVar.h(tVar);
        }
        Long l9 = notificationJob.f10115e;
        if (l9 != null) {
            try {
                wVar.f34311N.when = l9.longValue() * 1000;
            } catch (Throwable unused3) {
            }
        }
        int iOptInt = jSONObject.optInt("pri", 6);
        f.f10117a.getClass();
        int i12 = 0;
        if (iOptInt >= 9) {
            i10 = 2;
        } else if (iOptInt >= 7) {
            i10 = 1;
        } else if (iOptInt >= 5) {
            i10 = 0;
        } else {
            i10 = iOptInt >= 3 ? -1 : -2;
        }
        wVar.f34326l = i10;
        if (i10 >= 0) {
            if (jSONObject.has("ledc") && jSONObject.optInt("led", 1) == 1) {
                try {
                    wVar.f(new BigInteger(jSONObject.optString("ledc"), 16).intValue(), 2000, 5000);
                } catch (Throwable unused4) {
                    i12 = 4;
                }
            } else {
                i12 = 4;
            }
            if (jSONObject.optInt("vib", 1) == 1) {
                if (jSONObject.has("vib_pt")) {
                    Ya.e.f10116a.getClass();
                    long[] jArrH = Ya.e.h(jSONObject);
                    if (jArrH != null) {
                        wVar.f34311N.vibrate = jArrH;
                    }
                } else {
                    i12 |= 2;
                }
            }
            String strOptString3 = jSONObject.optString("sound", null);
            if (!"null".equals(strOptString3) && !"nil".equals(strOptString3)) {
                Ya.e eVar2 = Ya.e.f10116a;
                Context contextF = eVar.f();
                String strOptString4 = jSONObject.optString("sound", null);
                eVar2.getClass();
                Uri uriF = Ya.e.f(contextF, strOptString4);
                if (uriF != null) {
                    wVar.g(uriF);
                } else {
                    i12 |= 1;
                }
            }
            wVar.c(i12);
        }
        aVar.f16656a = wVar;
        return aVar;
    }

    @Override // p027bb.a
    @NotNull
    public final Intent f(int i10) {
        Intent intentPutExtra = new Intent(this.f16654a.f(), (Class<?>) NotificationDismissReceiver.class).putExtra("androidNotificationId", i10).putExtra("dismissed", true);
        Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
        return intentPutExtra;
    }

    @Override // p027bb.a
    public final int g() {
        int iM = m("ic_stat_onesignal_default");
        if (iM != 0) {
            return iM;
        }
        int iM2 = m("corona_statusbar_icon_default");
        if (iM2 != 0) {
            return iM2;
        }
        int iM3 = m("ic_os_notification_fallback_white_24dp");
        return iM3 != 0 ? iM3 : R.drawable.ic_popup_reminder;
    }

    @Override // p027bb.a
    @NotNull
    public final PendingIntent h(int i10, @NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        PendingIntent broadcast = PendingIntent.getBroadcast(this.f16654a.f(), i10, intent, 201326592);
        Intrinsics.checkNotNullExpressionValue(broadcast, "getBroadcast(...)");
        return broadcast;
    }

    @Override // p027bb.a
    public final void i(@Nullable a aVar, @NotNull Notification notification) {
        Intrinsics.checkNotNullParameter(notification, "notification");
        Intrinsics.c(aVar);
        if (aVar.f16657b) {
            try {
                Object objNewInstance = Class.forName("android.app.MiuiNotification").newInstance();
                Field declaredField = objNewInstance.getClass().getDeclaredField("customizedIcon");
                declaredField.setAccessible(true);
                declaredField.set(objNewInstance, Boolean.TRUE);
                Field field = notification.getClass().getField("extraNotification");
                field.setAccessible(true);
                field.set(notification, objNewInstance);
            } catch (Throwable unused) {
            }
        }
    }

    public final BigInteger j(JSONObject jSONObject) {
        e eVar = this.f16654a;
        try {
            if (jSONObject.has("bgac")) {
                return new BigInteger(jSONObject.optString("bgac", null), 16);
            }
        } catch (Throwable unused) {
        }
        try {
            AndroidUtils androidUtils = AndroidUtils.f25600a;
            Context contextF = eVar.f();
            androidUtils.getClass();
            String strD = AndroidUtils.d(contextF, "onesignal_notification_accent_color", null);
            if (strD != null) {
                return new BigInteger(strD, 16);
            }
        } catch (Throwable unused2) {
        }
        try {
            AndroidUtils androidUtils2 = AndroidUtils.f25600a;
            Context context = eVar.f();
            androidUtils2.getClass();
            Intrinsics.checkNotNullParameter(context, "context");
            Bundle bundleC = AndroidUtils.c(context);
            String string = bundleC != null ? bundleC.getString("com.onesignal.NotificationAccentColor.DEFAULT") : null;
            if (string != null) {
                return new BigInteger(string, 16);
            }
        } catch (Throwable unused3) {
        }
        return null;
    }

    public final Bitmap k(String str) {
        Bitmap bitmapDecodeStream = null;
        if (str == null) {
            return null;
        }
        int length = str.length() - 1;
        int i10 = 0;
        boolean z10 = false;
        while (i10 <= length) {
            boolean z11 = Intrinsics.f(str.charAt(!z10 ? i10 : length), 32) <= 0;
            if (z10) {
                if (!z11) {
                    break;
                }
                length--;
            } else if (z11) {
                i10++;
            } else {
                z10 = true;
            }
        }
        String string = str.subSequence(i10, length + 1).toString();
        if (!n.q(string, "http://", false) && !n.q(string, "https://", false)) {
            return l(str);
        }
        try {
            bitmapDecodeStream = BitmapFactory.decodeStream(new URL(string).openConnection().getInputStream());
        } catch (Throwable th) {
            S9.a.i("Could not download image!", th);
        }
        return bitmapDecodeStream;
    }

    public final Bitmap l(String str) {
        Bitmap bitmapDecodeStream;
        e eVar = this.f16654a;
        try {
            bitmapDecodeStream = BitmapFactory.decodeStream(eVar.f().getAssets().open(str));
        } catch (Throwable unused) {
            bitmapDecodeStream = null;
        }
        if (bitmapDecodeStream != null) {
            return bitmapDecodeStream;
        }
        try {
            for (String str2 : Arrays.asList(".png", ".webp", ".jpg", ".gif", ".bmp")) {
                try {
                    bitmapDecodeStream = BitmapFactory.decodeStream(eVar.f().getAssets().open(str + str2));
                } catch (Throwable unused2) {
                }
                if (bitmapDecodeStream != null) {
                    return bitmapDecodeStream;
                }
            }
            int iN = n(str);
            if (iN != 0) {
                return BitmapFactory.decodeResource(eVar.f().getResources(), iN);
            }
        } catch (Throwable unused3) {
        }
        return null;
    }

    public final int m(String str) {
        e eVar = this.f16654a;
        Resources resources = eVar.f().getResources();
        Intrinsics.c(resources);
        return resources.getIdentifier(str, "drawable", eVar.f().getPackageName());
    }

    public final int n(String str) {
        if (str == null) {
            return 0;
        }
        int length = str.length() - 1;
        int i10 = 0;
        boolean z10 = false;
        while (i10 <= length) {
            boolean z11 = Intrinsics.f(str.charAt(!z10 ? i10 : length), 32) <= 0;
            if (z10) {
                if (!z11) {
                    break;
                }
                length--;
            } else if (z11) {
                i10++;
            } else {
                z10 = true;
            }
        }
        String string = str.subSequence(i10, length + 1).toString();
        AndroidUtils.f25600a.getClass();
        if (!AndroidUtils.i(string)) {
            return 0;
        }
        int iM = m(string);
        if (iM != 0) {
            return iM;
        }
        try {
            return R.drawable.class.getField(str).getInt(null);
        } catch (Throwable unused) {
            return 0;
        }
    }

    public final Bitmap o(Bitmap bitmap) {
        e eVar = this.f16654a;
        if (bitmap == null) {
            return null;
        }
        try {
            Resources resources = eVar.f().getResources();
            Intrinsics.c(resources);
            int dimension = (int) resources.getDimension(R.dimen.notification_large_icon_height);
            Resources resources2 = eVar.f().getResources();
            Intrinsics.c(resources2);
            int dimension2 = (int) resources2.getDimension(R.dimen.notification_large_icon_width);
            int height = bitmap.getHeight();
            int width = bitmap.getWidth();
            if (width <= dimension2 && height <= dimension) {
                return bitmap;
            }
            if (height > width) {
                dimension2 = (int) (dimension * (width / height));
            } else if (width > height) {
                dimension = (int) (dimension2 * (height / width));
            }
            return Bitmap.createScaledBitmap(bitmap, dimension2, dimension, true);
        } catch (Throwable unused) {
            return bitmap;
        }
    }
}
