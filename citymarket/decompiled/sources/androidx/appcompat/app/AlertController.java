package androidx.appcompat.app;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.Window;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckedTextView;
import android.widget.CursorAdapter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.SimpleCursorAdapter;
import android.widget.TextView;
import androidx.appcompat.widget.v0;
import androidx.core.widget.NestedScrollView;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
class AlertController {
    NestedScrollView A;
    private Drawable C;
    private ImageView D;
    private TextView E;
    private TextView F;
    private View G;
    ListAdapter H;
    private int J;
    private int K;
    int L;
    int M;
    int N;
    int O;
    private boolean P;
    Handler R;

    /* renamed from: a, reason: collision with root package name */
    private final Context f949a;

    /* renamed from: b, reason: collision with root package name */
    final y f950b;

    /* renamed from: c, reason: collision with root package name */
    private final Window f951c;

    /* renamed from: d, reason: collision with root package name */
    private final int f952d;

    /* renamed from: e, reason: collision with root package name */
    private CharSequence f953e;

    /* renamed from: f, reason: collision with root package name */
    private CharSequence f954f;

    /* renamed from: g, reason: collision with root package name */
    ListView f955g;

    /* renamed from: h, reason: collision with root package name */
    private View f956h;

    /* renamed from: i, reason: collision with root package name */
    private int f957i;

    /* renamed from: j, reason: collision with root package name */
    private int f958j;

    /* renamed from: k, reason: collision with root package name */
    private int f959k;

    /* renamed from: l, reason: collision with root package name */
    private int f960l;

    /* renamed from: m, reason: collision with root package name */
    private int f961m;

    /* renamed from: o, reason: collision with root package name */
    Button f963o;

    /* renamed from: p, reason: collision with root package name */
    private CharSequence f964p;

    /* renamed from: q, reason: collision with root package name */
    Message f965q;

    /* renamed from: r, reason: collision with root package name */
    private Drawable f966r;

    /* renamed from: s, reason: collision with root package name */
    Button f967s;

    /* renamed from: t, reason: collision with root package name */
    private CharSequence f968t;

    /* renamed from: u, reason: collision with root package name */
    Message f969u;

    /* renamed from: v, reason: collision with root package name */
    private Drawable f970v;

    /* renamed from: w, reason: collision with root package name */
    Button f971w;

    /* renamed from: x, reason: collision with root package name */
    private CharSequence f972x;

    /* renamed from: y, reason: collision with root package name */
    Message f973y;

    /* renamed from: z, reason: collision with root package name */
    private Drawable f974z;

    /* renamed from: n, reason: collision with root package name */
    private boolean f962n = false;
    private int B = 0;
    int I = -1;
    private int Q = 0;
    private final View.OnClickListener S = new a();

    public static class RecycleListView extends ListView {

        /* renamed from: a, reason: collision with root package name */
        private final int f975a;

        /* renamed from: b, reason: collision with root package name */
        private final int f976b;

        public RecycleListView(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f.j.f27665m2);
            this.f976b = obtainStyledAttributes.getDimensionPixelOffset(f.j.f27670n2, -1);
            this.f975a = obtainStyledAttributes.getDimensionPixelOffset(f.j.f27675o2, -1);
        }

