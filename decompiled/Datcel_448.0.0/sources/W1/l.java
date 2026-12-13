package W1;

import D0.n;
import java.lang.reflect.InvocationTargetException;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
import r2.AbstractC1198l;

/* loaded from: classes.dex */
public abstract class l {

    /* renamed from: a, reason: collision with root package name */
    public static final m f7254a;

    static {
        m eVar;
        try {
            eVar = new n((WebViewProviderFactoryBoundaryInterface) p8.a.a(WebViewProviderFactoryBoundaryInterface.class, AbstractC1198l.e()), 21);
        } catch (ClassNotFoundException unused) {
            eVar = new e();
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e9) {
            throw new RuntimeException(e9);
        }
        f7254a = eVar;
    }
}
