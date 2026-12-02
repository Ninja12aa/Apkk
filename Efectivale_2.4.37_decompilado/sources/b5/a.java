package b5;

import android.content.Context;
import company.codeman.efectivale.R;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    private static final SimpleDateFormat f5391a = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS", new Locale("es", "MX"));

    /* renamed from: b, reason: collision with root package name */
    private static final SimpleDateFormat f5392b = new SimpleDateFormat("dd/MM/yyyy", new Locale("es", "MX"));

    /* renamed from: c, reason: collision with root package name */
    private static final SimpleDateFormat f5393c = new SimpleDateFormat("dd-MMM-yyyy", new Locale("es", "MX"));

    /* renamed from: d, reason: collision with root package name */
    private static final SimpleDateFormat f5394d = new SimpleDateFormat("yyyy-MM-dd", new Locale("es", "MX"));

    /* renamed from: e, reason: collision with root package name */
    private static final SimpleDateFormat f5395e = new SimpleDateFormat("EEEE dd 'de' MMMM", new Locale("es", "MX"));

    /* renamed from: f, reason: collision with root package name */
    private static final SimpleDateFormat f5396f = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", new Locale("es", "MX"));

    /* renamed from: g, reason: collision with root package name */
    private static final SimpleDateFormat f5397g = new SimpleDateFormat("dd 'de' MMMM 'de' yyyy", new Locale("es", "MX"));

    public static String a(Context context) {
        int i6 = Calendar.getInstance().get(11);
        if (i6 >= 6 && i6 < 12) {
            return context.getString(R.string.label_hello_welcome_good_morning);
        }
        if (i6 >= 12 && i6 < 19) {
            return context.getString(R.string.label_hello_welcome_good_afternoon);
        }
        if (i6 < 19 && i6 >= 6) {
            return context.getString(R.string.label_hello_welcome);
        }
        return context.getString(R.string.label_hello_welcome_good_night);
    }

    public static SimpleDateFormat b() {
        return new SimpleDateFormat("dd/MM/yyyy", new Locale("es", "MX"));
    }

    public static String c(String str) {
        try {
            return f5397g.format(f5394d.parse(str));
        } catch (ParseException unused) {
            return str;
        }
    }

    public static String d(String str) {
        try {
            return f5397g.format(f5394d.parse(str));
        } catch (ParseException unused) {
            return str;
        }
    }
}
