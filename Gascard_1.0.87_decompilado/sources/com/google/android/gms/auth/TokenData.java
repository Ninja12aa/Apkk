package com.google.android.gms.auth;

import O2.AbstractC0332r8;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import n2.C1483f;
import v2.v;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class TokenData extends AbstractC1868a implements ReflectedParcelable {
    public static final Parcelable.Creator<TokenData> CREATOR = new C1483f(0);

    /* renamed from: H, reason: collision with root package name */
    public final int f6479H;

    /* renamed from: L, reason: collision with root package name */
    public final String f6480L;

    /* renamed from: M, reason: collision with root package name */
    public final Long f6481M;

    /* renamed from: Q, reason: collision with root package name */
    public final boolean f6482Q;

    /* renamed from: X, reason: collision with root package name */
    public final boolean f6483X;

    /* renamed from: Y, reason: collision with root package name */
    public final List f6484Y;

    /* renamed from: Z, reason: collision with root package name */
    public final String f6485Z;

    public TokenData(int i6, String str, Long l4, boolean z3, boolean z4, ArrayList arrayList, String str2) {
        this.f6479H = i6;
        v.d(str);
        this.f6480L = str;
        this.f6481M = l4;
        this.f6482Q = z3;
        this.f6483X = z4;
        this.f6484Y = arrayList;
        this.f6485Z = str2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof TokenData)) {
            return false;
        }
        TokenData tokenData = (TokenData) obj;
        if (!TextUtils.equals(this.f6480L, tokenData.f6480L) || !v.k(this.f6481M, tokenData.f6481M) || this.f6482Q != tokenData.f6482Q || this.f6483X != tokenData.f6483X || !v.k(this.f6484Y, tokenData.f6484Y) || !v.k(this.f6485Z, tokenData.f6485Z)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f6480L, this.f6481M, Boolean.valueOf(this.f6482Q), Boolean.valueOf(this.f6483X), this.f6484Y, this.f6485Z});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.k(parcel, 1, 4);
        parcel.writeInt(this.f6479H);
        AbstractC0332r8.g(parcel, 2, this.f6480L);
        Long l6 = this.f6481M;
        if (l6 != null) {
            AbstractC0332r8.k(parcel, 3, 8);
            parcel.writeLong(l6.longValue());
        }
        AbstractC0332r8.k(parcel, 4, 4);
        parcel.writeInt(this.f6482Q ? 1 : 0);
        AbstractC0332r8.k(parcel, 5, 4);
        parcel.writeInt(this.f6483X ? 1 : 0);
        List<String> list = this.f6484Y;
        if (list != null) {
            int l7 = AbstractC0332r8.l(parcel, 6);
            parcel.writeStringList(list);
            AbstractC0332r8.m(parcel, l7);
        }
        AbstractC0332r8.g(parcel, 7, this.f6485Z);
        AbstractC0332r8.m(parcel, l4);
    }
}
