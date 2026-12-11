package m;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import mx.kelder.R;

/* renamed from: m.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1574m {

    /* renamed from: a, reason: collision with root package name */
    public final Context f10832a;

    /* renamed from: b, reason: collision with root package name */
    public final MenuC1570i f10833b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f10834c;

    /* renamed from: d, reason: collision with root package name */
    public final int f10835d;

    /* renamed from: e, reason: collision with root package name */
    public View f10836e;

    /* renamed from: g, reason: collision with root package name */
    public boolean f10838g;

    /* renamed from: h, reason: collision with root package name */
    public InterfaceC1575n f10839h;

    /* renamed from: i, reason: collision with root package name */
    public AbstractC1572k f10840i;
    public C1573l j;

    /* renamed from: f, reason: collision with root package name */
    public int f10837f = 8388611;

    /* renamed from: k, reason: collision with root package name */
    public final C1573l f10841k = new C1573l(this);

    public C1574m(int i5, Context context, View view, MenuC1570i menuC1570i, boolean z2) {
        this.f10832a = context;
        this.f10833b = menuC1570i;
        this.f10836e = view;
        this.f10834c = z2;
        this.f10835d = i5;
    }

    public final AbstractC1572k a() {
        AbstractC1572k rVar;
        if (this.f10840i == null) {
            Context context = this.f10832a;
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            if (Math.min(point.x, point.y) >= context.getResources().getDimensionPixelSize(R.dimen.abc_cascading_menus_min_smallest_width)) {
                rVar = new ViewOnKeyListenerC1567f(context, this.f10836e, this.f10835d, this.f10834c);
            } else {
                View view = this.f10836e;
                Context context2 = this.f10832a;
                boolean z2 = this.f10834c;
                rVar = new r(this.f10835d, context2, view, this.f10833b, z2);
            }
            rVar.k(this.f10833b);
            rVar.q(this.f10841k);
            rVar.m(this.f10836e);
            rVar.i(this.f10839h);
            rVar.n(this.f10838g);
            rVar.o(this.f10837f);
            this.f10840i = rVar;
        }
        return this.f10840i;
    }

    public final boolean b() {
        AbstractC1572k abstractC1572k = this.f10840i;
        return abstractC1572k != null && abstractC1572k.h();
    }

    public void c() {
        this.f10840i = null;
        C1573l c1573l = this.j;
        if (c1573l != null) {
            c1573l.onDismiss();
        }
    }

    public final void d(int i5, int i6, boolean z2, boolean z6) {
        AbstractC1572k a3 = a();
        a3.r(z6);
        if (z2) {
            if ((Gravity.getAbsoluteGravity(this.f10837f, this.f10836e.getLayoutDirection()) & 7) == 5) {
                i5 -= this.f10836e.getWidth();
            }
            a3.p(i5);
            a3.s(i6);
            int i7 = (int) ((this.f10832a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            a3.f10830S = new Rect(i5 - i7, i6 - i7, i5 + i7, i6 + i7);
        }
        a3.show();
    }
}
