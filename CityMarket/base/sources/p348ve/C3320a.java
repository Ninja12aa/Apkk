package p348ve;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import p174kotlin.Unit;
import p174kotlin.coroutines.CoroutineContext;
import p174kotlin.jvm.functions.Function1;
import p203md.n;
import p395ye.v;

/* JADX INFO: renamed from: ve.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C3320a implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Function1 f36716a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f36717b;

    public /* synthetic */ C3320a(Object obj, Function1 function1) {
        this.f36716a = function1;
        this.f36717b = obj;
    }

    @Override // p203md.n
    public final Object a(Object obj, Object obj2, Object obj3) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = c.f36721d;
        v.a(this.f36716a, this.f36717b, (CoroutineContext) obj3);
        return Unit.f31176a;
    }
}
