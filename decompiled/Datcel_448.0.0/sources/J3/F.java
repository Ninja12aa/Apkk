package J3;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import v3.AbstractC1390a;

/* loaded from: classes.dex */
public final class F extends AbstractC1390a {
    public static final Parcelable.Creator<F> CREATOR = new H3.b(15);

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f3676a;

    /* renamed from: b, reason: collision with root package name */
    public final String f3677b;

    /* renamed from: c, reason: collision with root package name */
    public final String f3678c;

    /* renamed from: d, reason: collision with root package name */
    public final String f3679d;

    public F(String str, String str2, String str3, byte[] bArr) {
        com.google.android.gms.common.internal.D.g(bArr);
        this.f3676a = bArr;
        com.google.android.gms.common.internal.D.g(str);
        this.f3677b = str;
        this.f3678c = str2;
        com.google.android.gms.common.internal.D.g(str3);
        this.f3679d = str3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof F)) {
            return false;
        }
        F f9 = (F) obj;
        return Arrays.equals(this.f3676a, f9.f3676a) && com.google.android.gms.common.internal.D.j(this.f3677b, f9.f3677b) && com.google.android.gms.common.internal.D.j(this.f3678c, f9.f3678c) && com.google.android.gms.common.internal.D.j(this.f3679d, f9.f3679d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f3676a, this.f3677b, this.f3678c, this.f3679d});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.F(parcel, 2, this.f3676a, false);
        p8.a.L(parcel, 3, this.f3677b, false);
        p8.a.L(parcel, 4, this.f3678c, false);
        p8.a.L(parcel, 5, this.f3679d, false);
        p8.a.S(R8, parcel);
    }
}
