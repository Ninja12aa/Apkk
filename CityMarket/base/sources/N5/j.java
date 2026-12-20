package N5;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class j extends p291s5.a {

    @NonNull
    public static final Parcelable.Creator<j> CREATOR = new r();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f5036a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f5037b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f5038c;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList f5039a = new ArrayList();
    }

    public j(List list, boolean z10, boolean z11) {
        this.f5036a = list;
        this.f5037b = z10;
        this.f5038c = z11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        p291s5.c.n(parcel, 1, Collections.unmodifiableList(this.f5036a));
        p291s5.c.o(parcel, 2, 4);
        parcel.writeInt(this.f5037b ? 1 : 0);
        p291s5.c.o(parcel, 3, 4);
        parcel.writeInt(this.f5038c ? 1 : 0);
        p291s5.c.q(iP, parcel);
    }
}
