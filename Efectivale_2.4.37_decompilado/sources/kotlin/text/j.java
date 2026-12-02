package kotlin.text;

import java.io.Serializable;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class j implements Serializable {

    /* renamed from: e, reason: collision with root package name */
    public static final a f13384e = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private final Pattern f13385b;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a {
        public /* synthetic */ a(s5.f fVar) {
            this();
        }

        private a() {
        }
    }

    public j(Pattern pattern) {
        s5.h.f(pattern, "nativePattern");
        this.f13385b = pattern;
    }

    public final MatchResult a(CharSequence charSequence, int i6) {
        s5.h.f(charSequence, "input");
        Matcher region = this.f13385b.matcher(charSequence).useAnchoringBounds(false).useTransparentBounds(true).region(i6, charSequence.length());
        if (region.lookingAt()) {
            s5.h.c(region);
            return new h(region, charSequence);
        }
        return null;
    }

    public final boolean b(CharSequence charSequence) {
        s5.h.f(charSequence, "input");
        return this.f13385b.matcher(charSequence).matches();
    }

    public final String c(CharSequence charSequence, String str) {
        s5.h.f(charSequence, "input");
        s5.h.f(str, "replacement");
        String replaceAll = this.f13385b.matcher(charSequence).replaceAll(str);
        s5.h.e(replaceAll, "replaceAll(...)");
        return replaceAll;
    }

    public String toString() {
        String pattern = this.f13385b.toString();
        s5.h.e(pattern, "toString(...)");
        return pattern;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public j(String str) {
        this(r2);
        s5.h.f(str, "pattern");
        Pattern compile = Pattern.compile(str);
        s5.h.e(compile, "compile(...)");
    }
}
