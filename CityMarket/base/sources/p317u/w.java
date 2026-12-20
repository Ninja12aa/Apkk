package p317u;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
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
import androidx.appcompat.app.e;
import androidx.fragment.app.ActivityC1473j;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC1469f;
import androidx.lifecycle.U;
import androidx.lifecycle.z;
import com.citymarket.nuevaapp.R;

/* JADX INFO: compiled from: FingerprintDialogFragment.java */
/* JADX INFO: loaded from: classes.dex */
public class w extends DialogInterfaceOnCancelListenerC1469f {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Handler f36463q = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final a f36464r = new a();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public s f36465s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f36466t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f36467u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public ImageView f36468v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public TextView f36469w;

    /* JADX INFO: compiled from: FingerprintDialogFragment.java */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            w wVar = w.this;
            Context context = wVar.getContext();
            if (context == null) {
                Log.w("FingerprintFragment", "Not resetting the dialog. Context is null.");
            } else {
                wVar.f36465s.h(1);
                wVar.f36465s.g(context.getString(R.string.fingerprint_dialog_touch_sensor));
            }
        }
    }

    /* JADX INFO: compiled from: FingerprintDialogFragment.java */
    public static class b {
        private b() {
        }

        public static void a(@NonNull Drawable drawable) {
            if (drawable instanceof AnimatedVectorDrawable) {
                ((AnimatedVectorDrawable) drawable).start();
            }
        }
    }

    /* JADX INFO: compiled from: FingerprintDialogFragment.java */
    public static class c {
        private c() {
        }

        public static int a() {
            return R.attr.colorError;
        }
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1469f
    @NonNull
    public final Dialog g() {
        e.a aVar = new e.a(requireContext());
        q.d dVar = this.f36465s.f36435d;
        aVar.setTitle(dVar != null ? dVar.f36419a : null);
        View viewInflate = LayoutInflater.from(aVar.getContext()).inflate(R.layout.fingerprint_dialog_layout, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.fingerprint_subtitle);
        if (textView != null) {
            q.d dVar2 = this.f36465s.f36435d;
            CharSequence charSequence = dVar2 != null ? dVar2.f36420b : null;
            if (TextUtils.isEmpty(charSequence)) {
                textView.setVisibility(8);
            } else {
                textView.setVisibility(0);
                textView.setText(charSequence);
            }
        }
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.fingerprint_description);
        if (textView2 != null) {
            q.d dVar3 = this.f36465s.f36435d;
            CharSequence charSequence2 = dVar3 != null ? dVar3.f36421c : null;
            if (TextUtils.isEmpty(charSequence2)) {
                textView2.setVisibility(8);
            } else {
                textView2.setVisibility(0);
                textView2.setText(charSequence2);
            }
        }
        this.f36468v = (ImageView) viewInflate.findViewById(R.id.fingerprint_icon);
        this.f36469w = (TextView) viewInflate.findViewById(R.id.fingerprint_error);
        aVar.setNegativeButton(p317u.c.a(this.f36465s.d()) ? getString(R.string.confirm_device_credential_password) : this.f36465s.e(), new x(this));
        aVar.setView(viewInflate);
        e eVarCreate = aVar.create();
        eVarCreate.setCanceledOnTouchOutside(false);
        return eVarCreate;
    }

    public final int h(int i10) {
        Context context = getContext();
        ActivityC1473j activity = getActivity();
        if (context == null || activity == null) {
            Log.w("FingerprintFragment", "Unable to get themed color. Context or activity is null.");
            return 0;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i10, typedValue, true);
        TypedArray typedArrayObtainStyledAttributes = activity.obtainStyledAttributes(typedValue.data, new int[]{i10});
        int color = typedArrayObtainStyledAttributes.getColor(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        return color;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1469f, android.content.DialogInterface.OnCancelListener
    public final void onCancel(@NonNull DialogInterface dialogInterface) {
        s sVar = this.f36465s;
        if (sVar.f36453v == null) {
            sVar.f36453v = new z<>();
        }
        s.j(sVar.f36453v, Boolean.TRUE);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1469f, androidx.fragment.app.ComponentCallbacksC1470g
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActivityC1473j activity = getActivity();
        if (activity != null) {
            s sVar = (s) new U(activity).a(s.class);
            this.f36465s = sVar;
            if (sVar.f36455x == null) {
                sVar.f36455x = new z<>();
            }
            sVar.f36455x.e(this, new y(this));
            s sVar2 = this.f36465s;
            if (sVar2.f36456y == null) {
                sVar2.f36456y = new z<>();
            }
            sVar2.f36456y.e(this, new z(this));
        }
        this.f36466t = h(c.a());
        this.f36467u = h(android.R.attr.textColorSecondary);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC1470g
    public final void onPause() {
        super.onPause();
        this.f36463q.removeCallbacksAndMessages(null);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC1470g
    public final void onResume() {
        super.onResume();
        s sVar = this.f36465s;
        sVar.f36454w = 0;
        sVar.h(1);
        this.f36465s.g(getString(R.string.fingerprint_dialog_touch_sensor));
    }
}
