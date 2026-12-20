package p363we;

import io.flutter.Build;
import kotlin.q;
import p045cd.b;
import p077ed.c;
import p077ed.e;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.F;

/* JADX INFO: compiled from: Limit.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
public final class r<T> implements InterfaceC3326f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ F f37082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC3326f<T> f37083b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function2<T, b<? super Boolean>, Object> f37084c;

    /* JADX INFO: compiled from: Limit.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @e(c = "kotlinx.coroutines.flow.FlowKt__LimitKt$dropWhile$1$1", f = "Limit.kt", l = {Build.API_LEVELS.API_34, 35, 37}, m = "emit", v = 1)
    public static final class a extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f37085a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f37086b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ r<T> f37087c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f37088d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(r<? super T> rVar, b<? super a> bVar) {
            super(bVar);
            this.f37087c = rVar;
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            this.f37086b = obj;
            this.f37088d |= Integer.MIN_VALUE;
            return this.f37087c.emit(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public r(F f10, InterfaceC3326f<? super T> interfaceC3326f, Function2<? super T, ? super b<? super Boolean>, ? extends Object> function2) {
        this.f37082a = f10;
        this.f37083b = interfaceC3326f;
        this.f37084c = function2;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x006e  */
    /* JADX WARN: Code duplicated, block: B:32:0x007a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x007e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p363we.InterfaceC3326f
    public final Object emit(T t10, b<? super Unit> bVar) {
        a aVar;
        if (bVar instanceof a) {
            aVar = (a) bVar;
            int i10 = aVar.f37088d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f37088d = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(this, bVar);
            }
        } else {
            aVar = new a(this, bVar);
        }
        Object objInvoke = aVar.f37086b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = aVar.f37088d;
        InterfaceC3326f<T> interfaceC3326f = this.f37083b;
        F f10 = this.f37082a;
        if (i11 == 0) {
            q.b(objInvoke);
            if (f10.f31217a) {
                aVar.f37085a = null;
                aVar.f37088d = 1;
                if (interfaceC3326f.emit(t10, aVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                return Unit.f31176a;
            }
            aVar.f37085a = t10;
            aVar.f37088d = 2;
            objInvoke = this.f37084c.invoke(t10, aVar);
            if (objInvoke == coroutineSingletons) {
                return coroutineSingletons;
            }
            if (!((Boolean) objInvoke).booleanValue()) {
                return Unit.f31176a;
            }
            f10.f31217a = true;
            aVar.f37085a = null;
            aVar.f37088d = 3;
            if (interfaceC3326f.emit(t10, aVar) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i11 == 1) {
                q.b(objInvoke);
                return Unit.f31176a;
            }
            if (i11 == 2) {
                t10 = (T) aVar.f37085a;
                q.b(objInvoke);
                if (!((Boolean) objInvoke).booleanValue()) {
                    return Unit.f31176a;
                }
                f10.f31217a = true;
                aVar.f37085a = null;
                aVar.f37088d = 3;
                if (interfaceC3326f.emit(t10, aVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i11 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q.b(objInvoke);
            }
        }
        return Unit.f31176a;
    }
}
