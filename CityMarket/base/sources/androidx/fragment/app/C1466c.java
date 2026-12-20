package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.List;

/* JADX INFO: renamed from: androidx.fragment.app.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BackStackState.java */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public class C1466c implements Parcelable {
    public static final Parcelable.Creator<C1466c> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<String> f15001a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<C1465b> f15002b;

    /* JADX INFO: renamed from: androidx.fragment.app.c$a */
    /* JADX INFO: compiled from: BackStackState.java */
    public class a implements Parcelable.Creator<C1466c> {
        @Override // android.os.Parcelable.Creator
        public final C1466c createFromParcel(Parcel parcel) {
            return new C1466c(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final C1466c[] newArray(int i10) {
            return new C1466c[i10];
        }
    }

    public C1466c(@NonNull Parcel parcel) {
        this.f15001a = parcel.createStringArrayList();
        this.f15002b = parcel.createTypedArrayList(C1465b.CREATOR);
    }

    public C1466c(List<String> list, List<C1465b> list2) {
        this.f15001a = list;
        this.f15002b = list2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        parcel.writeStringList(this.f15001a);
        parcel.writeTypedList(this.f15002b);
    }
}
