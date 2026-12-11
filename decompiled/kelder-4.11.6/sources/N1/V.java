package N1;

import android.app.Activity;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.KeyEvent;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.autofill.AutofillManager;
import android.webkit.WebSettings;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import io.flutter.plugin.platform.PlatformPlugin;
import java.util.Arrays;
import java.util.Locale;
import java.util.Objects;
import mx.kelder.R;
import u.AbstractC1781v;

/* loaded from: classes.dex */
public class V extends Dialog {

    /* renamed from: e0, reason: collision with root package name */
    public static volatile int f2614e0;

    /* renamed from: S, reason: collision with root package name */
    public String f2615S;

    /* renamed from: T, reason: collision with root package name */
    public String f2616T;

    /* renamed from: U, reason: collision with root package name */
    public P f2617U;

    /* renamed from: V, reason: collision with root package name */
    public U f2618V;

    /* renamed from: W, reason: collision with root package name */
    public ProgressDialog f2619W;

    /* renamed from: X, reason: collision with root package name */
    public ImageView f2620X;

    /* renamed from: Y, reason: collision with root package name */
    public FrameLayout f2621Y;

    /* renamed from: Z, reason: collision with root package name */
    public final S f2622Z;

    /* renamed from: a0, reason: collision with root package name */
    public boolean f2623a0;

    /* renamed from: b0, reason: collision with root package name */
    public boolean f2624b0;

    /* renamed from: c0, reason: collision with root package name */
    public boolean f2625c0;

