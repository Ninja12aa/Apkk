package p036c4;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.datastore.preferences.protobuf.C1443e;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC1469f;
import com.emarsys.core.util.log.LogLevel;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p020b4.h;
import p083f3.d;
import p084f4.b;
import p098g3.c;
import p098g3.i;
import p163k4.e;
import p163k4.f;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p193m3.j;

/* JADX INFO: compiled from: IamDialog.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0017\u0018\u0000 ?2\u00020\u0001:\u0001?B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B\t\b\u0016¢\u0006\u0004\b\u0006\u0010\bJ(\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010 \u001a\u00020\u00172\u0006\u0010!\u001a\u00020\u001bH\u0016J\u0018\u0010\"\u001a\u00020\u001f2\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nH\u0016J\u0012\u0010#\u001a\u00020\u001f2\b\u0010$\u001a\u0004\u0018\u00010%H\u0016J\u0012\u0010&\u001a\u00020\u001f2\b\u0010'\u001a\u0004\u0018\u00010(H\u0016J\u0014\u0010)\u001a\u0004\u0018\u00010\u00152\b\u0010'\u001a\u0004\u0018\u00010(H\u0013J&\u0010*\u001a\u0004\u0018\u00010+2\u0006\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010/2\b\u0010'\u001a\u0004\u0018\u00010(H\u0016J\b\u00100\u001a\u00020\u001fH\u0016J\b\u00101\u001a\u00020\u001fH\u0012J\b\u00102\u001a\u00020\u001fH\u0016J\u0010\u00103\u001a\u00020\u001f2\u0006\u00104\u001a\u000205H\u0016J\b\u00106\u001a\u00020\u001fH\u0016J\b\u00107\u001a\u00020\u001fH\u0016J\b\u00108\u001a\u00020\u001fH\u0016J\b\u00109\u001a\u00020\u001fH\u0016J\b\u0010:\u001a\u00020\u001fH\u0016J\u0010\u0010;\u001a\u00020\u001f2\u0006\u0010<\u001a\u00020(H\u0016J\b\u0010=\u001a\u00020\u001fH\u0012J\b\u0010>\u001a\u00020\u001fH\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u0092\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0092.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0092\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0092\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0092\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0092\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0092\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0011X\u0092\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001aX\u0092\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0092\u000e¢\u0006\u0002\n\u0000¨\u0006@"}, d2 = {"Lcom/emarsys/mobileengage/iam/dialog/IamDialog;", "Landroidx/fragment/app/DialogFragment;", "timestampProvider", "Lcom/emarsys/core/provider/timestamp/TimestampProvider;", "webViewFactory", "Lcom/emarsys/mobileengage/iam/webview/IamWebViewFactory;", "<init>", "(Lcom/emarsys/core/provider/timestamp/TimestampProvider;Lcom/emarsys/mobileengage/iam/webview/IamWebViewFactory;)V", "()V", "actions", "", "Lcom/emarsys/mobileengage/iam/dialog/action/OnDialogShownAction;", "webViewContainer", "Landroid/widget/FrameLayout;", "startTime", "", "dismissed", "", "html", "", "inAppMetaData", "Lcom/emarsys/mobileengage/iam/model/InAppMetaData;", "pendingPageLoadedListener", "Lcom/emarsys/mobileengage/iam/webview/MessageLoadedListener;", "webViewLoadTriggered", "activityReference", "Ljava/lang/ref/WeakReference;", "Landroid/app/Activity;", "iamWebView", "Lcom/emarsys/mobileengage/iam/webview/IamWebView;", "loadInApp", "", "messageLoadedListener", "activity", "setActions", "setInAppLoadingTime", "inAppLoadingTime", "Lcom/emarsys/core/util/log/entry/InAppLoadingTime;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "getInAppMetaDataFromBundle", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onStart", "triggerWebViewLoadOnce", "onResume", "onCancel", "dialog", "Landroid/content/DialogInterface;", "dismiss", "onPause", "onStop", "onDestroy", "onDestroyView", "onSaveInstanceState", "outState", "updateOnScreenTime", "saveOnScreenTime", "Companion", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class a extends DialogInterfaceOnCancelListenerC1469f {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final /* synthetic */ int f16455C = 0;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    @Nullable
    public WeakReference<Activity> f16456A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    @Nullable
    public p163k4.a f16457B;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NotNull
    public final Q2.a f16458q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NotNull
    public final e f16459r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    public List<? extends p052d4.a> f16460s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public FrameLayout f16461t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f16462u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f16463v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    public String f16464w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    public b f16465x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Nullable
    public h f16466y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f16467z;

    /* JADX INFO: renamed from: c4.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: IamDialog.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/emarsys/mobileengage/iam/dialog/IamDialog$Companion;", "", "<init>", "()V", "TAG", "", "CAMPAIGN_ID", "SID", "URL", "REQUEST_ID", "IS_SHOWN", "ON_SCREEN_TIME", "END_SCREEN_TIME", "LOADING_TIME", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class C0215a {
        private C0215a() {
        }

        public /* synthetic */ C0215a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new C0215a(null);
    }

    public a() {
        this(((j) W3.b.a()).M(), ((j) W3.b.a()).P());
    }

    public a(@NotNull Q2.a timestampProvider, @NotNull e webViewFactory) {
        Intrinsics.checkNotNullParameter(timestampProvider, "timestampProvider");
        Intrinsics.checkNotNullParameter(webViewFactory, "webViewFactory");
        this.f16458q = timestampProvider;
        this.f16459r = webViewFactory;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1469f
    public final void e() {
        i();
        f(false, false);
    }

    public final void h(@NotNull String html, @NotNull b inAppMetaData, @NotNull h messageLoadedListener, @NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(html, "html");
        Intrinsics.checkNotNullParameter(inAppMetaData, "inAppMetaData");
        Intrinsics.checkNotNullParameter(messageLoadedListener, "messageLoadedListener");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f16456A = new WeakReference<>(activity);
        this.f16464w = html;
        this.f16465x = inAppMetaData;
        this.f16466y = messageLoadedListener;
        if (this.f16457B == null) {
            this.f16457B = this.f16459r.a(activity);
        }
    }

    public final void i() {
        j();
        Bundle arguments = getArguments();
        if (arguments != null) {
            d.a aVar = d.f27256h;
            Serializable serializable = arguments.getSerializable("loading_time");
            Intrinsics.c(serializable);
            i iVar = new i(arguments.getLong("on_screen_time"), this.f16462u, arguments.getLong("end_screen_time"));
            String string = arguments.getString("id");
            Intrinsics.c(string);
            p098g3.d logEntry = new p098g3.d((c) serializable, iVar, string, arguments.getString("request_id"));
            aVar.getClass();
            Intrinsics.checkNotNullParameter(logEntry, "logEntry");
            G2.a.f2408a.getClass();
            if (G2.a.C0032a.f2410b != null) {
                d.a(((j) G2.b.a()).q(), LogLevel.METRIC, logEntry);
            }
        } else {
            d.a aVar2 = d.f27256h;
            p098g3.a aVar3 = new p098g3.a("reporting iamDialog", C1443e.r("error", "iamDialog - arguments has been null"));
            aVar2.getClass();
            d.a.b(aVar3);
        }
        this.f16463v = true;
    }

    public final void j() {
        if (this.f16463v) {
            return;
        }
        this.f16458q.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j10 = jCurrentTimeMillis - this.f16462u;
        Bundle arguments = getArguments();
        long j11 = arguments != null ? arguments.getLong("on_screen_time") : 0L;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            arguments2.putLong("on_screen_time", j11 + j10);
        }
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            arguments3.putLong("end_screen_time", jCurrentTimeMillis);
        }
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1469f, android.content.DialogInterface.OnCancelListener
    public final void onCancel(@NotNull DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        i();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1469f, androidx.fragment.app.ComponentCallbacksC1470g
    public final void onCreate(@Nullable Bundle savedInstanceState) {
        Activity activity;
        super.onCreate(savedInstanceState);
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.d("FragmentManager", "Setting style and theme for DialogFragment " + this + " to 2, 16973835");
        }
        this.f15048e = 2;
        this.f15049f = R.style.Theme.Dialog;
        WeakReference<Activity> weakReference = this.f16456A;
        if (weakReference == null || (activity = weakReference.get()) == null) {
            activity = getActivity();
        }
        String string = this.f16464w;
        if (string == null) {
            string = savedInstanceState != null ? savedInstanceState.getString("html") : null;
        }
        this.f16464w = string;
        b bVar = this.f16465x;
        b bVar2 = bVar;
        if (bVar == null) {
            p051d3.a.f26437a.getClass();
            if (Build.VERSION.SDK_INT < 33) {
                bVar2 = (b) (savedInstanceState != null ? savedInstanceState.getSerializable("inAppMetaData") : null);
            } else {
                bVar2 = savedInstanceState != null ? (b) savedInstanceState.getSerializable("inAppMetaData", b.class) : null;
            }
        }
        this.f16465x = bVar2;
        if (this.f16457B != null || activity == null) {
            return;
        }
        this.f16457B = this.f16459r.a(activity);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC1470g
    @Nullable
    public final View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(com.citymarket.nuevaapp.R.layout.mobile_engage_in_app_message, container, false);
        View viewFindViewById = viewInflate.findViewById(com.citymarket.nuevaapp.R.id.mobileEngageInAppMessageContainer);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.f16461t = (FrameLayout) viewFindViewById;
        return viewInflate;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC1470g
    public final void onDestroy() {
        super.onDestroy();
        p163k4.a aVar = this.f16457B;
        if (aVar != null) {
            aVar.f31047f.f17020c = null;
            WebView webView = aVar.f31044c;
            webView.removeJavascriptInterface("Android");
            webView.removeAllViews();
            webView.destroy();
        }
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1469f, androidx.fragment.app.ComponentCallbacksC1470g
    public final void onDestroyView() {
        Dialog dialog = this.f15055l;
        if (dialog != null) {
            Intrinsics.c(dialog);
            dialog.setDismissMessage(null);
        }
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.ComponentCallbacksC1470g
    public final void onPause() {
        j();
        super.onPause();
    }

    @Override // androidx.fragment.app.ComponentCallbacksC1470g
    public final void onResume() {
        List<? extends p052d4.a> list;
        super.onResume();
        this.f16458q.getClass();
        this.f16462u = System.currentTimeMillis();
        Bundle arguments = getArguments();
        if (arguments == null || arguments.getBoolean("isShown", false) || (list = this.f16460s) == null) {
            return;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            ((p052d4.a) it.next()).a(arguments.getString("id"), arguments.getString("sid"), arguments.getString("url"));
            arguments.putBoolean("isShown", true);
        }
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1469f, androidx.fragment.app.ComponentCallbacksC1470g
    public final void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        outState.putString("html", this.f16464w);
        outState.putSerializable("inAppMetaData", this.f16465x);
        super.onSaveInstanceState(outState);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1469f, androidx.fragment.app.ComponentCallbacksC1470g
    public final void onStart() {
        String str;
        b bVar;
        Window window;
        Window window2;
        super.onStart();
        FrameLayout frameLayout = this.f16461t;
        if (frameLayout == null) {
            Intrinsics.l("webViewContainer");
            throw null;
        }
        frameLayout.removeAllViews();
        p163k4.a aVar = this.f16457B;
        if (aVar != null) {
            WebView webView = aVar.f31044c;
            if (webView.getParent() == null) {
                FrameLayout frameLayout2 = this.f16461t;
                if (frameLayout2 == null) {
                    Intrinsics.l("webViewContainer");
                    throw null;
                }
                frameLayout2.addView(webView);
            }
        }
        Dialog dialog = this.f15055l;
        Window window3 = dialog != null ? dialog.getWindow() : null;
        Dialog dialog2 = this.f15055l;
        if (dialog2 != null && (window2 = dialog2.getWindow()) != null) {
            window2.setBackgroundDrawable(new ColorDrawable(0));
        }
        WindowManager.LayoutParams attributes = window3 != null ? window3.getAttributes() : null;
        if (attributes != null) {
            attributes.dimAmount = 0.0f;
        }
        if (window3 != null) {
            window3.setAttributes(attributes);
        }
        Dialog dialog3 = this.f15055l;
        if (dialog3 != null && (window = dialog3.getWindow()) != null) {
            window.setLayout(-1, -1);
        }
        if (this.f16467z || (str = this.f16464w) == null || (bVar = this.f16465x) == null) {
            return;
        }
        this.f16467z = true;
        f c1443e = this.f16466y;
        if (c1443e == null) {
            c1443e = new C1443e(4);
        }
        p163k4.a aVar2 = this.f16457B;
        if (aVar2 != null) {
            aVar2.a(str, bVar, c1443e);
        }
        this.f16466y = null;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1469f, androidx.fragment.app.ComponentCallbacksC1470g
    public final void onStop() {
        p163k4.a aVar = this.f16457B;
        if (aVar != null) {
            FrameLayout frameLayout = this.f16461t;
            if (frameLayout == null) {
                Intrinsics.l("webViewContainer");
                throw null;
            }
            frameLayout.removeView(aVar.f31044c);
        }
        super.onStop();
    }
}
