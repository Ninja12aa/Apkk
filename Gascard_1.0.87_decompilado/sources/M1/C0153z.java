package M1;

import android.util.Log;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: M1.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0153z {

    /* renamed from: a, reason: collision with root package name */
    public final String f2105a;

    /* renamed from: b, reason: collision with root package name */
    public final String f2106b;

    public /* synthetic */ C0153z(String str, String str2, boolean z3) {
        this.f2105a = str;
        this.f2106b = str2;
    }

    public void a(String str, String str2, Exception exc) {
        if (Log.isLoggable(this.f2105a, 6)) {
            Log.e(str, c(str2), exc);
        }
    }

    public void b(String str) {
        if (Log.isLoggable(this.f2105a, 4)) {
            Log.i("AutoZoom", c(str));
        }
    }

    public String c(String str) {
        String str2 = this.f2106b;
        if (str2 == null) {
            return str;
        }
        return str2.concat(str);
    }

    public C0153z(String str, String str2) {
        v2.v.b(str.length() <= 23, "tag \"%s\" is longer than the %d character maximum", str, 23);
        this.f2105a = str;
        this.f2106b = (str2 == null || str2.length() <= 0) ? null : str2;
    }
}
