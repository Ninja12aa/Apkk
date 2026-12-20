package J5;

import com.google.android.gms.internal.mlkit_common.z8;
import java.util.AbstractMap;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class G5 extends C5 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ H5 f3457c;

    public G5(H5 h10) {
        this.f3457c = h10;
    }

    @Override // java.util.List
    public final /* synthetic */ Object get(int i10) {
        H5 h10 = this.f3457c;
        z8.j(i10, h10.f3463e);
        int i11 = i10 + i10;
        Object[] objArr = h10.f3462d;
        Object obj = objArr[i11];
        obj.getClass();
        Object obj2 = objArr[i11 + 1];
        obj2.getClass();
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f3457c.f3463e;
    }
}
