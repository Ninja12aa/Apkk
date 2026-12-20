package ha;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes3.dex */
public final class f implements Serializable {

    /* renamed from: b, reason: collision with root package name */
    public static final a f28741b = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final Pattern f28742a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public f(String str) {
        this(r2);
        aa.k.f(str, "pattern");
        Pattern compile = Pattern.compile(str);
        aa.k.e(compile, "compile(pattern)");
    }

    public final boolean a(CharSequence charSequence) {
        aa.k.f(charSequence, "input");
        return this.f28742a.matcher(charSequence).matches();
    }

    public final String b(CharSequence charSequence, String str) {
        aa.k.f(charSequence, "input");
        aa.k.f(str, "replacement");
        String replaceAll = this.f28742a.matcher(charSequence).replaceAll(str);
        aa.k.e(replaceAll, "nativePattern.matcher(in…).replaceAll(replacement)");
        return replaceAll;
    }

    public final List c(CharSequence charSequence, int i10) {
        aa.k.f(charSequence, "input");
        r.l0(i10);
        Matcher matcher = this.f28742a.matcher(charSequence);
        if (i10 == 1 || !matcher.find()) {
            return o9.n.d(charSequence.toString());
        }
        ArrayList arrayList = new ArrayList(i10 > 0 ? ea.g.c(i10, 10) : 10);
        int i11 = i10 - 1;
        int i12 = 0;
        do {
            arrayList.add(charSequence.subSequence(i12, matcher.start()).toString());
            i12 = matcher.end();
            if (i11 >= 0 && arrayList.size() == i11) {
                break;
            }
        } while (matcher.find());
        arrayList.add(charSequence.subSequence(i12, charSequence.length()).toString());
        return arrayList;
    }

    public String toString() {
        String pattern = this.f28742a.toString();
        aa.k.e(pattern, "nativePattern.toString()");
        return pattern;
    }

    public f(Pattern pattern) {
        aa.k.f(pattern, "nativePattern");
        this.f28742a = pattern;
    }
}
