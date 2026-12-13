package A0;

import android.net.Uri;
import android.text.TextUtils;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.NoRouteToHostException;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.GZIPInputStream;
import org.apache.tika.metadata.HttpHeaders;
import x4.n0;
import y0.AbstractC1506a;
import y0.AbstractC1527v;
import y4.AbstractC1539b;

/* loaded from: classes.dex */
public final class q extends AbstractC0004c {

    /* renamed from: A, reason: collision with root package name */
    public boolean f70A;

    /* renamed from: B, reason: collision with root package name */
    public int f71B;

    /* renamed from: C, reason: collision with root package name */
    public long f72C;

    /* renamed from: D, reason: collision with root package name */
    public long f73D;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f74e;

    /* renamed from: f, reason: collision with root package name */
    public final int f75f;

    /* renamed from: t, reason: collision with root package name */
    public final int f76t;

    /* renamed from: u, reason: collision with root package name */
    public final String f77u;

    /* renamed from: v, reason: collision with root package name */
    public final l f78v;

    /* renamed from: w, reason: collision with root package name */
    public final l f79w;

    /* renamed from: x, reason: collision with root package name */
    public k f80x;

    /* renamed from: y, reason: collision with root package name */
    public HttpURLConnection f81y;

    /* renamed from: z, reason: collision with root package name */
    public InputStream f82z;

    public q(String str, int i9, int i10, boolean z8, l lVar) {
        super(true);
        this.f77u = str;
        this.f75f = i9;
        this.f76t = i10;
        this.f74e = z8;
        this.f78v = lVar;
        this.f79w = new l(1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // A0.h
    public final void close() {
        try {
            InputStream inputStream = this.f82z;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e9) {
                    String str = AbstractC1527v.f17731a;
                    throw new u(e9, 2000, 3);
                }
            }
        } finally {
            this.f82z = null;
            j();
            if (this.f70A) {
                this.f70A = false;
                c();
            }
            this.f81y = null;
            this.f80x = null;
        }
    }

