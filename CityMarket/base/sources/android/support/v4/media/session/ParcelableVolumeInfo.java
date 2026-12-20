package android.support.v4.media.session;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public class ParcelableVolumeInfo implements Parcelable {
    public static final Parcelable.Creator<ParcelableVolumeInfo> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10894a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f10895b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10896c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f10897d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f10898e;

    public static class a implements Parcelable.Creator<ParcelableVolumeInfo> {
        @Override // android.os.Parcelable.Creator
        public final ParcelableVolumeInfo createFromParcel(Parcel parcel) {
            return new ParcelableVolumeInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final ParcelableVolumeInfo[] newArray(int i10) {
            return new ParcelableVolumeInfo[i10];
        }
    }

    public ParcelableVolumeInfo(int i10, int i11, int i12, int i13, int i14) {
        this.f10894a = i10;
        this.f10895b = i11;
        this.f10896c = i12;
        this.f10897d = i13;
        this.f10898e = i14;
    }

    public ParcelableVolumeInfo(Parcel parcel) {
        this.f10894a = parcel.readInt();
        this.f10896c = parcel.readInt();
        this.f10897d = parcel.readInt();
        this.f10898e = parcel.readInt();
        this.f10895b = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f10894a);
        parcel.writeInt(this.f10896c);
        parcel.writeInt(this.f10897d);
        parcel.writeInt(this.f10898e);
        parcel.writeInt(this.f10895b);
    }
}
