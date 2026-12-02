package A2;

import java.util.Comparator;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class b implements Comparator {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ b f33a = new Object();

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        s2.d dVar = (s2.d) obj;
        s2.d dVar2 = (s2.d) obj2;
        if (!dVar.f12772H.equals(dVar2.f12772H)) {
            return dVar.f12772H.compareTo(dVar2.f12772H);
        }
        return (dVar.b() > dVar2.b() ? 1 : (dVar.b() == dVar2.b() ? 0 : -1));
    }
}
