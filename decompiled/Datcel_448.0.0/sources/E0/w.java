package E0;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.util.Collections;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import r2.AbstractC1192f;

/* loaded from: classes.dex */
public final class w {

    /* renamed from: a, reason: collision with root package name */
    public long f2008a;

    /* renamed from: b, reason: collision with root package name */
    public long f2009b;

    /* renamed from: c, reason: collision with root package name */
    public Serializable f2010c;

    public w(long j9, long j10, String str) {
        com.google.android.gms.common.internal.D.d(str);
        this.f2010c = str;
        this.f2009b = j9;
        this.f2008a = j10;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0063 A[Catch: UnsupportedEncodingException -> 0x0066, TRY_LEAVE, TryCatch #0 {UnsupportedEncodingException -> 0x0066, blocks: (B:16:0x0023, B:20:0x0063, B:28:0x0047, B:30:0x005c, B:31:0x005f, B:23:0x0038, B:25:0x0041), top: B:15:0x0023, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static w a(String str) {
        Map map;
        JSONObject jSONObject;
        com.google.android.gms.common.internal.D.g(str);
        com.google.android.gms.common.internal.D.d(str);
        String[] split = str.split("\\.", -1);
        if (split.length < 2) {
            Log.e("FirebaseAppCheck", "Invalid token (too few subsections):\n".concat(str), null);
            map = Collections.EMPTY_MAP;
        } else {
            try {
                String str2 = new String(Base64.decode(split[1], 11), "UTF-8");
                if (!TextUtils.isEmpty(str2)) {
                    try {
                        jSONObject = new JSONObject(str2);
                    } catch (Exception e9) {
                        String str3 = "Failed to parse JSONObject into Map:\n" + e9;
                        if (Log.isLoggable("FirebaseAppCheck", 3)) {
                            Log.d("FirebaseAppCheck", str3, null);
                        }
                        map = Collections.EMPTY_MAP;
                    }
                    if (jSONObject != JSONObject.NULL) {
                        map = AbstractC1192f.t(jSONObject);
                        if (map == null) {
                            map = Collections.EMPTY_MAP;
                        }
                    }
                }
                map = null;
                if (map == null) {
                }
            } catch (UnsupportedEncodingException e10) {
                Log.e("FirebaseAppCheck", "Unable to decode token (charset unknown):\n" + e10, null);
                map = Collections.EMPTY_MAP;
            }
        }
        com.google.android.gms.common.internal.D.g(map);
        com.google.android.gms.common.internal.D.d("iat");
        Integer num = (Integer) map.get("iat");
        long longValue = num == null ? 0L : num.longValue();
        com.google.android.gms.common.internal.D.d("exp");
        Integer num2 = (Integer) map.get("exp");
        return new w(((num2 != null ? num2.longValue() : 0L) - longValue) * 1000, longValue * 1000, str);
    }

    public static w b(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            return new w(jSONObject.getLong("expiresIn"), jSONObject.getLong("receivedAt"), jSONObject.getString("token"));
        } catch (JSONException e9) {
            Log.e("E0.w", "Could not deserialize token: " + e9.getMessage());
            return null;
        }
    }

    public void c(Exception exc) {
        boolean z8;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (((Exception) this.f2010c) == null) {
            this.f2010c = exc;
        }
        if (this.f2008a == -9223372036854775807L) {
            synchronized (A.f1790n0) {
                z8 = A.f1792p0 > 0;
            }
            if (!z8) {
                this.f2008a = 200 + elapsedRealtime;
            }
        }
        long j9 = this.f2008a;
        if (j9 == -9223372036854775807L || elapsedRealtime < j9) {
            this.f2009b = elapsedRealtime + 50;
            return;
        }
        Exception exc2 = (Exception) this.f2010c;
        if (exc2 != exc) {
            exc2.addSuppressed(exc);
        }
        Exception exc3 = (Exception) this.f2010c;
        this.f2010c = null;
        this.f2008a = -9223372036854775807L;
        this.f2009b = -9223372036854775807L;
        throw exc3;
    }

    public w() {
        this.f2008a = -9223372036854775807L;
        this.f2009b = -9223372036854775807L;
    }
}
