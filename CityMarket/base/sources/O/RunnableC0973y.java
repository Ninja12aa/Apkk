package O;

import androidx.camera.core.C1432t;
import java.util.Iterator;
import java.util.concurrent.ScheduledFuture;
import p174kotlin.Unit;

/* JADX INFO: renamed from: O.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0973y implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5416a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ A f5417b;

    public /* synthetic */ RunnableC0973y(A a10, int i10) {
        this.f5416a = i10;
        this.f5417b = a10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object, java.util.List] */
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
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f5416a) {
            case 0:
                A a10 = this.f5417b;
                synchronized (a10.f5251d) {
                    try {
                        ScheduledFuture<?> scheduledFuture = a10.f5252e;
                        if (scheduledFuture != null) {
                            scheduledFuture.cancel(false);
                        }
                        androidx.camera.core.h0.a("CameraPresencePrvdr", "Starting new refresh-with-retries sequence.");
                        a10.d(3, a10.f5258k);
                        Unit unit = Unit.f31176a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            default:
                A a11 = this.f5417b;
                Iterator it = ((Iterable) a11.f5258k).iterator();
                while (it.hasNext()) {
                    a11.a(((C1432t) it.next()).a());
                }
                return;
        }
    }
}
