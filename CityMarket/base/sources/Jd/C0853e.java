package Jd;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import p174kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: Jd.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C0853e implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0854f f3977a;

    public C0853e(C0854f c0854f) {
        this.f3977a = c0854f;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        C0854f c0854f = this.f3977a;
        F f10 = c0854f.f3980c;
        f10.getClass();
        Collection collectionValues = ((Map) p174kotlin.reflect.jvm.internal.impl.storage.m.a(f10.f3903j, F.f3899n[0])).values();
        ArrayList arrayList = new ArrayList();
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            p078ee.E eA = c0854f.f3979b.f3236a.f3205d.a(c0854f.f3980c, (p174kotlin.reflect.jvm.internal.impl.load.kotlin.x) it.next());
            if (eA != null) {
                arrayList.add(eA);
            }
        }
        return (Zd.l[]) p204me.a.b(arrayList).toArray(new Zd.l[0]);
    }
}
