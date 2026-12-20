package C1;

import android.os.Build;
import android.webkit.WebView;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;

/* JADX INFO: compiled from: WebViewGlueCommunicator.java */
/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: compiled from: WebViewGlueCommunicator.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final l f958a = new l(b.f959a.getWebkitToCompatConverter());

        private a() {
        }
    }

    /* JADX INFO: compiled from: WebViewGlueCommunicator.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final j f959a;

        static {
            j dVar;
            try {
                dVar = new k((WebViewProviderFactoryBoundaryInterface) Qe.a.a(WebViewProviderFactoryBoundaryInterface.class, i.a()));
            } catch (ClassNotFoundException unused) {
                dVar = new d();
            } catch (IllegalAccessException e10) {
                e = e10;
                throw new RuntimeException(e);
            } catch (NoSuchMethodException e11) {
                e = e11;
                throw new RuntimeException(e);
            } catch (InvocationTargetException e12) {
                e = e12;
                throw new RuntimeException(e);
            }
            f959a = dVar;
        }

        private b() {
        }
    }

    private i() {
    }

    public static InvocationHandler a() {
        ClassLoader classLoader;
        if (Build.VERSION.SDK_INT >= 28) {
            classLoader = WebView.getWebViewClassLoader();
        } else {
            try {
                Method declaredMethod = WebView.class.getDeclaredMethod("getFactory", null);
                declaredMethod.setAccessible(true);
                classLoader = declaredMethod.invoke(null, null).getClass().getClassLoader();
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e10) {
                throw new RuntimeException(e10);
            }
        }
        return (InvocationHandler) Class.forName("org.chromium.support_lib_glue.SupportLibReflectionUtil", false, classLoader).getDeclaredMethod("createWebViewProviderFactory", null).invoke(null, null);
    }
}
