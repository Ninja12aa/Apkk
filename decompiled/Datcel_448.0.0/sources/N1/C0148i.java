package N1;

import androidx.recyclerview.widget.RecyclerView;

/* renamed from: N1.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0148i extends L {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0151l f4592a;

    public C0148i(C0151l c0151l) {
        this.f4592a = c0151l;
    }

    @Override // N1.L
    public final void b(RecyclerView recyclerView, int i9, int i10) {
        int computeHorizontalScrollOffset = recyclerView.computeHorizontalScrollOffset();
        int computeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset();
        C0151l c0151l = this.f4592a;
        int computeVerticalScrollRange = c0151l.f4622s.computeVerticalScrollRange();
        int i11 = c0151l.f4621r;
        int i12 = computeVerticalScrollRange - i11;
        int i13 = c0151l.f4606a;
        c0151l.f4623t = i12 > 0 && i11 >= i13;
        int computeHorizontalScrollRange = c0151l.f4622s.computeHorizontalScrollRange();
        int i14 = c0151l.f4620q;
        boolean z8 = computeHorizontalScrollRange - i14 > 0 && i14 >= i13;
        c0151l.f4624u = z8;
        boolean z9 = c0151l.f4623t;
        if (!z9 && !z8) {
            if (c0151l.f4625v != 0) {
                c0151l.f(0);
                return;
            }
            return;
        }
        if (z9) {
            float f9 = i11;
            c0151l.l = (int) ((((f9 / 2.0f) + computeVerticalScrollOffset) * f9) / computeVerticalScrollRange);
            c0151l.f4616k = Math.min(i11, (i11 * i11) / computeVerticalScrollRange);
        }
        if (c0151l.f4624u) {
            float f10 = computeHorizontalScrollOffset;
            float f11 = i14;
            c0151l.f4618o = (int) ((((f11 / 2.0f) + f10) * f11) / computeHorizontalScrollRange);
            c0151l.f4617n = Math.min(i14, (i14 * i14) / computeHorizontalScrollRange);
        }
        int i15 = c0151l.f4625v;
        if (i15 == 0 || i15 == 1) {
            c0151l.f(1);
        }
    }
}
