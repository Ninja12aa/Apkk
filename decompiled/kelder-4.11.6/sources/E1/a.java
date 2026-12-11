package E1;

import F2.C;
import android.util.Log;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f1245a;

    /* renamed from: b, reason: collision with root package name */
    public final String f1246b;

    public /* synthetic */ a(String str, String str2) {
        this.f1245a = str;
        this.f1246b = str2;
    }

    public void a(String str, String str2, Exception exc) {
        if (Log.isLoggable(this.f1245a, 6)) {
            String str3 = this.f1246b;
            if (str3 != null) {
                str2 = str3.concat(str2);
            }
            Log.e(str, str2, exc);
        }
    }

    public a(String str) {
        C.c(str.length() <= 23, "tag \"%s\" is longer than the %d character maximum", str, 23);
        this.f1245a = str;
        this.f1246b = null;
    }
}
