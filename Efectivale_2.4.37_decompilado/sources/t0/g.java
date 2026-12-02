package t0;

import a1.j;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import com.bumptech.glide.load.Option;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.Resource;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class g implements ResourceDecoder {

    /* renamed from: b, reason: collision with root package name */
    public static final Option f14650b = Option.e("com.bumptech.glide.load.resource.bitmap.Downsampler.Theme");

    /* renamed from: a, reason: collision with root package name */
    private final Context f14651a;

    public g(Context context) {
        this.f14651a = context.getApplicationContext();
    }

    private Context d(Uri uri, String str) {
        if (str.equals(this.f14651a.getPackageName())) {
            return this.f14651a;
        }
        try {
            return this.f14651a.createPackageContext(str, 0);
        } catch (PackageManager.NameNotFoundException e6) {
            if (str.contains(this.f14651a.getPackageName())) {
                return this.f14651a;
            }
            throw new IllegalArgumentException("Failed to obtain context or unrecognized Uri format for: " + uri, e6);
        }
    }

    private int e(Uri uri) {
        try {
            return Integer.parseInt(uri.getPathSegments().get(0));
        } catch (NumberFormatException e6) {
            throw new IllegalArgumentException("Unrecognized Uri format: " + uri, e6);
        }
    }

    private int f(Context context, Uri uri) {
        List<String> pathSegments = uri.getPathSegments();
        String authority = uri.getAuthority();
        String str = pathSegments.get(0);
        String str2 = pathSegments.get(1);
        int identifier = context.getResources().getIdentifier(str2, str, authority);
        if (identifier == 0) {
            identifier = Resources.getSystem().getIdentifier(str2, str, "android");
        }
        if (identifier != 0) {
            return identifier;
        }
        throw new IllegalArgumentException("Failed to find resource id for: " + uri);
    }

    private int g(Context context, Uri uri) {
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments.size() == 2) {
            return f(context, uri);
        }
        if (pathSegments.size() == 1) {
            return e(uri);
        }
        throw new IllegalArgumentException("Unrecognized Uri format: " + uri);
    }

    @Override // com.bumptech.glide.load.ResourceDecoder
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Resource b(Uri uri, int i6, int i7, com.bumptech.glide.load.e eVar) {
        Resources.Theme theme;
        Drawable a7;
        String authority = uri.getAuthority();
        if (!TextUtils.isEmpty(authority)) {
            Context d6 = d(uri, authority);
            int g6 = g(d6, uri);
            if (((String) j.e(authority)).equals(this.f14651a.getPackageName())) {
                theme = (Resources.Theme) eVar.c(f14650b);
            } else {
                theme = null;
            }
            if (theme == null) {
                a7 = d.b(this.f14651a, d6, g6);
            } else {
                a7 = d.a(this.f14651a, g6, theme);
            }
            return f.f(a7);
        }
        throw new IllegalStateException("Package name for " + uri + " is null or empty");
    }

    @Override // com.bumptech.glide.load.ResourceDecoder
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public boolean a(Uri uri, com.bumptech.glide.load.e eVar) {
        String scheme = uri.getScheme();
        if (scheme != null && scheme.equals("android.resource")) {
            return true;
        }
        return false;
    }
}
