package androidx.work.impl.constraints.controllers;

import androidx.work.impl.constraints.ConstraintListener;
import androidx.work.impl.model.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class ConstraintController implements ConstraintListener {

    /* renamed from: a, reason: collision with root package name */
    private final List f5072a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    private Object f5073b;

    /* renamed from: c, reason: collision with root package name */
    private androidx.work.impl.constraints.trackers.d f5074c;

    /* renamed from: d, reason: collision with root package name */
    private OnConstraintUpdatedCallback f5075d;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface OnConstraintUpdatedCallback {
        void a(List list);

        void b(List list);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ConstraintController(androidx.work.impl.constraints.trackers.d dVar) {
        this.f5074c = dVar;
    }

    private void h(OnConstraintUpdatedCallback onConstraintUpdatedCallback, Object obj) {
        if (!this.f5072a.isEmpty() && onConstraintUpdatedCallback != null) {
            if (obj != null && !c(obj)) {
                onConstraintUpdatedCallback.a(this.f5072a);
            } else {
                onConstraintUpdatedCallback.b(this.f5072a);
            }
        }
    }

    @Override // androidx.work.impl.constraints.ConstraintListener
    public void a(Object obj) {
        this.f5073b = obj;
        h(this.f5075d, obj);
    }

    abstract boolean b(k kVar);

    abstract boolean c(Object obj);

    public boolean d(String str) {
        Object obj = this.f5073b;
        if (obj != null && c(obj) && this.f5072a.contains(str)) {
            return true;
        }
        return false;
    }

    public void e(Iterable iterable) {
        this.f5072a.clear();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            k kVar = (k) it.next();
            if (b(kVar)) {
                this.f5072a.add(kVar.f5170a);
            }
        }
        if (this.f5072a.isEmpty()) {
            this.f5074c.c(this);
        } else {
            this.f5074c.a(this);
        }
        h(this.f5075d, this.f5073b);
    }

    public void f() {
        if (!this.f5072a.isEmpty()) {
            this.f5072a.clear();
            this.f5074c.c(this);
        }
    }

    public void g(OnConstraintUpdatedCallback onConstraintUpdatedCallback) {
        if (this.f5075d != onConstraintUpdatedCallback) {
            this.f5075d = onConstraintUpdatedCallback;
            h(onConstraintUpdatedCallback, this.f5073b);
        }
    }
}
