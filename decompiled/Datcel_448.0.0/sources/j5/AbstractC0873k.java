package j5;

import java.util.Random;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;

/* renamed from: j5.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0873k {
    static {
        new Random();
    }

    public static final String a(String str) {
        AbstractC0877o.b(str);
        Integer g2 = AbstractC0876n.g(str);
        if (g2 != null) {
            return g2.intValue() == Integer.MIN_VALUE ? "[MIN_NAME]" : String.valueOf(g2.intValue() - 1);
        }
        StringBuilder sb = new StringBuilder(str);
        if (sb.charAt(sb.length() - 1) == '-') {
            return sb.length() == 1 ? String.valueOf(com.google.android.gms.common.api.f.API_PRIORITY_OTHER) : sb.substring(0, sb.length() - 1);
        }
        sb.setCharAt(sb.length() - 1, "-0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ_abcdefghijklmnopqrstuvwxyz".charAt("-0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ_abcdefghijklmnopqrstuvwxyz".indexOf(sb.charAt(sb.length() - 1)) - 1));
        sb.append(new String(new char[786 - sb.length()]).replace(WebViewProviderFactoryBoundaryInterface.MULTI_COOKIE_VALUE_SEPARATOR, "z"));
        return sb.toString();
    }

    public static final String b(String str) {
        AbstractC0877o.b(str);
        Integer g2 = AbstractC0876n.g(str);
        if (g2 != null) {
            return g2.intValue() == Integer.MAX_VALUE ? String.valueOf('-') : String.valueOf(g2.intValue() + 1);
        }
        StringBuilder sb = new StringBuilder(str);
        if (sb.length() < 786) {
            sb.append('-');
            return sb.toString();
        }
        int length = sb.length() - 1;
        while (length >= 0 && sb.charAt(length) == 'z') {
            length--;
        }
        if (length == -1) {
            return "[MAX_KEY]";
        }
        int i9 = length + 1;
        sb.replace(length, i9, String.valueOf("-0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ_abcdefghijklmnopqrstuvwxyz".charAt("-0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ_abcdefghijklmnopqrstuvwxyz".indexOf(sb.charAt(length)) + 1)));
        return sb.substring(0, i9);
    }
}
