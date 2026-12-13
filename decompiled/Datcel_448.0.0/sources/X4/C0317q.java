package X4;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: X4.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0317q extends AbstractC0304d {
    public static final Parcelable.Creator<C0317q> CREATOR = new I(0);

    /* renamed from: a, reason: collision with root package name */
    public final String f7565a;

    public C0317q(String str) {
        com.google.android.gms.common.internal.D.d(str);
        this.f7565a = str;
    }

    @Override // X4.AbstractC0304d
    public final String h() {
        return "github.com";
    }

    @Override // X4.AbstractC0304d
    public final String i() {
        return "github.com";
    }

    @Override // X4.AbstractC0304d
    public final AbstractC0304d j() {
        return new C0317q(this.f7565a);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.L(parcel, 1, this.f7565a, false);
        p8.a.S(R8, parcel);
    }
}
