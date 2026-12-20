package e;

import aa.g;
import android.os.Build;
import android.os.ext.SdkExtensions;

/* loaded from: classes.dex */
public abstract class c extends e.a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f26502a = new a(null);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final boolean a() {
            int extensionVersion;
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 33) {
                return true;
            }
            if (i10 >= 30) {
                extensionVersion = SdkExtensions.getExtensionVersion(30);
                if (extensionVersion >= 2) {
                    return true;
                }
            }
            return false;
        }
    }

    public static final boolean d() {
        return f26502a.a();
    }
}
