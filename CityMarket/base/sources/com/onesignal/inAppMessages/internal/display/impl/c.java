package com.onesignal.inAppMessages.internal.display.impl;

import E0.L;
import E0.V;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Color;
import android.view.View;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import com.onesignal.common.AndroidUtils;
import com.onesignal.common.threading.F;
import java.util.WeakHashMap;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p041c9.p;
import p042ca.j;
import p042ca.k;
import p042ca.l;
import p042ca.m;
import p042ca.n;
import p042ca.u;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.P;

/* JADX INFO: compiled from: InAppMessageView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0001\u000bB)\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lcom/onesignal/inAppMessages/internal/display/impl/c;", "", "Landroid/webkit/WebView;", "webView", "LX9/d;", "messageContent", "", "disableDragDismiss", "hideGrayOverlay", "<init>", "(Landroid/webkit/WebView;LX9/d;ZZ)V", "a", "com.onesignal.inAppMessages"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class c {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f25861w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int f25862x;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public WebView f25863a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final X9.d f25864b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f25865c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f25866d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public h f25867e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public Activity f25868f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f25869g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f25870h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f25871i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f25872j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f25873k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public final WebViewManager.Position f25874l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final double f25875m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f25876n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f25877o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f25878p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    public RelativeLayout f25879q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    public com.onesignal.inAppMessages.internal.display.impl.a f25880r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    public u f25881s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f25882t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f25883u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NotNull
    public final C0301c f25884v;

    /* JADX INFO: compiled from: InAppMessageView.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0006R\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u0006R\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u0006R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/onesignal/inAppMessages/internal/display/impl/c$a;", "", "<init>", "()V", "", "ACTIVITY_BACKGROUND_COLOR_EMPTY", "I", "ACTIVITY_BACKGROUND_COLOR_FULL", "ACTIVITY_FINISH_AFTER_DISMISS_DELAY_MS", "ACTIVITY_INIT_DELAY", "DRAG_THRESHOLD_PX_SIZE", "IN_APP_BACKGROUND_ANIMATION_DURATION_MS", "IN_APP_BANNER_ANIMATION_DURATION_MS", "IN_APP_CENTER_ANIMATION_DURATION_MS", "", "IN_APP_MESSAGE_CARD_VIEW_TAG", "Ljava/lang/String;", "com.onesignal.inAppMessages"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: InAppMessageView.kt */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f25885a;

        static {
            int[] iArr = new int[WebViewManager.Position.values().length];
            try {
                iArr[WebViewManager.Position.TOP_BANNER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WebViewManager.Position.BOTTOM_BANNER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[WebViewManager.Position.CENTER_MODAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[WebViewManager.Position.FULL_SCREEN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f25885a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.onesignal.inAppMessages.internal.display.impl.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: InAppMessageView.kt */
    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/onesignal/inAppMessages/internal/display/impl/c$c", "Lcom/onesignal/inAppMessages/internal/display/impl/h$a;", "com.onesignal.inAppMessages"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class C0301c implements h.a {
        public C0301c() {
        }

        @Override // com.onesignal.inAppMessages.internal.display.impl.h.a
        public final void a(@Nullable Boolean bool) {
            if (Intrinsics.a(bool, Boolean.TRUE)) {
                return;
            }
            S9.a.b("PopupWindowListener.onDismiss called by the system.");
            u uVar = c.this.f25881s;
            if (uVar != null) {
                uVar.a();
            }
        }
    }

    static {
        new a(null);
        f25861w = Color.parseColor("#BB000000");
        p.f16556a.getClass();
        f25862x = p.a(4);
    }

    public c(@Nullable WebView webView, @NotNull X9.d messageContent, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(messageContent, "messageContent");
        this.f25863a = webView;
        this.f25864b = messageContent;
        this.f25865c = z10;
        this.f25866d = z11;
        this.f25869g = messageContent.f9654g;
        p.f16556a.getClass();
        this.f25870h = p.a(24);
        this.f25871i = p.a(24);
        this.f25872j = p.a(24);
        this.f25873k = p.a(24);
        WebViewManager.Position position = messageContent.f9652e;
        Intrinsics.c(position);
        this.f25874l = position;
        Double d10 = messageContent.f9653f;
        this.f25875m = d10 == null ? 0.0d : d10.doubleValue();
        this.f25876n = !position.isBanner();
        this.f25884v = new C0301c();
        this.f25872j = messageContent.f9649b ? p.a(24) : 0;
        this.f25873k = messageContent.f9649b ? p.a(24) : 0;
        boolean z12 = messageContent.f9650c;
        this.f25870h = z12 ? p.a(24) : 0;
        this.f25871i = z12 ? p.a(24) : 0;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object a(c cVar, p077ed.c cVar2) {
        n nVar;
        cVar.getClass();
        if (cVar2 instanceof n) {
            nVar = (n) cVar2;
            int i10 = nVar.f16618d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                nVar.f16618d = i10 - Integer.MIN_VALUE;
            } else {
                nVar = new n(cVar, cVar2);
            }
        } else {
            nVar = new n(cVar, cVar2);
        }
        Object obj = nVar.f16616b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = nVar.f16618d;
        if (i11 != 0) {
            if (i11 == 1) {
                cVar = nVar.f16615a;
                q.b(obj);
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                cVar = nVar.f16615a;
                q.b(obj);
            }
            cVar.f25882t = false;
            return Unit.f31176a;
        }
        q.b(obj);
        double d10 = cVar.f25875m;
        if (d10 <= 0.0d || cVar.f25882t) {
            return Unit.f31176a;
        }
        cVar.f25882t = true;
        nVar.f16615a = cVar;
        nVar.f16618d = 1;
        if (P.a(((long) d10) * ((long) 1000), nVar) == coroutineSingletons) {
            return coroutineSingletons;
        }
        if (cVar.f25883u) {
            cVar.f25883u = false;
            return Unit.f31176a;
        }
        u uVar = cVar.f25881s;
        if (uVar != null) {
            uVar.b();
        }
        if (cVar.f25868f != null) {
            nVar.f16615a = cVar;
            nVar.f16618d = 2;
            if (cVar.f(nVar) == coroutineSingletons) {
                return coroutineSingletons;
            }
            cVar.f25882t = false;
        } else {
            cVar.f25877o = true;
        }
        return Unit.f31176a;
    }

    public static ValueAnimator b(RelativeLayout view, int i10, int i11, p042ca.h hVar) {
        p042ca.p.f16619a.getClass();
        Intrinsics.checkNotNullParameter(view, "view");
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setDuration(400);
        valueAnimator.setIntValues(i10, i11);
        valueAnimator.setEvaluator(new ArgbEvaluator());
        valueAnimator.addUpdateListener(new F6.c(view, 1));
        if (hVar != null) {
            valueAnimator.addListener(hVar);
        }
        return valueAnimator;
    }

    public final void c() {
        i();
        u uVar = this.f25881s;
        if (uVar != null) {
            uVar.a();
        }
    }

    public final com.onesignal.inAppMessages.internal.display.impl.a.c d(int i10, WebViewManager.Position position, boolean z10) {
        com.onesignal.inAppMessages.internal.display.impl.a.c cVar = new com.onesignal.inAppMessages.internal.display.impl.a.c();
        cVar.f25852d = this.f25871i;
        cVar.f25850b = this.f25872j;
        cVar.f25855g = z10;
        cVar.f25853e = i10;
        h();
        int i11 = b.f25885a[position.ordinal()];
        int i12 = f25862x;
        if (i11 == 1) {
            cVar.f25851c = this.f25872j - i12;
        } else if (i11 == 2) {
            cVar.f25849a = h() - i10;
            cVar.f25851c = this.f25873k + i12;
        } else if (i11 == 3) {
            int iH = (h() / 2) - (i10 / 2);
            cVar.f25851c = i12 + iH;
            cVar.f25850b = iH;
            cVar.f25849a = iH;
        } else if (i11 == 4) {
            int iH2 = h() - (this.f25873k + this.f25872j);
            cVar.f25853e = iH2;
            int iH3 = (h() / 2) - (iH2 / 2);
            cVar.f25851c = i12 + iH3;
            cVar.f25850b = iH3;
            cVar.f25849a = iH3;
        }
        cVar.f25854f = position == WebViewManager.Position.TOP_BANNER ? 0 : 1;
        return cVar;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x007c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(Activity activity, p077ed.c cVar) {
        j jVar;
        c cVar2;
        if (cVar instanceof j) {
            jVar = (j) cVar;
            int i10 = jVar.f16604e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                jVar.f16604e = i10 - Integer.MIN_VALUE;
            } else {
                jVar = new j(this, cVar);
            }
        } else {
            jVar = new j(this, cVar);
        }
        Object obj = jVar.f16602c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = jVar.f16604e;
        if (i11 == 0) {
            q.b(obj);
            AndroidUtils.f25600a.getClass();
            if (AndroidUtils.g(activity) && this.f25879q == null) {
                jVar.f16604e = 1;
                if (k(activity, jVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                return Unit.f31176a;
            }
            jVar.f16600a = this;
            jVar.f16601b = activity;
            jVar.f16604e = 2;
            if (P.a(200L, jVar) == coroutineSingletons) {
                return coroutineSingletons;
            }
            cVar2 = this;
            jVar.f16600a = null;
            jVar.f16601b = null;
            jVar.f16604e = 3;
            if (cVar2.e(activity, jVar) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i11 == 1) {
                q.b(obj);
                return Unit.f31176a;
            }
            if (i11 == 2) {
                activity = jVar.f16601b;
                cVar2 = jVar.f16600a;
                q.b(obj);
                jVar.f16600a = null;
                jVar.f16601b = null;
                jVar.f16604e = 3;
                if (cVar2.e(activity, jVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i11 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q.b(obj);
            }
        }
        return Unit.f31176a;
    }

    @Nullable
    public final Object f(@NotNull p077ed.c cVar) {
        com.onesignal.inAppMessages.internal.display.impl.a aVar = this.f25880r;
        if (aVar == null) {
            S9.a.d("No host presenter to trigger dismiss animation, counting as dismissed already", null);
            this.f25879q = null;
            this.f25880r = null;
            this.f25863a = null;
            return Unit.f31176a;
        }
        aVar.f25847c = true;
        N0.c cVar2 = aVar.f25846b;
        Intrinsics.c(cVar2);
        int left = aVar.getLeft();
        com.onesignal.inAppMessages.internal.display.impl.a.c cVar3 = aVar.f25848d;
        Intrinsics.c(cVar3);
        cVar2.s(aVar, left, cVar3.f25857i);
        WeakHashMap<View, V> weakHashMap = L.f1469a;
        aVar.postInvalidateOnAnimation();
        Object objG = g(cVar);
        return objG == CoroutineSingletons.COROUTINE_SUSPENDED ? objG : Unit.f31176a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(p077ed.c cVar) {
        k kVar;
        c cVar2;
        if (cVar instanceof k) {
            kVar = (k) cVar;
            int i10 = kVar.f16608d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                kVar.f16608d = i10 - Integer.MIN_VALUE;
            } else {
                kVar = new k(this, cVar);
            }
        } else {
            kVar = new k(this, cVar);
        }
        Object objI = kVar.f16606b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = kVar.f16608d;
        if (i11 == 0) {
            q.b(objI);
            l lVar = new l(this, null);
            kVar.f16605a = this;
            kVar.f16608d = 1;
            objI = F.i(lVar, kVar);
            if (objI == coroutineSingletons) {
                return coroutineSingletons;
            }
            cVar2 = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cVar2 = kVar.f16605a;
            q.b(objI);
        }
        if (((Unit) objI) == null) {
            S9.a.c("Could not animate the in app message dismiss, counting it as dismissed", null);
            u uVar = cVar2.f25881s;
            if (uVar != null) {
                uVar.a();
            }
        }
        return Unit.f31176a;
    }

    public final int h() {
        Activity activity = this.f25868f;
        if (activity == null) {
            return 0;
        }
        p.f16556a.getClass();
        return p.c(activity);
    }

    public final void i() {
        S9.a.b("InAppMessageView.removeAllViews()");
        h hVar = this.f25867e;
        if (hVar != null) {
            hVar.f25903b = Boolean.TRUE;
        }
        if (this.f25882t) {
            this.f25883u = true;
        }
        com.onesignal.inAppMessages.internal.display.impl.a aVar = this.f25880r;
        if (aVar != null) {
            aVar.removeAllViews();
        }
        h hVar2 = this.f25867e;
        if (hVar2 != null) {
            hVar2.dismiss();
        }
        this.f25879q = null;
        this.f25880r = null;
        this.f25863a = null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public final Object j(Activity activity, WebViewManager.Position position, RelativeLayout.LayoutParams layoutParams, RelativeLayout.LayoutParams layoutParams2, com.onesignal.inAppMessages.internal.display.impl.a.c cVar, p077ed.c cVar2) {
        e eVar;
        if (cVar2 instanceof e) {
            eVar = (e) cVar2;
            int i10 = eVar.f25892c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                eVar.f25892c = i10 - Integer.MIN_VALUE;
            } else {
                eVar = new e(this, cVar2);
            }
        } else {
            eVar = new e(this, cVar2);
        }
        Object objI = eVar.f25890a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = eVar.f25892c;
        if (i11 == 0) {
            q.b(objI);
            f fVar = new f(this, layoutParams, activity, layoutParams2, cVar, position, null);
            eVar.f25892c = 1;
            objI = F.i(fVar, eVar);
            if (objI == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            q.b(objI);
        }
        Boolean bool = (Boolean) objI;
        if (bool == null) {
            S9.a.c("Could not show the in app message, the main thread is unavailable", null);
        }
        return Boolean.valueOf(Intrinsics.a(bool, Boolean.TRUE));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object k(Activity activity, p077ed.c cVar) {
        m mVar;
        c cVar2;
        RelativeLayout.LayoutParams layoutParams;
        if (cVar instanceof m) {
            mVar = (m) cVar;
            int i10 = mVar.f16614d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                mVar.f16614d = i10 - Integer.MIN_VALUE;
            } else {
                mVar = new m(this, cVar);
            }
        } else {
            mVar = new m(this, cVar);
        }
        m mVar2 = mVar;
        Object objJ = mVar2.f16612b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = mVar2.f16614d;
        if (i11 == 0) {
            q.b(objJ);
            this.f25868f = activity;
            try {
                RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, this.f25869g);
                layoutParams2.addRule(13);
                boolean z10 = this.f25876n;
                WebViewManager.Position position = this.f25874l;
                if (z10) {
                    try {
                        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -1);
                        int i12 = b.f25885a[position.ordinal()];
                        if (i12 == 1) {
                            layoutParams3.addRule(10);
                            layoutParams3.addRule(14);
                        } else if (i12 == 2) {
                            layoutParams3.addRule(12);
                            layoutParams3.addRule(14);
                        } else if (i12 == 3 || i12 == 4) {
                            layoutParams3.addRule(13);
                        }
                        layoutParams = layoutParams3;
                    } catch (Exception e10) {
                        e = e10;
                        cVar2 = this;
                        S9.a.c("Could not show the in app message", e);
                        cVar2.c();
                    }
                } else {
                    layoutParams = null;
                }
                com.onesignal.inAppMessages.internal.display.impl.a.c cVarD = d(this.f25869g, position, this.f25865c);
                mVar2.f16611a = this;
                mVar2.f16614d = 1;
                objJ = j(activity, position, layoutParams2, layoutParams, cVarD, mVar2);
                if (objJ == coroutineSingletons) {
                    return coroutineSingletons;
                }
                cVar2 = this;
            } catch (Exception e11) {
                e = e11;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cVar2 = mVar2.f16611a;
            try {
                q.b(objJ);
            } catch (Exception e12) {
                e = e12;
                S9.a.c("Could not show the in app message", e);
                cVar2.c();
            }
        }
        if (!((Boolean) objJ).booleanValue()) {
            cVar2.c();
        }
        return Unit.f31176a;
    }

    @NotNull
    public final String toString() {
        return "InAppMessageView{currentActivity=" + this.f25868f + ", pageWidth=-1, pageHeight=" + this.f25869g + ", displayDuration=" + this.f25875m + ", hasBackground=" + this.f25876n + ", shouldDismissWhenActive=" + this.f25877o + ", isDragging=" + this.f25878p + ", disableDragDismiss=" + this.f25865c + ", displayLocation=" + this.f25874l + ", webView=" + this.f25863a + '}';
    }
}
