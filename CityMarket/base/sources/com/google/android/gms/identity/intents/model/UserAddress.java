package com.google.android.gms.identity.intents.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ReflectedParcelable;
import p291s5.a;
import p291s5.c;

/* JADX INFO: compiled from: com.google.android.gms:play-services-identity@@17.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class UserAddress extends a implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<UserAddress> CREATOR = new C5.a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f17157a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f17158b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f17159c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f17160d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f17161e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f17162f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f17163g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f17164h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f17165i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f17166j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f17167k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f17168l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f17169m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final String f17170n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final String f17171o;

    public UserAddress() {
    }

    public UserAddress(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, boolean z10, String str13, String str14) {
        this.f17157a = str;
        this.f17158b = str2;
        this.f17159c = str3;
        this.f17160d = str4;
        this.f17161e = str5;
        this.f17162f = str6;
        this.f17163g = str7;
        this.f17164h = str8;
        this.f17165i = str9;
        this.f17166j = str10;
        this.f17167k = str11;
        this.f17168l = str12;
        this.f17169m = z10;
        this.f17170n = str13;
        this.f17171o = str14;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iP = c.p(20293, parcel);
        c.j(parcel, 2, this.f17157a);
        c.j(parcel, 3, this.f17158b);
        c.j(parcel, 4, this.f17159c);
        c.j(parcel, 5, this.f17160d);
        c.j(parcel, 6, this.f17161e);
        c.j(parcel, 7, this.f17162f);
        c.j(parcel, 8, this.f17163g);
        c.j(parcel, 9, this.f17164h);
        c.j(parcel, 10, this.f17165i);
        c.j(parcel, 11, this.f17166j);
        c.j(parcel, 12, this.f17167k);
        c.j(parcel, 13, this.f17168l);
        c.o(parcel, 14, 4);
        parcel.writeInt(this.f17169m ? 1 : 0);
        c.j(parcel, 15, this.f17170n);
        c.j(parcel, 16, this.f17171o);
        c.q(iP, parcel);
    }
}
