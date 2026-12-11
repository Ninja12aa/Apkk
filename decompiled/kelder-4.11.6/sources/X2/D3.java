package X2;

import java.util.logging.Level;
import java.util.logging.Logger;
import u.AbstractC1781v;

/* loaded from: classes.dex */
public abstract class D3 {
    public static String a(String str, Object... objArr) {
        int length;
        int length2;
        int indexOf;
        String e6;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            length = objArr.length;
            if (i6 >= length) {
                break;
            }
            Object obj = objArr[i6];
            if (obj == null) {
                e6 = "null";
            } else {
                try {
                    e6 = obj.toString();
                } catch (Exception e7) {
                    String str2 = obj.getClass().getName() + "@" + Integer.toHexString(System.identityHashCode(obj));
                    Logger.getLogger("com.google.common.base.Strings").logp(Level.WARNING, "com.google.common.base.Strings", "lenientToString", "Exception during lenientFormat for ".concat(str2), (Throwable) e7);
                    e6 = AbstractC1781v.e("<", str2, " threw ", e7.getClass().getName(), ">");
                }
            }
            objArr[i6] = e6;
            i6++;
        }
        StringBuilder sb = new StringBuilder(str.length() + (length * 16));
        int i7 = 0;
        while (true) {
            length2 = objArr.length;
            if (i5 >= length2 || (indexOf = str.indexOf("%s", i7)) == -1) {
                break;
            }
            sb.append((CharSequence) str, i7, indexOf);
            sb.append(objArr[i5]);
            i5++;
            i7 = indexOf + 2;
        }
        sb.append((CharSequence) str, i7, str.length());
        if (i5 < length2) {
            sb.append(" [");
            sb.append(objArr[i5]);
            for (int i8 = i5 + 1; i8 < objArr.length; i8++) {
                sb.append(", ");
                sb.append(objArr[i8]);
            }
            sb.append(']');
        }
        return sb.toString();
    }

    public static boolean b(String str) {
        return str == null || str.isEmpty();
    }
}
