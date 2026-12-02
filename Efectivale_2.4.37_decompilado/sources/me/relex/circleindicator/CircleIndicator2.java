package me.relex.circleindicator;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.k;
import me.relex.circleindicator.BaseCircleIndicator;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class CircleIndicator2 extends BaseCircleIndicator {

    /* renamed from: q, reason: collision with root package name */
    private RecyclerView f13714q;

    /* renamed from: r, reason: collision with root package name */
    private k f13715r;

    /* renamed from: s, reason: collision with root package name */
    private final RecyclerView.n f13716s;

    /* renamed from: t, reason: collision with root package name */
    private final RecyclerView.i f13717t;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a extends RecyclerView.n {
        a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.n
        public void b(RecyclerView recyclerView, int i6, int i7) {
            super.b(recyclerView, i6, i7);
            int m6 = CircleIndicator2.this.m(recyclerView.getLayoutManager());
            if (m6 == -1) {
                return;
            }
            CircleIndicator2.this.b(m6);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class b extends RecyclerView.i {
        b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void a() {
            int i6;
            super.a();
            if (CircleIndicator2.this.f13714q != null) {
                RecyclerView.g adapter = CircleIndicator2.this.f13714q.getAdapter();
                if (adapter != null) {
                    i6 = adapter.getItemCount();
                } else {
                    i6 = 0;
                }
                if (i6 == CircleIndicator2.this.getChildCount()) {
                    return;
                }
                CircleIndicator2 circleIndicator2 = CircleIndicator2.this;
                if (circleIndicator2.f13712o < i6) {
                    circleIndicator2.f13712o = circleIndicator2.m(circleIndicator2.f13714q.getLayoutManager());
                } else {
                    circleIndicator2.f13712o = -1;
                }
                CircleIndicator2.this.l();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void b(int i6, int i7) {
            super.b(i6, i7);
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void c(int i6, int i7, Object obj) {
            super.c(i6, i7, obj);
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void d(int i6, int i7) {
            super.d(i6, i7);
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void e(int i6, int i7, int i8) {
            super.e(i6, i7, i8);
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void f(int i6, int i7) {
            super.f(i6, i7);
            a();
        }
    }

    public CircleIndicator2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f13716s = new a();
        this.f13717t = new b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l() {
        int itemCount;
        RecyclerView.g adapter = this.f13714q.getAdapter();
        if (adapter == null) {
            itemCount = 0;
        } else {
            itemCount = adapter.getItemCount();
        }
        f(itemCount, m(this.f13714q.getLayoutManager()));
    }

    @Override // me.relex.circleindicator.BaseCircleIndicator
    public /* bridge */ /* synthetic */ void b(int i6) {
        super.b(i6);
    }

    @Override // me.relex.circleindicator.BaseCircleIndicator
    public /* bridge */ /* synthetic */ void f(int i6, int i7) {
        super.f(i6, i7);
    }

    public RecyclerView.i getAdapterDataObserver() {
        return this.f13717t;
    }

    @Override // me.relex.circleindicator.BaseCircleIndicator
    public /* bridge */ /* synthetic */ void i(me.relex.circleindicator.a aVar) {
        super.i(aVar);
    }

    public int m(RecyclerView.LayoutManager layoutManager) {
        View g6;
        if (layoutManager == null || (g6 = this.f13715r.g(layoutManager)) == null) {
            return -1;
        }
        return layoutManager.h0(g6);
    }

    @Override // me.relex.circleindicator.BaseCircleIndicator
    public /* bridge */ /* synthetic */ void setIndicatorCreatedListener(@Nullable BaseCircleIndicator.IndicatorCreatedListener indicatorCreatedListener) {
        super.setIndicatorCreatedListener(indicatorCreatedListener);
    }
}
