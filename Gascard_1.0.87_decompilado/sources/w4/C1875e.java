package w4;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import l3.q;
import w3.r;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: w4.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1875e implements b3.e, w3.c {

    /* renamed from: H, reason: collision with root package name */
    public static final /* synthetic */ C1875e f13994H = new Object();

    /* renamed from: L, reason: collision with root package name */
    public static final /* synthetic */ C1875e f13995L = new Object();

    @Override // b3.e
    public void P(Exception exc) {
        AbstractC1873c.f13989X.a("MobileVisionBase", "Error preloading model resource", exc);
    }

    @Override // w3.c
    public Object j(q qVar) {
        Set e5 = qVar.e(r.a(AbstractC1874d.class));
        Object obj = new Object();
        new HashMap();
        new HashMap();
        Iterator it = e5.iterator();
        if (!it.hasNext()) {
            return obj;
        }
        it.next().getClass();
        throw new ClassCastException();
    }
}