    public final void j() {
        HttpURLConnection httpURLConnection = this.f81y;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e9) {
                AbstractC1506a.n("DefaultHttpDataSource", "Unexpected error while disconnecting", e9);
            }
        }
    }

    public final URL k(URL url, String str) {
        if (str == null) {
            throw new u("Null location redirect", 2001);
        }
        try {
            URL url2 = new URL(url, str);
            String protocol = url2.getProtocol();
            if (!"https".equals(protocol) && !"http".equals(protocol)) {
                throw new u(U4.e.h("Unsupported protocol redirect: ", protocol), 2001);
            }
            if (this.f74e || protocol.equals(url.getProtocol())) {
                return url2;
            }
            throw new u("Disallowed cross-protocol redirect (" + url.getProtocol() + " to " + protocol + ")", 2001);
        } catch (MalformedURLException e9) {
            throw new u(e9, 2001, 1);
        }
    }

    @Override // A0.h
    public final Map l() {
        HttpURLConnection httpURLConnection = this.f81y;
        return httpURLConnection == null ? n0.f17576t : new p(httpURLConnection.getHeaderFields());
    }

    public final HttpURLConnection m(k kVar) {
        HttpURLConnection n2;
        int i9;
        byte[] bArr;
        URL url = new URL(kVar.f40a.toString());
        int i10 = 1;
        boolean z8 = (kVar.f47h & 1) == 1;
        boolean z9 = this.f74e;
        int i11 = kVar.f41b;
        byte[] bArr2 = kVar.f42c;
        long j9 = kVar.f44e;
        long j10 = kVar.f45f;
        if (!z9) {
            return n(url, i11, bArr2, j9, j10, z8, true, kVar.f43d);
        }
        byte[] bArr3 = bArr2;
        int i12 = 0;
        while (true) {
            int i13 = i12 + 1;
            if (i12 > 20) {
                throw new u(new NoRouteToHostException(h.e.i(i13, "Too many redirects: ")), 2001, 1);
            }
            byte[] bArr4 = bArr3;
            n2 = n(url, i11, bArr4, j9, j10, z8, false, kVar.f43d);
            int responseCode = n2.getResponseCode();
            String headerField = n2.getHeaderField(HttpHeaders.LOCATION);
            if ((i11 == i10 || i11 == 3) && (responseCode == 300 || responseCode == 301 || responseCode == 302 || responseCode == 303 || responseCode == 307 || responseCode == 308)) {
                n2.disconnect();
                url = k(url, headerField);
                i9 = i11;
                bArr = bArr4;
            } else {
                if (i11 != 2 || (responseCode != 300 && responseCode != 301 && responseCode != 302 && responseCode != 303)) {
                    break;
                }
                n2.disconnect();
                url = k(url, headerField);
                bArr = null;
                i9 = 1;
            }
            bArr3 = bArr;
            i11 = i9;
            i12 = i13;
            i10 = 1;
        }
        return n2;
    }

    public final HttpURLConnection n(URL url, int i9, byte[] bArr, long j9, long j10, boolean z8, boolean z9, Map map) {
        String sb;
        String str;
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(this.f75f);
        httpURLConnection.setReadTimeout(this.f76t);
        HashMap hashMap = new HashMap();
        l lVar = this.f78v;
        if (lVar != null) {
            hashMap.putAll(lVar.N());
        }
        hashMap.putAll(this.f79w.N());
        hashMap.putAll(map);
        for (Map.Entry entry : hashMap.entrySet()) {
            httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        Pattern pattern = x.f89a;
        if (j9 == 0 && j10 == -1) {
            sb = null;
        } else {
            StringBuilder sb2 = new StringBuilder("bytes=");
            sb2.append(j9);
            sb2.append("-");
            if (j10 != -1) {
                sb2.append((j9 + j10) - 1);
            }
            sb = sb2.toString();
        }
        if (sb != null) {
            httpURLConnection.setRequestProperty("Range", sb);
        }
        String str2 = this.f77u;
        if (str2 != null) {
            httpURLConnection.setRequestProperty("User-Agent", str2);
        }
        httpURLConnection.setRequestProperty("Accept-Encoding", z8 ? "gzip" : "identity");
        httpURLConnection.setInstanceFollowRedirects(z9);
        httpURLConnection.setDoOutput(bArr != null);
        int i10 = k.f39i;
        if (i9 == 1) {
            str = "GET";
        } else if (i9 == 2) {
            str = "POST";
        } else {
            if (i9 != 3) {
                throw new IllegalStateException();
            }
            str = "HEAD";
        }
        httpURLConnection.setRequestMethod(str);
        if (bArr == null) {
            httpURLConnection.connect();
            return httpURLConnection;
        }
        httpURLConnection.setFixedLengthStreamingMode(bArr.length);
        httpURLConnection.connect();
        OutputStream outputStream = httpURLConnection.getOutputStream();
        outputStream.write(bArr);
        outputStream.close();
        return httpURLConnection;
    }

    public final void q(long j9) {
        if (j9 == 0) {
            return;
        }
        byte[] bArr = new byte[4096];
        while (j9 > 0) {
            int min = (int) Math.min(j9, 4096);
            InputStream inputStream = this.f82z;
            String str = AbstractC1527v.f17731a;
            int read = inputStream.read(bArr, 0, min);
            if (Thread.currentThread().isInterrupted()) {
                throw new u(new InterruptedIOException(), 2000, 1);
            }
            if (read == -1) {
                throw new u();
            }
            j9 -= read;
            b(read);
        }
    }

    @Override // v0.InterfaceC1365h
    public final int read(byte[] bArr, int i9, int i10) {
        if (i10 == 0) {
            return 0;
        }
        try {
            long j9 = this.f72C;
            if (j9 != -1) {
                long j10 = j9 - this.f73D;
                if (j10 == 0) {
                    return -1;
                }
                i10 = (int) Math.min(i10, j10);
            }
            InputStream inputStream = this.f82z;
            String str = AbstractC1527v.f17731a;
            int read = inputStream.read(bArr, i9, i10);
            if (read != -1) {
                this.f73D += read;
                b(read);
                return read;
            }
            return -1;
        } catch (IOException e9) {
            String str2 = AbstractC1527v.f17731a;
            throw u.a(e9, 2);
        }
    }

    @Override // A0.h
    public final Uri s() {
        HttpURLConnection httpURLConnection = this.f81y;
        if (httpURLConnection != null) {
            return Uri.parse(httpURLConnection.getURL().toString());
        }
        k kVar = this.f80x;
        if (kVar != null) {
            return kVar.f40a;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0125 A[Catch: IOException -> 0x0130, TRY_LEAVE, TryCatch #4 {IOException -> 0x0130, blocks: (B:19:0x011d, B:21:0x0125), top: B:18:0x011d }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0112  */
    @Override // A0.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long z(k kVar) {
        HttpURLConnection httpURLConnection;
        boolean z8;
        long j9;
        HttpURLConnection httpURLConnection2;
        long j10;
        this.f80x = kVar;
        this.f73D = 0L;
        this.f72C = 0L;
        e();
        try {
            HttpURLConnection m = m(kVar);
            this.f81y = m;
            this.f71B = m.getResponseCode();
            m.getResponseMessage();
            int i9 = this.f71B;
            long j11 = -1;
            long j12 = kVar.f44e;
            long j13 = kVar.f45f;
            if (i9 < 200 || i9 > 299) {
                Map<String, List<String>> headerFields = m.getHeaderFields();
                if (this.f71B == 416) {
                    httpURLConnection = m;
                    String headerField = httpURLConnection.getHeaderField("Content-Range");
                    Pattern pattern = x.f89a;
                    if (TextUtils.isEmpty(headerField)) {
                        j9 = -1;
                        z8 = true;
                    } else {
                        Matcher matcher = x.f90b.matcher(headerField);
                        z8 = true;
                        if (matcher.matches()) {
                            String group = matcher.group(1);
                            group.getClass();
                            j9 = Long.parseLong(group);
                        } else {
                            j9 = -1;
                        }
                    }
                    if (j12 == j9) {
                        this.f70A = z8;
                        h(kVar);
                        if (j13 != -1) {
                            return j13;
                        }
                        return 0L;
                    }
                } else {
                    httpURLConnection = m;
                }
                InputStream errorStream = httpURLConnection.getErrorStream();
                try {
                    if (errorStream != null) {
                        AbstractC1539b.b(errorStream);
                    } else {
                        String str = AbstractC1527v.f17731a;
                    }
                } catch (IOException unused) {
                    String str2 = AbstractC1527v.f17731a;
                }
                j();
                throw new w(this.f71B, this.f71B == 416 ? new i(2008) : null, headerFields);
            }
            m.getContentType();
            if (this.f71B != 200 || j12 == 0) {
                j12 = 0;
            }
            boolean equalsIgnoreCase = "gzip".equalsIgnoreCase(m.getHeaderField(HttpHeaders.CONTENT_ENCODING));
            if (equalsIgnoreCase) {
                httpURLConnection2 = m;
                this.f72C = j13;
            } else if (j13 != -1) {
                this.f72C = j13;
                httpURLConnection2 = m;
            } else {
                String headerField2 = m.getHeaderField(HttpHeaders.CONTENT_LENGTH);
                String headerField3 = m.getHeaderField("Content-Range");
                Pattern pattern2 = x.f89a;
                if (!TextUtils.isEmpty(headerField2)) {
                    try {
                        j10 = -1;
                        j11 = Long.parseLong(headerField2);
                    } catch (NumberFormatException unused2) {
                        AbstractC1506a.m("HttpUtil", "Unexpected Content-Length [" + headerField2 + "]");
                    }
                    if (!TextUtils.isEmpty(headerField3)) {
                        Matcher matcher2 = x.f89a.matcher(headerField3);
                        if (matcher2.matches()) {
                            try {
                                String group2 = matcher2.group(2);
                                group2.getClass();
                                long parseLong = Long.parseLong(group2);
                                String group3 = matcher2.group(1);
                                group3.getClass();
                                httpURLConnection2 = m;
                                long parseLong2 = (parseLong - Long.parseLong(group3)) + 1;
                                if (j11 < 0) {
                                    j11 = parseLong2;
                                } else if (j11 != parseLong2) {
                                    try {
                                        AbstractC1506a.A("HttpUtil", "Inconsistent headers [" + headerField2 + "] [" + headerField3 + "]");
                                        j11 = Math.max(j11, parseLong2);
                                    } catch (NumberFormatException unused3) {
                                        AbstractC1506a.m("HttpUtil", "Unexpected Content-Range [" + headerField3 + "]");
                                        this.f72C = j11 == j10 ? j11 - j12 : j10;
                                        this.f82z = httpURLConnection2.getInputStream();
                                        if (equalsIgnoreCase) {
                                        }
                                        this.f70A = true;
                                        h(kVar);
                                        q(j12);
                                        return this.f72C;
                                    }
                                }
                            } catch (NumberFormatException unused4) {
                                httpURLConnection2 = m;
                            }
                            this.f72C = j11 == j10 ? j11 - j12 : j10;
                        }
                    }
                    httpURLConnection2 = m;
                    this.f72C = j11 == j10 ? j11 - j12 : j10;
                }
                j10 = -1;
                if (!TextUtils.isEmpty(headerField3)) {
                }
                httpURLConnection2 = m;
                this.f72C = j11 == j10 ? j11 - j12 : j10;
            }
            try {
                this.f82z = httpURLConnection2.getInputStream();
                if (equalsIgnoreCase) {
                    this.f82z = new GZIPInputStream(this.f82z);
                }
                this.f70A = true;
                h(kVar);
                try {
                    q(j12);
                    return this.f72C;
                } catch (IOException e9) {
                    j();
                    if (e9 instanceof u) {
                        throw ((u) e9);
                    }
                    throw new u(e9, 2000, 1);
                }
            } catch (IOException e10) {
                j();
                throw new u(e10, 2000, 1);
            }
        } catch (IOException e11) {
            j();
            throw u.a(e11, 1);
        }
    }
}
