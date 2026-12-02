package v2;

import M1.C0153z;
import android.util.Log;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: v2.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1846h {

    /* renamed from: b, reason: collision with root package name */
    public static final C0153z f13781b = new C0153z("LibraryVersion", "");

    /* renamed from: c, reason: collision with root package name */
    public static final C1846h f13782c = new C1846h();

    /* renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f13783a = new ConcurrentHashMap();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00d6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String a(String str) {
        IOException e5;
        Object obj;
        InputStream inputStream;
        C0153z c0153z = f13781b;
        v.e(str, "Please provide a valid libraryName");
        ConcurrentHashMap concurrentHashMap = this.f13783a;
        if (concurrentHashMap.containsKey(str)) {
            return (String) concurrentHashMap.get(str);
        }
        Properties properties = new Properties();
        ?? r7 = 0;
        r7 = 0;
        r7 = 0;
        r7 = 0;
        InputStream inputStream2 = null;
        try {
            try {
                inputStream = C1846h.class.getResourceAsStream("/" + str + ".properties");
            } catch (Throwable th) {
                th = th;
            }
        } catch (IOException e6) {
            e5 = e6;
            obj = null;
        }
        try {
            if (inputStream != null) {
                properties.load(inputStream);
                String property = properties.getProperty("version", null);
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 12 + String.valueOf(property).length());
                sb.append(str);
                sb.append(" version is ");
                sb.append(property);
                String sb2 = sb.toString();
                r7 = property;
                if (Log.isLoggable(c0153z.f2105a, 2)) {
                    Log.v("LibraryVersion", c0153z.c(sb2));
                    r7 = property;
                }
            } else {
                StringBuilder sb3 = new StringBuilder(String.valueOf(str).length() + 43);
                sb3.append("Failed to get app version for libraryName: ");
                sb3.append(str);
                String sb4 = sb3.toString();
                if (Log.isLoggable(c0153z.f2105a, 5)) {
                    Log.w("LibraryVersion", c0153z.c(sb4));
                }
            }
        } catch (IOException e7) {
            e5 = e7;
            Object obj2 = r7;
            inputStream2 = inputStream;
            obj = obj2;
            StringBuilder sb5 = new StringBuilder(String.valueOf(str).length() + 43);
            sb5.append("Failed to get app version for libraryName: ");
            sb5.append(str);
            c0153z.a("LibraryVersion", sb5.toString(), e5);
            InputStream inputStream3 = inputStream2;
            r7 = obj;
            inputStream = inputStream3;
            if (inputStream != null) {
            }
            if (r7 == 0) {
            }
            concurrentHashMap.put(str, r7);
            return r7;
        } catch (Throwable th2) {
            th = th2;
            r7 = inputStream;
            if (r7 != 0) {
                try {
                    r7.close();
                } catch (IOException unused) {
                }
            }
            throw th;
        }
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused2) {
            }
        }
        if (r7 == 0) {
            if (Log.isLoggable(c0153z.f2105a, 3)) {
                Log.d("LibraryVersion", c0153z.c(".properties file is dropped during release process. Failure to read app version is expected during Google internal testing where locally-built libraries are used"));
            }
            r7 = "UNKNOWN";
        }
        concurrentHashMap.put(str, r7);
        return r7;
    }
}
