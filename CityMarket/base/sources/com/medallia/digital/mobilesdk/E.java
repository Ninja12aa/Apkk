package com.medallia.digital.mobilesdk;

import java.io.DataOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
abstract class E<T> implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f23450i = 1048576;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f23451j = "Content-Type";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f23452k = 600;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f23453l = "application/json";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static final int f23454m = -44;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f23455n = "BaseRequest: Error parsing server response ";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static final int f23456o = -45;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f23457p = "BaseRequest: Error no Connection Available";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    static final int f23458q = -46;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f23459r = "BaseRequest: Error timeout";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f23460s = "https";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f23461a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f23462b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C2538h3.a f23463c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<String, String> f23464d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final JSONObject f23465e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f23466f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f23467g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f23468h;

    public class a extends RunnableC2573n2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f23469a;

        public a(String str) {
            this.f23469a = str;
        }

        @Override // com.medallia.digital.mobilesdk.RunnableC2573n2
        public void a() {
            StringBuilder sb2 = new StringBuilder("Message: ");
            String str = this.f23469a;
            if (str == null) {
                str = "Unknown network error";
            }
            sb2.append(str);
            sb2.append(" StatusCode ");
            String str2 = this.f23469a;
            int i10 = E.f23452k;
            sb2.append(str2 != null ? E.this.f23466f : E.f23452k);
            J1.c(sb2.toString());
            E e10 = E.this;
            C2538h3.a aVar = e10.f23463c;
            if (aVar != null) {
                if (this.f23469a != null) {
                    i10 = e10.f23466f;
                }
                aVar.a(new C2502b3(i10));
            }
        }
    }

    public enum b {
        ContentType,
        Accept;

        @Override // java.lang.Enum
        public String toString() {
            int iOrdinal = ordinal();
            if (iOrdinal != 0) {
                return iOrdinal != 1 ? "" : "Accept";
            }
            return E.f23451j;
        }
    }

    public enum c {
        DEPRECATED_GET_OR_POST,
        GET,
        POST,
        PUT,
        DELETE,
        HEAD,
        OPTIONS,
        TRACE,
        PATCH
    }

    public E(c cVar, String str, HashMap<String, String> map, JSONObject jSONObject, int i10, C2538h3.a aVar) {
        this.f23461a = cVar;
        this.f23462b = str;
        this.f23463c = aVar;
        this.f23465e = jSONObject;
        this.f23464d = a(map);
        this.f23467g = i10;
    }

    public E(c cVar, String str, HashMap<String, String> map, JSONObject jSONObject, String str2, int i10, C2538h3.a aVar) {
        this.f23461a = cVar;
        this.f23462b = str;
        this.f23463c = aVar;
        this.f23465e = jSONObject;
        this.f23464d = a(map);
        this.f23467g = i10;
        this.f23468h = str2;
    }

    private String a(InputStream inputStream) {
        try {
            return r4.a(inputStream).toString("UTF-8");
        } catch (Exception unused) {
            a(f23454m);
            return null;
        }
    }

    private Map<String, String> a(HashMap<String, String> map) {
        if (map == null) {
            map = new HashMap<>();
        }
        map.put(b.Accept.toString(), f23453l);
        return map;
    }

    private byte[] b() {
        try {
            JSONObject jSONObject = this.f23465e;
            if (jSONObject == null) {
                return null;
            }
            return jSONObject.toString().getBytes();
        } catch (Exception unused) {
            return null;
        }
    }

    private String c() {
        return f23453l;
    }

    private Map<String, String> d() {
        Map<String, String> map = this.f23464d;
        return map != null ? map : new HashMap();
    }

    private c f() {
        return this.f23461a;
    }

    public HttpURLConnection a() throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(i()).openConnection();
        httpURLConnection.setUseCaches(false);
        httpURLConnection.setConnectTimeout(this.f23467g);
        httpURLConnection.setReadTimeout(this.f23467g);
        httpURLConnection.setRequestMethod(f().name());
        if (d() != null && !d().isEmpty()) {
            for (String str : d().keySet()) {
                httpURLConnection.setRequestProperty(str, d().get(str));
            }
        }
        if (e() != null || (b() != null && b().length > 0)) {
            httpURLConnection.setDoInput(true);
            httpURLConnection.setDoOutput(true);
            if (!f().name().equals(c.PUT.toString()) || e() == null) {
                httpURLConnection.setRequestProperty(f23451j, c());
            } else {
                httpURLConnection.setRequestProperty(f23451j, " ");
            }
            if (e() != null) {
                FileInputStream fileInputStreamE = null;
                try {
                    try {
                        try {
                            fileInputStreamE = L0.e(e());
                            httpURLConnection.setFixedLengthStreamingMode(fileInputStreamE.available());
                            DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
                            byte[] bArr = new byte[f23450i];
                            int iMin = Math.min(fileInputStreamE.available(), f23450i);
                            int i10 = fileInputStreamE.read(bArr, 0, iMin);
                            while (i10 > 0) {
                                dataOutputStream.write(bArr, 0, iMin);
                                iMin = Math.min(fileInputStreamE.available(), f23450i);
                                i10 = fileInputStreamE.read(bArr, 0, iMin);
                            }
                            J1.b("LivingLens Done writing file to server - continue processing");
                            fileInputStreamE.close();
                        } catch (IOException e10) {
                            J1.c(e10.getMessage());
                            if (fileInputStreamE != null) {
                                fileInputStreamE.close();
                            }
                            httpURLConnection.connect();
                            return httpURLConnection;
                        }
                    } catch (Throwable th) {
                        if (fileInputStreamE != null) {
                            try {
                                fileInputStreamE.close();
                            } catch (IOException e11) {
                                J1.c(e11.getMessage());
                            }
                        }
                        throw th;
                    }
                } catch (IOException e12) {
                    J1.c(e12.getMessage());
                }
            } else {
                OutputStream outputStream = httpURLConnection.getOutputStream();
                outputStream.write(b());
                outputStream.close();
            }
        }
        httpURLConnection.connect();
        return httpURLConnection;
    }

    public void a(int i10) {
        this.f23466f = i10;
    }

    public abstract void a(T t10);

    public void a(String str) {
        S3.b().a().execute(new a(str));
    }

    public abstract T b(InputStream inputStream);

    public String e() {
        return this.f23468h;
    }

    public C2538h3.a g() {
        return this.f23463c;
    }

    public int h() {
        return this.f23466f;
    }

    public String i() {
        return this.f23462b;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:58:0x0095 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:? A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public void j() throws Throwable {
        HttpURLConnection httpURLConnectionA;
        if (!r4.b()) {
            a(f23456o);
            a(f23457p);
            return;
        }
        InputStream inputStream = null;
        Object[] objArr = 0;
        InputStream inputStream2 = null;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        try {
            try {
                httpURLConnectionA = a();
                try {
                    int responseCode = httpURLConnectionA.getResponseCode();
                    this.f23466f = responseCode;
                    if (responseCode < 400) {
                        inputStream2 = httpURLConnectionA.getInputStream();
                        T tB = b(inputStream2);
                        if (this.f23466f == f23454m) {
                            a(f23455n + tB);
                        } else {
                            a(tB);
                        }
                    } else {
                        a(a(httpURLConnectionA.getErrorStream()));
                    }
                    if (inputStream2 != null) {
                        try {
                            inputStream2.close();
                        } catch (IOException e10) {
                            a(e10.toString());
                        }
                    }
                } catch (SocketTimeoutException unused) {
                    a(f23458q);
                    a(f23459r);
                    if (0 != 0) {
                        try {
                            (objArr2 == true ? 1 : 0).close();
                        } catch (IOException e11) {
                            a(e11.toString());
                        }
                    }
                    if (httpURLConnectionA == null) {
                        return;
                    }
                } catch (Exception e12) {
                    e = e12;
                    a(e.getMessage());
                    if (0 != 0) {
                        try {
                            (objArr3 == true ? 1 : 0).close();
                        } catch (IOException e13) {
                            a(e13.toString());
                        }
                    }
                    if (httpURLConnectionA == null) {
                        return;
                    }
                }
            } catch (Throwable th) {
                th = th;
                if (0 != 0) {
                    try {
                        inputStream.close();
                    } catch (IOException e14) {
                        a(e14.toString());
                    }
                }
                if (0 != 0) {
                    throw th;
                }
                (objArr == true ? 1 : 0).disconnect();
                throw th;
            }
        } catch (SocketTimeoutException unused2) {
            httpURLConnectionA = null;
        } catch (Exception e15) {
            e = e15;
            httpURLConnectionA = null;
        } catch (Throwable th2) {
            th = th2;
            if (0 != 0) {
                inputStream.close();
            }
            if (0 != 0) {
                throw th;
            }
            (objArr == true ? 1 : 0).disconnect();
            throw th;
        }
        httpURLConnectionA.disconnect();
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        j();
    }
}
