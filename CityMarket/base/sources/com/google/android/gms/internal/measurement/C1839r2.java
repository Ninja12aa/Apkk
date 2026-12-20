package com.google.android.gms.internal.measurement;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.r2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1839r2 implements InterfaceC1858s4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Double f18297a;

    public C1839r2(Double d10) {
        if (d10 == null) {
            this.f18297a = Double.valueOf(Double.NaN);
        } else {
            this.f18297a = d10;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1858s4
    public final InterfaceC1858s4 d(String str, P6 p10, ArrayList arrayList) {
        if ("toString".equals(str)) {
            return new C1926w4(zzc());
        }
        throw new IllegalArgumentException(zzc() + "." + str + " is not a function.");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C1839r2) {
            return this.f18297a.equals(((C1839r2) obj).f18297a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f18297a.hashCode();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1858s4
    public final InterfaceC1858s4 t() {
        return new C1839r2(this.f18297a);
    }

    public final String toString() {
        return zzc();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1858s4
    public final String zzc() {
        Double d10 = this.f18297a;
        if (Double.isNaN(d10.doubleValue())) {
            return "NaN";
        }
        if (Double.isInfinite(d10.doubleValue())) {
            return d10.doubleValue() > 0.0d ? "Infinity" : "-Infinity";
        }
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(d10.doubleValue());
        BigDecimal bigDecimal = bigDecimalValueOf.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : bigDecimalValueOf.stripTrailingZeros();
        DecimalFormat decimalFormat = new DecimalFormat("0E0");
        decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
        decimalFormat.setMinimumFractionDigits((bigDecimal.scale() > 0 ? bigDecimal.precision() : bigDecimal.scale()) - 1);
        String str = decimalFormat.format(bigDecimal);
        int iIndexOf = str.indexOf("E");
        if (iIndexOf <= 0) {
            return str;
        }
        int i10 = Integer.parseInt(str.substring(iIndexOf + 1));
        return ((i10 >= 0 || i10 <= -7) && (i10 < 0 || i10 >= 21)) ? str.replace("E-", "e-").replace("E", "e+") : bigDecimal.toPlainString();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1858s4
    public final Double zzd() {
        return this.f18297a;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1858s4
    public final Boolean zze() {
        Double d10 = this.f18297a;
        boolean z10 = false;
        if (!Double.isNaN(d10.doubleValue()) && d10.doubleValue() != 0.0d) {
            z10 = true;
        }
        return Boolean.valueOf(z10);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1858s4
    public final Iterator zzf() {
        return null;
    }
}
