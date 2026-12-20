package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: FragmentState.java */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class y implements Parcelable {
    public static final Parcelable.Creator<y> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f15206a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f15207b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f15208c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f15209d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f15210e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f15211f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f15212g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f15213h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f15214i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f15215j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f15216k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f15217l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f15218m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f15219n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f15220o;

    /* JADX INFO: compiled from: FragmentState.java */
    public class a implements Parcelable.Creator<y> {
        @Override // android.os.Parcelable.Creator
        public final y createFromParcel(Parcel parcel) {
            return new y(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final y[] newArray(int i10) {
            return new y[i10];
        }
    }

    public y(Parcel parcel) {
        this.f15206a = parcel.readString();
        this.f15207b = parcel.readString();
        this.f15208c = parcel.readInt() != 0;
        this.f15209d = parcel.readInt() != 0;
        this.f15210e = parcel.readInt();
        this.f15211f = parcel.readInt();
        this.f15212g = parcel.readString();
        this.f15213h = parcel.readInt() != 0;
        this.f15214i = parcel.readInt() != 0;
        this.f15215j = parcel.readInt() != 0;
        this.f15216k = parcel.readInt() != 0;
        this.f15217l = parcel.readInt();
        this.f15218m = parcel.readString();
        this.f15219n = parcel.readInt();
        this.f15220o = parcel.readInt() != 0;
    }

    public y(ComponentCallbacksC1470g componentCallbacksC1470g) {
        this.f15206a = componentCallbacksC1470g.getClass().getName();
        this.f15207b = componentCallbacksC1470g.mWho;
        this.f15208c = componentCallbacksC1470g.mFromLayout;
        this.f15209d = componentCallbacksC1470g.mInDynamicContainer;
        this.f15210e = componentCallbacksC1470g.mFragmentId;
        this.f15211f = componentCallbacksC1470g.mContainerId;
        this.f15212g = componentCallbacksC1470g.mTag;
        this.f15213h = componentCallbacksC1470g.mRetainInstance;
        this.f15214i = componentCallbacksC1470g.mRemoving;
        this.f15215j = componentCallbacksC1470g.mDetached;
        this.f15216k = componentCallbacksC1470g.mHidden;
        this.f15217l = componentCallbacksC1470g.mMaxState.ordinal();
        this.f15218m = componentCallbacksC1470g.mTargetWho;
        this.f15219n = componentCallbacksC1470g.mTargetRequestCode;
        this.f15220o = componentCallbacksC1470g.mUserVisibleHint;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @NonNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("FragmentState{");
        sb2.append(this.f15206a);
        sb2.append(" (");
        sb2.append(this.f15207b);
        sb2.append(")}:");
        if (this.f15208c) {
            sb2.append(" fromLayout");
        }
        if (this.f15209d) {
            sb2.append(" dynamicContainer");
        }
        int i10 = this.f15211f;
        if (i10 != 0) {
            sb2.append(" id=0x");
            sb2.append(Integer.toHexString(i10));
        }
        String str = this.f15212g;
        if (str != null && !str.isEmpty()) {
            sb2.append(" tag=");
            sb2.append(str);
        }
        if (this.f15213h) {
            sb2.append(" retainInstance");
        }
        if (this.f15214i) {
            sb2.append(" removing");
        }
        if (this.f15215j) {
            sb2.append(" detached");
        }
        if (this.f15216k) {
            sb2.append(" hidden");
        }
        String str2 = this.f15218m;
        if (str2 != null) {
            sb2.append(" targetWho=");
            sb2.append(str2);
            sb2.append(" targetRequestCode=");
            sb2.append(this.f15219n);
        }
        if (this.f15220o) {
            sb2.append(" userVisibleHint");
        }
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f15206a);
        parcel.writeString(this.f15207b);
        parcel.writeInt(this.f15208c ? 1 : 0);
        parcel.writeInt(this.f15209d ? 1 : 0);
        parcel.writeInt(this.f15210e);
        parcel.writeInt(this.f15211f);
        parcel.writeString(this.f15212g);
        parcel.writeInt(this.f15213h ? 1 : 0);
        parcel.writeInt(this.f15214i ? 1 : 0);
        parcel.writeInt(this.f15215j ? 1 : 0);
        parcel.writeInt(this.f15216k ? 1 : 0);
        parcel.writeInt(this.f15217l);
        parcel.writeString(this.f15218m);
        parcel.writeInt(this.f15219n);
        parcel.writeInt(this.f15220o ? 1 : 0);
    }
}
