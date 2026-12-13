package X4;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;

/* renamed from: X4.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0305e extends AbstractC0304d {
    public static final Parcelable.Creator<C0305e> CREATOR = new I(12);

    /* renamed from: a, reason: collision with root package name */
    public final String f7549a;

    /* renamed from: b, reason: collision with root package name */
    public final String f7550b;

    /* renamed from: c, reason: collision with root package name */
    public final String f7551c;

    /* renamed from: d, reason: collision with root package name */
    public String f7552d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f7553e;

    public C0305e(String str, String str2, String str3, String str4, boolean z8) {
        com.google.android.gms.common.internal.D.d(str);
        this.f7549a = str;
        if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3)) {
            throw new IllegalArgumentException("Cannot create an EmailAuthCredential without a password or emailLink.");
        }
        this.f7550b = str2;
        this.f7551c = str3;
        this.f7552d = str4;
        this.f7553e = z8;
    }

    @Override // X4.AbstractC0304d
    public final String h() {
        return "password";
    }

    @Override // X4.AbstractC0304d
    public final String i() {
        return !TextUtils.isEmpty(this.f7550b) ? "password" : "emailLink";
    }

    @Override // X4.AbstractC0304d
    public final AbstractC0304d j() {
        return new C0305e(this.f7549a, this.f7550b, this.f7551c, this.f7552d, this.f7553e);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.L(parcel, 1, this.f7549a, false);
        p8.a.L(parcel, 2, this.f7550b, false);
        p8.a.L(parcel, 3, this.f7551c, false);
        p8.a.L(parcel, 4, this.f7552d, false);
        boolean z8 = this.f7553e;
        p8.a.Q(parcel, 5, 4);
        parcel.writeInt(z8 ? 1 : 0);
        p8.a.S(R8, parcel);
    }
}
