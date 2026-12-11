package Q;

import android.util.Rational;
import java.util.Comparator;

/* loaded from: classes.dex */
public final class a implements Comparator {

    /* renamed from: S, reason: collision with root package name */
    public final Rational f2881S;

    public a(Rational rational) {
        this.f2881S = rational;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Rational rational = (Rational) obj2;
        Rational rational2 = this.f2881S;
        float floatValue = ((Rational) obj).floatValue();
        float floatValue2 = rational2.floatValue();
        float f6 = floatValue > floatValue2 ? floatValue2 / floatValue : floatValue / floatValue2;
        float floatValue3 = rational.floatValue();
        float floatValue4 = rational2.floatValue();
        return Float.compare(floatValue3 > floatValue4 ? floatValue4 / floatValue3 : floatValue3 / floatValue4, f6);
    }
}
