package X4;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.p002firebaseauthapi.zzae;
import com.google.android.gms.internal.p002firebaseauthapi.zzait;

/* loaded from: classes.dex */
public final class K extends AbstractC0304d {
    public static final Parcelable.Creator<K> CREATOR = new I(11);

    /* renamed from: a, reason: collision with root package name */
    public final String f7506a;

    /* renamed from: b, reason: collision with root package name */
    public final String f7507b;

    /* renamed from: c, reason: collision with root package name */
    public final String f7508c;

    /* renamed from: d, reason: collision with root package name */
    public final zzait f7509d;

    /* renamed from: e, reason: collision with root package name */
    public final String f7510e;

    /* renamed from: f, reason: collision with root package name */
    public final String f7511f;

    /* renamed from: t, reason: collision with root package name */
    public final String f7512t;

    public K(String str, String str2, String str3, zzait zzaitVar, String str4, String str5, String str6) {
        this.f7506a = zzae.zzb(str);
        this.f7507b = str2;
        this.f7508c = str3;
        this.f7509d = zzaitVar;
        this.f7510e = str4;
        this.f7511f = str5;
        this.f7512t = str6;
    }

    public static K k(zzait zzaitVar) {
        com.google.android.gms.common.internal.D.h(zzaitVar, "Must specify a non-null webSignInCredential");
        return new K(null, null, null, zzaitVar, null, null, null);
    }

    @Override // X4.AbstractC0304d
    public final String h() {
        return this.f7506a;
    }

    @Override // X4.AbstractC0304d
    public final String i() {
        return this.f7506a;
    }

    @Override // X4.AbstractC0304d
    public final AbstractC0304d j() {
        return new K(this.f7506a, this.f7507b, this.f7508c, this.f7509d, this.f7510e, this.f7511f, this.f7512t);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.L(parcel, 1, this.f7506a, false);
        p8.a.L(parcel, 2, this.f7507b, false);
        p8.a.L(parcel, 3, this.f7508c, false);
        p8.a.K(parcel, 4, this.f7509d, i9, false);
        p8.a.L(parcel, 5, this.f7510e, false);
        p8.a.L(parcel, 6, this.f7511f, false);
        p8.a.L(parcel, 7, this.f7512t, false);
        p8.a.S(R8, parcel);
    }
}
