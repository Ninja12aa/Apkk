package I;

import android.graphics.RectF;
import android.util.Rational;
import java.util.Comparator;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class a implements Comparator {

    /* renamed from: a, reason: collision with root package name */
    public final RectF f1433a;

    /* renamed from: b, reason: collision with root package name */
    public final Rational f1434b;

    public a(Rational rational, Rational rational2) {
        this.f1434b = rational2 == null ? new Rational(4, 3) : rational2;
        this.f1433a = b(rational);
    }

    public static float a(RectF rectF, RectF rectF2) {
        float width;
        float height;
        if (rectF.width() < rectF2.width()) {
            width = rectF.width();
        } else {
            width = rectF2.width();
        }
        if (rectF.height() < rectF2.height()) {
            height = rectF.height();
        } else {
            height = rectF2.height();
        }
        return width * height;
    }

    public final RectF b(Rational rational) {
        float floatValue = rational.floatValue();
        Rational rational2 = this.f1434b;
        if (floatValue == rational2.floatValue()) {
            return new RectF(0.0f, 0.0f, rational2.getNumerator(), rational2.getDenominator());
        }
        if (rational.floatValue() > rational2.floatValue()) {
            return new RectF(0.0f, 0.0f, rational2.getNumerator(), (rational.getDenominator() * rational2.getNumerator()) / rational.getNumerator());
        }
        return new RectF(0.0f, 0.0f, (rational.getNumerator() * rational2.getDenominator()) / rational.getDenominator(), rational2.getDenominator());
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        boolean z3;
        Rational rational = (Rational) obj;
        Rational rational2 = (Rational) obj2;
        boolean z4 = false;
        if (rational.equals(rational2)) {
            return 0;
        }
        RectF b6 = b(rational);
        RectF b7 = b(rational2);
        float width = b6.width();
        RectF rectF = this.f1433a;
        if (width >= rectF.width() && b6.height() >= rectF.height()) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (b7.width() >= rectF.width() && b7.height() >= rectF.height()) {
            z4 = true;
        }
        if (z3 && z4) {
            return (int) Math.signum((b6.height() * b6.width()) - (b7.height() * b7.width()));
        }
        if (z3) {
            return -1;
        }
        if (z4) {
            return 1;
        }
        return -((int) Math.signum(a(b6, rectF) - a(b7, rectF)));
    }
}
