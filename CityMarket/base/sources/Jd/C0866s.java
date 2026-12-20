package Jd;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import p174kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: Jd.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C0866s implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final B f4025a;

    public C0866s(B b10) {
        this.f4025a = b10;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        Collection<Md.n> collectionX = this.f4025a.f3889o.x();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionX) {
            if (((Md.n) obj).A()) {
                arrayList.add(obj);
            }
        }
        int iC = p174kotlin.collections.H.c(p174kotlin.collections.q.m(arrayList, 10));
        if (iC < 16) {
            iC = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iC);
        for (Object obj2 : arrayList) {
            linkedHashMap.put(((Md.n) obj2).getName(), obj2);
        }
        return linkedHashMap;
    }
}
