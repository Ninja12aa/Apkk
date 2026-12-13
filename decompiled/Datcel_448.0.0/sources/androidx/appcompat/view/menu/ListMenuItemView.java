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
import com.linn.datcel.R;
import j.AbstractC0847a;
import o4.C1035e;
import org.apache.tika.utils.StringUtils;
import p.l;
import p.n;
import p.y;

/* loaded from: classes.dex */
public class ListMenuItemView extends LinearLayout implements y, AbsListView.SelectionBoundsAdjuster {

    /* renamed from: A, reason: collision with root package name */
    public final Drawable f8565A;

    /* renamed from: B, reason: collision with root package name */
    public final boolean f8566B;

    /* renamed from: C, reason: collision with root package name */
    public LayoutInflater f8567C;

    /* renamed from: D, reason: collision with root package name */
    public boolean f8568D;

    /* renamed from: a, reason: collision with root package name */
    public n f8569a;

    /* renamed from: b, reason: collision with root package name */
    public ImageView f8570b;

    /* renamed from: c, reason: collision with root package name */
    public RadioButton f8571c;

    /* renamed from: d, reason: collision with root package name */
    public TextView f8572d;

    /* renamed from: e, reason: collision with root package name */
    public CheckBox f8573e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f8574f;

    /* renamed from: t, reason: collision with root package name */
    public ImageView f8575t;

    /* renamed from: u, reason: collision with root package name */
    public ImageView f8576u;

    /* renamed from: v, reason: collision with root package name */
    public LinearLayout f8577v;

    /* renamed from: w, reason: collision with root package name */
    public final Drawable f8578w;

    /* renamed from: x, reason: collision with root package name */
    public final int f8579x;

