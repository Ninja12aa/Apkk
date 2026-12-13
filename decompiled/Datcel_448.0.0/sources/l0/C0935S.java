package l0;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: l0.S, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0935S implements Parcelable {
    public static final Parcelable.Creator<C0935S> CREATOR = new com.google.android.material.datepicker.n(12);

    /* renamed from: A, reason: collision with root package name */
    public final int f13810A;

    /* renamed from: B, reason: collision with root package name */
    public final boolean f13811B;

    /* renamed from: a, reason: collision with root package name */
    public final String f13812a;

    /* renamed from: b, reason: collision with root package name */
    public final String f13813b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f13814c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f13815d;

    /* renamed from: e, reason: collision with root package name */
    public final int f13816e;

    /* renamed from: f, reason: collision with root package name */
    public final int f13817f;

    /* renamed from: t, reason: collision with root package name */
    public final String f13818t;

    /* renamed from: u, reason: collision with root package name */
    public final boolean f13819u;

    /* renamed from: v, reason: collision with root package name */
    public final boolean f13820v;

    /* renamed from: w, reason: collision with root package name */
    public final boolean f13821w;

    /* renamed from: x, reason: collision with root package name */
    public final boolean f13822x;

    /* renamed from: y, reason: collision with root package name */
    public final int f13823y;

    /* renamed from: z, reason: collision with root package name */
    public final String f13824z;

    public C0935S(AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x) {
        this.f13812a = abstractComponentCallbacksC0965x.getClass().getName();
        this.f13813b = abstractComponentCallbacksC0965x.f13997e;
        this.f13814c = abstractComponentCallbacksC0965x.f13965A;
        this.f13815d = abstractComponentCallbacksC0965x.f13967C;
        this.f13816e = abstractComponentCallbacksC0965x.f13975K;
        this.f13817f = abstractComponentCallbacksC0965x.f13976L;
        this.f13818t = abstractComponentCallbacksC0965x.f13977M;
        this.f13819u = abstractComponentCallbacksC0965x.P;
        this.f13820v = abstractComponentCallbacksC0965x.f14009y;
        this.f13821w = abstractComponentCallbacksC0965x.f13979O;
        this.f13822x = abstractComponentCallbacksC0965x.f13978N;
        this.f13823y = abstractComponentCallbacksC0965x.f13993b0.ordinal();
        this.f13824z = abstractComponentCallbacksC0965x.f14005u;
        this.f13810A = abstractComponentCallbacksC0965x.f14006v;
        this.f13811B = abstractComponentCallbacksC0965x.f13986W;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentState{");
        sb.append(this.f13812a);
        sb.append(" (");
        sb.append(this.f13813b);
        sb.append(")}:");
        if (this.f13814c) {
            sb.append(" fromLayout");
        }
        if (this.f13815d) {
            sb.append(" dynamicContainer");
        }
        int i9 = this.f13817f;
        if (i9 != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(i9));
        }
        String str = this.f13818t;
        if (str != null && !str.isEmpty()) {
            sb.append(" tag=");
            sb.append(str);
        }
        if (this.f13819u) {
            sb.append(" retainInstance");
        }
        if (this.f13820v) {
            sb.append(" removing");
        }
        if (this.f13821w) {
            sb.append(" detached");
        }
        if (this.f13822x) {
            sb.append(" hidden");
        }
        String str2 = this.f13824z;
        if (str2 != null) {
            sb.append(" targetWho=");
            sb.append(str2);
            sb.append(" targetRequestCode=");
            sb.append(this.f13810A);
        }
        if (this.f13811B) {
            sb.append(" userVisibleHint");
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        parcel.writeString(this.f13812a);
        parcel.writeString(this.f13813b);
        parcel.writeInt(this.f13814c ? 1 : 0);
        parcel.writeInt(this.f13815d ? 1 : 0);
        parcel.writeInt(this.f13816e);
        parcel.writeInt(this.f13817f);
        parcel.writeString(this.f13818t);
        parcel.writeInt(this.f13819u ? 1 : 0);
        parcel.writeInt(this.f13820v ? 1 : 0);
        parcel.writeInt(this.f13821w ? 1 : 0);
        parcel.writeInt(this.f13822x ? 1 : 0);
        parcel.writeInt(this.f13823y);
        parcel.writeString(this.f13824z);
        parcel.writeInt(this.f13810A);
        parcel.writeInt(this.f13811B ? 1 : 0);
    }

    public C0935S(Parcel parcel) {
        this.f13812a = parcel.readString();
        this.f13813b = parcel.readString();
        this.f13814c = parcel.readInt() != 0;
        this.f13815d = parcel.readInt() != 0;
        this.f13816e = parcel.readInt();
        this.f13817f = parcel.readInt();
        this.f13818t = parcel.readString();
        this.f13819u = parcel.readInt() != 0;
        this.f13820v = parcel.readInt() != 0;
        this.f13821w = parcel.readInt() != 0;
        this.f13822x = parcel.readInt() != 0;
        this.f13823y = parcel.readInt();
        this.f13824z = parcel.readString();
        this.f13810A = parcel.readInt();
        this.f13811B = parcel.readInt() != 0;
    }
}
