package q2;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.genexus.android.core.controls.y;

/* loaded from: classes.dex */
public final class a extends RecyclerView.n {

    /* renamed from: a, reason: collision with root package name */
    private final y f32863a;

    public a(y yVar) {
        aa.k.f(yVar, "separator");
        this.f32863a = yVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.a0 a0Var) {
        aa.k.f(rect, "outRect");
        aa.k.f(view, "view");
        aa.k.f(recyclerView, "parent");
        aa.k.f(a0Var, "state");
        rect.bottom = this.f32863a.b();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.a0 a0Var) {
        aa.k.f(canvas, "c");
        aa.k.f(recyclerView, "parent");
        aa.k.f(a0Var, "state");
        Drawable a10 = this.f32863a.a();
        if (a10 == null) {
            return;
        }
        int paddingLeft = recyclerView.getPaddingLeft();
        int width = recyclerView.getWidth() - recyclerView.getPaddingRight();
        int childCount = recyclerView.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = recyclerView.getChildAt(i10);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            aa.k.d(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
            int bottom = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) ((RecyclerView.p) layoutParams)).bottomMargin;
            a10.setBounds(paddingLeft, bottom, width, this.f32863a.b() + bottom);
            a10.draw(canvas);
        }
    }
}
