package ga;

import java.util.Iterator;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public abstract class j extends i {

    public static final class a implements d {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Iterator f28218a;

        public a(Iterator it) {
            this.f28218a = it;
        }

        @Override // ga.d
        public Iterator iterator() {
            return this.f28218a;
        }
    }

    public static d c(Iterator it) {
        d d10;
        aa.k.f(it, "<this>");
        d10 = d(new a(it));
        return d10;
    }

    public static d d(d dVar) {
        aa.k.f(dVar, "<this>");
        return dVar instanceof ga.a ? dVar : new ga.a(dVar);
    }
}
