package U4;

import B.j;
import android.util.Log;
import com.google.android.recaptcha.internal.zzln;
import com.google.crypto.tink.shaded.protobuf.C0596l;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.apache.tika.fork.ContentHandlerProxy;
import x5.C1491a;

/* loaded from: classes.dex */
public abstract /* synthetic */ class e {
    public static int a(String str) {
        String str2;
        for (int i9 : j.e(2)) {
            if (i9 == 1) {
                str2 = "Brightness.light";
            } else {
                if (i9 != 2) {
                    throw null;
                }
                str2 = "Brightness.dark";
            }
            if (str2.equals(str)) {
                return i9;
            }
        }
        throw new NoSuchFieldException(h("No such Brightness: ", str));
    }

    public static int b(String str) {
        for (int i9 : j.e(8)) {
            String str2 = null;
            switch (i9) {
                case 1:
                    break;
                case 2:
                    str2 = "HapticFeedbackType.lightImpact";
                    break;
                case 3:
                    str2 = "HapticFeedbackType.mediumImpact";
                    break;
                case 4:
                    str2 = "HapticFeedbackType.heavyImpact";
                    break;
                case 5:
                    str2 = "HapticFeedbackType.selectionClick";
                    break;
                case 6:
                    str2 = "HapticFeedbackType.successNotification";
                    break;
                case 7:
                    str2 = "HapticFeedbackType.warningNotification";
                    break;
                case 8:
                    str2 = "HapticFeedbackType.errorNotification";
                    break;
                default:
                    throw null;
            }
            if ((str2 == null && str == null) || (str2 != null && str2.equals(str))) {
                return i9;
            }
        }
        throw new NoSuchFieldException(h("No such HapticFeedbackType: ", str));
    }

    public static int c(String str) {
        String str2;
        for (int i9 : j.e(3)) {
            if (i9 == 1) {
                str2 = "SystemSoundType.click";
            } else if (i9 == 2) {
                str2 = "SystemSoundType.tick";
            } else {
                if (i9 != 3) {
                    throw null;
                }
                str2 = "SystemSoundType.alert";
            }
            if (str2.equals(str)) {
                return i9;
            }
        }
        throw new NoSuchFieldException(h("No such SoundType: ", str));
    }

    public static int d(int i9, int i10, int i11) {
        return zzln.zzA(i9) + i10 + i11;
    }

    public static int e(int i9, int i10, int i11, int i12) {
        return ((i9 * i10) / i11) + i12;
    }

    public static String f(String str, int i9, int i10, String str2) {
        return str + i9 + str2 + i10;
    }

    public static String g(String str, int i9, String str2) {
        return str + i9 + str2;
    }

    public static String h(String str, String str2) {
        return str + str2;
    }

    public static String i(String str, Throwable th, String str2, String str3) {
        return str + th + str2 + str3;
    }

    public static String j(StringBuilder sb, long j9, String str) {
        sb.append(j9);
        sb.append(str);
        return sb.toString();
    }

    public static StringBuilder k(String str, int i9, String str2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i9);
        sb.append(str2);
        return sb;
    }

    public static HashMap l(Class cls, C1491a c1491a) {
        HashMap hashMap = new HashMap();
        hashMap.put(cls, c1491a);
        return hashMap;
    }

    public static Map m(HashMap hashMap) {
        return Collections.unmodifiableMap(new HashMap(hashMap));
    }

    public static /* synthetic */ void n(Object obj) {
        if (obj != null) {
            throw new ClassCastException();
        }
    }

    public static void o(String str, String str2, String str3) {
        Log.e(str3, str + str2);
    }

    public static int p(int i9, int i10, int i11) {
        return C0596l.X(i9) + i10 + i11;
    }

    public static int q(int i9, int i10, int i11, int i12) {
        return C0596l.Y(i9) + i10 + i11 + i12;
    }

    public static /* synthetic */ String r(int i9) {
        switch (i9) {
            case 1:
                return "BEGIN_ARRAY";
            case 2:
                return "END_ARRAY";
            case 3:
                return "BEGIN_OBJECT";
            case 4:
                return "END_OBJECT";
            case 5:
                return "NAME";
            case 6:
                return "STRING";
            case 7:
                return "NUMBER";
            case 8:
                return "BOOLEAN";
            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                return "NULL";
            case 10:
                return "END_DOCUMENT";
            default:
                return "null";
        }
    }
}
