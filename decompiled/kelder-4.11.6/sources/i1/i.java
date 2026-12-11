package i1;

import android.content.pm.PackageInfo;
import android.os.Build;
import android.webkit.WebView;
import h1.AbstractC1443c;
import h1.AbstractC1444d;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes.dex */
public final class i extends b {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f9988e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i(int i5, String str, String str2) {
        super(2, str, str2);
        this.f9988e = i5;
    }

    @Override // i1.c
    public final boolean b() {
        PackageInfo packageInfo;
        switch (this.f9988e) {
            case 0:
                if (!super.b()) {
                    return false;
                }
                int i5 = AbstractC1443c.f9903a;
                if (Build.VERSION.SDK_INT >= 26) {
                    packageInfo = WebView.getCurrentWebViewPackage();
                } else {
                    try {
                        packageInfo = AbstractC1443c.a();
                    } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                        packageInfo = null;
                    }
                }
                if (packageInfo == null) {
                    return false;
                }
                return (Build.VERSION.SDK_INT >= 28 ? k0.l.d(packageInfo) : (long) packageInfo.versionCode) >= 636700000;
            case 1:
                if (!super.b() || !AbstractC1444d.a("MULTI_PROCESS")) {
                    return false;
                }
                int i6 = AbstractC1443c.f9903a;
                if (j.f9989a.b()) {
                    return l.f9992a.getStatics().isMultiProcessEnabled();
                }
                throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
            default:
                if (AbstractC1444d.a("MULTI_PROFILE")) {
                    return super.b();
                }
                return false;
        }
    }
}
