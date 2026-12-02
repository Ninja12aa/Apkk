package O2;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.regex.Pattern;
import u1.C1770e;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O2.e8, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0203e8 {
    public static void a(String str) {
        boolean contains;
        G5.i.f("identifier", str);
        if (str.length() != 0 && str.length() <= 40) {
            HashSet hashSet = C1770e.f13442Y;
            synchronized (hashSet) {
                contains = hashSet.contains(str);
            }
            if (!contains) {
                Pattern compile = Pattern.compile("^[0-9a-zA-Z_]+[0-9a-zA-Z _-]*$");
                G5.i.e("compile(...)", compile);
                if (compile.matcher(str).matches()) {
                    synchronized (hashSet) {
                        hashSet.add(str);
                    }
                    return;
                }
                throw new t1.n(String.format("Skipping event named '%s' due to illegal name - must be under 40 chars and alphanumeric, _, - or space, and not start with a space or hyphen.", Arrays.copyOf(new Object[]{str}, 1)));
            }
            return;
        }
        throw new t1.n(String.format(Locale.ROOT, "Identifier '%s' must be less than %d characters", Arrays.copyOf(new Object[]{str, 40}, 2)));
    }
}
