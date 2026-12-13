package V1;

import android.content.pm.PackageInfo;
import android.net.Uri;
import java.util.WeakHashMap;
import org.apache.tika.utils.StringUtils;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f7024a = 0;

    static {
        Uri.parse("*");
        Uri.parse(StringUtils.EMPTY);
        new WeakHashMap();
    }

    public static PackageInfo a() {
        return (PackageInfo) Class.forName("android.webkit.WebViewFactory").getMethod("getLoadedPackageInfo", new Class[0]).invoke(null, new Object[0]);
    }
}
