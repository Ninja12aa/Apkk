package J5;

import android.util.Log;
import java.util.Arrays;
import java.util.regex.Pattern;
import u7.AbstractC1330t;

/* loaded from: classes.dex */
public final class G {

    /* renamed from: d, reason: collision with root package name */
    public static final Pattern f3846d = Pattern.compile("[a-zA-Z0-9-_.~%]{1,900}");

    /* renamed from: a, reason: collision with root package name */
    public final String f3847a;

    /* renamed from: b, reason: collision with root package name */
    public final String f3848b;

    /* renamed from: c, reason: collision with root package name */
    public final String f3849c;

    public G(String str, String str2) {
        String str3;
        if (str2 == null || !str2.startsWith("/topics/")) {
            str3 = str2;
        } else {
            Log.w("FirebaseMessaging", "Format /topics/topic-name is deprecated. Only 'topic-name' should be used in " + str + ".");
            str3 = str2.substring(8);
        }
        if (str3 == null || !f3846d.matcher(str3).matches()) {
            throw new IllegalArgumentException(B2.v.k("Invalid topic name: ", str3, " does not match the allowed format [a-zA-Z0-9-_.~%]{1,900}."));
        }
        this.f3847a = str3;
        this.f3848b = str;
        this.f3849c = AbstractC1330t.d(str, "!", str2);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof G)) {
            return false;
        }
        G g2 = (G) obj;
        return this.f3847a.equals(g2.f3847a) && this.f3848b.equals(g2.f3848b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f3848b, this.f3847a});
    }
}
