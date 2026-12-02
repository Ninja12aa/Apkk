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
import com.github.dart_lang.jni.R;
import com.google.android.libraries.barhopper.RecognitionOptions;
import e3.m;
import i.AbstractC1040a;
import m.h;
import m.i;
import m.o;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class ListMenuItemView extends LinearLayout implements o, AbsListView.SelectionBoundsAdjuster {

    /* renamed from: H, reason: collision with root package name */
    public i f5568H;

    /* renamed from: L, reason: collision with root package name */
    public ImageView f5569L;

    /* renamed from: M, reason: collision with root package name */
    public RadioButton f5570M;

    /* renamed from: Q, reason: collision with root package name */
    public TextView f5571Q;

    /* renamed from: a0, reason: collision with root package name */
    public CheckBox f5572a0;

    /* renamed from: b0, reason: collision with root package name */
    public TextView f5573b0;

    /* renamed from: c0, reason: collision with root package name */
    public ImageView f5574c0;

    /* renamed from: d0, reason: collision with root package name */
    public ImageView f5575d0;

    /* renamed from: e0, reason: collision with root package name */
    public LinearLayout f5576e0;

    /* renamed from: f0, reason: collision with root package name */
    public final Drawable f5577f0;

    /* renamed from: g0, reason: collision with root package name */
    public final int f5578g0;
    public final Context h0;

    /* renamed from: i0, reason: collision with root package name */
    public boolean f5579i0;

    /* renamed from: j0, reason: collision with root package name */
    public final Drawable f5580j0;

    /* renamed from: k0, reason: collision with root package name */
    public final boolean f5581k0;

    /* renamed from: l0, reason: collision with root package name */
    public LayoutInflater f5582l0;

    /* renamed from: m0, reason: collision with root package name */
    public boolean f5583m0;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m O6 = m.O(getContext(), attributeSet, AbstractC1040a.f7694n, R.attr.listMenuViewStyle);
        this.f5577f0 = O6.J(5);
        TypedArray typedArray = (TypedArray) O6.f7338Q;
        this.f5578g0 = typedArray.getResourceId(1, -1);
        this.f5579i0 = typedArray.getBoolean(7, false);
        this.h0 = context;
        this.f5580j0 = O6.J(8);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{android.R.attr.divider}, R.attr.dropDownListViewStyle, 0);
        this.f5581k0 = obtainStyledAttributes.hasValue(0);
        O6.R();
        obtainStyledAttributes.recycle();
    }

    private LayoutInflater getInflater() {
        if (this.f5582l0 == null) {
            this.f5582l0 = LayoutInflater.from(getContext());
        }
        return this.f5582l0;
    }

    private void setSubMenuArrowVisible(boolean z3) {
        int i6;
        ImageView imageView = this.f5574c0;
        if (imageView != null) {
            if (z3) {
                i6 = 0;
            } else {
                i6 = 8;
            }
            imageView.setVisibility(i6);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0055, code lost:
    
        if (r0 == false) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x011b  */
    @Override // m.o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(i iVar) {
        int i6;
        boolean z3;
        char c6;
        int i7;
        String sb;
        boolean z4;
        char c7;
        char c8;
        this.f5568H = iVar;
        boolean isVisible = iVar.isVisible();
        h hVar = iVar.f11657n;
        int i8 = 0;
        if (isVisible) {
            i6 = 0;
        } else {
            i6 = 8;
        }
        setVisibility(i6);
        setTitle(iVar.f11649e);
        setCheckable(iVar.isCheckable());
        if (hVar.n()) {
            if (hVar.m()) {
                c8 = iVar.j;
            } else {
                c8 = iVar.f11652h;
            }
            if (c8 != 0) {
                z3 = true;
                hVar.m();
                if (z3) {
                    i iVar2 = this.f5568H;
                    h hVar2 = iVar2.f11657n;
                    if (hVar2.n()) {
                        if (hVar2.m()) {
                            c7 = iVar2.j;
                        } else {
                            c7 = iVar2.f11652h;
                        }
                        if (c7 != 0) {
                            z4 = true;
                        }
                    }
                    z4 = false;
                }
                i8 = 8;
                if (i8 == 0) {
                    TextView textView = this.f5573b0;
                    i iVar3 = this.f5568H;
                    h hVar3 = iVar3.f11657n;
                    Context context = hVar3.f11624a;
                    if (hVar3.m()) {
                        c6 = iVar3.j;
                    } else {
                        c6 = iVar3.f11652h;
                    }
                    if (c6 == 0) {
                        sb = "";
                    } else {
                        Resources resources = context.getResources();
                        StringBuilder sb2 = new StringBuilder();
                        if (ViewConfiguration.get(context).hasPermanentMenuKey()) {
                            sb2.append(resources.getString(R.string.abc_prepend_shortcut_label));
                        }
                        if (hVar3.m()) {
                            i7 = iVar3.f11654k;
                        } else {
                            i7 = iVar3.f11653i;
                        }
                        i.a(i7, 65536, resources.getString(R.string.abc_menu_meta_shortcut_label), sb2);
                        i.a(i7, RecognitionOptions.AZTEC, resources.getString(R.string.abc_menu_ctrl_shortcut_label), sb2);
                        i.a(i7, 2, resources.getString(R.string.abc_menu_alt_shortcut_label), sb2);
                        i.a(i7, 1, resources.getString(R.string.abc_menu_shift_shortcut_label), sb2);
                        i.a(i7, 4, resources.getString(R.string.abc_menu_sym_shortcut_label), sb2);
                        i.a(i7, 8, resources.getString(R.string.abc_menu_function_shortcut_label), sb2);
                        if (c6 != '\b') {
                            if (c6 != '\n') {
                                if (c6 != ' ') {
                                    sb2.append(c6);
                                } else {
                                    sb2.append(resources.getString(R.string.abc_menu_space_shortcut_label));
                                }
                            } else {
                                sb2.append(resources.getString(R.string.abc_menu_enter_shortcut_label));
                            }
                        } else {
                            sb2.append(resources.getString(R.string.abc_menu_delete_shortcut_label));
                        }
                        sb = sb2.toString();
                    }
                    textView.setText(sb);
                }
                if (this.f5573b0.getVisibility() != i8) {
                    this.f5573b0.setVisibility(i8);
                }
                setIcon(iVar.getIcon());
                setEnabled(iVar.isEnabled());
                setSubMenuArrowVisible(iVar.hasSubMenu());
                setContentDescription(iVar.f11660q);
            }
        }
        z3 = false;
        hVar.m();
        if (z3) {
        }
        i8 = 8;
        if (i8 == 0) {
        }
        if (this.f5573b0.getVisibility() != i8) {
        }
        setIcon(iVar.getIcon());
        setEnabled(iVar.isEnabled());
        setSubMenuArrowVisible(iVar.hasSubMenu());
        setContentDescription(iVar.f11660q);
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public final void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.f5575d0;
        if (imageView != null && imageView.getVisibility() == 0) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f5575d0.getLayoutParams();
            rect.top = this.f5575d0.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin + rect.top;
        }
    }

    @Override // m.o
    public i getItemData() {
        return this.f5568H;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        setBackground(this.f5577f0);
        TextView textView = (TextView) findViewById(R.id.title);
        this.f5571Q = textView;
        int i6 = this.f5578g0;
        if (i6 != -1) {
            textView.setTextAppearance(this.h0, i6);
        }
        this.f5573b0 = (TextView) findViewById(R.id.shortcut);
        ImageView imageView = (ImageView) findViewById(R.id.submenuarrow);
        this.f5574c0 = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.f5580j0);
        }
        this.f5575d0 = (ImageView) findViewById(R.id.group_divider);
        this.f5576e0 = (LinearLayout) findViewById(R.id.content);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i6, int i7) {
        if (this.f5569L != null && this.f5579i0) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f5569L.getLayoutParams();
            int i8 = layoutParams.height;
            if (i8 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i8;
            }
        }
        super.onMeasure(i6, i7);
    }

    public void setCheckable(boolean z3) {
        CompoundButton compoundButton;
        View view;
        if (z3 || this.f5570M != null || this.f5572a0 != null) {
            if ((this.f5568H.f11667x & 4) != 0) {
                if (this.f5570M == null) {
                    RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
                    this.f5570M = radioButton;
                    LinearLayout linearLayout = this.f5576e0;
                    if (linearLayout != null) {
                        linearLayout.addView(radioButton, -1);
                    } else {
                        addView(radioButton, -1);
                    }
                }
                compoundButton = this.f5570M;
                view = this.f5572a0;
            } else {
                if (this.f5572a0 == null) {
                    CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
                    this.f5572a0 = checkBox;
                    LinearLayout linearLayout2 = this.f5576e0;
                    if (linearLayout2 != null) {
                        linearLayout2.addView(checkBox, -1);
                    } else {
                        addView(checkBox, -1);
                    }
                }
                compoundButton = this.f5572a0;
                view = this.f5570M;
            }
            if (z3) {
                compoundButton.setChecked(this.f5568H.isChecked());
                if (compoundButton.getVisibility() != 0) {
                    compoundButton.setVisibility(0);
                }
                if (view != null && view.getVisibility() != 8) {
                    view.setVisibility(8);
                    return;
                }
                return;
            }
            CheckBox checkBox2 = this.f5572a0;
            if (checkBox2 != null) {
                checkBox2.setVisibility(8);
            }
            RadioButton radioButton2 = this.f5570M;
            if (radioButton2 != null) {
                radioButton2.setVisibility(8);
            }
        }
    }

    public void setChecked(boolean z3) {
        CompoundButton compoundButton;
        if ((this.f5568H.f11667x & 4) != 0) {
            if (this.f5570M == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
                this.f5570M = radioButton;
                LinearLayout linearLayout = this.f5576e0;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.f5570M;
        } else {
            if (this.f5572a0 == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
                this.f5572a0 = checkBox;
                LinearLayout linearLayout2 = this.f5576e0;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.f5572a0;
        }
        compoundButton.setChecked(z3);
    }

    public void setForceShowIcon(boolean z3) {
        this.f5583m0 = z3;
        this.f5579i0 = z3;
    }

    public void setGroupDividerEnabled(boolean z3) {
        int i6;
        ImageView imageView = this.f5575d0;
        if (imageView != null) {
            if (!this.f5581k0 && z3) {
                i6 = 0;
            } else {
                i6 = 8;
            }
            imageView.setVisibility(i6);
        }
    }

    public void setIcon(Drawable drawable) {
        h hVar = this.f5568H.f11657n;
        boolean z3 = this.f5583m0;
        if (z3 || this.f5579i0) {
            ImageView imageView = this.f5569L;
            if (imageView != null || drawable != null || this.f5579i0) {
                if (imageView == null) {
                    ImageView imageView2 = (ImageView) getInflater().inflate(R.layout.abc_list_menu_item_icon, (ViewGroup) this, false);
                    this.f5569L = imageView2;
                    LinearLayout linearLayout = this.f5576e0;
                    if (linearLayout != null) {
                        linearLayout.addView(imageView2, 0);
                    } else {
                        addView(imageView2, 0);
                    }
                }
                if (drawable == null && !this.f5579i0) {
                    this.f5569L.setVisibility(8);
                    return;
                }
                ImageView imageView3 = this.f5569L;
                if (!z3) {
                    drawable = null;
                }
                imageView3.setImageDrawable(drawable);
                if (this.f5569L.getVisibility() != 0) {
                    this.f5569L.setVisibility(0);
                }
            }
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (charSequence != null) {
            this.f5571Q.setText(charSequence);
            if (this.f5571Q.getVisibility() != 0) {
                this.f5571Q.setVisibility(0);
                return;
            }
            return;
        }
        if (this.f5571Q.getVisibility() != 8) {
            this.f5571Q.setVisibility(8);
        }
    }
}
