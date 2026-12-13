package O0;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import v0.C1342E;
import y0.AbstractC1527v;

/* loaded from: classes.dex */
public final class C {

    /* renamed from: c, reason: collision with root package name */
    public static final C f4779c = new C(0, -9223372036854775807L);

    /* renamed from: d, reason: collision with root package name */
    public static final Pattern f4780d = Pattern.compile("npt[:=]([.\\d]+|now)\\s?-\\s?([.\\d]+)?");

    /* renamed from: a, reason: collision with root package name */
    public final long f4781a;

    /* renamed from: b, reason: collision with root package name */
    public final long f4782b;

    public C(long j9, long j10) {
        this.f4781a = j9;
        this.f4782b = j10;
    }

    public static C a(String str) {
        long parseFloat;
        Matcher matcher = f4780d.matcher(str);
        boolean matches = matcher.matches();
        Pattern pattern = A.f4767a;
        if (!matches) {
            throw C1342E.b(str, null);
        }
        String group = matcher.group(1);
        if (group == null) {
            throw C1342E.b(str, null);
        }
        String str2 = AbstractC1527v.f17731a;
        long parseFloat2 = group.equals("now") ? 0L : (long) (Float.parseFloat(group) * 1000.0f);
        String group2 = matcher.group(2);
        if (group2 != null) {
            try {
                parseFloat = (long) (Float.parseFloat(group2) * 1000.0f);
                if (parseFloat < parseFloat2) {
                    throw C1342E.b(str, null);
                }
            } catch (NumberFormatException e9) {
                throw C1342E.b(group2, e9);
            }
        } else {
            parseFloat = -9223372036854775807L;
        }
        return new C(parseFloat2, parseFloat);
    }
}
