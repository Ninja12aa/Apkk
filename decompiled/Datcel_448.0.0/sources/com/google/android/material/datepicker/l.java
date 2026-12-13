package com.google.android.material.datepicker;

import J2.Q;
import U.D;
import U.L;
import U.r0;
import U.s0;
import U.t0;
import U.u0;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsetsController;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.internal.CheckableImageButton;
import com.linn.datcel.R;
import java.util.Calendar;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import l0.DialogInterfaceOnCancelListenerC0958q;
import r2.AbstractC1192f;
import w0.AbstractC1404c;

/* loaded from: classes.dex */
public final class l<S> extends DialogInterfaceOnCancelListenerC0958q {

    /* renamed from: A0, reason: collision with root package name */
    public final LinkedHashSet f10400A0;

    /* renamed from: B0, reason: collision with root package name */
    public final LinkedHashSet f10401B0;

    /* renamed from: C0, reason: collision with root package name */
    public int f10402C0;

    /* renamed from: D0, reason: collision with root package name */
    public t f10403D0;

    /* renamed from: E0, reason: collision with root package name */
    public b f10404E0;

    /* renamed from: F0, reason: collision with root package name */
    public k f10405F0;

    /* renamed from: G0, reason: collision with root package name */
    public int f10406G0;

    /* renamed from: H0, reason: collision with root package name */
    public CharSequence f10407H0;

    /* renamed from: I0, reason: collision with root package name */
    public boolean f10408I0;

    /* renamed from: J0, reason: collision with root package name */
    public int f10409J0;

    /* renamed from: K0, reason: collision with root package name */
    public int f10410K0;

    /* renamed from: L0, reason: collision with root package name */
    public CharSequence f10411L0;

    /* renamed from: M0, reason: collision with root package name */
    public int f10412M0;

    /* renamed from: N0, reason: collision with root package name */
    public CharSequence f10413N0;

    /* renamed from: O0, reason: collision with root package name */
    public int f10414O0;

    /* renamed from: P0, reason: collision with root package name */
    public CharSequence f10415P0;

    /* renamed from: Q0, reason: collision with root package name */
    public int f10416Q0;

    /* renamed from: R0, reason: collision with root package name */
    public CharSequence f10417R0;

    /* renamed from: S0, reason: collision with root package name */
    public TextView f10418S0;

    /* renamed from: T0, reason: collision with root package name */
    public CheckableImageButton f10419T0;

    /* renamed from: U0, reason: collision with root package name */
    public i4.g f10420U0;

    /* renamed from: V0, reason: collision with root package name */
    public boolean f10421V0;

    /* renamed from: W0, reason: collision with root package name */
    public CharSequence f10422W0;

    /* renamed from: X0, reason: collision with root package name */
    public CharSequence f10423X0;

    public l() {
        new LinkedHashSet();
        new LinkedHashSet();
        this.f10400A0 = new LinkedHashSet();
        this.f10401B0 = new LinkedHashSet();
    }

