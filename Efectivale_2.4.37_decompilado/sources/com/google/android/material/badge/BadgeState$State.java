package com.google.android.material.badge;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Locale;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class BadgeState$State implements Parcelable {
    public static final Parcelable.Creator<BadgeState$State> CREATOR = new a();

    /* renamed from: b, reason: collision with root package name */
    private int f9096b;

    /* renamed from: e, reason: collision with root package name */
    private Integer f9097e;

    /* renamed from: f, reason: collision with root package name */
    private Integer f9098f;

    /* renamed from: g, reason: collision with root package name */
    private int f9099g;

    /* renamed from: h, reason: collision with root package name */
    private int f9100h;

    /* renamed from: i, reason: collision with root package name */
    private int f9101i;

    /* renamed from: j, reason: collision with root package name */
    private Locale f9102j;

    /* renamed from: k, reason: collision with root package name */
    private CharSequence f9103k;

    /* renamed from: l, reason: collision with root package name */
    private int f9104l;

    /* renamed from: m, reason: collision with root package name */
    private Integer f9105m;

    /* renamed from: n, reason: collision with root package name */
    private Boolean f9106n;

    /* renamed from: o, reason: collision with root package name */
    private Integer f9107o;

    /* renamed from: p, reason: collision with root package name */
    private Integer f9108p;

    /* renamed from: q, reason: collision with root package name */
    private Integer f9109q;

    /* renamed from: r, reason: collision with root package name */
    private Integer f9110r;

    /* renamed from: s, reason: collision with root package name */
    private Integer f9111s;

    /* renamed from: t, reason: collision with root package name */
    private Integer f9112t;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public BadgeState$State createFromParcel(Parcel parcel) {
            return new BadgeState$State(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public BadgeState$State[] newArray(int i6) {
            return new BadgeState$State[i6];
        }
    }

    BadgeState$State(Parcel parcel) {
        this.f9099g = 255;
        this.f9100h = -2;
        this.f9101i = -2;
        this.f9106n = Boolean.TRUE;
        this.f9096b = parcel.readInt();
        this.f9097e = (Integer) parcel.readSerializable();
        this.f9098f = (Integer) parcel.readSerializable();
        this.f9099g = parcel.readInt();
        this.f9100h = parcel.readInt();
        this.f9101i = parcel.readInt();
        this.f9103k = parcel.readString();
        this.f9104l = parcel.readInt();
        this.f9105m = (Integer) parcel.readSerializable();
        this.f9107o = (Integer) parcel.readSerializable();
        this.f9108p = (Integer) parcel.readSerializable();
        this.f9109q = (Integer) parcel.readSerializable();
        this.f9110r = (Integer) parcel.readSerializable();
        this.f9111s = (Integer) parcel.readSerializable();
        this.f9112t = (Integer) parcel.readSerializable();
        this.f9106n = (Boolean) parcel.readSerializable();
        this.f9102j = (Locale) parcel.readSerializable();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        String charSequence;
        parcel.writeInt(this.f9096b);
        parcel.writeSerializable(this.f9097e);
        parcel.writeSerializable(this.f9098f);
        parcel.writeInt(this.f9099g);
        parcel.writeInt(this.f9100h);
        parcel.writeInt(this.f9101i);
        CharSequence charSequence2 = this.f9103k;
        if (charSequence2 == null) {
            charSequence = null;
        } else {
            charSequence = charSequence2.toString();
        }
        parcel.writeString(charSequence);
        parcel.writeInt(this.f9104l);
        parcel.writeSerializable(this.f9105m);
        parcel.writeSerializable(this.f9107o);
        parcel.writeSerializable(this.f9108p);
        parcel.writeSerializable(this.f9109q);
        parcel.writeSerializable(this.f9110r);
        parcel.writeSerializable(this.f9111s);
        parcel.writeSerializable(this.f9112t);
        parcel.writeSerializable(this.f9106n);
        parcel.writeSerializable(this.f9102j);
    }
}
