package Wd;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import p174kotlin.collections.q;
import p394yd.f0;

/* JADX INFO: loaded from: classes3.dex */
public class a implements ne.b.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f9178a = new a();

    @Override // ne.b.c
    public final Iterable a(Object obj) {
        int i10 = e.f9182a;
        Collection<? extends p174kotlin.reflect.jvm.internal.impl.descriptors.a> collectionQ = ((f0) obj).q();
        ArrayList arrayList = new ArrayList(q.m(collectionQ, 10));
        Iterator<T> it = collectionQ.iterator();
        while (it.hasNext()) {
            arrayList.add(((f0) it.next()).G0());
        }
        return arrayList;
    }
}
