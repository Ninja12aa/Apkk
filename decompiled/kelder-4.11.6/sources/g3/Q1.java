package g3;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class Q1 extends G2.a {
    public static final Parcelable.Creator<Q1> CREATOR = new C1409v(5);

    /* renamed from: S, reason: collision with root package name */
    public final int f9291S;

    /* renamed from: T, reason: collision with root package name */
    public final String f9292T;

    /* renamed from: U, reason: collision with root package name */
    public final long f9293U;

    /* renamed from: V, reason: collision with root package name */
    public final Long f9294V;

    /* renamed from: W, reason: collision with root package name */
    public final String f9295W;

    /* renamed from: X, reason: collision with root package name */
    public final String f9296X;

    /* renamed from: Y, reason: collision with root package name */
    public final Double f9297Y;

    public Q1(int i5, String str, long j, Long l6, Float f6, String str2, String str3, Double d4) {
        this.f9291S = i5;
        this.f9292T = str;
        this.f9293U = j;
        this.f9294V = l6;
        this.f9297Y = i5 == 1 ? f6 != null ? Double.valueOf(f6.doubleValue()) : null : d4;
        this.f9295W = str2;
        this.f9296X = str3;
    }

    public final Object a() {
        Long l6 = this.f9294V;
        if (l6 != null) {
            return l6;
        }
        Double d4 = this.f9297Y;
        if (d4 != null) {
            return d4;
        }
        String str = this.f9295W;
        if (str != null) {
            return str;
        }
        return null;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        C1409v.b(this, parcel);
    }

    public Q1(long j, Object obj, String str, String str2) {
        F2.C.e(str);
        this.f9291S = 2;
        this.f9292T = str;
        this.f9293U = j;
        this.f9296X = str2;
        if (obj == null) {
            this.f9294V = null;
            this.f9297Y = null;
            this.f9295W = null;
            return;
        }
        if (obj instanceof Long) {
            this.f9294V = (Long) obj;
            this.f9297Y = null;
            this.f9295W = null;
        } else if (obj instanceof String) {
            this.f9294V = null;
            this.f9297Y = null;
            this.f9295W = (String) obj;
        } else {
            if (obj instanceof Double) {
                this.f9294V = null;
                this.f9297Y = (Double) obj;
                this.f9295W = null;
                return;
            }
            throw new IllegalArgumentException("User attribute given of un-supported type");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public Q1(g3.R1 r7) {
        /*
            r6 = this;
            java.lang.String r4 = r7.f9301c
            java.lang.Object r3 = r7.f9303e
            java.lang.String r5 = r7.f9300b
            long r1 = r7.f9302d
            r0 = r6
            r0.<init>(r1, r3, r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: g3.Q1.<init>(g3.R1):void");
    }
}
