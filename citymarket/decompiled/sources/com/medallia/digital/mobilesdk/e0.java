package com.medallia.digital.mobilesdk;

import com.google.common.net.HttpHeaders;
import com.medallia.digital.mobilesdk.n6;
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

/* loaded from: classes3.dex */
abstract class e0<T> implements Runnable {

    /* renamed from: i, reason: collision with root package name */
    private static final int f23274i = 1048576;

    /* renamed from: j, reason: collision with root package name */
    private static final String f23275j = "Content-Type";

    /* renamed from: k, reason: collision with root package name */
    private static final int f23276k = 600;

    /* renamed from: l, reason: collision with root package name */
    private static final String f23277l = "application/json";

    /* renamed from: m, reason: collision with root package name */
    static final int f23278m = -44;

    /* renamed from: n, reason: collision with root package name */
    private static final String f23279n = "BaseRequest: Error parsing server response ";

    /* renamed from: o, reason: collision with root package name */
    static final int f23280o = -45;

    /* renamed from: p, reason: collision with root package name */
    private static final String f23281p = "BaseRequest: Error no Connection Available";

    /* renamed from: q, reason: collision with root package name */
    static final int f23282q = -46;

    /* renamed from: r, reason: collision with root package name */
    private static final String f23283r = "BaseRequest: Error timeout";

    /* renamed from: s, reason: collision with root package name */
    private static final String f23284s = "https";

    /* renamed from: a, reason: collision with root package name */
    private final d f23285a;

    /* renamed from: b, reason: collision with root package name */
    private final String f23286b;

    /* renamed from: c, reason: collision with root package name */
    private final n6.a f23287c;

    /* renamed from: d, reason: collision with root package name */
    private final Map<String, String> f23288d;

    /* renamed from: e, reason: collision with root package name */
    private final JSONObject f23289e;

    /* renamed from: f, reason: collision with root package name */
    private int f23290f;

    /* renamed from: g, reason: collision with root package name */
    private final int f23291g;

    /* renamed from: h, reason: collision with root package name */
    private String f23292h;

    class a extends t4 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f23293a;

        a(String str) {
            this.f23293a = str;
        }

