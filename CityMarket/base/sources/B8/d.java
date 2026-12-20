package B8;

import android.text.TextUtils;
import com.huawei.hms.api.ConnectionResult;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.StringUtils;
import java.nio.ByteBuffer;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<String, List<String>> f529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f530b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f531c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f532d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f533e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f534f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f535g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f536h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f537i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f538j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f539k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f540l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Exception f541m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f542n;

    /* JADX WARN: Code duplicated, block: B:76:0x0166  */
    public d(int i10, Map<String, List<String>> map, byte[] bArr, long j10) {
        String str;
        int i11;
        this.f536h = 2;
        int i12 = ConnectionResult.RESOLUTION_REQUIRED;
        this.f537i = ConnectionResult.RESOLUTION_REQUIRED;
        this.f538j = "";
        long j11 = 0;
        this.f539k = 0L;
        this.f540l = "";
        this.f531c = i10;
        this.f529a = map;
        this.f530b = ByteBuffer.wrap(bArr).array();
        this.f532d = j10;
        int i13 = 0;
        if (c() || this.f531c == 503 || b()) {
            HashMap map2 = new HashMap(16);
            if (map == null || map.size() <= 0) {
                Logger.v("d", "parseRespHeaders {respHeaders == null} or {respHeaders.size() <= 0}");
            } else {
                for (Map.Entry<String, List<String>> entry : map.entrySet()) {
                    String key = entry.getKey();
                    Iterator<String> it = entry.getValue().iterator();
                    while (it.hasNext()) {
                        map2.put(key, it.next());
                    }
                }
            }
            if (map2.size() <= 0) {
                Logger.w("d", "parseHeader {headers.size() <= 0}");
            } else {
                try {
                    if (c() || b()) {
                        a(map2);
                        if (map2.containsKey("ETag")) {
                            String str2 = (String) map2.get("ETag");
                            if (TextUtils.isEmpty(str2)) {
                                str = "The Response Heads Etag is Empty";
                            } else {
                                Logger.i("d", "success get Etag from server");
                                this.f540l = str2;
                            }
                        } else {
                            str = "Response Heads has not Etag";
                        }
                        Logger.i("d", str);
                    }
                    if (this.f531c == 503) {
                        if (map2.containsKey("Retry-After")) {
                            String str3 = (String) map2.get("Retry-After");
                            if (!TextUtils.isEmpty(str3)) {
                                try {
                                    j11 = Long.parseLong(str3);
                                } catch (NumberFormatException e10) {
                                    Logger.w("d", "getRetryAfter addHeadersToResult NumberFormatException", e10);
                                }
                            }
                        }
                        long j12 = j11 * 1000;
                        Logger.v("d", "convert retry-afterTime{%s}", Long.valueOf(j12));
                        this.f539k = j12;
                    }
                } catch (JSONException e11) {
                    Logger.w("d", "parseHeader catch JSONException: %s", StringUtils.anonymizeMessage(e11.getMessage()));
                }
            }
        }
        if (b()) {
            Logger.i("d", "GRSSDK get httpcode{304} not any changed.");
            this.f536h = 1;
            return;
        }
        if (c()) {
            try {
                JSONObject jSONObject = new JSONObject(StringUtils.byte2Str(this.f530b));
                if (jSONObject.has("isSuccess")) {
                    if (jSONObject.getInt("isSuccess") == 1) {
                        i11 = 1;
                    } else {
                        i11 = 2;
                    }
                } else if (!jSONObject.has("resultCode")) {
                    Logger.e("d", "sth. wrong because server errorcode's key.");
                    i11 = -1;
                } else if (jSONObject.getInt("resultCode") == 0) {
                    i11 = 1;
                } else {
                    i11 = 2;
                }
                if (i11 == 1 || !jSONObject.has("services")) {
                    i13 = i11;
                }
                this.f536h = i13;
                if (i13 != 1 && i13 != 0) {
                    this.f537i = jSONObject.has("errorCode") ? jSONObject.getInt("errorCode") : i12;
                    if (jSONObject.has("errorDesc")) {
                        jSONObject.getString("errorDesc");
                        return;
                    }
                    return;
                }
                this.f535g = jSONObject.has("services") ? jSONObject.getJSONObject("services").toString() : "";
                if (jSONObject.has("errorList")) {
                    jSONObject.getJSONObject("errorList").toString();
                    return;
                }
                return;
            } catch (JSONException e12) {
                Logger.w("d", "GrsResponse GrsResponse(String result) JSONException: %s", StringUtils.anonymizeMessage(e12.getMessage()));
            }
        } else {
            Logger.i("d", "GRSSDK parse server body all failed.");
        }
        this.f536h = 2;
    }

    public d(Exception exc, long j10) {
        this.f531c = 0;
        this.f536h = 2;
        this.f537i = ConnectionResult.RESOLUTION_REQUIRED;
        this.f538j = "";
        this.f539k = 0L;
        this.f540l = "";
        this.f541m = exc;
        this.f532d = j10;
    }

    public final void a(HashMap map) {
        long time;
        if (map.containsKey("Cache-Control")) {
            String str = (String) map.get("Cache-Control");
            if (TextUtils.isEmpty(str) || !str.contains("max-age=")) {
                time = 0;
            } else {
                try {
                    time = Long.parseLong(str.substring(str.indexOf("max-age=") + 8));
                    try {
                        Logger.v("d", "Cache-Control value{%s}", Long.valueOf(time));
                    } catch (NumberFormatException e10) {
                        e = e10;
                        Logger.w("d", "getExpireTime addHeadersToResult NumberFormatException", e);
                    }
                } catch (NumberFormatException e11) {
                    e = e11;
                    time = 0;
                }
            }
        } else {
            if (map.containsKey("Expires")) {
                String str2 = (String) map.get("Expires");
                Logger.v("d", "expires is{%s}", str2);
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, d MMM yyyy HH:mm:ss 'GMT'", Locale.ROOT);
                String str3 = map.containsKey("Date") ? (String) map.get("Date") : null;
                try {
                    time = (simpleDateFormat.parse(str2).getTime() - (TextUtils.isEmpty(str3) ? new Date() : simpleDateFormat.parse(str3)).getTime()) / 1000;
                } catch (ParseException e12) {
                    Logger.w("d", "getExpireTime ParseException.", e12);
                    time = 0;
                }
            } else {
                Logger.i("d", "response headers neither contains Cache-Control nor Expires.");
            }
            time = 0;
        }
        if (time <= 0 || time > 2592000) {
            time = 86400;
        }
        long j10 = time * 1000;
        Logger.i("d", "convert expireTime{%s}", Long.valueOf(j10));
        this.f538j = String.valueOf(System.currentTimeMillis() + j10);
    }

    public final boolean b() {
        return this.f531c == 304;
    }

    public final boolean c() {
        return this.f531c == 200;
    }
}
