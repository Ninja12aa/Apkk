package b3;

import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

/* loaded from: classes.dex */
public abstract class k {

    /* renamed from: a, reason: collision with root package name */
    public static final DecimalFormat f6378a;

    /* renamed from: b, reason: collision with root package name */
    public static final DecimalFormat f6379b;

    static {
        Locale locale = Locale.ROOT;
        f6378a = new DecimalFormat(".000000", DecimalFormatSymbols.getInstance(locale));
        DecimalFormat decimalFormat = new DecimalFormat(".##", DecimalFormatSymbols.getInstance(locale));
        f6379b = decimalFormat;
        decimalFormat.setRoundingMode(RoundingMode.DOWN);
    }
}