        public void a(boolean z10, boolean z11) {
            if (z11 && z10) {
                return;
            }
            setPadding(getPaddingLeft(), z10 ? getPaddingTop() : this.f975a, getPaddingRight(), z11 ? getPaddingBottom() : this.f976b);
        }
    }

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Message message;
            Message message2;
            AlertController alertController = AlertController.this;
            Message obtain = ((view != alertController.f963o || (message2 = alertController.f965q) == null) && (view != alertController.f967s || (message2 = alertController.f969u) == null)) ? (view != alertController.f971w || (message = alertController.f973y) == null) ? null : Message.obtain(message) : Message.obtain(message2);
            if (obtain != null) {
                obtain.sendToTarget();
            }
            AlertController alertController2 = AlertController.this;
            alertController2.R.obtainMessage(1, alertController2.f950b).sendToTarget();
        }
    }

    class b implements NestedScrollView.c {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f978a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f979b;

        b(View view, View view2) {
            this.f978a = view;
            this.f979b = view2;
        }

        @Override // androidx.core.widget.NestedScrollView.c
        public void a(NestedScrollView nestedScrollView, int i10, int i11, int i12, int i13) {
            AlertController.g(nestedScrollView, this.f978a, this.f979b);
        }
    }

    class c implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f981a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f982b;

        c(View view, View view2) {
            this.f981a = view;
            this.f982b = view2;
        }

        @Override // java.lang.Runnable
        public void run() {
            AlertController.g(AlertController.this.A, this.f981a, this.f982b);
        }
    }

    class d implements AbsListView.OnScrollListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f984a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f985b;

        d(View view, View view2) {
            this.f984a = view;
            this.f985b = view2;
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i10, int i11, int i12) {
            AlertController.g(absListView, this.f984a, this.f985b);
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i10) {
        }
    }

    class e implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f987a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f988b;

        e(View view, View view2) {
            this.f987a = view;
            this.f988b = view2;
        }

        @Override // java.lang.Runnable
        public void run() {
            AlertController.g(AlertController.this.f955g, this.f987a, this.f988b);
        }
    }

    public static class f {
        public int A;
        public int B;
        public int C;
        public int D;
        public boolean[] F;
        public boolean G;
        public boolean H;
        public DialogInterface.OnMultiChoiceClickListener J;
        public Cursor K;
        public String L;
        public String M;
        public boolean N;
        public AdapterView.OnItemSelectedListener O;

        /* renamed from: a, reason: collision with root package name */
        public final Context f990a;

        /* renamed from: b, reason: collision with root package name */
        public final LayoutInflater f991b;

        /* renamed from: d, reason: collision with root package name */
        public Drawable f993d;

        /* renamed from: f, reason: collision with root package name */
        public CharSequence f995f;

        /* renamed from: g, reason: collision with root package name */
        public View f996g;

        /* renamed from: h, reason: collision with root package name */
        public CharSequence f997h;

        /* renamed from: i, reason: collision with root package name */
        public CharSequence f998i;

        /* renamed from: j, reason: collision with root package name */
        public Drawable f999j;

        /* renamed from: k, reason: collision with root package name */
        public DialogInterface.OnClickListener f1000k;

        /* renamed from: l, reason: collision with root package name */
        public CharSequence f1001l;

        /* renamed from: m, reason: collision with root package name */
        public Drawable f1002m;

        /* renamed from: n, reason: collision with root package name */
        public DialogInterface.OnClickListener f1003n;

        /* renamed from: o, reason: collision with root package name */
        public CharSequence f1004o;

        /* renamed from: p, reason: collision with root package name */
        public Drawable f1005p;

        /* renamed from: q, reason: collision with root package name */
        public DialogInterface.OnClickListener f1006q;

        /* renamed from: s, reason: collision with root package name */
        public DialogInterface.OnCancelListener f1008s;

        /* renamed from: t, reason: collision with root package name */
        public DialogInterface.OnDismissListener f1009t;

        /* renamed from: u, reason: collision with root package name */
        public DialogInterface.OnKeyListener f1010u;

        /* renamed from: v, reason: collision with root package name */
        public CharSequence[] f1011v;

        /* renamed from: w, reason: collision with root package name */
        public ListAdapter f1012w;

        /* renamed from: x, reason: collision with root package name */
        public DialogInterface.OnClickListener f1013x;

        /* renamed from: y, reason: collision with root package name */
        public int f1014y;

        /* renamed from: z, reason: collision with root package name */
        public View f1015z;

        /* renamed from: c, reason: collision with root package name */
        public int f992c = 0;

        /* renamed from: e, reason: collision with root package name */
        public int f994e = 0;
        public boolean E = false;
        public int I = -1;
        public boolean P = true;

        /* renamed from: r, reason: collision with root package name */
        public boolean f1007r = true;

        class a extends ArrayAdapter {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ RecycleListView f1016a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Context context, int i10, int i11, CharSequence[] charSequenceArr, RecycleListView recycleListView) {
                super(context, i10, i11, charSequenceArr);
                this.f1016a = recycleListView;
            }

            @Override // android.widget.ArrayAdapter, android.widget.Adapter
            public View getView(int i10, View view, ViewGroup viewGroup) {
                View view2 = super.getView(i10, view, viewGroup);
                boolean[] zArr = f.this.F;
                if (zArr != null && zArr[i10]) {
                    this.f1016a.setItemChecked(i10, true);
                }
                return view2;
            }
        }

        class b extends CursorAdapter {

            /* renamed from: a, reason: collision with root package name */
            private final int f1018a;

            /* renamed from: b, reason: collision with root package name */
            private final int f1019b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ RecycleListView f1020c;

            /* renamed from: d, reason: collision with root package name */
            final /* synthetic */ AlertController f1021d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(Context context, Cursor cursor, boolean z10, RecycleListView recycleListView, AlertController alertController) {
                super(context, cursor, z10);
                this.f1020c = recycleListView;
                this.f1021d = alertController;
                Cursor cursor2 = getCursor();
                this.f1018a = cursor2.getColumnIndexOrThrow(f.this.L);
                this.f1019b = cursor2.getColumnIndexOrThrow(f.this.M);
            }

            @Override // android.widget.CursorAdapter
            public void bindView(View view, Context context, Cursor cursor) {
                ((CheckedTextView) view.findViewById(R.id.text1)).setText(cursor.getString(this.f1018a));
                this.f1020c.setItemChecked(cursor.getPosition(), cursor.getInt(this.f1019b) == 1);
            }

            @Override // android.widget.CursorAdapter
            public View newView(Context context, Cursor cursor, ViewGroup viewGroup) {
                return f.this.f991b.inflate(this.f1021d.M, viewGroup, false);
            }
        }

        class c implements AdapterView.OnItemClickListener {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ AlertController f1023a;

            c(AlertController alertController) {
                this.f1023a = alertController;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
                f.this.f1013x.onClick(this.f1023a.f950b, i10);
                if (f.this.H) {
                    return;
                }
                this.f1023a.f950b.dismiss();
            }
        }

        class d implements AdapterView.OnItemClickListener {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ RecycleListView f1025a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ AlertController f1026b;

            d(RecycleListView recycleListView, AlertController alertController) {
                this.f1025a = recycleListView;
                this.f1026b = alertController;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
                boolean[] zArr = f.this.F;
                if (zArr != null) {
                    zArr[i10] = this.f1025a.isItemChecked(i10);
                }
                f.this.J.onClick(this.f1026b.f950b, i10, this.f1025a.isItemChecked(i10));
            }
        }

        public f(Context context) {
            this.f990a = context;
            this.f991b = (LayoutInflater) context.getSystemService("layout_inflater");
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x008a  */
        /* JADX WARN: Removed duplicated region for block: B:15:0x0091  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x0096  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private void b(AlertController alertController) {
            ListAdapter listAdapter;
            AdapterView.OnItemClickListener dVar;
            AdapterView.OnItemSelectedListener onItemSelectedListener;
            int i10;
            RecycleListView recycleListView = (RecycleListView) this.f991b.inflate(alertController.L, (ViewGroup) null);
            if (this.G) {
                listAdapter = this.K == null ? new a(this.f990a, alertController.M, R.id.text1, this.f1011v, recycleListView) : new b(this.f990a, this.K, false, recycleListView, alertController);
            } else {
                int i11 = this.H ? alertController.N : alertController.O;
                if (this.K != null) {
                    listAdapter = new SimpleCursorAdapter(this.f990a, i11, this.K, new String[]{this.L}, new int[]{R.id.text1});
                } else {
                    listAdapter = this.f1012w;
                    if (listAdapter == null) {
                        listAdapter = new h(this.f990a, i11, R.id.text1, this.f1011v);
                    }
                }
            }
            alertController.H = listAdapter;
            alertController.I = this.I;
            if (this.f1013x == null) {
                if (this.J != null) {
                    dVar = new d(recycleListView, alertController);
                }
                onItemSelectedListener = this.O;
                if (onItemSelectedListener != null) {
                    recycleListView.setOnItemSelectedListener(onItemSelectedListener);
                }
                if (this.H) {
                    i10 = this.G ? 2 : 1;
                    alertController.f955g = recycleListView;
                }
                recycleListView.setChoiceMode(i10);
                alertController.f955g = recycleListView;
            }
            dVar = new c(alertController);
            recycleListView.setOnItemClickListener(dVar);
            onItemSelectedListener = this.O;
            if (onItemSelectedListener != null) {
            }
            if (this.H) {
            }
            recycleListView.setChoiceMode(i10);
            alertController.f955g = recycleListView;
        }

        public void a(AlertController alertController) {
            View view = this.f996g;
            if (view != null) {
                alertController.m(view);
            } else {
                CharSequence charSequence = this.f995f;
                if (charSequence != null) {
                    alertController.r(charSequence);
                }
                Drawable drawable = this.f993d;
                if (drawable != null) {
                    alertController.o(drawable);
                }
                int i10 = this.f992c;
                if (i10 != 0) {
                    alertController.n(i10);
                }
                int i11 = this.f994e;
                if (i11 != 0) {
                    alertController.n(alertController.d(i11));
                }
            }
            CharSequence charSequence2 = this.f997h;
            if (charSequence2 != null) {
                alertController.p(charSequence2);
            }
            CharSequence charSequence3 = this.f998i;
            if (charSequence3 != null || this.f999j != null) {
                alertController.l(-1, charSequence3, this.f1000k, null, this.f999j);
            }
            CharSequence charSequence4 = this.f1001l;
            if (charSequence4 != null || this.f1002m != null) {
                alertController.l(-2, charSequence4, this.f1003n, null, this.f1002m);
            }
            CharSequence charSequence5 = this.f1004o;
            if (charSequence5 != null || this.f1005p != null) {
                alertController.l(-3, charSequence5, this.f1006q, null, this.f1005p);
            }
            if (this.f1011v != null || this.K != null || this.f1012w != null) {
                b(alertController);
            }
            View view2 = this.f1015z;
            if (view2 != null) {
                if (this.E) {
                    alertController.u(view2, this.A, this.B, this.C, this.D);
                    return;
                } else {
                    alertController.t(view2);
                    return;
                }
            }
            int i12 = this.f1014y;
            if (i12 != 0) {
                alertController.s(i12);
            }
        }
    }

    private static final class g extends Handler {

        /* renamed from: a, reason: collision with root package name */
        private WeakReference f1028a;

        public g(DialogInterface dialogInterface) {
            this.f1028a = new WeakReference(dialogInterface);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == -3 || i10 == -2 || i10 == -1) {
                ((DialogInterface.OnClickListener) message.obj).onClick((DialogInterface) this.f1028a.get(), message.what);
            } else {
                if (i10 != 1) {
                    return;
                }
                ((DialogInterface) message.obj).dismiss();
            }
        }
    }

    private static class h extends ArrayAdapter {
        public h(Context context, int i10, int i11, CharSequence[] charSequenceArr) {
            super(context, i10, i11, charSequenceArr);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public long getItemId(int i10) {
            return i10;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public boolean hasStableIds() {
            return true;
        }
    }

    public AlertController(Context context, y yVar, Window window) {
        this.f949a = context;
        this.f950b = yVar;
        this.f951c = window;
        this.R = new g(yVar);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(null, f.j.H, f.a.f27463l, 0);
        this.J = obtainStyledAttributes.getResourceId(f.j.I, 0);
        this.K = obtainStyledAttributes.getResourceId(f.j.K, 0);
        this.L = obtainStyledAttributes.getResourceId(f.j.M, 0);
        this.M = obtainStyledAttributes.getResourceId(f.j.N, 0);
        this.N = obtainStyledAttributes.getResourceId(f.j.P, 0);
        this.O = obtainStyledAttributes.getResourceId(f.j.L, 0);
        this.P = obtainStyledAttributes.getBoolean(f.j.O, true);
        this.f952d = obtainStyledAttributes.getDimensionPixelSize(f.j.J, 0);
        obtainStyledAttributes.recycle();
        yVar.supportRequestWindowFeature(1);
    }

    private static boolean A(Context context) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(f.a.f27462k, typedValue, true);
        return typedValue.data != 0;
    }

    static boolean a(View view) {
        if (view.onCheckIsTextEditor()) {
            return true;
        }
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        while (childCount > 0) {
            childCount--;
            if (a(viewGroup.getChildAt(childCount))) {
                return true;
            }
        }
        return false;
    }

    private void b(Button button) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button.getLayoutParams();
        layoutParams.gravity = 1;
        layoutParams.weight = 0.5f;
        button.setLayoutParams(layoutParams);
    }

    static void g(View view, View view2, View view3) {
        if (view2 != null) {
            view2.setVisibility(view.canScrollVertically(-1) ? 0 : 4);
        }
        if (view3 != null) {
            view3.setVisibility(view.canScrollVertically(1) ? 0 : 4);
        }
    }

    private ViewGroup j(View view, View view2) {
        if (view == null) {
            if (view2 instanceof ViewStub) {
                view2 = ((ViewStub) view2).inflate();
            }
            return (ViewGroup) view2;
        }
        if (view2 != null) {
            ViewParent parent = view2.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view2);
            }
        }
        if (view instanceof ViewStub) {
            view = ((ViewStub) view).inflate();
        }
        return (ViewGroup) view;
    }

    private int k() {
        int i10 = this.K;
        return (i10 != 0 && this.Q == 1) ? i10 : this.J;
    }

    private void q(ViewGroup viewGroup, View view, int i10, int i11) {
        View view2;
        Runnable eVar;
        View findViewById = this.f951c.findViewById(f.f.B);
        View findViewById2 = this.f951c.findViewById(f.f.A);
        if (Build.VERSION.SDK_INT < 23) {
            if (findViewById != null && (i10 & 1) == 0) {
                viewGroup.removeView(findViewById);
                findViewById = null;
            }
            if (findViewById2 != null && (i10 & 2) == 0) {
                viewGroup.removeView(findViewById2);
                findViewById2 = null;
            }
            if (findViewById == null && findViewById2 == null) {
                return;
            }
            if (this.f954f != null) {
                this.A.setOnScrollChangeListener(new b(findViewById, findViewById2));
                view2 = this.A;
                eVar = new c(findViewById, findViewById2);
            } else {
                ListView listView = this.f955g;
                if (listView != null) {
                    listView.setOnScrollListener(new d(findViewById, findViewById2));
                    view2 = this.f955g;
                    eVar = new e(findViewById, findViewById2);
                } else {
                    if (findViewById != null) {
                        viewGroup.removeView(findViewById);
                    }
                    if (findViewById2 == null) {
                        return;
                    }
                }
            }
            view2.post(eVar);
            return;
        }
        androidx.core.view.k0.K0(view, i10, i11);
        if (findViewById != null) {
            viewGroup.removeView(findViewById);
        }
        if (findViewById2 == null) {
            return;
        }
        viewGroup.removeView(findViewById2);
    }

    private void v(ViewGroup viewGroup) {
        int i10;
        Button button;
        Button button2 = (Button) viewGroup.findViewById(R.id.button1);
        this.f963o = button2;
        button2.setOnClickListener(this.S);
        if (TextUtils.isEmpty(this.f964p) && this.f966r == null) {
            this.f963o.setVisibility(8);
            i10 = 0;
        } else {
            this.f963o.setText(this.f964p);
            Drawable drawable = this.f966r;
            if (drawable != null) {
                int i11 = this.f952d;
                drawable.setBounds(0, 0, i11, i11);
                this.f963o.setCompoundDrawables(this.f966r, null, null, null);
            }
            this.f963o.setVisibility(0);
            i10 = 1;
        }
        Button button3 = (Button) viewGroup.findViewById(R.id.button2);
        this.f967s = button3;
        button3.setOnClickListener(this.S);
        if (TextUtils.isEmpty(this.f968t) && this.f970v == null) {
            this.f967s.setVisibility(8);
        } else {
            this.f967s.setText(this.f968t);
            Drawable drawable2 = this.f970v;
            if (drawable2 != null) {
                int i12 = this.f952d;
                drawable2.setBounds(0, 0, i12, i12);
                this.f967s.setCompoundDrawables(this.f970v, null, null, null);
            }
            this.f967s.setVisibility(0);
            i10 |= 2;
        }
        Button button4 = (Button) viewGroup.findViewById(R.id.button3);
        this.f971w = button4;
        button4.setOnClickListener(this.S);
        if (TextUtils.isEmpty(this.f972x) && this.f974z == null) {
            this.f971w.setVisibility(8);
        } else {
            this.f971w.setText(this.f972x);
            Drawable drawable3 = this.f974z;
            if (drawable3 != null) {
                int i13 = this.f952d;
                drawable3.setBounds(0, 0, i13, i13);
                this.f971w.setCompoundDrawables(this.f974z, null, null, null);
            }
            this.f971w.setVisibility(0);
            i10 |= 4;
        }
        if (A(this.f949a)) {
            if (i10 == 1) {
                button = this.f963o;
            } else if (i10 == 2) {
                button = this.f967s;
            } else if (i10 == 4) {
                button = this.f971w;
            }
            b(button);
        }
        if (i10 != 0) {
            return;
        }
        viewGroup.setVisibility(8);
    }

    private void w(ViewGroup viewGroup) {
        NestedScrollView nestedScrollView = (NestedScrollView) this.f951c.findViewById(f.f.C);
        this.A = nestedScrollView;
        nestedScrollView.setFocusable(false);
        this.A.setNestedScrollingEnabled(false);
        TextView textView = (TextView) viewGroup.findViewById(R.id.message);
        this.F = textView;
        if (textView == null) {
            return;
        }
        CharSequence charSequence = this.f954f;
        if (charSequence != null) {
            textView.setText(charSequence);
            return;
        }
        textView.setVisibility(8);
        this.A.removeView(this.F);
        if (this.f955g == null) {
            viewGroup.setVisibility(8);
            return;
        }
        ViewGroup viewGroup2 = (ViewGroup) this.A.getParent();
        int indexOfChild = viewGroup2.indexOfChild(this.A);
        viewGroup2.removeViewAt(indexOfChild);
        viewGroup2.addView(this.f955g, indexOfChild, new ViewGroup.LayoutParams(-1, -1));
    }

    private void x(ViewGroup viewGroup) {
        View view = this.f956h;
        if (view == null) {
            view = this.f957i != 0 ? LayoutInflater.from(this.f949a).inflate(this.f957i, viewGroup, false) : null;
        }
        boolean z10 = view != null;
        if (!z10 || !a(view)) {
            this.f951c.setFlags(131072, 131072);
        }
        if (!z10) {
            viewGroup.setVisibility(8);
            return;
        }
        FrameLayout frameLayout = (FrameLayout) this.f951c.findViewById(f.f.f27540o);
        frameLayout.addView(view, new ViewGroup.LayoutParams(-1, -1));
        if (this.f962n) {
            frameLayout.setPadding(this.f958j, this.f959k, this.f960l, this.f961m);
        }
        if (this.f955g != null) {
            ((LinearLayout.LayoutParams) ((v0.a) viewGroup.getLayoutParams())).weight = 0.0f;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v10, types: [android.view.View] */
    private void y(ViewGroup viewGroup) {
        ViewGroup viewGroup2;
        if (this.G != null) {
            viewGroup.addView(this.G, 0, new ViewGroup.LayoutParams(-1, -2));
            viewGroup2 = this.f951c.findViewById(f.f.U);
        } else {
            this.D = (ImageView) this.f951c.findViewById(R.id.icon);
            if ((!TextUtils.isEmpty(this.f953e)) && this.P) {
                TextView textView = (TextView) this.f951c.findViewById(f.f.f27536k);
                this.E = textView;
                textView.setText(this.f953e);
                int i10 = this.B;
                if (i10 != 0) {
                    this.D.setImageResource(i10);
                    return;
                }
                Drawable drawable = this.C;
                if (drawable != null) {
                    this.D.setImageDrawable(drawable);
                    return;
                } else {
                    this.E.setPadding(this.D.getPaddingLeft(), this.D.getPaddingTop(), this.D.getPaddingRight(), this.D.getPaddingBottom());
                    this.D.setVisibility(8);
                    return;
                }
            }
            this.f951c.findViewById(f.f.U).setVisibility(8);
            this.D.setVisibility(8);
            viewGroup2 = viewGroup;
        }
        viewGroup2.setVisibility(8);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0098, code lost:
    
        if (r1 != null) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00a5, code lost:
    
        r1.setVisibility(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00a3, code lost:
    
        if (r1 != null) goto L37;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void z() {
        View findViewById;
        ListAdapter listAdapter;
        View findViewById2;
        View findViewById3 = this.f951c.findViewById(f.f.f27551z);
        View findViewById4 = findViewById3.findViewById(f.f.V);
        View findViewById5 = findViewById3.findViewById(f.f.f27539n);
        View findViewById6 = findViewById3.findViewById(f.f.f27537l);
        ViewGroup viewGroup = (ViewGroup) findViewById3.findViewById(f.f.f27541p);
        x(viewGroup);
        View findViewById7 = viewGroup.findViewById(f.f.V);
        View findViewById8 = viewGroup.findViewById(f.f.f27539n);
        View findViewById9 = viewGroup.findViewById(f.f.f27537l);
        ViewGroup j10 = j(findViewById7, findViewById4);
        ViewGroup j11 = j(findViewById8, findViewById5);
        ViewGroup j12 = j(findViewById9, findViewById6);
        w(j11);
        v(j12);
        y(j10);
        boolean z10 = viewGroup.getVisibility() != 8;
        boolean z11 = (j10 == null || j10.getVisibility() == 8) ? 0 : 1;
        boolean z12 = (j12 == null || j12.getVisibility() == 8) ? false : true;
        if (!z12 && j11 != null && (findViewById2 = j11.findViewById(f.f.Q)) != null) {
            findViewById2.setVisibility(0);
        }
        if (z11 != 0) {
            NestedScrollView nestedScrollView = this.A;
            if (nestedScrollView != null) {
                nestedScrollView.setClipToPadding(true);
            }
            findViewById = (this.f954f == null && this.f955g == null) ? null : j10.findViewById(f.f.T);
        } else if (j11 != null) {
            findViewById = j11.findViewById(f.f.R);
        }
        ListView listView = this.f955g;
        if (listView instanceof RecycleListView) {
            ((RecycleListView) listView).a(z11, z12);
        }
        if (!z10) {
            View view = this.f955g;
            if (view == null) {
                view = this.A;
            }
            if (view != null) {
                q(j11, view, z11 | (z12 ? 2 : 0), 3);
            }
        }
        ListView listView2 = this.f955g;
        if (listView2 == null || (listAdapter = this.H) == null) {
            return;
        }
        listView2.setAdapter(listAdapter);
        int i10 = this.I;
        if (i10 > -1) {
            listView2.setItemChecked(i10, true);
            listView2.setSelection(i10);
        }
    }

    public Button c(int i10) {
        if (i10 == -3) {
            return this.f971w;
        }
        if (i10 == -2) {
            return this.f967s;
        }
        if (i10 != -1) {
            return null;
        }
        return this.f963o;
    }

    public int d(int i10) {
        TypedValue typedValue = new TypedValue();
        this.f949a.getTheme().resolveAttribute(i10, typedValue, true);
        return typedValue.resourceId;
    }

    public ListView e() {
        return this.f955g;
    }

    public void f() {
        this.f950b.setContentView(k());
        z();
    }

    public boolean h(int i10, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.A;
        return nestedScrollView != null && nestedScrollView.p(keyEvent);
    }

    public boolean i(int i10, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.A;
        return nestedScrollView != null && nestedScrollView.p(keyEvent);
    }

    public void l(int i10, CharSequence charSequence, DialogInterface.OnClickListener onClickListener, Message message, Drawable drawable) {
        if (message == null && onClickListener != null) {
            message = this.R.obtainMessage(i10, onClickListener);
        }
        if (i10 == -3) {
            this.f972x = charSequence;
            this.f973y = message;
            this.f974z = drawable;
        } else if (i10 == -2) {
            this.f968t = charSequence;
            this.f969u = message;
            this.f970v = drawable;
        } else {
            if (i10 != -1) {
                throw new IllegalArgumentException("Button does not exist");
            }
            this.f964p = charSequence;
            this.f965q = message;
            this.f966r = drawable;
        }
    }

    public void m(View view) {
        this.G = view;
    }

    public void n(int i10) {
        this.C = null;
        this.B = i10;
        ImageView imageView = this.D;
        if (imageView != null) {
            if (i10 == 0) {
                imageView.setVisibility(8);
            } else {
                imageView.setVisibility(0);
                this.D.setImageResource(this.B);
            }
        }
    }

    public void o(Drawable drawable) {
        this.C = drawable;
        this.B = 0;
        ImageView imageView = this.D;
        if (imageView != null) {
            if (drawable == null) {
                imageView.setVisibility(8);
            } else {
                imageView.setVisibility(0);
                this.D.setImageDrawable(drawable);
            }
        }
    }

    public void p(CharSequence charSequence) {
        this.f954f = charSequence;
        TextView textView = this.F;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public void r(CharSequence charSequence) {
        this.f953e = charSequence;
        TextView textView = this.E;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public void s(int i10) {
        this.f956h = null;
        this.f957i = i10;
        this.f962n = false;
    }

    public void t(View view) {
        this.f956h = view;
        this.f957i = 0;
        this.f962n = false;
    }

    public void u(View view, int i10, int i11, int i12, int i13) {
        this.f956h = view;
        this.f957i = 0;
        this.f962n = true;
        this.f958j = i10;
        this.f959k = i11;
        this.f960l = i12;
        this.f961m = i13;
    }
}
