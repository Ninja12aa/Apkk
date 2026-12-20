package androidx.work.impl.utils.futures;

import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: compiled from: SettableFuture.java */
/* JADX INFO: loaded from: classes.dex */
public final class b<V> extends a<V> {
    private b() {
    }

    public static <V> b<V> j() {
        return new b<>();
    }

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
    public final boolean k(V v10) {
        if (v10 == null) {
            v10 = (V) a.f16130g;
        }
        if (!a.f16129f.b(this, null, v10)) {
            return false;
        }
        a.b(this);
        return true;
    }

    public final boolean l(Throwable th) {
        th.getClass();
        if (!a.f16129f.b(this, null, new a.d(th))) {
            return false;
        }
        a.b(this);
        return true;
    }

    public final boolean m(ListenableFuture<? extends V> listenableFuture) {
        a.d dVar;
        listenableFuture.getClass();
        Object obj = this.f16131a;
        if (obj == null) {
            if (listenableFuture.isDone()) {
                if (!a.f16129f.b(this, null, a.f(listenableFuture))) {
                    return false;
                }
                a.b(this);
            } else {
                a.g gVar = new a.g(this, listenableFuture);
                if (a.f16129f.b(this, null, gVar)) {
                    try {
                        listenableFuture.c(gVar, DirectExecutor.INSTANCE);
                    } catch (Throwable th) {
                        try {
                            dVar = new a.d(th);
                        } catch (Throwable unused) {
                            dVar = a.d.f16138b;
                        }
                        a.f16129f.b(this, gVar, dVar);
                    }
                } else {
                    obj = this.f16131a;
                }
            }
            return true;
        }
        if (!(obj instanceof a.c)) {
            return false;
        }
        listenableFuture.cancel(((a.c) obj).f16136a);
        return false;
    }
}
