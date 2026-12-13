package J3;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.fido.zzam;
import com.google.android.gms.internal.fido.zzan;
import java.util.Arrays;

/* renamed from: J3.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0108k extends AbstractC0109l {
    public static final Parcelable.Creator<C0108k> CREATOR = new Y(1);

    /* renamed from: a, reason: collision with root package name */
    public final EnumC0117u f3741a;

    /* renamed from: b, reason: collision with root package name */
    public final String f3742b;

    /* renamed from: c, reason: collision with root package name */
    public final int f3743c;

    public C0108k(int i9, String str, int i10) {
        try {
            this.f3741a = EnumC0117u.a(i9);
            this.f3742b = str;
            this.f3743c = i10;
        } catch (C0116t e9) {
            throw new IllegalArgumentException(e9);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0108k)) {
            return false;
        }
        C0108k c0108k = (C0108k) obj;
        return com.google.android.gms.common.internal.D.j(this.f3741a, c0108k.f3741a) && com.google.android.gms.common.internal.D.j(this.f3742b, c0108k.f3742b) && com.google.android.gms.common.internal.D.j(Integer.valueOf(this.f3743c), Integer.valueOf(c0108k.f3743c));
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f3741a, this.f3742b, Integer.valueOf(this.f3743c)});
    }

    public final String toString() {
        zzam zza = zzan.zza(this);
        zza.zza("errorCode", this.f3741a.f3758a);
        String str = this.f3742b;
        if (str != null) {
            zza.zzb("errorMessage", str);
        }
        return zza.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        int i10 = this.f3741a.f3758a;
        p8.a.Q(parcel, 2, 4);
        parcel.writeInt(i10);
        p8.a.L(parcel, 3, this.f3742b, false);
        p8.a.Q(parcel, 4, 4);
        parcel.writeInt(this.f3743c);
        p8.a.S(R8, parcel);
    }
}
