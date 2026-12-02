package androidx.compose.ui.input.pointer.util;

import androidx.compose.ui.input.pointer.HistoricalChange;
import androidx.compose.ui.input.pointer.PointerInputChange;
import com.nimbusds.jose.jwk.JWKParameterNames;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: VelocityTracker.kt */
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a,\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\n2\u0006\u0010\f\u001a\u00020\u0001H\u0000\u001a\u0012\u0010\r\u001a\u00020\u000e*\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"AssumePointerMoveStoppedMilliseconds", "", "DefaultWeight", "", "HistorySize", "HorizonMilliseconds", "MinSampleSize", "polyFitLeastSquares", "Landroidx/compose/ui/input/pointer/util/PolynomialFit;", "x", "", JWKParameterNames.ELLIPTIC_CURVE_Y_COORDINATE, "degree", "addPointerInputChange", "", "Landroidx/compose/ui/input/pointer/util/VelocityTracker;", "event", "Landroidx/compose/ui/input/pointer/PointerInputChange;", "ui_release"}, k = 2, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes.dex */
public final class VelocityTrackerKt {
    private static final int AssumePointerMoveStoppedMilliseconds = 40;
    private static final float DefaultWeight = 1.0f;
    private static final int HistorySize = 20;
    private static final int HorizonMilliseconds = 100;
    private static final int MinSampleSize = 3;

    public static final void addPointerInputChange(VelocityTracker velocityTracker, PointerInputChange event) {
        Intrinsics.checkNotNullParameter(velocityTracker, "<this>");
        Intrinsics.checkNotNullParameter(event, "event");
        List<HistoricalChange> historical = event.getHistorical();
        int size = historical.size();
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            HistoricalChange historicalChange = historical.get(i);
            velocityTracker.m2823addPositionUv8p0NA(historicalChange.getUptimeMillis(), historicalChange.getPosition());
            i = i2;
        }
        velocityTracker.m2823addPositionUv8p0NA(event.getUptimeMillis(), event.getPosition());
    }

    public static final PolynomialFit polyFitLeastSquares(List<Float> x, List<Float> y, int i) {
        Intrinsics.checkNotNullParameter(x, "x");
        Intrinsics.checkNotNullParameter(y, "y");
        if (i < 1) {
            throw new IllegalArgumentException("The degree must be at positive integer");
        }
        if (x.size() != y.size()) {
            throw new IllegalArgumentException("x and y must be the same length");
        }
        if (x.isEmpty()) {
            throw new IllegalArgumentException("At least one point must be provided");
        }
        int size = i >= x.size() ? x.size() - 1 : i;
        int i2 = i + 1;
        ArrayList arrayList = new ArrayList(i2);
        int i3 = 0;
        int i4 = 0;
        while (i4 < i2) {
            i4++;
            arrayList.add(Float.valueOf(0.0f));
        }
        ArrayList arrayList2 = arrayList;
        int size2 = x.size();
        int i5 = size + 1;
        Matrix matrix = new Matrix(i5, size2);
        int i6 = 0;
        while (i6 < size2) {
            int i7 = i6 + 1;
            matrix.set(0, i6, 1.0f);
            for (int i8 = 1; i8 < i5; i8++) {
                matrix.set(i8, i6, matrix.get(i8 - 1, i6) * x.get(i6).floatValue());
            }
            i6 = i7;
        }
        Matrix matrix2 = new Matrix(i5, size2);
        Matrix matrix3 = new Matrix(i5, i5);
        int i9 = 0;
        while (i9 < i5) {
            int i10 = i9 + 1;
            for (int i11 = i3; i11 < size2; i11++) {
                matrix2.set(i9, i11, matrix.get(i9, i11));
            }
            int i12 = i3;
            while (i12 < i9) {
                int i13 = i12 + 1;
                float times = matrix2.getRow(i9).times(matrix2.getRow(i12));
                for (int i14 = 0; i14 < size2; i14++) {
                    matrix2.set(i9, i14, matrix2.get(i9, i14) - (matrix2.get(i12, i14) * times));
                }
                i12 = i13;
            }
            float norm = matrix2.getRow(i9).norm();
            if (norm < 1.0E-6d) {
                throw new IllegalArgumentException("Vectors are linearly dependent or zero so no solution. TODO(shepshapard), actually determine what this means");
            }
            float f = 1.0f / norm;
            for (int i15 = 0; i15 < size2; i15++) {
                matrix2.set(i9, i15, matrix2.get(i9, i15) * f);
            }
            int i16 = 0;
            while (i16 < i5) {
                int i17 = i16 + 1;
                matrix3.set(i9, i16, i16 < i9 ? 0.0f : matrix2.getRow(i9).times(matrix.getRow(i16)));
                i16 = i17;
            }
            i9 = i10;
            i3 = 0;
        }
        Vector vector = new Vector(size2);
        for (int i18 = 0; i18 < size2; i18++) {
            vector.set(i18, y.get(i18).floatValue() * 1.0f);
        }
        if (size >= 0) {
            int i19 = size;
            while (true) {
                int i20 = i19 - 1;
                arrayList2.set(i19, Float.valueOf(matrix2.getRow(i19).times(vector)));
                int i21 = i19 + 1;
                if (i21 <= size) {
                    int i22 = size;
                    while (true) {
                        int i23 = i22 - 1;
                        arrayList2.set(i19, Float.valueOf(((Number) arrayList2.get(i19)).floatValue() - (matrix3.get(i19, i22) * ((Number) arrayList2.get(i22)).floatValue())));
                        if (i22 == i21) {
                            break;
                        }
                        i22 = i23;
                    }
                }
                arrayList2.set(i19, Float.valueOf(((Number) arrayList2.get(i19)).floatValue() / matrix3.get(i19, i19)));
                if (i20 < 0) {
                    break;
                }
                i19 = i20;
            }
        }
        float f2 = 0.0f;
        for (int i24 = 0; i24 < size2; i24++) {
            f2 += y.get(i24).floatValue();
        }
        float f3 = f2 / size2;
        float f4 = 0.0f;
        int i25 = 0;
        float f5 = 0.0f;
        while (i25 < size2) {
            int i26 = i25 + 1;
            float floatValue = y.get(i25).floatValue() - ((Number) arrayList2.get(0)).floatValue();
            float f6 = 1.0f;
            for (int i27 = 1; i27 < i5; i27++) {
                f6 *= x.get(i25).floatValue();
                floatValue -= ((Number) arrayList2.get(i27)).floatValue() * f6;
            }
            f4 += floatValue * 1.0f * floatValue;
            float floatValue2 = y.get(i25).floatValue() - f3;
            f5 += floatValue2 * 1.0f * floatValue2;
            i25 = i26;
        }
        return new PolynomialFit(arrayList2, f5 <= 1.0E-6f ? 1.0f : 1.0f - (f4 / f5));
    }
}
