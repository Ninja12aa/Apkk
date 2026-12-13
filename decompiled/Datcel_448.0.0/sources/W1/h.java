package W1;

import android.content.pm.PackageInfo;
import android.os.Build;
import android.webkit.WebView;
import java.lang.reflect.InvocationTargetException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class h extends c {

    /* renamed from: d, reason: collision with root package name */
    public final Pattern f7249d;

    public h() {
        super("ALGORITHMIC_DARKENING", "ALGORITHMIC_DARKENING");
        this.f7249d = Pattern.compile("\\A\\d+");
    }

    @Override // W1.c
    public final boolean a() {
        return Build.VERSION.SDK_INT >= 33;
    }

    @Override // W1.c
    public final boolean b() {
        int i9;
        PackageInfo packageInfo;
        boolean b9 = super.b();
        if (!b9 || (i9 = Build.VERSION.SDK_INT) >= 29) {
            return b9;
        }
        int i10 = V1.a.f7024a;
        if (i9 >= 26) {
            packageInfo = WebView.getCurrentWebViewPackage();
        } else {
            try {
                packageInfo = V1.a.a();
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                packageInfo = null;
            }
        }
        if (packageInfo == null) {
            return false;
        }
        Matcher matcher = this.f7249d.matcher(packageInfo.versionName);
        return matcher.find() && Integer.parseInt(packageInfo.versionName.substring(matcher.start(), matcher.end())) >= 105;
    }
}
