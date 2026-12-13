package u3;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import o3.s;
import v3.AbstractC1390a;

/* renamed from: u3.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1285d extends AbstractC1390a {
    public static final Parcelable.Creator<C1285d> CREATOR = new s(21);

    /* renamed from: a, reason: collision with root package name */
    public final String f16538a;

    /* renamed from: b, reason: collision with root package name */
    public final int f16539b;

    /* renamed from: c, reason: collision with root package name */
    public final long f16540c;

    public C1285d(long j9, String str, int i9) {
        this.f16538a = str;
        this.f16539b = i9;
        this.f16540c = j9;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1285d) {
            C1285d c1285d = (C1285d) obj;
            String str = this.f16538a;
            if (((str != null && str.equals(c1285d.f16538a)) || (str == null && c1285d.f16538a == null)) && h() == c1285d.h()) {
                return true;
            }
        }
        return false;
    }

    public final long h() {
        long j9 = this.f16540c;
        return j9 == -1 ? this.f16539b : j9;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f16538a, Long.valueOf(h())});
    }

    public final String toString() {
        b5.m mVar = new b5.m(this);
        mVar.s(this.f16538a, "name");
        mVar.s(Long.valueOf(h()), "version");
        return mVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.L(parcel, 1, this.f16538a, false);
        p8.a.Q(parcel, 2, 4);
        parcel.writeInt(this.f16539b);
        long h9 = h();
        p8.a.Q(parcel, 3, 8);
        parcel.writeLong(h9);
        p8.a.S(R8, parcel);
    }

    public C1285d(String str, long j9) {
        this.f16538a = str;
        this.f16540c = j9;
        this.f16539b = -1;
    }
}
