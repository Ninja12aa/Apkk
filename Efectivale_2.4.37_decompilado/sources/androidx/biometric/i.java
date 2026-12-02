package androidx.biometric;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.appcompat.app.a;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@RestrictTo
/* loaded from: classes.dex */
public class i extends androidx.fragment.app.k {

    /* renamed from: t, reason: collision with root package name */
    final Handler f1774t = new Handler(Looper.getMainLooper());

    /* renamed from: u, reason: collision with root package name */
    final Runnable f1775u = new a();

    /* renamed from: v, reason: collision with root package name */
    androidx.biometric.e f1776v;

    /* renamed from: w, reason: collision with root package name */
    private int f1777w;

    /* renamed from: x, reason: collision with root package name */
    private int f1778x;

    /* renamed from: y, reason: collision with root package name */
    private ImageView f1779y;

    /* renamed from: z, reason: collision with root package name */
    TextView f1780z;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            i.this.H();
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class b implements DialogInterface.OnClickListener {
        b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i6) {
            i.this.f1776v.e0(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class c implements Observer {
        c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(Integer num) {
            i iVar = i.this;
            iVar.f1774t.removeCallbacks(iVar.f1775u);
            i.this.J(num.intValue());
            i.this.K(num.intValue());
            i iVar2 = i.this;
            iVar2.f1774t.postDelayed(iVar2.f1775u, 2000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class d implements Observer {
        d() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(CharSequence charSequence) {
            i iVar = i.this;
            iVar.f1774t.removeCallbacks(iVar.f1775u);
            i.this.L(charSequence);
            i iVar2 = i.this;
            iVar2.f1774t.postDelayed(iVar2.f1775u, 2000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class e {
        static void a(@NonNull Drawable drawable) {
            if (drawable instanceof AnimatedVectorDrawable) {
                ((AnimatedVectorDrawable) drawable).start();
            }
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private static class f {
        static int a() {
            return m.f1790a;
        }
    }

    private void D() {
        androidx.fragment.app.q activity = getActivity();
        if (activity == null) {
            return;
        }
        androidx.biometric.e eVar = (androidx.biometric.e) new ViewModelProvider(activity).a(androidx.biometric.e.class);
        this.f1776v = eVar;
        eVar.r().e(this, new c());
        this.f1776v.p().e(this, new d());
    }

    private Drawable E(int i6, int i7) {
        int i8;
        Context context = getContext();
        if (context == null) {
            Log.w("FingerprintFragment", "Unable to get asset. Context is null.");
            return null;
        }
        if (i6 == 0 && i7 == 1) {
            i8 = o.f1793b;
        } else if (i6 == 1 && i7 == 2) {
            i8 = o.f1792a;
        } else if (i6 == 2 && i7 == 1) {
            i8 = o.f1793b;
        } else {
            if (i6 != 1 || i7 != 3) {
                return null;
            }
            i8 = o.f1793b;
        }
        return ContextCompat.e(context, i8);
    }

    private int F(int i6) {
        Context context = getContext();
        androidx.fragment.app.q activity = getActivity();
        if (context != null && activity != null) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(i6, typedValue, true);
            TypedArray obtainStyledAttributes = activity.obtainStyledAttributes(typedValue.data, new int[]{i6});
            int color = obtainStyledAttributes.getColor(0, 0);
            obtainStyledAttributes.recycle();
            return color;
        }
        Log.w("FingerprintFragment", "Unable to get themed color. Context or activity is null.");
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static i G() {
        return new i();
    }

    private boolean I(int i6, int i7) {
        if (i6 == 0 && i7 == 1) {
            return false;
        }
        if (i6 == 1 && i7 == 2) {
            return true;
        }
        if (i6 != 2 || i7 != 1) {
            return false;
        }
        return true;
    }

    void H() {
        Context context = getContext();
        if (context == null) {
            Log.w("FingerprintFragment", "Not resetting the dialog. Context is null.");
        } else {
            this.f1776v.c0(1);
            this.f1776v.Z(context.getString(r.f1801c));
        }
    }

    void J(int i6) {
        int q6;
        Drawable E;
        if (this.f1779y == null || (E = E((q6 = this.f1776v.q()), i6)) == null) {
            return;
        }
        this.f1779y.setImageDrawable(E);
        if (I(q6, i6)) {
            e.a(E);
        }
        this.f1776v.a0(i6);
    }

    void K(int i6) {
        boolean z6;
        int i7;
        TextView textView = this.f1780z;
        if (textView != null) {
            if (i6 == 2) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (z6) {
                i7 = this.f1777w;
            } else {
                i7 = this.f1778x;
            }
            textView.setTextColor(i7);
        }
    }

    void L(CharSequence charSequence) {
        TextView textView = this.f1780z;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    @Override // androidx.fragment.app.k, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        super.onCancel(dialogInterface);
        this.f1776v.X(true);
    }

    @Override // androidx.fragment.app.k, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int i6;
        super.onCreate(bundle);
        D();
        if (Build.VERSION.SDK_INT >= 26) {
            this.f1777w = F(f.a());
        } else {
            Context context = getContext();
            if (context != null) {
                i6 = ContextCompat.c(context, n.f1791a);
            } else {
                i6 = 0;
            }
            this.f1777w = i6;
        }
        this.f1778x = F(R.attr.textColorSecondary);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        this.f1774t.removeCallbacksAndMessages(null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.f1776v.a0(0);
        this.f1776v.c0(1);
        this.f1776v.Z(getString(r.f1801c));
    }

    @Override // androidx.fragment.app.k
    public Dialog u(Bundle bundle) {
        CharSequence u6;
        a.C0009a c0009a = new a.C0009a(requireContext());
        c0009a.l(this.f1776v.w());
        View inflate = LayoutInflater.from(c0009a.b()).inflate(q.f1798a, (ViewGroup) null);
        TextView textView = (TextView) inflate.findViewById(p.f1797d);
        if (textView != null) {
            CharSequence v6 = this.f1776v.v();
            if (TextUtils.isEmpty(v6)) {
                textView.setVisibility(8);
            } else {
                textView.setVisibility(0);
                textView.setText(v6);
            }
        }
        TextView textView2 = (TextView) inflate.findViewById(p.f1794a);
        if (textView2 != null) {
            CharSequence o6 = this.f1776v.o();
            if (TextUtils.isEmpty(o6)) {
                textView2.setVisibility(8);
            } else {
                textView2.setVisibility(0);
                textView2.setText(o6);
            }
        }
        this.f1779y = (ImageView) inflate.findViewById(p.f1796c);
        this.f1780z = (TextView) inflate.findViewById(p.f1795b);
        if (androidx.biometric.b.c(this.f1776v.d())) {
            u6 = getString(r.f1799a);
        } else {
            u6 = this.f1776v.u();
        }
        c0009a.h(u6, new b());
        c0009a.m(inflate);
        androidx.appcompat.app.a a7 = c0009a.a();
        a7.setCanceledOnTouchOutside(false);
        return a7;
    }
}
