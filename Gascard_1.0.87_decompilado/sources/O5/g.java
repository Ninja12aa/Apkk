package O5;

import java.io.Serializable;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class g implements Serializable {

    /* renamed from: H, reason: collision with root package name */
    public final Pattern f3320H;

    public g(Pattern pattern) {
        this.f3320H = pattern;
    }

    private final Object writeReplace() {
        Pattern pattern = this.f3320H;
        String pattern2 = pattern.pattern();
        G5.i.e("pattern(...)", pattern2);
        return new f(pattern2, pattern.flags());
    }

    public final String toString() {
        String pattern = this.f3320H.toString();
        G5.i.e("toString(...)", pattern);
        return pattern;
    }

    public g(String str) {
        Pattern compile = Pattern.compile(str);
        G5.i.e("compile(...)", compile);
        this.f3320H = compile;
    }
}
