package X4;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: X4.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0306f extends AbstractC0304d {
    public static final Parcelable.Creator<C0306f> CREATOR = new I(13);

    /* renamed from: a, reason: collision with root package name */
    public final String f7554a;

    public C0306f(String str) {
        com.google.android.gms.common.internal.D.d(str);
        this.f7554a = str;
    }

    @Override // X4.AbstractC0304d
    public final String h() {
        return "facebook.com";
    }

    @Override // X4.AbstractC0304d
    public final String i() {
        return "facebook.com";
    }

    @Override // X4.AbstractC0304d
    public final AbstractC0304d j() {
        return new C0306f(this.f7554a);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.L(parcel, 1, this.f7554a, false);
        p8.a.S(R8, parcel);
    }
}
