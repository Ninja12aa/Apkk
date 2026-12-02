package io.sentry.android.core.internal.gestures;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.Window;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.util.AutoClosableReentrantLock;
import java.util.Collections;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class h extends j {

    /* renamed from: L, reason: collision with root package name */
    public final Window.Callback f9179L;

    /* renamed from: M, reason: collision with root package name */
    public final g f9180M;

    /* renamed from: Q, reason: collision with root package name */
    public final c f9181Q;

    /* renamed from: X, reason: collision with root package name */
    public final SentryOptions f9182X;

    /* renamed from: Y, reason: collision with root package name */
    public final io.sentry.util.g f9183Y;

    /* renamed from: Z, reason: collision with root package name */
    public volatile boolean f9184Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r3v1, types: [io.sentry.util.g, java.lang.Object] */
    public h(Window.Callback callback, Activity activity, g gVar, SentryOptions sentryOptions) {
        super(callback);
        c cVar = new c(activity, gVar);
        ?? obj = new Object();
        this.f9179L = callback;
        this.f9180M = gVar;
        this.f9182X = sentryOptions;
        this.f9181Q = cVar;
        this.f9183Y = obj;
    }

    public final void a(MotionEvent motionEvent) {
        String str;
        if (!this.f9184Z) {
            c cVar = this.f9181Q;
            int i6 = cVar.f9157c;
            g gVar = cVar.f9155a;
            AutoClosableReentrantLock autoClosableReentrantLock = cVar.f9166m;
            autoClosableReentrantLock.a();
            try {
                int actionMasked = motionEvent.getActionMasked();
                if (cVar.f9165l == null) {
                    cVar.f9165l = VelocityTracker.obtain();
                }
                cVar.f9165l.addMovement(motionEvent);
                if (actionMasked != 0) {
                    if (actionMasked != 1) {
                        if (actionMasked != 2) {
                            if (actionMasked != 3) {
                                if (actionMasked == 5) {
                                    cVar.f9159e = false;
                                    cVar.f9160f = true;
                                }
                            } else {
                                cVar.a();
                            }
                        } else {
                            float x6 = motionEvent.getX();
                            float y2 = motionEvent.getY();
                            float f2 = x6 - cVar.f9161g;
                            float f6 = y2 - cVar.f9162h;
                            if ((f6 * f6) + (f2 * f2) > cVar.f9156b) {
                                gVar.onScroll(cVar.f9164k, motionEvent, cVar.f9163i - x6, cVar.j - y2);
                                cVar.f9159e = false;
                                cVar.f9163i = x6;
                                cVar.j = y2;
                            }
                        }
                    } else if (cVar.f9160f) {
                        cVar.a();
                    } else {
                        if (cVar.f9159e) {
                            gVar.onSingleTapUp(motionEvent);
                        } else {
                            int pointerId = motionEvent.getPointerId(0);
                            cVar.f9165l.computeCurrentVelocity(1000, cVar.f9158d);
                            float xVelocity = cVar.f9165l.getXVelocity(pointerId);
                            float yVelocity = cVar.f9165l.getYVelocity(pointerId);
                            float f7 = i6;
                            if (Math.abs(xVelocity) > f7 || Math.abs(yVelocity) > f7) {
                                gVar.onFling(cVar.f9164k, motionEvent, xVelocity, yVelocity);
                            }
                        }
                        cVar.a();
                    }
                } else {
                    cVar.f9161g = motionEvent.getX();
                    float y6 = motionEvent.getY();
                    cVar.f9162h = y6;
                    cVar.f9163i = cVar.f9161g;
                    cVar.j = y6;
                    cVar.f9159e = true;
                    cVar.f9160f = false;
                    MotionEvent motionEvent2 = cVar.f9164k;
                    if (motionEvent2 != null) {
                        motionEvent2.recycle();
                    }
                    cVar.f9164k = MotionEvent.obtain(motionEvent);
                    gVar.onDown(motionEvent);
                }
                autoClosableReentrantLock.close();
                if (motionEvent.getActionMasked() == 1) {
                    g gVar2 = this.f9180M;
                    View b6 = gVar2.b("onUp");
                    f fVar = gVar2.f9178g;
                    io.sentry.internal.gestures.b bVar = fVar.f9169b;
                    if (b6 != null && bVar != null) {
                        e eVar = fVar.f9168a;
                        e eVar2 = e.Unknown;
                        if (eVar == eVar2) {
                            gVar2.f9174c.getLogger().r(SentryLevel.DEBUG, "Unable to define scroll type. No breadcrumb captured.", new Object[0]);
                            return;
                        }
                        float x7 = motionEvent.getX() - fVar.f9170c;
                        float y7 = motionEvent.getY() - fVar.f9171d;
                        if (Math.abs(x7) > Math.abs(y7)) {
                            if (x7 > 0.0f) {
                                str = "right";
                            } else {
                                str = "left";
                            }
                        } else if (y7 > 0.0f) {
                            str = "down";
                        } else {
                            str = "up";
                        }
                        gVar2.a(bVar, fVar.f9168a, Collections.singletonMap("direction", str), motionEvent);
                        gVar2.c(bVar, fVar.f9168a);
                        fVar.f9169b = null;
                        fVar.f9168a = eVar2;
                        fVar.f9170c = 0.0f;
                        fVar.f9171d = 0.0f;
                    }
                }
            } catch (Throwable th) {
                try {
                    autoClosableReentrantLock.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
    }

    @Override // io.sentry.android.core.internal.gestures.j, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        SentryOptions sentryOptions;
        if (motionEvent != null) {
            this.f9183Y.getClass();
            try {
                a(MotionEvent.obtain(motionEvent));
            } finally {
                if (sentryOptions != null) {
                    try {
                    } finally {
                    }
                }
            }
        }
        return this.f9188H.dispatchTouchEvent(motionEvent);
    }
}
