package J2;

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
import com.linn.datcel.R;
import java.util.Arrays;
import java.util.Locale;
import java.util.Objects;
import l0.AbstractActivityC0918A;

/* loaded from: classes.dex */
public class Y extends Dialog {

    /* renamed from: z, reason: collision with root package name */
    public static volatile int f3527z;

    /* renamed from: a, reason: collision with root package name */
    public String f3528a;

    /* renamed from: b, reason: collision with root package name */
    public String f3529b;

    /* renamed from: c, reason: collision with root package name */
    public T f3530c;

    /* renamed from: d, reason: collision with root package name */
    public X f3531d;

    /* renamed from: e, reason: collision with root package name */
    public ProgressDialog f3532e;

    /* renamed from: f, reason: collision with root package name */
    public ImageView f3533f;

    /* renamed from: t, reason: collision with root package name */
    public FrameLayout f3534t;

    /* renamed from: u, reason: collision with root package name */
    public final V f3535u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f3536v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f3537w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f3538x;

    /* renamed from: y, reason: collision with root package name */
    public WindowManager.LayoutParams f3539y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y(AbstractActivityC0918A abstractActivityC0918A, String str, Bundle bundle, int i9, T t5) {
        super(abstractActivityC0918A, f3527z);
        Uri a2;
        AbstractC0082i.k();
        this.f3529b = "fbconnect://success";
        bundle = bundle == null ? new Bundle() : bundle;
        String str2 = N.z(abstractActivityC0918A) ? "fbconnect://chrome_os_success" : "fbconnect://success";
        this.f3529b = str2;
        bundle.putString("redirect_uri", str2);
        bundle.putString("display", "touch");
        bundle.putString("client_id", q2.s.b());
        bundle.putString("sdk", String.format(Locale.ROOT, "android-%s", Arrays.copyOf(new Object[]{"18.1.3"}, 1)));
        this.f3530c = t5;
        if (str.equals("share") && bundle.containsKey("media")) {
            this.f3535u = new V(this, str, bundle);
            return;
        }
        if (W.f3526a[B.j.d(i9)] == 1) {
            a2 = N.a(N.r(), "oauth/authorize", bundle);
        } else {
            a2 = N.a(N.p(), q2.s.d() + "/dialog/" + str, bundle);
        }
        this.f3528a = a2.toString();
    }

    public static int a(int i9, float f9, int i10, int i11) {
        int i12 = (int) (i9 / f9);
        return (int) (i9 * (i12 <= i10 ? 1.0d : i12 >= i11 ? 0.5d : (((i11 - i12) / (i11 - i10)) * 0.5d) + 0.5d));
    }

