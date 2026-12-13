package k3;

import B2.v;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.D;
import com.google.android.material.datepicker.n;
import java.util.Arrays;
import v3.AbstractC1390a;

/* renamed from: k3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0906a extends AbstractC1390a {
    public static final Parcelable.Creator<C0906a> CREATOR = new n(4);

    /* renamed from: a, reason: collision with root package name */
    public final int f13667a;

    /* renamed from: b, reason: collision with root package name */
    public final long f13668b;

    /* renamed from: c, reason: collision with root package name */
    public final String f13669c;

    /* renamed from: d, reason: collision with root package name */
    public final int f13670d;

    /* renamed from: e, reason: collision with root package name */
    public final int f13671e;

    /* renamed from: f, reason: collision with root package name */
    public final String f13672f;

    public C0906a(int i9, long j9, String str, int i10, int i11, String str2) {
        this.f13667a = i9;
        this.f13668b = j9;
        D.g(str);
        this.f13669c = str;
        this.f13670d = i10;
        this.f13671e = i11;
        this.f13672f = str2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0906a)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        C0906a c0906a = (C0906a) obj;
        return this.f13667a == c0906a.f13667a && this.f13668b == c0906a.f13668b && D.j(this.f13669c, c0906a.f13669c) && this.f13670d == c0906a.f13670d && this.f13671e == c0906a.f13671e && D.j(this.f13672f, c0906a.f13672f);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f13667a), Long.valueOf(this.f13668b), this.f13669c, Integer.valueOf(this.f13670d), Integer.valueOf(this.f13671e), this.f13672f});
    }

    public final String toString() {
        int i9 = this.f13670d;
        String str = i9 != 1 ? i9 != 2 ? i9 != 3 ? i9 != 4 ? "UNKNOWN" : "RENAMED_TO" : "RENAMED_FROM" : "REMOVED" : "ADDED";
        StringBuilder sb = new StringBuilder("AccountChangeEvent {accountName = ");
        sb.append(this.f13669c);
        sb.append(", changeType = ");
        sb.append(str);
        sb.append(", changeData = ");
        sb.append(this.f13672f);
        sb.append(", eventIndex = ");
        return v.m(sb, this.f13671e, "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.Q(parcel, 1, 4);
        parcel.writeInt(this.f13667a);
        p8.a.Q(parcel, 2, 8);
        parcel.writeLong(this.f13668b);
        p8.a.L(parcel, 3, this.f13669c, false);
        p8.a.Q(parcel, 4, 4);
        parcel.writeInt(this.f13670d);
        p8.a.Q(parcel, 5, 4);
        parcel.writeInt(this.f13671e);
        p8.a.L(parcel, 6, this.f13672f, false);
        p8.a.S(R8, parcel);
    }
}
