package androidx.fragment.app;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.fragment.app.n;
import java.util.ArrayList;

/* loaded from: classes.dex */
final class p implements Parcelable {
    public static final Parcelable.Creator<p> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    ArrayList f3673a;

    /* renamed from: b, reason: collision with root package name */
    ArrayList f3674b;

    /* renamed from: c, reason: collision with root package name */
    b[] f3675c;

    /* renamed from: d, reason: collision with root package name */
    int f3676d;

    /* renamed from: e, reason: collision with root package name */
    String f3677e;

    /* renamed from: f, reason: collision with root package name */
    ArrayList f3678f;

    /* renamed from: g, reason: collision with root package name */
    ArrayList f3679g;

    /* renamed from: h, reason: collision with root package name */
    ArrayList f3680h;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public p createFromParcel(Parcel parcel) {
            return new p(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public p[] newArray(int i10) {
            return new p[i10];
        }
    }

    public p() {
        this.f3677e = null;
        this.f3678f = new ArrayList();
        this.f3679g = new ArrayList();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeTypedList(this.f3673a);
        parcel.writeStringList(this.f3674b);
        parcel.writeTypedArray(this.f3675c, i10);
        parcel.writeInt(this.f3676d);
        parcel.writeString(this.f3677e);
        parcel.writeStringList(this.f3678f);
        parcel.writeTypedList(this.f3679g);
        parcel.writeTypedList(this.f3680h);
    }

    public p(Parcel parcel) {
        this.f3677e = null;
        this.f3678f = new ArrayList();
        this.f3679g = new ArrayList();
        this.f3673a = parcel.createTypedArrayList(t.CREATOR);
        this.f3674b = parcel.createStringArrayList();
        this.f3675c = (b[]) parcel.createTypedArray(b.CREATOR);
        this.f3676d = parcel.readInt();
        this.f3677e = parcel.readString();
        this.f3678f = parcel.createStringArrayList();
        this.f3679g = parcel.createTypedArrayList(Bundle.CREATOR);
        this.f3680h = parcel.createTypedArrayList(n.m.CREATOR);
    }
}
