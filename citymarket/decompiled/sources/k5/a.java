package k5;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.Gallery;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.SpinnerAdapter;
import android.widget.Toast;
import androidx.appcompat.widget.e1;
import androidx.core.view.v;
import com.genexus.android.core.activities.d0;
import com.genexus.android.core.controls.GxTextView;
import com.genexus.android.core.controls.g1;
import com.genexus.android.core.controls.j1;
import com.genexus.android.core.controls.y0;
import j5.l;
import j5.m;
import j5.n;
import j5.o;
import java.util.ArrayList;
import java.util.Iterator;
import k3.w;
import n5.p;
import p3.j;
import u3.g0;
import x2.v0;
import x3.h;

/* loaded from: classes.dex */
public class a extends LinearLayout implements y0, v0, g1 {

    /* renamed from: a, reason: collision with root package name */
    private Gallery f30136a;

    /* renamed from: b, reason: collision with root package name */
    private ImageView f30137b;

    /* renamed from: c, reason: collision with root package name */
    private GxTextView f30138c;

    /* renamed from: d, reason: collision with root package name */
    private GxTextView f30139d;

    /* renamed from: e, reason: collision with root package name */
    private ArrayList f30140e;

    /* renamed from: f, reason: collision with root package name */
    private ArrayList f30141f;

    /* renamed from: g, reason: collision with root package name */
    private ArrayList f30142g;

    /* renamed from: h, reason: collision with root package name */
    private ArrayList f30143h;

    /* renamed from: i, reason: collision with root package name */
    private int f30144i;

    /* renamed from: j, reason: collision with root package name */
    private f f30145j;

    /* renamed from: k, reason: collision with root package name */
    private k5.b f30146k;

    /* renamed from: l, reason: collision with root package name */
    private Context f30147l;

    /* renamed from: m, reason: collision with root package name */
    private e1 f30148m;

    /* renamed from: n, reason: collision with root package name */
    private final com.genexus.android.core.controls.grids.e f30149n;

    /* renamed from: o, reason: collision with root package name */
    private y0.a f30150o;

    /* renamed from: p, reason: collision with root package name */
    private j f30151p;

    /* renamed from: q, reason: collision with root package name */
    private final GestureDetector f30152q;

    /* renamed from: r, reason: collision with root package name */
    private AdapterView.OnItemSelectedListener f30153r;

    /* renamed from: s, reason: collision with root package name */
    private AdapterView.OnItemClickListener f30154s;