    public static final void b(AbstractActivityC0918A abstractActivityC0918A) {
        if (abstractActivityC0918A == null) {
            return;
        }
        try {
            ApplicationInfo applicationInfo = abstractActivityC0918A.getPackageManager().getApplicationInfo(abstractActivityC0918A.getPackageName(), 128);
            if ((applicationInfo != null ? applicationInfo.metaData : null) != null && f3527z == 0) {
                int i9 = applicationInfo.metaData.getInt("com.facebook.sdk.WebDialogTheme");
                if (i9 == 0) {
                    i9 = R.style.com_facebook_activity_theme;
                }
                f3527z = i9;
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    public Bundle c(String str) {
        Uri parse = Uri.parse(str);
        Bundle H8 = N.H(parse.getQuery());
        H8.putAll(N.H(parse.getFragment()));
        return H8;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        if (this.f3530c == null || this.f3536v) {
            return;
        }
        e(new q2.o());
    }

    public final void d() {
        Object systemService = getContext().getSystemService("window");
        kotlin.jvm.internal.k.d(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics);
        int i9 = displayMetrics.widthPixels;
        int i10 = displayMetrics.heightPixels;
        int i11 = i9 < i10 ? i9 : i10;
        if (i9 < i10) {
            i9 = i10;
        }
        int min = Math.min(a(i11, displayMetrics.density, 480, 800), displayMetrics.widthPixels);
        int min2 = Math.min(a(i9, displayMetrics.density, 800, 1280), displayMetrics.heightPixels);
        Window window = getWindow();
        if (window != null) {
            window.setLayout(min, min2);
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        ProgressDialog progressDialog;
        X x8 = this.f3531d;
        if (x8 != null) {
            x8.stopLoading();
        }
        if (!this.f3537w && (progressDialog = this.f3532e) != null && progressDialog.isShowing()) {
            progressDialog.dismiss();
        }
        super.dismiss();
    }

    public final void e(Exception exc) {
        if (this.f3530c == null || this.f3536v) {
            return;
        }
        this.f3536v = true;
        q2.m mVar = exc instanceof q2.m ? (q2.m) exc : new q2.m(exc);
        T t5 = this.f3530c;
        if (t5 != null) {
            t5.a(null, mVar);
        }
        dismiss();
    }

    public final void f(int i9) {
        LinearLayout linearLayout = new LinearLayout(getContext());
        X x8 = new X(getContext());
        this.f3531d = x8;
        x8.setVerticalScrollBarEnabled(false);
        X x9 = this.f3531d;
        if (x9 != null) {
            x9.setHorizontalScrollBarEnabled(false);
        }
        X x10 = this.f3531d;
        if (x10 != null) {
            x10.setWebViewClient(new S(this, 0));
        }
        X x11 = this.f3531d;
        WebSettings settings = x11 != null ? x11.getSettings() : null;
        if (settings != null) {
            settings.setJavaScriptEnabled(true);
        }
        X x12 = this.f3531d;
        if (x12 != null) {
            String str = this.f3528a;
            if (str == null) {
                throw new IllegalStateException("Required value was null.");
            }
            x12.loadUrl(str);
        }
        X x13 = this.f3531d;
        if (x13 != null) {
            x13.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        }
        X x14 = this.f3531d;
        if (x14 != null) {
            x14.setVisibility(4);
        }
        X x15 = this.f3531d;
        WebSettings settings2 = x15 != null ? x15.getSettings() : null;
        if (settings2 != null) {
            settings2.setSavePassword(false);
        }
        X x16 = this.f3531d;
        WebSettings settings3 = x16 != null ? x16.getSettings() : null;
        if (settings3 != null) {
            settings3.setSaveFormData(false);
        }
        X x17 = this.f3531d;
        if (x17 != null) {
            x17.setFocusable(true);
        }
        X x18 = this.f3531d;
        if (x18 != null) {
            x18.setFocusableInTouchMode(true);
        }
        X x19 = this.f3531d;
        if (x19 != null) {
            x19.setOnTouchListener(new O());
        }
        linearLayout.setPadding(i9, i9, i9, i9);
        linearLayout.addView(this.f3531d);
        linearLayout.setBackgroundColor(-872415232);
        FrameLayout frameLayout = this.f3534t;
        if (frameLayout != null) {
            frameLayout.addView(linearLayout);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        AutofillManager h9;
        boolean isAutofillSupported;
        boolean isEnabled;
        WindowManager.LayoutParams layoutParams;
        Window window;
        WindowManager.LayoutParams attributes;
        this.f3537w = false;
        Context context = getContext();
        kotlin.jvm.internal.k.e(context, "context");
        if (Build.VERSION.SDK_INT >= 26 && (h9 = D3.b.h(context.getSystemService(D3.b.i()))) != null) {
            isAutofillSupported = h9.isAutofillSupported();
            if (isAutofillSupported) {
                isEnabled = h9.isEnabled();
                if (isEnabled && (layoutParams = this.f3539y) != null && layoutParams.token == null) {
                    Activity ownerActivity = getOwnerActivity();
                    layoutParams.token = (ownerActivity == null || (window = ownerActivity.getWindow()) == null || (attributes = window.getAttributes()) == null) ? null : attributes.token;
                    WindowManager.LayoutParams layoutParams2 = this.f3539y;
                    Objects.toString(layoutParams2 != null ? layoutParams2.token : null);
                    q2.s sVar = q2.s.f15565a;
                }
            }
        }
        super.onAttachedToWindow();
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ProgressDialog progressDialog = new ProgressDialog(getContext());
        this.f3532e = progressDialog;
        progressDialog.requestWindowFeature(1);
        ProgressDialog progressDialog2 = this.f3532e;
        if (progressDialog2 != null) {
            progressDialog2.setMessage(getContext().getString(R.string.com_facebook_loading));
        }
        ProgressDialog progressDialog3 = this.f3532e;
        if (progressDialog3 != null) {
            progressDialog3.setCanceledOnTouchOutside(false);
        }
        ProgressDialog progressDialog4 = this.f3532e;
        if (progressDialog4 != null) {
            progressDialog4.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: J2.P
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    Y this$0 = Y.this;
                    kotlin.jvm.internal.k.f(this$0, "this$0");
                    this$0.cancel();
                }
            });
        }
        requestWindowFeature(1);
        this.f3534t = new FrameLayout(getContext());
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
        this.f3533f = imageView;
        imageView.setOnClickListener(new Q(this, 0));
        Drawable drawable = getContext().getResources().getDrawable(2131230860);
        ImageView imageView2 = this.f3533f;
        if (imageView2 != null) {
            imageView2.setImageDrawable(drawable);
        }
        ImageView imageView3 = this.f3533f;
        if (imageView3 != null) {
            imageView3.setVisibility(4);
        }
        if (this.f3528a != null) {
            ImageView imageView4 = this.f3533f;
            if (imageView4 == null) {
                throw new IllegalStateException("Required value was null.");
            }
            f((imageView4.getDrawable().getIntrinsicWidth() / 2) + 1);
        }
        FrameLayout frameLayout = this.f3534t;
        if (frameLayout != null) {
            frameLayout.addView(this.f3533f, new ViewGroup.LayoutParams(-2, -2));
        }
        FrameLayout frameLayout2 = this.f3534t;
        if (frameLayout2 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        setContentView(frameLayout2);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        this.f3537w = true;
        super.onDetachedFromWindow();
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i9, KeyEvent event) {
        kotlin.jvm.internal.k.f(event, "event");
        if (i9 == 4) {
            X x8 = this.f3531d;
            if (x8 != null && x8.canGoBack()) {
                X x9 = this.f3531d;
                if (x9 != null) {
                    x9.goBack();
                }
                return true;
            }
            cancel();
        }
        return super.onKeyDown(i9, event);
    }

    @Override // android.app.Dialog
    public final void onStart() {
        super.onStart();
        V v9 = this.f3535u;
        if (v9 != null) {
            if ((v9 != null ? v9.getStatus() : null) == AsyncTask.Status.PENDING) {
                if (v9 != null) {
                    v9.execute(new Void[0]);
                }
                ProgressDialog progressDialog = this.f3532e;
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
        V v9 = this.f3535u;
        if (v9 != null) {
            v9.cancel(true);
            ProgressDialog progressDialog = this.f3532e;
            if (progressDialog != null) {
                progressDialog.dismiss();
            }
        }
        super.onStop();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onWindowAttributesChanged(WindowManager.LayoutParams params) {
        kotlin.jvm.internal.k.f(params, "params");
        if (params.token == null) {
            this.f3539y = params;
        }
        super.onWindowAttributesChanged(params);
    }
}
