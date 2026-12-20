package N5;

import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final DecimalFormat f5048a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final DecimalFormat f5049b;

    static {
        Locale locale = Locale.ROOT;
        f5048a = new DecimalFormat(".000000", DecimalFormatSymbols.getInstance(locale));
        DecimalFormat decimalFormat = new DecimalFormat(".##", DecimalFormatSymbols.getInstance(locale));
        f5049b = decimalFormat;
        decimalFormat.setRoundingMode(RoundingMode.DOWN);
    }
}
