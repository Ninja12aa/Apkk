package com.google.android.material.datepicker;

import E0.L;
import E0.V;
import E0.Y;
import E0.c0;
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
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.fragment.app.C1464a;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC1469f;
import com.citymarket.nuevaapp.R;
import com.google.android.material.internal.CheckableImageButton;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: MaterialDatePicker.java */
/* JADX INFO: loaded from: classes.dex */
public final class p<S> extends DialogInterfaceOnCancelListenerC1469f {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public int f19941A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public CharSequence f19942B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public boolean f19943C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public int f19944D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public int f19945E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public CharSequence f19946F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public int f19947G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public CharSequence f19948H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public int f19949I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public CharSequence f19950J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public int f19951K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public CharSequence f19952L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public TextView f19953M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public TextView f19954N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public CheckableImageButton f19955O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public B6.g f19956P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public Button f19957Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public boolean f19958R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public CharSequence f19959S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public CharSequence f19960T;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final LinkedHashSet<r<? super S>> f19961q = new LinkedHashSet<>();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final LinkedHashSet<View.OnClickListener> f19962r = new LinkedHashSet<>();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final LinkedHashSet<DialogInterface.OnCancelListener> f19963s = new LinkedHashSet<>();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final LinkedHashSet<DialogInterface.OnDismissListener> f19964t = new LinkedHashSet<>();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f19965u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public InterfaceC2362d<S> f19966v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public y<S> f19967w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public C2359a f19968x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public f f19969y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public MaterialCalendar<S> f19970z;

