package y3;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.util.Pair;
import com.google.common.net.HttpHeaders;
import com.google.firebase.messaging.Constants;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.CookieManager;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.URLDecoder;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.commons.io.IOUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import va.b0;
import va.s;

/* loaded from: classes.dex */
class z1 implements u3.l {

    /* renamed from: a, reason: collision with root package name */
    private final Context f36420a;

    /* renamed from: b, reason: collision with root package name */
    private final e3.z f36421b;

    /* renamed from: c, reason: collision with root package name */
    private final b4.c f36422c;

    /* renamed from: d, reason: collision with root package name */
    private va.z f36423d = null;

    /* renamed from: e, reason: collision with root package name */
    private boolean f36424e = false;

    /* renamed from: f, reason: collision with root package name */
    private boolean f36425f = false;

    public z1(Context context, e3.z zVar) {
        this.f36420a = context;
        this.f36421b = zVar;
        this.f36422c = new b4.c(zVar);
    }

    private boolean A(String str) {
        if (str == null) {
            throw new IllegalArgumentException("Url cannot be null");
        }
        if (!d()) {
            return false;
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        httpURLConnection.setConnectTimeout(4000);
        httpURLConnection.setReadTimeout(4000);
        try {
            httpURLConnection.connect();
            httpURLConnection.disconnect();
            return true;
        } catch (Throwable th) {
            httpURLConnection.disconnect();
            throw th;
        }
    }

    private u3.f0 B(String str) {
        InputStream inputStream;
        b0.a k10 = b4.c.k(str);
        k10.d();
        u3.f0 D = D(k10, false);
        if (D != null && (inputStream = D.f34451c) != null) {
            inputStream.close();
        }
        return D;
    }

    private u3.f0 C(va.z zVar, b0.a aVar, boolean z10, boolean z11) {
        m0.e(aVar);
        m0.d(aVar);
        va.b0 b10 = aVar.b();
        i2.f.b();
        b4.a.g(b10);
        va.d0 d0Var = null;
        try {
            try {
                d0Var = F(zVar, b10);
                b4.a.i(b10, d0Var);
                u3.f0 O = O(b10, d0Var, z10);
                if (!z11 && P(O.f34453e)) {
                    return C(zVar, aVar, z10, true);
                }
                if (d0Var != null && z10) {
                    d0Var.close();
                }
                return O;
            } catch (IOException e10) {
                b4.a.f(b10, e10);
                throw e10;
            }
        } finally {
            if (d0Var != null && z10) {
                d0Var.close();
            }
        }
    }

    private u3.f0 D(b0.a aVar, boolean z10) {
        return C(J(), aVar, z10, false);
    }

    private va.d0 E(va.z zVar, va.b0 b0Var) {
        return zVar.a(b0Var).execute();
    }

    private va.d0 F(va.z zVar, va.b0 b0Var) {
        if (l3.a.m(this.f36421b, b0Var.j().toString())) {
            return E(zVar, b0Var);
        }
        if (this.f36424e) {
            if (!this.f36425f) {
                synchronized (this) {
                    try {
                        wait();
                    } catch (InterruptedException unused) {
                    }
                }
            }
            return E(zVar, b0Var);
        }
        this.f36424e = true;
        try {
            va.d0 E = E(zVar, b0Var);
            this.f36425f = true;
            synchronized (this) {
                notifyAll();
            }
            return E;
        } catch (Throwable th) {
            this.f36425f = true;
            synchronized (this) {
                notifyAll();
                throw th;
            }
        }
    }

    private o0 G(String str, Date date, boolean z10) {
        return H(str, date, z10, false);
    }

    private o0 H(String str, Date date, boolean z10, boolean z11) {
        return !b4.c.m(str) ? b4.f.g(1, "Invalid URI passed for RequestBuilder") : I(b4.c.k(str), date, z10, z11);
    }

    private o0 I(b0.a aVar, Date date, boolean z10, boolean z11) {
        m0.e(aVar);
        m0.d(aVar);
        if (date != null) {
            aVar.a(HttpHeaders.IF_MODIFIED_SINCE, o2.N(date));
        }
        va.b0 b10 = aVar.b();
        b4.a.g(b10);
        try {
            va.d0 F = F(J(), b10);
            try {
                i2.f.b();
                b4.a.i(b10, F);
                b4.f fVar = new b4.f(b10, F, z10);
                if (z11 || !P(fVar.b())) {
                    if (F != null) {
                        F.close();
                    }
                    return fVar;
                }
                o0 I = I(aVar, date, z10, true);
                if (F != null) {
                    F.close();
                }
                return I;
            } finally {
            }
        } catch (IOException e10) {
            b4.a.f(b10, e10);
            return b4.f.h(e10);
        }
    }

    private synchronized va.z J() {
        try {
            if (this.f36423d == null) {
                this.f36423d = this.f36422c.g();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f36423d;
    }

    private InputStream K(String str) {
        try {
            return new URL(str).openConnection().getInputStream();
        } catch (IOException e10) {
            u3.g0.f34465j.w(e10);
            return null;
        }
    }

    private u3.f0 M(String str, JSONObject jSONObject) {
        b0.a k10 = b4.c.k(str);
        k10.k(b4.c.j(jSONObject.toString()));
        return D(k10, true);
    }

    private static void N(u3.f0 f0Var, String str) {
        boolean z10;
        int indexOf;
        int indexOf2 = str.indexOf("\"Encoded:User:");
        if (indexOf2 == -1) {
            indexOf2 = str.indexOf("\"User:");
            z10 = false;
        } else {
            z10 = true;
        }
        if (indexOf2 <= 0 || (indexOf = str.indexOf("\"", indexOf2 + 1)) <= indexOf2) {
            return;
        }
        String substring = str.substring(indexOf2 + 6, indexOf);
        if (z10) {
            try {
                substring = URLDecoder.decode(str.substring(indexOf2 + 14, indexOf), "UTF-8");
            } catch (UnsupportedEncodingException unused) {
            }
        }
        f0Var.f34455g += substring + " ";
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:57:0x0033 -> B:10:0x0038). Please report as a decompilation issue!!! */
    private static u3.f0 O(va.b0 b0Var, va.d0 d0Var, boolean z10) {
        u3.f0 f0Var = new u3.f0();
        int e10 = d0Var.e();
        f0Var.f34449a = e10;
        if (e10 == 401 || e10 == 403 || e10 == 202) {
            Pair c10 = b4.g.c(b0Var, d0Var);
            f0Var.f34453e = ((Integer) c10.first).intValue();
            f0Var.f34454f = (String) c10.second;
            return f0Var;
        }
        try {
            if (z10) {
                f0Var.f34450b = d0Var.a().f();
            } else {
                f0Var.f34451c = d0Var.a().a();
            }
        } catch (IOException e11) {
            u3.g0.f34465j.w(e11);
        }
        try {
            String str = "";
            if (!f0Var.b()) {
                String str2 = f0Var.f34450b;
                if (z10) {
                    str = str2;
                } else {
                    try {
                        str = IOUtils.toString(f0Var.f34451c);
                    } catch (IOException unused) {
                    }
                }
                String str3 = null;
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    f0Var.f34452d = new p5.b(jSONObject);
                    JSONObject optJSONObject = jSONObject.optJSONObject(Constants.IPC_BUNDLE_KEY_SEND_ERROR);
                    if (optJSONObject != null) {
                        str3 = optJSONObject.getString("message");
                    }
                } catch (JSONException unused2) {
                }
                int e12 = d0Var.e();
                if (str3 == null || e12 >= 500) {
                    if (str3 != null) {
                        u3.g0.f34465j.c(str3);
                    }
                    str3 = u3.g0.f34473r.n(i2.w.f29160a, String.valueOf(e12) + " - " + d0Var.n());
                }
                f0Var.f34454f = str3;
            } else if (z10 && f0Var.f34449a != 204) {
                if (u3.g0.f34473r.i(f0Var.f34450b)) {
                    f0Var.f34452d = new p5.b(new JSONObject(f0Var.f34450b));
                }
                String h10 = d0Var.h(HttpHeaders.WARNING);
                if (h10 != null && h10.length() > 0) {
                    f0Var.f34455g = "";
                    N(f0Var, h10);
                }
            }
            return f0Var;
        } catch (JSONException e13) {
            u3.g0.f34465j.w(e13);
            return new u3.f0(e13);
        }
    }

    private boolean P(int i10) {
        if (i10 == 3) {
            return this.f36421b.A().C();
        }
        return false;
    }

    public JSONArray L(String str, HashMap hashMap) {
        b0.a k10 = b4.c.k(str);
        if (hashMap != null) {
            m0.a(k10, hashMap);
        }
        o0 I = I(k10, null, false, false);
        if (!I.c() || I.getData().length() == 0) {
            return null;
        }
        return I.getData();
    }

    public u3.f0 Q(String str, InputStream inputStream, String str2, long j10, String str3, n0 n0Var) {
        b4.d dVar = new b4.d(inputStream, j10, va.y.f(str3), n0Var);
        u3.g0.f34465j.b("uploadInputStreamToServer, setContentType: " + str3);
        b0.a k10 = b4.c.k(str);
        m0.d(k10);
        m0.e(k10);
        m0.b(k10, str2, this.f36420a);
        k10.j(dVar);
        va.b0 b10 = k10.b();
        b4.a.g(b10);
        try {
            va.d0 F = F(J(), b10);
            try {
                i2.f.b();
                b4.a.i(b10, F);
                u3.f0 O = O(b10, F, true);
                if (F != null) {
                    F.close();
                }
                return O;
            } catch (Throwable th) {
                if (F != null) {
                    try {
                        F.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (IOException e10) {
            b4.a.f(b10, e10);
            return new u3.f0(e10);
        } finally {
            IOUtils.closeQuietly(inputStream);
        }
    }

    @Override // u3.l
    public u3.f0 a(String str, File file, n0 n0Var) {
        return Q(str, new FileInputStream(file), file.getAbsolutePath(), file.length(), n5.f.j(file), n0Var);
    }

    @Override // u3.l
    public o0 b(String str, List list) {
        return G(this.f36421b.f27247h.q(str, list), null, false);
    }

    @Override // u3.l
    public boolean c(String str) {
        try {
            return A(str);
        } catch (IOException e10) {
            u3.g0.f34465j.b("Exception during ServiceHelper.isReachable: " + e10);
            return false;
        }
    }

    @Override // u3.l
    public boolean d() {
        return u() > 0;
    }

    @Override // u3.l
    public boolean e(String str, String str2) {
        try {
            String b10 = new u3.h0(str2).b();
            JSONObject p10 = u3.g0.f34461f.p(b10);
            if (p10 == null) {
                u3.g0.f34465j.c(String.format("Error while downloading appid.json from server. from '%s'.", b10));
                return false;
            }
            if (p10.getString("id").equalsIgnoreCase(str)) {
                return true;
            }
            u3.g0.f34465j.c("AppId names don't match.");
            return false;
        } catch (JSONException unused) {
            u3.g0.f34465j.c("Error while parsing the appid.json.");
            return false;
        }
    }

    @Override // u3.l
    public u3.f0 f(String str, List list, t3.b bVar) {
        try {
            return s(this.f36421b.f27247h.q(str, list), ((p5.b) bVar).o());
        } catch (IOException e10) {
            return new u3.f0(e10);
        }
    }

    @Override // u3.l
    public void g(Context context) {
        e3.z zVar = this.f36421b;
        String c10 = zVar.f27247h.c(zVar.e());
        u3.g0.f34465j.b(String.format("Downloading '%s'.", c10));
        InputStream K = K(c10);
        if (K == null) {
            String c11 = this.f36421b.f27247h.c("app");
            u3.g0.f34465j.b(String.format("Downloading '%s'.", c11));
            K = K(c11);
        }
        if (K == null) {
            return;
        }
        try {
            new y2(context, this.f36421b).f(K);
        } finally {
            IOUtils.closeQuietly(K);
        }
    }

    @Override // u3.l
    public String h(String str) {
        return Uri.decode(str);
    }

    @Override // u3.l
    public JSONArray i(String str) {
        return L(str, null);
    }

    @Override // u3.l
    public String j(IOException iOException) {
        String message = iOException.getMessage();
        if (message == null) {
            message = iOException instanceof SocketTimeoutException ? "connection timed out" : iOException.getClass().getName();
        }
        return u3.g0.f34473r.n(i2.w.f29207z, message);
    }

    @Override // u3.l
    public CookieManager k() {
        return this.f36422c.d();
    }

    @Override // u3.l
    public u3.f0 l(String str, List list, t3.b bVar) {
        try {
            return M(this.f36421b.f27247h.q(str, list), ((p5.b) bVar).o());
        } catch (IOException e10) {
            return new u3.f0(e10);
        }
    }

    @Override // u3.l
    public u3.f0 m(String str, List list) {
        try {
            return B(this.f36421b.f27247h.q(str, list));
        } catch (IOException e10) {
            return new u3.f0(e10);
        }
    }

    @Override // u3.l
    public u3.f0 n(String str, List list, t3.b bVar) {
        try {
            return s(this.f36421b.f27247h.r(str, list, "insertorupdate=true"), ((p5.b) bVar).o());
        } catch (IOException e10) {
            return new u3.f0(e10);
        }
    }

    @Override // u3.l
    public u3.f0 o(String str, JSONArray jSONArray) {
        b0.a k10 = b4.c.k(str);
        k10.j(b4.c.j(jSONArray.toString()));
        return D(k10, true);
    }

    @Override // u3.l
    public JSONObject p(String str) {
        JSONArray L = L(str, null);
        if (L == null) {
            return null;
        }
        return L.optJSONObject(0);
    }

    @Override // u3.l
    public u3.f0 q(String str, JSONObject jSONObject) {
        b0.a k10 = b4.c.k(str);
        va.z l10 = this.f36422c.l();
        k10.j(b4.c.j(jSONObject.toString()));
        return C(l10, k10, true, false);
    }

    @Override // u3.l
    public l3.k r() {
        e3.z zVar = this.f36421b;
        String d10 = zVar.f27247h.d(zVar.e());
        JSONObject p10 = u3.g0.f34461f.p(d10);
        if (p10 != null) {
            return new l3.k(Integer.parseInt(p10.optString("major")), Integer.parseInt(p10.optString("minor")), p10.optString("uri"));
        }
        u3.g0.f34465j.c(String.format("Could not read remote metadata version from '%s'.", d10));
        return null;
    }

    @Override // u3.l
    public u3.f0 s(String str, JSONObject jSONObject) {
        b0.a k10 = b4.c.k(str);
        k10.j(b4.c.j(jSONObject.toString()));
        return D(k10, true);
    }

    @Override // u3.l
    public long t(long j10) {
        JSONObject p10 = u3.g0.f34461f.p(this.f36421b.f27247h.n());
        if (p10 != null) {
            return Long.parseLong(p10.optString("version"));
        }
        long j11 = j10 + 1;
        if (j11 == 0) {
            return 1L;
        }
        return j11;
    }

    @Override // u3.l
    public int u() {
        ConnectivityManager connectivityManager;
        Network activeNetwork;
        if (!i2.f.a() && (connectivityManager = (ConnectivityManager) this.f36420a.getSystemService("connectivity")) != null) {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 23) {
                activeNetwork = connectivityManager.getActiveNetwork();
                NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
                if (networkCapabilities != null) {
                    if (networkCapabilities.hasTransport(1)) {
                        return 1;
                    }
                    if (i10 >= 28 && !networkCapabilities.hasCapability(18)) {
                        return 3;
                    }
                    if (networkCapabilities.hasTransport(0) || networkCapabilities.hasCapability(12)) {
                        return 2;
                    }
                }
            } else {
                NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                    if (activeNetworkInfo.getType() == 1) {
                        return 1;
                    }
                    return activeNetworkInfo.isRoaming() ? 3 : 2;
                }
            }
        }
        return 0;
    }

    @Override // u3.l
    public o0 v(String str, Date date, boolean z10) {
        return !u3.g0.f34461f.d() ? b4.f.g(1, u3.g0.f34473r.q(i2.w.E)) : G(str, date, z10);
    }

    @Override // u3.l
    public u3.f0 w(String str, Map map, String str2) {
        va.z f10 = this.f36422c.f(false);
        b0.a k10 = b4.c.k(str);
        try {
            s.a aVar = new s.a();
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    aVar.a((String) entry.getKey(), (String) entry.getValue());
                }
            }
            k10.j(aVar.b());
            m0.d(k10);
            m0.e(k10);
            if (x3.v.d(str2)) {
                k10.a("redirect_urlscheme", str2);
            }
            va.b0 b10 = k10.b();
            b4.a.g(b10);
            va.d0 F = F(f10, b10);
            try {
                b4.a.i(b10, F);
                if (F.e() != 303) {
                    u3.f0 O = O(b10, F, true);
                    F.close();
                    return O;
                }
                String i10 = b4.f.i(F);
                u3.f0 f0Var = new u3.f0();
                f0Var.f34449a = F.e();
                f0Var.f34450b = i10;
                u3.g0.f34465j.b("callAccessManager " + F.a().f());
                F.close();
                return f0Var;
            } finally {
            }
        } catch (IOException e10) {
            return new u3.f0(e10);
        }
    }

    @Override // u3.l
    public String x(String str) {
        return Uri.encode(str);
    }

    @Override // u3.l
    public JSONObject y(String str) {
        return p(this.f36421b.f27247h.g(str));
    }

    @Override // u3.l
    public u3.f0 z(String str, JSONArray jSONArray, String str2) {
        b0.a k10 = b4.c.k(str);
        k10.a("GXSynchronizerVersion", str2);
        k10.a("GXApplicationIdentifier", this.f36420a.getPackageName());
        va.z l10 = this.f36422c.l();
        k10.j(b4.c.j(jSONArray.toString()));
        return C(l10, k10, false, false);
    }
}
