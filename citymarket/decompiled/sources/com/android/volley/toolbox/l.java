package com.android.volley.toolbox;

import android.os.SystemClock;
import com.android.volley.b;
import com.android.volley.r;
import com.android.volley.s;
import com.android.volley.t;
import com.android.volley.u;
import com.android.volley.v;
import com.google.api.client.http.HttpStatusCodes;
import com.google.maps.android.BuildConfig;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.util.List;

/* loaded from: classes.dex */
abstract class l {

    static class b {

        /* renamed from: a, reason: collision with root package name */
        private final String f6237a;

        /* renamed from: b, reason: collision with root package name */
        private final u f6238b;

        private b(String str, u uVar) {
            this.f6237a = str;
            this.f6238b = uVar;
        }
    }

    static void a(com.android.volley.n nVar, b bVar) {
        r retryPolicy = nVar.getRetryPolicy();
        int timeoutMs = nVar.getTimeoutMs();
        try {
            retryPolicy.a(bVar.f6238b);
            nVar.addMarker(String.format("%s-retry [timeout=%s]", bVar.f6237a, Integer.valueOf(timeoutMs)));
        } catch (u e10) {
            nVar.addMarker(String.format("%s-timeout-giveup [timeout=%s]", bVar.f6237a, Integer.valueOf(timeoutMs)));
            throw e10;
        }
    }

    static com.android.volley.k b(com.android.volley.n nVar, long j10, List list) {
        b.a cacheEntry = nVar.getCacheEntry();
        if (cacheEntry == null) {
            return new com.android.volley.k(HttpStatusCodes.STATUS_CODE_NOT_MODIFIED, (byte[]) null, true, j10, list);
        }
        return new com.android.volley.k(HttpStatusCodes.STATUS_CODE_NOT_MODIFIED, cacheEntry.f6145a, true, j10, e.a(list, cacheEntry));
    }

    static byte[] c(InputStream inputStream, int i10, c cVar) {
        byte[] bArr;
        m mVar = new m(cVar, i10);
        try {
            bArr = cVar.a(1024);
            while (true) {
                try {
                    int read = inputStream.read(bArr);
                    if (read == -1) {
                        break;
                    }
                    mVar.write(bArr, 0, read);
                } catch (Throwable th) {
                    th = th;
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException unused) {
                            v.e("Error occurred when closing InputStream", new Object[0]);
                        }
                    }
                    cVar.b(bArr);
                    mVar.close();
                    throw th;
                }
            }
            byte[] byteArray = mVar.toByteArray();
            try {
                inputStream.close();
            } catch (IOException unused2) {
                v.e("Error occurred when closing InputStream", new Object[0]);
            }
            cVar.b(bArr);
            mVar.close();
            return byteArray;
        } catch (Throwable th2) {
            th = th2;
            bArr = null;
        }
    }

    static void d(long j10, com.android.volley.n nVar, byte[] bArr, int i10) {
        if (v.f6245b || j10 > 3000) {
            Object[] objArr = new Object[5];
            objArr[0] = nVar;
            objArr[1] = Long.valueOf(j10);
            objArr[2] = bArr != null ? Integer.valueOf(bArr.length) : BuildConfig.TRAVIS;
            objArr[3] = Integer.valueOf(i10);
            objArr[4] = Integer.valueOf(nVar.getRetryPolicy().c());
            v.b("HTTP response for request=<%s> [lifetime=%d], [size=%s], [rc=%d], [retryCount=%s]", objArr);
        }
    }

    static b e(com.android.volley.n nVar, IOException iOException, long j10, f fVar, byte[] bArr) {
        if (iOException instanceof SocketTimeoutException) {
            return new b("socket", new t());
        }
        if (iOException instanceof MalformedURLException) {
            throw new RuntimeException("Bad URL " + nVar.getUrl(), iOException);
        }
        if (fVar == null) {
            if (nVar.shouldRetryConnectionErrors()) {
                return new b("connection", new com.android.volley.l());
            }
            throw new com.android.volley.l(iOException);
        }
        int d10 = fVar.d();
        v.c("Unexpected response code %d for %s", Integer.valueOf(d10), nVar.getUrl());
        if (bArr == null) {
            return new b("network", new com.android.volley.j());
        }
        com.android.volley.k kVar = new com.android.volley.k(d10, bArr, false, SystemClock.elapsedRealtime() - j10, fVar.c());
        if (d10 == 401 || d10 == 403) {
            return new b("auth", new com.android.volley.a(kVar));
        }
        if (d10 >= 400 && d10 <= 499) {
            throw new com.android.volley.d(kVar);
        }
        if (d10 < 500 || d10 > 599 || !nVar.shouldRetryServerErrors()) {
            throw new s(kVar);
        }
        return new b("server", new s(kVar));
    }
}
