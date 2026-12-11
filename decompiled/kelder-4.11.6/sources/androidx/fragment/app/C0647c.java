package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* renamed from: androidx.fragment.app.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0647c implements Parcelable {
    public static final Parcelable.Creator<C0647c> CREATOR = new U2.x(20);

    /* renamed from: S, reason: collision with root package name */
    public final ArrayList f5929S;

    /* renamed from: T, reason: collision with root package name */
    public final ArrayList f5930T;

    public C0647c(Parcel parcel) {
        this.f5929S = parcel.createStringArrayList();
        this.f5930T = parcel.createTypedArrayList(C0645b.CREATOR);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        parcel.writeStringList(this.f5929S);
        parcel.writeTypedList(this.f5930T);
    }
}
