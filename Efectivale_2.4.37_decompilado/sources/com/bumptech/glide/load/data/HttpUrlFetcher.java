package com.bumptech.glide.load.data;

import android.text.TextUtils;
import android.util.Log;
import com.bumptech.glide.load.data.DataFetcher;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Map;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class HttpUrlFetcher implements DataFetcher {

    /* renamed from: j, reason: collision with root package name */
    static final HttpUrlConnectionFactory f6007j = new a();

    /* renamed from: b, reason: collision with root package name */
    private final com.bumptech.glide.load.model.c f6008b;

    /* renamed from: e, reason: collision with root package name */
    private final int f6009e;

    /* renamed from: f, reason: collision with root package name */
    private final HttpUrlConnectionFactory f6010f;

    /* renamed from: g, reason: collision with root package name */
    private HttpURLConnection f6011g;

    /* renamed from: h, reason: collision with root package name */
    private InputStream f6012h;

    /* renamed from: i, reason: collision with root package name */
    private volatile boolean f6013i;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface HttpUrlConnectionFactory {
        HttpURLConnection a(URL url);
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private static class a implements HttpUrlConnectionFactory {
        a() {
        }

        @Override // com.bumptech.glide.load.data.HttpUrlFetcher.HttpUrlConnectionFactory
        public HttpURLConnection a(URL url) {
            return (HttpURLConnection) url.openConnection();
        }
    }

    public HttpUrlFetcher(com.bumptech.glide.load.model.c cVar, int i6) {
        this(cVar, i6, f6007j);
    }

    private HttpURLConnection c(URL url, Map map) {
        try {
            HttpURLConnection a7 = this.f6010f.a(url);
            for (Map.Entry entry : map.entrySet()) {
                a7.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
            }
            a7.setConnectTimeout(this.f6009e);
            a7.setReadTimeout(this.f6009e);
            a7.setUseCaches(false);
            a7.setDoInput(true);
            a7.setInstanceFollowRedirects(false);
            return a7;
        } catch (IOException e6) {
            throw new com.bumptech.glide.load.d("URL.openConnection threw", 0, e6);
        }
    }

    private static int f(HttpURLConnection httpURLConnection) {
        try {
            return httpURLConnection.getResponseCode();
        } catch (IOException unused) {
            return -1;
        }
    }

    private InputStream g(HttpURLConnection httpURLConnection) {
        try {
            if (TextUtils.isEmpty(httpURLConnection.getContentEncoding())) {
                this.f6012h = a1.c.c(httpURLConnection.getInputStream(), httpURLConnection.getContentLength());
            } else {
                if (Log.isLoggable("HttpUrlFetcher", 3)) {
                    httpURLConnection.getContentEncoding();
                }
                this.f6012h = httpURLConnection.getInputStream();
            }
            return this.f6012h;
        } catch (IOException e6) {
            throw new com.bumptech.glide.load.d("Failed to obtain InputStream", f(httpURLConnection), e6);
        }
    }

    private static boolean h(int i6) {
        if (i6 / 100 == 2) {
            return true;
        }
        return false;
    }

    private static boolean i(int i6) {
        if (i6 / 100 == 3) {
            return true;
        }
        return false;
    }

    private InputStream j(URL url, int i6, URL url2, Map map) {
        if (i6 < 5) {
            if (url2 != null) {
                try {
                    if (url.toURI().equals(url2.toURI())) {
                        throw new com.bumptech.glide.load.d("In re-direct loop", -1);
                    }
                } catch (URISyntaxException unused) {
                }
            }
            HttpURLConnection c7 = c(url, map);
            this.f6011g = c7;
            try {
                c7.connect();
                this.f6012h = this.f6011g.getInputStream();
                if (this.f6013i) {
                    return null;
                }
                int f6 = f(this.f6011g);
                if (h(f6)) {
                    return g(this.f6011g);
                }
                if (i(f6)) {
                    String headerField = this.f6011g.getHeaderField("Location");
                    if (!TextUtils.isEmpty(headerField)) {
                        try {
                            URL url3 = new URL(url, headerField);
                            b();
                            return j(url3, i6 + 1, url, map);
                        } catch (MalformedURLException e6) {
                            throw new com.bumptech.glide.load.d("Bad redirect url: " + headerField, f6, e6);
                        }
                    }
                    throw new com.bumptech.glide.load.d("Received empty or null redirect url", f6);
                }
                if (f6 == -1) {
                    throw new com.bumptech.glide.load.d(f6);
                }
                try {
                    throw new com.bumptech.glide.load.d(this.f6011g.getResponseMessage(), f6);
                } catch (IOException e7) {
                    throw new com.bumptech.glide.load.d("Failed to get a response message", f6, e7);
                }
            } catch (IOException e8) {
                throw new com.bumptech.glide.load.d("Failed to connect or obtain data", f(this.f6011g), e8);
            }
        }
        throw new com.bumptech.glide.load.d("Too many (> 5) redirects!", -1);
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public Class a() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public void b() {
        InputStream inputStream = this.f6012h;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
        HttpURLConnection httpURLConnection = this.f6011g;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        this.f6011g = null;
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public void cancel() {
        this.f6013i = true;
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public com.bumptech.glide.load.a d() {
        return com.bumptech.glide.load.a.REMOTE;
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public void e(com.bumptech.glide.e eVar, DataFetcher.DataCallback dataCallback) {
        long b7 = a1.f.b();
        try {
            try {
                dataCallback.f(j(this.f6008b.h(), 0, null, this.f6008b.e()));
                if (Log.isLoggable("HttpUrlFetcher", 2)) {
                    a1.f.a(b7);
                }
            } catch (IOException e6) {
                dataCallback.c(e6);
                if (Log.isLoggable("HttpUrlFetcher", 2)) {
                    a1.f.a(b7);
                }
            }
        } catch (Throwable th) {
            if (Log.isLoggable("HttpUrlFetcher", 2)) {
                a1.f.a(b7);
            }
            throw th;
        }
    }

    HttpUrlFetcher(com.bumptech.glide.load.model.c cVar, int i6, HttpUrlConnectionFactory httpUrlConnectionFactory) {
        this.f6008b = cVar;
        this.f6009e = i6;
        this.f6010f = httpUrlConnectionFactory;
    }
}
