package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class o0 implements Parcelable {
    public static final Parcelable.Creator<o0> CREATOR = new U2.x(23);

    /* renamed from: S, reason: collision with root package name */
    public final String f6032S;

    /* renamed from: T, reason: collision with root package name */
    public final String f6033T;

    /* renamed from: U, reason: collision with root package name */
    public final boolean f6034U;

    /* renamed from: V, reason: collision with root package name */
    public final int f6035V;

    /* renamed from: W, reason: collision with root package name */
    public final int f6036W;

    /* renamed from: X, reason: collision with root package name */
    public final String f6037X;

    /* renamed from: Y, reason: collision with root package name */
    public final boolean f6038Y;

    /* renamed from: Z, reason: collision with root package name */
    public final boolean f6039Z;

    /* renamed from: a0, reason: collision with root package name */
    public final boolean f6040a0;

    /* renamed from: b0, reason: collision with root package name */
    public final boolean f6041b0;

    /* renamed from: c0, reason: collision with root package name */
    public final int f6042c0;

    /* renamed from: d0, reason: collision with root package name */
    public final String f6043d0;

    /* renamed from: e0, reason: collision with root package name */
    public final int f6044e0;

    /* renamed from: f0, reason: collision with root package name */
    public final boolean f6045f0;

    public o0(H h6) {
        this.f6032S = h6.getClass().getName();
        this.f6033T = h6.mWho;
        this.f6034U = h6.mFromLayout;
        this.f6035V = h6.mFragmentId;
        this.f6036W = h6.mContainerId;
        this.f6037X = h6.mTag;
        this.f6038Y = h6.mRetainInstance;
        this.f6039Z = h6.mRemoving;
        this.f6040a0 = h6.mDetached;
        this.f6041b0 = h6.mHidden;
        this.f6042c0 = h6.mMaxState.ordinal();
        this.f6043d0 = h6.mTargetWho;
        this.f6044e0 = h6.mTargetRequestCode;
        this.f6045f0 = h6.mUserVisibleHint;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentState{");
        sb.append(this.f6032S);
        sb.append(" (");
        sb.append(this.f6033T);
        sb.append(")}:");
        if (this.f6034U) {
            sb.append(" fromLayout");
        }
        int i5 = this.f6036W;
        if (i5 != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(i5));
        }
        String str = this.f6037X;
        if (str != null && !str.isEmpty()) {
            sb.append(" tag=");
            sb.append(str);
        }
        if (this.f6038Y) {
            sb.append(" retainInstance");
        }
        if (this.f6039Z) {
            sb.append(" removing");
        }
        if (this.f6040a0) {
            sb.append(" detached");
        }
        if (this.f6041b0) {
            sb.append(" hidden");
        }
        String str2 = this.f6043d0;
        if (str2 != null) {
            sb.append(" targetWho=");
            sb.append(str2);
            sb.append(" targetRequestCode=");
            sb.append(this.f6044e0);
        }
        if (this.f6045f0) {
            sb.append(" userVisibleHint");
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        parcel.writeString(this.f6032S);
        parcel.writeString(this.f6033T);
        parcel.writeInt(this.f6034U ? 1 : 0);
        parcel.writeInt(this.f6035V);
        parcel.writeInt(this.f6036W);
        parcel.writeString(this.f6037X);
        parcel.writeInt(this.f6038Y ? 1 : 0);
        parcel.writeInt(this.f6039Z ? 1 : 0);
        parcel.writeInt(this.f6040a0 ? 1 : 0);
        parcel.writeInt(this.f6041b0 ? 1 : 0);
        parcel.writeInt(this.f6042c0);
        parcel.writeString(this.f6043d0);
        parcel.writeInt(this.f6044e0);
        parcel.writeInt(this.f6045f0 ? 1 : 0);
    }

    public o0(Parcel parcel) {
        this.f6032S = parcel.readString();
        this.f6033T = parcel.readString();
        this.f6034U = parcel.readInt() != 0;
        this.f6035V = parcel.readInt();
        this.f6036W = parcel.readInt();
        this.f6037X = parcel.readString();
        this.f6038Y = parcel.readInt() != 0;
        this.f6039Z = parcel.readInt() != 0;
        this.f6040a0 = parcel.readInt() != 0;
        this.f6041b0 = parcel.readInt() != 0;
        this.f6042c0 = parcel.readInt();
        this.f6043d0 = parcel.readString();
        this.f6044e0 = parcel.readInt();
        this.f6045f0 = parcel.readInt() != 0;
    }
}
