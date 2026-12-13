package k3;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.material.datepicker.n;
import v3.AbstractC1390a;

/* renamed from: k3.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0907b extends AbstractC1390a {
    public static final Parcelable.Creator<C0907b> CREATOR = new n(5);

    /* renamed from: a, reason: collision with root package name */
    public final int f13673a;

    /* renamed from: b, reason: collision with root package name */
    public final int f13674b;

    /* renamed from: c, reason: collision with root package name */
    public final String f13675c;

    /* renamed from: d, reason: collision with root package name */
    public final Account f13676d;

    public C0907b(int i9, int i10, String str, Account account) {
        this.f13673a = i9;
        this.f13674b = i10;
        this.f13675c = str;
        if (account != null || TextUtils.isEmpty(str)) {
            this.f13676d = account;
        } else {
            this.f13676d = new Account(str, "com.google");
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.Q(parcel, 1, 4);
        parcel.writeInt(this.f13673a);
        p8.a.Q(parcel, 2, 4);
        parcel.writeInt(this.f13674b);
        p8.a.L(parcel, 3, this.f13675c, false);
        p8.a.K(parcel, 4, this.f13676d, i9, false);
        p8.a.S(R8, parcel);
    }
}
