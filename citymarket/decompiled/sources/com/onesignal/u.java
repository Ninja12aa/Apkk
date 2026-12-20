package com.onesignal;

import android.R;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import android.widget.RemoteViews;
import androidx.core.app.s;
import com.google.android.gms.auth.api.credentials.CredentialsApi;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.maps.android.BuildConfig;
import com.onesignal.w3;
import java.lang.reflect.Field;
import java.math.BigInteger;
import java.net.URL;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
abstract class u {

    /* renamed from: a, reason: collision with root package name */
    private static Class f25605a = NotificationOpenedReceiver.class;

    /* renamed from: b, reason: collision with root package name */
    private static Class f25606b = NotificationDismissReceiver.class;

    /* renamed from: c, reason: collision with root package name */
    private static Resources f25607c;

    /* renamed from: d, reason: collision with root package name */
    private static Context f25608d;

    /* renamed from: e, reason: collision with root package name */
    private static String f25609e;

    /* renamed from: f, reason: collision with root package name */
    private static Integer f25610f;

    private static class b {

        /* renamed from: a, reason: collision with root package name */
        s.e f25611a;

        /* renamed from: b, reason: collision with root package name */
        boolean f25612b;

        private b() {
        }
    }

    private static int A(JSONObject jSONObject) {
        int z10 = z(jSONObject.optString("sicon", null));
        return z10 != 0 ? z10 : u();
    }

    private static CharSequence B(JSONObject jSONObject) {
        String optString = jSONObject.optString("title", null);
        return optString != null ? optString : f25608d.getPackageManager().getApplicationLabel(f25608d.getApplicationInfo());
    }

    private static void C() {
        f25610f = Integer.valueOf(Build.VERSION.SDK_INT >= 24 ? 2 : 1);
    }

    static void D() {
        if (OSUtils.H()) {
            throw new i3("Process for showing a notification should never been done on Main Thread!");
        }
    }

    private static boolean E(JSONObject jSONObject) {
        String optString = jSONObject.optString("sound", null);
        return (BuildConfig.TRAVIS.equals(optString) || "nil".equals(optString)) ? false : true;
    }

    private static void F(s.e eVar) {
        eVar.y(true).n(0).D(null).H(null).F(null);
    }

