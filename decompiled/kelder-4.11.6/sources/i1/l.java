package i1;

import U2.C0184d;
import X2.AbstractC0311q4;
import java.lang.reflect.InvocationTargetException;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;

/* loaded from: classes.dex */
public abstract class l {

    /* renamed from: a, reason: collision with root package name */
    public static final m f9992a;

    static {
        m eVar;
        try {
            eVar = new C0184d(29, (WebViewProviderFactoryBoundaryInterface) B5.a.a(WebViewProviderFactoryBoundaryInterface.class, AbstractC0311q4.a()));
        } catch (ClassNotFoundException unused) {
            eVar = new e();
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e6) {
            throw new RuntimeException(e6);
        }
        f9992a = eVar;
    }
}
