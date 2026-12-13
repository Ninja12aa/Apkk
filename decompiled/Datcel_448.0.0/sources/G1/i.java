package G1;

import java.nio.charset.StandardCharsets;
import java.util.regex.Pattern;
import org.apache.tika.metadata.TikaCoreProperties;
import v0.C1342E;
import y0.AbstractC1527v;
import y0.C1521p;

/* loaded from: classes.dex */
public abstract class i {

    /* renamed from: a, reason: collision with root package name */
    public static final Pattern f2426a = Pattern.compile("^NOTE([ \t].*)?$");

    public static boolean a(C1521p c1521p) {
        c1521p.getClass();
        String l = c1521p.l(StandardCharsets.UTF_8);
        return l != null && l.startsWith("WEBVTT");
    }

    public static float b(String str) {
        if (str.endsWith("%")) {
            return Float.parseFloat(str.substring(0, str.length() - 1)) / 100.0f;
        }
        throw new NumberFormatException("Percentages must end with %");
    }

    public static long c(String str) {
        String str2 = AbstractC1527v.f17731a;
        String[] split = str.split("\\.", 2);
        long j9 = 0;
        for (String str3 : split[0].split(TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER, -1)) {
            j9 = (j9 * 60) + Long.parseLong(str3);
        }
        long j10 = j9 * 1000;
        if (split.length == 2) {
            String trim = split[1].trim();
            if (trim.length() != 3) {
                throw new IllegalArgumentException("Expected 3 decimal places, got: ".concat(trim));
            }
            j10 += Long.parseLong(trim);
        }
        return j10 * 1000;
    }

    public static void d(C1521p c1521p) {
        int i9 = c1521p.f17718b;
        if (a(c1521p)) {
            return;
        }
        c1521p.J(i9);
        throw C1342E.a(null, "Expected WEBVTT. Got " + c1521p.l(StandardCharsets.UTF_8));
    }
}
