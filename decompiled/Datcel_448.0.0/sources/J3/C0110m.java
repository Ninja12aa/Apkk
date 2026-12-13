package J3;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import v3.AbstractC1390a;

/* renamed from: J3.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0110m extends AbstractC1390a {
    public static final Parcelable.Creator<C0110m> CREATOR = new Y(2);

    /* renamed from: a, reason: collision with root package name */
    public final EnumC0100c f3744a;

    /* renamed from: b, reason: collision with root package name */
    public final Boolean f3745b;

    /* renamed from: c, reason: collision with root package name */
    public final V f3746c;

    /* renamed from: d, reason: collision with root package name */
    public final I f3747d;

    public C0110m(String str, Boolean bool, String str2, String str3) {
        EnumC0100c a2;
        I i9 = null;
        if (str == null) {
            a2 = null;
        } else {
            try {
                a2 = EnumC0100c.a(str);
            } catch (H | U | C0099b e9) {
                throw new IllegalArgumentException(e9);
            }
        }
        this.f3744a = a2;
        this.f3745b = bool;
        this.f3746c = str2 == null ? null : V.a(str2);
        if (str3 != null) {
            i9 = I.a(str3);
        }
        this.f3747d = i9;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0110m)) {
            return false;
        }
        C0110m c0110m = (C0110m) obj;
        return com.google.android.gms.common.internal.D.j(this.f3744a, c0110m.f3744a) && com.google.android.gms.common.internal.D.j(this.f3745b, c0110m.f3745b) && com.google.android.gms.common.internal.D.j(this.f3746c, c0110m.f3746c) && com.google.android.gms.common.internal.D.j(h(), c0110m.h());
    }

    public final I h() {
        I i9 = this.f3747d;
        if (i9 != null) {
            return i9;
        }
        Boolean bool = this.f3745b;
        if (bool == null || !bool.booleanValue()) {
            return null;
        }
        return I.RESIDENT_KEY_REQUIRED;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f3744a, this.f3745b, this.f3746c, h()});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        EnumC0100c enumC0100c = this.f3744a;
        p8.a.L(parcel, 2, enumC0100c == null ? null : enumC0100c.f3713a, false);
        Boolean bool = this.f3745b;
        if (bool != null) {
            p8.a.Q(parcel, 3, 4);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        }
        V v9 = this.f3746c;
        p8.a.L(parcel, 4, v9 == null ? null : v9.f3700a, false);
        p8.a.L(parcel, 5, h() != null ? h().f3685a : null, false);
        p8.a.S(R8, parcel);
    }
}
