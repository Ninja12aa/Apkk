package i1;

import android.content.pm.PackageInfo;
import android.os.Build;
import android.webkit.WebView;
import h1.AbstractC1443c;
import java.lang.reflect.InvocationTargetException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class h extends c {

    /* renamed from: d, reason: collision with root package name */
    public final Pattern f9987d;

    public h() {
        super("ALGORITHMIC_DARKENING", "ALGORITHMIC_DARKENING");
        this.f9987d = Pattern.compile("\\A\\d+");
    }

    @Override // i1.c
    public final boolean a() {
        return Build.VERSION.SDK_INT >= 33;
    }

    @Override // i1.c
    public final boolean b() {
        int i5;
        PackageInfo packageInfo;
        boolean b2 = super.b();
        if (!b2 || (i5 = Build.VERSION.SDK_INT) >= 29) {
            return b2;
        }
        int i6 = AbstractC1443c.f9903a;
        if (i5 >= 26) {
            packageInfo = WebView.getCurrentWebViewPackage();
        } else {
            try {
                packageInfo = AbstractC1443c.a();
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                packageInfo = null;
            }
        }
        if (packageInfo != null) {
            Matcher matcher = this.f9987d.matcher(packageInfo.versionName);
            if (matcher.find() && Integer.parseInt(packageInfo.versionName.substring(matcher.start(), matcher.end())) >= 105) {
                return true;
            }
        }
        return false;
    }
}
