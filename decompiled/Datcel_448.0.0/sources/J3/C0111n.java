package J3;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* renamed from: J3.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0111n extends AbstractC0113p {
    public static final Parcelable.Creator<C0111n> CREATOR = new Y(3);

    /* renamed from: a, reason: collision with root package name */
    public final C0121y f3748a;

    /* renamed from: b, reason: collision with root package name */
    public final Uri f3749b;

    /* renamed from: c, reason: collision with root package name */
    public final byte[] f3750c;

    public C0111n(C0121y c0121y, Uri uri, byte[] bArr) {
        com.google.android.gms.common.internal.D.g(c0121y);
        this.f3748a = c0121y;
        com.google.android.gms.common.internal.D.g(uri);
        boolean z8 = true;
        com.google.android.gms.common.internal.D.a("origin scheme must be non-empty", uri.getScheme() != null);
        com.google.android.gms.common.internal.D.a("origin authority must be non-empty", uri.getAuthority() != null);
        this.f3749b = uri;
        if (bArr != null && bArr.length != 32) {
            z8 = false;
        }
        com.google.android.gms.common.internal.D.a("clientDataHash must be 32 bytes long", z8);
        this.f3750c = bArr;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0111n)) {
            return false;
        }
        C0111n c0111n = (C0111n) obj;
        return com.google.android.gms.common.internal.D.j(this.f3748a, c0111n.f3748a) && com.google.android.gms.common.internal.D.j(this.f3749b, c0111n.f3749b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f3748a, this.f3749b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.K(parcel, 2, this.f3748a, i9, false);
        p8.a.K(parcel, 3, this.f3749b, i9, false);
        p8.a.F(parcel, 4, this.f3750c, false);
        p8.a.S(R8, parcel);
    }
}
