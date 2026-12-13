package K3;

import J3.Y;
import android.os.Parcel;
import android.os.Parcelable;
import v3.AbstractC1390a;

/* loaded from: classes.dex */
public final class c extends AbstractC1390a {
    public static final Parcelable.Creator<c> CREATOR = new Y(13);

    /* renamed from: a, reason: collision with root package name */
    public final a f4073a;

    /* renamed from: b, reason: collision with root package name */
    public final String f4074b;

    /* renamed from: c, reason: collision with root package name */
    public final String f4075c;

    static {
        new c("unavailable");
        new c("unused");
    }

    public c(String str) {
        this.f4074b = str;
        this.f4073a = a.STRING;
        this.f4075c = null;
    }

    public static a h(int i9) {
        for (a aVar : a.values()) {
            if (i9 == aVar.f4072a) {
                return aVar;
            }
        }
        throw new b(U4.e.g("ChannelIdValueType ", i9, " not supported"));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        a aVar = cVar.f4073a;
        a aVar2 = this.f4073a;
        if (!aVar2.equals(aVar)) {
            return false;
        }
        int ordinal = aVar2.ordinal();
        if (ordinal == 0) {
            return true;
        }
        if (ordinal == 1) {
            return this.f4074b.equals(cVar.f4074b);
        }
        if (ordinal != 2) {
            return false;
        }
        return this.f4075c.equals(cVar.f4075c);
    }

    public final int hashCode() {
        int i9;
        int hashCode;
        a aVar = this.f4073a;
        int hashCode2 = aVar.hashCode() + 31;
        int ordinal = aVar.ordinal();
        if (ordinal == 1) {
            i9 = hashCode2 * 31;
            hashCode = this.f4074b.hashCode();
        } else {
            if (ordinal != 2) {
                return hashCode2;
            }
            i9 = hashCode2 * 31;
            hashCode = this.f4075c.hashCode();
        }
        return hashCode + i9;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        int i10 = this.f4073a.f4072a;
        p8.a.Q(parcel, 2, 4);
        parcel.writeInt(i10);
        p8.a.L(parcel, 3, this.f4074b, false);
        p8.a.L(parcel, 4, this.f4075c, false);
        p8.a.S(R8, parcel);
    }

    public c(String str, int i9, String str2) {
        try {
            this.f4073a = h(i9);
            this.f4074b = str;
            this.f4075c = str2;
        } catch (b e9) {
            throw new IllegalArgumentException(e9);
        }
    }
}
