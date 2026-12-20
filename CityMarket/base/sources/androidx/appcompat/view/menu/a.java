package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* JADX INFO: compiled from: BaseMenuPresenter.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f11048a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f11049b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public f f11050c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LayoutInflater f11051d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public j.a f11052e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f11053f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f11054g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public k f11055h;

    public a(Context context, int i10, int i11) {
        this.f11048a = context;
        this.f11051d = LayoutInflater.from(context);
        this.f11053f = i10;
        this.f11054g = i11;
    }

    public abstract void a(h hVar, k.a aVar);

    @Override // androidx.appcompat.view.menu.j
    public void b(f fVar, boolean z10) {
        j.a aVar = this.f11052e;
        if (aVar != null) {
            aVar.b(fVar, z10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.appcompat.view.menu.j
    public void c(boolean z10) {
        ViewGroup viewGroup = (ViewGroup) this.f11055h;
        if (viewGroup == null) {
            return;
        }
        f fVar = this.f11050c;
        int i10 = 0;
        if (fVar != null) {
            fVar.i();
            ArrayList<h> arrayListL = this.f11050c.l();
            int size = arrayListL.size();
            int i11 = 0;
            for (int i12 = 0; i12 < size; i12++) {
                h hVar = arrayListL.get(i12);
                if (l(hVar)) {
                    View childAt = viewGroup.getChildAt(i11);
                    h itemData = childAt instanceof k.a ? ((k.a) childAt).getItemData() : null;
                    View viewK = k(hVar, childAt, viewGroup);
                    if (hVar != itemData) {
                        viewK.setPressed(false);
                        viewK.jumpDrawablesToCurrentState();
                    }
                    if (viewK != childAt) {
                        ViewGroup viewGroup2 = (ViewGroup) viewK.getParent();
                        if (viewGroup2 != null) {
                            viewGroup2.removeView(viewK);
                        }
                        ((ViewGroup) this.f11055h).addView(viewK, i11);
                    }
                    i11++;
                }
            }
            i10 = i11;
        }
        while (i10 < viewGroup.getChildCount()) {
            if (!h(viewGroup, i10)) {
                i10++;
            }
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean d() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public final boolean f(h hVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public void g(Context context, f fVar) {
        this.f11049b = context;
        LayoutInflater.from(context);
        this.f11050c = fVar;
    }

    public boolean h(ViewGroup viewGroup, int i10) {
        viewGroup.removeViewAt(i10);
        return true;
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
    @Override // androidx.appcompat.view.menu.j
    public boolean i(m mVar) {
        j.a aVar = this.f11052e;
        f fVar = mVar;
        if (aVar == null) {
            return false;
        }
        if (mVar == null) {
            fVar = this.f11050c;
        }
        return aVar.c(fVar);
    }

    @Override // androidx.appcompat.view.menu.j
    public final boolean j(h hVar) {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View k(h hVar, View view, ViewGroup viewGroup) {
        k.a aVar = view instanceof k.a ? (k.a) view : (k.a) this.f11051d.inflate(this.f11054g, viewGroup, false);
        a(hVar, aVar);
        return (View) aVar;
    }

    public boolean l(h hVar) {
        return true;
    }
}
