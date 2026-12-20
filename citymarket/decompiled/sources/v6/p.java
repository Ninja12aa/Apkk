package v6;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* loaded from: classes.dex */
public class p extends SimpleDateFormat {
    public p(String str) {
        this(str, Locale.ENGLISH);
    }

    public String a(Date date) {
        return super.format(date);
    }

    public p(String str, Locale locale) {
        super(str, locale);
        setLenient(false);
    }
}
