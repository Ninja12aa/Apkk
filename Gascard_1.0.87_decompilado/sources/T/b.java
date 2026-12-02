package T;

import android.util.Rational;
import java.util.Comparator;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b implements Comparator {

    /* renamed from: a, reason: collision with root package name */
    public final Rational f4153a;

    public b(Rational rational) {
        this.f4153a = rational;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        float f2;
        float f6;
        Rational rational = (Rational) obj2;
        float floatValue = ((Rational) obj).floatValue();
        Rational rational2 = this.f4153a;
        float floatValue2 = rational2.floatValue();
        if (floatValue > floatValue2) {
            f2 = floatValue2 / floatValue;
        } else {
            f2 = floatValue / floatValue2;
        }
        float floatValue3 = rational.floatValue();
        float floatValue4 = rational2.floatValue();
        if (floatValue3 > floatValue4) {
            f6 = floatValue4 / floatValue3;
        } else {
            f6 = floatValue3 / floatValue4;
        }
        return Float.compare(f6, f2);
    }
}
