package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import com.citymarket.nuevaapp.R;
import p253q.d0;

/* JADX INFO: loaded from: classes.dex */
public class ListMenuItemView extends LinearLayout implements k.a, AbsListView.SelectionBoundsAdjuster {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public h f11031a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ImageView f11032b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public RadioButton f11033c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public TextView f11034d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CheckBox f11035e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public TextView f11036f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ImageView f11037g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ImageView f11038h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public LinearLayout f11039i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Drawable f11040j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f11041k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Context f11042l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f11043m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Drawable f11044n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f11045o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public LayoutInflater f11046p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f11047q;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.listMenuViewStyle);
    }

    public ListMenuItemView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet);
        d0 d0VarG = d0.g(getContext(), attributeSet, p142j.a.f30505s, i10, 0);
        this.f11040j = d0VarG.b(5);
        TypedArray typedArray = d0VarG.f34760b;
        this.f11041k = typedArray.getResourceId(1, -1);
        this.f11043m = typedArray.getBoolean(7, false);
        this.f11042l = context;
        this.f11044n = d0VarG.b(8);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{android.R.attr.divider}, R.attr.dropDownListViewStyle, 0);
        this.f11045o = typedArrayObtainStyledAttributes.hasValue(0);
        d0VarG.h();
        typedArrayObtainStyledAttributes.recycle();
    }

    private LayoutInflater getInflater() {
        if (this.f11046p == null) {
            this.f11046p = LayoutInflater.from(getContext());
        }
        return this.f11046p;
    }

    private void setSubMenuArrowVisible(boolean z10) {
        ImageView imageView = this.f11037g;
        if (imageView != null) {
            imageView.setVisibility(z10 ? 0 : 8);
        }
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public final void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.f11038h;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f11038h.getLayoutParams();
        rect.top = this.f11038h.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin + rect.top;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0037  */
    /* JADX WARN: Code duplicated, block: B:25:0x005a  */
    /* JADX WARN: Code duplicated, block: B:28:0x005e  */
    @Override // androidx.appcompat.view.menu.k.a
    public final void d(h hVar) {
        boolean z10;
        int i10;
        String string;
        boolean z11;
        this.f11031a = hVar;
        setVisibility(hVar.isVisible() ? 0 : 8);
        setTitle(hVar.f11143e);
        setCheckable(hVar.isCheckable());
        if (hVar.f11152n.o()) {
            if ((hVar.f11152n.n() ? hVar.f11148j : hVar.f11146h) != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        hVar.f11152n.n();
        if (z10) {
            h hVar2 = this.f11031a;
            if (hVar2.f11152n.o()) {
                if ((hVar2.f11152n.n() ? hVar2.f11148j : hVar2.f11146h) != 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
            } else {
                z11 = false;
            }
            i10 = z11 ? 0 : 8;
        }
        if (i10 == 0) {
            TextView textView = this.f11036f;
            h hVar3 = this.f11031a;
            char c10 = hVar3.f11152n.n() ? hVar3.f11148j : hVar3.f11146h;
            if (c10 == 0) {
                string = "";
            } else {
                f fVar = hVar3.f11152n;
                Resources resources = fVar.f11109a.getResources();
                StringBuilder sb2 = new StringBuilder();
                if (ViewConfiguration.get(fVar.f11109a).hasPermanentMenuKey()) {
                    sb2.append(resources.getString(R.string.abc_prepend_shortcut_label));
                }
                int i11 = fVar.n() ? hVar3.f11149k : hVar3.f11147i;
                h.c(i11, 65536, resources.getString(R.string.abc_menu_meta_shortcut_label), sb2);
                h.c(i11, 4096, resources.getString(R.string.abc_menu_ctrl_shortcut_label), sb2);
                h.c(i11, 2, resources.getString(R.string.abc_menu_alt_shortcut_label), sb2);
                h.c(i11, 1, resources.getString(R.string.abc_menu_shift_shortcut_label), sb2);
                h.c(i11, 4, resources.getString(R.string.abc_menu_sym_shortcut_label), sb2);
                h.c(i11, 8, resources.getString(R.string.abc_menu_function_shortcut_label), sb2);
                if (c10 == '\b') {
                    sb2.append(resources.getString(R.string.abc_menu_delete_shortcut_label));
                } else if (c10 == '\n') {
                    sb2.append(resources.getString(R.string.abc_menu_enter_shortcut_label));
                } else if (c10 != ' ') {
                    sb2.append(c10);
                } else {
                    sb2.append(resources.getString(R.string.abc_menu_space_shortcut_label));
                }
                string = sb2.toString();
            }
            textView.setText(string);
        }
        if (this.f11036f.getVisibility() != i10) {
            this.f11036f.setVisibility(i10);
        }
        setIcon(hVar.getIcon());
        setEnabled(hVar.isEnabled());
        setSubMenuArrowVisible(hVar.hasSubMenu());
        setContentDescription(hVar.f11155q);
    }

    @Override // androidx.appcompat.view.menu.k.a
    public h getItemData() {
        return this.f11031a;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        setBackground(this.f11040j);
        TextView textView = (TextView) findViewById(R.id.title);
        this.f11034d = textView;
        int i10 = this.f11041k;
        if (i10 != -1) {
            textView.setTextAppearance(this.f11042l, i10);
        }
        this.f11036f = (TextView) findViewById(R.id.shortcut);
        ImageView imageView = (ImageView) findViewById(R.id.submenuarrow);
        this.f11037g = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.f11044n);
        }
        this.f11038h = (ImageView) findViewById(R.id.group_divider);
        this.f11039i = (LinearLayout) findViewById(R.id.content);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        if (this.f11032b != null && this.f11043m) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f11032b.getLayoutParams();
            int i12 = layoutParams.height;
            if (i12 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i12;
            }
        }
        super.onMeasure(i10, i11);
    }

    public void setCheckable(boolean z10) {
        CompoundButton compoundButton;
        View view;
        if (!z10 && this.f11033c == null && this.f11035e == null) {
            return;
        }
        if ((this.f11031a.f11162x & 4) != 0) {
            if (this.f11033c == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
                this.f11033c = radioButton;
                LinearLayout linearLayout = this.f11039i;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.f11033c;
            view = this.f11035e;
        } else {
            if (this.f11035e == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
                this.f11035e = checkBox;
                LinearLayout linearLayout2 = this.f11039i;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.f11035e;
            view = this.f11033c;
        }
        if (z10) {
            compoundButton.setChecked(this.f11031a.isChecked());
            if (compoundButton.getVisibility() != 0) {
                compoundButton.setVisibility(0);
            }
            if (view == null || view.getVisibility() == 8) {
                return;
            }
            view.setVisibility(8);
            return;
        }
        CheckBox checkBox2 = this.f11035e;
        if (checkBox2 != null) {
            checkBox2.setVisibility(8);
        }
        RadioButton radioButton2 = this.f11033c;
        if (radioButton2 != null) {
            radioButton2.setVisibility(8);
        }
    }

    public void setChecked(boolean z10) {
        CompoundButton compoundButton;
        if ((this.f11031a.f11162x & 4) != 0) {
            if (this.f11033c == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
                this.f11033c = radioButton;
                LinearLayout linearLayout = this.f11039i;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.f11033c;
        } else {
            if (this.f11035e == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
                this.f11035e = checkBox;
                LinearLayout linearLayout2 = this.f11039i;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.f11035e;
        }
        compoundButton.setChecked(z10);
    }

    public void setForceShowIcon(boolean z10) {
        this.f11047q = z10;
        this.f11043m = z10;
    }

    public void setGroupDividerEnabled(boolean z10) {
        ImageView imageView = this.f11038h;
        if (imageView != null) {
            imageView.setVisibility((this.f11045o || !z10) ? 8 : 0);
        }
    }

    public void setIcon(Drawable drawable) {
        this.f11031a.f11152n.getClass();
        boolean z10 = this.f11047q;
        if (z10 || this.f11043m) {
            ImageView imageView = this.f11032b;
            if (imageView == null && drawable == null && !this.f11043m) {
                return;
            }
            if (imageView == null) {
                ImageView imageView2 = (ImageView) getInflater().inflate(R.layout.abc_list_menu_item_icon, (ViewGroup) this, false);
                this.f11032b = imageView2;
                LinearLayout linearLayout = this.f11039i;
                if (linearLayout != null) {
                    linearLayout.addView(imageView2, 0);
                } else {
                    addView(imageView2, 0);
                }
            }
            if (drawable == null && !this.f11043m) {
                this.f11032b.setVisibility(8);
                return;
            }
            ImageView imageView3 = this.f11032b;
            if (!z10) {
                drawable = null;
            }
            imageView3.setImageDrawable(drawable);
            if (this.f11032b.getVisibility() != 0) {
                this.f11032b.setVisibility(0);
            }
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (charSequence == null) {
            if (this.f11034d.getVisibility() != 8) {
                this.f11034d.setVisibility(8);
            }
        } else {
            this.f11034d.setText(charSequence);
            if (this.f11034d.getVisibility() != 0) {
                this.f11034d.setVisibility(0);
            }
        }
    }
}
