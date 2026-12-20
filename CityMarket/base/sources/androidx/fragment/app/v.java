package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: compiled from: FragmentManagerState.java */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class v implements Parcelable {
    public static final Parcelable.Creator<v> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList<String> f15191a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList<String> f15192b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C1465b[] f15193c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f15194d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f15195e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList<String> f15196f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList<C1466c> f15197g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ArrayList<t.l> f15198h;

    /* JADX INFO: compiled from: FragmentManagerState.java */
    public class a implements Parcelable.Creator<v> {
        @Override // android.os.Parcelable.Creator
        public final v createFromParcel(Parcel parcel) {
            return new v(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final v[] newArray(int i10) {
            return new v[i10];
        }
    }

    public v() {
        this.f15195e = null;
        this.f15196f = new ArrayList<>();
        this.f15197g = new ArrayList<>();
    }

    public v(Parcel parcel) {
        this.f15195e = null;
        this.f15196f = new ArrayList<>();
        this.f15197g = new ArrayList<>();
        this.f15191a = parcel.createStringArrayList();
        this.f15192b = parcel.createStringArrayList();
        this.f15193c = (C1465b[]) parcel.createTypedArray(C1465b.CREATOR);
        this.f15194d = parcel.readInt();
        this.f15195e = parcel.readString();
        this.f15196f = parcel.createStringArrayList();
        this.f15197g = parcel.createTypedArrayList(C1466c.CREATOR);
        this.f15198h = parcel.createTypedArrayList(t.l.CREATOR);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeStringList(this.f15191a);
        parcel.writeStringList(this.f15192b);
        parcel.writeTypedArray(this.f15193c, i10);
        parcel.writeInt(this.f15194d);
        parcel.writeString(this.f15195e);
        parcel.writeStringList(this.f15196f);
        parcel.writeTypedList(this.f15197g);
        parcel.writeTypedList(this.f15198h);
    }
}
