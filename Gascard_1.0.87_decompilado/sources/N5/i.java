package N5;

import java.util.Iterator;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class i implements Iterable, H5.a {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ O5.c f2270H;

    public i(O5.c cVar) {
        this.f2270H = cVar;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new O5.b(this.f2270H);
    }
}
