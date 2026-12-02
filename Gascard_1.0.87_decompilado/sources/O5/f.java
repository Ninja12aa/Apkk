package O5;

import java.io.Serializable;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class f implements Serializable {

    /* renamed from: H, reason: collision with root package name */
    public final String f3318H;

    /* renamed from: L, reason: collision with root package name */
    public final int f3319L;

    public f(String str, int i6) {
        this.f3318H = str;
        this.f3319L = i6;
    }

    private final Object readResolve() {
        Pattern compile = Pattern.compile(this.f3318H, this.f3319L);
        G5.i.e("compile(...)", compile);
        return new g(compile);
    }
}
