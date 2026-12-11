package h1;

import android.content.pm.PackageInfo;
import android.net.Uri;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.WeakHashMap;

/* renamed from: h1.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1443c {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f9903a = 0;

    static {
        Uri.parse("*");
        Uri.parse(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
        new WeakHashMap();
    }

    public static PackageInfo a() {
        return (PackageInfo) Class.forName("android.webkit.WebViewFactory").getMethod("getLoadedPackageInfo", new Class[0]).invoke(null, new Object[0]);
    }
}
