package com.google.android.material.transformation;

import E0.L;
import E0.V;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class ExpandableBehavior extends CoordinatorLayout.c<View> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f20472a;

    public class a implements ViewTreeObserver.OnPreDrawListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f20473a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f20474b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p276r6.a f20475c;

        public a(View view, int i10, p276r6.a aVar) {
            this.f20473a = view;
            this.f20474b = i10;
            this.f20475c = aVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
            View view = this.f20473a;
            view.getViewTreeObserver().removeOnPreDrawListener(this);
            ExpandableBehavior expandableBehavior = ExpandableBehavior.this;
            if (expandableBehavior.f20472a == this.f20474b) {
                p276r6.a aVar = this.f20475c;
                expandableBehavior.w((View) aVar, view, aVar.a(), false);
            }
            return false;
        }
    }

    public ExpandableBehavior() {
        this.f20472a = 0;
    }

    public ExpandableBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f20472a = 0;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public abstract boolean f(View view, View view2);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean h(CoordinatorLayout coordinatorLayout, View view, View view2) {
        p276r6.a aVar = (p276r6.a) view2;
        if (aVar.a()) {
            int i10 = this.f20472a;
            if (i10 != 0 && i10 != 2) {
                return false;
            }
        } else if (this.f20472a != 1) {
            return false;
        }
        this.f20472a = aVar.a() ? 1 : 2;
        w((View) aVar, view, aVar.a(), true);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean l(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, int i10) {
        p276r6.a aVar;
        int i11;
        WeakHashMap<View, V> weakHashMap = L.f1469a;
        if (!view.isLaidOut()) {
            ArrayList arrayListE = coordinatorLayout.e(view);
            int size = arrayListE.size();
            int i12 = 0;
            while (true) {
                if (i12 >= size) {
                    aVar = null;
                    break;
                }
                View view2 = (View) arrayListE.get(i12);
                if (f(view, view2)) {
                    aVar = (p276r6.a) view2;
                    break;
                }
                i12++;
            }
            if (aVar != null && (!aVar.a() ? this.f20472a == 1 : !((i11 = this.f20472a) != 0 && i11 != 2))) {
                int i13 = aVar.a() ? 1 : 2;
                this.f20472a = i13;
                view.getViewTreeObserver().addOnPreDrawListener(new a(view, i13, aVar));
            }
        }
        return false;
    }

    public abstract void w(View view, View view2, boolean z10, boolean z11);
}
