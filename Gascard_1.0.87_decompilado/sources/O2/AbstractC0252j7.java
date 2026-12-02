package O2;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import io.sentry.rrweb.RRWebEvent;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O2.j7, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0252j7 {
    /* JADX WARN: Type inference failed for: r2v0, types: [Y.f, Y.k] */
    public static O3.w a(Map map) {
        Object obj = map.get("message");
        Objects.requireNonNull(obj);
        Map map2 = (Map) obj;
        Object obj2 = map2.get("to");
        Objects.requireNonNull(obj2);
        String str = (String) obj2;
        Bundle bundle = new Bundle();
        ?? kVar = new Y.k(0);
        if (!TextUtils.isEmpty(str)) {
            bundle.putString("google.to", str);
            String str2 = (String) map2.get("collapseKey");
            String str3 = (String) map2.get("messageId");
            String str4 = (String) map2.get("messageType");
            Integer num = (Integer) map2.get("ttl");
            Map map3 = (Map) map2.get("data");
            if (str2 != null) {
                bundle.putString("collapse_key", str2);
            }
            if (str4 != null) {
                bundle.putString("message_type", str4);
            }
            if (str3 != null) {
                bundle.putString("google.message_id", str3);
            }
            if (num != null) {
                bundle.putString("google.ttl", String.valueOf(num.intValue()));
            }
            if (map3 != null) {
                kVar.clear();
                kVar.putAll(map3);
            }
            Bundle bundle2 = new Bundle();
            Iterator it = ((Y.a) kVar.entrySet()).iterator();
            while (true) {
                Y.d dVar = (Y.d) it;
                if (dVar.hasNext()) {
                    dVar.next();
                    Y.d dVar2 = dVar;
                    bundle2.putString((String) dVar2.getKey(), (String) dVar2.getValue());
                } else {
                    bundle2.putAll(bundle);
                    bundle.remove("from");
                    return new O3.w(bundle2);
                }
            }
        } else {
            throw new IllegalArgumentException("Invalid to: ".concat(str));
        }
    }

    public static HashMap b(O3.w wVar) {
        int parseInt;
        long parseLong;
        Uri uri;
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        String string = wVar.f3280H.getString("collapse_key");
        Bundle bundle = wVar.f3280H;
        if (string != null) {
            hashMap.put("collapseKey", bundle.getString("collapse_key"));
        }
        if (bundle.getString("from") != null) {
            hashMap.put("from", bundle.getString("from"));
        }
        if (bundle.getString("google.to") != null) {
            hashMap.put("to", bundle.getString("google.to"));
        }
        if (wVar.c() != null) {
            hashMap.put("messageId", wVar.c());
        }
        if (bundle.getString("message_type") != null) {
            hashMap.put("messageType", bundle.getString("message_type"));
        }
        if (!((Y.k) wVar.b()).isEmpty()) {
            for (Map.Entry entry : ((Y.f) wVar.b()).entrySet()) {
                hashMap2.put((String) entry.getKey(), entry.getValue());
            }
        }
        hashMap.put("data", hashMap2);
        Object obj = bundle.get("google.ttl");
        if (obj instanceof Integer) {
            parseInt = ((Integer) obj).intValue();
        } else {
            if (obj instanceof String) {
                try {
                    parseInt = Integer.parseInt((String) obj);
                } catch (NumberFormatException unused) {
                    Log.w("FirebaseMessaging", "Invalid TTL: " + obj);
                }
            }
            parseInt = 0;
        }
        hashMap.put("ttl", Integer.valueOf(parseInt));
        Object obj2 = bundle.get("google.sent_time");
        if (obj2 instanceof Long) {
            parseLong = ((Long) obj2).longValue();
        } else {
            if (obj2 instanceof String) {
                try {
                    parseLong = Long.parseLong((String) obj2);
                } catch (NumberFormatException unused2) {
                    Log.w("FirebaseMessaging", "Invalid sent time: " + obj2);
                }
            }
            parseLong = 0;
        }
        hashMap.put("sentTime", Long.valueOf(parseLong));
        if (wVar.d() != null) {
            O3.v d6 = wVar.d();
            HashMap hashMap3 = new HashMap();
            HashMap hashMap4 = new HashMap();
            String str = d6.f3263a;
            String str2 = d6.f3270h;
            if (str != null) {
                hashMap3.put("title", str);
            }
            String str3 = d6.f3264b;
            if (str3 != null) {
                hashMap3.put("titleLocKey", str3);
            }
            String[] strArr = d6.f3265c;
            if (strArr != null) {
                hashMap3.put("titleLocArgs", Arrays.asList(strArr));
            }
            String str4 = d6.f3266d;
            if (str4 != null) {
                hashMap3.put("body", str4);
            }
            String str5 = d6.f3267e;
            if (str5 != null) {
                hashMap3.put("bodyLocKey", str5);
            }
            String[] strArr2 = d6.f3268f;
            if (strArr2 != null) {
                hashMap3.put("bodyLocArgs", Arrays.asList(strArr2));
            }
            String str6 = d6.f3274m;
            if (str6 != null) {
                hashMap4.put("channelId", str6);
            }
            String str7 = d6.f3273l;
            if (str7 != null) {
                hashMap4.put("clickAction", str7);
            }
            String str8 = d6.f3272k;
            if (str8 != null) {
                hashMap4.put("color", str8);
            }
            String str9 = d6.f3269g;
            if (str9 != null) {
                hashMap4.put("smallIcon", str9);
            }
            Uri uri2 = null;
            if (str2 != null) {
                uri = Uri.parse(str2);
            } else {
                uri = null;
            }
            if (uri != null) {
                if (str2 != null) {
                    uri2 = Uri.parse(str2);
                }
                hashMap4.put("imageUrl", uri2.toString());
            }
            Uri uri3 = d6.f3275n;
            if (uri3 != null) {
                hashMap4.put("link", uri3.toString());
            }
            Integer num = d6.f3279r;
            if (num != null) {
                hashMap4.put("count", num);
            }
            Integer num2 = d6.f3277p;
            if (num2 != null) {
                hashMap4.put("priority", num2);
            }
            String str10 = d6.f3271i;
            if (str10 != null) {
                hashMap4.put("sound", str10);
            }
            String str11 = d6.f3276o;
            if (str11 != null) {
                hashMap4.put("ticker", str11);
            }
            Integer num3 = d6.f3278q;
            if (num3 != null) {
                hashMap4.put("visibility", num3);
            }
            String str12 = d6.j;
            if (str12 != null) {
                hashMap4.put(RRWebEvent.JsonKeys.TAG, str12);
            }
            hashMap3.put("android", hashMap4);
            hashMap.put("notification", hashMap3);
        }
        return hashMap;
    }
}
