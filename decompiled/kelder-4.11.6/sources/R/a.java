package R;

import android.text.TextUtils;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.math.BigInteger;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class a implements Comparable {

    /* renamed from: W, reason: collision with root package name */
    public static final a f2963W;

    /* renamed from: X, reason: collision with root package name */
    public static final a f2964X;

    /* renamed from: Y, reason: collision with root package name */
    public static final Pattern f2965Y;

    /* renamed from: S, reason: collision with root package name */
    public final int f2966S;

    /* renamed from: T, reason: collision with root package name */
    public final int f2967T;

    /* renamed from: U, reason: collision with root package name */
    public final int f2968U;

    /* renamed from: V, reason: collision with root package name */
    public final String f2969V;

    static {
        new a(1, 0, 0, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
        new a(1, 1, 0, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
        new a(1, 2, 0, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
        f2963W = new a(1, 3, 0, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
        f2964X = new a(1, 4, 0, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
        f2965Y = Pattern.compile("(\\d+)(?:\\.(\\d+))(?:\\.(\\d+))(?:\\-(.+))?");
    }

    public a(int i5, int i6, int i7, String str) {
        this.f2966S = i5;
        this.f2967T = i6;
        this.f2968U = i7;
        if (str == null) {
            throw new NullPointerException("Null description");
        }
        this.f2969V = str;
    }

    public static BigInteger a(a aVar) {
        return BigInteger.valueOf(aVar.f2966S).shiftLeft(32).or(BigInteger.valueOf(aVar.f2967T)).shiftLeft(32).or(BigInteger.valueOf(aVar.f2968U));
    }

    public static a b(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Matcher matcher = f2965Y.matcher(str);
        if (matcher.matches()) {
            return new a(Integer.parseInt(matcher.group(1)), Integer.parseInt(matcher.group(2)), Integer.parseInt(matcher.group(3)), matcher.group(4) != null ? matcher.group(4) : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
        }
        return null;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return a(this).compareTo(a((a) obj));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Integer.valueOf(this.f2966S).equals(Integer.valueOf(aVar.f2966S)) && Integer.valueOf(this.f2967T).equals(Integer.valueOf(aVar.f2967T)) && Integer.valueOf(this.f2968U).equals(Integer.valueOf(aVar.f2968U));
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f2966S), Integer.valueOf(this.f2967T), Integer.valueOf(this.f2968U));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(this.f2966S + "." + this.f2967T + "." + this.f2968U);
        String str = this.f2969V;
        if (!TextUtils.isEmpty(str)) {
            sb.append("-" + str);
        }
        return sb.toString();
    }
}
