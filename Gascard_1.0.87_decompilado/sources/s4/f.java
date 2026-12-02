package s4;

import android.util.Log;
import java.util.Locale;
import v2.v;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final String f12829a;

    /* renamed from: b, reason: collision with root package name */
    public final String f12830b;

    /* renamed from: c, reason: collision with root package name */
    public final int f12831c;

    public f(String str, int i6, String str2) {
        this.f12829a = str;
        this.f12830b = str2;
        this.f12831c = i6;
    }

    public void a(String str, Object... objArr) {
        if (this.f12831c <= 3) {
            Log.d(this.f12829a, b(str, objArr));
        }
    }

    public String b(String str, Object... objArr) {
        if (objArr.length > 0) {
            str = String.format(Locale.US, str, objArr);
        }
        return this.f12830b.concat(str);
    }

    public void c(String str, Object... objArr) {
        Log.w(this.f12829a, b(str, objArr));
    }

    public f(String str, String... strArr) {
        String sb;
        if (strArr.length == 0) {
            sb = "";
        } else {
            StringBuilder sb2 = new StringBuilder();
            sb2.append('[');
            for (String str2 : strArr) {
                if (sb2.length() > 1) {
                    sb2.append(",");
                }
                sb2.append(str2);
            }
            sb2.append("] ");
            sb = sb2.toString();
        }
        this.f12830b = sb;
        this.f12829a = str;
        v.b(str.length() <= 23, "tag \"%s\" is longer than the %d character maximum", str, 23);
        int i6 = 2;
        while (i6 <= 7 && !Log.isLoggable(this.f12829a, i6)) {
            i6++;
        }
        this.f12831c = i6;
    }
}
