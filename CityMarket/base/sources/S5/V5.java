package S5;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.zzhc;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class V5 extends p291s5.a {
    public static final Parcelable.Creator<V5> CREATOR = new W5();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f7131a;

    public V5(List list) {
        this.f7131a = list;
    }

    public static V5 t(zzhc... zzhcVarArr) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(Integer.valueOf(zzhcVarArr[0].zza()));
        return new V5(arrayList);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        p291s5.c.g(parcel, 1, this.f7131a);
        p291s5.c.q(iP, parcel);
    }
}
