package m4;

import B.AbstractC0020i;
import Y2.N;
import android.text.TextUtils;
import com.facebook.appevents.internal.Constants;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.TimeZone;
import java.util.TreeSet;
import l4.C1561c;
import o4.AbstractC1668a;
import org.json.JSONException;
import org.json.JSONObject;
import u.AbstractC1781v;

/* loaded from: classes.dex */
public abstract class p {

    /* renamed from: a, reason: collision with root package name */
    public static final c4.a f10986a = new c4.a(p.class.getCanonicalName(), C1561c.f10729h, 4);

    /* renamed from: b, reason: collision with root package name */
    public static int f10987b = 0;

    /* renamed from: c, reason: collision with root package name */
    public static int f10988c = 0;

    /* renamed from: d, reason: collision with root package name */
    public static final TreeSet f10989d = new TreeSet();

    /* renamed from: e, reason: collision with root package name */
    public static final ArrayList f10990e = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    public static final HashMap f10991f;

    /* renamed from: g, reason: collision with root package name */
    public static final HashMap f10992g;

    /* renamed from: h, reason: collision with root package name */
    public static final String f10993h;

    static {
        HashMap hashMap = new HashMap();
        f10991f = hashMap;
        f10992g = new HashMap();
        f10993h = "tiktok-business-android-sdk";
        hashMap.put("Content-Type", "application/json");
        hashMap.put("Connection", "Keep-Alive");
        try {
            Class.forName("com.unity3d.player.UnityPlayer");
            f10993h = "tiktok-business-unity-android-sdk";
        } catch (Throwable unused) {
        }
        String d4 = AbstractC1781v.d("tiktok-business-android-sdk/1.3.7/", C1561c.f10727f);
        f10991f.put("User-Agent", d4);
        HashMap hashMap2 = f10992g;
        hashMap2.put("Connection", "Keep-Alive");
        hashMap2.put("User-Agent", d4);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0177 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01ea A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x010c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static org.json.JSONObject a(java.util.HashMap r19) {
        /*
            Method dump skipped, instructions count: 676
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: m4.p.a(java.util.HashMap):org.json.JSONObject");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:51|52|(7:(1:60)(1:71)|61|62|63|65|66|67)|72|61|62|63|65|66|67) */
    /* JADX WARN: Can't wrap try/catch for region: R(9:(2:51|52)|(7:(1:60)(1:71)|61|62|63|65|66|67)|72|61|62|63|65|66|67) */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x015e, code lost:
    
        r6 = com.google.firebase.remoteconfig.FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0161, code lost:
    
        r6 = com.google.firebase.remoteconfig.FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static synchronized java.util.ArrayList b(org.json.JSONObject r12, java.util.ArrayList r13) {
        /*
            Method dump skipped, instructions count: 480
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: m4.p.b(org.json.JSONObject, java.util.ArrayList):java.util.ArrayList");
    }

    public static String c(JSONObject jSONObject) {
        return AbstractC1668a.b(AbstractC0020i.m(new StringBuilder("https://"), C1561c.f10728g, "/api/v1/app_sdk/monitor"), f10991f, jSONObject.toString());
    }

    public static JSONObject d(c cVar) {
        if (cVar == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(Constants.GP_IAP_TYPE, cVar.f10953T.name());
            String str = cVar.f10954U;
            if (str != null) {
                jSONObject.put("event", str);
            }
            if (!TextUtils.isEmpty(null)) {
                jSONObject.put("event_id", (Object) null);
            }
            Date date = cVar.f10955V;
            SimpleDateFormat simpleDateFormat = o4.e.f11441a;
            TimeZone timeZone = TimeZone.getTimeZone("UTC");
            SimpleDateFormat simpleDateFormat2 = o4.e.f11441a;
            simpleDateFormat2.setTimeZone(timeZone);
            jSONObject.put(io.flutter.plugins.firebase.crashlytics.Constants.TIMESTAMP, simpleDateFormat2.format(date));
            if (C1561c.f10731k.get()) {
                jSONObject.put("limited_data_use", true);
            }
            JSONObject jSONObject2 = new JSONObject(cVar.f10956W);
            if (jSONObject2.length() != 0) {
                jSONObject.put("properties", jSONObject2);
            }
            jSONObject.put("context", N.d(cVar));
            return jSONObject;
        } catch (JSONException e6) {
            l.a(2, "m4.p", e6);
            return null;
        }
    }
}
