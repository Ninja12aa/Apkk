package Ke;

import kotlin.DeepRecursiveScope;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: compiled from: JsonTreeReader.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0002*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"LZc/c;", "", "LJe/h;", "it", "<anonymous>", "(Lkotlin/DeepRecursiveScope;V)Lkotlinx/serialization/json/JsonElement;"}, k = 3, mv = {2, 1, 0})
@p077ed.e(c = "kotlinx.serialization.json.internal.JsonTreeReader$readDeepRecursive$1", f = "JsonTreeReader.kt", l = {115}, m = "invokeSuspend")
public final class B extends p077ed.h implements p203md.n<DeepRecursiveScope<Unit, Je.h>, Unit, p045cd.b<? super Je.h>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4423a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ DeepRecursiveScope f4424b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ D f4425c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B(D d10, p045cd.b<? super B> bVar) {
        super(3, bVar);
        this.f4425c = d10;
    }

    @Override // p203md.n
    public final Object a(DeepRecursiveScope<Unit, Je.h> deepRecursiveScope, Unit unit, p045cd.b<? super Je.h> bVar) {
        B b10 = new B(this.f4425c, bVar);
        b10.f4424b = deepRecursiveScope;
        return b10.invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f4423a;
        if (i10 == 0) {
            kotlin.q.b(obj);
            DeepRecursiveScope deepRecursiveScope = this.f4424b;
            D d10 = this.f4425c;
            byte bR = d10.f4433a.r();
            if (bR == 1) {
                return d10.d(true);
            }
            if (bR == 0) {
                return d10.d(false);
            }
            if (bR != 6) {
                if (bR == 8) {
                    return d10.c();
                }
                AbstractC0882a.n(d10.f4433a, "Can't begin reading element, unexpected token", 0, null, 6);
                throw null;
            }
            this.f4423a = 1;
            obj = D.a(d10, deepRecursiveScope, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.q.b(obj);
        }
        return (Je.h) obj;
    }
}