    /* renamed from: k5.a$a, reason: collision with other inner class name */
    class ViewOnTouchListenerC0241a implements View.OnTouchListener {
        ViewOnTouchListenerC0241a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            a.this.f30152q.onTouchEvent(motionEvent);
            return true;
        }
    }

    class b implements AdapterView.OnItemSelectedListener {
        b() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView adapterView, View view, int i10, long j10) {
            if (i10 >= a.this.f30140e.size() - 5) {
                a.this.f30150o.b();
            }
            a.this.P(i10, false);
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView adapterView) {
            if (a.this.f30140e.size() > 0) {
                a.this.P(0, false);
            }
        }
    }

    class c implements AdapterView.OnItemClickListener {
        c() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
            a.this.P(i10, false);
        }
    }

    private class d extends p.a {

        /* renamed from: b, reason: collision with root package name */
        private final String f30158b;

        /* renamed from: c, reason: collision with root package name */
        private final String f30159c;

        public d(String str, String str2) {
            this.f30158b = str;
            this.f30159c = str2;
        }

        @Override // n5.p.a
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public Intent d() {
            return a.this.O(this.f30159c, this.f30158b);
        }

        @Override // n5.p.a
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public void h(Intent intent) {
            a.this.f30148m.l(intent);
        }
    }

    private class e extends GestureDetector.SimpleOnGestureListener {
        private e() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
            Context context;
            int i10;
            Gallery gallery;
            int i11;
            if (Math.abs(motionEvent.getY() - motionEvent2.getY()) > 250.0f) {
                return false;
            }
            if (motionEvent.getX() - motionEvent2.getX() <= 120.0f || Math.abs(f10) <= 200.0f) {
                if (motionEvent2.getX() - motionEvent.getX() > 120.0f && Math.abs(f10) > 200.0f) {
                    if (a.this.f30144i > 0) {
                        gallery = a.this.f30136a;
                        i11 = a.this.f30144i - 1;
                        gallery.setSelection(i11);
                    } else {
                        context = a.this.f30147l;
                        i10 = n.f29614b;
                        Toast.makeText(context, i10, 1).show();
                    }
                }
            } else if (a.this.f30144i < a.this.f30140e.size() - 1) {
                gallery = a.this.f30136a;
                i11 = a.this.f30144i + 1;
                gallery.setSelection(i11);
            } else {
                context = a.this.f30147l;
                i10 = n.f29613a;
                Toast.makeText(context, i10, 1).show();
            }
            return false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            r3.b a10;
            if (a.this.f30150o == null || !h.c(a.this.f30144i, 0, a.this.f30140e.size() - 1) || (a10 = a.this.f30145j.a(a.this.f30144i)) == null) {
                return false;
            }
            return a.this.f30149n.J(a10);
        }

        /* synthetic */ e(a aVar, ViewOnTouchListenerC0241a viewOnTouchListenerC0241a) {
            this();
        }
    }

    public class f extends BaseAdapter {

        /* renamed from: a, reason: collision with root package name */
        private Context f30162a;

        /* renamed from: b, reason: collision with root package name */
        private int f30163b;

        /* renamed from: c, reason: collision with root package name */
        private r3.f f30164c;

        public f(Context context) {
            this.f30162a = context;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(o.T);
            this.f30163b = obtainStyledAttributes.getResourceId(o.U, 1);
            obtainStyledAttributes.recycle();
        }

        public r3.b a(int i10) {
            r3.f fVar = this.f30164c;
            if (fVar == null || fVar.size() <= i10) {
                return null;
            }
            return (r3.b) this.f30164c.get(i10);
        }

        public void b(r3.f fVar) {
            this.f30164c = fVar;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return a.this.f30140e.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i10) {
            return a.this.f30140e.get(i10);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i10) {
            return i10;
        }

        @Override // android.widget.Adapter
        public View getView(int i10, View view, ViewGroup viewGroup) {
            if (view != null) {
                return view;
            }
            ImageView imageView = new ImageView(this.f30162a);
            Rect j10 = a.this.f30146k.j();
            imageView.setLayoutParams(new Gallery.LayoutParams(j10.right, j10.bottom));
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
            imageView.setPadding(5, 5, 5, 5);
            imageView.setBackgroundResource(this.f30163b);
            g0.f34462g.m(a.this.f30147l, j1.a(imageView), (String) a.this.f30140e.get(i10), false, false);
            imageView.setAnimation(null);
            a.this.f30149n.k((r3.b) a.this.f30141f.get(i10));
            return imageView;
        }
    }

    public a(Context context, d5.c cVar, w wVar) {
        super(context);
        Context b10;
        this.f30140e = new ArrayList();
        this.f30141f = new ArrayList();
        this.f30142g = new ArrayList();
        this.f30143h = new ArrayList();
        this.f30144i = -1;
        this.f30153r = new b();
        this.f30154s = new c();
        k3.n nVar = (k3.n) wVar;
        this.f30147l = context;
        this.f30146k = new k5.b(getContext(), nVar);
        this.f30152q = new GestureDetector(context, new e(this, null));
        N(context);
        if (this.f30146k.l() && (b10 = c4.a.b((Activity) n5.d.a(Activity.class, this.f30147l))) != null) {
            this.f30148m = new e1(b10);
        }
        this.f30149n = new com.genexus.android.core.controls.grids.e(this, cVar, nVar);
    }

    private void N(Context context) {
        LayoutInflater.from(context).inflate(m.f29610b, (ViewGroup) this, true);
        Gallery gallery = (Gallery) findViewById(l.f29589a);
        this.f30136a = gallery;
        gallery.setCallbackDuringFling(false);
        this.f30138c = (GxTextView) findViewById(l.f29608t);
        this.f30139d = (GxTextView) findViewById(l.f29602n);
        ImageView imageView = (ImageView) findViewById(l.f29590b);
        this.f30137b = imageView;
        imageView.setOnTouchListener(new ViewOnTouchListenerC0241a());
        this.f30137b.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        this.f30137b.setPadding(15, 5, 15, 5);
        setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        Q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Intent O(String str, String str2) {
        return d0.a(getContext(), g0.f34462g.k(getContext(), str), "image/*", str2, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P(int i10, boolean z10) {
        if (this.f30144i != i10 || z10) {
            this.f30144i = i10;
            if (!h.c(i10, 0, this.f30140e.size() - 1)) {
                this.f30144i = -1;
                this.f30137b.setImageDrawable(null);
                this.f30138c.setText("");
                this.f30139d.setText("");
                return;
            }
            String str = (String) this.f30140e.get(i10);
            String str2 = (String) this.f30142g.get(i10);
            String str3 = (String) this.f30143h.get(i10);
            g0.f34462g.m(this.f30147l, j1.a(this.f30137b), str, false, false);
            this.f30138c.setText(str2);
            this.f30139d.setText(str3);
            if (this.f30148m != null) {
                p.f(new d(str2, str));
            }
        }
    }

    private void Q() {
        GxTextView gxTextView;
        GxTextView gxTextView2;
        j i10 = g0.f34475t.i("Attribute.Title");
        j i11 = g0.f34475t.i("Attribute.Subtitle");
        if (i10 != null && (gxTextView2 = this.f30138c) != null) {
            gxTextView2.setThemeClass(i10);
        }
        if (i11 == null || (gxTextView = this.f30139d) == null) {
            return;
        }
        gxTextView.setThemeClass(i11);
    }

    @Override // com.genexus.android.core.controls.g1
    public void A(j jVar) {
        this.f30149n.X(jVar);
        f fVar = this.f30145j;
        if (fVar != null) {
            fVar.notifyDataSetChanged();
        }
    }

    @Override // com.genexus.android.core.controls.y0
    public void c(d4.o oVar) {
        if (g0.f34473r.i(this.f30146k.i())) {
            String i10 = this.f30146k.i();
            String k10 = this.f30146k.k();
            String h10 = this.f30146k.h();
            this.f30140e.clear();
            this.f30141f.clear();
            this.f30142g.clear();
            this.f30143h.clear();
            Iterator<E> it = oVar.f().iterator();
            while (it.hasNext()) {
                r3.b bVar = (r3.b) it.next();
                this.f30140e.add(bVar.k(i10));
                this.f30141f.add(bVar);
                String str = "";
                String k11 = g0.f34473r.i(k10) ? bVar.k(k10) : "";
                if (g0.f34473r.i(h10)) {
                    str = bVar.k(h10);
                }
                this.f30142g.add(k11);
                this.f30143h.add(str);
            }
            if (this.f30145j == null) {
                f fVar = new f(this.f30147l);
                this.f30145j = fVar;
                this.f30136a.setAdapter((SpinnerAdapter) fVar);
            }
            this.f30145j.b(oVar.f());
            this.f30145j.notifyDataSetChanged();
            int a10 = h.a(this.f30144i, 0, this.f30140e.size() - 1);
            this.f30144i = a10;
            P(a10, true);
        }
    }

    @Override // com.genexus.android.core.controls.y0
    public void e(y0.a aVar) {
        this.f30150o = aVar;
        this.f30149n.V(aVar);
        this.f30136a.setOnItemClickListener(this.f30154s);
        this.f30136a.setOnItemSelectedListener(this.f30153r);
    }

    @Override // com.genexus.android.core.controls.g1
    public j getThemeClass() {
        return this.f30151p;
    }

    @Override // x2.v0
    public void j(Menu menu) {
        if (this.f30148m != null) {
            MenuItem add = menu.add("<share>");
            v.g(add, 2);
            v.a(add, this.f30148m);
        }
    }

    @Override // com.genexus.android.core.controls.g1
    public void setThemeClass(j jVar) {
        this.f30151p = jVar;
        A(jVar);
    }
}
