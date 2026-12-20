package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.appcompat.view.menu.n;
import androidx.appcompat.widget.k1;
import androidx.core.view.k0;

/* loaded from: classes.dex */
public class ListMenuItemView extends LinearLayout implements n.a, AbsListView.SelectionBoundsAdjuster {

    /* renamed from: a, reason: collision with root package name */
    private i f1297a;

    /* renamed from: b, reason: collision with root package name */
    private ImageView f1298b;

    /* renamed from: c, reason: collision with root package name */
    private RadioButton f1299c;

    /* renamed from: d, reason: collision with root package name */
    private TextView f1300d;

    /* renamed from: e, reason: collision with root package name */
    private CheckBox f1301e;

    /* renamed from: f, reason: collision with root package name */
    private TextView f1302f;

    /* renamed from: g, reason: collision with root package name */
    private ImageView f1303g;

    /* renamed from: h, reason: collision with root package name */
    private ImageView f1304h;

    /* renamed from: i, reason: collision with root package name */
    private LinearLayout f1305i;

    /* renamed from: j, reason: collision with root package name */
    private Drawable f1306j;

    /* renamed from: k, reason: collision with root package name */
    private int f1307k;

    /* renamed from: l, reason: collision with root package name */
    private Context f1308l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f1309m;

    /* renamed from: n, reason: collision with root package name */
    private Drawable f1310n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f1311o;

