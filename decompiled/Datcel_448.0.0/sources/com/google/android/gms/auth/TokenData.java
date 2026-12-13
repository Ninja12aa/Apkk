package com.google.android.gms.auth;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.D;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.material.datepicker.n;
import java.util.ArrayList;
import java.util.Arrays;
import p8.a;
import v3.AbstractC1390a;

/* loaded from: classes.dex */
public class TokenData extends AbstractC1390a implements ReflectedParcelable {
    public static final Parcelable.Creator<TokenData> CREATOR = new n(7);

    /* renamed from: a, reason: collision with root package name */
    public final int f9908a;

    /* renamed from: b, reason: collision with root package name */
    public final String f9909b;

    /* renamed from: c, reason: collision with root package name */
    public final Long f9910c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f9911d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f9912e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f9913f;

    /* renamed from: t, reason: collision with root package name */
    public final String f9914t;

    public TokenData(int i9, String str, Long l, boolean z8, boolean z9, ArrayList arrayList, String str2) {
        this.f9908a = i9;
        D.d(str);
        this.f9909b = str;
        this.f9910c = l;
        this.f9911d = z8;
        this.f9912e = z9;
        this.f9913f = arrayList;
        this.f9914t = str2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof TokenData)) {
            return false;
        }
        TokenData tokenData = (TokenData) obj;
        return TextUtils.equals(this.f9909b, tokenData.f9909b) && D.j(this.f9910c, tokenData.f9910c) && this.f9911d == tokenData.f9911d && this.f9912e == tokenData.f9912e && D.j(this.f9913f, tokenData.f9913f) && D.j(this.f9914t, tokenData.f9914t);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f9909b, this.f9910c, Boolean.valueOf(this.f9911d), Boolean.valueOf(this.f9912e), this.f9913f, this.f9914t});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = a.R(20293, parcel);
        a.Q(parcel, 1, 4);
        parcel.writeInt(this.f9908a);
        a.L(parcel, 2, this.f9909b, false);
        a.J(parcel, 3, this.f9910c);
        a.Q(parcel, 4, 4);
        parcel.writeInt(this.f9911d ? 1 : 0);
        a.Q(parcel, 5, 4);
        parcel.writeInt(this.f9912e ? 1 : 0);
        a.M(parcel, 6, this.f9913f);
        a.L(parcel, 7, this.f9914t, false);
        a.S(R8, parcel);
    }
}
