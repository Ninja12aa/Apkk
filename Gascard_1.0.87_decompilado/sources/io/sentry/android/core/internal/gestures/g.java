package io.sentry.android.core.internal.gestures;

import B.AbstractC0025m0;
import O2.T6;
import android.app.Activity;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import io.sentry.Breadcrumb;
import io.sentry.Hint;
import io.sentry.ILogger;
import io.sentry.IScopes;
import io.sentry.ITransaction;
import io.sentry.SentryLevel;
import io.sentry.TransactionContext;
import io.sentry.TransactionOptions;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.android.core.Z;
import io.sentry.android.core.p0;
import io.sentry.protocol.x;
import io.sentry.y1;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class g implements GestureDetector.OnGestureListener {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f9172a;

    /* renamed from: b, reason: collision with root package name */
    public final IScopes f9173b;

    /* renamed from: c, reason: collision with root package name */
    public final SentryAndroidOptions f9174c;

    /* renamed from: d, reason: collision with root package name */
    public io.sentry.internal.gestures.b f9175d = null;

    /* renamed from: e, reason: collision with root package name */
    public ITransaction f9176e = null;

    /* renamed from: f, reason: collision with root package name */
    public e f9177f;

    /* renamed from: g, reason: collision with root package name */
    public final f f9178g;

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, io.sentry.android.core.internal.gestures.f] */
    public g(Activity activity, IScopes iScopes, SentryAndroidOptions sentryAndroidOptions) {
        e eVar = e.Unknown;
        this.f9177f = eVar;
        ?? obj = new Object();
        obj.f9168a = eVar;
        obj.f9170c = 0.0f;
        obj.f9171d = 0.0f;
        this.f9178g = obj;
        this.f9172a = new WeakReference(activity);
        this.f9173b = iScopes;
        this.f9174c = sentryAndroidOptions;
    }

    public final void a(io.sentry.internal.gestures.b bVar, e eVar, Map map, MotionEvent motionEvent) {
        String str;
        if (!this.f9174c.isEnableUserInteractionBreadcrumbs()) {
            return;
        }
        int i6 = d.f9167a[eVar.ordinal()];
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 3) {
                    str = "unknown";
                } else {
                    str = "swipe";
                }
            } else {
                str = "scroll";
            }
        } else {
            str = "click";
        }
        Hint hint = new Hint();
        hint.set("android:motionEvent", motionEvent);
        hint.set("android:view", bVar.f9937a.get());
        this.f9173b.addBreadcrumb(Breadcrumb.userInteraction(str, bVar.f9939c, bVar.f9938b, null, map), hint);
    }

    public final View b(String str) {
        Activity activity = (Activity) this.f9172a.get();
        SentryAndroidOptions sentryAndroidOptions = this.f9174c;
        if (activity == null) {
            sentryAndroidOptions.getLogger().r(SentryLevel.DEBUG, AbstractC0025m0.D("Activity is null in ", str, ". No breadcrumb captured."), new Object[0]);
            return null;
        }
        Window window = activity.getWindow();
        if (window == null) {
            sentryAndroidOptions.getLogger().r(SentryLevel.DEBUG, AbstractC0025m0.D("Window is null in ", str, ". No breadcrumb captured."), new Object[0]);
            return null;
        }
        View peekDecorView = window.peekDecorView();
        if (peekDecorView == null) {
            sentryAndroidOptions.getLogger().r(SentryLevel.DEBUG, AbstractC0025m0.D("DecorView is null in ", str, ". No breadcrumb captured."), new Object[0]);
            return null;
        }
        return peekDecorView;
    }

    public final void c(io.sentry.internal.gestures.b bVar, e eVar) {
        boolean z3;
        boolean z4;
        String str;
        Long valueOf;
        if (eVar == this.f9177f && bVar.equals(this.f9175d)) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (eVar == e.Click || !z3) {
            z4 = true;
        } else {
            z4 = false;
        }
        SentryAndroidOptions sentryAndroidOptions = this.f9174c;
        boolean isTracingEnabled = sentryAndroidOptions.isTracingEnabled();
        IScopes iScopes = this.f9173b;
        if (isTracingEnabled && sentryAndroidOptions.isEnableUserInteractionTracing()) {
            Activity activity = (Activity) this.f9172a.get();
            if (activity == null) {
                sentryAndroidOptions.getLogger().r(SentryLevel.DEBUG, "Activity is null, no transaction captured.", new Object[0]);
                return;
            }
            String str2 = bVar.f9939c;
            if (str2 == null) {
                io.sentry.util.a.s("UiElement.tag can't be null", null);
                str2 = null;
            }
            ITransaction iTransaction = this.f9176e;
            if (iTransaction != null) {
                if (!z4 && !iTransaction.i()) {
                    sentryAndroidOptions.getLogger().r(SentryLevel.DEBUG, AbstractC0025m0.D("The view with id: ", str2, " already has an ongoing transaction assigned. Rescheduling finish"), new Object[0]);
                    if (sentryAndroidOptions.getIdleTimeout() != null) {
                        this.f9176e.m();
                        return;
                    }
                    return;
                }
                d(y1.OK);
            }
            ITransaction[] iTransactionArr = {null};
            iScopes.configureScope(new Z(7, iTransactionArr));
            if (iTransactionArr[0] != null) {
                sentryAndroidOptions.getLogger().r(SentryLevel.DEBUG, "Transaction won't be created for view with id: %s since there's already a transaction bound to the Scope.", str2);
                return;
            }
            String str3 = activity.getClass().getSimpleName() + "." + str2;
            int i6 = d.f9167a[eVar.ordinal()];
            if (i6 != 1) {
                if (i6 != 2) {
                    if (i6 != 3) {
                        str = "unknown";
                    } else {
                        str = "swipe";
                    }
                } else {
                    str = "scroll";
                }
            } else {
                str = "click";
            }
            String concat = "ui.action.".concat(str);
            TransactionOptions transactionOptions = new TransactionOptions();
            transactionOptions.f8756f = true;
            long deadlineTimeout = sentryAndroidOptions.getDeadlineTimeout();
            if (deadlineTimeout <= 0) {
                valueOf = null;
            } else {
                valueOf = Long.valueOf(deadlineTimeout);
            }
            transactionOptions.f8758h = valueOf;
            transactionOptions.f8757g = sentryAndroidOptions.getIdleTimeout();
            transactionOptions.f7541a = true;
            transactionOptions.f7544d = "auto.ui.gesture_listener." + bVar.f9940d;
            ITransaction startTransaction = iScopes.startTransaction(new TransactionContext(str3, x.COMPONENT, concat, null), transactionOptions);
            iScopes.configureScope(new A.h(this, 23, startTransaction));
            this.f9176e = startTransaction;
            this.f9175d = bVar;
            this.f9177f = eVar;
            return;
        }
        if (z4) {
            if (sentryAndroidOptions.isEnableAutoTraceIdGeneration()) {
                iScopes.configureScope(new p0(9));
            }
            this.f9175d = bVar;
            this.f9177f = eVar;
        }
    }

    public final void d(y1 y1Var) {
        ITransaction iTransaction = this.f9176e;
        if (iTransaction != null) {
            if (iTransaction.a() == null) {
                this.f9176e.p(y1Var);
            } else {
                this.f9176e.u();
            }
        }
        this.f9173b.configureScope(new Z(6, this));
        this.f9176e = null;
        if (this.f9175d != null) {
            this.f9175d = null;
        }
        this.f9177f = e.Unknown;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        if (motionEvent == null) {
            return false;
        }
        f fVar = this.f9178g;
        fVar.f9169b = null;
        fVar.f9168a = e.Unknown;
        fVar.f9170c = 0.0f;
        fVar.f9171d = 0.0f;
        fVar.f9170c = motionEvent.getX();
        fVar.f9171d = motionEvent.getY();
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f2, float f6) {
        this.f9178g.f9168a = e.Swipe;
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f2, float f6) {
        View b6 = b("onScroll");
        if (b6 != null && motionEvent != null) {
            f fVar = this.f9178g;
            if (fVar.f9168a == e.Unknown) {
                float x6 = motionEvent.getX();
                float y2 = motionEvent.getY();
                io.sentry.internal.gestures.a aVar = io.sentry.internal.gestures.a.SCROLLABLE;
                SentryAndroidOptions sentryAndroidOptions = this.f9174c;
                io.sentry.internal.gestures.b a6 = T6.a(sentryAndroidOptions, b6, x6, y2, aVar);
                if (a6 == null) {
                    sentryAndroidOptions.getLogger().r(SentryLevel.DEBUG, "Unable to find scroll target. No breadcrumb captured.", new Object[0]);
                    fVar.f9168a = e.Scroll;
                    return false;
                }
                ILogger logger = sentryAndroidOptions.getLogger();
                SentryLevel sentryLevel = SentryLevel.DEBUG;
                StringBuilder sb = new StringBuilder("Scroll target found: ");
                String str = a6.f9939c;
                if (str == null) {
                    io.sentry.util.a.s("UiElement.tag can't be null", null);
                    str = null;
                }
                sb.append(str);
                logger.r(sentryLevel, sb.toString(), new Object[0]);
                fVar.f9169b = a6;
                fVar.f9168a = e.Scroll;
            }
        }
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        View b6 = b("onSingleTapUp");
        if (b6 != null && motionEvent != null) {
            float x6 = motionEvent.getX();
            float y2 = motionEvent.getY();
            io.sentry.internal.gestures.a aVar = io.sentry.internal.gestures.a.CLICKABLE;
            SentryAndroidOptions sentryAndroidOptions = this.f9174c;
            io.sentry.internal.gestures.b a6 = T6.a(sentryAndroidOptions, b6, x6, y2, aVar);
            if (a6 == null) {
                sentryAndroidOptions.getLogger().r(SentryLevel.DEBUG, "Unable to find click target. No breadcrumb captured.", new Object[0]);
                return false;
            }
            e eVar = e.Click;
            a(a6, eVar, Collections.EMPTY_MAP, motionEvent);
            c(a6, eVar);
        }
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
