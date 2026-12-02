package j$.util.concurrent;

import java.util.Enumeration;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes2.dex */
public final class h extends a implements Iterator, Enumeration {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f12400k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h(l[] lVarArr, int i6, int i7, ConcurrentHashMap concurrentHashMap, int i8) {
        super(lVarArr, i6, i7, concurrentHashMap);
        this.f12400k = i8;
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f12400k) {
            case 0:
                l lVar = this.f12415b;
                if (lVar == null) {
                    throw new NoSuchElementException();
                }
                Object obj = lVar.f12407b;
                this.f12395j = lVar;
                a();
                return obj;
            default:
                l lVar2 = this.f12415b;
                if (lVar2 == null) {
                    throw new NoSuchElementException();
                }
                Object obj2 = lVar2.f12408c;
                this.f12395j = lVar2;
                a();
                return obj2;
        }
    }

    @Override // java.util.Enumeration
    public final Object nextElement() {
        switch (this.f12400k) {
            case 0:
                return next();
            default:
                return next();
        }
    }
}
