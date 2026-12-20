package com.google.android.gms.wallet.wobs;

import Z5.f;
import Z5.k;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepName;
import java.util.ArrayList;
import p291s5.a;
import p291s5.c;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.2.1 */
/* JADX INFO: loaded from: classes.dex */
@KeepName
public class CommonWalletObject extends a {

    @NonNull
    public static final Parcelable.Creator<CommonWalletObject> CREATOR = new k();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f19486a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f19487b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f19488c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f19489d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f19490e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f19491f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f19492g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Deprecated
    public final String f19493h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f19494i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList f19495j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final f f19496k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f19497l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @Deprecated
    public final String f19498m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Deprecated
    public final String f19499n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final ArrayList f19500o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f19501p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final ArrayList f19502q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final ArrayList f19503r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final ArrayList f19504s;

    public CommonWalletObject() {
        this.f19495j = new ArrayList();
        this.f19497l = new ArrayList();
        this.f19500o = new ArrayList();
        this.f19502q = new ArrayList();
        this.f19503r = new ArrayList();
        this.f19504s = new ArrayList();
    }

    public CommonWalletObject(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i10, ArrayList arrayList, f fVar, ArrayList arrayList2, String str9, String str10, ArrayList arrayList3, boolean z10, ArrayList arrayList4, ArrayList arrayList5, ArrayList arrayList6) {
        this.f19486a = str;
        this.f19487b = str2;
        this.f19488c = str3;
        this.f19489d = str4;
        this.f19490e = str5;
        this.f19491f = str6;
        this.f19492g = str7;
        this.f19493h = str8;
        this.f19494i = i10;
        this.f19495j = arrayList;
        this.f19496k = fVar;
        this.f19497l = arrayList2;
        this.f19498m = str9;
        this.f19499n = str10;
        this.f19500o = arrayList3;
        this.f19501p = z10;
        this.f19502q = arrayList4;
        this.f19503r = arrayList5;
        this.f19504s = arrayList6;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iP = c.p(20293, parcel);
        c.j(parcel, 2, this.f19486a);
        c.j(parcel, 3, this.f19487b);
        c.j(parcel, 4, this.f19488c);
        c.j(parcel, 5, this.f19489d);
        c.j(parcel, 6, this.f19490e);
        c.j(parcel, 7, this.f19491f);
        c.j(parcel, 8, this.f19492g);
        c.j(parcel, 9, this.f19493h);
        c.o(parcel, 10, 4);
        parcel.writeInt(this.f19494i);
        c.n(parcel, 11, this.f19495j);
        c.i(parcel, 12, this.f19496k, i10);
        c.n(parcel, 13, this.f19497l);
        c.j(parcel, 14, this.f19498m);
        c.j(parcel, 15, this.f19499n);
        c.n(parcel, 16, this.f19500o);
        c.o(parcel, 17, 4);
        parcel.writeInt(this.f19501p ? 1 : 0);
        c.n(parcel, 18, this.f19502q);
        c.n(parcel, 19, this.f19503r);
        c.n(parcel, 20, this.f19504s);
        c.q(iP, parcel);
    }
}
