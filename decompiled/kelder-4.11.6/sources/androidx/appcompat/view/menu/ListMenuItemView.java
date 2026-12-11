package androidx.appcompat.view.menu;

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
import g3.J1;
import i.AbstractC1449a;
import m.InterfaceC1577p;
import m.MenuItemC1571j;
import mx.kelder.R;

/* loaded from: classes.dex */
public class ListMenuItemView extends LinearLayout implements InterfaceC1577p, AbsListView.SelectionBoundsAdjuster {

    /* renamed from: S, reason: collision with root package name */
    public MenuItemC1571j f5337S;

    /* renamed from: T, reason: collision with root package name */
    public ImageView f5338T;

    /* renamed from: U, reason: collision with root package name */
    public RadioButton f5339U;

    /* renamed from: V, reason: collision with root package name */
    public TextView f5340V;

    /* renamed from: W, reason: collision with root package name */
    public CheckBox f5341W;

    /* renamed from: a0, reason: collision with root package name */
    public TextView f5342a0;

    /* renamed from: b0, reason: collision with root package name */
    public ImageView f5343b0;

    /* renamed from: c0, reason: collision with root package name */
    public ImageView f5344c0;

    /* renamed from: d0, reason: collision with root package name */
    public LinearLayout f5345d0;

    /* renamed from: e0, reason: collision with root package name */
    public final Drawable f5346e0;

    /* renamed from: f0, reason: collision with root package name */
    public final int f5347f0;

    /* renamed from: g0, reason: collision with root package name */
    public final Context f5348g0;

    /* renamed from: h0, reason: collision with root package name */
    public boolean f5349h0;

    /* renamed from: i0, reason: collision with root package name */
    public final Drawable f5350i0;

    /* renamed from: j0, reason: collision with root package name */
    public final boolean f5351j0;

    /* renamed from: k0, reason: collision with root package name */
    public LayoutInflater f5352k0;

