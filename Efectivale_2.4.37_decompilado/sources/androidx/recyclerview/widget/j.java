package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class j extends RecyclerView.ItemAnimator {

    /* renamed from: g, reason: collision with root package name */
    boolean f4311g = true;

    public final void A(RecyclerView.u uVar) {
        I(uVar);
        h(uVar);
    }

    public final void B(RecyclerView.u uVar) {
        J(uVar);
    }

    public final void C(RecyclerView.u uVar, boolean z6) {
        K(uVar, z6);
        h(uVar);
    }

    public final void D(RecyclerView.u uVar, boolean z6) {
        L(uVar, z6);
    }

    public final void E(RecyclerView.u uVar) {
        M(uVar);
        h(uVar);
    }

    public final void F(RecyclerView.u uVar) {
        N(uVar);
    }

    public final void G(RecyclerView.u uVar) {
        O(uVar);
        h(uVar);
    }

    public final void H(RecyclerView.u uVar) {
        P(uVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public boolean a(RecyclerView.u uVar, RecyclerView.ItemAnimator.a aVar, RecyclerView.ItemAnimator.a aVar2) {
        int i6;
        int i7;
        if (aVar != null && ((i6 = aVar.f4041a) != (i7 = aVar2.f4041a) || aVar.f4042b != aVar2.f4042b)) {
            return y(uVar, i6, aVar.f4042b, i7, aVar2.f4042b);
        }
        return w(uVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public boolean b(RecyclerView.u uVar, RecyclerView.u uVar2, RecyclerView.ItemAnimator.a aVar, RecyclerView.ItemAnimator.a aVar2) {
        int i6;
        int i7;
        int i8 = aVar.f4041a;
        int i9 = aVar.f4042b;
        if (uVar2.shouldIgnore()) {
            int i10 = aVar.f4041a;
            i7 = aVar.f4042b;
            i6 = i10;
        } else {
            i6 = aVar2.f4041a;
            i7 = aVar2.f4042b;
        }
        return x(uVar, uVar2, i8, i9, i6, i7);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public boolean c(RecyclerView.u uVar, RecyclerView.ItemAnimator.a aVar, RecyclerView.ItemAnimator.a aVar2) {
        int i6;
        int i7;
        int i8 = aVar.f4041a;
        int i9 = aVar.f4042b;
        View view = uVar.itemView;
        if (aVar2 == null) {
            i6 = view.getLeft();
        } else {
            i6 = aVar2.f4041a;
        }
        int i10 = i6;
        if (aVar2 == null) {
            i7 = view.getTop();
        } else {
            i7 = aVar2.f4042b;
        }
        int i11 = i7;
        if (!uVar.isRemoved() && (i8 != i10 || i9 != i11)) {
            view.layout(i10, i11, view.getWidth() + i10, view.getHeight() + i11);
            return y(uVar, i8, i9, i10, i11);
        }
        return z(uVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public boolean d(RecyclerView.u uVar, RecyclerView.ItemAnimator.a aVar, RecyclerView.ItemAnimator.a aVar2) {
        int i6 = aVar.f4041a;
        int i7 = aVar2.f4041a;
        if (i6 == i7 && aVar.f4042b == aVar2.f4042b) {
            E(uVar);
            return false;
        }
        return y(uVar, i6, aVar.f4042b, i7, aVar2.f4042b);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public boolean f(RecyclerView.u uVar) {
        if (this.f4311g && !uVar.isInvalid()) {
            return false;
        }
        return true;
    }

    public abstract boolean w(RecyclerView.u uVar);

    public abstract boolean x(RecyclerView.u uVar, RecyclerView.u uVar2, int i6, int i7, int i8, int i9);

    public abstract boolean y(RecyclerView.u uVar, int i6, int i7, int i8, int i9);

    public abstract boolean z(RecyclerView.u uVar);

    public void I(RecyclerView.u uVar) {
    }

    public void J(RecyclerView.u uVar) {
    }

    public void M(RecyclerView.u uVar) {
    }

    public void N(RecyclerView.u uVar) {
    }

    public void O(RecyclerView.u uVar) {
    }

    public void P(RecyclerView.u uVar) {
    }

    public void K(RecyclerView.u uVar, boolean z6) {
    }

    public void L(RecyclerView.u uVar, boolean z6) {
    }
}