    public static int e0(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_content_padding);
        Calendar b9 = w.b();
        b9.set(5, 1);
        Calendar a2 = w.a(b9);
        a2.get(2);
        a2.get(1);
        int maximum = a2.getMaximum(7);
        a2.getActualMaximum(5);
        a2.getTimeInMillis();
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.mtrl_calendar_day_width) * maximum;
        return ((maximum - 1) * resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_month_horizontal_padding)) + dimensionPixelSize + (dimensionPixelOffset * 2);
    }

    public static boolean f0(Context context, int i9) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(D2.e.A(R.attr.materialCalendarStyle, context, k.class.getCanonicalName()).data, new int[]{i9});
        boolean z8 = obtainStyledAttributes.getBoolean(0, false);
        obtainStyledAttributes.recycle();
        return z8;
    }

    @Override // l0.DialogInterfaceOnCancelListenerC0958q, l0.AbstractComponentCallbacksC0965x
    public final void D(Bundle bundle) {
        super.D(bundle);
        if (bundle == null) {
            bundle = this.f13999f;
        }
        this.f10402C0 = bundle.getInt("OVERRIDE_THEME_RES_ID");
        if (bundle.getParcelable("DATE_SELECTOR_KEY") != null) {
            throw new ClassCastException();
        }
        this.f10404E0 = (b) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        if (bundle.getParcelable("DAY_VIEW_DECORATOR_KEY") != null) {
            throw new ClassCastException();
        }
        this.f10406G0 = bundle.getInt("TITLE_TEXT_RES_ID_KEY");
        this.f10407H0 = bundle.getCharSequence("TITLE_TEXT_KEY");
        this.f10409J0 = bundle.getInt("INPUT_MODE_KEY");
        this.f10410K0 = bundle.getInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY");
        this.f10411L0 = bundle.getCharSequence("POSITIVE_BUTTON_TEXT_KEY");
        this.f10412M0 = bundle.getInt("POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY");
        this.f10413N0 = bundle.getCharSequence("POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY");
        this.f10414O0 = bundle.getInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY");
        this.f10415P0 = bundle.getCharSequence("NEGATIVE_BUTTON_TEXT_KEY");
        this.f10416Q0 = bundle.getInt("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY");
        this.f10417R0 = bundle.getCharSequence("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY");
        CharSequence charSequence = this.f10407H0;
        if (charSequence == null) {
            charSequence = U().getResources().getText(this.f10406G0);
        }
        this.f10422W0 = charSequence;
        if (charSequence != null) {
            CharSequence[] split = TextUtils.split(String.valueOf(charSequence), "\n");
            if (split.length > 1) {
                charSequence = split[0];
            }
        } else {
            charSequence = null;
        }
        this.f10423X0 = charSequence;
    }

    @Override // l0.AbstractComponentCallbacksC0965x
    public final View E(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(this.f10408I0 ? R.layout.mtrl_picker_fullscreen : R.layout.mtrl_picker_dialog, viewGroup);
        Context context = inflate.getContext();
        if (this.f10408I0) {
            inflate.findViewById(R.id.mtrl_calendar_frame).setLayoutParams(new LinearLayout.LayoutParams(e0(context), -2));
        } else {
            inflate.findViewById(R.id.mtrl_calendar_main_pane).setLayoutParams(new LinearLayout.LayoutParams(e0(context), -1));
        }
        TextView textView = (TextView) inflate.findViewById(R.id.mtrl_picker_header_selection_text);
        WeakHashMap weakHashMap = L.f6624a;
        textView.setAccessibilityLiveRegion(1);
        this.f10419T0 = (CheckableImageButton) inflate.findViewById(R.id.mtrl_picker_header_toggle);
        this.f10418S0 = (TextView) inflate.findViewById(R.id.mtrl_picker_title_text);
        this.f10419T0.setTag("TOGGLE_BUTTON_TAG");
        CheckableImageButton checkableImageButton = this.f10419T0;
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{android.R.attr.state_checked}, AbstractC1404c.l(context, R.drawable.material_ic_calendar_black_24dp));
        stateListDrawable.addState(new int[0], AbstractC1404c.l(context, R.drawable.material_ic_edit_black_24dp));
        checkableImageButton.setImageDrawable(stateListDrawable);
        this.f10419T0.setChecked(this.f10409J0 != 0);
        L.m(this.f10419T0, null);
        CheckableImageButton checkableImageButton2 = this.f10419T0;
        this.f10419T0.setContentDescription(this.f10409J0 == 1 ? checkableImageButton2.getContext().getString(R.string.mtrl_picker_toggle_to_calendar_input_mode) : checkableImageButton2.getContext().getString(R.string.mtrl_picker_toggle_to_text_input_mode));
        this.f10419T0.setOnClickListener(new Q(this, 2));
        d0();
        throw null;
    }

    @Override // l0.DialogInterfaceOnCancelListenerC0958q, l0.AbstractComponentCallbacksC0965x
    public final void M(Bundle bundle) {
        super.M(bundle);
        bundle.putInt("OVERRIDE_THEME_RES_ID", this.f10402C0);
        bundle.putParcelable("DATE_SELECTOR_KEY", null);
        b bVar = this.f10404E0;
        a aVar = new a();
        int i9 = a.f10362b;
        int i10 = a.f10362b;
        long j9 = bVar.f10364a.f10432f;
        long j10 = bVar.f10365b.f10432f;
        aVar.f10363a = Long.valueOf(bVar.f10367d.f10432f);
        k kVar = this.f10405F0;
        o oVar = kVar == null ? null : kVar.f10391n0;
        if (oVar != null) {
            aVar.f10363a = Long.valueOf(oVar.f10432f);
        }
        Bundle bundle2 = new Bundle();
        bundle2.putParcelable("DEEP_COPY_VALIDATOR_KEY", bVar.f10366c);
        o b9 = o.b(j9);
        o b10 = o.b(j10);
        d dVar = (d) bundle2.getParcelable("DEEP_COPY_VALIDATOR_KEY");
        Long l = aVar.f10363a;
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", new b(b9, b10, dVar, l == null ? null : o.b(l.longValue()), bVar.f10368e));
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", null);
        bundle.putInt("TITLE_TEXT_RES_ID_KEY", this.f10406G0);
        bundle.putCharSequence("TITLE_TEXT_KEY", this.f10407H0);
        bundle.putInt("INPUT_MODE_KEY", this.f10409J0);
        bundle.putInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY", this.f10410K0);
        bundle.putCharSequence("POSITIVE_BUTTON_TEXT_KEY", this.f10411L0);
        bundle.putInt("POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY", this.f10412M0);
        bundle.putCharSequence("POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY", this.f10413N0);
        bundle.putInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY", this.f10414O0);
        bundle.putCharSequence("NEGATIVE_BUTTON_TEXT_KEY", this.f10415P0);
        bundle.putInt("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY", this.f10416Q0);
        bundle.putCharSequence("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY", this.f10417R0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v7, types: [U.t0] */
    /* JADX WARN: Type inference failed for: r10v9, types: [U.t0] */
    /* JADX WARN: Type inference failed for: r2v20, types: [U.t0] */
    /* JADX WARN: Type inference failed for: r2v24, types: [U.t0] */
    @Override // l0.DialogInterfaceOnCancelListenerC0958q, l0.AbstractComponentCallbacksC0965x
    public final void N() {
        WindowInsetsController insetsController;
        r0 r0Var;
        WindowInsetsController insetsController2;
        r0 r0Var2;
        WindowInsetsController insetsController3;
        WindowInsetsController insetsController4;
        super.N();
        Dialog dialog = this.f13940v0;
        if (dialog == null) {
            throw new IllegalStateException("DialogFragment " + this + " does not have a Dialog.");
        }
        Window window = dialog.getWindow();
        if (this.f10408I0) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(this.f10420U0);
            if (!this.f10421V0) {
                View findViewById = V().findViewById(R.id.fullscreen_header);
                ColorStateList G8 = D3.c.G(findViewById.getBackground());
                Integer valueOf = G8 != null ? Integer.valueOf(G8.getDefaultColor()) : null;
                int i9 = Build.VERSION.SDK_INT;
                boolean z8 = false;
                boolean z9 = valueOf == null || valueOf.intValue() == 0;
                int f9 = AbstractC1192f.f(android.R.attr.colorBackground, -16777216, window.getContext());
                if (z9) {
                    valueOf = Integer.valueOf(f9);
                }
                if (i9 >= 35) {
                    M.c.d(window, false);
                } else if (i9 >= 30) {
                    M.c.c(window, false);
                } else {
                    View decorView = window.getDecorView();
                    decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 1792);
                }
                window.getContext();
                int d4 = i9 < 27 ? L.a.d(AbstractC1192f.f(android.R.attr.navigationBarColor, -16777216, window.getContext()), 128) : 0;
                window.setStatusBarColor(0);
                window.setNavigationBarColor(d4);
                boolean z10 = AbstractC1192f.j(0) || AbstractC1192f.j(valueOf.intValue());
                i4.e eVar = new i4.e(window.getDecorView());
                int i10 = Build.VERSION.SDK_INT;
                if (i10 >= 35) {
                    insetsController4 = window.getInsetsController();
                    ?? u0Var = new u0(insetsController4, eVar);
                    u0Var.f6716b = window;
                    r0Var = u0Var;
                } else if (i10 >= 30) {
                    insetsController = window.getInsetsController();
                    ?? t0Var = new t0(insetsController, eVar);
                    t0Var.f6716b = window;
                    r0Var = t0Var;
                } else {
                    r0Var = i10 >= 26 ? new s0(window, eVar) : new r0(window, eVar);
                }
                r0Var.q(z10);
                boolean j9 = AbstractC1192f.j(f9);
                if (AbstractC1192f.j(d4) || (d4 == 0 && j9)) {
                    z8 = true;
                }
                i4.e eVar2 = new i4.e(window.getDecorView());
                int i11 = Build.VERSION.SDK_INT;
                if (i11 >= 35) {
                    insetsController3 = window.getInsetsController();
                    ?? u0Var2 = new u0(insetsController3, eVar2);
                    u0Var2.f6716b = window;
                    r0Var2 = u0Var2;
                } else if (i11 >= 30) {
                    insetsController2 = window.getInsetsController();
                    ?? t0Var2 = new t0(insetsController2, eVar2);
                    t0Var2.f6716b = window;
                    r0Var2 = t0Var2;
                } else {
                    r0Var2 = i11 >= 26 ? new s0(window, eVar2) : new r0(window, eVar2);
                }
                r0Var2.p(z8);
                Q3.b bVar = new Q3.b(findViewById, findViewById.getLayoutParams().height, findViewById.getPaddingTop());
                WeakHashMap weakHashMap = L.f6624a;
                D.l(findViewById, bVar);
                this.f10421V0 = true;
            }
        } else {
            window.setLayout(-2, -2);
            int dimensionPixelOffset = t().getDimensionPixelOffset(R.dimen.mtrl_calendar_dialog_background_inset);
            Rect rect = new Rect(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
            window.setBackgroundDrawable(new InsetDrawable((Drawable) this.f10420U0, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset));
            View decorView2 = window.getDecorView();
            Dialog dialog2 = this.f13940v0;
            if (dialog2 == null) {
                throw new IllegalStateException("DialogFragment " + this + " does not have a Dialog.");
            }
            decorView2.setOnTouchListener(new Z3.a(dialog2, rect));
        }
        U();
        int i12 = this.f10402C0;
        if (i12 == 0) {
            d0();
            throw null;
        }
        d0();
        b bVar2 = this.f10404E0;
        k kVar = new k();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i12);
        bundle.putParcelable("GRID_SELECTOR_KEY", null);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", bVar2);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", null);
        bundle.putParcelable("CURRENT_MONTH_KEY", bVar2.f10367d);
        kVar.X(bundle);
        this.f10405F0 = kVar;
        t tVar = kVar;
        if (this.f10409J0 == 1) {
            d0();
            b bVar3 = this.f10404E0;
            t mVar = new m();
            Bundle bundle2 = new Bundle();
            bundle2.putInt("THEME_RES_ID_KEY", i12);
            bundle2.putParcelable("DATE_SELECTOR_KEY", null);
            bundle2.putParcelable("CALENDAR_CONSTRAINTS_KEY", bVar3);
            mVar.X(bundle2);
            tVar = mVar;
        }
        this.f10403D0 = tVar;
        this.f10418S0.setText((this.f10409J0 == 1 && t().getConfiguration().orientation == 2) ? this.f10423X0 : this.f10422W0);
        d0();
        throw null;
    }

    @Override // l0.DialogInterfaceOnCancelListenerC0958q, l0.AbstractComponentCallbacksC0965x
    public final void O() {
        this.f10403D0.f10446k0.clear();
        super.O();
    }

    @Override // l0.DialogInterfaceOnCancelListenerC0958q
    public final Dialog a0(Bundle bundle) {
        Context U8 = U();
        U();
        int i9 = this.f10402C0;
        if (i9 == 0) {
            d0();
            throw null;
        }
        Dialog dialog = new Dialog(U8, i9);
        Context context = dialog.getContext();
        this.f10408I0 = f0(context, android.R.attr.windowFullscreen);
        this.f10420U0 = new i4.g(context, null, R.attr.materialCalendarStyle, R.style.Widget_MaterialComponents_MaterialCalendar);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(null, O3.a.l, R.attr.materialCalendarStyle, R.style.Widget_MaterialComponents_MaterialCalendar);
        int color = obtainStyledAttributes.getColor(1, 0);
        obtainStyledAttributes.recycle();
        this.f10420U0.h(context);
        this.f10420U0.j(ColorStateList.valueOf(color));
        i4.g gVar = this.f10420U0;
        View decorView = dialog.getWindow().getDecorView();
        WeakHashMap weakHashMap = L.f6624a;
        gVar.i(D.e(decorView));
        return dialog;
    }

    public final void d0() {
        if (this.f13999f.getParcelable("DATE_SELECTOR_KEY") != null) {
            throw new ClassCastException();
        }
    }

    @Override // l0.DialogInterfaceOnCancelListenerC0958q, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        Iterator it = this.f10400A0.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnCancelListener) it.next()).onCancel(dialogInterface);
        }
    }

    @Override // l0.DialogInterfaceOnCancelListenerC0958q, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Iterator it = this.f10401B0.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnDismissListener) it.next()).onDismiss(dialogInterface);
        }
        ViewGroup viewGroup = (ViewGroup) this.f13984U;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        super.onDismiss(dialogInterface);
    }
}
