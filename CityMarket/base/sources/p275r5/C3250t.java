package p275r5;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.List;
import p291s5.a;
import p291s5.c;

/* JADX INFO: renamed from: r5.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public class C3250t extends a {

    @NonNull
    public static final Parcelable.Creator<C3250t> CREATOR = new C3254x();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f35648a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f35649b;

    public C3250t(int i10, List list) {
        this.f35648a = i10;
        this.f35649b = list;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iP = c.p(20293, parcel);
        c.o(parcel, 1, 4);
        parcel.writeInt(this.f35648a);
        c.n(parcel, 2, this.f35649b);
        c.q(iP, parcel);
    }
}
