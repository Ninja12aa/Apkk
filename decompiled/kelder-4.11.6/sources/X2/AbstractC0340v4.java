package X2;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: X2.v4, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0340v4 {
    public static k1.h a(String str) {
        String group;
        if (str == null || a5.o.h(str)) {
            return null;
        }
        Matcher matcher = Pattern.compile("(\\d+)(?:\\.(\\d+))(?:\\.(\\d+))(?:-(.+))?").matcher(str);
        if (!matcher.matches() || (group = matcher.group(1)) == null) {
            return null;
        }
        int parseInt = Integer.parseInt(group);
        String group2 = matcher.group(2);
        if (group2 == null) {
            return null;
        }
        int parseInt2 = Integer.parseInt(group2);
        String group3 = matcher.group(3);
        if (group3 == null) {
            return null;
        }
        int parseInt3 = Integer.parseInt(group3);
        String description = matcher.group(4) != null ? matcher.group(4) : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        kotlin.jvm.internal.l.e(description, "description");
        return new k1.h(parseInt, parseInt2, parseInt3, description);
    }
}
