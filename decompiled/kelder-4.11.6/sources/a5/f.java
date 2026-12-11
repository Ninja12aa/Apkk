package a5;

import java.io.Serializable;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class f implements Serializable {
    private static final long serialVersionUID = 0;

    /* renamed from: S, reason: collision with root package name */
    public final String f5281S;

    /* renamed from: T, reason: collision with root package name */
    public final int f5282T;

    public f(String str, int i5) {
        this.f5281S = str;
        this.f5282T = i5;
    }

    private final Object readResolve() {
        Pattern compile = Pattern.compile(this.f5281S, this.f5282T);
        kotlin.jvm.internal.l.e(compile, "compile(...)");
        return new g(compile);
    }
}
