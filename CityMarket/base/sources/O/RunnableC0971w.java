package O;

import androidx.camera.core.C1432t;
import java.util.List;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: O.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0971w implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5410a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f5411b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f5412c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f5413d;

    public /* synthetic */ RunnableC0971w(A a10, List list, int i10) {
        this.f5412c = a10;
        this.f5413d = list;
        this.f5411b = i10;
    }

    public /* synthetic */ RunnableC0971w(f.j.g gVar, int i10, p126i.a.C0339a c0339a) {
        this.f5412c = gVar;
        this.f5411b = i10;
        this.f5413d = c0339a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.List] */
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
        switch (this.f5410a) {
            case 0:
                A a10 = (A) this.f5412c;
                ?? r10 = this.f5413d;
                int i10 = this.f5411b;
                if (a10.f5259l.get() && Intrinsics.a(a10.f5258k, r10)) {
                    androidx.camera.core.h0.a("CameraPresencePrvdr", "Triggering refresh. Attempts left: " + i10);
                    c0<List<C1432t>> c0Var = a10.f5255h;
                    if (c0Var != null) {
                        c0Var.b();
                    }
                    a10.d(i10 - 1, r10);
                    break;
                }
                break;
            default:
                int i11 = f.j.g.f27138j;
                p126i.a.C0339a c0339a = (p126i.a.C0339a) this.f5413d;
                f.j.g gVar = (f.j.g) this.f5412c;
                String str = (String) gVar.f28575a.get(Integer.valueOf(this.f5411b));
                if (str != null) {
                    h.e.a aVar = (h.e.a) gVar.f28579e.get(str);
                    Object obj = aVar != null ? aVar.f28582a : null;
                    T t10 = c0339a.f28715a;
                    if (obj != null) {
                        p110h.b<O> bVar = aVar.f28582a;
                        Intrinsics.d(bVar, "null cannot be cast to non-null type androidx.activity.result.ActivityResultCallback<O of androidx.activity.result.ActivityResultRegistry.dispatchResult>");
                        if (gVar.f28578d.remove(str)) {
                            bVar.a(t10);
                        }
                    } else {
                        gVar.f28581g.remove(str);
                        gVar.f28580f.put(str, t10);
                    }
                    break;
                }
                break;
        }
    }
}
