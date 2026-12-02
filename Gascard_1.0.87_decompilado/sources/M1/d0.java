package M1;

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
import android.os.Bundle;
import android.os.IBinder;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.KeyEvent;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.github.dart_lang.jni.R;
import com.google.android.libraries.barhopper.RecognitionOptions;
import io.sentry.SentryBaseEvent;
import java.util.Arrays;
import java.util.Locale;
import java.util.Objects;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class d0 extends Dialog {

    /* renamed from: f0, reason: collision with root package name */
    public static volatile int f2059f0;

    /* renamed from: H, reason: collision with root package name */
    public String f2060H;

    /* renamed from: L, reason: collision with root package name */
    public String f2061L;

    /* renamed from: M, reason: collision with root package name */
    public Y f2062M;

    /* renamed from: Q, reason: collision with root package name */
    public c0 f2063Q;

    /* renamed from: X, reason: collision with root package name */
    public ProgressDialog f2064X;

    /* renamed from: Y, reason: collision with root package name */
    public ImageView f2065Y;

    /* renamed from: Z, reason: collision with root package name */
    public FrameLayout f2066Z;

    /* renamed from: a0, reason: collision with root package name */
    public final a0 f2067a0;

    /* renamed from: b0, reason: collision with root package name */
    public boolean f2068b0;

    /* renamed from: c0, reason: collision with root package name */
    public boolean f2069c0;

    /* renamed from: d0, reason: collision with root package name */
    public boolean f2070d0;

    /* renamed from: e0, reason: collision with root package name */
    public WindowManager.LayoutParams f2071e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(B0.H h6, String str, Bundle bundle, U1.J j, Y y2) {
        super(h6, f2059f0);
        Uri a6;
        AbstractC0138j.m();
        this.f2061L = "fbconnect://success";
        bundle = bundle == null ? new Bundle() : bundle;
        String str2 = T.v(h6) ? "fbconnect://chrome_os_success" : "fbconnect://success";
        this.f2061L = str2;
        bundle.putString("redirect_uri", str2);
        bundle.putString("display", "touch");
        bundle.putString("client_id", t1.s.b());
        bundle.putString(SentryBaseEvent.JsonKeys.SDK, String.format(Locale.ROOT, "android-%s", Arrays.copyOf(new Object[]{"18.1.3"}, 1)));
        this.f2062M = y2;
        if (str.equals("share") && bundle.containsKey("media")) {
            this.f2067a0 = new a0(this, str, bundle);
            return;
        }
        if (b0.f2049a[j.ordinal()] == 1) {
            a6 = T.a(AbstractC0138j.e(), "oauth/authorize", bundle);
        } else {
            a6 = T.a(AbstractC0138j.d(), t1.s.d() + "/dialog/" + str, bundle);
        }
        this.f2060H = a6.toString();
    }

    public static int a(int i6, float f2, int i7, int i8) {
        double d6;
        int i9 = (int) (i6 / f2);
        if (i9 <= i7) {
            d6 = 1.0d;
        } else if (i9 >= i8) {
            d6 = 0.5d;
        } else {
            d6 = (((i8 - i9) / (i8 - i7)) * 0.5d) + 0.5d;
        }
        return (int) (i6 * d6);
    }

    public static final void b(B0.H h6) {
        Bundle bundle;
        if (h6 != null) {
            try {
                ApplicationInfo applicationInfo = h6.getPackageManager().getApplicationInfo(h6.getPackageName(), RecognitionOptions.ITF);
                if (applicationInfo != null) {
                    bundle = applicationInfo.metaData;
                } else {
                    bundle = null;
                }
                if (bundle != null && f2059f0 == 0) {
                    int i6 = applicationInfo.metaData.getInt("com.facebook.sdk.WebDialogTheme");
                    if (i6 == 0) {
                        i6 = R.style.com_facebook_activity_theme;
                    }
                    f2059f0 = i6;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
    }

    public Bundle c(String str) {
        Uri parse = Uri.parse(str);
        Bundle E6 = T.E(parse.getQuery());
        E6.putAll(T.E(parse.getFragment()));
        return E6;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        if (this.f2062M != null && !this.f2068b0) {
            e(new t1.p());
        }
    }

    public final void d() {
        int i6;
        Object systemService = getContext().getSystemService("window");
        G5.i.d("null cannot be cast to non-null type android.view.WindowManager", systemService);
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics);
        int i7 = displayMetrics.widthPixels;
        int i8 = displayMetrics.heightPixels;
        if (i7 < i8) {
            i6 = i7;
        } else {
            i6 = i8;
        }
        if (i7 < i8) {
            i7 = i8;
        }
        int min = Math.min(a(i6, displayMetrics.density, 480, 800), displayMetrics.widthPixels);
        int min2 = Math.min(a(i7, displayMetrics.density, 800, 1280), displayMetrics.heightPixels);
        Window window = getWindow();
        if (window != null) {
            window.setLayout(min, min2);
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        ProgressDialog progressDialog;
        c0 c0Var = this.f2063Q;
        if (c0Var != null) {
            c0Var.stopLoading();
        }
        if (!this.f2069c0 && (progressDialog = this.f2064X) != null && progressDialog.isShowing()) {
            progressDialog.dismiss();
        }
        super.dismiss();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [M1.Y] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [t1.n] */
    /* JADX WARN: Type inference failed for: r3v4 */
    public final void e(Exception exc) {
        ?? runtimeException;
        if (this.f2062M != null && !this.f2068b0) {
            this.f2068b0 = true;
            if (exc instanceof t1.n) {
                runtimeException = (t1.n) exc;
            } else {
                runtimeException = new RuntimeException(exc);
            }
            ?? r02 = this.f2062M;
            if (r02 != 0) {
                r02.a(null, runtimeException);
            }
            dismiss();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [M1.c0, android.view.View, android.webkit.WebView] */
    /* JADX WARN: Type inference failed for: r2v13, types: [java.lang.Object, android.view.View$OnTouchListener] */
    public final void f(int i6) {
        WebSettings webSettings;
        WebSettings webSettings2;
        LinearLayout linearLayout = new LinearLayout(getContext());
        ?? webView = new WebView(getContext());
        this.f2063Q = webView;
        webView.setVerticalScrollBarEnabled(false);
        c0 c0Var = this.f2063Q;
        if (c0Var != null) {
            c0Var.setHorizontalScrollBarEnabled(false);
        }
        c0 c0Var2 = this.f2063Q;
        if (c0Var2 != null) {
            c0Var2.setWebViewClient(new X(0, this));
        }
        c0 c0Var3 = this.f2063Q;
        WebSettings webSettings3 = null;
        if (c0Var3 != null) {
            webSettings = c0Var3.getSettings();
        } else {
            webSettings = null;
        }
        if (webSettings != null) {
            webSettings.setJavaScriptEnabled(true);
        }
        c0 c0Var4 = this.f2063Q;
        if (c0Var4 != null) {
            String str = this.f2060H;
            if (str != null) {
                c0Var4.loadUrl(str);
            } else {
                throw new IllegalStateException("Required value was null.");
            }
        }
        c0 c0Var5 = this.f2063Q;
        if (c0Var5 != null) {
            c0Var5.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        }
        c0 c0Var6 = this.f2063Q;
        if (c0Var6 != null) {
            c0Var6.setVisibility(4);
        }
        c0 c0Var7 = this.f2063Q;
        if (c0Var7 != null) {
            webSettings2 = c0Var7.getSettings();
        } else {
            webSettings2 = null;
        }
        if (webSettings2 != null) {
            webSettings2.setSavePassword(false);
        }
        c0 c0Var8 = this.f2063Q;
        if (c0Var8 != null) {
            webSettings3 = c0Var8.getSettings();
        }
        if (webSettings3 != null) {
            webSettings3.setSaveFormData(false);
        }
        c0 c0Var9 = this.f2063Q;
        if (c0Var9 != null) {
            c0Var9.setFocusable(true);
        }
        c0 c0Var10 = this.f2063Q;
        if (c0Var10 != null) {
            c0Var10.setFocusableInTouchMode(true);
        }
        c0 c0Var11 = this.f2063Q;
        if (c0Var11 != 0) {
            c0Var11.setOnTouchListener(new Object());
        }
        linearLayout.setPadding(i6, i6, i6, i6);
        linearLayout.addView(this.f2063Q);
        linearLayout.setBackgroundColor(-872415232);
        FrameLayout frameLayout = this.f2066Z;
        if (frameLayout != null) {
            frameLayout.addView(linearLayout);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        WindowManager.LayoutParams layoutParams;
        IBinder iBinder;
        Window window;
        WindowManager.LayoutParams attributes;
        this.f2069c0 = false;
        Context context = getContext();
        G5.i.e("context", context);
        if (T.D(context) && (layoutParams = this.f2071e0) != null && layoutParams.token == null) {
            Activity ownerActivity = getOwnerActivity();
            IBinder iBinder2 = null;
            if (ownerActivity != null && (window = ownerActivity.getWindow()) != null && (attributes = window.getAttributes()) != null) {
                iBinder = attributes.token;
            } else {
                iBinder = null;
            }
            layoutParams.token = iBinder;
            WindowManager.LayoutParams layoutParams2 = this.f2071e0;
            if (layoutParams2 != null) {
                iBinder2 = layoutParams2.token;
            }
            Objects.toString(iBinder2);
            t1.s sVar = t1.s.f12996a;
        }
        super.onAttachedToWindow();
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ProgressDialog progressDialog = new ProgressDialog(getContext());
        this.f2064X = progressDialog;
        progressDialog.requestWindowFeature(1);
        ProgressDialog progressDialog2 = this.f2064X;
        if (progressDialog2 != null) {
            progressDialog2.setMessage(getContext().getString(R.string.com_facebook_loading));
        }
        ProgressDialog progressDialog3 = this.f2064X;
        if (progressDialog3 != null) {
            progressDialog3.setCanceledOnTouchOutside(false);
        }
        ProgressDialog progressDialog4 = this.f2064X;
        if (progressDialog4 != null) {
            progressDialog4.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: M1.V
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    d0 d0Var = d0.this;
                    G5.i.f("this$0", d0Var);
                    d0Var.cancel();
                }
            });
        }
        requestWindowFeature(1);
        this.f2066Z = new FrameLayout(getContext());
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
        this.f2065Y = imageView;
        imageView.setOnClickListener(new W(this, 0));
        Drawable drawable = getContext().getResources().getDrawable(2131165280);
        ImageView imageView2 = this.f2065Y;
        if (imageView2 != null) {
            imageView2.setImageDrawable(drawable);
        }
        ImageView imageView3 = this.f2065Y;
        if (imageView3 != null) {
            imageView3.setVisibility(4);
        }
        if (this.f2060H != null) {
            ImageView imageView4 = this.f2065Y;
            if (imageView4 != null) {
                f((imageView4.getDrawable().getIntrinsicWidth() / 2) + 1);
            } else {
                throw new IllegalStateException("Required value was null.");
            }
        }
        FrameLayout frameLayout = this.f2066Z;
        if (frameLayout != null) {
            frameLayout.addView(this.f2065Y, new ViewGroup.LayoutParams(-2, -2));
        }
        FrameLayout frameLayout2 = this.f2066Z;
        if (frameLayout2 != null) {
            setContentView(frameLayout2);
            return;
        }
        throw new IllegalStateException("Required value was null.");
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        this.f2069c0 = true;
        super.onDetachedFromWindow();
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i6, KeyEvent keyEvent) {
        G5.i.f("event", keyEvent);
        if (i6 == 4) {
            c0 c0Var = this.f2063Q;
            if (c0Var != null && c0Var.canGoBack()) {
                c0 c0Var2 = this.f2063Q;
                if (c0Var2 != null) {
                    c0Var2.goBack();
                }
                return true;
            }
            cancel();
        }
        return super.onKeyDown(i6, keyEvent);
    }

    @Override // android.app.Dialog
    public final void onStart() {
        AsyncTask.Status status;
        super.onStart();
        a0 a0Var = this.f2067a0;
        if (a0Var != null) {
            if (a0Var != null) {
                status = a0Var.getStatus();
            } else {
                status = null;
            }
            if (status == AsyncTask.Status.PENDING) {
                if (a0Var != null) {
                    a0Var.execute(new Void[0]);
                }
                ProgressDialog progressDialog = this.f2064X;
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
        a0 a0Var = this.f2067a0;
        if (a0Var != null) {
            a0Var.cancel(true);
            ProgressDialog progressDialog = this.f2064X;
            if (progressDialog != null) {
                progressDialog.dismiss();
            }
        }
        super.onStop();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
        G5.i.f("params", layoutParams);
        if (layoutParams.token == null) {
            this.f2071e0 = layoutParams;
        }
        super.onWindowAttributesChanged(layoutParams);
    }
}
