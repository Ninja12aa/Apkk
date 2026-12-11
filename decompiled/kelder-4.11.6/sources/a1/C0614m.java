package a1;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: a1.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0614m extends K3.e {

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ int f5218T;

    public C0614m(t tVar, int i5) {
        this.f5218T = i5;
        new Rect();
        this.f2277S = tVar;
    }

    @Override // K3.e
    public final int v(View view) {
        switch (this.f5218T) {
            case 0:
                u uVar = (u) view.getLayoutParams();
                ((t) this.f2277S).getClass();
                return view.getRight() + ((u) view.getLayoutParams()).f5232a.right + ((ViewGroup.MarginLayoutParams) uVar).rightMargin;
            default:
                u uVar2 = (u) view.getLayoutParams();
                ((t) this.f2277S).getClass();
                return view.getBottom() + ((u) view.getLayoutParams()).f5232a.bottom + ((ViewGroup.MarginLayoutParams) uVar2).bottomMargin;
        }
    }

    @Override // K3.e
    public final int w(View view) {
        switch (this.f5218T) {
            case 0:
                u uVar = (u) view.getLayoutParams();
                ((t) this.f2277S).getClass();
                return (view.getLeft() - ((u) view.getLayoutParams()).f5232a.left) - ((ViewGroup.MarginLayoutParams) uVar).leftMargin;
            default:
                u uVar2 = (u) view.getLayoutParams();
                ((t) this.f2277S).getClass();
                return (view.getTop() - ((u) view.getLayoutParams()).f5232a.top) - ((ViewGroup.MarginLayoutParams) uVar2).topMargin;
        }
    }

    @Override // K3.e
    public final int x() {
        switch (this.f5218T) {
            case 0:
                t tVar = (t) this.f2277S;
                return tVar.f5230f - tVar.t();
            default:
                t tVar2 = (t) this.f2277S;
                return tVar2.f5231g - tVar2.r();
        }
    }

    @Override // K3.e
    public final int y() {
        switch (this.f5218T) {
            case 0:
                return ((t) this.f2277S).s();
            default:
                return ((t) this.f2277S).u();
        }
    }

    @Override // K3.e
    public final int z() {
        switch (this.f5218T) {
            case 0:
                t tVar = (t) this.f2277S;
                return (tVar.f5230f - tVar.s()) - tVar.t();
            default:
                t tVar2 = (t) this.f2277S;
                return (tVar2.f5231g - tVar2.u()) - tVar2.r();
        }
    }
}