    /* renamed from: p, reason: collision with root package name */
    private LayoutInflater f1312p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f1313q;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, f.a.E);
    }

    private void a(View view) {
        b(view, -1);
    }

    private void b(View view, int i10) {
        LinearLayout linearLayout = this.f1305i;
        if (linearLayout != null) {
            linearLayout.addView(view, i10);
        } else {
            addView(view, i10);
        }
    }

    private void c() {
        CheckBox checkBox = (CheckBox) getInflater().inflate(f.g.f27561j, (ViewGroup) this, false);
        this.f1301e = checkBox;
        a(checkBox);
    }

    private void d() {
        ImageView imageView = (ImageView) getInflater().inflate(f.g.f27562k, (ViewGroup) this, false);
        this.f1298b = imageView;
        b(imageView, 0);
    }

    private void e() {
        RadioButton radioButton = (RadioButton) getInflater().inflate(f.g.f27564m, (ViewGroup) this, false);
        this.f1299c = radioButton;
        a(radioButton);
    }

    private LayoutInflater getInflater() {
        if (this.f1312p == null) {
            this.f1312p = LayoutInflater.from(getContext());
        }
        return this.f1312p;
    }

    private void setSubMenuArrowVisible(boolean z10) {
        ImageView imageView = this.f1303g;
        if (imageView != null) {
            imageView.setVisibility(z10 ? 0 : 8);
        }
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.f1304h;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f1304h.getLayoutParams();
        rect.top += this.f1304h.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    public void f(boolean z10, char c10) {
        int i10 = (z10 && this.f1297a.A()) ? 0 : 8;
        if (i10 == 0) {
            this.f1302f.setText(this.f1297a.h());
        }
        if (this.f1302f.getVisibility() != i10) {
            this.f1302f.setVisibility(i10);
        }
    }

    @Override // androidx.appcompat.view.menu.n.a
    public i getItemData() {
        return this.f1297a;
    }

    @Override // androidx.appcompat.view.menu.n.a
    public void initialize(i iVar, int i10) {
        this.f1297a = iVar;
        setVisibility(iVar.isVisible() ? 0 : 8);
        setTitle(iVar.i(this));
        setCheckable(iVar.isCheckable());
        f(iVar.A(), iVar.g());
        setIcon(iVar.getIcon());
        setEnabled(iVar.isEnabled());
        setSubMenuArrowVisible(iVar.hasSubMenu());
        setContentDescription(iVar.getContentDescription());
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        k0.w0(this, this.f1306j);
        TextView textView = (TextView) findViewById(f.f.S);
        this.f1300d = textView;
        int i10 = this.f1307k;
        if (i10 != -1) {
            textView.setTextAppearance(this.f1308l, i10);
        }
        this.f1302f = (TextView) findViewById(f.f.L);
        ImageView imageView = (ImageView) findViewById(f.f.O);
        this.f1303g = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.f1310n);
        }
        this.f1304h = (ImageView) findViewById(f.f.f27546u);
        this.f1305i = (LinearLayout) findViewById(f.f.f27538m);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        if (this.f1298b != null && this.f1309m) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f1298b.getLayoutParams();
            int i12 = layoutParams.height;
            if (i12 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i12;
            }
        }
        super.onMeasure(i10, i11);
    }

    @Override // androidx.appcompat.view.menu.n.a
    public boolean prefersCondensedTitle() {
        return false;
    }

    public void setCheckable(boolean z10) {
        CompoundButton compoundButton;
        View view;
        if (!z10 && this.f1299c == null && this.f1301e == null) {
            return;
        }
        if (this.f1297a.m()) {
            if (this.f1299c == null) {
                e();
            }
            compoundButton = this.f1299c;
            view = this.f1301e;
        } else {
            if (this.f1301e == null) {
                c();
            }
            compoundButton = this.f1301e;
            view = this.f1299c;
        }
        if (z10) {
            compoundButton.setChecked(this.f1297a.isChecked());
            if (compoundButton.getVisibility() != 0) {
                compoundButton.setVisibility(0);
            }
            if (view == null || view.getVisibility() == 8) {
                return;
            }
            view.setVisibility(8);
            return;
        }
        CheckBox checkBox = this.f1301e;
        if (checkBox != null) {
            checkBox.setVisibility(8);
        }
        RadioButton radioButton = this.f1299c;
        if (radioButton != null) {
            radioButton.setVisibility(8);
        }
    }

    public void setChecked(boolean z10) {
        CompoundButton compoundButton;
        if (this.f1297a.m()) {
            if (this.f1299c == null) {
                e();
            }
            compoundButton = this.f1299c;
        } else {
            if (this.f1301e == null) {
                c();
            }
            compoundButton = this.f1301e;
        }
        compoundButton.setChecked(z10);
    }

    public void setForceShowIcon(boolean z10) {
        this.f1313q = z10;
        this.f1309m = z10;
    }

    public void setGroupDividerEnabled(boolean z10) {
        ImageView imageView = this.f1304h;
        if (imageView != null) {
            imageView.setVisibility((this.f1311o || !z10) ? 8 : 0);
        }
    }

    public void setIcon(Drawable drawable) {
        boolean z10 = this.f1297a.z() || this.f1313q;
        if (z10 || this.f1309m) {
            ImageView imageView = this.f1298b;
            if (imageView == null && drawable == null && !this.f1309m) {
                return;
            }
            if (imageView == null) {
                d();
            }
            if (drawable == null && !this.f1309m) {
                this.f1298b.setVisibility(8);
                return;
            }
            ImageView imageView2 = this.f1298b;
            if (!z10) {
                drawable = null;
            }
            imageView2.setImageDrawable(drawable);
            if (this.f1298b.getVisibility() != 0) {
                this.f1298b.setVisibility(0);
            }
        }
    }

    public void setTitle(CharSequence charSequence) {
        int i10;
        TextView textView;
        if (charSequence != null) {
            this.f1300d.setText(charSequence);
            if (this.f1300d.getVisibility() == 0) {
                return;
            }
            textView = this.f1300d;
            i10 = 0;
        } else {
            i10 = 8;
            if (this.f1300d.getVisibility() == 8) {
                return;
            } else {
                textView = this.f1300d;
            }
        }
        textView.setVisibility(i10);
    }

    public ListMenuItemView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet);
        k1 v10 = k1.v(getContext(), attributeSet, f.j.f27619d2, i10, 0);
        this.f1306j = v10.g(f.j.f27630f2);
        this.f1307k = v10.n(f.j.f27625e2, -1);
        this.f1309m = v10.a(f.j.f27635g2, false);
        this.f1308l = context;
        this.f1310n = v10.g(f.j.f27640h2);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{R.attr.divider}, f.a.A, 0);
        this.f1311o = obtainStyledAttributes.hasValue(0);
        v10.w();
        obtainStyledAttributes.recycle();
    }
}
