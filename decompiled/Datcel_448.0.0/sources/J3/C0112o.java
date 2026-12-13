package J3;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* renamed from: J3.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0112o extends AbstractC0113p {
    public static final Parcelable.Creator<C0112o> CREATOR = new Y(4);

    /* renamed from: a, reason: collision with root package name */
    public final B f3751a;

    /* renamed from: b, reason: collision with root package name */
    public final Uri f3752b;

    /* renamed from: c, reason: collision with root package name */
    public final byte[] f3753c;

    public C0112o(B b9, Uri uri, byte[] bArr) {
        com.google.android.gms.common.internal.D.g(b9);
        this.f3751a = b9;
        com.google.android.gms.common.internal.D.g(uri);
        boolean z8 = true;
        com.google.android.gms.common.internal.D.a("origin scheme must be non-empty", uri.getScheme() != null);
        com.google.android.gms.common.internal.D.a("origin authority must be non-empty", uri.getAuthority() != null);
        this.f3752b = uri;
        if (bArr != null && bArr.length != 32) {
            z8 = false;
        }
        com.google.android.gms.common.internal.D.a("clientDataHash must be 32 bytes long", z8);
        this.f3753c = bArr;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0112o)) {
            return false;
        }
        C0112o c0112o = (C0112o) obj;
        return com.google.android.gms.common.internal.D.j(this.f3751a, c0112o.f3751a) && com.google.android.gms.common.internal.D.j(this.f3752b, c0112o.f3752b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f3751a, this.f3752b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.K(parcel, 2, this.f3751a, i9, false);
        p8.a.K(parcel, 3, this.f3752b, i9, false);
        p8.a.F(parcel, 4, this.f3753c, false);
        p8.a.S(R8, parcel);
    }
}
