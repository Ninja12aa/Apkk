package p5;

import B.j;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import java.io.IOException;
import java.util.IllegalFormatException;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import u7.AbstractC1330t;
import y0.C1521p;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public String f14960a;

    public e(String str, int i9) {
        switch (i9) {
            case 2:
                str.getClass();
                this.f14960a = str;
                break;
            case 3:
                this.f14960a = str;
                break;
            default:
                this.f14960a = AbstractC1330t.b("UID: [", Process.myUid(), "]  PID: [", Process.myPid(), "] ").concat(str);
                break;
        }
    }

    public static e c(C1521p c1521p) {
        String str;
        c1521p.K(2);
        int x8 = c1521p.x();
        int i9 = x8 >> 1;
        int x9 = ((c1521p.x() >> 3) & 31) | ((x8 & 1) << 5);
        if (i9 == 4 || i9 == 5 || i9 == 7 || i9 == 8) {
            str = "dvhe";
        } else if (i9 == 9) {
            str = "dvav";
        } else {
            if (i9 != 10) {
                return null;
            }
            str = "dav1";
        }
        StringBuilder b9 = j.b(str);
        b9.append(i9 < 10 ? ".0" : ".");
        b9.append(i9);
        b9.append(x9 < 10 ? ".0" : ".");
        b9.append(x9);
        return new e(b9.toString(), 3);
    }

    public static String f(String str, String str2, Object... objArr) {
        if (objArr.length > 0) {
            try {
                str2 = String.format(Locale.US, str2, objArr);
            } catch (IllegalFormatException e9) {
                Log.e("PlayCore", "Unable to format ".concat(String.valueOf(str2)), e9);
                str2 = str2 + " [" + TextUtils.join(", ", objArr) + "]";
            }
        }
        return AbstractC1330t.d(str, " : ", str2);
    }

    public void a(StringBuilder sb, Iterator it) {
        try {
            if (it.hasNext()) {
                Object next = it.next();
                Objects.requireNonNull(next);
                sb.append(next instanceof CharSequence ? (CharSequence) next : next.toString());
                while (it.hasNext()) {
                    sb.append((CharSequence) this.f14960a);
                    Object next2 = it.next();
                    Objects.requireNonNull(next2);
                    sb.append(next2 instanceof CharSequence ? (CharSequence) next2 : next2.toString());
                }
            }
        } catch (IOException e9) {
            throw new AssertionError(e9);
        }
    }

    public String b(List list) {
        Iterator it = list.iterator();
        StringBuilder sb = new StringBuilder();
        a(sb, it);
        return sb.toString();
    }

    public void d(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 4)) {
            Log.i("PlayCore", f(this.f14960a, str, objArr));
        }
    }

    public void e(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 5)) {
            Log.w("PlayCore", f(this.f14960a, str, objArr));
        }
    }
}
