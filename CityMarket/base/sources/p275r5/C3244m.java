package p275r5;

import android.util.Log;
import androidx.annotation.NonNull;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.medallia.digital.mobilesdk.W0;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: r5.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class C3244m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C3241j f35613b = new C3241j("LibraryVersion", "");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C3244m f35614c = new C3244m();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f35615a = new ConcurrentHashMap();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r9v1 */
    @NonNull
    @Deprecated
    public final String a(@NonNull String str) throws Throwable {
        IOException e10;
        ?? r10;
        InputStream resourceAsStream;
        String property;
        C3241j c3241j = f35613b;
        C3247p.f(str, "Please provide a valid libraryName");
        ConcurrentHashMap concurrentHashMap = this.f35615a;
        if (concurrentHashMap.containsKey(str)) {
            return (String) concurrentHashMap.get(str);
        }
        Properties properties = new Properties();
        ?? r11 = 0;
        r11 = 0;
        r11 = 0;
        InputStream inputStream = null;
        try {
            try {
                resourceAsStream = C3244m.class.getResourceAsStream(W0.f24417c + str + ".properties");
                try {
                    if (resourceAsStream != null) {
                        properties.load(resourceAsStream);
                        property = properties.getProperty("version", null);
                        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 12 + String.valueOf(property).length());
                        sb2.append(str);
                        sb2.append(" version is ");
                        sb2.append(property);
                        String string = sb2.toString();
                        if (Log.isLoggable(c3241j.f35598a, 2)) {
                            r11 = property;
                            Log.v("LibraryVersion", c3241j.f(string));
                            r11 = property;
                        }
                    } else {
                        StringBuilder sb3 = new StringBuilder(String.valueOf(str).length() + 43);
                        sb3.append("Failed to get app version for libraryName: ");
                        sb3.append(str);
                        c3241j.e("LibraryVersion", sb3.toString());
                    }
                    r11 = property;
                } catch (IOException e11) {
                    e10 = e11;
                    ?? r12 = r11;
                    inputStream = resourceAsStream;
                    r10 = r12;
                    StringBuilder sb4 = new StringBuilder(String.valueOf(str).length() + 43);
                    sb4.append("Failed to get app version for libraryName: ");
                    sb4.append(str);
                    c3241j.c("LibraryVersion", sb4.toString(), e10);
                    InputStream inputStream2 = inputStream;
                    r11 = r10;
                    resourceAsStream = inputStream2;
                } catch (Throwable th) {
                    th = th;
                    r11 = resourceAsStream;
                    if (r11 != 0) {
                        try {
                            r11.close();
                        } catch (IOException unused) {
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e12) {
            e10 = e12;
            r10 = 0;
        }
        if (resourceAsStream != null) {
            try {
                resourceAsStream.close();
            } catch (IOException unused2) {
            }
        }
        if (r11 == 0) {
            c3241j.a("LibraryVersion", ".properties file is dropped during release process. Failure to read app version is expected during Google internal testing where locally-built libraries are used");
            r11 = GrsBaseInfo.CountryCodeSource.UNKNOWN;
        }
        concurrentHashMap.put(str, r11);
        return r11;
    }
}
