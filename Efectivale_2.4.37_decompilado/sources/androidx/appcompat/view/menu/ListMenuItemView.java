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
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.menu.MenuView;
import androidx.appcompat.widget.p0;
import androidx.core.view.ViewCompat;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@RestrictTo
/* loaded from: classes.dex */
public class ListMenuItemView extends LinearLayout implements MenuView.ItemView, AbsListView.SelectionBoundsAdjuster {

    /* renamed from: b, reason: collision with root package name */
    private g f959b;

    /* renamed from: e, reason: collision with root package name */
    private ImageView f960e;

    /* renamed from: f, reason: collision with root package name */
    private RadioButton f961f;

    /* renamed from: g, reason: collision with root package name */
    private TextView f962g;

    /* renamed from: h, reason: collision with root package name */
    private CheckBox f963h;

    /* renamed from: i, reason: collision with root package name */
    private TextView f964i;

    /* renamed from: j, reason: collision with root package name */
    private ImageView f965j;

    /* renamed from: k, reason: collision with root package name */
    private ImageView f966k;

    /* renamed from: l, reason: collision with root package name */
    private LinearLayout f967l;

    /* renamed from: m, reason: collision with root package name */
    private Drawable f968m;

    /* renamed from: n, reason: collision with root package name */
    private int f969n;

    /* renamed from: o, reason: collision with root package name */
    private Context f970o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f971p;

    /* renamed from: q, reason: collision with root package name */
    private Drawable f972q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f973r;

    /* renamed from: s, reason: collision with root package name */
    private LayoutInflater f974s;

