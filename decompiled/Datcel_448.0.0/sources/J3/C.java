package J3;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import v3.AbstractC1390a;

/* loaded from: classes.dex */
public final class C extends AbstractC1390a {
    public static final Parcelable.Creator<C> CREATOR = new H3.b(13);

    /* renamed from: a, reason: collision with root package name */
    public final String f3672a;

    /* renamed from: b, reason: collision with root package name */
    public final String f3673b;

    /* renamed from: c, reason: collision with root package name */
    public final String f3674c;

    public C(String str, String str2, String str3) {
        com.google.android.gms.common.internal.D.g(str);
        this.f3672a = str;
        com.google.android.gms.common.internal.D.g(str2);
        this.f3673b = str2;
        this.f3674c = str3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C)) {
            return false;
        }
        C c3 = (C) obj;
        return com.google.android.gms.common.internal.D.j(this.f3672a, c3.f3672a) && com.google.android.gms.common.internal.D.j(this.f3673b, c3.f3673b) && com.google.android.gms.common.internal.D.j(this.f3674c, c3.f3674c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f3672a, this.f3673b, this.f3674c});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.L(parcel, 2, this.f3672a, false);
        p8.a.L(parcel, 3, this.f3673b, false);
        p8.a.L(parcel, 4, this.f3674c, false);
        p8.a.S(R8, parcel);
    }
}
