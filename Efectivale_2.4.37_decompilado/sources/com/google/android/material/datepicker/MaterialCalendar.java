package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.annotation.RestrictTo;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import java.util.Calendar;
import java.util.Iterator;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@RestrictTo
/* loaded from: classes.dex */
public final class MaterialCalendar<S> extends n {

    /* renamed from: r, reason: collision with root package name */
    static final Object f9364r = "MONTHS_VIEW_GROUP_TAG";

    /* renamed from: s, reason: collision with root package name */
    static final Object f9365s = "NAVIGATION_PREV_TAG";

    /* renamed from: t, reason: collision with root package name */
    static final Object f9366t = "NAVIGATION_NEXT_TAG";

    /* renamed from: u, reason: collision with root package name */
    static final Object f9367u = "SELECTOR_TOGGLE_TAG";

    /* renamed from: e, reason: collision with root package name */
    private int f9368e;

    /* renamed from: f, reason: collision with root package name */
    private DateSelector f9369f;

    /* renamed from: g, reason: collision with root package name */
    private CalendarConstraints f9370g;

    /* renamed from: h, reason: collision with root package name */
    private DayViewDecorator f9371h;

    /* renamed from: i, reason: collision with root package name */
    private Month f9372i;

    /* renamed from: j, reason: collision with root package name */
    private l f9373j;

    /* renamed from: k, reason: collision with root package name */
    private com.google.android.material.datepicker.b f9374k;

    /* renamed from: l, reason: collision with root package name */
    private RecyclerView f9375l;

    /* renamed from: m, reason: collision with root package name */
    private RecyclerView f9376m;

    /* renamed from: n, reason: collision with root package name */
    private View f9377n;

    /* renamed from: o, reason: collision with root package name */
    private View f9378o;

    /* renamed from: p, reason: collision with root package name */
    private View f9379p;

