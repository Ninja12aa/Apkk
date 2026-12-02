package O2;

import android.net.Uri;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import java.io.File;
import t1.C1693A;
import t1.C1696b;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class O5 {
    public static final C1693A a(C1696b c1696b, Uri uri, M1.Z z3) {
        String path = uri.getPath();
        if ("file".equalsIgnoreCase(uri.getScheme()) && path != null) {
            t1.z zVar = new t1.z(ParcelFileDescriptor.open(new File(path), 268435456));
            Bundle bundle = new Bundle(1);
            bundle.putParcelable("file", zVar);
            return new C1693A(c1696b, "me/staging_resources", bundle, t1.E.POST, z3);
        }
        if ("content".equalsIgnoreCase(uri.getScheme())) {
            t1.z zVar2 = new t1.z(uri);
            Bundle bundle2 = new Bundle(1);
            bundle2.putParcelable("file", zVar2);
            return new C1693A(c1696b, "me/staging_resources", bundle2, t1.E.POST, z3);
        }
        throw new t1.n("The image Uri must be either a file:// or content:// Uri");
    }
}