    private static Bitmap G(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        try {
            int dimension = (int) f25607c.getDimension(R.dimen.notification_large_icon_height);
            int dimension2 = (int) f25607c.getDimension(R.dimen.notification_large_icon_width);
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

    private static Integer H(JSONObject jSONObject, String str) {
        if (jSONObject == null) {
            return null;
        }
        try {
            if (jSONObject.has(str)) {
                return Integer.valueOf(new BigInteger(jSONObject.optString(str), 16).intValue());
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static void I(JSONObject jSONObject, s.e eVar) {
        int e10 = e(jSONObject.optInt("pri", 6));
        eVar.z(e10);
        if (e10 < 0) {
            return;
        }
        int i10 = 4;
        if (jSONObject.has("ledc") && jSONObject.optInt("led", 1) == 1) {
            try {
                eVar.u(new BigInteger(jSONObject.optString("ledc"), 16).intValue(), CredentialsApi.CREDENTIAL_PICKER_REQUEST_CODE, 5000);
                i10 = 0;
            } catch (Throwable unused) {
            }
        }
        if (jSONObject.optInt("vib", 1) == 1) {
            if (jSONObject.has("vib_pt")) {
                long[] Q = OSUtils.Q(jSONObject);
                if (Q != null) {
                    eVar.H(Q);
                }
            } else {
                i10 |= 2;
            }
        }
        if (E(jSONObject)) {
            Uri n10 = OSUtils.n(f25608d, jSONObject.optString("sound", null));
            if (n10 != null) {
                eVar.D(n10);
            } else {
                i10 |= 1;
            }
        }
        eVar.n(i10);
    }

    private static void J(Context context) {
        f25608d = context;
        f25609e = context.getPackageName();
        f25607c = f25608d.getResources();
    }

    private static void K(RemoteViews remoteViews, JSONObject jSONObject, int i10, String str, String str2) {
        int b10;
        Integer H = H(jSONObject, str);
        if (H != null) {
            b10 = H.intValue();
        } else {
            int identifier = f25607c.getIdentifier(str2, "color", f25609e);
            if (identifier == 0) {
                return;
            } else {
                b10 = h.b(f25608d, identifier);
            }
        }
        remoteViews.setTextColor(i10, b10);
    }

    private static boolean L(k2 k2Var) {
        Notification h10;
        String channelId;
        int intValue = k2Var.a().intValue();
        JSONObject e10 = k2Var.e();
        String optString = e10.optString("grp", null);
        c0 c0Var = new c0(f25608d);
        ArrayList arrayList = new ArrayList();
        if (Build.VERSION.SDK_INT >= 24) {
            arrayList = g4.c(f25608d);
            if (optString == null && arrayList.size() >= 3) {
                optString = g4.g();
                g4.b(f25608d, arrayList);
            }
        }
        b p10 = p(k2Var);
        s.e eVar = p10.f25611a;
        b(e10, c0Var, eVar, intValue, null);
        try {
            a(e10, eVar);
        } catch (Throwable th) {
            w3.b(w3.w.ERROR, "Could not set background notification image!", th);
        }
        d(k2Var, eVar);
        if (k2Var.n()) {
            F(eVar);
        }
        z0.a(f25608d, optString != null ? 2 : 1);
        if (optString != null) {
            g(eVar, c0Var, e10, optString, intValue);
            h10 = j(k2Var, eVar);
            if (Build.VERSION.SDK_INT < 24 || !optString.equals(g4.g())) {
                l(k2Var, p10);
            } else {
                i(k2Var, c0Var, arrayList.size() + 1);
            }
        } else {
            h10 = h(eVar, c0Var, e10, intValue);
        }
        c(p10, h10);
        androidx.core.app.u0.f(f25608d).i(intValue, h10);
        if (Build.VERSION.SDK_INT < 26) {
            return true;
        }
        Context context = f25608d;
        channelId = h10.getChannelId();
        return g4.a(context, channelId);
    }

    static void M(k2 k2Var) {
        J(k2Var.d());
        l(k2Var, null);
    }

    private static void a(JSONObject jSONObject, s.e eVar) {
        Bitmap bitmap;
        JSONObject jSONObject2;
        String string;
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 31) {
            w3.a(w3.w.VERBOSE, "Cannot use background images in notifications for device on version: " + i10);
            return;
        }
        String optString = jSONObject.optString("bg_img", null);
        if (optString != null) {
            jSONObject2 = new JSONObject(optString);
            bitmap = q(jSONObject2.optString("img", null));
        } else {
            bitmap = null;
            jSONObject2 = null;
        }
        if (bitmap == null) {
            bitmap = r("onesignal_bgimage_default_image");
        }
        if (bitmap != null) {
            RemoteViews remoteViews = new RemoteViews(f25608d.getPackageName(), u4.f25618a);
            remoteViews.setTextViewText(t4.f25604e, B(jSONObject));
            remoteViews.setTextViewText(t4.f25603d, jSONObject.optString("alert"));
            K(remoteViews, jSONObject2, t4.f25604e, "tc", "onesignal_bgimage_notif_title_color");
            K(remoteViews, jSONObject2, t4.f25603d, "bc", "onesignal_bgimage_notif_body_color");
            if (jSONObject2 == null || !jSONObject2.has("img_align")) {
                int identifier = f25607c.getIdentifier("onesignal_bgimage_notif_image_align", "string", f25609e);
                string = identifier != 0 ? f25607c.getString(identifier) : null;
            } else {
                string = jSONObject2.getString("img_align");
            }
            if ("right".equals(string)) {
                remoteViews.setViewPadding(t4.f25601b, -5000, 0, 0, 0);
                remoteViews.setImageViewBitmap(t4.f25602c, bitmap);
                remoteViews.setViewVisibility(t4.f25602c, 0);
                remoteViews.setViewVisibility(t4.f25600a, 2);
            } else {
                remoteViews.setImageViewBitmap(t4.f25600a, bitmap);
            }
            eVar.j(remoteViews);
            eVar.E(null);
        }
    }

    private static void b(JSONObject jSONObject, c0 c0Var, s.e eVar, int i10, String str) {
        try {
            JSONObject jSONObject2 = new JSONObject(jSONObject.optString("custom"));
            if (jSONObject2.has("a")) {
                JSONObject jSONObject3 = jSONObject2.getJSONObject("a");
                if (jSONObject3.has("actionButtons")) {
                    JSONArray jSONArray = jSONObject3.getJSONArray("actionButtons");
                    for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                        JSONObject optJSONObject = jSONArray.optJSONObject(i11);
                        JSONObject jSONObject4 = new JSONObject(jSONObject.toString());
                        Intent b10 = c0Var.b(i10);
                        b10.setAction("" + i11);
                        b10.putExtra("action_button", true);
                        jSONObject4.put("actionId", optJSONObject.optString("id"));
                        b10.putExtra("onesignalData", jSONObject4.toString());
                        if (str != null) {
                            b10.putExtra("summary", str);
                        } else if (jSONObject.has("grp")) {
                            b10.putExtra("grp", jSONObject.optString("grp"));
                        }
                        eVar.a(optJSONObject.has("icon") ? z(optJSONObject.optString("icon")) : 0, optJSONObject.optString("text"), c0Var.a(i10, b10));
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private static void c(b bVar, Notification notification) {
        if (bVar.f25612b) {
            try {
                Object newInstance = Class.forName("android.app.MiuiNotification").newInstance();
                Field declaredField = newInstance.getClass().getDeclaredField("customizedIcon");
                declaredField.setAccessible(true);
                declaredField.set(newInstance, Boolean.TRUE);
                Field field = notification.getClass().getField("extraNotification");
                field.setAccessible(true);
                field.set(notification, newInstance);
            } catch (Throwable unused) {
            }
        }
    }

    private static void d(k2 k2Var, s.e eVar) {
        if (k2Var.l()) {
            try {
                Field declaredField = s.e.class.getDeclaredField("R");
                declaredField.setAccessible(true);
                Notification notification = (Notification) declaredField.get(eVar);
                k2Var.s(Integer.valueOf(notification.flags));
                k2Var.t(notification.sound);
                k2Var.f().h();
                eVar.c(null);
                Notification notification2 = (Notification) declaredField.get(eVar);
                Field declaredField2 = s.e.class.getDeclaredField("f");
                declaredField2.setAccessible(true);
                CharSequence charSequence = (CharSequence) declaredField2.get(eVar);
                Field declaredField3 = s.e.class.getDeclaredField("e");
                declaredField3.setAccessible(true);
                CharSequence charSequence2 = (CharSequence) declaredField3.get(eVar);
                k2Var.u(charSequence);
                k2Var.x(charSequence2);
                if (k2Var.n()) {
                    return;
                }
                k2Var.v(Integer.valueOf(notification2.flags));
                k2Var.w(notification2.sound);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    private static int e(int i10) {
        if (i10 > 9) {
            return 2;
        }
        if (i10 > 7) {
            return 1;
        }
        if (i10 > 4) {
            return 0;
        }
        return i10 > 2 ? -1 : -2;
    }

    private static Intent f(int i10, c0 c0Var, JSONObject jSONObject, String str) {
        return c0Var.b(i10).putExtra("onesignalData", jSONObject.toString()).putExtra("summary", str);
    }

    private static void g(s.e eVar, c0 c0Var, JSONObject jSONObject, String str, int i10) {
        SecureRandom secureRandom = new SecureRandom();
        eVar.k(c0Var.a(secureRandom.nextInt(), c0Var.b(i10).putExtra("onesignalData", jSONObject.toString()).putExtra("grp", str)));
        eVar.o(y(secureRandom.nextInt(), x(i10).putExtra("grp", str)));
        eVar.q(str);
        try {
            eVar.r(f25610f.intValue());
        } catch (Throwable unused) {
        }
    }

    private static Notification h(s.e eVar, c0 c0Var, JSONObject jSONObject, int i10) {
        SecureRandom secureRandom = new SecureRandom();
        eVar.k(c0Var.a(secureRandom.nextInt(), c0Var.b(i10).putExtra("onesignalData", jSONObject.toString())));
        eVar.o(y(secureRandom.nextInt(), x(i10)));
        return eVar.b();
    }

    private static void i(k2 k2Var, c0 c0Var, int i10) {
        JSONObject e10 = k2Var.e();
        SecureRandom secureRandom = new SecureRandom();
        String g10 = g4.g();
        String str = i10 + " new messages";
        int f10 = g4.f();
        PendingIntent a10 = c0Var.a(secureRandom.nextInt(), f(f10, c0Var, e10, g10));
        PendingIntent y10 = y(secureRandom.nextInt(), x(0).putExtra("summary", g10));
        s.e eVar = p(k2Var).f25611a;
        if (k2Var.i() != null) {
            eVar.D(k2Var.i());
        }
        if (k2Var.h() != null) {
            eVar.n(k2Var.h().intValue());
        }
        eVar.k(a10).o(y10).m(f25608d.getPackageManager().getApplicationLabel(f25608d.getApplicationInfo())).l(str).w(i10).C(u()).t(t()).y(true).g(false).q(g10).s(true);
        try {
            eVar.r(f25610f.intValue());
        } catch (Throwable unused) {
        }
        s.g gVar = new s.g();
        gVar.i(str);
        eVar.E(gVar);
        androidx.core.app.u0.f(f25608d).i(f10, eVar.b());
    }

    private static Notification j(k2 k2Var, s.e eVar) {
        boolean z10 = Build.VERSION.SDK_INT < 24 && !k2Var.n();
        if (z10 && k2Var.i() != null && !k2Var.i().equals(k2Var.g())) {
            eVar.D(null);
        }
        Notification b10 = eVar.b();
        if (z10) {
            eVar.D(k2Var.i());
        }
        return b10;
    }

    private static void k(d4 d4Var, String str, int i10) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("android_notification_id", Integer.valueOf(i10));
        contentValues.put(FirebaseAnalytics.Param.GROUP_ID, str);
        contentValues.put("is_summary", (Integer) 1);
        d4Var.j("notification", null, contentValues);
    }

    private static void l(k2 k2Var, b bVar) {
        String str;
        JSONObject jSONObject;
        ArrayList arrayList;
        Integer num;
        Notification b10;
        CharSequence replace;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6 = "message";
        String str7 = "title";
        String str8 = "is_summary";
        boolean n10 = k2Var.n();
        JSONObject e10 = k2Var.e();
        c0 c0Var = new c0(f25608d);
        Cursor cursor = null;
        String optString = e10.optString("grp", null);
        SecureRandom secureRandom = new SecureRandom();
        PendingIntent y10 = y(secureRandom.nextInt(), x(0).putExtra("summary", optString));
        d4 g10 = d4.g(f25608d);
        try {
            String[] strArr = new String[5];
            strArr[0] = "android_notification_id";
            try {
                strArr[1] = "full_data";
                strArr[2] = "is_summary";
                strArr[3] = "title";
                strArr[4] = "message";
                String[] strArr2 = {optString};
                if (n10) {
                    str = "group_id = ? AND dismissed = 0 AND opened = 0";
                } else {
                    try {
                        str = "group_id = ? AND dismissed = 0 AND opened = 0 AND android_notification_id <> " + k2Var.a();
                    } catch (Throwable th) {
                        th = th;
                        cursor = null;
                        if (cursor != null) {
                            cursor.close();
                        }
                        throw th;
                    }
                }
                cursor = g10.c("notification", strArr, str, strArr2, null, null, "_id DESC");
                try {
                    String str9 = "";
                    if (cursor.moveToFirst()) {
                        arrayList = new ArrayList();
                        String str10 = null;
                        num = null;
                        while (true) {
                            String str11 = str8;
                            if (cursor.getInt(cursor.getColumnIndex(str8)) == 1) {
                                num = Integer.valueOf(cursor.getInt(cursor.getColumnIndex("android_notification_id")));
                                str3 = str6;
                                str4 = str7;
                            } else {
                                String string = cursor.getString(cursor.getColumnIndex(str7));
                                if (string == null) {
                                    str2 = "";
                                } else {
                                    str2 = string + " ";
                                }
                                str3 = str6;
                                str4 = str7;
                                SpannableString spannableString = new SpannableString(str2 + cursor.getString(cursor.getColumnIndex(str6)));
                                if (str2.length() > 0) {
                                    spannableString.setSpan(new StyleSpan(1), 0, str2.length(), 0);
                                }
                                arrayList.add(spannableString);
                                if (str10 == null) {
                                    str10 = cursor.getString(cursor.getColumnIndex("full_data"));
                                }
                            }
                            str5 = str10;
                            if (!cursor.moveToNext()) {
                                break;
                            }
                            str10 = str5;
                            str8 = str11;
                            str6 = str3;
                            str7 = str4;
                        }
                        if (n10 && str5 != null) {
                            try {
                                jSONObject = new JSONObject(str5);
                            } catch (JSONException e11) {
                                e11.printStackTrace();
                            }
                        }
                        jSONObject = e10;
                    } else {
                        jSONObject = e10;
                        arrayList = null;
                        num = null;
                    }
                    if (!cursor.isClosed()) {
                        cursor.close();
                    }
                    if (num == null) {
                        num = Integer.valueOf(secureRandom.nextInt());
                        k(g10, optString, num.intValue());
                    }
                    PendingIntent a10 = c0Var.a(secureRandom.nextInt(), f(num.intValue(), c0Var, jSONObject, optString));
                    if (arrayList == null || ((!n10 || arrayList.size() <= 1) && (n10 || arrayList.size() <= 0))) {
                        s.e eVar = bVar.f25611a;
                        eVar.f2675b.clear();
                        b(jSONObject, c0Var, eVar, num.intValue(), optString);
                        eVar.k(a10).o(y10).y(n10).g(false).q(optString).s(true);
                        try {
                            eVar.r(f25610f.intValue());
                        } catch (Throwable unused) {
                        }
                        b10 = eVar.b();
                        c(bVar, b10);
                    } else {
                        int size = arrayList.size() + (!n10 ? 1 : 0);
                        String optString2 = jSONObject.optString("grp_msg", null);
                        if (optString2 == null) {
                            replace = size + " new messages";
                        } else {
                            replace = optString2.replace("$[notif_count]", "" + size);
                        }
                        s.e eVar2 = p(k2Var).f25611a;
                        if (n10) {
                            F(eVar2);
                        } else {
                            if (k2Var.i() != null) {
                                eVar2.D(k2Var.i());
                            }
                            if (k2Var.h() != null) {
                                eVar2.n(k2Var.h().intValue());
                            }
                        }
                        eVar2.k(a10).o(y10).m(f25608d.getPackageManager().getApplicationLabel(f25608d.getApplicationInfo())).l(replace).w(size).C(u()).t(t()).y(n10).g(false).q(optString).s(true);
                        try {
                            eVar2.r(f25610f.intValue());
                        } catch (Throwable unused2) {
                        }
                        if (!n10) {
                            eVar2.F(replace);
                        }
                        s.g gVar = new s.g();
                        if (!n10) {
                            String charSequence = k2Var.k() != null ? k2Var.k().toString() : null;
                            if (charSequence != null) {
                                str9 = charSequence + " ";
                            }
                            SpannableString spannableString2 = new SpannableString(str9 + k2Var.c().toString());
                            if (str9.length() > 0) {
                                spannableString2.setSpan(new StyleSpan(1), 0, str9.length(), 0);
                            }
                            gVar.h(spannableString2);
                        }
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            gVar.h((SpannableString) it.next());
                        }
                        gVar.i(replace);
                        eVar2.E(gVar);
                        b10 = eVar2.b();
                    }
                    androidx.core.app.u0.f(f25608d).i(num.intValue(), b10);
                } catch (Throwable th2) {
                    th = th2;
                    if (cursor != null && !cursor.isClosed()) {
                        cursor.close();
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                cursor = null;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    static boolean m(k2 k2Var) {
        J(k2Var.d());
        return L(k2Var);
    }

    static boolean n(k2 k2Var) {
        J(k2Var.d());
        D();
        C();
        return L(k2Var);
    }

    static BigInteger o(JSONObject jSONObject) {
        try {
            if (jSONObject.has("bgac")) {
                return new BigInteger(jSONObject.optString("bgac", null), 16);
            }
        } catch (Throwable unused) {
        }
        try {
            String k10 = OSUtils.k(w3.f25638b, "onesignal_notification_accent_color", null);
            if (k10 != null) {
                return new BigInteger(k10, 16);
            }
        } catch (Throwable unused2) {
        }
        try {
            String f10 = OSUtils.f(w3.f25638b, "com.onesignal.NotificationAccentColor.DEFAULT");
            if (f10 != null) {
                return new BigInteger(f10, 16);
            }
        } catch (Throwable unused3) {
        }
        return null;
    }

    private static b p(k2 k2Var) {
        s.e eVar;
        JSONObject e10 = k2Var.e();
        b bVar = new b();
        try {
            eVar = new s.e(f25608d, y0.c(k2Var));
        } catch (Throwable unused) {
            eVar = new s.e(f25608d);
        }
        String optString = e10.optString("alert", null);
        eVar.g(true).C(A(e10)).E(new s.c().h(optString)).l(optString).F(optString);
        if (Build.VERSION.SDK_INT < 24 || !e10.optString("title").equals("")) {
            eVar.m(B(e10));
        }
        try {
            BigInteger o10 = o(e10);
            if (o10 != null) {
                eVar.i(o10.intValue());
            }
        } catch (Throwable unused2) {
        }
        try {
            eVar.I(e10.has("vis") ? Integer.parseInt(e10.optString("vis")) : 1);
        } catch (Throwable unused3) {
        }
        Bitmap w10 = w(e10);
        if (w10 != null) {
            bVar.f25612b = true;
            eVar.t(w10);
        }
        Bitmap q10 = q(e10.optString("bicon", null));
        if (q10 != null) {
            eVar.E(new s.b().i(q10).j(optString));
        }
        if (k2Var.j() != null) {
            try {
                eVar.J(k2Var.j().longValue() * 1000);
            } catch (Throwable unused4) {
            }
        }
        I(e10, eVar);
        bVar.f25611a = eVar;
        return bVar;
    }

    private static Bitmap q(String str) {
        if (str == null) {
            return null;
        }
        String trim = str.trim();
        return (trim.startsWith("http://") || trim.startsWith("https://")) ? s(trim) : r(str);
    }

    private static Bitmap r(String str) {
        Bitmap bitmap;
        try {
            bitmap = BitmapFactory.decodeStream(f25608d.getAssets().open(str));
        } catch (Throwable unused) {
            bitmap = null;
        }
        if (bitmap != null) {
            return bitmap;
        }
        try {
            for (String str2 : Arrays.asList(".png", ".webp", ".jpg", ".gif", ".bmp")) {
                try {
                    bitmap = BitmapFactory.decodeStream(f25608d.getAssets().open(str + str2));
                } catch (Throwable unused2) {
                }
                if (bitmap != null) {
                    return bitmap;
                }
            }
            int z10 = z(str);
            if (z10 != 0) {
                return BitmapFactory.decodeResource(f25607c, z10);
            }
        } catch (Throwable unused3) {
        }
        return null;
    }

    private static Bitmap s(String str) {
        try {
            return BitmapFactory.decodeStream(new URL(str).openConnection().getInputStream());
        } catch (Throwable th) {
            w3.b(w3.w.WARN, "Could not download image!", th);
            return null;
        }
    }

    private static Bitmap t() {
        return G(r("ic_onesignal_large_icon_default"));
    }

    private static int u() {
        int v10 = v("ic_stat_onesignal_default");
        if (v10 != 0) {
            return v10;
        }
        int v11 = v("corona_statusbar_icon_default");
        if (v11 != 0) {
            return v11;
        }
        int v12 = v("ic_os_notification_fallback_white_24dp");
        return v12 != 0 ? v12 : R.drawable.ic_popup_reminder;
    }

    private static int v(String str) {
        return f25607c.getIdentifier(str, "drawable", f25609e);
    }

    private static Bitmap w(JSONObject jSONObject) {
        Bitmap q10 = q(jSONObject.optString("licon"));
        if (q10 == null) {
            q10 = r("ic_onesignal_large_icon_default");
        }
        if (q10 == null) {
            return null;
        }
        return G(q10);
    }

    private static Intent x(int i10) {
        return new Intent(f25608d, (Class<?>) f25606b).putExtra("androidNotificationId", i10).putExtra("dismissed", true);
    }

    private static PendingIntent y(int i10, Intent intent) {
        return PendingIntent.getBroadcast(f25608d, i10, intent, 201326592);
    }

    private static int z(String str) {
        if (str == null) {
            return 0;
        }
        String trim = str.trim();
        if (!OSUtils.J(trim)) {
            return 0;
        }
        int v10 = v(trim);
        if (v10 != 0) {
            return v10;
        }
        try {
            return R.drawable.class.getField(str).getInt(null);
        } catch (Throwable unused) {
            return 0;
        }
    }
}
