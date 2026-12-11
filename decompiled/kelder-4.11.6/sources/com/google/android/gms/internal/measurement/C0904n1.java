package com.google.android.gms.internal.measurement;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.google.android.gms.internal.measurement.n1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0904n1 implements A2 {

    /* renamed from: S, reason: collision with root package name */
    public final Double f7460S;

    public C0904n1(Double d4) {
        if (d4 == null) {
            this.f7460S = Double.valueOf(Double.NaN);
        } else {
            this.f7460S = d4;
        }
    }

    @Override // com.google.android.gms.internal.measurement.A2
    public final Boolean a() {
        Double d4 = this.f7460S;
        boolean z2 = false;
        if (!Double.isNaN(d4.doubleValue()) && d4.doubleValue() != 0.0d) {
            z2 = true;
        }
        return Boolean.valueOf(z2);
    }

    @Override // com.google.android.gms.internal.measurement.A2
    public final Iterator b() {
        return null;
    }

    @Override // com.google.android.gms.internal.measurement.A2
    public final Double c() {
        return this.f7460S;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0904n1) {
            return this.f7460S.equals(((C0904n1) obj).f7460S);
        }
        return false;
    }

    public final int hashCode() {
        return this.f7460S.hashCode();
    }

    @Override // com.google.android.gms.internal.measurement.A2
    public final A2 j(String str, G3 g32, ArrayList arrayList) {
        if (InAppPurchaseConstants.METHOD_TO_STRING.equals(str)) {
            return new D2(zzc());
        }
        throw new IllegalArgumentException(zzc() + "." + str + " is not a function.");
    }

    @Override // com.google.android.gms.internal.measurement.A2
    public final A2 p() {
        return new C0904n1(this.f7460S);
    }

    public final String toString() {
        return zzc();
    }

    @Override // com.google.android.gms.internal.measurement.A2
    public final String zzc() {
        Double d4 = this.f7460S;
        if (Double.isNaN(d4.doubleValue())) {
            return "NaN";
        }
        if (Double.isInfinite(d4.doubleValue())) {
            return d4.doubleValue() > 0.0d ? "Infinity" : "-Infinity";
        }
        BigDecimal valueOf = BigDecimal.valueOf(d4.doubleValue());
        BigDecimal bigDecimal = valueOf.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : valueOf.stripTrailingZeros();
        DecimalFormat decimalFormat = new DecimalFormat("0E0");
        decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
        decimalFormat.setMinimumFractionDigits((bigDecimal.scale() > 0 ? bigDecimal.precision() : bigDecimal.scale()) - 1);
        String format = decimalFormat.format(bigDecimal);
        int indexOf = format.indexOf("E");
        if (indexOf <= 0) {
            return format;
        }
        int parseInt = Integer.parseInt(format.substring(indexOf + 1));
        return ((parseInt >= 0 || parseInt <= -7) && (parseInt < 0 || parseInt >= 21)) ? format.replace("E-", "e-").replace("E", "e+") : bigDecimal.toPlainString();
    }
}
