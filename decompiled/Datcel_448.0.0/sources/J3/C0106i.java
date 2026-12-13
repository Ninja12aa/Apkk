package J3;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.fido.zzam;
import com.google.android.gms.internal.fido.zzan;
import com.google.android.gms.internal.fido.zzch;
import java.util.Arrays;

/* renamed from: J3.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0106i extends AbstractC0109l {
    public static final Parcelable.Creator<C0106i> CREATOR = new H3.b(29);

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f3732a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f3733b;

    /* renamed from: c, reason: collision with root package name */
    public final byte[] f3734c;

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f3735d;

    /* renamed from: e, reason: collision with root package name */
    public final byte[] f3736e;

    public C0106i(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        com.google.android.gms.common.internal.D.g(bArr);
        this.f3732a = bArr;
        com.google.android.gms.common.internal.D.g(bArr2);
        this.f3733b = bArr2;
        com.google.android.gms.common.internal.D.g(bArr3);
        this.f3734c = bArr3;
        com.google.android.gms.common.internal.D.g(bArr4);
        this.f3735d = bArr4;
        this.f3736e = bArr5;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0106i)) {
            return false;
        }
        C0106i c0106i = (C0106i) obj;
        return Arrays.equals(this.f3732a, c0106i.f3732a) && Arrays.equals(this.f3733b, c0106i.f3733b) && Arrays.equals(this.f3734c, c0106i.f3734c) && Arrays.equals(this.f3735d, c0106i.f3735d) && Arrays.equals(this.f3736e, c0106i.f3736e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(this.f3732a)), Integer.valueOf(Arrays.hashCode(this.f3733b)), Integer.valueOf(Arrays.hashCode(this.f3734c)), Integer.valueOf(Arrays.hashCode(this.f3735d)), Integer.valueOf(Arrays.hashCode(this.f3736e))});
    }

    public final String toString() {
        zzam zza = zzan.zza(this);
        zzch zzf = zzch.zzf();
        byte[] bArr = this.f3732a;
        zza.zzb("keyHandle", zzf.zzg(bArr, 0, bArr.length));
        zzch zzf2 = zzch.zzf();
        byte[] bArr2 = this.f3733b;
        zza.zzb("clientDataJSON", zzf2.zzg(bArr2, 0, bArr2.length));
        zzch zzf3 = zzch.zzf();
        byte[] bArr3 = this.f3734c;
        zza.zzb("authenticatorData", zzf3.zzg(bArr3, 0, bArr3.length));
        zzch zzf4 = zzch.zzf();
        byte[] bArr4 = this.f3735d;
        zza.zzb("signature", zzf4.zzg(bArr4, 0, bArr4.length));
        byte[] bArr5 = this.f3736e;
        if (bArr5 != null) {
            zza.zzb("userHandle", zzch.zzf().zzg(bArr5, 0, bArr5.length));
        }
        return zza.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.F(parcel, 2, this.f3732a, false);
        p8.a.F(parcel, 3, this.f3733b, false);
        p8.a.F(parcel, 4, this.f3734c, false);
        p8.a.F(parcel, 5, this.f3735d, false);
        p8.a.F(parcel, 6, this.f3736e, false);
        p8.a.S(R8, parcel);
    }
}
