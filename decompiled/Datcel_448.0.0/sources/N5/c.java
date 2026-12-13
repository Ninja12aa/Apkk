package N5;

import Q4.i;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.internal.D;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.storage.j;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.SocketException;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.tika.metadata.HttpHeaders;
import org.apache.tika.utils.StringUtils;
import org.json.JSONException;
import org.json.JSONObject;
import s3.k;

/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: k, reason: collision with root package name */
    public static final Uri f4751k = Uri.parse("https://firebasestorage.googleapis.com/v0");
    public static final i4.e l = new i4.e(17);

    /* renamed from: a, reason: collision with root package name */
    public Exception f4752a;

    /* renamed from: b, reason: collision with root package name */
    public final k f4753b;

    /* renamed from: c, reason: collision with root package name */
    public final Context f4754c;

    /* renamed from: d, reason: collision with root package name */
    public Map f4755d;

    /* renamed from: e, reason: collision with root package name */
    public int f4756e;

    /* renamed from: f, reason: collision with root package name */
    public String f4757f;

    /* renamed from: g, reason: collision with root package name */
    public int f4758g;

    /* renamed from: h, reason: collision with root package name */
    public InputStream f4759h;

    /* renamed from: i, reason: collision with root package name */
    public HttpURLConnection f4760i;

    /* renamed from: j, reason: collision with root package name */
    public final HashMap f4761j = new HashMap();

    public c(k kVar, i iVar) {
        D.g(iVar);
        this.f4753b = kVar;
        iVar.b();
        this.f4754c = iVar.f5448a;
        iVar.b();
        q("x-firebase-gmpid", iVar.f5450c.f5459b);
    }

    public final void a(TaskCompletionSource taskCompletionSource, Object obj) {
        Exception exc = this.f4752a;
        if (l() && exc == null) {
            taskCompletionSource.setResult(obj);
        } else {
            taskCompletionSource.setException(j.b(exc, this.f4756e));
        }
    }

    public final void b(HttpURLConnection httpURLConnection, String str, String str2) {
        byte[] f9;
        int g2;
        D.g(httpURLConnection);
        if (TextUtils.isEmpty(str)) {
            Log.w("NetworkRequest", "no auth token for request");
        } else {
            httpURLConnection.setRequestProperty("Authorization", "Firebase " + str);
        }
        if (TextUtils.isEmpty(str2)) {
            Log.w("NetworkRequest", "No App Check token for request.");
        } else {
            httpURLConnection.setRequestProperty("x-firebase-appcheck", str2);
        }
        httpURLConnection.setRequestProperty("X-Firebase-Storage-Version", "Android/21.0.2");
        for (Map.Entry entry : this.f4761j.entrySet()) {
            httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        JSONObject e9 = e();
        if (e9 != null) {
            f9 = e9.toString().getBytes("UTF-8");
            g2 = f9.length;
        } else {
            f9 = f();
            g2 = g();
            if (g2 == 0 && f9 != null) {
                g2 = f9.length;
            }
        }
        if (f9 == null || f9.length <= 0) {
            httpURLConnection.setRequestProperty(HttpHeaders.CONTENT_LENGTH, "0");
        } else {
            if (e9 != null) {
                httpURLConnection.setRequestProperty(HttpHeaders.CONTENT_TYPE, "application/json");
            }
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setRequestProperty(HttpHeaders.CONTENT_LENGTH, Integer.toString(g2));
        }
        httpURLConnection.setUseCaches(false);
        httpURLConnection.setDoInput(true);
        if (f9 == null || f9.length <= 0) {
            return;
        }
        OutputStream outputStream = httpURLConnection.getOutputStream();
        if (outputStream == null) {
            Log.e("NetworkRequest", "Unable to write to the http request!");
            return;
        }
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(outputStream);
        try {
            bufferedOutputStream.write(f9, 0, g2);
        } finally {
            bufferedOutputStream.close();
        }
    }

    public final HttpURLConnection c() {
        Uri k2 = k();
        Map h9 = h();
        if (h9 != null) {
            Uri.Builder buildUpon = k2.buildUpon();
            for (Map.Entry entry : h9.entrySet()) {
                buildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
            }
            k2 = buildUpon.build();
        }
        URL url = new URL(k2.toString());
        l.getClass();
        return (HttpURLConnection) url.openConnection();
    }

    public abstract String d();

    public JSONObject e() {
        return null;
    }

    public byte[] f() {
        return null;
    }

    public int g() {
        return 0;
    }

    public Map h() {
        return null;
    }

    public final JSONObject i() {
        if (TextUtils.isEmpty(this.f4757f)) {
            return new JSONObject();
        }
        try {
            return new JSONObject(this.f4757f);
        } catch (JSONException e9) {
            Log.e("NetworkRequest", "error parsing result into JSON:" + this.f4757f, e9);
            return new JSONObject();
        }
    }

    public final String j(String str) {
        List list;
        Map map = this.f4755d;
        if (map == null || (list = (List) map.get(str)) == null || list.size() <= 0) {
            return null;
        }
        return (String) list.get(0);
    }

    public Uri k() {
        return (Uri) this.f4753b.f16022c;
    }

    public final boolean l() {
        int i9 = this.f4756e;
        return i9 >= 200 && i9 < 300;
    }

    public final void m(InputStream inputStream) {
        StringBuilder sb = new StringBuilder();
        if (inputStream != null) {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, "UTF-8"));
            while (true) {
                try {
                    String readLine = bufferedReader.readLine();
                    if (readLine == null) {
                        break;
                    } else {
                        sb.append(readLine);
                    }
                } finally {
                    bufferedReader.close();
                }
            }
        }
        this.f4757f = sb.toString();
        if (l()) {
            return;
        }
        this.f4752a = new IOException(this.f4757f);
    }

    public final void n(Context context, String str, String str2) {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
            this.f4752a = new SocketException("Network subsystem is unavailable");
            this.f4756e = -2;
            return;
        }
        p(str, str2);
        try {
            if (l()) {
                m(this.f4759h);
            } else {
                m(this.f4759h);
            }
        } catch (IOException e9) {
            Log.w("NetworkRequest", "error sending network request " + d() + StringUtils.SPACE + k(), e9);
            this.f4752a = e9;
            this.f4756e = -2;
        }
        o();
    }

    public final void o() {
        HttpURLConnection httpURLConnection = this.f4760i;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
    }

    public final void p(String str, String str2) {
        if (this.f4752a != null) {
            this.f4756e = -1;
            return;
        }
        if (Log.isLoggable("NetworkRequest", 3)) {
            Log.d("NetworkRequest", "sending network request " + d() + StringUtils.SPACE + k());
        }
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.f4754c.getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
            this.f4756e = -2;
            this.f4752a = new SocketException("Network subsystem is unavailable");
            return;
        }
        try {
            HttpURLConnection c3 = c();
            this.f4760i = c3;
            c3.setRequestMethod(d());
            b(this.f4760i, str, str2);
            HttpURLConnection httpURLConnection = this.f4760i;
            D.g(httpURLConnection);
            this.f4756e = httpURLConnection.getResponseCode();
            this.f4755d = httpURLConnection.getHeaderFields();
            this.f4758g = httpURLConnection.getContentLength();
            if (l()) {
                this.f4759h = httpURLConnection.getInputStream();
            } else {
                this.f4759h = httpURLConnection.getErrorStream();
            }
            if (Log.isLoggable("NetworkRequest", 3)) {
                Log.d("NetworkRequest", "network request result " + this.f4756e);
            }
        } catch (IOException e9) {
            Log.w("NetworkRequest", "error sending network request " + d() + StringUtils.SPACE + k(), e9);
            this.f4752a = e9;
            this.f4756e = -2;
        }
    }

    public final void q(String str, String str2) {
        this.f4761j.put(str, str2);
    }
}
