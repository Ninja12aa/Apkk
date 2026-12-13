package P7;

import java.io.Serializable;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class f implements Serializable {
    private static final long serialVersionUID = 0;

    /* renamed from: a, reason: collision with root package name */
    public final String f5365a;

    /* renamed from: b, reason: collision with root package name */
    public final int f5366b;

    public f(String str, int i9) {
        this.f5365a = str;
        this.f5366b = i9;
    }

    private final Object readResolve() {
        Pattern compile = Pattern.compile(this.f5365a, this.f5366b);
        kotlin.jvm.internal.k.e(compile, "compile(...)");
        return new g(compile);
    }
}