    /* renamed from: l0, reason: collision with root package name */
    public boolean f5353l0;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        J1 h6 = J1.h(getContext(), attributeSet, AbstractC1449a.f9970n, R.attr.listMenuViewStyle);
        this.f5346e0 = h6.e(5);
        TypedArray typedArray = (TypedArray) h6.f9191V;
        this.f5347f0 = typedArray.getResourceId(1, -1);
        this.f5349h0 = typedArray.getBoolean(7, false);
        this.f5348g0 = context;
        this.f5350i0 = h6.e(8);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{android.R.attr.divider}, R.attr.dropDownListViewStyle, 0);
        this.f5351j0 = obtainStyledAttributes.hasValue(0);
        h6.j();
        obtainStyledAttributes.recycle();
    }

    private LayoutInflater getInflater() {
        if (this.f5352k0 == null) {
            this.f5352k0 = LayoutInflater.from(getContext());
        }
        return this.f5352k0;
    }

    private void setSubMenuArrowVisible(boolean z2) {
        ImageView imageView = this.f5343b0;
        if (imageView != null) {
            imageView.setVisibility(z2 ? 0 : 8);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x005b, code lost:
    
        if (r0 == false) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0125  */
    @Override // m.InterfaceC1577p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(m.MenuItemC1571j r11) {
        /*
            Method dump skipped, instructions count: 325
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.view.menu.ListMenuItemView.a(m.j):void");
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public final void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.f5344c0;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f5344c0.getLayoutParams();
        rect.top = this.f5344c0.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin + rect.top;
    }

    @Override // m.InterfaceC1577p
    public MenuItemC1571j getItemData() {
        return this.f5337S;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        setBackground(this.f5346e0);
        TextView textView = (TextView) findViewById(R.id.title);
        this.f5340V = textView;
        int i5 = this.f5347f0;
        if (i5 != -1) {
            textView.setTextAppearance(this.f5348g0, i5);
        }
        this.f5342a0 = (TextView) findViewById(R.id.shortcut);
        ImageView imageView = (ImageView) findViewById(R.id.submenuarrow);
        this.f5343b0 = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.f5350i0);
        }
        this.f5344c0 = (ImageView) findViewById(R.id.group_divider);
        this.f5345d0 = (LinearLayout) findViewById(R.id.content);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i5, int i6) {
        if (this.f5338T != null && this.f5349h0) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f5338T.getLayoutParams();
            int i7 = layoutParams.height;
            if (i7 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i7;
            }
        }
        super.onMeasure(i5, i6);
    }

    public void setCheckable(boolean z2) {
        CompoundButton compoundButton;
        View view;
        if (!z2 && this.f5339U == null && this.f5341W == null) {
            return;
        }
        if ((this.f5337S.f10827x & 4) != 0) {
            if (this.f5339U == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
                this.f5339U = radioButton;
                LinearLayout linearLayout = this.f5345d0;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.f5339U;
            view = this.f5341W;
        } else {
            if (this.f5341W == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
                this.f5341W = checkBox;
                LinearLayout linearLayout2 = this.f5345d0;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.f5341W;
            view = this.f5339U;
        }
        if (z2) {
            compoundButton.setChecked(this.f5337S.isChecked());
            if (compoundButton.getVisibility() != 0) {
                compoundButton.setVisibility(0);
            }
            if (view == null || view.getVisibility() == 8) {
                return;
            }
            view.setVisibility(8);
            return;
        }
        CheckBox checkBox2 = this.f5341W;
        if (checkBox2 != null) {
            checkBox2.setVisibility(8);
        }
        RadioButton radioButton2 = this.f5339U;
        if (radioButton2 != null) {
            radioButton2.setVisibility(8);
        }
    }

    public void setChecked(boolean z2) {
        CompoundButton compoundButton;
        if ((this.f5337S.f10827x & 4) != 0) {
            if (this.f5339U == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
                this.f5339U = radioButton;
                LinearLayout linearLayout = this.f5345d0;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.f5339U;
        } else {
            if (this.f5341W == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
                this.f5341W = checkBox;
                LinearLayout linearLayout2 = this.f5345d0;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.f5341W;
        }
        compoundButton.setChecked(z2);
    }

    public void setForceShowIcon(boolean z2) {
        this.f5353l0 = z2;
        this.f5349h0 = z2;
    }

    public void setGroupDividerEnabled(boolean z2) {
        ImageView imageView = this.f5344c0;
        if (imageView != null) {
            imageView.setVisibility((this.f5351j0 || !z2) ? 8 : 0);
        }
    }

    public void setIcon(Drawable drawable) {
        this.f5337S.f10817n.getClass();
        boolean z2 = this.f5353l0;
        if (z2 || this.f5349h0) {
            ImageView imageView = this.f5338T;
            if (imageView == null && drawable == null && !this.f5349h0) {
                return;
            }
            if (imageView == null) {
                ImageView imageView2 = (ImageView) getInflater().inflate(R.layout.abc_list_menu_item_icon, (ViewGroup) this, false);
                this.f5338T = imageView2;
                LinearLayout linearLayout = this.f5345d0;
                if (linearLayout != null) {
                    linearLayout.addView(imageView2, 0);
                } else {
                    addView(imageView2, 0);
                }
            }
            if (drawable == null && !this.f5349h0) {
                this.f5338T.setVisibility(8);
                return;
            }
            ImageView imageView3 = this.f5338T;
            if (!z2) {
                drawable = null;
            }
            imageView3.setImageDrawable(drawable);
            if (this.f5338T.getVisibility() != 0) {
                this.f5338T.setVisibility(0);
            }
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (charSequence == null) {
            if (this.f5340V.getVisibility() != 8) {
                this.f5340V.setVisibility(8);
            }
        } else {
            this.f5340V.setText(charSequence);
            if (this.f5340V.getVisibility() != 0) {
                this.f5340V.setVisibility(0);
            }
        }
    }
}
