package tb;

import hc.j;
import java.text.MessageFormat;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.ResourceBundle;

/* loaded from: classes3.dex */
public class a implements j {

    /* renamed from: a, reason: collision with root package name */
    private Locale f34273a = null;

    /* renamed from: b, reason: collision with root package name */
    private ResourceBundle f34274b = null;

    @Override // hc.j
    public String a(Locale locale, String str, Object[] objArr) {
        if (locale == null) {
            locale = Locale.getDefault();
        }
        if (locale != this.f34273a) {
            this.f34274b = ResourceBundle.getBundle("org.apache.xerces.impl.msg.XMLMessages", locale);
            this.f34273a = locale;
        }
        try {
            String string = this.f34274b.getString(str);
            if (objArr != null) {
                try {
                    string = MessageFormat.format(string, objArr);
                } catch (Exception unused) {
                    string = this.f34274b.getString("FormatFailed") + " " + this.f34274b.getString(str);
                }
            }
            if (string != null) {
                return string;
            }
            if (objArr.length <= 0) {
                return str;
            }
            StringBuffer stringBuffer = new StringBuffer(str);
            stringBuffer.append('?');
            for (int i10 = 0; i10 < objArr.length; i10++) {
                if (i10 > 0) {
                    stringBuffer.append('&');
                }
                stringBuffer.append(String.valueOf(objArr[i10]));
            }
            return str;
        } catch (MissingResourceException unused2) {
            throw new MissingResourceException(str, this.f34274b.getString("BadMessageKey"), str);
        }
    }
}
