package io.sentry.android.core.internal.gestures;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import io.sentry.util.AutoClosableReentrantLock;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final g f9155a;

    /* renamed from: b, reason: collision with root package name */
    public final int f9156b;

    /* renamed from: c, reason: collision with root package name */
    public final int f9157c;

    /* renamed from: d, reason: collision with root package name */
    public final int f9158d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f9159e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f9160f;

    /* renamed from: g, reason: collision with root package name */
    public float f9161g;

    /* renamed from: h, reason: collision with root package name */
    public float f9162h;

    /* renamed from: i, reason: collision with root package name */
    public float f9163i;
    public float j;

    /* renamed from: k, reason: collision with root package name */
    public MotionEvent f9164k;

    /* renamed from: l, reason: collision with root package name */
    public VelocityTracker f9165l;

    /* renamed from: m, reason: collision with root package name */
    public final AutoClosableReentrantLock f9166m = new Object();

    /* JADX WARN: Type inference failed for: r0v0, types: [io.sentry.util.AutoClosableReentrantLock, java.lang.Object] */
    public c(Context context, g gVar) {
        this.f9155a = gVar;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        int scaledTouchSlop = viewConfiguration.getScaledTouchSlop();
        this.f9156b = scaledTouchSlop * scaledTouchSlop;
        this.f9157c = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f9158d = viewConfiguration.getScaledMaximumFlingVelocity();
    }

    public final void a() {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f9166m;
        autoClosableReentrantLock.a();
        try {
            MotionEvent motionEvent = this.f9164k;
            this.f9164k = null;
            VelocityTracker velocityTracker = this.f9165l;
            this.f9165l = null;
            autoClosableReentrantLock.close();
            if (motionEvent != null) {
                motionEvent.recycle();
            }
            if (velocityTracker != null) {
                velocityTracker.recycle();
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
