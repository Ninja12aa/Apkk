package X2;

import java.util.logging.Level;
import java.util.logging.Logger;
import u.AbstractC1781v;

/* renamed from: X2.e3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0238e3 {
    public static String a(String str, Object... objArr) {
        int length;
        int length2;
        int indexOf;
        String sb;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            length = objArr.length;
            if (i6 >= length) {
                break;
            }
            Object obj = objArr[i6];
            if (obj == null) {
                sb = "null";
            } else {
                try {
                    sb = obj.toString();
                } catch (Exception e6) {
                    String name = obj.getClass().getName();
                    String hexString = Integer.toHexString(System.identityHashCode(obj));
                    String f6 = AbstractC1781v.f(new StringBuilder(name.length() + 1 + String.valueOf(hexString).length()), name, "@", hexString);
                    Logger.getLogger("com.google.common.base.Strings").logp(Level.WARNING, "com.google.common.base.Strings", "lenientToString", "Exception during lenientFormat for ".concat(f6), (Throwable) e6);
                    String name2 = e6.getClass().getName();
                    StringBuilder sb2 = new StringBuilder(name2.length() + f6.length() + 8 + 1);
                    sb2.append("<");
                    sb2.append(f6);
                    sb2.append(" threw ");
                    sb2.append(name2);
                    sb2.append(">");
                    sb = sb2.toString();
                }
            }
            objArr[i6] = sb;
            i6++;
        }
        StringBuilder sb3 = new StringBuilder(str.length() + (length * 16));
        int i7 = 0;
        while (true) {
            length2 = objArr.length;
            if (i5 >= length2 || (indexOf = str.indexOf("%s", i7)) == -1) {
                break;
            }
            sb3.append((CharSequence) str, i7, indexOf);
            sb3.append(objArr[i5]);
            i5++;
            i7 = indexOf + 2;
        }
        sb3.append((CharSequence) str, i7, str.length());
        if (i5 < length2) {
            sb3.append(" [");
            sb3.append(objArr[i5]);
            for (int i8 = i5 + 1; i8 < objArr.length; i8++) {
                sb3.append(", ");
                sb3.append(objArr[i8]);
            }
            sb3.append(']');
        }
        return sb3.toString();
    }
}
