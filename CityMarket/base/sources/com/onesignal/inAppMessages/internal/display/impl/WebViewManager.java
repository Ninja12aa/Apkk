package com.onesignal.inAppMessages.internal.display.impl;

import S9.a;
import X9.C1277a;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Base64;
import android.view.View;
import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.camera.camera2.pipe.internal.j;
import androidx.datastore.preferences.protobuf.C1443e;
import com.google.mlkit.common.MlKitException;
import com.medallia.digital.mobilesdk.S0;
import com.onesignal.common.AndroidUtils;
import com.onesignal.common.threading.F;
import com.onesignal.debug.LogLevel;
import com.onesignal.inAppMessages.internal.display.impl.WebViewManager;
import java.nio.charset.Charset;
import java.util.Locale;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;
import p041c9.p;
import p042ca.A;
import p042ca.o;
import p042ca.s;
import p042ca.t;
import p042ca.u;
import p042ca.v;
import p042ca.w;
import p042ca.y;
import p042ca.z;
import p077ed.i;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.I;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;
import p174kotlin.jvm.internal.StringCompanionObject;
import p174kotlin.text.StringsKt;
import p174kotlin.text.n;

/* JADX INFO: compiled from: WebViewManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001:\u0003\u0010\u0011\u0012B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0013"}, d2 = {"Lcom/onesignal/inAppMessages/internal/display/impl/WebViewManager;", "Ln9/c;", "LX9/a;", "message", "Landroid/app/Activity;", "activity", "LX9/d;", "messageContent", "Lea/b;", "_lifecycle", "Ln9/e;", "_applicationService", "Lja/a;", "_promptFactory", "<init>", "(LX9/a;Landroid/app/Activity;LX9/d;Lea/b;Ln9/e;Lja/a;)V", "a", "b", "Position", "com.onesignal.inAppMessages"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class WebViewManager implements p215n9.c {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f25819r;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final C1277a f25820a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public Activity f25821b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final X9.d f25822c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final p074ea.b f25823d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final p215n9.e f25824e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final p153ja.a f25825f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final Ce.d f25826g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public volatile o f25827h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public volatile com.onesignal.inAppMessages.internal.display.impl.c f25828i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public String f25829j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public volatile Integer f25830k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public final Object f25831l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public volatile boolean f25832m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f25833n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f25834o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public volatile boolean f25835p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    public p042ca.e f25836q;

    /* JADX INFO: compiled from: WebViewManager.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/onesignal/inAppMessages/internal/display/impl/WebViewManager$Position;", "", "(Ljava/lang/String;I)V", "isBanner", "", "()Z", "TOP_BANNER", "BOTTOM_BANNER", "CENTER_MODAL", "FULL_SCREEN", "com.onesignal.inAppMessages"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public enum Position {
        TOP_BANNER,
        BOTTOM_BANNER,
        CENTER_MODAL,
        FULL_SCREEN;

        private static final /* synthetic */ p092fd.a $ENTRIES = p092fd.b.a(values());

        /* JADX INFO: compiled from: WebViewManager.kt */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f25837a;

            static {
                int[] iArr = new int[Position.values().length];
                try {
                    iArr[Position.TOP_BANNER.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Position.BOTTOM_BANNER.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f25837a = iArr;
            }
        }

        @NotNull
        public static p092fd.a<Position> getEntries() {
            return $ENTRIES;
        }

        public final boolean isBanner() {
            int i10 = a.f25837a[ordinal()];
            return i10 == 1 || i10 == 2;
        }
    }

    /* JADX INFO: compiled from: WebViewManager.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0006R\u0014\u0010\f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u0006R\u0014\u0010\r\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u0006R\u0014\u0010\u000e\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u0006R\u0014\u0010\u000f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0006R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0006R\u0014\u0010\u0015\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0006R\u0014\u0010\u0016\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0006R\u0014\u0010\u0017\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0006¨\u0006\u0018"}, d2 = {"Lcom/onesignal/inAppMessages/internal/display/impl/WebViewManager$a;", "", "<init>", "()V", "", "EVENT_TYPE_ACTION_TAKEN", "Ljava/lang/String;", "EVENT_TYPE_KEY", "EVENT_TYPE_PAGE_CHANGE", "EVENT_TYPE_RENDERING_COMPLETE", "EVENT_TYPE_RESIZE", "GET_PAGE_META_DATA_JS_FUNCTION", "IAM_DISPLAY_LOCATION_KEY", "IAM_DRAG_TO_DISMISS_DISABLED_KEY", "IAM_PAGE_META_DATA_KEY", "JS_OBJ_NAME", "", "LOG_BODY_SNIPPET_MAX_CHARS", "I", "MARGIN_PX_SIZE", "SAFE_AREA_JS_OBJECT", "SAFE_AREA_MARKER", "SET_SAFE_AREA_INSETS_JS_FUNCTION", "SET_SAFE_AREA_INSETS_SCRIPT", "com.onesignal.inAppMessages"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: WebViewManager.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0080\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/onesignal/inAppMessages/internal/display/impl/WebViewManager$b;", "", "<init>", "(Lcom/onesignal/inAppMessages/internal/display/impl/WebViewManager;)V", "", "message", "", "postMessage", "(Ljava/lang/String;)V", "com.onesignal.inAppMessages"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class b {
        public b() {
        }

        public final void a(JSONObject jSONObject) throws JSONException {
            JSONObject jSONObject2 = jSONObject.getJSONObject("body");
            Intrinsics.c(jSONObject2);
            String strI = p041c9.h.i("id", jSONObject2);
            WebViewManager.this.f25835p = jSONObject2.getBoolean("close");
            if (WebViewManager.this.f25820a.f9635k) {
                X9.c cVar = new X9.c(jSONObject2, WebViewManager.this.f25825f);
                WebViewManager webViewManager = WebViewManager.this;
                webViewManager.f25823d.G(webViewManager.f25820a, cVar);
            } else if (strI != null) {
                X9.c cVar2 = new X9.c(jSONObject2, WebViewManager.this.f25825f);
                WebViewManager webViewManager2 = WebViewManager.this;
                webViewManager2.f25823d.d(webViewManager2.f25820a, cVar2);
            }
            if (WebViewManager.this.f25835p) {
                WebViewManager webViewManager3 = WebViewManager.this;
                webViewManager3.getClass();
                F.f(new s(webViewManager3, null));
            }
        }

        public final void b(JSONObject jSONObject) {
            boolean z10;
            if (WebViewManager.this.f25832m) {
                return;
            }
            Position positionValueOf = Position.FULL_SCREEN;
            try {
                if (jSONObject.has("displayLocation") && !Intrinsics.a(jSONObject.get("displayLocation"), "")) {
                    String strOptString = jSONObject.optString("displayLocation", "FULL_SCREEN");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    Locale locale = Locale.getDefault();
                    Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                    String upperCase = strOptString.toUpperCase(locale);
                    Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                    positionValueOf = Position.valueOf(upperCase);
                }
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
            int iG = -1;
            if (positionValueOf != Position.FULL_SCREEN) {
                try {
                    WebViewManager webViewManager = WebViewManager.this;
                    Activity activity = webViewManager.f25821b;
                    JSONObject jSONObject2 = jSONObject.getJSONObject("pageMetaData");
                    Intrinsics.checkNotNullExpressionValue(jSONObject2, "getJSONObject(...)");
                    iG = webViewManager.g(activity, jSONObject2);
                } catch (JSONException unused) {
                }
            }
            try {
                z10 = jSONObject.getBoolean("dragToDismissDisabled");
            } catch (JSONException unused2) {
                z10 = false;
            }
            WebViewManager webViewManager2 = WebViewManager.this;
            X9.d dVar = webViewManager2.f25822c;
            dVar.f9652e = positionValueOf;
            dVar.f9654g = iG;
            synchronized (webViewManager2.f25831l) {
                if (webViewManager2.f25832m) {
                    return;
                }
                o oVar = webViewManager2.f25827h;
                if (oVar == null) {
                    return;
                }
                webViewManager2.f25830k = Integer.valueOf(webViewManager2.f25822c.f9654g);
                AndroidUtils androidUtils = AndroidUtils.f25600a;
                Context contextF = webViewManager2.f25824e.f();
                androidUtils.getClass();
                com.onesignal.inAppMessages.internal.display.impl.c cVar = new com.onesignal.inAppMessages.internal.display.impl.c(oVar, webViewManager2.f25822c, z10, AndroidUtils.b(contextF, "com.onesignal.inAppMessageHideGrayOverlay"));
                webViewManager2.f25828i = cVar;
                cVar.f25881s = new u(webViewManager2, webViewManager2);
                Unit unit = Unit.f31176a;
                webViewManager2.f25824e.j(webViewManager2);
                synchronized (webViewManager2.f25831l) {
                    if (webViewManager2.f25832m) {
                        webViewManager2.f25824e.e(webViewManager2);
                    }
                }
            }
        }

        @JavascriptInterface
        public final void postMessage(@NotNull String message) {
            com.onesignal.inAppMessages.internal.display.impl.c cVar;
            Intrinsics.checkNotNullParameter(message, "message");
            try {
                S9.a.b("OSJavaScriptInterface:postMessage: " + message);
                JSONObject jSONObject = new JSONObject(message);
                String string = jSONObject.getString(S0.f24292a);
                if (string != null) {
                    switch (string.hashCode()) {
                        case -1484226720:
                            if (string.equals("page_change")) {
                                X9.g gVar = new X9.g(jSONObject);
                                WebViewManager webViewManager = WebViewManager.this;
                                webViewManager.f25823d.k(webViewManager.f25820a, gVar);
                            }
                            break;
                        case -934437708:
                            string.equals("resize");
                            break;
                        case 42998156:
                            if (string.equals("rendering_complete")) {
                                b(jSONObject);
                            }
                            break;
                        case 1851145598:
                            if (string.equals("action_taken") && (cVar = WebViewManager.this.f25828i) != null && !cVar.f25878p) {
                                a(jSONObject);
                            }
                            break;
                    }
                }
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
        }
    }

    /* JADX INFO: compiled from: WebViewManager.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class c extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ I<com.onesignal.inAppMessages.internal.display.impl.c> f25839a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(I<com.onesignal.inAppMessages.internal.display.impl.c> i10) {
            super(0);
            this.f25839a = i10;
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final Unit invoke() {
            this.f25839a.f31220a.i();
            return Unit.f31176a;
        }
    }

    /* JADX INFO: compiled from: WebViewManager.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @p077ed.e(c = "com.onesignal.inAppMessages.internal.display.impl.WebViewManager$onActivityAvailable$1", f = "WebViewManager.kt", l = {337, 342, 346}, m = "invokeSuspend")
    public static final class d extends i implements Function1<p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f25840a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f25841b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ WebViewManager f25842c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, WebViewManager webViewManager, p045cd.b<? super d> bVar) {
            super(1, bVar);
            this.f25841b = str;
            this.f25842c = webViewManager;
        }

        @Override // p077ed.a
        @NotNull
        public final p045cd.b<Unit> create(@NotNull p045cd.b<?> bVar) {
            return new d(this.f25841b, this.f25842c, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Object invoke(p045cd.b<? super Unit> bVar) {
            return ((d) create(bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f25840a;
            if (i10 == 0) {
                q.b(obj);
                String str = this.f25841b;
                if (str == null) {
                    WebViewManager webViewManager = this.f25842c;
                    this.f25840a = 1;
                    int i11 = WebViewManager.f25819r;
                    if (webViewManager.j(null, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else if (str.equals(this.f25842c.f25829j)) {
                    WebViewManager webViewManager2 = this.f25842c;
                    this.f25840a = 3;
                    if (WebViewManager.b(webViewManager2, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else if (!this.f25842c.f25835p) {
                    com.onesignal.inAppMessages.internal.display.impl.c cVar = this.f25842c.f25828i;
                    if (cVar != null) {
                        cVar.i();
                    }
                    WebViewManager webViewManager3 = this.f25842c;
                    Integer num = webViewManager3.f25830k;
                    this.f25840a = 2;
                    if (webViewManager3.j(num, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
            } else {
                if (i10 != 1 && i10 != 2 && i10 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q.b(obj);
            }
            return Unit.f31176a;
        }
    }

    static {
        new a(null);
        p.f16556a.getClass();
        f25819r = p.a(24);
    }

    public WebViewManager(@NotNull C1277a message, @NotNull Activity activity, @NotNull X9.d messageContent, @NotNull p074ea.b _lifecycle, @NotNull p215n9.e _applicationService, @NotNull p153ja.a _promptFactory) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(messageContent, "messageContent");
        Intrinsics.checkNotNullParameter(_lifecycle, "_lifecycle");
        Intrinsics.checkNotNullParameter(_applicationService, "_applicationService");
        Intrinsics.checkNotNullParameter(_promptFactory, "_promptFactory");
        this.f25820a = message;
        this.f25821b = activity;
        this.f25822c = messageContent;
        this.f25823d = _lifecycle;
        this.f25824e = _applicationService;
        this.f25825f = _promptFactory;
        this.f25826g = Ce.e.a();
        this.f25831l = new Object();
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:51:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object b(WebViewManager webViewManager, p077ed.c cVar) {
        t tVar;
        o oVar;
        final WebViewManager webViewManager2;
        o oVar2;
        webViewManager.getClass();
        if (cVar instanceof t) {
            tVar = (t) cVar;
            int i10 = tVar.f16629e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                tVar.f16629e = i10 - Integer.MIN_VALUE;
            } else {
                tVar = new t(webViewManager, cVar);
            }
        } else {
            tVar = new t(webViewManager, cVar);
        }
        Object obj = tVar.f16627c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = tVar.f16629e;
        if (i11 == 0) {
            q.b(obj);
            com.onesignal.inAppMessages.internal.display.impl.c cVar2 = webViewManager.f25828i;
            if (webViewManager.f25832m || cVar2 == null || webViewManager.f25827h == null) {
                return Unit.f31176a;
            }
            if (cVar2.f25874l == Position.FULL_SCREEN && !webViewManager.f25822c.f9651d) {
                tVar.f16629e = 1;
                if (webViewManager.j(null, tVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                return Unit.f31176a;
            }
            S9.a.b("In app message new activity, calculate height and show ");
            p215n9.e eVar = webViewManager.f25824e;
            tVar.f16625a = webViewManager;
            tVar.f16629e = 2;
            if (eVar.g(tVar) == coroutineSingletons) {
                return coroutineSingletons;
            }
            oVar = webViewManager.f25827h;
            if (!webViewManager.f25832m) {
                webViewManager.h(webViewManager.f25821b, oVar);
                tVar.f16625a = webViewManager;
                tVar.f16626b = oVar;
                tVar.f16629e = 3;
                if (F.i(new A(webViewManager, null), tVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                webViewManager2 = webViewManager;
                oVar2 = oVar;
                oVar2.evaluateJavascript("getPageMetaData()", new ValueCallback() { // from class: ca.r
                    @Override // android.webkit.ValueCallback
                    public final void onReceiveValue(Object obj2) {
                        String str = (String) obj2;
                        int i12 = WebViewManager.f25819r;
                        WebViewManager this$0 = this.f16622a;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        this$0.getClass();
                        if (str == null || StringsKt.G(str) || str.equals("null")) {
                            a.i("calculateHeightAndShowWebViewAfterNewActivity: empty/null page metadata from WebView; skipping height update", null);
                            return;
                        }
                        try {
                            F.g(new x(this$0, this$0.g(this$0.f25821b, new JSONObject(str)), null));
                        } catch (JSONException e10) {
                            a.i("calculateHeightAndShowWebViewAfterNewActivity: could not parse page metadata; snippet=" + WebViewManager.c(str), e10);
                        }
                    }
                });
            }
        } else {
            if (i11 == 1) {
                q.b(obj);
                return Unit.f31176a;
            }
            if (i11 == 2) {
                webViewManager = tVar.f16625a;
                q.b(obj);
                oVar = webViewManager.f25827h;
                if (!webViewManager.f25832m && oVar != null) {
                    webViewManager.h(webViewManager.f25821b, oVar);
                    tVar.f16625a = webViewManager;
                    tVar.f16626b = oVar;
                    tVar.f16629e = 3;
                    if (F.i(new A(webViewManager, null), tVar) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    webViewManager2 = webViewManager;
                    oVar2 = oVar;
                }
            } else {
                if (i11 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                oVar2 = tVar.f16626b;
                webViewManager2 = tVar.f16625a;
                q.b(obj);
            }
            oVar2.evaluateJavascript("getPageMetaData()", new ValueCallback() { // from class: ca.r
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj2) {
                    String str = (String) obj2;
                    int i12 = WebViewManager.f25819r;
                    WebViewManager this$0 = this.f16622a;
                    Intrinsics.checkNotNullParameter(this$0, "this$0");
                    this$0.getClass();
                    if (str == null || StringsKt.G(str) || str.equals("null")) {
                        a.i("calculateHeightAndShowWebViewAfterNewActivity: empty/null page metadata from WebView; skipping height update", null);
                        return;
                    }
                    try {
                        F.g(new x(this$0, this$0.g(this$0.f25821b, new JSONObject(str)), null));
                    } catch (JSONException e10) {
                        a.i("calculateHeightAndShowWebViewAfterNewActivity: could not parse page metadata; snippet=" + WebViewManager.c(str), e10);
                    }
                }
            });
        }
        return Unit.f31176a;
    }

    public static String c(String str) {
        if (str == null || str.length() == 0) {
            return "<empty>";
        }
        String strN = n.n(n.n(str, '\n', ' '), '\r', ' ');
        if (strN.length() <= 200) {
            return strN;
        }
        return p174kotlin.text.s.A(MlKitException.CODE_SCANNER_UNAVAILABLE, strN) + (char) 8230;
    }

    @NotNull
    public static String e(@NotNull X9.d content, @NotNull Activity activity) {
        String strL;
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(activity, "activity");
        String str = content.f9648a;
        if (str == null || str.length() == 0) {
            S9.a.i("In-app message HTML is empty.", null);
            strL = "";
        } else {
            String strU = StringsKt.U(str, "<!-- onesignal-safe-area -->");
            p.f16556a.getClass();
            int[] iArrB = p.b(activity);
            StringCompanionObject stringCompanionObject = StringCompanionObject.f31225a;
            strL = j.l(strU, C1443e.m(1, "\n\n<!-- onesignal-safe-area -->\n<script>\n    if (typeof setSafeAreaInsets === 'function') { setSafeAreaInsets(%s); }\n</script>", "format(...)", new Object[]{C1443e.m(4, "{\n   top: %d,\n   bottom: %d,\n   right: %d,\n   left: %d,\n}", "format(...)", new Object[]{Integer.valueOf(iArrB[0]), Integer.valueOf(iArrB[1]), Integer.valueOf(iArrB[2]), Integer.valueOf(iArrB[3])})}));
            content.f9648a = strL;
        }
        Charset charsetForName = Charset.forName("UTF-8");
        Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
        byte[] bytes = strL.getBytes(charsetForName);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        String strEncodeToString = Base64.encodeToString(bytes, 2);
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
        return strEncodeToString;
    }

    @Override // p215n9.c
    public final void a(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        String str = this.f25829j;
        this.f25821b = activity;
        this.f25829j = activity.getLocalClassName();
        S9.a.b("In app message activity available currentActivityName: " + this.f25829j + " lastActivityName: " + str);
        F.h(new d(str, this, null));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [T, com.onesignal.inAppMessages.internal.display.impl.c] */
    @Nullable
    public final Object d(@NotNull p077ed.c cVar) {
        w wVar;
        WebViewManager webViewManager;
        if (cVar instanceof w) {
            wVar = (w) cVar;
            int i10 = wVar.f16636d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                wVar.f16636d = i10 - Integer.MIN_VALUE;
            } else {
                wVar = new w(this, cVar);
            }
        } else {
            wVar = new w(this, cVar);
        }
        Object obj = wVar.f16634b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = wVar.f16636d;
        if (i11 == 0) {
            q.b(obj);
            I i12 = new I();
            synchronized (this.f25831l) {
                if (this.f25832m) {
                    return Unit.f31176a;
                }
                this.f25832m = true;
                this.f25835p = true;
                i12.f31220a = this.f25828i;
                Unit unit = Unit.f31176a;
                this.f25823d.o(this.f25820a);
                com.onesignal.inAppMessages.internal.display.impl.c cVar2 = (com.onesignal.inAppMessages.internal.display.impl.c) i12.f31220a;
                if (cVar2 != null) {
                    wVar.f16633a = this;
                    wVar.f16636d = 1;
                    if (cVar2.f(wVar) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                webViewManager = this;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            webViewManager = wVar.f16633a;
            q.b(obj);
        }
        webViewManager.f();
        return Unit.f31176a;
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [T, com.onesignal.inAppMessages.internal.display.impl.c] */
    public final void f() {
        int i10 = 1;
        I i11 = new I();
        synchronized (this.f25831l) {
            this.f25832m = true;
            this.f25835p = true;
            if (this.f25833n) {
                return;
            }
            this.f25833n = true;
            boolean z10 = this.f25834o;
            this.f25834o = true;
            this.f25824e.e(this);
            i11.f31220a = this.f25828i;
            this.f25828i = null;
            o oVar = this.f25827h;
            this.f25827h = null;
            p042ca.e eVar = this.f25836q;
            this.f25836q = null;
            Unit unit = Unit.f31176a;
            if (i11.f31220a != 0) {
                c cVar = new c(i11);
                AndroidUtils.f25600a.getClass();
                if (AndroidUtils.h()) {
                    cVar.invoke();
                } else {
                    new Handler(Looper.getMainLooper()).post(new I9.c(cVar, i10));
                }
            }
            if (oVar != null) {
                v vVar = new v(oVar);
                AndroidUtils.f25600a.getClass();
                if (AndroidUtils.h()) {
                    vVar.invoke();
                } else {
                    new Handler(Looper.getMainLooper()).post(new I9.c(vVar, i10));
                }
            }
            if (!z10) {
                this.f25823d.z(this.f25820a);
            }
            if (eVar != null) {
                eVar.invoke();
            }
        }
    }

    public final int g(Activity activity, JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("rect");
        int iOptInt = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optInt("height", -1) : -1;
        if (iOptInt < 0) {
            S9.a.i("pageRectToViewHeight could not get page height (missing/invalid 'rect.height'); snippet=" + c(jSONObject.toString()), null);
            return -1;
        }
        p pVar = p.f16556a;
        pVar.getClass();
        int iA = p.a(iOptInt);
        S9.a.b("getPageHeightData:pxHeight: " + iA);
        int i10 = this.f25822c.f9651d ? 0 : f25819r * 2;
        pVar.getClass();
        int iC = p.c(activity) - i10;
        if (iA <= iC) {
            return iA;
        }
        S9.a.b("getPageHeightData:pxHeight is over screen max: " + iC);
        return iC;
    }

    public final void h(Activity activity, o oVar) {
        int iWidth;
        X9.d dVar = this.f25822c;
        boolean z10 = dVar.f9651d;
        int i10 = f25819r;
        if (z10) {
            p.f16556a.getClass();
            Intrinsics.checkNotNullParameter(activity, "activity");
            View decorView = activity.getWindow().getDecorView();
            Intrinsics.checkNotNullExpressionValue(decorView, "getDecorView(...)");
            iWidth = decorView.getWidth();
        } else {
            p.f16556a.getClass();
            Intrinsics.checkNotNullParameter(activity, "activity");
            Rect rect = new Rect();
            activity.getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
            iWidth = rect.width() - (i10 * 2);
        }
        int i11 = dVar.f9651d ? 0 : i10 * 2;
        p.f16556a.getClass();
        oVar.layout(0, 0, iWidth, p.c(activity) - i11);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object i(@NotNull Activity activity, @NotNull String str, boolean z10, @NotNull p077ed.c cVar) {
        y yVar;
        boolean z11;
        WebViewManager webViewManager;
        Activity activity2;
        o oVar;
        if (cVar instanceof y) {
            yVar = (y) cVar;
            int i10 = yVar.f16646g;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                yVar.f16646g = i10 - Integer.MIN_VALUE;
            } else {
                yVar = new y(this, cVar);
            }
        } else {
            yVar = new y(this, cVar);
        }
        Object obj = yVar.f16644e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = yVar.f16646g;
        if (i11 == 0) {
            q.b(obj);
            if (this.f25832m) {
                return Unit.f31176a;
            }
            if (S9.a.a(LogLevel.DEBUG)) {
                WebView.setWebContentsDebuggingEnabled(true);
            }
            o webView = new o(activity);
            webView.setOverScrollMode(2);
            webView.setVerticalScrollBarEnabled(false);
            webView.setHorizontalScrollBarEnabled(false);
            Intrinsics.checkNotNullParameter(webView, "webView");
            WebSettings settings = webView.getSettings();
            settings.setJavaScriptEnabled(true);
            settings.setAllowFileAccess(false);
            settings.setAllowFileAccessFromFileURLs(false);
            settings.setAllowUniversalAccessFromFileURLs(false);
            settings.setMixedContentMode(1);
            webView.addJavascriptInterface(new b(), "OSAndroid");
            if (z10) {
                webView.setSystemUiVisibility(1792);
                if (Build.VERSION.SDK_INT >= 30) {
                    webView.setFitsSystemWindows(false);
                }
            }
            synchronized (this.f25831l) {
                if (this.f25832m) {
                    v vVar = new v(webView);
                    AndroidUtils.f25600a.getClass();
                    if (AndroidUtils.h()) {
                        vVar.invoke();
                    } else {
                        new Handler(Looper.getMainLooper()).post(new I9.c(vVar, 1));
                    }
                    z11 = false;
                } else {
                    this.f25827h = webView;
                    z11 = true;
                }
            }
            if (!z11) {
                return Unit.f31176a;
            }
            this.f25823d.A(this.f25820a);
            p215n9.e eVar = this.f25824e;
            yVar.f16640a = this;
            yVar.f16641b = activity;
            yVar.f16642c = str;
            yVar.f16643d = webView;
            yVar.f16646g = 1;
            if (eVar.g(yVar) == coroutineSingletons) {
                return coroutineSingletons;
            }
            webViewManager = this;
            activity2 = activity;
            oVar = webView;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            oVar = yVar.f16643d;
            str = yVar.f16642c;
            activity2 = yVar.f16641b;
            webViewManager = yVar.f16640a;
            q.b(obj);
        }
        synchronized (webViewManager.f25831l) {
            try {
                boolean z12 = webViewManager.f25827h == oVar;
                if (webViewManager.f25832m || !z12) {
                    if (z12) {
                        webViewManager.f25827h = null;
                    }
                    v vVar2 = new v(oVar);
                    AndroidUtils.f25600a.getClass();
                    if (AndroidUtils.h()) {
                        vVar2.invoke();
                    } else {
                        new Handler(Looper.getMainLooper()).post(new I9.c(vVar2, 1));
                    }
                } else {
                    webViewManager.h(activity2, oVar);
                    oVar.loadData(str, "text/html; charset=utf-8", "base64");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return Unit.f31176a;
    }

    /* JADX WARN: Code duplicated, block: B:59:0x00ef A[Catch: all -> 0x0051, TRY_LEAVE, TryCatch #0 {all -> 0x0051, blocks: (B:22:0x004c, B:69:0x010b, B:27:0x0061, B:57:0x00eb, B:59:0x00ef, B:62:0x00f5), top: B:93:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x00f5 A[Catch: all -> 0x0051, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0051, blocks: (B:22:0x004c, B:69:0x010b, B:27:0x0061, B:57:0x00eb, B:59:0x00ef, B:62:0x00f5), top: B:93:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x0105  */
    /* JADX WARN: Code duplicated, block: B:66:0x0106 A[Catch: all -> 0x0134, TRY_LEAVE, TryCatch #2 {all -> 0x0134, blocks: (B:63:0x00ff, B:66:0x0106), top: B:95:0x00ff }] */
    /* JADX WARN: Code duplicated, block: B:68:0x010a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:72:0x0115 A[Catch: all -> 0x0132, TryCatch #1 {all -> 0x0132, blocks: (B:70:0x0111, B:72:0x0115, B:75:0x011e, B:76:0x0121), top: B:94:0x0111 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x011d  */
    /* JADX WARN: Code duplicated, block: B:75:0x011e A[Catch: all -> 0x0132, TryCatch #1 {all -> 0x0132, blocks: (B:70:0x0111, B:72:0x0115, B:75:0x011e, B:76:0x0121), top: B:94:0x0111 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0121 A[Catch: all -> 0x0132, TRY_LEAVE, TryCatch #1 {all -> 0x0132, blocks: (B:70:0x0111, B:72:0x0115, B:75:0x011e, B:76:0x0121), top: B:94:0x0111 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x0125 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:79:0x0126  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v13, types: [Ce.a] */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [Ce.a, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v0, types: [java.lang.Integer, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v17 */
    /* JADX WARN: Type inference failed for: r14v2, types: [Ce.a] */
    /* JADX WARN: Type inference failed for: r14v20, types: [Ce.a] */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v31 */
    /* JADX WARN: Type inference failed for: r14v32 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5, types: [Ce.a, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v8, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Integer, java.lang.Object] */
    public final Object j(Integer num, p077ed.c cVar) throws Throwable {
        z zVar;
        WebViewManager webViewManager;
        ?? r10;
        com.onesignal.inAppMessages.internal.display.impl.c cVar2;
        com.onesignal.inAppMessages.internal.display.impl.c cVar3;
        ?? r11;
        WebViewManager webViewManager2;
        Object objE;
        Object objG;
        ?? r14;
        ?? r12 = "In app message, showing first one with height: ";
        if (cVar instanceof z) {
            zVar = (z) cVar;
            int i10 = zVar.f16652f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                zVar.f16652f = i10 - Integer.MIN_VALUE;
            } else {
                zVar = new z(this, cVar);
            }
        } else {
            zVar = new z(this, cVar);
        }
        Object obj = zVar.f16650d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = zVar.f16652f;
        try {
            try {
                if (i11 != 0) {
                    if (i11 == 1) {
                        Ce.a aVar = (Ce.a) zVar.f16649c;
                        Integer num2 = (Integer) zVar.f16648b;
                        webViewManager = (WebViewManager) zVar.f16647a;
                        q.b(obj);
                        r10 = num2;
                        num = aVar;
                    } else if (i11 == 2) {
                        cVar3 = (com.onesignal.inAppMessages.internal.display.impl.c) zVar.f16649c;
                        Ce.a aVar2 = (Ce.a) zVar.f16648b;
                        webViewManager2 = (WebViewManager) zVar.f16647a;
                        q.b(obj);
                        r11 = aVar2;
                        webViewManager = webViewManager2;
                        r12 = r11;
                        if (webViewManager.f25832m) {
                            Unit unit = Unit.f31176a;
                            r12.b(null);
                            return unit;
                        }
                        Activity activity = webViewManager.f25821b;
                        zVar.f16647a = r12;
                        zVar.f16648b = cVar3;
                        zVar.f16649c = null;
                        zVar.f16652f = 3;
                        try {
                            objE = cVar3.e(activity, zVar);
                            if (objE == coroutineSingletons) {
                                objE = Unit.f31176a;
                            }
                            if (objE == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            zVar.f16647a = r12;
                            zVar.f16648b = null;
                            zVar.f16652f = 4;
                            if (cVar3.f25877o) {
                                cVar3.f25877o = false;
                                objG = cVar3.g(zVar);
                                if (objG != coroutineSingletons) {
                                    objG = Unit.f31176a;
                                }
                            } else {
                                objG = Unit.f31176a;
                            }
                            if (objG == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            r14 = r12;
                        } catch (Throwable th) {
                            th = th;
                            th = th;
                            num = r12;
                            num.b(null);
                            throw th;
                        }
                    } else if (i11 == 3) {
                        cVar3 = (com.onesignal.inAppMessages.internal.display.impl.c) zVar.f16648b;
                        r12 = (Ce.a) zVar.f16647a;
                        q.b(obj);
                        zVar.f16647a = r12;
                        zVar.f16648b = null;
                        zVar.f16652f = 4;
                        try {
                            if (cVar3.f25877o) {
                                cVar3.f25877o = false;
                                objG = cVar3.g(zVar);
                                if (objG != coroutineSingletons) {
                                    objG = Unit.f31176a;
                                }
                            } else {
                                objG = Unit.f31176a;
                            }
                            if (objG == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            r14 = r12;
                        } catch (Throwable th2) {
                            th = th2;
                            th = th;
                            num = r12;
                            num.b(null);
                            throw th;
                        }
                    } else {
                        if (i11 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        Ce.a aVar3 = (Ce.a) zVar.f16647a;
                        q.b(obj);
                        r14 = aVar3;
                    }
                    Unit unit2 = Unit.f31176a;
                    r14.b(null);
                    return Unit.f31176a;
                }
                q.b(obj);
                Ce.d dVar = this.f25826g;
                zVar.f16647a = this;
                zVar.f16648b = num;
                zVar.f16649c = dVar;
                zVar.f16652f = 1;
                if (dVar.a(zVar, null) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                webViewManager = this;
                r10 = num;
                num = dVar;
                synchronized (webViewManager.f25831l) {
                    cVar2 = webViewManager.f25828i;
                    o webView = webViewManager.f25827h;
                    if (webViewManager.f25832m || cVar2 == null || webView == null) {
                        cVar2 = null;
                    } else {
                        Intrinsics.checkNotNullParameter(webView, "webView");
                        cVar2.f25863a = webView;
                        webView.setBackgroundColor(0);
                    }
                }
                if (cVar2 == null) {
                    S9.a.i("No messageView found to update a with a new height.", null);
                    Unit unit3 = Unit.f31176a;
                    num.b(null);
                    return unit3;
                }
                S9.a.b("In app message, showing first one with height: " + r10);
                if (r10 != 0) {
                    webViewManager.f25830k = r10;
                    int iIntValue = r10.intValue();
                    zVar.f16647a = webViewManager;
                    zVar.f16648b = num;
                    zVar.f16649c = cVar2;
                    zVar.f16652f = 2;
                    cVar2.f25869g = iIntValue;
                    if (F.i(new g(cVar2, iIntValue, null), zVar) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    r11 = num;
                    webViewManager2 = webViewManager;
                    cVar3 = cVar2;
                    webViewManager = webViewManager2;
                    r12 = r11;
                } else {
                    r12 = num;
                    cVar3 = cVar2;
                }
                if (webViewManager.f25832m) {
                    Unit unit4 = Unit.f31176a;
                    r12.b(null);
                    return unit4;
                }
                Activity activity2 = webViewManager.f25821b;
                zVar.f16647a = r12;
                zVar.f16648b = cVar3;
                zVar.f16649c = null;
                zVar.f16652f = 3;
                objE = cVar3.e(activity2, zVar);
                if (objE == coroutineSingletons) {
                    objE = Unit.f31176a;
                }
                if (objE == coroutineSingletons) {
                    return coroutineSingletons;
                }
                zVar.f16647a = r12;
                zVar.f16648b = null;
                zVar.f16652f = 4;
                if (cVar3.f25877o) {
                    cVar3.f25877o = false;
                    objG = cVar3.g(zVar);
                    if (objG != coroutineSingletons) {
                        objG = Unit.f31176a;
                    }
                } else {
                    objG = Unit.f31176a;
                }
                if (objG == coroutineSingletons) {
                    return coroutineSingletons;
                }
                r14 = r12;
                Unit unit5 = Unit.f31176a;
                r14.b(null);
                return Unit.f31176a;
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
            num.b(null);
            throw th;
        }
    }

    @Override // p215n9.c
    public final void onActivityStopped(@NotNull Activity activity) {
        com.onesignal.inAppMessages.internal.display.impl.c cVar;
        Intrinsics.checkNotNullParameter(activity, "activity");
        S9.a.b(p174kotlin.text.h.b("\n            In app message activity stopped, cleaning views, currentActivityName: " + this.f25829j + "\n            activity: " + this.f25821b + "\n            messageView: " + this.f25828i + "\n            "));
        if (!Intrinsics.a(activity.getLocalClassName(), this.f25829j) || (cVar = this.f25828i) == null) {
            return;
        }
        cVar.i();
    }
}
