package J3;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.fido.zzbc;
import com.google.android.gms.internal.fido.zzh;
import java.util.ArrayList;
import java.util.Arrays;
import v3.AbstractC1390a;

/* renamed from: J3.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0122z extends AbstractC1390a {
    public static final Parcelable.Creator<C0122z> CREATOR;

    /* renamed from: a, reason: collision with root package name */
    public final E f3780a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f3781b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f3782c;

    static {
        zzbc.zzk(zzh.zza, zzh.zzb);
        CREATOR = new H3.b(10);
    }

    public C0122z(String str, byte[] bArr, ArrayList arrayList) {
        com.google.android.gms.common.internal.D.g(str);
        try {
            this.f3780a = E.a(str);
            com.google.android.gms.common.internal.D.g(bArr);
            this.f3781b = bArr;
            this.f3782c = arrayList;
        } catch (D e9) {
            throw new IllegalArgumentException(e9);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0122z)) {
            return false;
        }
        C0122z c0122z = (C0122z) obj;
        if (!this.f3780a.equals(c0122z.f3780a) || !Arrays.equals(this.f3781b, c0122z.f3781b)) {
            return false;
        }
        ArrayList arrayList = this.f3782c;
        ArrayList arrayList2 = c0122z.f3782c;
        if (arrayList == null && arrayList2 == null) {
            return true;
        }
        return arrayList != null && arrayList2 != null && arrayList.containsAll(arrayList2) && arrayList2.containsAll(arrayList);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f3780a, Integer.valueOf(Arrays.hashCode(this.f3781b)), this.f3782c});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        this.f3780a.getClass();
        p8.a.L(parcel, 2, "public-key", false);
        p8.a.F(parcel, 3, this.f3781b, false);
        p8.a.O(parcel, 4, this.f3782c, false);
        p8.a.S(R8, parcel);
    }
}
