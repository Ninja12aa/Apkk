package mb;

import java.text.MessageFormat;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.ResourceBundle;

/* loaded from: classes3.dex */
public abstract class l {

    /* renamed from: a, reason: collision with root package name */
    private static ResourceBundle f31372a;

    /* renamed from: b, reason: collision with root package name */
    private static ResourceBundle f31373b;

    /* renamed from: c, reason: collision with root package name */
    private static ResourceBundle f31374c;

    /* renamed from: d, reason: collision with root package name */
    private static Locale f31375d;

    public static String a(String str, String str2, Object[] objArr) {
        ResourceBundle b10 = b(str);
        if (b10 == null) {
            c();
            b10 = b(str);
            if (b10 == null) {
                throw new MissingResourceException("Unknown domain" + str, null, str2);
            }
        }
        try {
            String str3 = str2 + ": " + b10.getString(str2);
            if (objArr != null) {
                try {
                    str3 = MessageFormat.format(str3, objArr);
                } catch (Exception unused) {
                    str3 = b10.getString("FormatFailed") + " " + b10.getString(str2);
                }
            }
            if (str3 != null) {
                return str3;
            }
            if (objArr.length <= 0) {
                return str2;
            }
            StringBuffer stringBuffer = new StringBuffer(str2);
            stringBuffer.append('?');
            for (int i10 = 0; i10 < objArr.length; i10++) {
                if (i10 > 0) {
                    stringBuffer.append('&');
                }
                stringBuffer.append(String.valueOf(objArr[i10]));
            }
            return str2;
        } catch (MissingResourceException unused2) {
            throw new MissingResourceException(str2, b10.getString("BadMessageKey"), str2);
        }
    }

    static ResourceBundle b(String str) {
        if (str == "http://www.w3.org/dom/DOMTR" || str.equals("http://www.w3.org/dom/DOMTR")) {
            return f31372a;
        }
        if (str == "http://www.w3.org/TR/1998/REC-xml-19980210" || str.equals("http://www.w3.org/TR/1998/REC-xml-19980210")) {
            return f31373b;
        }
        if (str == "http://apache.org/xml/serializer" || str.equals("http://apache.org/xml/serializer")) {
            return f31374c;
        }
        return null;
    }

    public static void c() {
        Locale locale = f31375d;
        if (locale == null) {
            locale = Locale.getDefault();
        }
        f31372a = ResourceBundle.getBundle("org.apache.xerces.impl.msg.DOMMessages", locale);
        f31374c = ResourceBundle.getBundle("org.apache.xerces.impl.msg.XMLSerializerMessages", locale);
        f31373b = ResourceBundle.getBundle("org.apache.xerces.impl.msg.XMLMessages", locale);
    }
}
