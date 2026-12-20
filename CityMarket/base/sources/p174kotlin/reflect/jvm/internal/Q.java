package p174kotlin.reflect.jvm.internal;

import Td.i;
import Zd.o;
import java.util.ArrayList;
import java.util.Collection;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.reflect.j;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3369g;

/* JADX INFO: loaded from: classes3.dex */
public class Q implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final W.a f31348a;

    public Q(W.a aVar) {
        this.f31348a = aVar;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        j<Object>[] jVarArr = W.a.f31375m;
        Collection collectionA = o.a.a(this.f31348a.a().y0(), null, 3);
        ArrayList<InterfaceC3369g> arrayList = new ArrayList();
        for (Object obj : collectionA) {
            if (!i.m((InterfaceC3369g) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (InterfaceC3369g interfaceC3369g : arrayList) {
            InterfaceC3364b interfaceC3364b = interfaceC3369g instanceof InterfaceC3364b ? (InterfaceC3364b) interfaceC3369g : null;
            Class<?> clsK = interfaceC3364b != null ? f1.k(interfaceC3364b) : null;
            W w10 = clsK != null ? new W(clsK) : null;
            if (w10 != null) {
                arrayList2.add(w10);
            }
        }
        return arrayList2;
    }
}
