package K8;

import android.R;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.huawei.hms.android.HwBuildEx;
import com.huawei.hms.support.api.push.TransActivity;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.ResourceLoaderUtil;
import com.medallia.digital.mobilesdk.W0;
import java.lang.reflect.Field;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: PushNotification.java */
/* JADX INFO: loaded from: classes3.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f4244a;

    /* JADX WARN: Code duplicated, block: B:48:0x010c  */
    public static Notification a(Context context, k kVar, int[] iArr) {
        Bitmap bitmap;
        PendingIntent broadcast;
        String string;
        int identifier;
        Bundle bundle;
        Notification.Builder builder = new Notification.Builder(context);
        com.huawei.hms.push.k kVar2 = com.huawei.hms.push.k.STYLE_DEFAULT;
        int i10 = kVar.f4269t;
        if (i10 >= 0 && i10 < com.huawei.hms.push.k.values().length) {
            kVar2 = com.huawei.hms.push.k.values()[kVar.f4269t];
        }
        if (kVar2 == com.huawei.hms.push.k.STYLE_BIGTEXT) {
            String str = kVar.f4271v;
            Notification.BigTextStyle bigTextStyle = new Notification.BigTextStyle();
            if (!TextUtils.isEmpty(kVar.f4270u)) {
                bigTextStyle.setBigContentTitle(kVar.f4270u);
            }
            if (TextUtils.isEmpty(str)) {
                str = null;
            }
            if (!TextUtils.isEmpty(str)) {
                bigTextStyle.bigText(str);
            }
            builder.setStyle(bigTextStyle);
        }
        if (context != null) {
            if (TextUtils.isEmpty(kVar.f4249E)) {
                identifier = 0;
            } else {
                String[] strArrSplit = kVar.f4249E.split(W0.f24417c);
                if (strArrSplit.length == 3) {
                    String str2 = strArrSplit[1];
                    String str3 = strArrSplit[2];
                    try {
                        identifier = context.getResources().getIdentifier(str3, str2, context.getPackageName());
                        if (identifier == 0) {
                            Field field = Class.forName(context.getPackageName() + ".R$" + str2).getField(str3);
                            identifier = Integer.parseInt(field.get(field.getName()).toString());
                            if (identifier == 0) {
                                HMSLog.i("ResourceLoader", "Error-resourceType=" + str2 + "--resourceName=" + str3 + "--resourceId =" + identifier);
                            }
                        }
                    } catch (ClassNotFoundException e10) {
                        HMSLog.e("ResourceLoader", androidx.camera.camera2.pipe.internal.j.m("!!!! ResourceLoader: ClassNotFoundException-resourceType=", str2, "--resourceName=", str3), e10);
                        identifier = 0;
                    } catch (IllegalAccessException e11) {
                        HMSLog.e("ResourceLoader", androidx.camera.camera2.pipe.internal.j.m("!!!! ResourceLoader: IllegalAccessException-resourceType=", str2, "--resourceName=", str3), e11);
                        identifier = 0;
                    } catch (NumberFormatException e12) {
                        HMSLog.e("ResourceLoader", androidx.camera.camera2.pipe.internal.j.m("!!!! ResourceLoader: NumberFormatException-resourceType=", str2, "--resourceName=", str3), e12);
                        identifier = 0;
                    } catch (IllegalArgumentException e13) {
                        HMSLog.e("ResourceLoader", androidx.camera.camera2.pipe.internal.j.m("!!!! ResourceLoader: IllegalArgumentException-resourceType=", str2, "--resourceName=", str3), e13);
                        identifier = 0;
                    } catch (NoSuchFieldException e14) {
                        HMSLog.e("ResourceLoader", androidx.camera.camera2.pipe.internal.j.m("!!!! ResourceLoader: NoSuchFieldException-resourceType=", str2, "--resourceName=", str3), e14);
                        identifier = 0;
                    }
                } else {
                    identifier = 0;
                }
            }
            if (identifier == 0) {
                try {
                    ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
                    identifier = (applicationInfo == null || (bundle = applicationInfo.metaData) == null) ? 0 : bundle.getInt("com.huawei.messaging.default_notification_icon");
                } catch (PackageManager.NameNotFoundException | RuntimeException unused) {
                    HMSLog.w("ResourceLoader", "load meta data resource failed.");
                }
            }
            if (identifier == 0) {
                int identifier2 = context.getApplicationInfo().icon;
                if (identifier2 == 0) {
                    identifier2 = context.getResources().getIdentifier("btn_star_big_on", "drawable", "android");
                    HMSLog.d("PushSelfShowLog", "icon is btn_star_big_on ");
                    if (identifier2 == 0) {
                        HMSLog.d("PushSelfShowLog", "icon is sym_def_app_icon ");
                        identifier2 = R.drawable.sym_def_app_icon;
                    }
                }
                identifier = identifier2;
            }
            builder.setSmallIcon(identifier);
        } else {
            HMSLog.e("PushSelfShowLog", "msg is null");
        }
        String str4 = kVar.f4260k;
        if (!TextUtils.isEmpty(str4)) {
            builder.setSubText(str4);
        }
        String str5 = kVar.f4259j;
        String str6 = kVar.f4257h;
        if (TextUtils.isEmpty(str6)) {
            builder.setContentText(str5);
        } else {
            builder.setContentText(str6);
            if (!TextUtils.isEmpty(str5)) {
                builder.setContentTitle(str5);
            }
        }
        if (context != null) {
            try {
                if (HwBuildEx.VERSION.EMUI_SDK_INT >= 11) {
                    HMSLog.i("PushSelfShowLog", "huawei phone, and emui5.0, need not show large icon.");
                } else if (!"com.huawei.android.pushagent".equals(kVar.f4255f)) {
                    HMSLog.i("PushSelfShowLog", "get left bitmap from " + kVar.f4255f);
                    bitmap = ((BitmapDrawable) context.getPackageManager().getApplicationIcon(kVar.f4255f)).getBitmap();
                }
            } catch (PackageManager.NameNotFoundException unused2) {
                HMSLog.e("PushSelfShowLog", "build left icon occur NameNotFoundException.");
            } catch (Exception unused3) {
                HMSLog.e("PushSelfShowLog", "build left icon occur Exception.");
            }
            bitmap = null;
        } else {
            bitmap = null;
        }
        if (bitmap != null) {
            builder.setLargeIcon(bitmap);
        }
        builder.setShowWhen(true);
        builder.setWhen(System.currentTimeMillis());
        builder.setAutoCancel(kVar.f4273x == 1);
        builder.setOngoing(false);
        builder.setTicker(kVar.f4248D);
        Intent intentB = b(context, kVar, iArr, "1");
        if (Build.VERSION.SDK_INT >= 30) {
            intentB.setClass(context, TransActivity.class);
            intentB.setFlags(268468224);
            broadcast = PendingIntent.getActivity(context, iArr[1], intentB, 67108864);
        } else {
            broadcast = PendingIntent.getBroadcast(context, iArr[1], intentB, 67108864);
        }
        builder.setContentIntent(broadcast);
        builder.setDeleteIntent(PendingIntent.getBroadcast(context, iArr[2], b(context, kVar, iArr, "2"), 67108864));
        builder.setChannelId("HwPushChannelID");
        if ("com.huawei.android.pushagent".equals(context.getPackageName())) {
            Bundle bundle2 = new Bundle();
            String str7 = kVar.f4255f;
            if (!TextUtils.isEmpty(str7)) {
                bundle2.putString("hw_origin_sender_package_name", str7);
                builder.setExtras(bundle2);
            }
        }
        if (HwBuildEx.VERSION.EMUI_SDK_INT >= 11 && "com.huawei.hwid".equals(context.getPackageName())) {
            Bundle bundle3 = new Bundle();
            String str8 = kVar.f4255f;
            HMSLog.i("PushSelfShowLog", "the package name of notification is:" + str8);
            if (!TextUtils.isEmpty(str8)) {
                try {
                    PackageManager packageManager = context.getPackageManager();
                    string = packageManager.getApplicationLabel(packageManager.getApplicationInfo(str8, 128)).toString();
                } catch (PackageManager.NameNotFoundException | RuntimeException unused4) {
                    HMSLog.i("PushSelfShowLog", "get the app name of package:" + str8 + " failed.");
                    string = null;
                }
                HMSLog.i("PushSelfShowLog", "the app name is:" + string);
                if (string != null) {
                    bundle3.putCharSequence("android.extraAppName", string);
                }
            }
            builder.setExtras(bundle3);
        }
        return builder.build();
    }

    public static Intent b(Context context, k kVar, int[] iArr, String str) {
        byte[] bytes;
        Intent intent = new Intent("com.huawei.intent.action.PUSH_DELAY_NOTIFY");
        kVar.getClass();
        try {
            JSONObject jSONObjectC = kVar.c(kVar.l());
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("style", kVar.f4269t);
            jSONObject.put("bigTitle", kVar.f4270u);
            jSONObject.put("bigContent", kVar.f4271v);
            jSONObject.put("bigPic", kVar.f4272w);
            bytes = kVar.a(kVar.b(jSONObjectC, jSONObject)).toString().getBytes(i.f4243a);
        } catch (JSONException e10) {
            HMSLog.e("PushSelfShowLog", "getMsgData failed JSONException:", e10);
            bytes = new byte[0];
        }
        intent.putExtra("selfshow_info", bytes).putExtra("selfshow_token", kVar.f4268s.getBytes(i.f4243a)).putExtra("selfshow_event_id", str).putExtra("selfshow_notify_id", iArr[0]).putExtra("selfshow_auto_clear_id", iArr[3]).setPackage(context.getPackageName()).setFlags(268435456);
        return intent;
    }

    public static synchronized void c(Context context, k kVar) {
        int iHashCode;
        int iHashCode2;
        int i10;
        int iHashCode3;
        if (context != null && kVar != null) {
            try {
                if (!TextUtils.isEmpty(kVar.f4259j) || !TextUtils.isEmpty(kVar.f4257h)) {
                    HMSLog.d("PushSelfShowLog", "showNotification, the msg id = " + kVar.k());
                    if (f4244a == 0) {
                        f4244a = (context.getPackageName() + System.currentTimeMillis()).hashCode();
                    }
                    if (TextUtils.isEmpty(kVar.f4250a)) {
                        String str = kVar.f4245A;
                        if (!TextUtils.isEmpty(str)) {
                            int iHashCode4 = str.hashCode();
                            kVar.f4246B = iHashCode4;
                            HMSLog.d("PushSelfShowLog", "notification msgTag = " + iHashCode4);
                        }
                        iHashCode = kVar.f4246B;
                        if (iHashCode != -1) {
                            iHashCode3 = (kVar.f4255f + System.currentTimeMillis()).hashCode();
                            i10 = iHashCode3 + 1;
                            iHashCode2 = (kVar.f4246B + kVar.f4255f + context.getPackageName()).hashCode();
                        } else {
                            int i11 = f4244a;
                            int i12 = i11 + 1;
                            int i13 = i11 + 2;
                            int i14 = i11 + 3;
                            int i15 = i11 + 4;
                            f4244a = i15;
                            iHashCode2 = i15;
                            iHashCode = i12;
                            iHashCode3 = i13;
                            i10 = i14;
                        }
                    } else {
                        iHashCode = (kVar.f4250a + kVar.f4255f).hashCode();
                        int i16 = f4244a;
                        int i17 = i16 + 1;
                        int i18 = i16 + 2;
                        f4244a = i18;
                        iHashCode2 = (kVar.f4250a + kVar.f4255f + context.getPackageName()).hashCode();
                        i10 = i18;
                        iHashCode3 = i17;
                    }
                    HMSLog.d("PushSelfShowLog", "notifyId:" + iHashCode + ",openNotifyId:" + iHashCode3 + ",delNotifyId:" + i10 + ",alarmNotifyId:" + iHashCode2);
                    if (kVar.f4251b <= 0) {
                        iHashCode2 = 0;
                    }
                    Notification notificationA = a(context, kVar, new int[]{iHashCode, iHashCode3, i10, iHashCode2});
                    NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
                    if (notificationManager != null && notificationA != null) {
                        notificationManager.createNotificationChannel(new NotificationChannel("HwPushChannelID", context.getString(ResourceLoaderUtil.getStringId("hms_push_channel")), 3));
                        notificationManager.notify(iHashCode, notificationA);
                        kVar.k();
                        M8.a.C0064a.f4687a.getClass();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
