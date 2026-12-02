package c4;

import B0.AbstractC0050m;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class e extends AbstractC0050m {

    /* renamed from: b, reason: collision with root package name */
    public d f6443b;

    public final void o() {
        d dVar = this.f6443b;
        C0782b c0782b = dVar.f6439b;
        synchronized (c0782b.f6435d) {
            c0782b.f6434c.clear();
            i4.b bVar = c0782b.f6435d;
            bVar.f7744d = null;
            LinkedHashSet linkedHashSet = bVar.f7743c;
            if (linkedHashSet != null) {
                linkedHashSet.clear();
            }
        }
        dVar.f6440c.c(-1);
    }
}
