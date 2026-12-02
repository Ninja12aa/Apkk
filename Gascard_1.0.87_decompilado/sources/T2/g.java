package T2;

import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class g {

    /* renamed from: a, reason: collision with root package name */
    public static final DecimalFormat f4252a;

    /* renamed from: b, reason: collision with root package name */
    public static final DecimalFormat f4253b;

    static {
        Locale locale = Locale.ROOT;
        f4252a = new DecimalFormat(".000000", DecimalFormatSymbols.getInstance(locale));
        DecimalFormat decimalFormat = new DecimalFormat(".##", DecimalFormatSymbols.getInstance(locale));
        f4253b = decimalFormat;
        decimalFormat.setRoundingMode(RoundingMode.DOWN);
    }
}
