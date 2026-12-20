package q9;

import aa.k;
import java.util.Comparator;

/* loaded from: classes3.dex */
final class f implements Comparator {

    /* renamed from: a, reason: collision with root package name */
    public static final f f33009a = new f();

    private f() {
    }

    @Override // java.util.Comparator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(Comparable comparable, Comparable comparable2) {
        k.f(comparable, "a");
        k.f(comparable2, "b");
        return comparable2.compareTo(comparable);
    }

    @Override // java.util.Comparator
    public final Comparator reversed() {
        return e.f33008a;
    }
}
