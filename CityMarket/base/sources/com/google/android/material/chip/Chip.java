package com.google.android.material.chip;

import B6.l;
import B6.q;
import E0.L;
import E0.V;
import F0.h;
import android.R;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.google.android.material.chip.Chip;
import com.huawei.hms.adapter.internal.CommonCode;
import com.huawei.hms.api.ConnectionResult;
import io.flutter.Build;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.WeakHashMap;
import p022b6.i;
import p165k6.c;
import p253q.C3161f;
import p308t6.b;
import p308t6.k;
import p308t6.s;
import p371x6.d;
import p371x6.f;

/* JADX INFO: loaded from: classes.dex */
public class Chip extends C3161f implements com.google.android.material.chip.a.InterfaceC0226a, q, k<Chip> {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final Rect f19783x = new Rect();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int[] f19784y = {R.attr.state_selected};

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int[] f19785z = {R.attr.state_checkable};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.google.android.material.chip.a f19786e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public InsetDrawable f19787f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public RippleDrawable f19788g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public View.OnClickListener f19789h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public CompoundButton.OnCheckedChangeListener f19790i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public k.a<Chip> f19791j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f19792k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f19793l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f19794m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f19795n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f19796o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f19797p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f19798q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public CharSequence f19799r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final b f19800s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f19801t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Rect f19802u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final RectF f19803v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final a f19804w;

    public class a extends f {
        public a() {
        }

        @Override // p371x6.f
        public final void a(int i10) {
        }

        @Override // p371x6.f
        public final void b(@NonNull Typeface typeface, boolean z10) {
            Chip chip = Chip.this;
            com.google.android.material.chip.a aVar = chip.f19786e;
            chip.setText(aVar.f19816D0 ? aVar.f19819F : chip.getText());
            chip.requestLayout();
            chip.invalidate();
        }
    }

    public class b extends N0.a {
        public b(Chip chip) {
            super(chip);
        }

        @Override // N0.a
        public final void l(@NonNull ArrayList arrayList) {
            boolean z10 = false;
            arrayList.add(0);
            Rect rect = Chip.f19783x;
            Chip chip = Chip.this;
            if (chip.d()) {
                com.google.android.material.chip.a aVar = chip.f19786e;
                if (aVar != null && aVar.f19826L) {
                    z10 = true;
                }
                if (!z10 || chip.f19789h == null) {
                    return;
                }
                arrayList.add(1);
            }
        }

        @Override // N0.a
        public final boolean o(int i10, int i11) {
            boolean z10 = false;
            if (i11 == 16) {
                Chip chip = Chip.this;
                if (i10 == 0) {
                    return chip.performClick();
                }
                if (i10 == 1) {
                    chip.playSoundEffect(0);
                    View.OnClickListener onClickListener = chip.f19789h;
                    if (onClickListener != null) {
                        onClickListener.onClick(chip);
                        z10 = true;
                    }
                    if (chip.f19801t) {
                        chip.f19800s.t(1, 1);
                    }
                }
            }
            return z10;
        }

        @Override // N0.a
        public final void p(@NonNull h hVar) {
            Chip chip = Chip.this;
            boolean zE = chip.e();
            AccessibilityNodeInfo accessibilityNodeInfo = hVar.f1943a;
            accessibilityNodeInfo.setCheckable(zE);
            accessibilityNodeInfo.setClickable(chip.isClickable());
            accessibilityNodeInfo.setClassName(chip.getAccessibilityClassName());
            accessibilityNodeInfo.setText(chip.getText());
        }

        @Override // N0.a
        public final void q(int i10, @NonNull h hVar) {
            AccessibilityNodeInfo accessibilityNodeInfo = hVar.f1943a;
            if (i10 != 1) {
                accessibilityNodeInfo.setContentDescription("");
                accessibilityNodeInfo.setBoundsInParent(Chip.f19783x);
                return;
            }
            Chip chip = Chip.this;
            CharSequence closeIconContentDescription = chip.getCloseIconContentDescription();
            if (closeIconContentDescription != null) {
                accessibilityNodeInfo.setContentDescription(closeIconContentDescription);
            } else {
                CharSequence text = chip.getText();
                accessibilityNodeInfo.setContentDescription(chip.getContext().getString(com.citymarket.nuevaapp.R.string.mtrl_chip_close_icon_content_description, TextUtils.isEmpty(text) ? "" : text).trim());
            }
            accessibilityNodeInfo.setBoundsInParent(chip.getCloseIconTouchBoundsInt());
            hVar.b(h.a.f1945e);
            accessibilityNodeInfo.setEnabled(chip.isEnabled());
        }

        @Override // N0.a
        public final void r(int i10, boolean z10) {
            if (i10 == 1) {
                Chip chip = Chip.this;
                chip.f19795n = z10;
                chip.refreshDrawableState();
            }
        }
    }

    public Chip(Context context) {
        this(context, null);
    }

