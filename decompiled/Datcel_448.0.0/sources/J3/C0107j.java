package J3;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.fido.zzam;
import com.google.android.gms.internal.fido.zzan;
import com.google.android.gms.internal.fido.zzch;
import java.util.Arrays;

/* renamed from: J3.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0107j extends AbstractC0109l {
    public static final Parcelable.Creator<C0107j> CREATOR = new Y(0);

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f3737a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f3738b;

    /* renamed from: c, reason: collision with root package name */
    public final byte[] f3739c;

    /* renamed from: d, reason: collision with root package name */
    public final String[] f3740d;

    public C0107j(byte[] bArr, byte[] bArr2, byte[] bArr3, String[] strArr) {
        com.google.android.gms.common.internal.D.g(bArr);
        this.f3737a = bArr;
        com.google.android.gms.common.internal.D.g(bArr2);
        this.f3738b = bArr2;
        com.google.android.gms.common.internal.D.g(bArr3);
        this.f3739c = bArr3;
        com.google.android.gms.common.internal.D.g(strArr);
        this.f3740d = strArr;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0107j)) {
            return false;
        }
        C0107j c0107j = (C0107j) obj;
        return Arrays.equals(this.f3737a, c0107j.f3737a) && Arrays.equals(this.f3738b, c0107j.f3738b) && Arrays.equals(this.f3739c, c0107j.f3739c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(this.f3737a)), Integer.valueOf(Arrays.hashCode(this.f3738b)), Integer.valueOf(Arrays.hashCode(this.f3739c))});
    }

    public final String toString() {
        zzam zza = zzan.zza(this);
        zzch zzf = zzch.zzf();
        byte[] bArr = this.f3737a;
        zza.zzb("keyHandle", zzf.zzg(bArr, 0, bArr.length));
        zzch zzf2 = zzch.zzf();
        byte[] bArr2 = this.f3738b;
        zza.zzb("clientDataJSON", zzf2.zzg(bArr2, 0, bArr2.length));
        zzch zzf3 = zzch.zzf();
        byte[] bArr3 = this.f3739c;
        zza.zzb("attestationObject", zzf3.zzg(bArr3, 0, bArr3.length));
        zza.zzb("transports", Arrays.toString(this.f3740d));
        return zza.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.F(parcel, 2, this.f3737a, false);
        p8.a.F(parcel, 3, this.f3738b, false);
        p8.a.F(parcel, 4, this.f3739c, false);
        String[] strArr = this.f3740d;
        if (strArr != null) {
            int R9 = p8.a.R(5, parcel);
            parcel.writeStringArray(strArr);
            p8.a.S(R9, parcel);
        }
        p8.a.S(R8, parcel);
    }
}
