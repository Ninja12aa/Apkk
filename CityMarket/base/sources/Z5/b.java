package Z5;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.2.1 */
/* JADX INFO: loaded from: classes.dex */
public final class b extends p291s5.a {

    @NonNull
    public static final Parcelable.Creator<b> CREATOR = new m();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Deprecated
    public final String f10216a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Deprecated
    public final String f10217b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f10218c;

    public b() {
        this.f10218c = new ArrayList();
    }

    public b(String str, String str2, ArrayList arrayList) {
        this.f10216a = str;
        this.f10217b = str2;
        this.f10218c = arrayList;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        p291s5.c.j(parcel, 2, this.f10216a);
        p291s5.c.j(parcel, 3, this.f10217b);
        p291s5.c.n(parcel, 4, this.f10218c);
        p291s5.c.q(iP, parcel);
    }
}