    /* renamed from: q, reason: collision with root package name */
    private View f9380q;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface OnDayClickListener {
        void a(long j6);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class a implements View.OnClickListener {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.google.android.material.datepicker.l f9381b;

        a(com.google.android.material.datepicker.l lVar) {
            this.f9381b = lVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int c22 = MaterialCalendar.this.D().c2() - 1;
            if (c22 >= 0) {
                MaterialCalendar.this.G(this.f9381b.b(c22));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class b implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f9383b;

        b(int i6) {
            this.f9383b = i6;
        }

        @Override // java.lang.Runnable
        public void run() {
            MaterialCalendar.this.f9376m.p1(this.f9383b);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class c extends androidx.core.view.a {
        c() {
        }

        @Override // androidx.core.view.a
        public void g(View view, androidx.core.view.accessibility.p pVar) {
            super.g(view, pVar);
            pVar.d0(null);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class d extends o {
        final /* synthetic */ int I;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Context context, int i6, boolean z6, int i7) {
            super(context, i6, z6);
            this.I = i7;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.recyclerview.widget.LinearLayoutManager
        public void M1(RecyclerView.r rVar, int[] iArr) {
            if (this.I == 0) {
                iArr[0] = MaterialCalendar.this.f9376m.getWidth();
                iArr[1] = MaterialCalendar.this.f9376m.getWidth();
            } else {
                iArr[0] = MaterialCalendar.this.f9376m.getHeight();
                iArr[1] = MaterialCalendar.this.f9376m.getHeight();
            }
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class e implements OnDayClickListener {
        e() {
        }

        @Override // com.google.android.material.datepicker.MaterialCalendar.OnDayClickListener
        public void a(long j6) {
            if (MaterialCalendar.this.f9370g.i().T(j6)) {
                MaterialCalendar.this.f9369f.m0(j6);
                Iterator it = MaterialCalendar.this.f9499b.iterator();
                while (it.hasNext()) {
                    ((m) it.next()).b(MaterialCalendar.this.f9369f.f0());
                }
                MaterialCalendar.this.f9376m.getAdapter().notifyDataSetChanged();
                if (MaterialCalendar.this.f9375l != null) {
                    MaterialCalendar.this.f9375l.getAdapter().notifyDataSetChanged();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class f extends androidx.core.view.a {
        f() {
        }

        @Override // androidx.core.view.a
        public void g(View view, androidx.core.view.accessibility.p pVar) {
            super.g(view, pVar);
            pVar.t0(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class g extends RecyclerView.k {

        /* renamed from: a, reason: collision with root package name */
        private final Calendar f9388a = q.q();

        /* renamed from: b, reason: collision with root package name */
        private final Calendar f9389b = q.q();

        g() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.k
        public void g(Canvas canvas, RecyclerView recyclerView, RecyclerView.r rVar) {
            int i6;
            int width;
            if ((recyclerView.getAdapter() instanceof r) && (recyclerView.getLayoutManager() instanceof GridLayoutManager)) {
                r rVar2 = (r) recyclerView.getAdapter();
                GridLayoutManager gridLayoutManager = (GridLayoutManager) recyclerView.getLayoutManager();
                for (androidx.core.util.c cVar : MaterialCalendar.this.f9369f.c()) {
                    Object obj = cVar.f2892a;
                    if (obj != null && cVar.f2893b != null) {
                        this.f9388a.setTimeInMillis(((Long) obj).longValue());
                        this.f9389b.setTimeInMillis(((Long) cVar.f2893b).longValue());
                        int c7 = rVar2.c(this.f9388a.get(1));
                        int c8 = rVar2.c(this.f9389b.get(1));
                        View C = gridLayoutManager.C(c7);
                        View C2 = gridLayoutManager.C(c8);
                        int X2 = c7 / gridLayoutManager.X2();
                        int X22 = c8 / gridLayoutManager.X2();
                        for (int i7 = X2; i7 <= X22; i7++) {
                            View C3 = gridLayoutManager.C(gridLayoutManager.X2() * i7);
                            if (C3 != null) {
                                int top = C3.getTop() + MaterialCalendar.this.f9374k.f9458d.c();
                                int bottom = C3.getBottom() - MaterialCalendar.this.f9374k.f9458d.b();
                                if (i7 == X2) {
                                    i6 = C.getLeft() + (C.getWidth() / 2);
                                } else {
                                    i6 = 0;
                                }
                                if (i7 == X22) {
                                    width = C2.getLeft() + (C2.getWidth() / 2);
                                } else {
                                    width = recyclerView.getWidth();
                                }
                                canvas.drawRect(i6, top, width, bottom, MaterialCalendar.this.f9374k.f9462h);
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class h extends androidx.core.view.a {
        h() {
        }

        @Override // androidx.core.view.a
        public void g(View view, androidx.core.view.accessibility.p pVar) {
            String string;
            super.g(view, pVar);
            if (MaterialCalendar.this.f9380q.getVisibility() == 0) {
                string = MaterialCalendar.this.getString(t2.i.L);
            } else {
                string = MaterialCalendar.this.getString(t2.i.J);
            }
            pVar.l0(string);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class i extends RecyclerView.n {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.google.android.material.datepicker.l f9392a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ MaterialButton f9393b;

        i(com.google.android.material.datepicker.l lVar, MaterialButton materialButton) {
            this.f9392a = lVar;
            this.f9393b = materialButton;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.n
        public void a(RecyclerView recyclerView, int i6) {
            if (i6 == 0) {
                recyclerView.announceForAccessibility(this.f9393b.getText());
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.n
        public void b(RecyclerView recyclerView, int i6, int i7) {
            int c22;
            if (i6 < 0) {
                c22 = MaterialCalendar.this.D().Z1();
            } else {
                c22 = MaterialCalendar.this.D().c2();
            }
            MaterialCalendar.this.f9372i = this.f9392a.b(c22);
            this.f9393b.setText(this.f9392a.c(c22));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class j implements View.OnClickListener {
        j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MaterialCalendar.this.J();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class k implements View.OnClickListener {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.google.android.material.datepicker.l f9396b;

        k(com.google.android.material.datepicker.l lVar) {
            this.f9396b = lVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int Z1 = MaterialCalendar.this.D().Z1() + 1;
            if (Z1 < MaterialCalendar.this.f9376m.getAdapter().getItemCount()) {
                MaterialCalendar.this.G(this.f9396b.b(Z1));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public enum l {
        DAY,
        YEAR
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int B(Context context) {
        return context.getResources().getDimensionPixelSize(t2.d.C);
    }

    private static int C(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(t2.d.K) + resources.getDimensionPixelOffset(t2.d.L) + resources.getDimensionPixelOffset(t2.d.J);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(t2.d.E);
        int i6 = com.google.android.material.datepicker.k.f9482j;
        return dimensionPixelSize + dimensionPixelSize2 + (resources.getDimensionPixelSize(t2.d.C) * i6) + ((i6 - 1) * resources.getDimensionPixelOffset(t2.d.I)) + resources.getDimensionPixelOffset(t2.d.A);
    }

    public static MaterialCalendar E(DateSelector dateSelector, int i6, CalendarConstraints calendarConstraints, DayViewDecorator dayViewDecorator) {
        MaterialCalendar materialCalendar = new MaterialCalendar();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i6);
        bundle.putParcelable("GRID_SELECTOR_KEY", dateSelector);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", calendarConstraints);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", dayViewDecorator);
        bundle.putParcelable("CURRENT_MONTH_KEY", calendarConstraints.n());
        materialCalendar.setArguments(bundle);
        return materialCalendar;
    }

    private void F(int i6) {
        this.f9376m.post(new b(i6));
    }

    private void I() {
        ViewCompat.p0(this.f9376m, new f());
    }

    private void v(View view, com.google.android.material.datepicker.l lVar) {
        MaterialButton materialButton = (MaterialButton) view.findViewById(t2.f.f14799s);
        materialButton.setTag(f9367u);
        ViewCompat.p0(materialButton, new h());
        View findViewById = view.findViewById(t2.f.f14801u);
        this.f9377n = findViewById;
        findViewById.setTag(f9365s);
        View findViewById2 = view.findViewById(t2.f.f14800t);
        this.f9378o = findViewById2;
        findViewById2.setTag(f9366t);
        this.f9379p = view.findViewById(t2.f.B);
        this.f9380q = view.findViewById(t2.f.f14803w);
        H(l.DAY);
        materialButton.setText(this.f9372i.j());
        this.f9376m.l(new i(lVar, materialButton));
        materialButton.setOnClickListener(new j());
        this.f9378o.setOnClickListener(new k(lVar));
        this.f9377n.setOnClickListener(new a(lVar));
    }

    private RecyclerView.k w() {
        return new g();
    }

    public DateSelector A() {
        return this.f9369f;
    }

    LinearLayoutManager D() {
        return (LinearLayoutManager) this.f9376m.getLayoutManager();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void G(Month month) {
        boolean z6;
        com.google.android.material.datepicker.l lVar = (com.google.android.material.datepicker.l) this.f9376m.getAdapter();
        int d6 = lVar.d(month);
        int d7 = d6 - lVar.d(this.f9372i);
        boolean z7 = false;
        if (Math.abs(d7) > 3) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (d7 > 0) {
            z7 = true;
        }
        this.f9372i = month;
        if (z6 && z7) {
            this.f9376m.h1(d6 - 3);
            F(d6);
        } else if (z6) {
            this.f9376m.h1(d6 + 3);
            F(d6);
        } else {
            F(d6);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void H(l lVar) {
        this.f9373j = lVar;
        if (lVar == l.YEAR) {
            this.f9375l.getLayoutManager().x1(((r) this.f9375l.getAdapter()).c(this.f9372i.f9422f));
            this.f9379p.setVisibility(0);
            this.f9380q.setVisibility(8);
            this.f9377n.setVisibility(8);
            this.f9378o.setVisibility(8);
            return;
        }
        if (lVar == l.DAY) {
            this.f9379p.setVisibility(8);
            this.f9380q.setVisibility(0);
            this.f9377n.setVisibility(0);
            this.f9378o.setVisibility(0);
            G(this.f9372i);
        }
    }

    void J() {
        l lVar = this.f9373j;
        l lVar2 = l.YEAR;
        if (lVar == lVar2) {
            H(l.DAY);
        } else if (lVar == l.DAY) {
            H(lVar2);
        }
    }

    @Override // com.google.android.material.datepicker.n
    public boolean m(m mVar) {
        return super.m(mVar);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.f9368e = bundle.getInt("THEME_RES_ID_KEY");
        this.f9369f = (DateSelector) bundle.getParcelable("GRID_SELECTOR_KEY");
        this.f9370g = (CalendarConstraints) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.f9371h = (DayViewDecorator) bundle.getParcelable("DAY_VIEW_DECORATOR_KEY");
        this.f9372i = (Month) bundle.getParcelable("CURRENT_MONTH_KEY");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i6;
        int i7;
        com.google.android.material.datepicker.i iVar;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(getContext(), this.f9368e);
        this.f9374k = new com.google.android.material.datepicker.b(contextThemeWrapper);
        LayoutInflater cloneInContext = layoutInflater.cloneInContext(contextThemeWrapper);
        Month o6 = this.f9370g.o();
        if (MaterialDatePicker.U(contextThemeWrapper)) {
            i6 = t2.h.f14829t;
            i7 = 1;
        } else {
            i6 = t2.h.f14827r;
            i7 = 0;
        }
        View inflate = cloneInContext.inflate(i6, viewGroup, false);
        inflate.setMinimumHeight(C(requireContext()));
        GridView gridView = (GridView) inflate.findViewById(t2.f.f14804x);
        ViewCompat.p0(gridView, new c());
        int k6 = this.f9370g.k();
        if (k6 > 0) {
            iVar = new com.google.android.material.datepicker.i(k6);
        } else {
            iVar = new com.google.android.material.datepicker.i();
        }
        gridView.setAdapter((ListAdapter) iVar);
        gridView.setNumColumns(o6.f9423g);
        gridView.setEnabled(false);
        this.f9376m = (RecyclerView) inflate.findViewById(t2.f.A);
        this.f9376m.setLayoutManager(new d(getContext(), i7, false, i7));
        this.f9376m.setTag(f9364r);
        com.google.android.material.datepicker.l lVar = new com.google.android.material.datepicker.l(contextThemeWrapper, this.f9369f, this.f9370g, this.f9371h, new e());
        this.f9376m.setAdapter(lVar);
        int integer = contextThemeWrapper.getResources().getInteger(t2.g.f14809c);
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(t2.f.B);
        this.f9375l = recyclerView;
        if (recyclerView != null) {
            recyclerView.setHasFixedSize(true);
            this.f9375l.setLayoutManager(new GridLayoutManager((Context) contextThemeWrapper, integer, 1, false));
            this.f9375l.setAdapter(new r(this));
            this.f9375l.h(w());
        }
        if (inflate.findViewById(t2.f.f14799s) != null) {
            v(inflate, lVar);
        }
        if (!MaterialDatePicker.U(contextThemeWrapper)) {
            new androidx.recyclerview.widget.g().b(this.f9376m);
        }
        this.f9376m.h1(lVar.d(this.f9372i));
        I();
        return inflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.f9368e);
        bundle.putParcelable("GRID_SELECTOR_KEY", this.f9369f);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f9370g);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", this.f9371h);
        bundle.putParcelable("CURRENT_MONTH_KEY", this.f9372i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CalendarConstraints x() {
        return this.f9370g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public com.google.android.material.datepicker.b y() {
        return this.f9374k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Month z() {
        return this.f9372i;
    }
}
