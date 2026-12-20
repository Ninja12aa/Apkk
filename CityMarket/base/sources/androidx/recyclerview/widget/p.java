package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.view.View;

/* JADX INFO: compiled from: OrientationHelper.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RecyclerView.m f15885a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f15886b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f15887c;

    private p(RecyclerView.m mVar) {
        this.f15886b = Integer.MIN_VALUE;
        this.f15887c = new Rect();
        this.f15885a = mVar;
    }

    public /* synthetic */ p(RecyclerView.m mVar, n nVar) {
        this(mVar);
    }

    public static p a(RecyclerView.m mVar, int i10) {
        if (i10 == 0) {
            return new n(mVar);
        }
        if (i10 == 1) {
            return new o(mVar);
        }
        throw new IllegalArgumentException("invalid orientation");
    }

    public abstract int b(View view);

    public abstract int c(View view);

    public abstract int d(View view);

    public abstract int e(View view);

    public abstract int f();

    public abstract int g();

    public abstract int h();

    public abstract int i();

    public abstract int j();

    public abstract int k();

    public abstract int l();

    public final int m() {
        if (Integer.MIN_VALUE == this.f15886b) {
            return 0;
        }
        return l() - this.f15886b;
    }

    public abstract int n(View view);

    public abstract int o(View view);

    public abstract void p(int i10);
}