    /* renamed from: d0, reason: collision with root package name */
    public WindowManager.LayoutParams f2626d0;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public V(androidx.fragment.app.M r2, java.lang.String r3) {
        /*
            r1 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.f(r2, r0)
            N1.AbstractC0166g.o()
            int r0 = N1.V.f2614e0
            if (r0 != 0) goto L11
            N1.AbstractC0166g.o()
            int r0 = N1.V.f2614e0
        L11:
            r1.<init>(r2, r0)
            java.lang.String r2 = "fbconnect://success"
            r1.f2616T = r2
            r1.f2615S = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: N1.V.<init>(androidx.fragment.app.M, java.lang.String):void");
    }

    public static int a(int i5, float f6, int i6, int i7) {
        int i8 = (int) (i5 / f6);
        return (int) (i5 * (i8 <= i6 ? 1.0d : i8 >= i7 ? 0.5d : (((i7 - i8) / (i7 - i6)) * 0.5d) + 0.5d));
    }

    public static final void b(androidx.fragment.app.M m6) {
        if (m6 == null) {
            return;
        }
        try {
            ApplicationInfo applicationInfo = m6.getPackageManager().getApplicationInfo(m6.getPackageName(), 128);
            if ((applicationInfo != null ? applicationInfo.metaData : null) != null && f2614e0 == 0) {
                int i5 = applicationInfo.metaData.getInt("com.facebook.sdk.WebDialogTheme");
                if (i5 == 0) {
                    i5 = R.style.com_facebook_activity_theme;
                }
                f2614e0 = i5;
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    public Bundle c(String str) {
        Uri parse = Uri.parse(str);
        Bundle D5 = K.D(parse.getQuery());
        D5.putAll(K.D(parse.getFragment()));
        return D5;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        if (this.f2617U == null || this.f2623a0) {
            return;
        }
        e(new H1.s());
    }

    public final void d() {
        Object systemService = getContext().getSystemService("window");
        kotlin.jvm.internal.l.d(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics);
        int i5 = displayMetrics.widthPixels;
        int i6 = displayMetrics.heightPixels;
        int i7 = i5 < i6 ? i5 : i6;
        if (i5 < i6) {
            i5 = i6;
        }
        int min = Math.min(a(i7, displayMetrics.density, 480, 800), displayMetrics.widthPixels);
        int min2 = Math.min(a(i5, displayMetrics.density, 800, PlatformPlugin.DEFAULT_SYSTEM_UI), displayMetrics.heightPixels);
        Window window = getWindow();
        if (window != null) {
            window.setLayout(min, min2);
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        ProgressDialog progressDialog;
        U u3 = this.f2618V;
        if (u3 != null) {
            u3.stopLoading();
        }
        if (!this.f2624b0 && (progressDialog = this.f2619W) != null && progressDialog.isShowing()) {
            progressDialog.dismiss();
        }
        super.dismiss();
    }

    public final void e(Exception exc) {
        if (this.f2617U == null || this.f2623a0) {
            return;
        }
        this.f2623a0 = true;
        H1.q qVar = exc instanceof H1.q ? (H1.q) exc : new H1.q(exc);
        P p6 = this.f2617U;
        if (p6 != null) {
            p6.a(null, qVar);
        }
        dismiss();
    }

    public final void f(int i5) {
        LinearLayout linearLayout = new LinearLayout(getContext());
        U u3 = new U(getContext());
        this.f2618V = u3;
        u3.setVerticalScrollBarEnabled(false);
        U u5 = this.f2618V;
        if (u5 != null) {
            u5.setHorizontalScrollBarEnabled(false);
        }
        U u6 = this.f2618V;
        if (u6 != null) {
            u6.setWebViewClient(new O(this));
        }
        U u7 = this.f2618V;
        WebSettings settings = u7 != null ? u7.getSettings() : null;
        if (settings != null) {
            settings.setJavaScriptEnabled(true);
        }
        U u8 = this.f2618V;
        if (u8 != null) {
            String str = this.f2615S;
            if (str == null) {
                throw new IllegalStateException("Required value was null.");
            }
            u8.loadUrl(str);
        }
        U u9 = this.f2618V;
        if (u9 != null) {
            u9.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        }
        U u10 = this.f2618V;
        if (u10 != null) {
            u10.setVisibility(4);
        }
        U u11 = this.f2618V;
        WebSettings settings2 = u11 != null ? u11.getSettings() : null;
        if (settings2 != null) {
            settings2.setSavePassword(false);
        }
        U u12 = this.f2618V;
        WebSettings settings3 = u12 != null ? u12.getSettings() : null;
        if (settings3 != null) {
            settings3.setSaveFormData(false);
        }
        U u13 = this.f2618V;
        if (u13 != null) {
            u13.setFocusable(true);
        }
        U u14 = this.f2618V;
        if (u14 != null) {
            u14.setFocusableInTouchMode(true);
        }
        U u15 = this.f2618V;
        if (u15 != null) {
            u15.setOnTouchListener(new L());
        }
        linearLayout.setPadding(i5, i5, i5, i5);
        linearLayout.addView(this.f2618V);
        linearLayout.setBackgroundColor(-872415232);
        FrameLayout frameLayout = this.f2621Y;
        if (frameLayout != null) {
            frameLayout.addView(linearLayout);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        AutofillManager f6;
        boolean isAutofillSupported;
        boolean isEnabled;
        WindowManager.LayoutParams layoutParams;
        Window window;
        WindowManager.LayoutParams attributes;
        this.f2624b0 = false;
        Context context = getContext();
        kotlin.jvm.internal.l.e(context, "context");
        if (Build.VERSION.SDK_INT >= 26 && (f6 = C2.e.f(context.getSystemService(C2.e.h()))) != null) {
            isAutofillSupported = f6.isAutofillSupported();
            if (isAutofillSupported) {
                isEnabled = f6.isEnabled();
                if (isEnabled && (layoutParams = this.f2626d0) != null && layoutParams.token == null) {
                    Activity ownerActivity = getOwnerActivity();
                    layoutParams.token = (ownerActivity == null || (window = ownerActivity.getWindow()) == null || (attributes = window.getAttributes()) == null) ? null : attributes.token;
                    WindowManager.LayoutParams layoutParams2 = this.f2626d0;
                    Objects.toString(layoutParams2 != null ? layoutParams2.token : null);
                    H1.w wVar = H1.w.f1987a;
                }
            }
        }
        super.onAttachedToWindow();
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ProgressDialog progressDialog = new ProgressDialog(getContext());
        this.f2619W = progressDialog;
        progressDialog.requestWindowFeature(1);
        ProgressDialog progressDialog2 = this.f2619W;
        if (progressDialog2 != null) {
            progressDialog2.setMessage(getContext().getString(R.string.com_facebook_loading));
        }
        ProgressDialog progressDialog3 = this.f2619W;
        if (progressDialog3 != null) {
            progressDialog3.setCanceledOnTouchOutside(false);
        }
        ProgressDialog progressDialog4 = this.f2619W;
        if (progressDialog4 != null) {
            progressDialog4.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: N1.M
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    V this$0 = V.this;
                    kotlin.jvm.internal.l.f(this$0, "this$0");
                    this$0.cancel();
                }
            });
        }
        requestWindowFeature(1);
        this.f2621Y = new FrameLayout(getContext());
        d();
        Window window = getWindow();
        if (window != null) {
            window.setGravity(17);
        }
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setSoftInputMode(16);
        }
        ImageView imageView = new ImageView(getContext());
        this.f2620X = imageView;
        imageView.setOnClickListener(new N(this, 0));
        Drawable drawable = getContext().getResources().getDrawable(2131165283);
        ImageView imageView2 = this.f2620X;
        if (imageView2 != null) {
            imageView2.setImageDrawable(drawable);
        }
        ImageView imageView3 = this.f2620X;
        if (imageView3 != null) {
            imageView3.setVisibility(4);
        }
        if (this.f2615S != null) {
            ImageView imageView4 = this.f2620X;
            if (imageView4 == null) {
                throw new IllegalStateException("Required value was null.");
            }
            f((imageView4.getDrawable().getIntrinsicWidth() / 2) + 1);
        }
        FrameLayout frameLayout = this.f2621Y;
        if (frameLayout != null) {
            frameLayout.addView(this.f2620X, new ViewGroup.LayoutParams(-2, -2));
        }
        FrameLayout frameLayout2 = this.f2621Y;
        if (frameLayout2 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        setContentView(frameLayout2);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        this.f2624b0 = true;
        super.onDetachedFromWindow();
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i5, KeyEvent event) {
        kotlin.jvm.internal.l.f(event, "event");
        if (i5 == 4) {
            U u3 = this.f2618V;
            if (u3 != null && u3.canGoBack()) {
                U u5 = this.f2618V;
                if (u5 != null) {
                    u5.goBack();
                }
                return true;
            }
            cancel();
        }
        return super.onKeyDown(i5, event);
    }

    @Override // android.app.Dialog
    public final void onStart() {
        super.onStart();
        S s6 = this.f2622Z;
        if (s6 != null) {
            if ((s6 != null ? s6.getStatus() : null) == AsyncTask.Status.PENDING) {
                if (s6 != null) {
                    s6.execute(new Void[0]);
                }
                ProgressDialog progressDialog = this.f2619W;
                if (progressDialog != null) {
                    progressDialog.show();
                    return;
                }
                return;
            }
        }
        d();
    }

    @Override // android.app.Dialog
    public final void onStop() {
        S s6 = this.f2622Z;
        if (s6 != null) {
            s6.cancel(true);
            ProgressDialog progressDialog = this.f2619W;
            if (progressDialog != null) {
                progressDialog.dismiss();
            }
        }
        super.onStop();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onWindowAttributesChanged(WindowManager.LayoutParams params) {
        kotlin.jvm.internal.l.f(params, "params");
        if (params.token == null) {
            this.f2626d0 = params;
        }
        super.onWindowAttributesChanged(params);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V(androidx.fragment.app.M m6, String str, Bundle bundle, int i5, P p6) {
        super(m6, f2614e0);
        Uri a3;
        AbstractC0166g.o();
        this.f2616T = "fbconnect://success";
        bundle = bundle == null ? new Bundle() : bundle;
        String str2 = K.v(m6) ? "fbconnect://chrome_os_success" : "fbconnect://success";
        this.f2616T = str2;
        bundle.putString("redirect_uri", str2);
        bundle.putString(Constants.ScionAnalytics.MessageType.DISPLAY_NOTIFICATION, "touch");
        bundle.putString("client_id", H1.w.b());
        bundle.putString("sdk", String.format(Locale.ROOT, "android-%s", Arrays.copyOf(new Object[]{"18.3.0"}, 1)));
        this.f2617U = p6;
        if (str.equals(FirebaseAnalytics.Event.SHARE) && bundle.containsKey("media")) {
            this.f2622Z = new S(this, str, bundle);
            return;
        }
        if (T.f2613a[AbstractC1781v.j(i5)] == 1) {
            a3 = K.a(AbstractC0166g.f(), "oauth/authorize", bundle);
        } else {
            a3 = K.a(AbstractC0166g.e(), H1.w.d() + "/dialog/" + str, bundle);
        }
        this.f2615S = a3.toString();
    }
}
