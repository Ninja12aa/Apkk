package K8;

import I8.AbstractC0635c;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.huawei.hms.support.log.HMSLog;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: RemoteMessage.java */
/* JADX INFO: loaded from: classes3.dex */
public class d implements Parcelable {
    public static final Parcelable.Creator<d> CREATOR;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final HashMap<String, Object> f4235c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final HashMap<String, Object> f4236d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final HashMap<String, Object> f4237e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final HashMap<String, Object> f4238f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final HashMap<String, Object> f4239g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bundle f4240a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f4241b;

    /* JADX INFO: compiled from: RemoteMessage.java */
    public static class a implements Serializable {
        private a(Bundle bundle) {
            bundle.getString("notifyTitle");
            bundle.getString("content");
            bundle.getString("title_loc_key");
            bundle.getString("body_loc_key");
            bundle.getStringArray("title_loc_args");
            bundle.getStringArray("body_loc_args");
            bundle.getString("icon");
            bundle.getString("color");
            bundle.getString("sound");
            bundle.getString("tag");
            bundle.getString("channelId");
            bundle.getString("acn");
            bundle.getString("intentUri");
            bundle.getInt("notifyId");
            String string = bundle.getString("url");
            if (!TextUtils.isEmpty(string)) {
                Uri.parse(string);
            }
            bundle.getString("notifyIcon");
            bundle.getInt("defaultLightSettings");
            bundle.getInt("defaultSound");
            bundle.getInt("defaultVibrateTimings");
            bundle.getIntArray("lightSettings");
            bundle.getString("when");
            bundle.getInt("localOnly");
            bundle.getString("badgeSetNum", null);
            bundle.getInt("autoCancel");
            bundle.getString("priority", null);
            bundle.getString("ticker");
            bundle.getLongArray("vibrateTimings");
            bundle.getString("visibility", null);
        }

        public /* synthetic */ a(Bundle bundle, b bVar) {
            this(bundle);
        }
    }

    /* JADX INFO: compiled from: RemoteMessage.java */
    public class b implements Parcelable.Creator<d> {
        @Override // android.os.Parcelable.Creator
        public final d createFromParcel(Parcel parcel) {
            return new d(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final d[] newArray(int i10) {
            return new d[i10];
        }
    }

    static {
        String[] strArr = new String[0];
        HashMap<String, Object> map = new HashMap<>(8);
        f4235c = map;
        map.put("from", "");
        map.put("collapseKey", "");
        map.put("sendTime", "");
        map.put("ttl", 86400);
        map.put("urgency", 2);
        map.put("oriUrgency", 2);
        map.put("sendMode", 0);
        map.put("receiptMode", 0);
        HashMap<String, Object> map2 = new HashMap<>(8);
        f4236d = map2;
        map2.put("title_loc_key", "");
        map2.put("body_loc_key", "");
        map2.put("notifyIcon", "");
        map2.put("title_loc_args", strArr);
        map2.put("body_loc_args", strArr);
        map2.put("ticker", "");
        map2.put("notifyTitle", "");
        map2.put("content", "");
        HashMap<String, Object> map3 = new HashMap<>(8);
        f4237e = map3;
        map3.put("icon", "");
        map3.put("color", "");
        map3.put("sound", "");
        map3.put("defaultLightSettings", 1);
        map3.put("lightSettings", new int[0]);
        map3.put("defaultSound", 1);
        map3.put("defaultVibrateTimings", 1);
        map3.put("vibrateTimings", new long[0]);
        HashMap<String, Object> map4 = new HashMap<>(8);
        f4238f = map4;
        map4.put("tag", "");
        map4.put("when", "");
        map4.put("localOnly", 1);
        map4.put("badgeSetNum", "");
        map4.put("priority", "");
        map4.put("autoCancel", 1);
        map4.put("visibility", "");
        map4.put("channelId", "");
        HashMap<String, Object> map5 = new HashMap<>(3);
        f4239g = map5;
        map5.put("acn", "");
        map5.put("intentUri", "");
        map5.put("url", "");
        CREATOR = new b();
    }

    public d(Bundle bundle) {
        JSONObject jSONObject;
        Bundle bundle2 = new Bundle();
        try {
            jSONObject = new JSONObject(AbstractC0635c.g(bundle.getByteArray("message_body")));
        } catch (JSONException unused) {
            HMSLog.w("RemoteMessage", "JSONException:parse message body failed.");
            jSONObject = null;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject != null ? jSONObject.optJSONObject("msgContent") : null;
        String strB = L8.a.b(jSONObjectOptJSONObject, "data", null);
        bundle2.putString("analyticInfo", L8.a.b(jSONObjectOptJSONObject, "analyticInfo", null));
        bundle2.putString("device_token", bundle.getString("device_token"));
        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optJSONObject("psContent") : null;
        JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optJSONObject("notifyDetail") : null;
        JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optJSONObject("param") : null;
        if (bundle.getInt("inputType") == 1 && (jSONObjectOptJSONObject == null || (TextUtils.isEmpty(strB) && jSONObjectOptJSONObject2 == null))) {
            bundle2.putString("data", AbstractC0635c.g(bundle.getByteArray("message_body")));
        } else {
            String string = bundle.getString("to");
            String string2 = bundle.getString("message_type");
            String strB2 = L8.a.b(jSONObjectOptJSONObject, "msgId", null);
            bundle2.putString("to", string);
            bundle2.putString("data", strB);
            bundle2.putString("msgId", strB2);
            bundle2.putString("message_type", string2);
            L8.a.c(jSONObject, bundle2, f4235c);
            Bundle bundle3 = new Bundle();
            L8.a.c(jSONObjectOptJSONObject2, bundle3, f4236d);
            L8.a.c(jSONObjectOptJSONObject3, bundle3, f4237e);
            L8.a.c(jSONObject, bundle3, f4238f);
            L8.a.c(jSONObjectOptJSONObject4, bundle3, f4239g);
            bundle3.putInt("notifyId", L8.a.a(jSONObjectOptJSONObject, "notifyId", 0));
            bundle2.putBundle("notification", bundle3);
        }
        this.f4240a = bundle2;
    }

    public d(Parcel parcel) {
        this.f4240a = parcel.readBundle();
        this.f4241b = (a) parcel.readSerializable();
    }

    public final HashMap a() {
        HashMap map = new HashMap();
        String string = this.f4240a.getString("data");
        if (string != null && !string.trim().isEmpty()) {
            try {
                JSONObject jSONObject = new JSONObject(string);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String strValueOf = String.valueOf(itKeys.next());
                    map.put(strValueOf, String.valueOf(jSONObject.get(strValueOf)));
                }
            } catch (JSONException unused) {
                HMSLog.w("RemoteMessage", "JSONException: get data from map failed");
            }
        }
        return map;
    }

    public final long b() {
        try {
            String string = this.f4240a.getString("sendTime");
            if (TextUtils.isEmpty(string)) {
                return 0L;
            }
            return Long.parseLong(string);
        } catch (NumberFormatException unused) {
            HMSLog.w("RemoteMessage", "NumberFormatException: get sendTime error.");
            return 0L;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeBundle(this.f4240a);
        parcel.writeSerializable(this.f4241b);
    }
}
