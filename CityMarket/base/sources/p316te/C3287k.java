package p316te;

import Be.f;
import Ce.c;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import p174kotlin.Unit;
import p203md.n;
import p395ye.C;
import p395ye.v;

/* JADX INFO: renamed from: te.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C3287k implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36321a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f36322b;

    public /* synthetic */ C3287k(Object obj, int i10) {
        this.f36321a = i10;
        this.f36322b = obj;
    }

    @Override // p203md.n
    public final Object a(Object obj, Object obj2, final Object obj3) {
        Object obj4 = this.f36322b;
        switch (this.f36321a) {
            case 0:
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = C3289l.f36324f;
                ((c) obj4).invoke((Throwable) obj);
                return Unit.f31176a;
            default:
                final f fVar = (f) obj;
                AtomicLongFieldUpdater atomicLongFieldUpdater = p348ve.c.f36721d;
                final p348ve.c cVar = (p348ve.c) obj4;
                return new n() { // from class: ve.b
                    @Override // p203md.n
                    public final Object a(Object obj5, Object obj6, Object obj7) {
                        AtomicLongFieldUpdater atomicLongFieldUpdater2 = c.f36721d;
                        C c10 = g.f36752l;
                        Object obj8 = obj3;
                        if (obj8 != c10) {
                            v.a(cVar.f36731b, obj8, fVar.getF861a());
                        }
                        return Unit.f31176a;
                    }
                };
        }
    }
}