    /* renamed from: y, reason: collision with root package name */
    public final Context f8580y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f8581z;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C1035e z8 = C1035e.z(getContext(), attributeSet, AbstractC0847a.f13291r, R.attr.listMenuViewStyle);
        this.f8578w = z8.u(5);
        TypedArray typedArray = (TypedArray) z8.f14638b;
        this.f8579x = typedArray.getResourceId(1, -1);
        this.f8581z = typedArray.getBoolean(7, false);
        this.f8580y = context;
        this.f8565A = z8.u(8);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{android.R.attr.divider}, R.attr.dropDownListViewStyle, 0);
        this.f8566B = obtainStyledAttributes.hasValue(0);
        z8.A();
        obtainStyledAttributes.recycle();
    }

    private LayoutInflater getInflater() {
        if (this.f8567C == null) {
            this.f8567C = LayoutInflater.from(getContext());
        }
        return this.f8567C;
    }

    private void setSubMenuArrowVisible(boolean z8) {
        ImageView imageView = this.f8575t;
        if (imageView != null) {
            imageView.setVisibility(z8 ? 0 : 8);
        }
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public final void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.f8576u;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f8576u.getLayoutParams();
        rect.top = this.f8576u.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin + rect.top;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x005b, code lost:
    
        if (r0 == false) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0125  */
    @Override // p.y
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(n nVar) {
        boolean z8;
        String sb;
        boolean z9;
        this.f8569a = nVar;
        int i9 = 0;
        setVisibility(nVar.isVisible() ? 0 : 8);
        setTitle(nVar.f14860e);
        setCheckable(nVar.isCheckable());
        if (nVar.f14841A.o()) {
            if ((nVar.f14841A.n() ? nVar.f14865w : nVar.f14863u) != 0) {
                z8 = true;
                nVar.f14841A.n();
                if (z8) {
                    n nVar2 = this.f8569a;
                    if (nVar2.f14841A.o()) {
                        if ((nVar2.f14841A.n() ? nVar2.f14865w : nVar2.f14863u) != 0) {
                            z9 = true;
                        }
                    }
                    z9 = false;
                }
                i9 = 8;
                if (i9 == 0) {
                    TextView textView = this.f8574f;
                    n nVar3 = this.f8569a;
                    char c3 = nVar3.f14841A.n() ? nVar3.f14865w : nVar3.f14863u;
                    if (c3 == 0) {
                        sb = StringUtils.EMPTY;
                    } else {
                        l lVar = nVar3.f14841A;
                        Resources resources = lVar.f14825a.getResources();
                        StringBuilder sb2 = new StringBuilder();
                        if (ViewConfiguration.get(lVar.f14825a).hasPermanentMenuKey()) {
                            sb2.append(resources.getString(R.string.abc_prepend_shortcut_label));
                        }
                        int i10 = lVar.n() ? nVar3.f14866x : nVar3.f14864v;
                        n.b(sb2, i10, 65536, resources.getString(R.string.abc_menu_meta_shortcut_label));
                        n.b(sb2, i10, 4096, resources.getString(R.string.abc_menu_ctrl_shortcut_label));
                        n.b(sb2, i10, 2, resources.getString(R.string.abc_menu_alt_shortcut_label));
                        n.b(sb2, i10, 1, resources.getString(R.string.abc_menu_shift_shortcut_label));
                        n.b(sb2, i10, 4, resources.getString(R.string.abc_menu_sym_shortcut_label));
                        n.b(sb2, i10, 8, resources.getString(R.string.abc_menu_function_shortcut_label));
                        if (c3 == '\b') {
                            sb2.append(resources.getString(R.string.abc_menu_delete_shortcut_label));
                        } else if (c3 == '\n') {
                            sb2.append(resources.getString(R.string.abc_menu_enter_shortcut_label));
                        } else if (c3 != ' ') {
                            sb2.append(c3);
                        } else {
                            sb2.append(resources.getString(R.string.abc_menu_space_shortcut_label));
                        }
                        sb = sb2.toString();
                    }
                    textView.setText(sb);
                }
                if (this.f8574f.getVisibility() != i9) {
                    this.f8574f.setVisibility(i9);
                }
                setIcon(nVar.getIcon());
                setEnabled(nVar.isEnabled());
                setSubMenuArrowVisible(nVar.hasSubMenu());
                setContentDescription(nVar.f14844D);
            }
        }
        z8 = false;
        nVar.f14841A.n();
        if (z8) {
        }
        i9 = 8;
        if (i9 == 0) {
        }
        if (this.f8574f.getVisibility() != i9) {
        }
        setIcon(nVar.getIcon());
        setEnabled(nVar.isEnabled());
        setSubMenuArrowVisible(nVar.hasSubMenu());
        setContentDescription(nVar.f14844D);
    }

    @Override // p.y
    public n getItemData() {
        return this.f8569a;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        setBackground(this.f8578w);
        TextView textView = (TextView) findViewById(R.id.title);
        this.f8572d = textView;
        int i9 = this.f8579x;
        if (i9 != -1) {
            textView.setTextAppearance(this.f8580y, i9);
        }
        this.f8574f = (TextView) findViewById(R.id.shortcut);
        ImageView imageView = (ImageView) findViewById(R.id.submenuarrow);
        this.f8575t = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.f8565A);
        }
        this.f8576u = (ImageView) findViewById(R.id.group_divider);
        this.f8577v = (LinearLayout) findViewById(R.id.content);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i9, int i10) {
        if (this.f8570b != null && this.f8581z) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f8570b.getLayoutParams();
            int i11 = layoutParams.height;
            if (i11 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i11;
            }
        }
        super.onMeasure(i9, i10);
    }

    public void setCheckable(boolean z8) {
        CompoundButton compoundButton;
        View view;
        if (!z8 && this.f8571c == null && this.f8573e == null) {
            return;
        }
        if ((this.f8569a.f14851K & 4) != 0) {
            if (this.f8571c == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
                this.f8571c = radioButton;
                LinearLayout linearLayout = this.f8577v;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.f8571c;
            view = this.f8573e;
        } else {
            if (this.f8573e == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
                this.f8573e = checkBox;
                LinearLayout linearLayout2 = this.f8577v;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.f8573e;
            view = this.f8571c;
        }
        if (z8) {
            compoundButton.setChecked(this.f8569a.isChecked());
            if (compoundButton.getVisibility() != 0) {
                compoundButton.setVisibility(0);
            }
            if (view == null || view.getVisibility() == 8) {
                return;
            }
            view.setVisibility(8);
            return;
        }
        CheckBox checkBox2 = this.f8573e;
        if (checkBox2 != null) {
            checkBox2.setVisibility(8);
        }
        RadioButton radioButton2 = this.f8571c;
        if (radioButton2 != null) {
            radioButton2.setVisibility(8);
        }
    }

    public void setChecked(boolean z8) {
        CompoundButton compoundButton;
        if ((this.f8569a.f14851K & 4) != 0) {
            if (this.f8571c == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
                this.f8571c = radioButton;
                LinearLayout linearLayout = this.f8577v;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.f8571c;
        } else {
            if (this.f8573e == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
                this.f8573e = checkBox;
                LinearLayout linearLayout2 = this.f8577v;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.f8573e;
        }
        compoundButton.setChecked(z8);
    }

    public void setForceShowIcon(boolean z8) {
        this.f8568D = z8;
        this.f8581z = z8;
    }

    public void setGroupDividerEnabled(boolean z8) {
        ImageView imageView = this.f8576u;
        if (imageView != null) {
            imageView.setVisibility((this.f8566B || !z8) ? 8 : 0);
        }
    }

    public void setIcon(Drawable drawable) {
        this.f8569a.f14841A.getClass();
        boolean z8 = this.f8568D;
        if (z8 || this.f8581z) {
            ImageView imageView = this.f8570b;
            if (imageView == null && drawable == null && !this.f8581z) {
                return;
            }
            if (imageView == null) {
                ImageView imageView2 = (ImageView) getInflater().inflate(R.layout.abc_list_menu_item_icon, (ViewGroup) this, false);
                this.f8570b = imageView2;
                LinearLayout linearLayout = this.f8577v;
                if (linearLayout != null) {
                    linearLayout.addView(imageView2, 0);
                } else {
                    addView(imageView2, 0);
                }
            }
            if (drawable == null && !this.f8581z) {
                this.f8570b.setVisibility(8);
                return;
            }
            ImageView imageView3 = this.f8570b;
            if (!z8) {
                drawable = null;
            }
            imageView3.setImageDrawable(drawable);
            if (this.f8570b.getVisibility() != 0) {
                this.f8570b.setVisibility(0);
            }
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (charSequence == null) {
            if (this.f8572d.getVisibility() != 8) {
                this.f8572d.setVisibility(8);
            }
        } else {
            this.f8572d.setText(charSequence);
            if (this.f8572d.getVisibility() != 0) {
                this.f8572d.setVisibility(0);
            }
        }
    }
}
