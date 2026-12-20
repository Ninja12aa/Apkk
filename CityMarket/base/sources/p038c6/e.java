package p038c6;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: compiled from: ViewOffsetBehavior.java */
/* JADX INFO: loaded from: classes.dex */
public class e<V extends View> extends CoordinatorLayout.c<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f f16514a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f16515b;

    public e() {
        this.f16515b = 0;
    }

    public e(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f16515b = 0;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean l(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v10, int i10) {
        y(coordinatorLayout, v10, i10);
        if (this.f16514a == null) {
            this.f16514a = new f(v10);
        }
        f fVar = this.f16514a;
        View view = fVar.f16516a;
        fVar.f16517b = view.getTop();
        fVar.f16518c = view.getLeft();
        this.f16514a.a();
        int i11 = this.f16515b;
        if (i11 == 0) {
            return true;
        }
        f fVar2 = this.f16514a;
        if (fVar2.f16519d != i11) {
            fVar2.f16519d = i11;
            fVar2.a();
        }
        this.f16515b = 0;
        return true;
    }

    public final int w() {
        f fVar = this.f16514a;
        if (fVar != null) {
            return fVar.f16519d;
        }
        return 0;
    }

    public int x() {
        return w();
    }

    public void y(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v10, int i10) {
        coordinatorLayout.r(i10, v10);
    }
}
