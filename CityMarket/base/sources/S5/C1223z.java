package S5;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;

/* JADX INFO: renamed from: S5.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1223z extends p291s5.a implements Iterable<String> {
    public static final Parcelable.Creator<C1223z> CREATOR = new A();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bundle f7839a;

    public C1223z(Bundle bundle) {
        this.f7839a = bundle;
    }

    @Override // java.lang.Iterable
    public final Iterator<String> iterator() {
        return new C1216y(this);
    }

    public final Object t(String str) {
        return this.f7839a.get(str);
    }

    public final String toString() {
        return this.f7839a.toString();
    }

    public final Double v() {
        return Double.valueOf(this.f7839a.getDouble("value"));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        p291s5.c.a(parcel, 2, y());
        p291s5.c.q(iP, parcel);
    }

    public final String x() {
        return this.f7839a.getString("currency");
    }

    public final Bundle y() {
        return new Bundle(this.f7839a);
    }
}
