package S5;

import android.os.Parcel;
import android.os.Parcelable;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class u6 extends p291s5.a {
    public static final Parcelable.Creator<u6> CREATOR = new v6();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7651a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f7652b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f7653c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Long f7654d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f7655e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f7656f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Double f7657g;

    public u6(int i10, String str, long j10, Long l9, Float f10, String str2, String str3, Double d10) {
        this.f7651a = i10;
        this.f7652b = str;
        this.f7653c = j10;
        this.f7654d = l9;
        this.f7657g = i10 == 1 ? f10 != null ? Double.valueOf(f10.doubleValue()) : null : d10;
        this.f7655e = str2;
        this.f7656f = str3;
    }

    public u6(w6 w6Var) {
        this(w6Var.f7807c, w6Var.f7808d, w6Var.f7809e, w6Var.f7806b);
    }

    public u6(String str, long j10, Object obj, String str2) {
        C3247p.e(str);
        this.f7651a = 2;
        this.f7652b = str;
        this.f7653c = j10;
        this.f7656f = str2;
        if (obj == null) {
            this.f7654d = null;
            this.f7657g = null;
            this.f7655e = null;
            return;
        }
        if (obj instanceof Long) {
            this.f7654d = (Long) obj;
            this.f7657g = null;
            this.f7655e = null;
        } else if (obj instanceof String) {
            this.f7654d = null;
            this.f7657g = null;
            this.f7655e = (String) obj;
        } else {
            if (!(obj instanceof Double)) {
                throw new IllegalArgumentException("User attribute given of un-supported type");
            }
            this.f7654d = null;
            this.f7657g = (Double) obj;
            this.f7655e = null;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        p291s5.c.o(parcel, 1, 4);
        parcel.writeInt(this.f7651a);
        p291s5.c.j(parcel, 2, this.f7652b);
        p291s5.c.o(parcel, 3, 8);
        parcel.writeLong(this.f7653c);
        p291s5.c.h(parcel, 4, this.f7654d);
        p291s5.c.j(parcel, 6, this.f7655e);
        p291s5.c.j(parcel, 7, this.f7656f);
        Double d10 = this.f7657g;
        if (d10 != null) {
            p291s5.c.o(parcel, 8, 8);
            parcel.writeDouble(d10.doubleValue());
        }
        p291s5.c.q(iP, parcel);
    }

    public final Object zza() {
        Long l9 = this.f7654d;
        if (l9 != null) {
            return l9;
        }
        Double d10 = this.f7657g;
        if (d10 != null) {
            return d10;
        }
        String str = this.f7655e;
        if (str != null) {
            return str;
        }
        return null;
    }
}
