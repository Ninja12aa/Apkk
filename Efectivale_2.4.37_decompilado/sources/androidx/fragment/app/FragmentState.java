package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.lifecycle.e;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes.dex */
public final class FragmentState implements Parcelable {
    public static final Parcelable.Creator<FragmentState> CREATOR = new a();

    /* renamed from: b, reason: collision with root package name */
    final String f3478b;

    /* renamed from: e, reason: collision with root package name */
    final String f3479e;

    /* renamed from: f, reason: collision with root package name */
    final boolean f3480f;

    /* renamed from: g, reason: collision with root package name */
    final int f3481g;

    /* renamed from: h, reason: collision with root package name */
    final int f3482h;

    /* renamed from: i, reason: collision with root package name */
    final String f3483i;

    /* renamed from: j, reason: collision with root package name */
    final boolean f3484j;

    /* renamed from: k, reason: collision with root package name */
    final boolean f3485k;

    /* renamed from: l, reason: collision with root package name */
    final boolean f3486l;

    /* renamed from: m, reason: collision with root package name */
    final boolean f3487m;

    /* renamed from: n, reason: collision with root package name */
    final int f3488n;

    /* renamed from: o, reason: collision with root package name */
    final String f3489o;

    /* renamed from: p, reason: collision with root package name */
    final int f3490p;

    /* renamed from: q, reason: collision with root package name */
    final boolean f3491q;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public FragmentState createFromParcel(Parcel parcel) {
            return new FragmentState(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public FragmentState[] newArray(int i6) {
            return new FragmentState[i6];
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public FragmentState(Fragment fragment) {
        this.f3478b = fragment.getClass().getName();
        this.f3479e = fragment.mWho;
        this.f3480f = fragment.mFromLayout;
        this.f3481g = fragment.mFragmentId;
        this.f3482h = fragment.mContainerId;
        this.f3483i = fragment.mTag;
        this.f3484j = fragment.mRetainInstance;
        this.f3485k = fragment.mRemoving;
        this.f3486l = fragment.mDetached;
        this.f3487m = fragment.mHidden;
        this.f3488n = fragment.mMaxState.ordinal();
        this.f3489o = fragment.mTargetWho;
        this.f3490p = fragment.mTargetRequestCode;
        this.f3491q = fragment.mUserVisibleHint;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Fragment a(u uVar, ClassLoader classLoader) {
        Fragment a7 = uVar.a(classLoader, this.f3478b);
        a7.mWho = this.f3479e;
        a7.mFromLayout = this.f3480f;
        a7.mRestored = true;
        a7.mFragmentId = this.f3481g;
        a7.mContainerId = this.f3482h;
        a7.mTag = this.f3483i;
        a7.mRetainInstance = this.f3484j;
        a7.mRemoving = this.f3485k;
        a7.mDetached = this.f3486l;
        a7.mHidden = this.f3487m;
        a7.mMaxState = e.b.values()[this.f3488n];
        a7.mTargetWho = this.f3489o;
        a7.mTargetRequestCode = this.f3490p;
        a7.mUserVisibleHint = this.f3491q;
        return a7;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentState{");
        sb.append(this.f3478b);
        sb.append(" (");
        sb.append(this.f3479e);
        sb.append(")}:");
        if (this.f3480f) {
            sb.append(" fromLayout");
        }
        if (this.f3482h != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.f3482h));
        }
        String str = this.f3483i;
        if (str != null && !str.isEmpty()) {
            sb.append(" tag=");
            sb.append(this.f3483i);
        }
        if (this.f3484j) {
            sb.append(" retainInstance");
        }
        if (this.f3485k) {
            sb.append(" removing");
        }
        if (this.f3486l) {
            sb.append(" detached");
        }
        if (this.f3487m) {
            sb.append(" hidden");
        }
        if (this.f3489o != null) {
            sb.append(" targetWho=");
            sb.append(this.f3489o);
            sb.append(" targetRequestCode=");
            sb.append(this.f3490p);
        }
        if (this.f3491q) {
            sb.append(" userVisibleHint");
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeString(this.f3478b);
        parcel.writeString(this.f3479e);
        parcel.writeInt(this.f3480f ? 1 : 0);
        parcel.writeInt(this.f3481g);
        parcel.writeInt(this.f3482h);
        parcel.writeString(this.f3483i);
        parcel.writeInt(this.f3484j ? 1 : 0);
        parcel.writeInt(this.f3485k ? 1 : 0);
        parcel.writeInt(this.f3486l ? 1 : 0);
        parcel.writeInt(this.f3487m ? 1 : 0);
        parcel.writeInt(this.f3488n);
        parcel.writeString(this.f3489o);
        parcel.writeInt(this.f3490p);
        parcel.writeInt(this.f3491q ? 1 : 0);
    }

    FragmentState(Parcel parcel) {
        this.f3478b = parcel.readString();
        this.f3479e = parcel.readString();
        this.f3480f = parcel.readInt() != 0;
        this.f3481g = parcel.readInt();
        this.f3482h = parcel.readInt();
        this.f3483i = parcel.readString();
        this.f3484j = parcel.readInt() != 0;
        this.f3485k = parcel.readInt() != 0;
        this.f3486l = parcel.readInt() != 0;
        this.f3487m = parcel.readInt() != 0;
        this.f3488n = parcel.readInt();
        this.f3489o = parcel.readString();
        this.f3490p = parcel.readInt();
        this.f3491q = parcel.readInt() != 0;
    }
}