    /* renamed from: t, reason: collision with root package name */
    private boolean f975t;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, c.a.B);
    }

    private void a(View view) {
        b(view, -1);
    }

    private void b(View view, int i6) {
        LinearLayout linearLayout = this.f967l;
        if (linearLayout != null) {
            linearLayout.addView(view, i6);
        } else {
            addView(view, i6);
        }
    }

    private void e() {
        CheckBox checkBox = (CheckBox) getInflater().inflate(c.g.f5531h, (ViewGroup) this, false);
        this.f963h = checkBox;
        a(checkBox);
    }

    private void f() {
        ImageView imageView = (ImageView) getInflater().inflate(c.g.f5532i, (ViewGroup) this, false);
        this.f960e = imageView;
        b(imageView, 0);
    }

    private void g() {
        RadioButton radioButton = (RadioButton) getInflater().inflate(c.g.f5534k, (ViewGroup) this, false);
        this.f961f = radioButton;
        a(radioButton);
    }

    private LayoutInflater getInflater() {
        if (this.f974s == null) {
            this.f974s = LayoutInflater.from(getContext());
        }
        return this.f974s;
    }

    private void setSubMenuArrowVisible(boolean z6) {
        int i6;
        ImageView imageView = this.f965j;
        if (imageView != null) {
            if (z6) {
                i6 = 0;
            } else {
                i6 = 8;
            }
            imageView.setVisibility(i6);
        }
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.f966k;
        if (imageView != null && imageView.getVisibility() == 0) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f966k.getLayoutParams();
            rect.top += this.f966k.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
        }
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    public boolean c() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    public void d(g gVar, int i6) {
        int i7;
        this.f959b = gVar;
        if (gVar.isVisible()) {
            i7 = 0;
        } else {
            i7 = 8;
        }
        setVisibility(i7);
        setTitle(gVar.i(this));
        setCheckable(gVar.isCheckable());
        h(gVar.A(), gVar.g());
        setIcon(gVar.getIcon());
        setEnabled(gVar.isEnabled());
        setSubMenuArrowVisible(gVar.hasSubMenu());
        setContentDescription(gVar.getContentDescription());
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    public g getItemData() {
        return this.f959b;
    }

    public void h(boolean z6, char c7) {
        int i6;
        if (z6 && this.f959b.A()) {
            i6 = 0;
        } else {
            i6 = 8;
        }
        if (i6 == 0) {
            this.f964i.setText(this.f959b.h());
        }
        if (this.f964i.getVisibility() != i6) {
            this.f964i.setVisibility(i6);
        }
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        ViewCompat.t0(this, this.f968m);
        TextView textView = (TextView) findViewById(c.f.M);
        this.f962g = textView;
        int i6 = this.f969n;
        if (i6 != -1) {
            textView.setTextAppearance(this.f970o, i6);
        }
        this.f964i = (TextView) findViewById(c.f.F);
        ImageView imageView = (ImageView) findViewById(c.f.I);
        this.f965j = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.f972q);
        }
        this.f966k = (ImageView) findViewById(c.f.f5515r);
        this.f967l = (LinearLayout) findViewById(c.f.f5509l);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i6, int i7) {
        if (this.f960e != null && this.f971p) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f960e.getLayoutParams();
            int i8 = layoutParams.height;
            if (i8 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i8;
            }
        }
        super.onMeasure(i6, i7);
    }

    public void setCheckable(boolean z6) {
        CompoundButton compoundButton;
        View view;
        if (z6 || this.f961f != null || this.f963h != null) {
            if (this.f959b.m()) {
                if (this.f961f == null) {
                    g();
                }
                compoundButton = this.f961f;
                view = this.f963h;
            } else {
                if (this.f963h == null) {
                    e();
                }
                compoundButton = this.f963h;
                view = this.f961f;
            }
            if (z6) {
                compoundButton.setChecked(this.f959b.isChecked());
                if (compoundButton.getVisibility() != 0) {
                    compoundButton.setVisibility(0);
                }
                if (view != null && view.getVisibility() != 8) {
                    view.setVisibility(8);
                    return;
                }
                return;
            }
            CheckBox checkBox = this.f963h;
            if (checkBox != null) {
                checkBox.setVisibility(8);
            }
            RadioButton radioButton = this.f961f;
            if (radioButton != null) {
                radioButton.setVisibility(8);
            }
        }
    }

    public void setChecked(boolean z6) {
        CompoundButton compoundButton;
        if (this.f959b.m()) {
            if (this.f961f == null) {
                g();
            }
            compoundButton = this.f961f;
        } else {
            if (this.f963h == null) {
                e();
            }
            compoundButton = this.f963h;
        }
        compoundButton.setChecked(z6);
    }

    public void setForceShowIcon(boolean z6) {
        this.f975t = z6;
        this.f971p = z6;
    }

    public void setGroupDividerEnabled(boolean z6) {
        int i6;
        ImageView imageView = this.f966k;
        if (imageView != null) {
            if (!this.f973r && z6) {
                i6 = 0;
            } else {
                i6 = 8;
            }
            imageView.setVisibility(i6);
        }
    }

    public void setIcon(Drawable drawable) {
        boolean z6;
        if (!this.f959b.z() && !this.f975t) {
            z6 = false;
        } else {
            z6 = true;
        }
        if (z6 || this.f971p) {
            ImageView imageView = this.f960e;
            if (imageView != null || drawable != null || this.f971p) {
                if (imageView == null) {
                    f();
                }
                if (drawable == null && !this.f971p) {
                    this.f960e.setVisibility(8);
                    return;
                }
                ImageView imageView2 = this.f960e;
                if (!z6) {
                    drawable = null;
                }
                imageView2.setImageDrawable(drawable);
                if (this.f960e.getVisibility() != 0) {
                    this.f960e.setVisibility(0);
                }
            }
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (charSequence != null) {
            this.f962g.setText(charSequence);
            if (this.f962g.getVisibility() != 0) {
                this.f962g.setVisibility(0);
                return;
            }
            return;
        }
        if (this.f962g.getVisibility() != 8) {
            this.f962g.setVisibility(8);
        }
    }

    public ListMenuItemView(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet);
        p0 v6 = p0.v(getContext(), attributeSet, c.j.T1, i6, 0);
        this.f968m = v6.g(c.j.V1);
        this.f969n = v6.n(c.j.U1, -1);
        this.f971p = v6.a(c.j.W1, false);
        this.f970o = context;
        this.f972q = v6.g(c.j.X1);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{R.attr.divider}, c.a.f5448y, 0);
        this.f973r = obtainStyledAttributes.hasValue(0);
        v6.w();
        obtainStyledAttributes.recycle();
    }
}