    public Chip(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.citymarket.nuevaapp.R.attr.chipStyle);
    }

    public Chip(Context context, AttributeSet attributeSet, int i10) {
        super(H6.a.a(context, attributeSet, i10, com.citymarket.nuevaapp.R.style.Widget_MaterialComponents_Chip_Action), attributeSet, i10);
        this.f19802u = new Rect();
        this.f19803v = new RectF();
        this.f19804w = new a();
        Context context2 = getContext();
        if (attributeSet != null) {
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "background") != null) {
                Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableLeft") != null) {
                throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableStart") != null) {
                throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableEnd") != null) {
                throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableRight") != null) {
                throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
            }
            if (!attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/res/android", "singleLine", true) || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "lines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "minLines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "maxLines", 1) != 1) {
                throw new UnsupportedOperationException("Chip does not support multi-line text");
            }
            if (attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "gravity", 8388627) != 8388627) {
                Log.w("Chip", "Chip text must be vertically center and start aligned");
            }
        }
        com.google.android.material.chip.a aVarB = com.google.android.material.chip.a.B(context2, attributeSet, i10);
        int[] iArr = p006a6.a.f10557g;
        TypedArray typedArrayD = s.d(context2, attributeSet, iArr, i10, com.citymarket.nuevaapp.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
        this.f19796o = typedArrayD.getBoolean(32, false);
        this.f19798q = (int) Math.ceil(typedArrayD.getDimension(20, (float) Math.ceil(TypedValue.applyDimension(1, 48, getContext().getResources().getDisplayMetrics()))));
        typedArrayD.recycle();
        setChipDrawable(aVarB);
        WeakHashMap<View, V> weakHashMap = L.f1469a;
        aVarB.m(L.d.i(this));
        s.a(context2, attributeSet, i10, com.citymarket.nuevaapp.R.style.Widget_MaterialComponents_Chip_Action);
        s.b(context2, attributeSet, iArr, i10, com.citymarket.nuevaapp.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, i10, com.citymarket.nuevaapp.R.style.Widget_MaterialComponents_Chip_Action);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(37);
        typedArrayObtainStyledAttributes.recycle();
        this.f19800s = new b(this);
        f();
        if (!zHasValue) {
            setOutlineProvider(new p165k6.b(this));
        }
        setChecked(this.f19792k);
        setText(aVarB.f19819F);
        setEllipsize(aVarB.f19814C0);
        i();
        if (!this.f19786e.f19816D0) {
            setLines(1);
            setHorizontallyScrolling(true);
        }
        setGravity(8388627);
        h();
        if (this.f19796o) {
            setMinHeight(this.f19798q);
        }
        this.f19797p = getLayoutDirection();
        super.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: k6.a
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                Chip chip = this.f31057a;
                k.a<Chip> aVar = chip.f19791j;
                if (aVar != null) {
                    b bVar = ((p308t6.a) aVar).f36056a;
                    if (!z10 ? bVar.e(chip, bVar.f36061e) : bVar.a(chip)) {
                        bVar.d();
                    }
                }
                CompoundButton.OnCheckedChangeListener onCheckedChangeListener = chip.f19790i;
                if (onCheckedChangeListener != null) {
                    onCheckedChangeListener.onCheckedChanged(compoundButton, z10);
                }
            }
        });
    }

    @NonNull
    private RectF getCloseIconTouchBounds() {
        RectF rectF = this.f19803v;
        rectF.setEmpty();
        if (d() && this.f19789h != null) {
            com.google.android.material.chip.a aVar = this.f19786e;
            Rect bounds = aVar.getBounds();
            rectF.setEmpty();
            if (aVar.e0()) {
                float f10 = aVar.f19845e0 + aVar.f19844d0 + aVar.f19830P + aVar.f19843c0 + aVar.f19842b0;
                if (v0.a.b.a(aVar) == 0) {
                    float f11 = bounds.right;
                    rectF.right = f11;
                    rectF.left = f11 - f10;
                } else {
                    float f12 = bounds.left;
                    rectF.left = f12;
                    rectF.right = f12 + f10;
                }
                rectF.top = bounds.top;
                rectF.bottom = bounds.bottom;
            }
        }
        return rectF;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    public Rect getCloseIconTouchBoundsInt() {
        RectF closeIconTouchBounds = getCloseIconTouchBounds();
        int i10 = (int) closeIconTouchBounds.left;
        int i11 = (int) closeIconTouchBounds.top;
        int i12 = (int) closeIconTouchBounds.right;
        int i13 = (int) closeIconTouchBounds.bottom;
        Rect rect = this.f19802u;
        rect.set(i10, i11, i12, i13);
        return rect;
    }

    private d getTextAppearance() {
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar != null) {
            return aVar.f19852l0.f36167f;
        }
        return null;
    }

    private void setCloseIconHovered(boolean z10) {
        if (this.f19794m != z10) {
            this.f19794m = z10;
            refreshDrawableState();
        }
    }

    private void setCloseIconPressed(boolean z10) {
        if (this.f19793l != z10) {
            this.f19793l = z10;
            refreshDrawableState();
        }
    }

    @Override // com.google.android.material.chip.a.InterfaceC0226a
    public final void a() {
        c(this.f19798q);
        requestLayout();
        invalidateOutline();
    }

    public final void c(int i10) {
        this.f19798q = i10;
        if (!this.f19796o) {
            InsetDrawable insetDrawable = this.f19787f;
            if (insetDrawable == null) {
                int[] iArr = p387y6.b.f37850a;
                g();
                return;
            } else {
                if (insetDrawable != null) {
                    this.f19787f = null;
                    setMinWidth(0);
                    setMinHeight((int) getChipMinHeight());
                    int[] iArr2 = p387y6.b.f37850a;
                    g();
                    return;
                }
                return;
            }
        }
        int iMax = Math.max(0, i10 - ((int) this.f19786e.f19809A));
        int iMax2 = Math.max(0, i10 - this.f19786e.getIntrinsicWidth());
        if (iMax2 <= 0 && iMax <= 0) {
            InsetDrawable insetDrawable2 = this.f19787f;
            if (insetDrawable2 == null) {
                int[] iArr3 = p387y6.b.f37850a;
                g();
                return;
            } else {
                if (insetDrawable2 != null) {
                    this.f19787f = null;
                    setMinWidth(0);
                    setMinHeight((int) getChipMinHeight());
                    int[] iArr4 = p387y6.b.f37850a;
                    g();
                    return;
                }
                return;
            }
        }
        int i11 = iMax2 > 0 ? iMax2 / 2 : 0;
        int i12 = iMax > 0 ? iMax / 2 : 0;
        if (this.f19787f != null) {
            Rect rect = new Rect();
            this.f19787f.getPadding(rect);
            if (rect.top == i12 && rect.bottom == i12 && rect.left == i11 && rect.right == i11) {
                int[] iArr5 = p387y6.b.f37850a;
                g();
                return;
            }
        }
        if (getMinHeight() != i10) {
            setMinHeight(i10);
        }
        if (getMinWidth() != i10) {
            setMinWidth(i10);
        }
        this.f19787f = new InsetDrawable((Drawable) this.f19786e, i11, i12, i11, i12);
        int[] iArr6 = p387y6.b.f37850a;
        g();
    }

    public final boolean d() {
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar != null) {
            Drawable drawable = aVar.f19827M;
            if ((drawable != null ? p334v0.a.b(drawable) : null) != null) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x006c  */
    /* JADX WARN: Code duplicated, block: B:39:? A[RETURN, SYNTHETIC] */
    @Override // android.view.View
    public final boolean dispatchHoverEvent(@NonNull MotionEvent motionEvent) {
        int i10;
        if (!this.f19801t) {
            return super.dispatchHoverEvent(motionEvent);
        }
        b bVar = this.f19800s;
        AccessibilityManager accessibilityManager = bVar.f4843h;
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            int action = motionEvent.getAction();
            if (action == 7 || action == 9) {
                float x10 = motionEvent.getX();
                float y10 = motionEvent.getY();
                Chip chip = Chip.this;
                int i11 = (chip.d() && chip.getCloseIconTouchBounds().contains(x10, y10)) ? 1 : 0;
                int i12 = bVar.f4848m;
                if (i12 != i11) {
                    bVar.f4848m = i11;
                    bVar.t(i11, 128);
                    bVar.t(i12, 256);
                }
                if (i11 == Integer.MIN_VALUE) {
                    if (!super.dispatchHoverEvent(motionEvent)) {
                        return false;
                    }
                }
            } else if (action == 10 && (i10 = bVar.f4848m) != Integer.MIN_VALUE) {
                if (i10 != Integer.MIN_VALUE) {
                    bVar.f4848m = Integer.MIN_VALUE;
                    bVar.t(i10, 256);
                }
            } else if (!super.dispatchHoverEvent(motionEvent)) {
                return false;
            }
        } else if (!super.dispatchHoverEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0057  */
    /* JADX WARN: Code duplicated, block: B:37:0x0067  */
    @Override // android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int i10;
        if (!this.f19801t) {
            return super.dispatchKeyEvent(keyEvent);
        }
        b bVar = this.f19800s;
        bVar.getClass();
        boolean zM = false;
        int i11 = 0;
        zM = false;
        zM = false;
        zM = false;
        zM = false;
        zM = false;
        if (keyEvent.getAction() != 1) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 61) {
                int i12 = 66;
                if (keyCode != 66) {
                    switch (keyCode) {
                        case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                        case 20:
                        case 21:
                        case Build.API_LEVELS.API_22 /* 22 */:
                            if (keyEvent.hasNoModifiers()) {
                                if (keyCode == 19) {
                                    i12 = 33;
                                } else if (keyCode == 21) {
                                    i12 = 17;
                                } else if (keyCode != 22) {
                                    i12 = 130;
                                }
                                int repeatCount = keyEvent.getRepeatCount() + 1;
                                boolean z10 = false;
                                while (i11 < repeatCount && bVar.m(i12, null)) {
                                    i11++;
                                    z10 = true;
                                }
                                zM = z10;
                            }
                            break;
                        case Build.API_LEVELS.API_23 /* 23 */:
                            if (keyEvent.hasNoModifiers() && keyEvent.getRepeatCount() == 0) {
                                i10 = bVar.f4847l;
                                if (i10 != Integer.MIN_VALUE) {
                                    bVar.o(i10, 16);
                                }
                                zM = true;
                            }
                            break;
                    }
                } else if (keyEvent.hasNoModifiers()) {
                    i10 = bVar.f4847l;
                    if (i10 != Integer.MIN_VALUE) {
                        bVar.o(i10, 16);
                    }
                    zM = true;
                }
            } else if (keyEvent.hasNoModifiers()) {
                zM = bVar.m(2, null);
            } else if (keyEvent.hasModifiers(1)) {
                zM = bVar.m(1, null);
            }
        }
        if (!zM || bVar.f4847l == Integer.MIN_VALUE) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [boolean, int] */
    @Override // p253q.C3161f, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        int i10;
        int i11;
        super.drawableStateChanged();
        com.google.android.material.chip.a aVar = this.f19786e;
        boolean zG = false;
        if (aVar != null && com.google.android.material.chip.a.E(aVar.f19827M)) {
            com.google.android.material.chip.a aVar2 = this.f19786e;
            ?? IsEnabled = isEnabled();
            if (this.f19795n) {
                i10 = IsEnabled;
                i10 = IsEnabled + 1;
            }
            i10 = IsEnabled;
            int i12 = i10;
            if (this.f19794m) {
                i12 = i10 + 1;
            }
            int i13 = i12;
            if (this.f19793l) {
                i13 = i12 + 1;
            }
            int i14 = i13;
            if (isChecked()) {
                i14 = i13 + 1;
            }
            int[] iArr = new int[i14];
            if (isEnabled()) {
                iArr[0] = 16842910;
                i11 = 1;
            } else {
                i11 = 0;
            }
            if (this.f19795n) {
                iArr[i11] = 16842908;
                i11++;
            }
            if (this.f19794m) {
                iArr[i11] = 16843623;
                i11++;
            }
            if (this.f19793l) {
                iArr[i11] = 16842919;
                i11++;
            }
            if (isChecked()) {
                iArr[i11] = 16842913;
            }
            if (!Arrays.equals(aVar2.f19868z0, iArr)) {
                aVar2.f19868z0 = iArr;
                if (aVar2.e0()) {
                    zG = aVar2.G(aVar2.getState(), iArr);
                }
            }
        }
        if (zG) {
            invalidate();
        }
    }

    public final boolean e() {
        com.google.android.material.chip.a aVar = this.f19786e;
        return aVar != null && aVar.f19832R;
    }

    public final void f() {
        com.google.android.material.chip.a aVar;
        if (!d() || (aVar = this.f19786e) == null || !aVar.f19826L || this.f19789h == null) {
            L.n(this, null);
            this.f19801t = false;
        } else {
            L.n(this, this.f19800s);
            this.f19801t = true;
        }
    }

    public final void g() {
        this.f19788g = new RippleDrawable(p387y6.b.a(this.f19786e.f19817E), getBackgroundDrawable(), null);
        this.f19786e.getClass();
        RippleDrawable rippleDrawable = this.f19788g;
        WeakHashMap<View, V> weakHashMap = L.f1469a;
        setBackground(rippleDrawable);
        h();
    }

    @Override // android.widget.CheckBox, android.widget.CompoundButton, android.widget.Button, android.widget.TextView, android.view.View
    @NonNull
    public CharSequence getAccessibilityClassName() {
        if (!TextUtils.isEmpty(this.f19799r)) {
            return this.f19799r;
        }
        if (!e()) {
            return isClickable() ? "android.widget.Button" : "android.view.View";
        }
        ViewParent parent = getParent();
        return ((parent instanceof c) && ((c) parent).f31062h.f36060d) ? "android.widget.RadioButton" : "android.widget.Button";
    }

    public Drawable getBackgroundDrawable() {
        InsetDrawable insetDrawable = this.f19787f;
        return insetDrawable == null ? this.f19786e : insetDrawable;
    }

    public Drawable getCheckedIcon() {
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar != null) {
            return aVar.f19834T;
        }
        return null;
    }

    public ColorStateList getCheckedIconTint() {
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar != null) {
            return aVar.f19835U;
        }
        return null;
    }

    public ColorStateList getChipBackgroundColor() {
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar != null) {
            return aVar.f19867z;
        }
        return null;
    }

    public float getChipCornerRadius() {
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar != null) {
            return Math.max(0.0f, aVar.C());
        }
        return 0.0f;
    }

    public Drawable getChipDrawable() {
        return this.f19786e;
    }

    public float getChipEndPadding() {
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar != null) {
            return aVar.f19845e0;
        }
        return 0.0f;
    }

    public Drawable getChipIcon() {
        Drawable drawable;
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar == null || (drawable = aVar.f19822H) == null) {
            return null;
        }
        return p334v0.a.b(drawable);
    }

    public float getChipIconSize() {
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar != null) {
            return aVar.f19824J;
        }
        return 0.0f;
    }

    public ColorStateList getChipIconTint() {
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar != null) {
            return aVar.f19823I;
        }
        return null;
    }

    public float getChipMinHeight() {
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar != null) {
            return aVar.f19809A;
        }
        return 0.0f;
    }

    public float getChipStartPadding() {
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar != null) {
            return aVar.f19838X;
        }
        return 0.0f;
    }

    public ColorStateList getChipStrokeColor() {
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar != null) {
            return aVar.f19813C;
        }
        return null;
    }

    public float getChipStrokeWidth() {
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar != null) {
            return aVar.f19815D;
        }
        return 0.0f;
    }

    @Deprecated
    public CharSequence getChipText() {
        return getText();
    }

    public Drawable getCloseIcon() {
        Drawable drawable;
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar == null || (drawable = aVar.f19827M) == null) {
            return null;
        }
        return p334v0.a.b(drawable);
    }

    public CharSequence getCloseIconContentDescription() {
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar != null) {
            return aVar.f19831Q;
        }
        return null;
    }

    public float getCloseIconEndPadding() {
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar != null) {
            return aVar.f19844d0;
        }
        return 0.0f;
    }

    public float getCloseIconSize() {
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar != null) {
            return aVar.f19830P;
        }
        return 0.0f;
    }

    public float getCloseIconStartPadding() {
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar != null) {
            return aVar.f19843c0;
        }
        return 0.0f;
    }

    public ColorStateList getCloseIconTint() {
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar != null) {
            return aVar.f19829O;
        }
        return null;
    }

    @Override // android.widget.TextView
    public TextUtils.TruncateAt getEllipsize() {
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar != null) {
            return aVar.f19814C0;
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public final void getFocusedRect(@NonNull Rect rect) {
        if (this.f19801t) {
            b bVar = this.f19800s;
            if (bVar.f4847l == 1 || bVar.f4846k == 1) {
                rect.set(getCloseIconTouchBoundsInt());
                return;
            }
        }
        super.getFocusedRect(rect);
    }

    public i getHideMotionSpec() {
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar != null) {
            return aVar.f19837W;
        }
        return null;
    }

    public float getIconEndPadding() {
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar != null) {
            return aVar.f19840Z;
        }
        return 0.0f;
    }

    public float getIconStartPadding() {
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar != null) {
            return aVar.f19839Y;
        }
        return 0.0f;
    }

    public ColorStateList getRippleColor() {
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar != null) {
            return aVar.f19817E;
        }
        return null;
    }

    @NonNull
    public l getShapeAppearanceModel() {
        return this.f19786e.f370a.f394a;
    }

    public i getShowMotionSpec() {
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar != null) {
            return aVar.f19836V;
        }
        return null;
    }

    public float getTextEndPadding() {
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar != null) {
            return aVar.f19842b0;
        }
        return 0.0f;
    }

    public float getTextStartPadding() {
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar != null) {
            return aVar.f19841a0;
        }
        return 0.0f;
    }

    public final void h() {
        com.google.android.material.chip.a aVar;
        if (TextUtils.isEmpty(getText()) || (aVar = this.f19786e) == null) {
            return;
        }
        int iA = (int) (aVar.A() + aVar.f19845e0 + aVar.f19842b0);
        com.google.android.material.chip.a aVar2 = this.f19786e;
        int iZ = (int) (aVar2.z() + aVar2.f19838X + aVar2.f19841a0);
        if (this.f19787f != null) {
            Rect rect = new Rect();
            this.f19787f.getPadding(rect);
            iZ += rect.left;
            iA += rect.right;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        WeakHashMap<View, V> weakHashMap = L.f1469a;
        setPaddingRelative(iZ, paddingTop, iA, paddingBottom);
    }

    public final void i() {
        TextPaint paint = getPaint();
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar != null) {
            paint.drawableState = aVar.getState();
        }
        d textAppearance = getTextAppearance();
        if (textAppearance != null) {
            textAppearance.e(getContext(), paint, this.f19804w);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        B6.i.b(this, this.f19786e);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 2);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f19784y);
        }
        if (e()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f19785z);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z10, int i10, Rect rect) {
        super.onFocusChanged(z10, i10, rect);
        if (this.f19801t) {
            b bVar = this.f19800s;
            int i11 = bVar.f4847l;
            if (i11 != Integer.MIN_VALUE) {
                bVar.j(i11);
            }
            if (z10) {
                bVar.m(i10, rect);
            }
        }
    }

    @Override // android.view.View
    public final boolean onHoverEvent(@NonNull MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 7) {
            setCloseIconHovered(getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()));
        } else if (actionMasked == 10) {
            setCloseIconHovered(false);
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(@NonNull AccessibilityNodeInfo accessibilityNodeInfo) {
        int i10;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getAccessibilityClassName());
        accessibilityNodeInfo.setCheckable(e());
        accessibilityNodeInfo.setClickable(isClickable());
        if (getParent() instanceof c) {
            c cVar = (c) getParent();
            h hVarM = h.m(accessibilityNodeInfo);
            if (cVar.f36132c) {
                int i11 = 0;
                int i12 = 0;
                while (true) {
                    if (i11 >= cVar.getChildCount()) {
                        i12 = -1;
                        break;
                    }
                    View childAt = cVar.getChildAt(i11);
                    if ((childAt instanceof Chip) && cVar.getChildAt(i11).getVisibility() == 0) {
                        if (((Chip) childAt) == this) {
                            break;
                        } else {
                            i12++;
                        }
                    }
                    i11++;
                }
                i10 = i12;
            } else {
                i10 = -1;
            }
            Object tag = getTag(com.citymarket.nuevaapp.R.id.row_index_key);
            hVarM.l(new h.f(AccessibilityNodeInfo.CollectionItemInfo.obtain(tag instanceof Integer ? ((Integer) tag).intValue() : -1, 1, i10, 1, false, isChecked())));
        }
    }

    @Override // android.widget.Button, android.widget.TextView, android.view.View
    @TargetApi(24)
    public final PointerIcon onResolvePointerIcon(@NonNull MotionEvent motionEvent, int i10) {
        return (getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()) && isEnabled()) ? PointerIcon.getSystemIcon(getContext(), CommonCode.BusInterceptor.PRIVACY_CANCEL) : super.onResolvePointerIcon(motionEvent, i10);
    }

    @Override // android.widget.TextView, android.view.View
    @TargetApi(17)
    public final void onRtlPropertiesChanged(int i10) {
        super.onRtlPropertiesChanged(i10);
        if (this.f19797p != i10) {
            this.f19797p = i10;
            h();
        }
    }

    @Override // android.widget.TextView, android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public final boolean onTouchEvent(@NonNull MotionEvent motionEvent) {
        boolean z10;
        int actionMasked = motionEvent.getActionMasked();
        boolean zContains = getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY());
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                    }
                } else if (this.f19793l) {
                    if (!zContains) {
                        setCloseIconPressed(false);
                    }
                    z10 = true;
                }
                z10 = false;
            } else {
                if (this.f19793l) {
                    playSoundEffect(0);
                    View.OnClickListener onClickListener = this.f19789h;
                    if (onClickListener != null) {
                        onClickListener.onClick(this);
                    }
                    if (this.f19801t) {
                        this.f19800s.t(1, 1);
                    }
                    z10 = true;
                }
                setCloseIconPressed(false);
            }
            z10 = false;
            setCloseIconPressed(false);
        } else if (zContains) {
            setCloseIconPressed(true);
            z10 = true;
        } else {
            z10 = false;
        }
        return z10 || super.onTouchEvent(motionEvent);
    }

    public void setAccessibilityClassName(CharSequence charSequence) {
        this.f19799r = charSequence;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f19788g) {
            super.setBackground(drawable);
        } else {
            Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        Log.w("Chip", "Do not set the background color; Chip manages its own background drawable.");
    }

    @Override // p253q.C3161f, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f19788g) {
            super.setBackgroundDrawable(drawable);
        } else {
            Log.w("Chip", "Do not set the background drawable; Chip manages its own background drawable.");
        }
    }

    @Override // p253q.C3161f, android.view.View
    public void setBackgroundResource(int i10) {
        Log.w("Chip", "Do not set the background resource; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        Log.w("Chip", "Do not set the background tint list; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        Log.w("Chip", "Do not set the background tint mode; Chip manages its own background drawable.");
    }

    public void setCheckable(boolean z10) {
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar != null) {
            aVar.H(z10);
        }
    }

    public void setCheckableResource(int i10) {
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar != null) {
            aVar.H(aVar.f19846f0.getResources().getBoolean(i10));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z10) {
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar == null) {
            this.f19792k = z10;
        } else if (aVar.f19832R) {
            super.setChecked(z10);
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar != null) {
            aVar.I(drawable);
        }
    }

    @Deprecated
    public void setCheckedIconEnabled(boolean z10) {
        setCheckedIconVisible(z10);
    }

    @Deprecated
    public void setCheckedIconEnabledResource(int i10) {
        setCheckedIconVisible(i10);
    }

    public void setCheckedIconResource(int i10) {
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar != null) {
            aVar.I(p175l.a.a(aVar.f19846f0, i10));
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar != null) {
            aVar.J(colorStateList);
        }
    }

    public void setCheckedIconTintResource(int i10) {
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar != null) {
            aVar.J(p270r0.a.b(aVar.f19846f0, i10));
        }
    }

    public void setCheckedIconVisible(int i10) {
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar != null) {
            aVar.K(aVar.f19846f0.getResources().getBoolean(i10));
        }
    }

    public void setCheckedIconVisible(boolean z10) {
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar != null) {
            aVar.K(z10);
        }
    }

    public void setChipBackgroundColor(ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar == null || aVar.f19867z == colorStateList) {
            return;
        }
        aVar.f19867z = colorStateList;
        aVar.onStateChange(aVar.getState());
    }

    public void setChipBackgroundColorResource(int i10) {
        ColorStateList colorStateListB;
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar == null || aVar.f19867z == (colorStateListB = p270r0.a.b(aVar.f19846f0, i10))) {
            return;
        }
        aVar.f19867z = colorStateListB;
        aVar.onStateChange(aVar.getState());
    }

    @Deprecated
    public void setChipCornerRadius(float f10) {
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar != null) {
            aVar.L(f10);
        }
    }

    @Deprecated
    public void setChipCornerRadiusResource(int i10) {
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar != null) {
            aVar.L(aVar.f19846f0.getResources().getDimension(i10));
        }
    }

    public void setChipDrawable(@NonNull com.google.android.material.chip.a aVar) {
        com.google.android.material.chip.a aVar2 = this.f19786e;
        if (aVar2 != aVar) {
            if (aVar2 != null) {
                aVar2.f19812B0 = new WeakReference<>(null);
            }
            this.f19786e = aVar;
            aVar.f19816D0 = false;
            aVar.f19812B0 = new WeakReference<>(this);
            c(this.f19798q);
        }
    }

    public void setChipEndPadding(float f10) {
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar == null || aVar.f19845e0 == f10) {
            return;
        }
        aVar.f19845e0 = f10;
        aVar.invalidateSelf();
        aVar.F();
    }

    public void setChipEndPaddingResource(int i10) {
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar != null) {
            float dimension = aVar.f19846f0.getResources().getDimension(i10);
            if (aVar.f19845e0 != dimension) {
                aVar.f19845e0 = dimension;
                aVar.invalidateSelf();
                aVar.F();
            }
        }
    }

    public void setChipIcon(Drawable drawable) {
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar != null) {
            aVar.M(drawable);
        }
    }

    @Deprecated
    public void setChipIconEnabled(boolean z10) {
        setChipIconVisible(z10);
    }

    @Deprecated
    public void setChipIconEnabledResource(int i10) {
        setChipIconVisible(i10);
    }

    public void setChipIconResource(int i10) {
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar != null) {
            aVar.M(p175l.a.a(aVar.f19846f0, i10));
        }
    }

    public void setChipIconSize(float f10) {
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar != null) {
            aVar.N(f10);
        }
    }

    public void setChipIconSizeResource(int i10) {
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar != null) {
            aVar.N(aVar.f19846f0.getResources().getDimension(i10));
        }
    }

    public void setChipIconTint(ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar != null) {
            aVar.O(colorStateList);
        }
    }

    public void setChipIconTintResource(int i10) {
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar != null) {
            aVar.O(p270r0.a.b(aVar.f19846f0, i10));
        }
    }

    public void setChipIconVisible(int i10) {
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar != null) {
            aVar.P(aVar.f19846f0.getResources().getBoolean(i10));
        }
    }

    public void setChipIconVisible(boolean z10) {
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar != null) {
            aVar.P(z10);
        }
    }

    public void setChipMinHeight(float f10) {
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar == null || aVar.f19809A == f10) {
            return;
        }
        aVar.f19809A = f10;
        aVar.invalidateSelf();
        aVar.F();
    }

    public void setChipMinHeightResource(int i10) {
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar != null) {
            float dimension = aVar.f19846f0.getResources().getDimension(i10);
            if (aVar.f19809A != dimension) {
                aVar.f19809A = dimension;
                aVar.invalidateSelf();
                aVar.F();
            }
        }
    }

    public void setChipStartPadding(float f10) {
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar == null || aVar.f19838X == f10) {
            return;
        }
        aVar.f19838X = f10;
        aVar.invalidateSelf();
        aVar.F();
    }

    public void setChipStartPaddingResource(int i10) {
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar != null) {
            float dimension = aVar.f19846f0.getResources().getDimension(i10);
            if (aVar.f19838X != dimension) {
                aVar.f19838X = dimension;
                aVar.invalidateSelf();
                aVar.F();
            }
        }
    }

    public void setChipStrokeColor(ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar != null) {
            aVar.Q(colorStateList);
        }
    }

    public void setChipStrokeColorResource(int i10) {
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar != null) {
            aVar.Q(p270r0.a.b(aVar.f19846f0, i10));
        }
    }

    public void setChipStrokeWidth(float f10) {
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar != null) {
            aVar.R(f10);
        }
    }

    public void setChipStrokeWidthResource(int i10) {
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar != null) {
            aVar.R(aVar.f19846f0.getResources().getDimension(i10));
        }
    }

    @Deprecated
    public void setChipText(CharSequence charSequence) {
        setText(charSequence);
    }

    @Deprecated
    public void setChipTextResource(int i10) {
        setText(getResources().getString(i10));
    }

    public void setCloseIcon(Drawable drawable) {
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar != null) {
            aVar.S(drawable);
        }
        f();
    }

    public void setCloseIconContentDescription(CharSequence charSequence) {
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar == null || aVar.f19831Q == charSequence) {
            return;
        }
        C0.a aVarC = C0.a.c();
        aVar.f19831Q = aVarC.d(charSequence, aVarC.f917c);
        aVar.invalidateSelf();
    }

    @Deprecated
    public void setCloseIconEnabled(boolean z10) {
        setCloseIconVisible(z10);
    }

    @Deprecated
    public void setCloseIconEnabledResource(int i10) {
        setCloseIconVisible(i10);
    }

    public void setCloseIconEndPadding(float f10) {
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar != null) {
            aVar.T(f10);
        }
    }

    public void setCloseIconEndPaddingResource(int i10) {
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar != null) {
            aVar.T(aVar.f19846f0.getResources().getDimension(i10));
        }
    }

    public void setCloseIconResource(int i10) {
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar != null) {
            aVar.S(p175l.a.a(aVar.f19846f0, i10));
        }
        f();
    }

    public void setCloseIconSize(float f10) {
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar != null) {
            aVar.U(f10);
        }
    }

    public void setCloseIconSizeResource(int i10) {
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar != null) {
            aVar.U(aVar.f19846f0.getResources().getDimension(i10));
        }
    }

    public void setCloseIconStartPadding(float f10) {
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar != null) {
            aVar.V(f10);
        }
    }

    public void setCloseIconStartPaddingResource(int i10) {
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar != null) {
            aVar.V(aVar.f19846f0.getResources().getDimension(i10));
        }
    }

    public void setCloseIconTint(ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar != null) {
            aVar.W(colorStateList);
        }
    }

    public void setCloseIconTintResource(int i10) {
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar != null) {
            aVar.W(p270r0.a.b(aVar.f19846f0, i10));
        }
    }

    public void setCloseIconVisible(int i10) {
        setCloseIconVisible(getResources().getBoolean(i10));
    }

    public void setCloseIconVisible(boolean z10) {
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar != null) {
            aVar.X(z10);
        }
        f();
    }

    @Override // p253q.C3161f, android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
    }

    @Override // p253q.C3161f, android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(int i10, int i11, int i12, int i13) {
        if (i10 != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i12 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(i10, i11, i12, i13);
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(int i10, int i11, int i12, int i13) {
        if (i10 != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i12 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesWithIntrinsicBounds(i10, i11, i12, i13);
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set right drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar != null) {
            aVar.m(f10);
        }
    }

    @Override // android.widget.TextView
    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        if (this.f19786e == null) {
            return;
        }
        if (truncateAt == TextUtils.TruncateAt.MARQUEE) {
            throw new UnsupportedOperationException("Text within a chip are not allowed to scroll.");
        }
        super.setEllipsize(truncateAt);
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar != null) {
            aVar.f19814C0 = truncateAt;
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z10) {
        this.f19796o = z10;
        c(this.f19798q);
    }

    @Override // android.widget.TextView
    public void setGravity(int i10) {
        if (i10 != 8388627) {
            Log.w("Chip", "Chip text must be vertically center and start aligned");
        } else {
            super.setGravity(i10);
        }
    }

    public void setHideMotionSpec(i iVar) {
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar != null) {
            aVar.f19837W = iVar;
        }
    }

    public void setHideMotionSpecResource(int i10) {
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar != null) {
            aVar.f19837W = i.b(aVar.f19846f0, i10);
        }
    }

    public void setIconEndPadding(float f10) {
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar != null) {
            aVar.Y(f10);
        }
    }

    public void setIconEndPaddingResource(int i10) {
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar != null) {
            aVar.Y(aVar.f19846f0.getResources().getDimension(i10));
        }
    }

    public void setIconStartPadding(float f10) {
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar != null) {
            aVar.Z(f10);
        }
    }

    public void setIconStartPaddingResource(int i10) {
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar != null) {
            aVar.Z(aVar.f19846f0.getResources().getDimension(i10));
        }
    }

    @Override // p308t6.k
    public void setInternalOnCheckedChangeListener(k.a<Chip> aVar) {
        this.f19791j = aVar;
    }

    @Override // android.view.View
    public void setLayoutDirection(int i10) {
        if (this.f19786e == null) {
            return;
        }
        super.setLayoutDirection(i10);
    }

    @Override // android.widget.TextView
    public void setLines(int i10) {
        if (i10 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setLines(i10);
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i10) {
        if (i10 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMaxLines(i10);
    }

    @Override // android.widget.TextView
    public void setMaxWidth(int i10) {
        super.setMaxWidth(i10);
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar != null) {
            aVar.f19818E0 = i10;
        }
    }

    @Override // android.widget.TextView
    public void setMinLines(int i10) {
        if (i10 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMinLines(i10);
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f19790i = onCheckedChangeListener;
    }

    public void setOnCloseIconClickListener(View.OnClickListener onClickListener) {
        this.f19789h = onClickListener;
        f();
    }

    public void setRippleColor(ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar != null) {
            aVar.a0(colorStateList);
        }
        this.f19786e.getClass();
        g();
    }

    public void setRippleColorResource(int i10) {
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar != null) {
            aVar.a0(p270r0.a.b(aVar.f19846f0, i10));
            this.f19786e.getClass();
            g();
        }
    }

    @Override // B6.q
    public void setShapeAppearanceModel(@NonNull l lVar) {
        this.f19786e.setShapeAppearanceModel(lVar);
    }

    public void setShowMotionSpec(i iVar) {
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar != null) {
            aVar.f19836V = iVar;
        }
    }

    public void setShowMotionSpecResource(int i10) {
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar != null) {
            aVar.f19836V = i.b(aVar.f19846f0, i10);
        }
    }

    @Override // android.widget.TextView
    public void setSingleLine(boolean z10) {
        if (!z10) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setSingleLine(z10);
    }

    @Override // android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar == null) {
            return;
        }
        if (charSequence == null) {
            charSequence = "";
        }
        super.setText(aVar.f19816D0 ? null : charSequence, bufferType);
        com.google.android.material.chip.a aVar2 = this.f19786e;
        if (aVar2 == null || TextUtils.equals(aVar2.f19819F, charSequence)) {
            return;
        }
        aVar2.f19819F = charSequence;
        aVar2.f19852l0.f36165d = true;
        aVar2.invalidateSelf();
        aVar2.F();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int i10) {
        super.setTextAppearance(i10);
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar != null) {
            aVar.b0(new d(aVar.f19846f0, i10));
        }
        i();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i10) {
        super.setTextAppearance(context, i10);
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar != null) {
            aVar.b0(new d(aVar.f19846f0, i10));
        }
        i();
    }

    public void setTextAppearance(d dVar) {
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar != null) {
            aVar.b0(dVar);
        }
        i();
    }

    public void setTextAppearanceResource(int i10) {
        setTextAppearance(getContext(), i10);
    }

    public void setTextEndPadding(float f10) {
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar == null || aVar.f19842b0 == f10) {
            return;
        }
        aVar.f19842b0 = f10;
        aVar.invalidateSelf();
        aVar.F();
    }

    public void setTextEndPaddingResource(int i10) {
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar != null) {
            float dimension = aVar.f19846f0.getResources().getDimension(i10);
            if (aVar.f19842b0 != dimension) {
                aVar.f19842b0 = dimension;
                aVar.invalidateSelf();
                aVar.F();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setTextSize(int i10, float f10) {
        super.setTextSize(i10, f10);
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar != null) {
            float fApplyDimension = TypedValue.applyDimension(i10, f10, getResources().getDisplayMetrics());
            p308t6.q qVar = aVar.f19852l0;
            d dVar = qVar.f36167f;
            if (dVar != null) {
                dVar.f37370k = fApplyDimension;
                qVar.f36162a.setTextSize(fApplyDimension);
                aVar.a();
            }
        }
        i();
    }

    public void setTextStartPadding(float f10) {
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar == null || aVar.f19841a0 == f10) {
            return;
        }
        aVar.f19841a0 = f10;
        aVar.invalidateSelf();
        aVar.F();
    }

    public void setTextStartPaddingResource(int i10) {
        com.google.android.material.chip.a aVar = this.f19786e;
        if (aVar != null) {
            float dimension = aVar.f19846f0.getResources().getDimension(i10);
            if (aVar.f19841a0 != dimension) {
                aVar.f19841a0 = dimension;
                aVar.invalidateSelf();
                aVar.F();
            }
        }
    }
}
