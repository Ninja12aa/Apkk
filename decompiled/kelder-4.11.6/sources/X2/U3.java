package X2;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* loaded from: classes.dex */
public abstract class U3 {
    public static final String a(Object obj, String str) {
        String str2;
        if (obj instanceof String) {
            str2 = (String) obj;
        } else {
            String name = obj.getClass().getName();
            if (obj instanceof Class) {
                name = ((Class) obj).getName();
            }
            String[] split = name.split("\\.");
            int length = split.length;
            str2 = length == 0 ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING : split[length - 1];
        }
        return "[" + str2 + "] " + str;
    }
}
