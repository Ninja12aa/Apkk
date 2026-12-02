package j$.util;

import java.util.Collection;
import java.util.SortedSet;

/* loaded from: classes2.dex */
public final class t0 extends u1 {

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ SortedSet f12931f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(SortedSet sortedSet, Collection collection) {
        super(21, collection);
        this.f12931f = sortedSet;
    }

    @Override // j$.util.u1, j$.util.i1
    public final java.util.Comparator getComparator() {
        return this.f12931f.comparator();
    }
}
