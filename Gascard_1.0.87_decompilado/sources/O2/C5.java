package O2;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class C5 {
    public static T0.k a(String str) {
        String group;
        String str2;
        if (str != null && !O5.h.m(str)) {
            Matcher matcher = Pattern.compile("(\\d+)(?:\\.(\\d+))(?:\\.(\\d+))(?:-(.+))?").matcher(str);
            if (matcher.matches() && (group = matcher.group(1)) != null) {
                int parseInt = Integer.parseInt(group);
                String group2 = matcher.group(2);
                if (group2 != null) {
                    int parseInt2 = Integer.parseInt(group2);
                    String group3 = matcher.group(3);
                    if (group3 != null) {
                        int parseInt3 = Integer.parseInt(group3);
                        if (matcher.group(4) != null) {
                            str2 = matcher.group(4);
                        } else {
                            str2 = "";
                        }
                        G5.i.e("description", str2);
                        return new T0.k(str2, parseInt, parseInt2, parseInt3);
                    }
                    return null;
                }
                return null;
            }
            return null;
        }
        return null;
    }
}
