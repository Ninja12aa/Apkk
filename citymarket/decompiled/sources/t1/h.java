package t1;

import android.content.Context;
import android.util.Pair;
import java.io.Closeable;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.ZipInputStream;
import k1.i;
import k1.r;
import k1.y;

/* loaded from: classes.dex */
public class h {

    /* renamed from: a, reason: collision with root package name */
    private final g f34224a;

    /* renamed from: b, reason: collision with root package name */
    private final f f34225b;

    public h(g gVar, f fVar) {
        this.f34224a = gVar;
        this.f34225b = fVar;
    }

    private i a(Context context, String str, String str2) {
        g gVar;
        Pair a10;
        if (str2 == null || (gVar = this.f34224a) == null || (a10 = gVar.a(str)) == null) {
            return null;
        }
        c cVar = (c) a10.first;
        InputStream inputStream = (InputStream) a10.second;
        y z10 = cVar == c.ZIP ? r.z(context, new ZipInputStream(inputStream), str2) : r.p(inputStream, str2);
        if (z10.b() != null) {
            return (i) z10.b();
        }
        return null;
    }

    private y b(Context context, String str, String str2) {
        w1.f.a("Fetching " + str);
        Closeable closeable = null;
        try {
            try {
                d a10 = this.f34225b.a(str);
                if (!a10.isSuccessful()) {
                    y yVar = new y((Throwable) new IllegalArgumentException(a10.i0()));
                    try {
                        a10.close();
                    } catch (IOException e10) {
                        w1.f.d("LottieFetchResult close failed ", e10);
                    }
                    return yVar;
                }
                y d10 = d(context, str, a10.n0(), a10.f0(), str2);
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Completed fetch from network. Success: ");
                sb2.append(d10.b() != null);
                w1.f.a(sb2.toString());
                try {
                    a10.close();
                } catch (IOException e11) {
                    w1.f.d("LottieFetchResult close failed ", e11);
                }
                return d10;
            } catch (Exception e12) {
                y yVar2 = new y((Throwable) e12);
                if (0 != 0) {
                    try {
                        closeable.close();
                    } catch (IOException e13) {
                        w1.f.d("LottieFetchResult close failed ", e13);
                    }
                }
                return yVar2;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                try {
                    closeable.close();
                } catch (IOException e14) {
                    w1.f.d("LottieFetchResult close failed ", e14);
                }
            }
            throw th;
        }
    }

    private y d(Context context, String str, InputStream inputStream, String str2, String str3) {
        y f10;
        c cVar;
        g gVar;
        if (str2 == null) {
            str2 = "application/json";
        }
        if (str2.contains("application/zip") || str2.contains("application/x-zip") || str2.contains("application/x-zip-compressed") || str.split("\\?")[0].endsWith(".lottie")) {
            w1.f.a("Handling zip response.");
            c cVar2 = c.ZIP;
            f10 = f(context, str, inputStream, str3);
            cVar = cVar2;
        } else {
            w1.f.a("Received json response.");
            cVar = c.JSON;
            f10 = e(str, inputStream, str3);
        }
        if (str3 != null && f10.b() != null && (gVar = this.f34224a) != null) {
            gVar.f(str, cVar);
        }
        return f10;
    }

    private y e(String str, InputStream inputStream, String str2) {
        g gVar;
        return (str2 == null || (gVar = this.f34224a) == null) ? r.p(inputStream, null) : r.p(new FileInputStream(gVar.g(str, inputStream, c.JSON).getAbsolutePath()), str);
    }

    private y f(Context context, String str, InputStream inputStream, String str2) {
        g gVar;
        return (str2 == null || (gVar = this.f34224a) == null) ? r.z(context, new ZipInputStream(inputStream), null) : r.z(context, new ZipInputStream(new FileInputStream(gVar.g(str, inputStream, c.ZIP))), str);
    }

    public y c(Context context, String str, String str2) {
        i a10 = a(context, str, str2);
        if (a10 != null) {
            return new y(a10);
        }
        w1.f.a("Animation for " + str + " not found in cache. Fetching from network.");
        return b(context, str, str2);
    }
}
