package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.fragment.app.FragmentManager;
import java.util.ArrayList;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes.dex */
public final class FragmentManagerState implements Parcelable {
    public static final Parcelable.Creator<FragmentManagerState> CREATOR = new a();

    /* renamed from: b, reason: collision with root package name */
    ArrayList f3470b;

    /* renamed from: e, reason: collision with root package name */
    ArrayList f3471e;

    /* renamed from: f, reason: collision with root package name */
    BackStackRecordState[] f3472f;

    /* renamed from: g, reason: collision with root package name */
    int f3473g;

    /* renamed from: h, reason: collision with root package name */
    String f3474h;

    /* renamed from: i, reason: collision with root package name */
    ArrayList f3475i;

    /* renamed from: j, reason: collision with root package name */
    ArrayList f3476j;

    /* renamed from: k, reason: collision with root package name */
    ArrayList f3477k;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public FragmentManagerState createFromParcel(Parcel parcel) {
            return new FragmentManagerState(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public FragmentManagerState[] newArray(int i6) {
            return new FragmentManagerState[i6];
        }
    }

    public FragmentManagerState() {
        this.f3474h = null;
        this.f3475i = new ArrayList();
        this.f3476j = new ArrayList();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeStringList(this.f3470b);
        parcel.writeStringList(this.f3471e);
        parcel.writeTypedArray(this.f3472f, i6);
        parcel.writeInt(this.f3473g);
        parcel.writeString(this.f3474h);
        parcel.writeStringList(this.f3475i);
        parcel.writeTypedList(this.f3476j);
        parcel.writeTypedList(this.f3477k);
    }

    public FragmentManagerState(Parcel parcel) {
        this.f3474h = null;
        this.f3475i = new ArrayList();
        this.f3476j = new ArrayList();
        this.f3470b = parcel.createStringArrayList();
        this.f3471e = parcel.createStringArrayList();
        this.f3472f = (BackStackRecordState[]) parcel.createTypedArray(BackStackRecordState.CREATOR);
        this.f3473g = parcel.readInt();
        this.f3474h = parcel.readString();
        this.f3475i = parcel.createStringArrayList();
        this.f3476j = parcel.createTypedArrayList(BackStackState.CREATOR);
        this.f3477k = parcel.createTypedArrayList(FragmentManager.LaunchedFragmentInfo.CREATOR);
    }
}
