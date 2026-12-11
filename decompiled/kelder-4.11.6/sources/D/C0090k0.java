package D;

import B.InterfaceC0031t;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: D.k0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0090k0 implements InterfaceC0031t {

    /* renamed from: b, reason: collision with root package name */
    public final int f1129b;

    public C0090k0(int i5) {
        this.f1129b = i5;
    }

    @Override // B.InterfaceC0031t
    public final List a(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            D d4 = (D) it.next();
            v0.e.b(d4 instanceof D, "The camera info doesn't contain internal implementation.");
            if (d4.c() == this.f1129b) {
                arrayList.add(d4);
            }
        }
        return arrayList;
    }
}
