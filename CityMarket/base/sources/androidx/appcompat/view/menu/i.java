package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import androidx.annotation.NonNull;
import com.citymarket.nuevaapp.R;

/* JADX INFO: compiled from: MenuPopupHelper.java */
/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f11166a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f11167b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f11168c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f11169d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f11170e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public View f11171f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f11172g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f11173h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public j.a f11174i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public p237p.d f11175j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public a f11176k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final a f11177l;

    /* JADX INFO: compiled from: MenuPopupHelper.java */
    public class a implements PopupWindow.OnDismissListener {
        public a() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public final void onDismiss() {
            i.this.c();
        }
    }

    public i(@NonNull Context context, @NonNull f fVar) {
        this(context, fVar, null, false, R.attr.popupMenuStyle, 0);
    }

    public i(@NonNull Context context, @NonNull f fVar, @NonNull View view) {
        this(context, fVar, view, false, R.attr.popupMenuStyle, 0);
    }

    public i(@NonNull Context context, @NonNull f fVar, @NonNull View view, boolean z10, int i10) {
        this(context, fVar, view, z10, i10, 0);
    }

    public i(@NonNull Context context, @NonNull f fVar, @NonNull View view, boolean z10, int i10, int i11) {
        this.f11172g = 8388611;
        this.f11177l = new a();
        this.f11166a = context;
        this.f11167b = fVar;
        this.f11171f = view;
        this.f11168c = z10;
        this.f11169d = i10;
        this.f11170e = i11;
    }

    @NonNull
    public final p237p.d a() {
        p237p.d lVar;
        if (this.f11175j == null) {
            Context context = this.f11166a;
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            if (Math.min(point.x, point.y) >= context.getResources().getDimensionPixelSize(R.dimen.abc_cascading_menus_min_smallest_width)) {
                lVar = new b(this.f11166a, this.f11171f, this.f11169d, this.f11170e, this.f11168c);
            } else {
                lVar = new l(this.f11166a, this.f11167b, this.f11171f, this.f11169d, this.f11170e, this.f11168c);
            }
            lVar.k(this.f11167b);
            lVar.q(this.f11177l);
            lVar.m(this.f11171f);
            lVar.e(this.f11174i);
            lVar.n(this.f11173h);
            lVar.o(this.f11172g);
            this.f11175j = lVar;
        }
        return this.f11175j;
    }

    public final boolean b() {
        p237p.d dVar = this.f11175j;
        return dVar != null && dVar.a();
    }

    public void c() {
        this.f11175j = null;
        a aVar = this.f11176k;
        if (aVar != null) {
            aVar.onDismiss();
        }
    }

    public final void d(int i10, int i11, boolean z10, boolean z11) {
        p237p.d dVarA = a();
        dVarA.r(z11);
        if (z10) {
            if ((Gravity.getAbsoluteGravity(this.f11172g, this.f11171f.getLayoutDirection()) & 7) == 5) {
                i10 -= this.f11171f.getWidth();
            }
            dVarA.p(i10);
            dVarA.s(i11);
            int i12 = (int) ((this.f11166a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            dVarA.f34160a = new Rect(i10 - i12, i11 - i12, i10 + i12, i11 + i12);
        }
        dVarA.show();
    }
}
