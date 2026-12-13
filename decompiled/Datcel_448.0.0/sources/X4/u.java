package X4;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;

/* loaded from: classes.dex */
public final class u extends AbstractC0304d implements Cloneable {
    public static final Parcelable.Creator<u> CREATOR = new I(3);

    /* renamed from: a, reason: collision with root package name */
    public final String f7568a;

    /* renamed from: b, reason: collision with root package name */
    public final String f7569b;

    /* renamed from: c, reason: collision with root package name */
    public final String f7570c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f7571d;

    /* renamed from: e, reason: collision with root package name */
    public final String f7572e;

    public u(String str, String str2, String str3, String str4, boolean z8) {
        com.google.android.gms.common.internal.D.a("Cannot create PhoneAuthCredential without either sessionInfo + smsCode or temporary proof + phoneNumber.", ((TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) && (TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4))) ? false : true);
        this.f7568a = str;
        this.f7569b = str2;
        this.f7570c = str3;
        this.f7571d = z8;
        this.f7572e = str4;
    }

    public static u k(String str, String str2) {
        return new u(str, str2, null, null, true);
    }

    public final Object clone() {
        boolean z8 = this.f7571d;
        return new u(this.f7568a, this.f7569b, this.f7570c, this.f7572e, z8);
    }

    @Override // X4.AbstractC0304d
    public final String h() {
        return "phone";
    }

    @Override // X4.AbstractC0304d
    public final String i() {
        return "phone";
    }

    @Override // X4.AbstractC0304d
    public final AbstractC0304d j() {
        return (u) clone();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.L(parcel, 1, this.f7568a, false);
        p8.a.L(parcel, 2, this.f7569b, false);
        p8.a.L(parcel, 4, this.f7570c, false);
        boolean z8 = this.f7571d;
        p8.a.Q(parcel, 5, 4);
        parcel.writeInt(z8 ? 1 : 0);
        p8.a.L(parcel, 6, this.f7572e, false);
        p8.a.S(R8, parcel);
    }
}
