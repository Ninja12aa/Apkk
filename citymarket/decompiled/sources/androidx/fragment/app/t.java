package androidx.fragment.app;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
final class t implements Parcelable {
    public static final Parcelable.Creator<t> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    final String f3694a;

    /* renamed from: b, reason: collision with root package name */
    final String f3695b;

    /* renamed from: c, reason: collision with root package name */
    final boolean f3696c;

    /* renamed from: d, reason: collision with root package name */
    final int f3697d;

    /* renamed from: e, reason: collision with root package name */
    final int f3698e;

    /* renamed from: f, reason: collision with root package name */
    final String f3699f;

    /* renamed from: g, reason: collision with root package name */
    final boolean f3700g;

    /* renamed from: h, reason: collision with root package name */
    final boolean f3701h;

    /* renamed from: i, reason: collision with root package name */
    final boolean f3702i;

    /* renamed from: j, reason: collision with root package name */
    final Bundle f3703j;

    /* renamed from: k, reason: collision with root package name */
    final boolean f3704k;

    /* renamed from: l, reason: collision with root package name */
    final int f3705l;

    /* renamed from: m, reason: collision with root package name */
    Bundle f3706m;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public t createFromParcel(Parcel parcel) {
            return new t(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public t[] newArray(int i10) {
            return new t[i10];
        }
    }

    t(Parcel parcel) {
        this.f3694a = parcel.readString();
        this.f3695b = parcel.readString();
        this.f3696c = parcel.readInt() != 0;
        this.f3697d = parcel.readInt();
        this.f3698e = parcel.readInt();
        this.f3699f = parcel.readString();
        this.f3700g = parcel.readInt() != 0;
        this.f3701h = parcel.readInt() != 0;
        this.f3702i = parcel.readInt() != 0;
        this.f3703j = parcel.readBundle();
        this.f3704k = parcel.readInt() != 0;
        this.f3706m = parcel.readBundle();
        this.f3705l = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("FragmentState{");
        sb2.append(this.f3694a);
        sb2.append(" (");
        sb2.append(this.f3695b);
        sb2.append(")}:");
        if (this.f3696c) {
            sb2.append(" fromLayout");
        }
        if (this.f3698e != 0) {
            sb2.append(" id=0x");
            sb2.append(Integer.toHexString(this.f3698e));
        }
        String str = this.f3699f;
        if (str != null && !str.isEmpty()) {
            sb2.append(" tag=");
            sb2.append(this.f3699f);
        }
        if (this.f3700g) {
            sb2.append(" retainInstance");
        }
        if (this.f3701h) {
            sb2.append(" removing");
        }
        if (this.f3702i) {
            sb2.append(" detached");
        }
        if (this.f3704k) {
            sb2.append(" hidden");
        }
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f3694a);
        parcel.writeString(this.f3695b);
        parcel.writeInt(this.f3696c ? 1 : 0);
        parcel.writeInt(this.f3697d);
        parcel.writeInt(this.f3698e);
        parcel.writeString(this.f3699f);
        parcel.writeInt(this.f3700g ? 1 : 0);
        parcel.writeInt(this.f3701h ? 1 : 0);
        parcel.writeInt(this.f3702i ? 1 : 0);
        parcel.writeBundle(this.f3703j);
        parcel.writeInt(this.f3704k ? 1 : 0);
        parcel.writeBundle(this.f3706m);
        parcel.writeInt(this.f3705l);
    }

    t(Fragment fragment) {
        this.f3694a = fragment.getClass().getName();
        this.f3695b = fragment.mWho;
        this.f3696c = fragment.mFromLayout;
        this.f3697d = fragment.mFragmentId;
        this.f3698e = fragment.mContainerId;
        this.f3699f = fragment.mTag;
        this.f3700g = fragment.mRetainInstance;
        this.f3701h = fragment.mRemoving;
        this.f3702i = fragment.mDetached;
        this.f3703j = fragment.mArguments;
        this.f3704k = fragment.mHidden;
        this.f3705l = fragment.mMaxState.ordinal();
    }
}
