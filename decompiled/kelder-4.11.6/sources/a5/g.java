package a5;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class g implements Serializable {

    /* renamed from: S, reason: collision with root package name */
    public final Pattern f5283S;

    public g(Pattern pattern) {
        this.f5283S = pattern;
    }

    private final void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization is supported via proxy only");
    }

    private final Object writeReplace() {
        Pattern pattern = this.f5283S;
        String pattern2 = pattern.pattern();
        kotlin.jvm.internal.l.e(pattern2, "pattern(...)");
        return new f(pattern2, pattern.flags());
    }

    public final String toString() {
        String pattern = this.f5283S.toString();
        kotlin.jvm.internal.l.e(pattern, "toString(...)");
        return pattern;
    }

    public g(String str) {
        Pattern compile = Pattern.compile(str);
        kotlin.jvm.internal.l.e(compile, "compile(...)");
        this.f5283S = compile;
    }
}