    /* JADX INFO: compiled from: MaterialDatePicker.java */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            p pVar = p.this;
            for (r<? super S> rVar : pVar.f19961q) {
                pVar.h().c();
                rVar.a();
            }
            pVar.f(false, false);
        }
    }

    /* JADX INFO: compiled from: MaterialDatePicker.java */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            p pVar = p.this;
            Iterator<View.OnClickListener> it = pVar.f19962r.iterator();
            while (it.hasNext()) {
                it.next().onClick(view);
            }
            pVar.f(false, false);
        }
    }

    /* JADX INFO: compiled from: MaterialDatePicker.java */
    public class c extends x<S> {
        public c() {
        }

        @Override // com.google.android.material.datepicker.x
        public final void a(S s10) {
            p pVar = p.this;
            InterfaceC2362d<S> interfaceC2362dH = pVar.h();
            pVar.getContext();
            String strD = interfaceC2362dH.D();
            TextView textView = pVar.f19954N;
            InterfaceC2362d<S> interfaceC2362dH2 = pVar.h();
            pVar.requireContext();
            textView.setContentDescription(interfaceC2362dH2.F0());
            pVar.f19954N.setText(strD);
            pVar.f19957Q.setEnabled(pVar.h().C0());
        }
    }

    public static int i(@NonNull Context context) {
        Resources resources = context.getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_content_padding);
        t tVarF = t.f();
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.mtrl_calendar_day_width);
        int dimensionPixelOffset2 = resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_month_horizontal_padding);
        int i10 = tVarF.f19984d;
        return ((i10 - 1) * dimensionPixelOffset2) + (dimensionPixelSize * i10) + (dimensionPixelOffset * 2);
    }

    public static boolean j(@NonNull Context context, int i10) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(p371x6.b.c(context, R.attr.materialCalendarStyle, MaterialCalendar.class.getCanonicalName()).data, new int[]{i10});
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        return z10;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1469f
    @NonNull
    public final Dialog g() {
        Context contextRequireContext = requireContext();
        requireContext();
        int iQ0 = this.f19965u;
        if (iQ0 == 0) {
            iQ0 = h().q0();
        }
        Dialog dialog = new Dialog(contextRequireContext, iQ0);
        Context context = dialog.getContext();
        this.f19943C = j(context, android.R.attr.windowFullscreen);
        this.f19956P = new B6.g(context, null, R.attr.materialCalendarStyle, R.style.Widget_MaterialComponents_MaterialCalendar);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, p006a6.a.f10571u, R.attr.materialCalendarStyle, R.style.Widget_MaterialComponents_MaterialCalendar);
        int color = typedArrayObtainStyledAttributes.getColor(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.f19956P.k(context);
        this.f19956P.n(ColorStateList.valueOf(color));
        B6.g gVar = this.f19956P;
        View decorView = dialog.getWindow().getDecorView();
        WeakHashMap<View, V> weakHashMap = L.f1469a;
        gVar.m(L.d.i(decorView));
        return dialog;
    }

    public final InterfaceC2362d<S> h() {
        if (this.f19966v == null) {
            this.f19966v = (InterfaceC2362d) getArguments().getParcelable("DATE_SELECTOR_KEY");
        }
        return this.f19966v;
    }

    public final void k() {
        requireContext();
        int iQ0 = this.f19965u;
        if (iQ0 == 0) {
            iQ0 = h().q0();
        }
        InterfaceC2362d<S> interfaceC2362dH = h();
        C2359a c2359a = this.f19968x;
        f fVar = this.f19969y;
        s materialCalendar = new MaterialCalendar<>();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", iQ0);
        bundle.putParcelable("GRID_SELECTOR_KEY", interfaceC2362dH);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", c2359a);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", fVar);
        bundle.putParcelable("CURRENT_MONTH_KEY", c2359a.f19898d);
        materialCalendar.setArguments(bundle);
        this.f19970z = materialCalendar;
        if (this.f19944D == 1) {
            InterfaceC2362d<S> interfaceC2362dH2 = h();
            C2359a c2359a2 = this.f19968x;
            s sVar = new s();
            Bundle bundle2 = new Bundle();
            bundle2.putInt("THEME_RES_ID_KEY", iQ0);
            bundle2.putParcelable("DATE_SELECTOR_KEY", interfaceC2362dH2);
            bundle2.putParcelable("CALENDAR_CONSTRAINTS_KEY", c2359a2);
            sVar.setArguments(bundle2);
            materialCalendar = sVar;
        }
        this.f19967w = materialCalendar;
        this.f19953M.setText((this.f19944D == 1 && getResources().getConfiguration().orientation == 2) ? this.f19960T : this.f19959S);
        InterfaceC2362d<S> interfaceC2362dH3 = h();
        getContext();
        String strD = interfaceC2362dH3.D();
        TextView textView = this.f19954N;
        InterfaceC2362d<S> interfaceC2362dH4 = h();
        requireContext();
        textView.setContentDescription(interfaceC2362dH4.F0());
        this.f19954N.setText(strD);
        androidx.fragment.app.t childFragmentManager = getChildFragmentManager();
        childFragmentManager.getClass();
        C1464a c1464a = new C1464a(childFragmentManager);
        c1464a.c(R.id.mtrl_calendar_frame, this.f19967w, null, 2);
        if (c1464a.f14906g) {
            throw new IllegalStateException("This transaction is already being added to the back stack");
        }
        c1464a.f14984q.B(c1464a, false);
        this.f19967w.e(new c());
    }

    public final void l(@NonNull CheckableImageButton checkableImageButton) {
        this.f19955O.setContentDescription(this.f19944D == 1 ? checkableImageButton.getContext().getString(R.string.mtrl_picker_toggle_to_calendar_input_mode) : checkableImageButton.getContext().getString(R.string.mtrl_picker_toggle_to_text_input_mode));
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1469f, android.content.DialogInterface.OnCancelListener
    public final void onCancel(@NonNull DialogInterface dialogInterface) {
        Iterator<DialogInterface.OnCancelListener> it = this.f19963s.iterator();
        while (it.hasNext()) {
            it.next().onCancel(dialogInterface);
        }
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1469f, androidx.fragment.app.ComponentCallbacksC1470g
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.f19965u = bundle.getInt("OVERRIDE_THEME_RES_ID");
        this.f19966v = (InterfaceC2362d) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.f19968x = (C2359a) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.f19969y = (f) bundle.getParcelable("DAY_VIEW_DECORATOR_KEY");
        this.f19941A = bundle.getInt("TITLE_TEXT_RES_ID_KEY");
        this.f19942B = bundle.getCharSequence("TITLE_TEXT_KEY");
        this.f19944D = bundle.getInt("INPUT_MODE_KEY");
        this.f19945E = bundle.getInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY");
        this.f19946F = bundle.getCharSequence("POSITIVE_BUTTON_TEXT_KEY");
        this.f19947G = bundle.getInt("POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY");
        this.f19948H = bundle.getCharSequence("POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY");
        this.f19949I = bundle.getInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY");
        this.f19950J = bundle.getCharSequence("NEGATIVE_BUTTON_TEXT_KEY");
        this.f19951K = bundle.getInt("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY");
        this.f19952L = bundle.getCharSequence("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY");
        CharSequence text = this.f19942B;
        if (text == null) {
            text = requireContext().getResources().getText(this.f19941A);
        }
        this.f19959S = text;
        if (text != null) {
            CharSequence[] charSequenceArrSplit = TextUtils.split(String.valueOf(text), "\n");
            if (charSequenceArrSplit.length > 1) {
                text = charSequenceArrSplit[0];
            }
        } else {
            text = null;
        }
        this.f19960T = text;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC1470g
    @NonNull
    public final View onCreateView(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i10 = 1;
        View viewInflate = layoutInflater.inflate(this.f19943C ? R.layout.mtrl_picker_fullscreen : R.layout.mtrl_picker_dialog, viewGroup);
        Context context = viewInflate.getContext();
        if (this.f19943C) {
            viewInflate.findViewById(R.id.mtrl_calendar_frame).setLayoutParams(new LinearLayout.LayoutParams(i(context), -2));
        } else {
            viewInflate.findViewById(R.id.mtrl_calendar_main_pane).setLayoutParams(new LinearLayout.LayoutParams(i(context), -1));
        }
        TextView textView = (TextView) viewInflate.findViewById(R.id.mtrl_picker_header_selection_text);
        this.f19954N = textView;
        WeakHashMap<View, V> weakHashMap = L.f1469a;
        textView.setAccessibilityLiveRegion(1);
        this.f19955O = (CheckableImageButton) viewInflate.findViewById(R.id.mtrl_picker_header_toggle);
        this.f19953M = (TextView) viewInflate.findViewById(R.id.mtrl_picker_title_text);
        this.f19955O.setTag("TOGGLE_BUTTON_TAG");
        CheckableImageButton checkableImageButton = this.f19955O;
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{android.R.attr.state_checked}, p175l.a.a(context, R.drawable.material_ic_calendar_black_24dp));
        stateListDrawable.addState(new int[0], p175l.a.a(context, R.drawable.material_ic_edit_black_24dp));
        checkableImageButton.setImageDrawable(stateListDrawable);
        this.f19955O.setChecked(this.f19944D != 0);
        L.n(this.f19955O, null);
        l(this.f19955O);
        this.f19955O.setOnClickListener(new F6.k(this, i10));
        this.f19957Q = (Button) viewInflate.findViewById(R.id.confirm_button);
        if (h().C0()) {
            this.f19957Q.setEnabled(true);
        } else {
            this.f19957Q.setEnabled(false);
        }
        this.f19957Q.setTag("CONFIRM_BUTTON_TAG");
        CharSequence charSequence = this.f19946F;
        if (charSequence != null) {
            this.f19957Q.setText(charSequence);
        } else {
            int i11 = this.f19945E;
            if (i11 != 0) {
                this.f19957Q.setText(i11);
            }
        }
        CharSequence charSequence2 = this.f19948H;
        if (charSequence2 != null) {
            this.f19957Q.setContentDescription(charSequence2);
        } else if (this.f19947G != 0) {
            this.f19957Q.setContentDescription(getContext().getResources().getText(this.f19947G));
        }
        this.f19957Q.setOnClickListener(new a());
        Button button = (Button) viewInflate.findViewById(R.id.cancel_button);
        button.setTag("CANCEL_BUTTON_TAG");
        CharSequence charSequence3 = this.f19950J;
        if (charSequence3 != null) {
            button.setText(charSequence3);
        } else {
            int i12 = this.f19949I;
            if (i12 != 0) {
                button.setText(i12);
            }
        }
        CharSequence charSequence4 = this.f19952L;
        if (charSequence4 != null) {
            button.setContentDescription(charSequence4);
        } else if (this.f19951K != 0) {
            button.setContentDescription(getContext().getResources().getText(this.f19951K));
        }
        button.setOnClickListener(new b());
        return viewInflate;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1469f, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(@NonNull DialogInterface dialogInterface) {
        Iterator<DialogInterface.OnDismissListener> it = this.f19964t.iterator();
        while (it.hasNext()) {
            it.next().onDismiss(dialogInterface);
        }
        ViewGroup viewGroup = (ViewGroup) getView();
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        super.onDismiss(dialogInterface);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1469f, androidx.fragment.app.ComponentCallbacksC1470g
    public final void onSaveInstanceState(@NonNull Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("OVERRIDE_THEME_RES_ID", this.f19965u);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.f19966v);
        C2359a.b bVar = new C2359a.b(this.f19968x);
        MaterialCalendar<S> materialCalendar = this.f19970z;
        t tVar = materialCalendar == null ? null : materialCalendar.f19881f;
        if (tVar != null) {
            bVar.f19906c = Long.valueOf(tVar.f19986f);
        }
        Bundle bundle2 = new Bundle();
        bundle2.putParcelable("DEEP_COPY_VALIDATOR_KEY", bVar.f19908e);
        t tVarD = t.d(bVar.f19904a);
        t tVarD2 = t.d(bVar.f19905b);
        C2359a.c cVar = (C2359a.c) bundle2.getParcelable("DEEP_COPY_VALIDATOR_KEY");
        Long l9 = bVar.f19906c;
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", new C2359a(tVarD, tVarD2, cVar, l9 != null ? t.d(l9.longValue()) : null, bVar.f19907d, null));
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", this.f19969y);
        bundle.putInt("TITLE_TEXT_RES_ID_KEY", this.f19941A);
        bundle.putCharSequence("TITLE_TEXT_KEY", this.f19942B);
        bundle.putInt("INPUT_MODE_KEY", this.f19944D);
        bundle.putInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY", this.f19945E);
        bundle.putCharSequence("POSITIVE_BUTTON_TEXT_KEY", this.f19946F);
        bundle.putInt("POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY", this.f19947G);
        bundle.putCharSequence("POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY", this.f19948H);
        bundle.putInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY", this.f19949I);
        bundle.putCharSequence("NEGATIVE_BUTTON_TEXT_KEY", this.f19950J);
        bundle.putInt("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY", this.f19951K);
        bundle.putCharSequence("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY", this.f19952L);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1469f, androidx.fragment.app.ComponentCallbacksC1470g
    public final void onStart() {
        super.onStart();
        Dialog dialog = this.f15055l;
        if (dialog == null) {
            throw new IllegalStateException("DialogFragment " + this + " does not have a Dialog.");
        }
        Window window = dialog.getWindow();
        if (this.f19943C) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(this.f19956P);
            if (!this.f19958R) {
                View viewFindViewById = requireView().findViewById(R.id.fullscreen_header);
                ColorStateList colorStateListA = p244p6.b.a(viewFindViewById.getBackground());
                Integer numValueOf = colorStateListA != null ? Integer.valueOf(colorStateListA.getDefaultColor()) : null;
                int i10 = Build.VERSION.SDK_INT;
                boolean z10 = false;
                boolean z11 = numValueOf == null || numValueOf.intValue() == 0;
                int iB = p212n6.a.b(window.getContext(), android.R.attr.colorBackground, -16777216);
                if (z11) {
                    numValueOf = Integer.valueOf(iB);
                }
                if (i10 >= 30) {
                    Y.a(window, false);
                } else {
                    View decorView = window.getDecorView();
                    decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 1792);
                }
                window.getContext();
                int iD = i10 < 27 ? p318u0.a.d(p212n6.a.b(window.getContext(), android.R.attr.navigationBarColor, -16777216), 128) : 0;
                window.setStatusBarColor(0);
                window.setNavigationBarColor(iD);
                new c0(window, window.getDecorView()).f1561a.c(p212n6.a.c(0) || p212n6.a.c(numValueOf.intValue()));
                boolean zC = p212n6.a.c(iB);
                if (p212n6.a.c(iD) || (iD == 0 && zC)) {
                    z10 = true;
                }
                new c0(window, window.getDecorView()).f1561a.b(z10);
                q qVar = new q(this, viewFindViewById.getLayoutParams().height, viewFindViewById, viewFindViewById.getPaddingTop());
                WeakHashMap<View, V> weakHashMap = L.f1469a;
                L.d.u(viewFindViewById, qVar);
                this.f19958R = true;
            }
        } else {
            window.setLayout(-2, -2);
            int dimensionPixelOffset = getResources().getDimensionPixelOffset(R.dimen.mtrl_calendar_dialog_background_inset);
            Rect rect = new Rect(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
            window.setBackgroundDrawable(new InsetDrawable((Drawable) this.f19956P, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset));
            View decorView2 = window.getDecorView();
            Dialog dialog2 = this.f15055l;
            if (dialog2 == null) {
                throw new IllegalStateException("DialogFragment " + this + " does not have a Dialog.");
            }
            decorView2.setOnTouchListener(new p228o6.a(dialog2, rect));
        }
        k();
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1469f, androidx.fragment.app.ComponentCallbacksC1470g
    public final void onStop() {
        this.f19967w.f20005a.clear();
        super.onStop();
    }
}
