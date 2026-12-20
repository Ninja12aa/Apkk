package S5;

import java.util.Collection;
import java.util.Comparator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class y6 implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Collection f7838a;

    public y6(Collection collection) {
        this.f7838a = collection;
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        String str = (String) obj;
        String str2 = (String) obj2;
        Collection collection = this.f7838a;
        if (collection.contains(str)) {
            if (collection.contains(str2)) {
                return str.compareTo(str2);
            }
            return -1;
        }
        if (collection.contains(str2)) {
            return 1;
        }
        return str.compareTo(str2);
    }
}
