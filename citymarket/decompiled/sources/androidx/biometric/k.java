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
import androidx.appcompat.app.c;
import androidx.lifecycle.j0;
import androidx.lifecycle.u;

/* loaded from: classes.dex */
public class k extends androidx.fragment.app.d {

    /* renamed from: a, reason: collision with root package name */
    final Handler f2132a = new Handler(Looper.getMainLooper());

    /* renamed from: b, reason: collision with root package name */
    final Runnable f2133b = new a();

    /* renamed from: c, reason: collision with root package name */
    androidx.biometric.f f2134c;

    /* renamed from: d, reason: collision with root package name */
    private int f2135d;

    /* renamed from: e, reason: collision with root package name */
    private int f2136e;

    /* renamed from: f, reason: collision with root package name */
    private ImageView f2137f;

    /* renamed from: g, reason: collision with root package name */
    TextView f2138g;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            k.this.w();
        }
    }

    class b implements DialogInterface.OnClickListener {
        b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            k.this.f2134c.W(true);
        }
    }

    class c implements u {
        c() {
        }

        @Override // androidx.lifecycle.u
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Integer num) {
            k kVar = k.this;
            kVar.f2132a.removeCallbacks(kVar.f2133b);
            k.this.y(num.intValue());
            k.this.z(num.intValue());
            k kVar2 = k.this;
            kVar2.f2132a.postDelayed(kVar2.f2133b, 2000L);
        }
    }

    class d implements u {
        d() {
        }

        @Override // androidx.lifecycle.u
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(CharSequence charSequence) {
            k kVar = k.this;
            kVar.f2132a.removeCallbacks(kVar.f2133b);
            k.this.A(charSequence);
            k kVar2 = k.this;
            kVar2.f2132a.postDelayed(kVar2.f2133b, 2000L);
        }
    }

    private static class e {
        static void a(Drawable drawable) {
            if (drawable instanceof AnimatedVectorDrawable) {
                ((AnimatedVectorDrawable) drawable).start();
            }
        }
    }

    private static class f {
        static int a() {
            return o.f2148a;
        }
    }

    private void s() {
        androidx.fragment.app.e activity = getActivity();
        if (activity == null) {
            return;
        }
        androidx.biometric.f fVar = (androidx.biometric.f) new j0(activity).a(androidx.biometric.f.class);
        this.f2134c = fVar;
        fVar.o().h(this, new c());
        this.f2134c.m().h(this, new d());
    }

    private Drawable t(int i10, int i11) {
        int i12;
        Context context = getContext();
        if (context == null) {
            Log.w("FingerprintFragment", "Unable to get asset. Context is null.");
            return null;
        }
        if (i10 != 0 || i11 != 1) {
            if (i10 == 1 && i11 == 2) {
                i12 = q.f2150a;
                return androidx.core.content.a.getDrawable(context, i12);
            }
            if ((i10 != 2 || i11 != 1) && (i10 != 1 || i11 != 3)) {
                return null;
            }
        }
        i12 = q.f2151b;
        return androidx.core.content.a.getDrawable(context, i12);
    }

    private int u(int i10) {
        Context context = getContext();
        androidx.fragment.app.e activity = getActivity();
        if (context == null || activity == null) {
            Log.w("FingerprintFragment", "Unable to get themed color. Context or activity is null.");
            return 0;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i10, typedValue, true);
        TypedArray obtainStyledAttributes = activity.obtainStyledAttributes(typedValue.data, new int[]{i10});
        int color = obtainStyledAttributes.getColor(0, 0);
        obtainStyledAttributes.recycle();
        return color;
    }

    static k v() {
        return new k();
    }

    private boolean x(int i10, int i11) {
        if (i10 == 0 && i11 == 1) {
            return false;
        }
        if (i10 == 1 && i11 == 2) {
            return true;
        }
        return i10 == 2 && i11 == 1;
    }

    void A(CharSequence charSequence) {
        TextView textView = this.f2138g;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    @Override // androidx.fragment.app.d, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        super.onCancel(dialogInterface);
        this.f2134c.Q(true);
    }

    @Override // androidx.fragment.app.d, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int color;
        super.onCreate(bundle);
        s();
        if (Build.VERSION.SDK_INT >= 26) {
            color = u(f.a());
        } else {
            Context context = getContext();
            color = context != null ? androidx.core.content.a.getColor(context, p.f2149a) : 0;
        }
        this.f2135d = color;
        this.f2136e = u(R.attr.textColorSecondary);
    }

    @Override // androidx.fragment.app.d
    public Dialog onCreateDialog(Bundle bundle) {
        c.a aVar = new c.a(requireContext());
        aVar.setTitle(this.f2134c.t());
        View inflate = LayoutInflater.from(aVar.getContext()).inflate(s.f2156a, (ViewGroup) null);
        TextView textView = (TextView) inflate.findViewById(r.f2155d);
        if (textView != null) {
            CharSequence s10 = this.f2134c.s();
            if (TextUtils.isEmpty(s10)) {
                textView.setVisibility(8);
            } else {
                textView.setVisibility(0);
                textView.setText(s10);
            }
        }
        TextView textView2 = (TextView) inflate.findViewById(r.f2152a);
        if (textView2 != null) {
            CharSequence l10 = this.f2134c.l();
            if (TextUtils.isEmpty(l10)) {
                textView2.setVisibility(8);
            } else {
                textView2.setVisibility(0);
                textView2.setText(l10);
            }
        }
        this.f2137f = (ImageView) inflate.findViewById(r.f2154c);
        this.f2138g = (TextView) inflate.findViewById(r.f2153b);
        aVar.setNegativeButton(androidx.biometric.b.c(this.f2134c.b()) ? getString(t.f2157a) : this.f2134c.r(), new b());
        aVar.setView(inflate);
        androidx.appcompat.app.c create = aVar.create();
        create.setCanceledOnTouchOutside(false);
        return create;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        this.f2132a.removeCallbacksAndMessages(null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.f2134c.T(0);
        this.f2134c.U(1);
        this.f2134c.S(getString(t.f2159c));
    }

    void w() {
        Context context = getContext();
        if (context == null) {
            Log.w("FingerprintFragment", "Not resetting the dialog. Context is null.");
        } else {
            this.f2134c.U(1);
            this.f2134c.S(context.getString(t.f2159c));
        }
    }

    void y(int i10) {
        int n10;
        Drawable t10;
        if (this.f2137f == null || Build.VERSION.SDK_INT < 23 || (t10 = t((n10 = this.f2134c.n()), i10)) == null) {
            return;
        }
        this.f2137f.setImageDrawable(t10);
        if (x(n10, i10)) {
            e.a(t10);
        }
        this.f2134c.T(i10);
    }

    void z(int i10) {
        TextView textView = this.f2138g;
        if (textView != null) {
            textView.setTextColor(i10 == 2 ? this.f2135d : this.f2136e);
        }
    }
}
