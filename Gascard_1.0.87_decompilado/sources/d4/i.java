package d4;

import O2.Q5;
import O3.y;
import W2.C0643b;
import W2.n;
import W2.o;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.TextView;
import b4.C0737c;
import b4.InterfaceC0735a;
import com.github.dart_lang.jni.R;
import com.google.maps.android.ui.RotationLayout;
import e4.C0925a;
import h4.C1037a;
import io.flutter.plugins.googlemaps.C1073f;
import io.flutter.plugins.googlemaps.C1081j;
import io.flutter.plugins.googlemaps.C1093u;
import j$.util.concurrent.ConcurrentHashMap;
import j4.C1364a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class i {

    /* renamed from: r, reason: collision with root package name */
    public static final int[] f7168r = {10, 20, 50, 100, 200, 500, 1000};

    /* renamed from: s, reason: collision with root package name */
    public static final DecelerateInterpolator f7169s = new DecelerateInterpolator();

    /* renamed from: a, reason: collision with root package name */
    public final io.sentry.internal.debugmeta.b f7170a;

    /* renamed from: b, reason: collision with root package name */
    public final y f7171b;

    /* renamed from: c, reason: collision with root package name */
    public final C0737c f7172c;

    /* renamed from: g, reason: collision with root package name */
    public final ShapeDrawable f7176g;

    /* renamed from: l, reason: collision with root package name */
    public Set f7180l;

    /* renamed from: n, reason: collision with root package name */
    public float f7182n;

    /* renamed from: p, reason: collision with root package name */
    public C1073f f7184p;

    /* renamed from: q, reason: collision with root package name */
    public C1081j f7185q;

    /* renamed from: f, reason: collision with root package name */
    public final ExecutorService f7175f = Executors.newSingleThreadExecutor();

    /* renamed from: h, reason: collision with root package name */
    public Set f7177h = Collections.newSetFromMap(new ConcurrentHashMap());

    /* renamed from: i, reason: collision with root package name */
    public final SparseArray f7178i = new SparseArray();
    public final d j = new d(0);

    /* renamed from: k, reason: collision with root package name */
    public final int f7179k = 4;

    /* renamed from: m, reason: collision with root package name */
    public final d f7181m = new d(0);

    /* renamed from: o, reason: collision with root package name */
    public final h f7183o = new h(this);

    /* renamed from: d, reason: collision with root package name */
    public final boolean f7173d = true;

    /* renamed from: e, reason: collision with root package name */
    public final long f7174e = 300;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, O3.y] */
    /* JADX WARN: Type inference failed for: r3v3, types: [android.widget.TextView, android.view.View, j4.b] */
    public i(Context context, io.sentry.internal.debugmeta.b bVar, C0737c c0737c) {
        this.f7170a = bVar;
        float f2 = context.getResources().getDisplayMetrics().density;
        ?? obj = new Object();
        obj.f3284H = context;
        C1364a c1364a = new C1364a(context);
        ViewGroup viewGroup = (ViewGroup) LayoutInflater.from(context).inflate(R.layout.amu_text_bubble, (ViewGroup) null);
        obj.f3285L = viewGroup;
        RotationLayout rotationLayout = (RotationLayout) viewGroup.getChildAt(0);
        obj.f3286M = rotationLayout;
        obj.f3287Q = (TextView) rotationLayout.findViewById(R.id.amu_text);
        c1364a.f11377c = -1;
        obj.I(c1364a);
        TextView textView = (TextView) obj.f3287Q;
        if (textView != null) {
            textView.setTextAppearance(context, R.style.amu_Bubble_TextAppearance_Dark);
        }
        this.f7171b = obj;
        ?? textView2 = new TextView(context);
        textView2.f11378H = 0;
        textView2.f11379L = 0;
        textView2.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        textView2.setId(R.id.amu_text);
        int i6 = (int) (12.0f * f2);
        textView2.setPadding(i6, i6, i6, i6);
        RotationLayout rotationLayout2 = (RotationLayout) obj.f3286M;
        rotationLayout2.removeAllViews();
        rotationLayout2.addView(textView2);
        View findViewById = rotationLayout2.findViewById(R.id.amu_text);
        TextView textView3 = findViewById instanceof TextView ? (TextView) findViewById : null;
        obj.f3287Q = textView3;
        if (textView3 != null) {
            textView3.setTextAppearance(context, R.style.amu_ClusterIcon_TextAppearance);
        }
        this.f7176g = new ShapeDrawable(new OvalShape());
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        shapeDrawable.getPaint().setColor(-2130706433);
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{shapeDrawable, this.f7176g});
        int i7 = (int) (f2 * 3.0f);
        layerDrawable.setLayerInset(1, i7, i7, i7, i7);
        obj.I(layerDrawable);
        this.f7172c = c0737c;
    }

    public static C1037a a(i iVar, ArrayList arrayList, C1037a c1037a) {
        C1037a c1037a2 = null;
        if (arrayList != null && !arrayList.isEmpty()) {
            int i6 = iVar.f7172c.f6254Q.f6443b.f6439b.f6433b;
            double d6 = i6 * i6;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C1037a c1037a3 = (C1037a) it.next();
                double d7 = c1037a3.f7677a - c1037a.f7677a;
                double d8 = c1037a3.f7678b - c1037a.f7678b;
                double d9 = (d8 * d8) + (d7 * d7);
                if (d9 < d6) {
                    c1037a2 = c1037a3;
                    d6 = d9;
                }
            }
        }
        return c1037a2;
    }

    public final C0643b b(InterfaceC0735a interfaceC0735a) {
        String str;
        int c6 = interfaceC0735a.c();
        int[] iArr = f7168r;
        if (c6 > iArr[0]) {
            int i6 = 0;
            while (true) {
                if (i6 < 6) {
                    int i7 = i6 + 1;
                    if (c6 < iArr[i7]) {
                        c6 = iArr[i6];
                        break;
                    }
                    i6 = i7;
                } else {
                    c6 = iArr[6];
                    break;
                }
            }
        }
        SparseArray sparseArray = this.f7178i;
        C0643b c0643b = (C0643b) sparseArray.get(c6);
        if (c0643b == null) {
            Paint paint = this.f7176g.getPaint();
            float min = 300.0f - Math.min(c6, 300.0f);
            paint.setColor(Color.HSVToColor(new float[]{((min * min) / 90000.0f) * 220.0f, 1.0f, 0.6f}));
            y yVar = this.f7171b;
            Context context = (Context) yVar.f3284H;
            TextView textView = (TextView) yVar.f3287Q;
            if (textView != null) {
                textView.setTextAppearance(context, R.style.amu_ClusterIcon_TextAppearance);
            }
            if (c6 < iArr[0]) {
                str = String.valueOf(c6);
            } else {
                str = c6 + "+";
            }
            TextView textView2 = (TextView) yVar.f3287Q;
            if (textView2 != null) {
                textView2.setText(str);
            }
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
            ViewGroup viewGroup = (ViewGroup) yVar.f3285L;
            viewGroup.measure(makeMeasureSpec, makeMeasureSpec);
            int measuredWidth = viewGroup.getMeasuredWidth();
            int measuredHeight = viewGroup.getMeasuredHeight();
            viewGroup.layout(0, 0, measuredWidth, measuredHeight);
            Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
            createBitmap.eraseColor(0);
            viewGroup.draw(new Canvas(createBitmap));
            C0643b b6 = Q5.b(createBitmap);
            sparseArray.put(c6, b6);
            return b6;
        }
        return c0643b;
    }

    public final void c() {
        C0737c c0737c = this.f7172c;
        C0925a c0925a = c0737c.f6252L;
        c0925a.f7358e = new a(this, 0);
        c0925a.f7356c = new a(this, 1);
        c0925a.f7357d = new a(this, 2);
        C0925a c0925a2 = c0737c.f6253M;
        c0925a2.f7358e = new a(this, 3);
        c0925a2.f7356c = new a(this, 1);
        c0925a2.f7357d = new a(this, 2);
    }

    public void d(C1093u c1093u, o oVar) {
        String str;
        o oVar2 = c1093u.f8269a;
        String str2 = oVar2.f4868L;
        if (str2 != null && (str = oVar2.f4869M) != null) {
            oVar.f4868L = str2;
            oVar.f4869M = str;
        } else if (str2 != null) {
            oVar.f4868L = str2;
        } else {
            String str3 = oVar2.f4869M;
            if (str3 != null) {
                oVar.f4868L = str3;
            }
        }
        c1093u.l();
        oVar.f4880g0 = c1093u.l().floatValue();
    }

    public void e(C1093u c1093u, n nVar) {
    }
}
