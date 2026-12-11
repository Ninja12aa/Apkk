package F;

import android.graphics.RectF;
import android.util.Rational;
import java.util.Comparator;

/* loaded from: classes.dex */
public final class a implements Comparator {

    /* renamed from: S, reason: collision with root package name */
    public final RectF f1420S;

    /* renamed from: T, reason: collision with root package name */
    public final Rational f1421T;

    public a(Rational rational, Rational rational2) {
        this.f1421T = rational2 == null ? new Rational(4, 3) : rational2;
        this.f1420S = b(rational);
    }

    public static float a(RectF rectF, RectF rectF2) {
        return (rectF.width() < rectF2.width() ? rectF.width() : rectF2.width()) * (rectF.height() < rectF2.height() ? rectF.height() : rectF2.height());
    }

    public final RectF b(Rational rational) {
        float floatValue = rational.floatValue();
        Rational rational2 = this.f1421T;
        return floatValue == rational2.floatValue() ? new RectF(0.0f, 0.0f, rational2.getNumerator(), rational2.getDenominator()) : rational.floatValue() > rational2.floatValue() ? new RectF(0.0f, 0.0f, rational2.getNumerator(), (rational.getDenominator() * rational2.getNumerator()) / rational.getNumerator()) : new RectF(0.0f, 0.0f, (rational.getNumerator() * rational2.getDenominator()) / rational.getDenominator(), rational2.getDenominator());
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Rational rational = (Rational) obj;
        Rational rational2 = (Rational) obj2;
        boolean z2 = false;
        if (rational.equals(rational2)) {
            return 0;
        }
        RectF b2 = b(rational);
        RectF b4 = b(rational2);
        RectF rectF = this.f1420S;
        boolean z6 = b2.width() >= rectF.width() && b2.height() >= rectF.height();
        if (b4.width() >= rectF.width() && b4.height() >= rectF.height()) {
            z2 = true;
        }
        if (z6 && z2) {
            return (int) Math.signum((b2.height() * b2.width()) - (b4.height() * b4.width()));
        }
        if (z6) {
            return -1;
        }
        if (z2) {
            return 1;
        }
        return -((int) Math.signum(a(b2, rectF) - a(b4, rectF)));
    }
}
