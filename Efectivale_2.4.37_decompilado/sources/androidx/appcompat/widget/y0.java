package androidx.appcompat.widget;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
class y0 {

    /* renamed from: a, reason: collision with root package name */
    private final Context f1658a;

    /* renamed from: b, reason: collision with root package name */
    private final View f1659b;

    /* renamed from: c, reason: collision with root package name */
    private final TextView f1660c;

    /* renamed from: d, reason: collision with root package name */
    private final WindowManager.LayoutParams f1661d;

    /* renamed from: e, reason: collision with root package name */
    private final Rect f1662e;

    /* renamed from: f, reason: collision with root package name */
    private final int[] f1663f;

    /* renamed from: g, reason: collision with root package name */
    private final int[] f1664g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public y0(Context context) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.f1661d = layoutParams;
        this.f1662e = new Rect();
        this.f1663f = new int[2];
        this.f1664g = new int[2];
        this.f1658a = context;
        View inflate = LayoutInflater.from(context).inflate(c.g.f5542s, (ViewGroup) null);
        this.f1659b = inflate;
        this.f1660c = (TextView) inflate.findViewById(c.f.f5516s);
        layoutParams.setTitle(getClass().getSimpleName());
        layoutParams.packageName = context.getPackageName();
        layoutParams.type = 1002;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.windowAnimations = c.i.f5556a;
        layoutParams.flags = 24;
    }

    private void a(View view, int i6, int i7, boolean z6, WindowManager.LayoutParams layoutParams) {
        int height;
        int i8;
        int i9;
        int i10;
        layoutParams.token = view.getApplicationWindowToken();
        int dimensionPixelOffset = this.f1658a.getResources().getDimensionPixelOffset(c.d.f5469k);
        if (view.getWidth() < dimensionPixelOffset) {
            i6 = view.getWidth() / 2;
        }
        if (view.getHeight() >= dimensionPixelOffset) {
            int dimensionPixelOffset2 = this.f1658a.getResources().getDimensionPixelOffset(c.d.f5468j);
            height = i7 + dimensionPixelOffset2;
            i8 = i7 - dimensionPixelOffset2;
        } else {
            height = view.getHeight();
            i8 = 0;
        }
        layoutParams.gravity = 49;
        Resources resources = this.f1658a.getResources();
        if (z6) {
            i9 = c.d.f5471m;
        } else {
            i9 = c.d.f5470l;
        }
        int dimensionPixelOffset3 = resources.getDimensionPixelOffset(i9);
        View b7 = b(view);
        if (b7 == null) {
            Log.e("TooltipPopup", "Cannot find app view");
            return;
        }
        b7.getWindowVisibleDisplayFrame(this.f1662e);
        Rect rect = this.f1662e;
        if (rect.left < 0 && rect.top < 0) {
            Resources resources2 = this.f1658a.getResources();
            int identifier = resources2.getIdentifier("status_bar_height", "dimen", "android");
            if (identifier != 0) {
                i10 = resources2.getDimensionPixelSize(identifier);
            } else {
                i10 = 0;
            }
            DisplayMetrics displayMetrics = resources2.getDisplayMetrics();
            this.f1662e.set(0, i10, displayMetrics.widthPixels, displayMetrics.heightPixels);
        }
        b7.getLocationOnScreen(this.f1664g);
        view.getLocationOnScreen(this.f1663f);
        int[] iArr = this.f1663f;
        int i11 = iArr[0];
        int[] iArr2 = this.f1664g;
        int i12 = i11 - iArr2[0];
        iArr[0] = i12;
        iArr[1] = iArr[1] - iArr2[1];
        layoutParams.x = (i12 + i6) - (b7.getWidth() / 2);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        this.f1659b.measure(makeMeasureSpec, makeMeasureSpec);
        int measuredHeight = this.f1659b.getMeasuredHeight();
        int i13 = this.f1663f[1];
        int i14 = ((i8 + i13) - dimensionPixelOffset3) - measuredHeight;
        int i15 = i13 + height + dimensionPixelOffset3;
        if (z6) {
            if (i14 >= 0) {
                layoutParams.y = i14;
                return;
            } else {
                layoutParams.y = i15;
                return;
            }
        }
        if (measuredHeight + i15 <= this.f1662e.height()) {
            layoutParams.y = i15;
        } else {
            layoutParams.y = i14;
        }
    }

    private static View b(View view) {
        View rootView = view.getRootView();
        ViewGroup.LayoutParams layoutParams = rootView.getLayoutParams();
        if (!(layoutParams instanceof WindowManager.LayoutParams) || ((WindowManager.LayoutParams) layoutParams).type != 2) {
            for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
                if (context instanceof Activity) {
                    return ((Activity) context).getWindow().getDecorView();
                }
            }
        }
        return rootView;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c() {
        if (!d()) {
            return;
        }
        ((WindowManager) this.f1658a.getSystemService("window")).removeView(this.f1659b);
    }

    boolean d() {
        if (this.f1659b.getParent() != null) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e(View view, int i6, int i7, boolean z6, CharSequence charSequence) {
        if (d()) {
            c();
        }
        this.f1660c.setText(charSequence);
        a(view, i6, i7, z6, this.f1661d);
        ((WindowManager) this.f1658a.getSystemService("window")).addView(this.f1659b, this.f1661d);
    }
}
