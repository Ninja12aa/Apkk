package N5;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: N5.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes.dex */
public class C0924e extends p291s5.a {

    @NonNull
    public static final Parcelable.Creator<C0924e> CREATOR = new y();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f5021a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5022b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f5023c;

    /* JADX INFO: renamed from: N5.e$a */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList f5024a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f5025b = 5;
    }

    public C0924e(List list, int i10, String str) {
        this.f5021a = list;
        this.f5022b = i10;
        this.f5023c = str;
    }

    @NonNull
    public final String toString() {
        String strValueOf = String.valueOf(this.f5021a);
        int length = strValueOf.length();
        int i10 = this.f5022b;
        StringBuilder sb2 = new StringBuilder(length + 45 + String.valueOf(i10).length() + 1);
        sb2.append("GeofencingRequest[geofences=");
        sb2.append(strValueOf);
        sb2.append(", initialTrigger=");
        sb2.append(i10);
        sb2.append("]");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        p291s5.c.n(parcel, 1, this.f5021a);
        p291s5.c.o(parcel, 2, 4);
        parcel.writeInt(this.f5022b);
        p291s5.c.j(parcel, 4, this.f5023c);
        p291s5.c.q(iP, parcel);
    }
}
