package androidx.appcompat.app;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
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
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.core.view.ViewCompat;
import androidx.core.widget.NestedScrollView;
import java.lang.ref.WeakReference;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class AlertController {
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
    private final Context f594a;

    /* renamed from: b, reason: collision with root package name */
    final j f595b;

    /* renamed from: c, reason: collision with root package name */
    private final Window f596c;

    /* renamed from: d, reason: collision with root package name */
    private final int f597d;

    /* renamed from: e, reason: collision with root package name */
    private CharSequence f598e;

    /* renamed from: f, reason: collision with root package name */
    private CharSequence f599f;

    /* renamed from: g, reason: collision with root package name */
    ListView f600g;

    /* renamed from: h, reason: collision with root package name */
    private View f601h;

    /* renamed from: i, reason: collision with root package name */
    private int f602i;

    /* renamed from: j, reason: collision with root package name */
    private int f603j;

    /* renamed from: k, reason: collision with root package name */
    private int f604k;

    /* renamed from: l, reason: collision with root package name */
    private int f605l;

    /* renamed from: m, reason: collision with root package name */
    private int f606m;

    /* renamed from: o, reason: collision with root package name */
    Button f608o;

    /* renamed from: p, reason: collision with root package name */
    private CharSequence f609p;

    /* renamed from: q, reason: collision with root package name */
    Message f610q;

    /* renamed from: r, reason: collision with root package name */
    private Drawable f611r;

    /* renamed from: s, reason: collision with root package name */
    Button f612s;

    /* renamed from: t, reason: collision with root package name */
    private CharSequence f613t;

    /* renamed from: u, reason: collision with root package name */
    Message f614u;

    /* renamed from: v, reason: collision with root package name */
    private Drawable f615v;

    /* renamed from: w, reason: collision with root package name */
    Button f616w;

    /* renamed from: x, reason: collision with root package name */
    private CharSequence f617x;

    /* renamed from: y, reason: collision with root package name */
    Message f618y;

    /* renamed from: z, reason: collision with root package name */
    private Drawable f619z;

    /* renamed from: n, reason: collision with root package name */
    private boolean f607n = false;
    private int B = 0;
    int I = -1;
    private int Q = 0;
    private final View.OnClickListener S = new a();

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class AlertParams {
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
        public AdapterView.OnItemSelectedListener N;
        public OnPrepareListViewListener O;

        /* renamed from: a, reason: collision with root package name */
        public final Context f620a;

        /* renamed from: b, reason: collision with root package name */
        public final LayoutInflater f621b;

        /* renamed from: d, reason: collision with root package name */
        public Drawable f623d;

        /* renamed from: f, reason: collision with root package name */
        public CharSequence f625f;

        /* renamed from: g, reason: collision with root package name */
        public View f626g;

        /* renamed from: h, reason: collision with root package name */
        public CharSequence f627h;

        /* renamed from: i, reason: collision with root package name */
        public CharSequence f628i;

        /* renamed from: j, reason: collision with root package name */
        public Drawable f629j;

        /* renamed from: k, reason: collision with root package name */
        public DialogInterface.OnClickListener f630k;

        /* renamed from: l, reason: collision with root package name */
        public CharSequence f631l;

        /* renamed from: m, reason: collision with root package name */
        public Drawable f632m;

        /* renamed from: n, reason: collision with root package name */
        public DialogInterface.OnClickListener f633n;

        /* renamed from: o, reason: collision with root package name */
        public CharSequence f634o;

        /* renamed from: p, reason: collision with root package name */
        public Drawable f635p;

        /* renamed from: q, reason: collision with root package name */
        public DialogInterface.OnClickListener f636q;

        /* renamed from: s, reason: collision with root package name */
        public DialogInterface.OnCancelListener f638s;

        /* renamed from: t, reason: collision with root package name */
        public DialogInterface.OnDismissListener f639t;

        /* renamed from: u, reason: collision with root package name */
        public DialogInterface.OnKeyListener f640u;

        /* renamed from: v, reason: collision with root package name */
        public CharSequence[] f641v;

        /* renamed from: w, reason: collision with root package name */
        public ListAdapter f642w;

        /* renamed from: x, reason: collision with root package name */
        public DialogInterface.OnClickListener f643x;

        /* renamed from: y, reason: collision with root package name */
        public int f644y;

        /* renamed from: z, reason: collision with root package name */
        public View f645z;

        /* renamed from: c, reason: collision with root package name */
        public int f622c = 0;

        /* renamed from: e, reason: collision with root package name */
        public int f624e = 0;
        public boolean E = false;
        public int I = -1;
        public boolean P = true;

        /* renamed from: r, reason: collision with root package name */
        public boolean f637r = true;

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        public interface OnPrepareListViewListener {
            void a(ListView listView);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        public class a extends ArrayAdapter {

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ RecycleListView f646b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Context context, int i6, int i7, CharSequence[] charSequenceArr, RecycleListView recycleListView) {
                super(context, i6, i7, charSequenceArr);
                this.f646b = recycleListView;
            }

            @Override // android.widget.ArrayAdapter, android.widget.Adapter
            public View getView(int i6, View view, ViewGroup viewGroup) {
                View view2 = super.getView(i6, view, viewGroup);
                boolean[] zArr = AlertParams.this.F;
                if (zArr != null && zArr[i6]) {
                    this.f646b.setItemChecked(i6, true);
                }
                return view2;
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        public class b extends CursorAdapter {

            /* renamed from: b, reason: collision with root package name */
            private final int f648b;

            /* renamed from: e, reason: collision with root package name */
            private final int f649e;

            /* renamed from: f, reason: collision with root package name */
            final /* synthetic */ RecycleListView f650f;

            /* renamed from: g, reason: collision with root package name */
            final /* synthetic */ AlertController f651g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(Context context, Cursor cursor, boolean z6, RecycleListView recycleListView, AlertController alertController) {
                super(context, cursor, z6);
                this.f650f = recycleListView;
                this.f651g = alertController;
                Cursor cursor2 = getCursor();
                this.f648b = cursor2.getColumnIndexOrThrow(AlertParams.this.L);
                this.f649e = cursor2.getColumnIndexOrThrow(AlertParams.this.M);
            }

            @Override // android.widget.CursorAdapter
            public void bindView(View view, Context context, Cursor cursor) {
                ((CheckedTextView) view.findViewById(R.id.text1)).setText(cursor.getString(this.f648b));
                RecycleListView recycleListView = this.f650f;
                int position = cursor.getPosition();
                boolean z6 = true;
                if (cursor.getInt(this.f649e) != 1) {
                    z6 = false;
                }
                recycleListView.setItemChecked(position, z6);
            }

            @Override // android.widget.CursorAdapter
            public View newView(Context context, Cursor cursor, ViewGroup viewGroup) {
                return AlertParams.this.f621b.inflate(this.f651g.M, viewGroup, false);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        public class c implements AdapterView.OnItemClickListener {

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ AlertController f653b;

            c(AlertController alertController) {
                this.f653b = alertController;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView adapterView, View view, int i6, long j6) {
                AlertParams.this.f643x.onClick(this.f653b.f595b, i6);
                if (!AlertParams.this.H) {
                    this.f653b.f595b.dismiss();
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        public class d implements AdapterView.OnItemClickListener {

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ RecycleListView f655b;

            /* renamed from: e, reason: collision with root package name */
            final /* synthetic */ AlertController f656e;

            d(RecycleListView recycleListView, AlertController alertController) {
                this.f655b = recycleListView;
                this.f656e = alertController;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView adapterView, View view, int i6, long j6) {
                boolean[] zArr = AlertParams.this.F;
                if (zArr != null) {
                    zArr[i6] = this.f655b.isItemChecked(i6);
                }
                AlertParams.this.J.onClick(this.f656e.f595b, i6, this.f655b.isItemChecked(i6));
            }
        }

        public AlertParams(Context context) {
            this.f620a = context;
            this.f621b = (LayoutInflater) context.getSystemService("layout_inflater");
        }

        private void b(AlertController alertController) {
            AlertParams alertParams;
            AlertController alertController2;
            int i6;
            ListAdapter listAdapter;
            RecycleListView recycleListView = (RecycleListView) this.f621b.inflate(alertController.L, (ViewGroup) null);
            if (this.G) {
                if (this.K == null) {
                    alertParams = this;
                    listAdapter = new a(this.f620a, alertController.M, R.id.text1, this.f641v, recycleListView);
                    recycleListView = recycleListView;
                    alertController2 = alertController;
                } else {
                    alertParams = this;
                    alertController2 = alertController;
                    listAdapter = new b(alertParams.f620a, alertParams.K, false, recycleListView, alertController2);
                }
            } else {
                alertParams = this;
                alertController2 = alertController;
                if (alertParams.H) {
                    i6 = alertController2.N;
                } else {
                    i6 = alertController2.O;
                }
                int i7 = i6;
                if (alertParams.K != null) {
                    listAdapter = new SimpleCursorAdapter(alertParams.f620a, i7, alertParams.K, new String[]{alertParams.L}, new int[]{R.id.text1});
                } else {
                    listAdapter = alertParams.f642w;
                    if (listAdapter == null) {
                        listAdapter = new c(alertParams.f620a, i7, R.id.text1, alertParams.f641v);
                    }
                }
            }
            OnPrepareListViewListener onPrepareListViewListener = alertParams.O;
            if (onPrepareListViewListener != null) {
                onPrepareListViewListener.a(recycleListView);
            }
            alertController2.H = listAdapter;
            alertController2.I = alertParams.I;
            if (alertParams.f643x != null) {
                recycleListView.setOnItemClickListener(new c(alertController2));
            } else if (alertParams.J != null) {
                recycleListView.setOnItemClickListener(new d(recycleListView, alertController2));
            }
            AdapterView.OnItemSelectedListener onItemSelectedListener = alertParams.N;
            if (onItemSelectedListener != null) {
                recycleListView.setOnItemSelectedListener(onItemSelectedListener);
            }
            if (alertParams.H) {
                recycleListView.setChoiceMode(1);
            } else if (alertParams.G) {
                recycleListView.setChoiceMode(2);
            }
            alertController2.f600g = recycleListView;
        }

        public void a(AlertController alertController) {
            AlertController alertController2;
            View view = this.f626g;
            if (view != null) {
                alertController.k(view);
            } else {
                CharSequence charSequence = this.f625f;
                if (charSequence != null) {
                    alertController.p(charSequence);
                }
                Drawable drawable = this.f623d;
                if (drawable != null) {
                    alertController.m(drawable);
                }
                int i6 = this.f622c;
                if (i6 != 0) {
                    alertController.l(i6);
                }
                int i7 = this.f624e;
                if (i7 != 0) {
                    alertController.l(alertController.c(i7));
                }
            }
            CharSequence charSequence2 = this.f627h;
            if (charSequence2 != null) {
                alertController.n(charSequence2);
            }
            CharSequence charSequence3 = this.f628i;
            if (charSequence3 == null && this.f629j == null) {
                alertController2 = alertController;
            } else {
                alertController.j(-1, charSequence3, this.f630k, null, this.f629j);
                alertController2 = alertController;
            }
            CharSequence charSequence4 = this.f631l;
            if (charSequence4 != null || this.f632m != null) {
                alertController2.j(-2, charSequence4, this.f633n, null, this.f632m);
            }
            CharSequence charSequence5 = this.f634o;
            if (charSequence5 != null || this.f635p != null) {
                alertController2.j(-3, charSequence5, this.f636q, null, this.f635p);
            }
            if (this.f641v != null || this.K != null || this.f642w != null) {
                b(alertController2);
            }
            View view2 = this.f645z;
            if (view2 != null) {
                if (this.E) {
                    alertController2.s(view2, this.A, this.B, this.C, this.D);
                    return;
                } else {
                    alertController2.r(view2);
                    return;
                }
            }
            int i8 = this.f644y;
            if (i8 != 0) {
                alertController2.q(i8);
            }
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class RecycleListView extends ListView {

        /* renamed from: b, reason: collision with root package name */
        private final int f658b;

        /* renamed from: e, reason: collision with root package name */
        private final int f659e;

        public RecycleListView(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, c.j.f5573c2);
            this.f659e = obtainStyledAttributes.getDimensionPixelOffset(c.j.f5578d2, -1);
            this.f658b = obtainStyledAttributes.getDimensionPixelOffset(c.j.f5583e2, -1);
        }

        public void a(boolean z6, boolean z7) {
            int i6;
            int i7;
            if (z7 && z6) {
                return;
            }
            int paddingLeft = getPaddingLeft();
            if (z6) {
                i6 = getPaddingTop();
            } else {
                i6 = this.f658b;
            }
            int paddingRight = getPaddingRight();
            if (z7) {
                i7 = getPaddingBottom();
            } else {
                i7 = this.f659e;
            }
            setPadding(paddingLeft, i6, paddingRight, i7);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Message message;
            Message message2;
            Message message3;
            Message message4;
            AlertController alertController = AlertController.this;
            if (view == alertController.f608o && (message4 = alertController.f610q) != null) {
                message = Message.obtain(message4);
            } else if (view == alertController.f612s && (message3 = alertController.f614u) != null) {
                message = Message.obtain(message3);
            } else if (view == alertController.f616w && (message2 = alertController.f618y) != null) {
                message = Message.obtain(message2);
            } else {
                message = null;
            }
            if (message != null) {
                message.sendToTarget();
            }
            AlertController alertController2 = AlertController.this;
            alertController2.R.obtainMessage(1, alertController2.f595b).sendToTarget();
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private static final class b extends Handler {

        /* renamed from: a, reason: collision with root package name */
        private WeakReference f661a;

        public b(DialogInterface dialogInterface) {
            this.f661a = new WeakReference(dialogInterface);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i6 = message.what;
            if (i6 != -3 && i6 != -2 && i6 != -1) {
                if (i6 != 1) {
                    return;
                }
                ((DialogInterface) message.obj).dismiss();
                return;
            }
            ((DialogInterface.OnClickListener) message.obj).onClick((DialogInterface) this.f661a.get(), message.what);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class c extends ArrayAdapter {
        public c(Context context, int i6, int i7, CharSequence[] charSequenceArr) {
            super(context, i6, i7, charSequenceArr);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public long getItemId(int i6) {
            return i6;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public boolean hasStableIds() {
            return true;
        }
    }

    public AlertController(Context context, j jVar, Window window) {
        this.f594a = context;
        this.f595b = jVar;
        this.f596c = window;
        this.R = new b(jVar);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(null, c.j.F, c.a.f5434k, 0);
        this.J = obtainStyledAttributes.getResourceId(c.j.G, 0);
        this.K = obtainStyledAttributes.getResourceId(c.j.I, 0);
        this.L = obtainStyledAttributes.getResourceId(c.j.K, 0);
        this.M = obtainStyledAttributes.getResourceId(c.j.L, 0);
        this.N = obtainStyledAttributes.getResourceId(c.j.N, 0);
        this.O = obtainStyledAttributes.getResourceId(c.j.J, 0);
        this.P = obtainStyledAttributes.getBoolean(c.j.M, true);
        this.f597d = obtainStyledAttributes.getDimensionPixelSize(c.j.H, 0);
        obtainStyledAttributes.recycle();
        jVar.h(1);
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

    private ViewGroup h(View view, View view2) {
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

    private int i() {
        int i6 = this.K;
        if (i6 == 0) {
            return this.J;
        }
        if (this.Q == 1) {
            return i6;
        }
        return this.J;
    }

    private void o(ViewGroup viewGroup, View view, int i6, int i7) {
        View findViewById = this.f596c.findViewById(c.f.f5519v);
        View findViewById2 = this.f596c.findViewById(c.f.f5518u);
        ViewCompat.F0(view, i6, i7);
        if (findViewById != null) {
            viewGroup.removeView(findViewById);
        }
        if (findViewById2 != null) {
            viewGroup.removeView(findViewById2);
        }
    }

    private void t(ViewGroup viewGroup) {
        int i6;
        Button button = (Button) viewGroup.findViewById(R.id.button1);
        this.f608o = button;
        button.setOnClickListener(this.S);
        if (TextUtils.isEmpty(this.f609p) && this.f611r == null) {
            this.f608o.setVisibility(8);
            i6 = 0;
        } else {
            this.f608o.setText(this.f609p);
            Drawable drawable = this.f611r;
            if (drawable != null) {
                int i7 = this.f597d;
                drawable.setBounds(0, 0, i7, i7);
                this.f608o.setCompoundDrawables(this.f611r, null, null, null);
            }
            this.f608o.setVisibility(0);
            i6 = 1;
        }
        Button button2 = (Button) viewGroup.findViewById(R.id.button2);
        this.f612s = button2;
        button2.setOnClickListener(this.S);
        if (TextUtils.isEmpty(this.f613t) && this.f615v == null) {
            this.f612s.setVisibility(8);
        } else {
            this.f612s.setText(this.f613t);
            Drawable drawable2 = this.f615v;
            if (drawable2 != null) {
                int i8 = this.f597d;
                drawable2.setBounds(0, 0, i8, i8);
                this.f612s.setCompoundDrawables(this.f615v, null, null, null);
            }
            this.f612s.setVisibility(0);
            i6 |= 2;
        }
        Button button3 = (Button) viewGroup.findViewById(R.id.button3);
        this.f616w = button3;
        button3.setOnClickListener(this.S);
        if (TextUtils.isEmpty(this.f617x) && this.f619z == null) {
            this.f616w.setVisibility(8);
        } else {
            this.f616w.setText(this.f617x);
            Drawable drawable3 = this.f619z;
            if (drawable3 != null) {
                int i9 = this.f597d;
                drawable3.setBounds(0, 0, i9, i9);
                this.f616w.setCompoundDrawables(this.f619z, null, null, null);
            }
            this.f616w.setVisibility(0);
            i6 |= 4;
        }
        if (y(this.f594a)) {
            if (i6 == 1) {
                b(this.f608o);
            } else if (i6 == 2) {
                b(this.f612s);
            } else if (i6 == 4) {
                b(this.f616w);
            }
        }
        if (i6 != 0) {
            return;
        }
        viewGroup.setVisibility(8);
    }

    private void u(ViewGroup viewGroup) {
        NestedScrollView nestedScrollView = (NestedScrollView) this.f596c.findViewById(c.f.f5520w);
        this.A = nestedScrollView;
        nestedScrollView.setFocusable(false);
        this.A.setNestedScrollingEnabled(false);
        TextView textView = (TextView) viewGroup.findViewById(R.id.message);
        this.F = textView;
        if (textView == null) {
            return;
        }
        CharSequence charSequence = this.f599f;
        if (charSequence != null) {
            textView.setText(charSequence);
            return;
        }
        textView.setVisibility(8);
        this.A.removeView(this.F);
        if (this.f600g != null) {
            ViewGroup viewGroup2 = (ViewGroup) this.A.getParent();
            int indexOfChild = viewGroup2.indexOfChild(this.A);
            viewGroup2.removeViewAt(indexOfChild);
            viewGroup2.addView(this.f600g, indexOfChild, new ViewGroup.LayoutParams(-1, -1));
            return;
        }
        viewGroup.setVisibility(8);
    }

    private void v(ViewGroup viewGroup) {
        View view = this.f601h;
        boolean z6 = false;
        if (view == null) {
            if (this.f602i != 0) {
                view = LayoutInflater.from(this.f594a).inflate(this.f602i, viewGroup, false);
            } else {
                view = null;
            }
        }
        if (view != null) {
            z6 = true;
        }
        if (!z6 || !a(view)) {
            this.f596c.setFlags(131072, 131072);
        }
        if (z6) {
            FrameLayout frameLayout = (FrameLayout) this.f596c.findViewById(c.f.f5511n);
            frameLayout.addView(view, new ViewGroup.LayoutParams(-1, -1));
            if (this.f607n) {
                frameLayout.setPadding(this.f603j, this.f604k, this.f605l, this.f606m);
            }
            if (this.f600g != null) {
                ((LinearLayout.LayoutParams) ((LinearLayoutCompat.a) viewGroup.getLayoutParams())).weight = 0.0f;
                return;
            }
            return;
        }
        viewGroup.setVisibility(8);
    }

    private void w(ViewGroup viewGroup) {
        if (this.G != null) {
            viewGroup.addView(this.G, 0, new ViewGroup.LayoutParams(-1, -2));
            this.f596c.findViewById(c.f.O).setVisibility(8);
            return;
        }
        this.D = (ImageView) this.f596c.findViewById(R.id.icon);
        if (!TextUtils.isEmpty(this.f598e) && this.P) {
            TextView textView = (TextView) this.f596c.findViewById(c.f.f5507j);
            this.E = textView;
            textView.setText(this.f598e);
            int i6 = this.B;
            if (i6 != 0) {
                this.D.setImageResource(i6);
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
        this.f596c.findViewById(c.f.O).setVisibility(8);
        this.D.setVisibility(8);
        viewGroup.setVisibility(8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void x() {
        boolean z6;
        boolean z7;
        boolean z8;
        View findViewById;
        ListAdapter listAdapter;
        View findViewById2;
        View findViewById3;
        View findViewById4 = this.f596c.findViewById(c.f.f5517t);
        int i6 = c.f.P;
        View findViewById5 = findViewById4.findViewById(i6);
        int i7 = c.f.f5510m;
        View findViewById6 = findViewById4.findViewById(i7);
        int i8 = c.f.f5508k;
        View findViewById7 = findViewById4.findViewById(i8);
        ViewGroup viewGroup = (ViewGroup) findViewById4.findViewById(c.f.f5512o);
        v(viewGroup);
        View findViewById8 = viewGroup.findViewById(i6);
        View findViewById9 = viewGroup.findViewById(i7);
        View findViewById10 = viewGroup.findViewById(i8);
        ViewGroup h6 = h(findViewById8, findViewById5);
        ViewGroup h7 = h(findViewById9, findViewById6);
        ViewGroup h8 = h(findViewById10, findViewById7);
        u(h7);
        t(h8);
        w(h6);
        int i9 = 0;
        if (viewGroup.getVisibility() != 8) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (h6 != null && h6.getVisibility() != 8) {
            z7 = 1;
        } else {
            z7 = 0;
        }
        if (h8 != null && h8.getVisibility() != 8) {
            z8 = true;
        } else {
            z8 = false;
        }
        if (!z8 && h7 != null && (findViewById3 = h7.findViewById(c.f.K)) != null) {
            findViewById3.setVisibility(0);
        }
        if (z7 != 0) {
            NestedScrollView nestedScrollView = this.A;
            if (nestedScrollView != null) {
                nestedScrollView.setClipToPadding(true);
            }
            if (this.f599f == null && this.f600g == null) {
                findViewById2 = null;
            } else {
                findViewById2 = h6.findViewById(c.f.N);
            }
            if (findViewById2 != null) {
                findViewById2.setVisibility(0);
            }
        } else if (h7 != null && (findViewById = h7.findViewById(c.f.L)) != null) {
            findViewById.setVisibility(0);
        }
        ListView listView = this.f600g;
        if (listView instanceof RecycleListView) {
            ((RecycleListView) listView).a(z7, z8);
        }
        if (!z6) {
            View view = this.f600g;
            if (view == null) {
                view = this.A;
            }
            if (view != null) {
                if (z8) {
                    i9 = 2;
                }
                o(h7, view, z7 | i9, 3);
            }
        }
        ListView listView2 = this.f600g;
        if (listView2 != null && (listAdapter = this.H) != null) {
            listView2.setAdapter(listAdapter);
            int i10 = this.I;
            if (i10 > -1) {
                listView2.setItemChecked(i10, true);
                listView2.setSelection(i10);
            }
        }
    }

    private static boolean y(Context context) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(c.a.f5433j, typedValue, true);
        if (typedValue.data != 0) {
            return true;
        }
        return false;
    }

    public int c(int i6) {
        TypedValue typedValue = new TypedValue();
        this.f594a.getTheme().resolveAttribute(i6, typedValue, true);
        return typedValue.resourceId;
    }

    public ListView d() {
        return this.f600g;
    }

    public void e() {
        this.f595b.setContentView(i());
        x();
    }

    public boolean f(int i6, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.A;
        if (nestedScrollView != null && nestedScrollView.s(keyEvent)) {
            return true;
        }
        return false;
    }

    public boolean g(int i6, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.A;
        if (nestedScrollView != null && nestedScrollView.s(keyEvent)) {
            return true;
        }
        return false;
    }

    public void j(int i6, CharSequence charSequence, DialogInterface.OnClickListener onClickListener, Message message, Drawable drawable) {
        if (message == null && onClickListener != null) {
            message = this.R.obtainMessage(i6, onClickListener);
        }
        if (i6 != -3) {
            if (i6 != -2) {
                if (i6 == -1) {
                    this.f609p = charSequence;
                    this.f610q = message;
                    this.f611r = drawable;
                    return;
                }
                throw new IllegalArgumentException("Button does not exist");
            }
            this.f613t = charSequence;
            this.f614u = message;
            this.f615v = drawable;
            return;
        }
        this.f617x = charSequence;
        this.f618y = message;
        this.f619z = drawable;
    }

    public void k(View view) {
        this.G = view;
    }

    public void l(int i6) {
        this.C = null;
        this.B = i6;
        ImageView imageView = this.D;
        if (imageView != null) {
            if (i6 != 0) {
                imageView.setVisibility(0);
                this.D.setImageResource(this.B);
            } else {
                imageView.setVisibility(8);
            }
        }
    }

    public void m(Drawable drawable) {
        this.C = drawable;
        this.B = 0;
        ImageView imageView = this.D;
        if (imageView != null) {
            if (drawable != null) {
                imageView.setVisibility(0);
                this.D.setImageDrawable(drawable);
            } else {
                imageView.setVisibility(8);
            }
        }
    }

    public void n(CharSequence charSequence) {
        this.f599f = charSequence;
        TextView textView = this.F;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public void p(CharSequence charSequence) {
        this.f598e = charSequence;
        TextView textView = this.E;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public void q(int i6) {
        this.f601h = null;
        this.f602i = i6;
        this.f607n = false;
    }

    public void r(View view) {
        this.f601h = view;
        this.f602i = 0;
        this.f607n = false;
    }

    public void s(View view, int i6, int i7, int i8, int i9) {
        this.f601h = view;
        this.f602i = 0;
        this.f607n = true;
        this.f603j = i6;
        this.f604k = i7;
        this.f605l = i8;
        this.f606m = i9;
    }
}
