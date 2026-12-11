package X2;

import H1.C0144a;
import android.net.Uri;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.io.File;

/* renamed from: X2.r3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0315r3 {
    public static final H1.F a(C0144a c0144a, Uri uri, N1.Q q2) {
        String path = uri.getPath();
        boolean equalsIgnoreCase = Constants.FILE.equalsIgnoreCase(uri.getScheme());
        H1.J j = H1.J.f1859T;
        if (equalsIgnoreCase && path != null) {
            H1.D d4 = new H1.D(ParcelFileDescriptor.open(new File(path), 268435456));
            Bundle bundle = new Bundle(1);
            bundle.putParcelable(Constants.FILE, d4);
            return new H1.F(c0144a, "me/staging_resources", bundle, j, q2);
        }
        if (!FirebaseAnalytics.Param.CONTENT.equalsIgnoreCase(uri.getScheme())) {
            throw new H1.q("The image Uri must be either a file:// or content:// Uri");
        }
        H1.D d6 = new H1.D(uri);
        Bundle bundle2 = new Bundle(1);
        bundle2.putParcelable(Constants.FILE, d6);
        return new H1.F(c0144a, "me/staging_resources", bundle2, j, q2);
    }
}
