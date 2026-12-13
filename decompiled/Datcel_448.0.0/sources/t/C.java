package t;

import a7.C0363a;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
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
import androidx.lifecycle.G;
import androidx.lifecycle.X;
import androidx.lifecycle.Z;
import com.linn.datcel.R;
import k.C0892b;
import k.DialogInterfaceC0895e;
import l0.AbstractActivityC0918A;
import l0.DialogInterfaceOnCancelListenerC0958q;
import o0.C1021b;
import o0.C1022c;
import org.apache.tika.utils.StringUtils;

/* loaded from: classes.dex */
public class C extends DialogInterfaceOnCancelListenerC0958q {

    /* renamed from: A0, reason: collision with root package name */
    public final Handler f16074A0 = new Handler(Looper.getMainLooper());

    /* renamed from: B0, reason: collision with root package name */
    public final C6.c f16075B0 = new C6.c(this, 29);

    /* renamed from: C0, reason: collision with root package name */
    public v f16076C0;

    /* renamed from: D0, reason: collision with root package name */
    public int f16077D0;

    /* renamed from: E0, reason: collision with root package name */
    public int f16078E0;

    /* renamed from: F0, reason: collision with root package name */
    public ImageView f16079F0;

    /* renamed from: G0, reason: collision with root package name */
    public TextView f16080G0;

    @Override // l0.DialogInterfaceOnCancelListenerC0958q, l0.AbstractComponentCallbacksC0965x
    public final void D(Bundle bundle) {
        super.D(bundle);
        AbstractActivityC0918A o8 = o();
        if (o8 != null) {
            Z j9 = o8.j();
            X factory = o8.n();
            C1021b g2 = o8.g();
            kotlin.jvm.internal.k.f(factory, "factory");
            C1022c c1022c = new C1022c(j9, factory, (com.google.crypto.tink.internal.g) g2);
            kotlin.jvm.internal.e a2 = kotlin.jvm.internal.s.a(v.class);
            String b9 = a2.b();
            if (b9 == null) {
                throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
            }
            v vVar = (v) c1022c.g(a2, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(b9));
            this.f16076C0 = vVar;
            if (vVar.f16121x == null) {
                vVar.f16121x = new androidx.lifecycle.B();
            }
            vVar.f16121x.d(this, new C0363a(this, 26));
            v vVar2 = this.f16076C0;
            if (vVar2.f16122y == null) {
                vVar2.f16122y = new androidx.lifecycle.B();
            }
            vVar2.f16122y.d(this, new G(this, 29));
        }
        if (Build.VERSION.SDK_INT >= 26) {
            this.f16077D0 = d0(AbstractC1249B.a());
        } else {
            Context q4 = q();
            this.f16077D0 = q4 != null ? q4.getColor(R.color.biometric_error_color) : 0;
        }
        this.f16078E0 = d0(android.R.attr.textColorSecondary);
    }

    @Override // l0.AbstractComponentCallbacksC0965x
    public final void J() {
        this.f13982S = true;
        this.f16074A0.removeCallbacksAndMessages(null);
    }

    @Override // l0.AbstractComponentCallbacksC0965x
    public final void L() {
        this.f13982S = true;
        v vVar = this.f16076C0;
        vVar.f16120w = 0;
        vVar.f(1);
        this.f16076C0.e(u(R.string.fingerprint_dialog_touch_sensor));
    }

    @Override // l0.DialogInterfaceOnCancelListenerC0958q
    public final Dialog a0(Bundle bundle) {
        L0.w wVar = new L0.w(U());
        L0.d dVar = this.f16076C0.f16103d;
        String str = null;
        CharSequence charSequence = dVar != null ? (CharSequence) dVar.f4149c : null;
        C0892b c0892b = (C0892b) wVar.f4274b;
        c0892b.f13522d = charSequence;
        View inflate = LayoutInflater.from(c0892b.f13519a).inflate(R.layout.fingerprint_dialog_layout, (ViewGroup) null);
        TextView textView = (TextView) inflate.findViewById(R.id.fingerprint_subtitle);
        if (textView != null) {
            L0.d dVar2 = this.f16076C0.f16103d;
            CharSequence charSequence2 = dVar2 != null ? (CharSequence) dVar2.f4150d : null;
            if (TextUtils.isEmpty(charSequence2)) {
                textView.setVisibility(8);
            } else {
                textView.setVisibility(0);
                textView.setText(charSequence2);
            }
        }
        TextView textView2 = (TextView) inflate.findViewById(R.id.fingerprint_description);
        if (textView2 != null) {
            L0.d dVar3 = this.f16076C0.f16103d;
            CharSequence charSequence3 = dVar3 != null ? (CharSequence) dVar3.f4151e : null;
            if (TextUtils.isEmpty(charSequence3)) {
                textView2.setVisibility(8);
            } else {
                textView2.setVisibility(0);
                textView2.setText(charSequence3);
            }
        }
        this.f16079F0 = (ImageView) inflate.findViewById(R.id.fingerprint_icon);
        this.f16080G0 = (TextView) inflate.findViewById(R.id.fingerprint_error);
        if (D2.e.p(this.f16076C0.c())) {
            str = u(R.string.confirm_device_credential_password);
        } else {
            v vVar = this.f16076C0;
            String str2 = vVar.f16108i;
            if (str2 != null) {
                str = str2;
            } else {
                L0.d dVar4 = vVar.f16103d;
                if (dVar4 != null && (str = (String) dVar4.f4152f) == null) {
                    str = StringUtils.EMPTY;
                }
            }
        }
        u uVar = new u(this);
        c0892b.f13527i = str;
        c0892b.f13528j = uVar;
        c0892b.f13531o = inflate;
        DialogInterfaceC0895e e9 = wVar.e();
        e9.setCanceledOnTouchOutside(false);
        return e9;
    }

    public final int d0(int i9) {
        Context q4 = q();
        AbstractActivityC0918A o8 = o();
        if (q4 == null || o8 == null) {
            Log.w("FingerprintFragment", "Unable to get themed color. Context or activity is null.");
            return 0;
        }
        TypedValue typedValue = new TypedValue();
        q4.getTheme().resolveAttribute(i9, typedValue, true);
        TypedArray obtainStyledAttributes = o8.obtainStyledAttributes(typedValue.data, new int[]{i9});
        int color = obtainStyledAttributes.getColor(0, 0);
        obtainStyledAttributes.recycle();
        return color;
    }

    @Override // l0.DialogInterfaceOnCancelListenerC0958q, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        v vVar = this.f16076C0;
        if (vVar.f16119v == null) {
            vVar.f16119v = new androidx.lifecycle.B();
        }
        v.h(vVar.f16119v, Boolean.TRUE);
    }
}
