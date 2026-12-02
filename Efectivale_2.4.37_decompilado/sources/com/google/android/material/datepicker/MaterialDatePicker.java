package com.google.android.material.datepicker;

import android.R;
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
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.RestrictTo;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.h0;
import com.google.android.material.datepicker.CalendarConstraints;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.shape.MaterialShapeDrawable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class MaterialDatePicker<S> extends androidx.fragment.app.k {
    static final Object T = "CONFIRM_BUTTON_TAG";
    static final Object U = "CANCEL_BUTTON_TAG";
    static final Object V = "TOGGLE_BUTTON_TAG";
    private CalendarConstraints A;
    private DayViewDecorator B;
    private MaterialCalendar C;
    private int D;
    private CharSequence E;
    private boolean F;
    private int G;
    private int H;
    private CharSequence I;
    private int J;
    private CharSequence K;
    private TextView L;
    private TextView M;
    private CheckableImageButton N;
    private MaterialShapeDrawable O;
    private Button P;
    private boolean Q;
    private CharSequence R;
    private CharSequence S;

    /* renamed from: t, reason: collision with root package name */
    private final LinkedHashSet f9404t = new LinkedHashSet();

    /* renamed from: u, reason: collision with root package name */
    private final LinkedHashSet f9405u = new LinkedHashSet();

    /* renamed from: v, reason: collision with root package name */
    private final LinkedHashSet f9406v = new LinkedHashSet();

    /* renamed from: w, reason: collision with root package name */
    private final LinkedHashSet f9407w = new LinkedHashSet();

    /* renamed from: x, reason: collision with root package name */
    private int f9408x;

    /* renamed from: y, reason: collision with root package name */
    private DateSelector f9409y;

    /* renamed from: z, reason: collision with root package name */
    private n f9410z;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    /* loaded from: classes.dex */
    public @interface InputMode {
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Iterator it = MaterialDatePicker.this.f9404t.iterator();
            while (it.hasNext()) {
                ((MaterialPickerOnPositiveButtonClickListener) it.next()).a(MaterialDatePicker.this.R());
            }
            MaterialDatePicker.this.p();
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class b extends androidx.core.view.a {
        b() {
        }

        @Override // androidx.core.view.a
        public void g(View view, androidx.core.view.accessibility.p pVar) {
            super.g(view, pVar);
            pVar.f0(MaterialDatePicker.this.M().getError() + ", " + ((Object) pVar.w()));
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Iterator it = MaterialDatePicker.this.f9405u.iterator();
            while (it.hasNext()) {
                ((View.OnClickListener) it.next()).onClick(view);
            }
            MaterialDatePicker.this.p();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class d implements OnApplyWindowInsetsListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f9414a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f9415b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f9416c;

        d(int i6, View view, int i7) {
            this.f9414a = i6;
            this.f9415b = view;
            this.f9416c = i7;
        }

        @Override // androidx.core.view.OnApplyWindowInsetsListener
        public WindowInsetsCompat a(View view, WindowInsetsCompat windowInsetsCompat) {
            int i6 = windowInsetsCompat.f(WindowInsetsCompat.Type.d()).f2750b;
            if (this.f9414a >= 0) {
                this.f9415b.getLayoutParams().height = this.f9414a + i6;
                View view2 = this.f9415b;
                view2.setLayoutParams(view2.getLayoutParams());
            }
            View view3 = this.f9415b;
            view3.setPadding(view3.getPaddingLeft(), this.f9416c + i6, this.f9415b.getPaddingRight(), this.f9415b.getPaddingBottom());
            return windowInsetsCompat;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class e extends m {
        e() {
        }

        @Override // com.google.android.material.datepicker.m
        public void a() {
            MaterialDatePicker.this.P.setEnabled(false);
        }

        @Override // com.google.android.material.datepicker.m
        public void b(Object obj) {
            MaterialDatePicker materialDatePicker = MaterialDatePicker.this;
            materialDatePicker.Z(materialDatePicker.P());
            MaterialDatePicker.this.P.setEnabled(MaterialDatePicker.this.M().W());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MaterialDatePicker.this.P.setEnabled(MaterialDatePicker.this.M().W());
            MaterialDatePicker.this.N.toggle();
            MaterialDatePicker materialDatePicker = MaterialDatePicker.this;
            materialDatePicker.b0(materialDatePicker.N);
            MaterialDatePicker.this.Y();
        }
    }

    private static Drawable K(Context context) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_checked}, d.a.b(context, t2.e.f14772b));
        stateListDrawable.addState(new int[0], d.a.b(context, t2.e.f14773c));
        return stateListDrawable;
    }

    private void L(Window window) {
        if (this.Q) {
            return;
        }
        View findViewById = requireView().findViewById(t2.f.f14787g);
        com.google.android.material.internal.d.a(window, true, ViewUtils.c(findViewById), null);
        ViewCompat.C0(findViewById, new d(findViewById.getLayoutParams().height, findViewById, findViewById.getPaddingTop()));
        this.Q = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public DateSelector M() {
        if (this.f9409y == null) {
            this.f9409y = (DateSelector) getArguments().getParcelable("DATE_SELECTOR_KEY");
        }
        return this.f9409y;
    }

    private static CharSequence N(CharSequence charSequence) {
        if (charSequence != null) {
            String[] split = TextUtils.split(String.valueOf(charSequence), "\n");
            if (split.length > 1) {
                return split[0];
            }
            return charSequence;
        }
        return null;
    }

    private String O() {
        return M().B(requireContext());
    }

    private static int Q(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(t2.d.B);
        int i6 = Month.f().f9423g;
        return (dimensionPixelOffset * 2) + (resources.getDimensionPixelSize(t2.d.D) * i6) + ((i6 - 1) * resources.getDimensionPixelOffset(t2.d.H));
    }

    private int S(Context context) {
        int i6 = this.f9408x;
        if (i6 != 0) {
            return i6;
        }
        return M().S(context);
    }

    private void T(Context context) {
        boolean z6;
        this.N.setTag(V);
        this.N.setImageDrawable(K(context));
        CheckableImageButton checkableImageButton = this.N;
        if (this.G != 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        checkableImageButton.setChecked(z6);
        ViewCompat.p0(this.N, null);
        b0(this.N);
        this.N.setOnClickListener(new f());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean U(Context context) {
        return X(context, R.attr.windowFullscreen);
    }

    private boolean V() {
        if (getResources().getConfiguration().orientation == 2) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean W(Context context) {
        return X(context, t2.b.N);
    }

    static boolean X(Context context, int i6) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(e3.a.d(context, t2.b.f14731w, MaterialCalendar.class.getCanonicalName()), new int[]{i6});
        boolean z6 = obtainStyledAttributes.getBoolean(0, false);
        obtainStyledAttributes.recycle();
        return z6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Y() {
        n nVar;
        int S = S(requireContext());
        this.C = MaterialCalendar.E(M(), S, this.A, this.B);
        boolean isChecked = this.N.isChecked();
        if (isChecked) {
            nVar = j.o(M(), S, this.A);
        } else {
            nVar = this.C;
        }
        this.f9410z = nVar;
        a0(isChecked);
        Z(P());
        h0 p6 = getChildFragmentManager().p();
        p6.o(t2.f.f14805y, this.f9410z);
        p6.j();
        this.f9410z.m(new e());
    }

    private void a0(boolean z6) {
        CharSequence charSequence;
        TextView textView = this.L;
        if (z6 && V()) {
            charSequence = this.S;
        } else {
            charSequence = this.R;
        }
        textView.setText(charSequence);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b0(CheckableImageButton checkableImageButton) {
        String string;
        if (this.N.isChecked()) {
            string = checkableImageButton.getContext().getString(t2.i.I);
        } else {
            string = checkableImageButton.getContext().getString(t2.i.K);
        }
        this.N.setContentDescription(string);
    }

    public String P() {
        return M().b(getContext());
    }

    public final Object R() {
        return M().f0();
    }

    void Z(String str) {
        this.M.setContentDescription(O());
        this.M.setText(str);
    }

    @Override // androidx.fragment.app.k, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        Iterator it = this.f9406v.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnCancelListener) it.next()).onCancel(dialogInterface);
        }
        super.onCancel(dialogInterface);
    }

    @Override // androidx.fragment.app.k, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.f9408x = bundle.getInt("OVERRIDE_THEME_RES_ID");
        this.f9409y = (DateSelector) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.A = (CalendarConstraints) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.B = (DayViewDecorator) bundle.getParcelable("DAY_VIEW_DECORATOR_KEY");
        this.D = bundle.getInt("TITLE_TEXT_RES_ID_KEY");
        this.E = bundle.getCharSequence("TITLE_TEXT_KEY");
        this.G = bundle.getInt("INPUT_MODE_KEY");
        this.H = bundle.getInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY");
        this.I = bundle.getCharSequence("POSITIVE_BUTTON_TEXT_KEY");
        this.J = bundle.getInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY");
        this.K = bundle.getCharSequence("NEGATIVE_BUTTON_TEXT_KEY");
        CharSequence charSequence = this.E;
        if (charSequence == null) {
            charSequence = requireContext().getResources().getText(this.D);
        }
        this.R = charSequence;
        this.S = N(charSequence);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i6;
        if (this.F) {
            i6 = t2.h.f14832w;
        } else {
            i6 = t2.h.f14831v;
        }
        View inflate = layoutInflater.inflate(i6, viewGroup);
        Context context = inflate.getContext();
        DayViewDecorator dayViewDecorator = this.B;
        if (dayViewDecorator != null) {
            dayViewDecorator.i(context);
        }
        if (this.F) {
            inflate.findViewById(t2.f.f14805y).setLayoutParams(new LinearLayout.LayoutParams(Q(context), -2));
        } else {
            inflate.findViewById(t2.f.f14806z).setLayoutParams(new LinearLayout.LayoutParams(Q(context), -1));
        }
        TextView textView = (TextView) inflate.findViewById(t2.f.E);
        this.M = textView;
        ViewCompat.r0(textView, 1);
        this.N = (CheckableImageButton) inflate.findViewById(t2.f.F);
        this.L = (TextView) inflate.findViewById(t2.f.J);
        T(context);
        this.P = (Button) inflate.findViewById(t2.f.f14784d);
        if (M().W()) {
            this.P.setEnabled(true);
        } else {
            this.P.setEnabled(false);
        }
        this.P.setTag(T);
        CharSequence charSequence = this.I;
        if (charSequence != null) {
            this.P.setText(charSequence);
        } else {
            int i7 = this.H;
            if (i7 != 0) {
                this.P.setText(i7);
            }
        }
        this.P.setOnClickListener(new a());
        ViewCompat.p0(this.P, new b());
        Button button = (Button) inflate.findViewById(t2.f.f14781a);
        button.setTag(U);
        CharSequence charSequence2 = this.K;
        if (charSequence2 != null) {
            button.setText(charSequence2);
        } else {
            int i8 = this.J;
            if (i8 != 0) {
                button.setText(i8);
            }
        }
        button.setOnClickListener(new c());
        return inflate;
    }

    @Override // androidx.fragment.app.k, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Iterator it = this.f9407w.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnDismissListener) it.next()).onDismiss(dialogInterface);
        }
        ViewGroup viewGroup = (ViewGroup) getView();
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        super.onDismiss(dialogInterface);
    }

    @Override // androidx.fragment.app.k, androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("OVERRIDE_THEME_RES_ID", this.f9408x);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.f9409y);
        CalendarConstraints.b bVar = new CalendarConstraints.b(this.A);
        if (this.C.z() != null) {
            bVar.b(this.C.z().f9425i);
        }
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", bVar.a());
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", this.B);
        bundle.putInt("TITLE_TEXT_RES_ID_KEY", this.D);
        bundle.putCharSequence("TITLE_TEXT_KEY", this.E);
        bundle.putInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY", this.H);
        bundle.putCharSequence("POSITIVE_BUTTON_TEXT_KEY", this.I);
        bundle.putInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY", this.J);
        bundle.putCharSequence("NEGATIVE_BUTTON_TEXT_KEY", this.K);
    }

    @Override // androidx.fragment.app.k, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        Window window = y().getWindow();
        if (this.F) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(this.O);
            L(window);
        } else {
            window.setLayout(-2, -2);
            int dimensionPixelOffset = getResources().getDimensionPixelOffset(t2.d.F);
            Rect rect = new Rect(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
            window.setBackgroundDrawable(new InsetDrawable((Drawable) this.O, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset));
            window.getDecorView().setOnTouchListener(new x2.a(y(), rect));
        }
        Y();
    }

    @Override // androidx.fragment.app.k, androidx.fragment.app.Fragment
    public void onStop() {
        this.f9410z.n();
        super.onStop();
    }

    @Override // androidx.fragment.app.k
    public final Dialog u(Bundle bundle) {
        Dialog dialog = new Dialog(requireContext(), S(requireContext()));
        Context context = dialog.getContext();
        this.F = U(context);
        int d6 = e3.a.d(context, t2.b.f14720l, MaterialDatePicker.class.getCanonicalName());
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(context, null, t2.b.f14731w, t2.j.f14878r);
        this.O = materialShapeDrawable;
        materialShapeDrawable.J(context);
        this.O.T(ColorStateList.valueOf(d6));
        this.O.S(ViewCompat.w(dialog.getWindow().getDecorView()));
        return dialog;
    }
}
