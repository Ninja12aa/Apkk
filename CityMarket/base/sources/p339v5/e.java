package p339v5;

import android.os.Parcelable;
import java.util.Comparator;
import p227o5.C3127d;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ e f36636a = new e();

    private /* synthetic */ e() {
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        C3127d c3127d = (C3127d) obj2;
        C3127d c3127d2 = (C3127d) obj;
        Parcelable.Creator<a> creator = a.CREATOR;
        return !c3127d2.f33895a.equals(c3127d.f33895a) ? c3127d2.f33895a.compareTo(c3127d.f33895a) : Long.compare(c3127d2.t(), c3127d.t());
    }
}