        @Override // com.medallia.digital.mobilesdk.t4
        public void a() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Message: ");
            String str = this.f23293a;
            if (str == null) {
                str = "Unknown network error";
            }
            sb2.append(str);
            sb2.append(" StatusCode ");
            String str2 = this.f23293a;
            int i10 = e0.f23276k;
            sb2.append(str2 != null ? e0.this.f23290f : e0.f23276k);
            z3.c(sb2.toString());
            if (e0.this.f23287c != null) {
                n6.a aVar = e0.this.f23287c;
                if (this.f23293a != null) {
                    i10 = e0.this.f23290f;
                }
                aVar.a(new h6(i10));
            }
        }
    }

    static /* synthetic */ class b {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f23295a;

        static {
            int[] iArr = new int[c.values().length];
            f23295a = iArr;
            try {
                iArr[c.ContentType.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f23295a[c.Accept.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private enum c {
        ContentType,
        Accept;

        @Override // java.lang.Enum
        public String toString() {
            int i10 = b.f23295a[ordinal()];
            return i10 != 1 ? i10 != 2 ? "" : HttpHeaders.ACCEPT : "Content-Type";
        }
    }

    enum d {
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

    e0(d dVar, String str, HashMap<String, String> hashMap, JSONObject jSONObject, int i10, n6.a aVar) {
        this.f23285a = dVar;
        this.f23286b = str;
        this.f23287c = aVar;
        this.f23289e = jSONObject;
        this.f23288d = a(hashMap);
        this.f23291g = i10;
    }

    private String c() {
        return f23277l;
    }

    private Map<String, String> d() {
        Map<String, String> map = this.f23288d;
        return map != null ? map : new HashMap();
    }

    private d f() {
        return this.f23285a;
    }

    protected abstract void a(T t10);

    protected abstract T b(InputStream inputStream);

    public String e() {
        return this.f23292h;
    }

    protected n6.a g() {
        return this.f23287c;
    }

    protected int h() {
        return this.f23290f;
    }

    protected String i() {
        return this.f23286b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:53:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0095 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void j() {
        HttpURLConnection httpURLConnection;
        int responseCode;
        String a10;
        if (!u8.b()) {
            a(f23280o);
            a(f23281p);
            return;
        }
        InputStream inputStream = null;
        Object[] objArr = 0;
        InputStream inputStream2 = null;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        try {
            try {
                httpURLConnection = a();
                try {
                    responseCode = httpURLConnection.getResponseCode();
                    this.f23290f = responseCode;
                } catch (SocketTimeoutException unused) {
                    a(f23282q);
                    a(f23283r);
                    if (0 != 0) {
                        try {
                            (objArr2 == true ? 1 : 0).close();
                        } catch (IOException e10) {
                            a(e10.toString());
                        }
                    }
                    if (httpURLConnection == null) {
                        return;
                    }
                    httpURLConnection.disconnect();
                } catch (Exception e11) {
                    e = e11;
                    a(e.getMessage());
                    if (0 != 0) {
                        try {
                            (objArr3 == true ? 1 : 0).close();
                        } catch (IOException e12) {
                            a(e12.toString());
                        }
                    }
                    if (httpURLConnection == null) {
                        return;
                    }
                    httpURLConnection.disconnect();
                }
            } catch (Throwable th) {
                th = th;
                if (0 != 0) {
                    try {
                        inputStream.close();
                    } catch (IOException e13) {
                        a(e13.toString());
                    }
                }
                if (0 != 0) {
                    throw th;
                }
                (objArr == true ? 1 : 0).disconnect();
                throw th;
            }
        } catch (SocketTimeoutException unused2) {
            httpURLConnection = null;
        } catch (Exception e14) {
            e = e14;
            httpURLConnection = null;
        } catch (Throwable th2) {
            th = th2;
            if (0 != 0) {
            }
            if (0 != 0) {
            }
        }
        if (responseCode < 400) {
            inputStream2 = httpURLConnection.getInputStream();
            T b10 = b(inputStream2);
            if (this.f23290f != f23278m) {
                a((e0<T>) b10);
                if (inputStream2 != null) {
                    try {
                        inputStream2.close();
                    } catch (IOException e15) {
                        a(e15.toString());
                    }
                }
                httpURLConnection.disconnect();
            }
            a10 = f23279n + b10;
        } else {
            a10 = a(httpURLConnection.getErrorStream());
        }
        a(a10);
        if (inputStream2 != null) {
        }
        httpURLConnection.disconnect();
    }

    @Override // java.lang.Runnable
    public void run() {
        j();
    }

    e0(d dVar, String str, HashMap<String, String> hashMap, JSONObject jSONObject, String str2, int i10, n6.a aVar) {
        this.f23285a = dVar;
        this.f23286b = str;
        this.f23287c = aVar;
        this.f23289e = jSONObject;
        this.f23288d = a(hashMap);
        this.f23291g = i10;
        this.f23292h = str2;
    }

    private String a(InputStream inputStream) {
        try {
            return u8.a(inputStream).toString("UTF-8");
        } catch (Exception unused) {
            a(f23278m);
            return null;
        }
    }

    private byte[] b() {
        try {
            JSONObject jSONObject = this.f23289e;
            if (jSONObject == null) {
                return null;
            }
            return jSONObject.toString().getBytes();
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x00f2, code lost:
    
        if (r2 == null) goto L50;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public HttpURLConnection a() {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(i()).openConnection();
        httpURLConnection.setUseCaches(false);
        httpURLConnection.setConnectTimeout(this.f23291g);
        httpURLConnection.setReadTimeout(this.f23291g);
        httpURLConnection.setRequestMethod(f().name());
        if (d() != null && d().size() > 0) {
            for (String str : d().keySet()) {
                httpURLConnection.setRequestProperty(str, d().get(str));
            }
        }
        if (e() != null || (b() != null && b().length > 0)) {
            httpURLConnection.setDoInput(true);
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setRequestProperty("Content-Type", (!f().name().equals(d.PUT.toString()) || e() == null) ? c() : " ");
            if (e() != null) {
                FileInputStream fileInputStream = null;
                try {
                    try {
                        fileInputStream = e2.e(e());
                        httpURLConnection.setFixedLengthStreamingMode(fileInputStream.available());
                        DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
                        byte[] bArr = new byte[f23274i];
                        for (int min = Math.min(fileInputStream.available(), f23274i); fileInputStream.read(bArr, 0, min) > 0; min = Math.min(fileInputStream.available(), f23274i)) {
                            dataOutputStream.write(bArr, 0, min);
                        }
                        z3.b("LivingLens Done writing file to server - continue processing");
                    } catch (IOException e10) {
                        z3.c(e10.getMessage());
                    }
                    try {
                        fileInputStream.close();
                    } catch (IOException e11) {
                        z3.c(e11.getMessage());
                    }
                } catch (Throwable th) {
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (IOException e12) {
                            z3.c(e12.getMessage());
                        }
                    }
                    throw th;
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

    private Map<String, String> a(HashMap<String, String> hashMap) {
        if (hashMap == null) {
            hashMap = new HashMap<>();
        }
        hashMap.put(c.Accept.toString(), f23277l);
        return hashMap;
    }

    protected void a(int i10) {
        this.f23290f = i10;
    }

    public void a(String str) {
        v7.b().a().execute(new a(str));
    }
}
