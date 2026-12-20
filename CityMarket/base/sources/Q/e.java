package Q;

import android.content.Context;
import android.os.Build;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: compiled from: ContextUtil.java */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f6074a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HashMap f6075b = new HashMap();

    /* JADX INFO: compiled from: ContextUtil.java */
    public static class a {
        private a() {
        }

        public static Context a(Context context, String str) {
            return context.createAttributionContext(str);
        }

        public static String b(Context context) {
            return context.getAttributionTag();
        }
    }

    /* JADX INFO: compiled from: ContextUtil.java */
    public static class b {
        private b() {
        }

        public static Context a(Context context, int i10) {
            return context.createDeviceContext(i10);
        }

        public static int b(Context context) {
            return context.getDeviceId();
        }
    }

    private e() {
    }

    public static Context a(Context context) {
        Context applicationContext = context.getApplicationContext();
        int iHashCode = context.getApplicationContext().hashCode();
        int i10 = Build.VERSION.SDK_INT;
        Context context2 = null;
        String str = String.format("%d-%d-%s", Integer.valueOf(iHashCode), Integer.valueOf(i10 >= 34 ? b.b(context) : 0), i10 >= 30 ? a.b(context) : null);
        synchronized (f6074a) {
            try {
                HashMap map = f6075b;
                WeakReference weakReference = (WeakReference) map.get(str);
                if (weakReference != null) {
                    Context context3 = (Context) weakReference.get();
                    if (context3 != null) {
                        context2 = context3;
                    } else {
                        map.remove(str);
                    }
                }
                if (context2 != null) {
                    return context2;
                }
                if (i10 >= 34) {
                    applicationContext = b.a(applicationContext, b.b(context));
                }
                if (i10 >= 30) {
                    String strB = a.b(context);
                    if (!Objects.equals(strB, a.b(applicationContext))) {
                        applicationContext = a.a(applicationContext, strB);
                    }
                }
                map.put(str, new WeakReference(applicationContext));
                return applicationContext;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
