package wb;

import java.text.MessageFormat;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.ResourceBundle;

/* loaded from: classes3.dex */
public class x implements hc.j {

    /* renamed from: a, reason: collision with root package name */
    private Locale f35797a = null;

    /* renamed from: b, reason: collision with root package name */
    private ResourceBundle f35798b = null;

    @Override // hc.j
    public String a(Locale locale, String str, Object[] objArr) {
        if (locale == null) {
            locale = Locale.getDefault();
        }
        if (locale != this.f35797a) {
            this.f35798b = ResourceBundle.getBundle("org.apache.xerces.impl.msg.XMLSchemaMessages", locale);
            this.f35797a = locale;
        }
        String string = this.f35798b.getString(str);
        if (objArr != null) {
            try {
                string = MessageFormat.format(string, objArr);
            } catch (Exception unused) {
                string = this.f35798b.getString("FormatFailed") + " " + this.f35798b.getString(str);
            }
        }
        if (string != null) {
            return string;
        }
        throw new MissingResourceException(this.f35798b.getString("BadMessageKey"), "org.apache.xerces.impl.msg.SchemaMessages", str);
    }
}
