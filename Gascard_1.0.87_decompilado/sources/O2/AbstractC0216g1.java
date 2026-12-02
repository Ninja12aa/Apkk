package O2;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Arrays;
import java.util.Iterator;
import o4.C1501b;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import t1.C1693A;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O2.g1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0216g1 {
    public static final void a(String str) {
        File b6 = b();
        if (b6 != null && str != null) {
            new File(b6, str).delete();
        }
    }

    public static final File b() {
        File file = new File(t1.s.a().getCacheDir(), "instrument");
        if (!file.exists() && !file.mkdirs()) {
            return null;
        }
        return file;
    }

    public static final boolean c(StackTraceElement stackTraceElement) {
        String className = stackTraceElement.getClassName();
        G5.i.e("element.className", className);
        if (!O5.p.g(className, "com.facebook")) {
            String className2 = stackTraceElement.getClassName();
            G5.i.e("element.className", className2);
            if (!O5.p.g(className2, "com.meta")) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static final boolean d(Thread thread) {
        StackTraceElement[] stackTrace = thread.getStackTrace();
        if (stackTrace != null) {
            for (StackTraceElement stackTraceElement : stackTrace) {
                G5.i.e("element", stackTraceElement);
                if (c(stackTraceElement)) {
                    String className = stackTraceElement.getClassName();
                    G5.i.e("element.className", className);
                    if (!O5.p.g(className, "com.facebook.appevents.codeless")) {
                        String className2 = stackTraceElement.getClassName();
                        G5.i.e("element.className", className2);
                        if (!O5.p.g(className2, "com.facebook.appevents.suggestedevents")) {
                            return true;
                        }
                    }
                    String methodName = stackTraceElement.getMethodName();
                    G5.i.e("element.methodName", methodName);
                    if (O5.p.g(methodName, "onClick")) {
                        continue;
                    } else {
                        String methodName2 = stackTraceElement.getMethodName();
                        G5.i.e("element.methodName", methodName2);
                        if (O5.p.g(methodName2, "onItemClick")) {
                            continue;
                        } else {
                            String methodName3 = stackTraceElement.getMethodName();
                            G5.i.e("element.methodName", methodName3);
                            if (!O5.p.g(methodName3, "onTouch")) {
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
        File b6 = b();
        if (b6 != null) {
            try {
                return new JSONObject(M1.T.H(new FileInputStream(new File(b6, str))));
            } catch (Exception unused) {
                a(str);
            }
        }
        return null;
    }

    public static final void f(String str, JSONArray jSONArray, t1.w wVar) {
        if (jSONArray.length() != 0) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(str, jSONArray.toString());
                JSONObject o6 = M1.T.o();
                if (o6 != null) {
                    Iterator<String> keys = o6.keys();
                    while (keys.hasNext()) {
                        String next = keys.next();
                        jSONObject.put(next, o6.get(next));
                    }
                }
                String str2 = C1693A.j;
                C1501b.w(null, String.format("%s/instruments", Arrays.copyOf(new Object[]{t1.s.b()}, 1)), jSONObject, wVar).d();
            } catch (JSONException unused) {
            }
        }
    }

    public static final void g(String str, String str2) {
        File b6 = b();
        if (b6 != null && str != null && str2 != null) {
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(new File(b6, str));
                byte[] bytes = str2.getBytes(O5.a.f3301a);
                G5.i.e("this as java.lang.String).getBytes(charset)", bytes);
                fileOutputStream.write(bytes);
                fileOutputStream.close();
            } catch (Exception unused) {
            }
        }
    }
}
