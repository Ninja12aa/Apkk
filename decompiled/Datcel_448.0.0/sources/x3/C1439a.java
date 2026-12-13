package x3;

import android.util.Log;
import java.util.Locale;
import org.apache.tika.utils.StringUtils;

/* renamed from: x3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1439a {

    /* renamed from: a, reason: collision with root package name */
    public final String f17477a;

    /* renamed from: b, reason: collision with root package name */
    public final String f17478b;

    /* renamed from: c, reason: collision with root package name */
    public final int f17479c;

    public C1439a(String str, String... strArr) {
        String sb;
        if (strArr.length == 0) {
            sb = StringUtils.EMPTY;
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
        this.f17478b = sb;
        this.f17477a = str;
        int length = str.length();
        Object[] objArr = {str, 23};
        if (length > 23) {
            throw new IllegalArgumentException(String.format("tag \"%s\" is longer than the %d character maximum", objArr));
        }
        int i9 = 2;
        while (i9 <= 7 && !Log.isLoggable(this.f17477a, i9)) {
            i9++;
        }
        this.f17479c = i9;
    }

    public final void a(String str, Object... objArr) {
        if (this.f17479c <= 3) {
            Log.d(this.f17477a, d(str, objArr));
        }
    }

    public final void b(String str, Exception exc, Object... objArr) {
        Log.e(this.f17477a, d(str, objArr), exc);
    }

    public final void c(String str, Object... objArr) {
        Log.e(this.f17477a, d(str, objArr));
    }

    public final String d(String str, Object... objArr) {
        if (objArr.length > 0) {
            str = String.format(Locale.US, str, objArr);
        }
        return this.f17478b.concat(str);
    }

    public final void e(String str, Object... objArr) {
        if (this.f17479c <= 2) {
            Log.v(this.f17477a, d(str, objArr));
        }
    }

    public final void f(String str, Object... objArr) {
        Log.w(this.f17477a, d(str, objArr));
    }
}
