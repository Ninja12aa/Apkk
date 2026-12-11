package X2;

import a5.AbstractC0617a;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Arrays;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class M2 {
    public static final void a(String str) {
        File b2 = b();
        if (b2 == null || str == null) {
            return;
        }
        new File(b2, str).delete();
    }

    public static final File b() {
        File file = new File(H1.w.a().getCacheDir(), "instrument");
        if (file.exists() || file.mkdirs()) {
            return file;
        }
        return null;
    }

    public static final boolean c(StackTraceElement stackTraceElement) {
        String className = stackTraceElement.getClassName();
        kotlin.jvm.internal.l.e(className, "element.className");
        if (a5.o.o(className, "com.facebook")) {
            return true;
        }
        String className2 = stackTraceElement.getClassName();
        kotlin.jvm.internal.l.e(className2, "element.className");
        return a5.o.o(className2, "com.meta");
    }

    public static final boolean d(Thread thread) {
        StackTraceElement[] stackTrace = thread.getStackTrace();
        if (stackTrace != null) {
            for (StackTraceElement element : stackTrace) {
                kotlin.jvm.internal.l.e(element, "element");
                if (c(element)) {
                    String className = element.getClassName();
                    kotlin.jvm.internal.l.e(className, "element.className");
                    if (!a5.o.o(className, "com.facebook.appevents.codeless")) {
                        String className2 = element.getClassName();
                        kotlin.jvm.internal.l.e(className2, "element.className");
                        if (!a5.o.o(className2, "com.facebook.appevents.suggestedevents")) {
                            return true;
                        }
                    }
                    String methodName = element.getMethodName();
                    kotlin.jvm.internal.l.e(methodName, "element.methodName");
                    if (a5.o.o(methodName, "onClick")) {
                        continue;
                    } else {
                        String methodName2 = element.getMethodName();
                        kotlin.jvm.internal.l.e(methodName2, "element.methodName");
                        if (a5.o.o(methodName2, "onItemClick")) {
                            continue;
                        } else {
                            String methodName3 = element.getMethodName();
                            kotlin.jvm.internal.l.e(methodName3, "element.methodName");
                            if (!a5.o.o(methodName3, "onTouch")) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public static final JSONObject e(String str) {
        File b2 = b();
        if (b2 == null) {
            return null;
        }
        try {
            return new JSONObject(N1.K.G(new FileInputStream(new File(b2, str))));
        } catch (Exception unused) {
            a(str);
            return null;
        }
    }

    public static final void f(String str, JSONArray jSONArray, H1.A a3) {
        if (jSONArray.length() == 0) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(str, jSONArray.toString());
            JSONObject n4 = N1.K.n();
            if (n4 != null) {
                Iterator<String> keys = n4.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    jSONObject.put(next, n4.get(next));
                }
            }
            String str2 = H1.F.j;
            W2.u.q(null, String.format("%s/instruments", Arrays.copyOf(new Object[]{H1.w.b()}, 1)), jSONObject, a3).d();
        } catch (JSONException unused) {
        }
    }

    public static final void g(String str, String str2) {
        File b2 = b();
        if (b2 == null || str == null || str2 == null) {
            return;
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(b2, str));
            byte[] bytes = str2.getBytes(AbstractC0617a.f5265a);
            kotlin.jvm.internal.l.e(bytes, "this as java.lang.String).getBytes(charset)");
            fileOutputStream.write(bytes);
            fileOutputStream.close();
        } catch (Exception unused) {
        }
    }
}
