package io.sentry.android.core;

import O2.T6;
import O2.U6;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import io.sentry.Attachment;
import io.sentry.EventProcessor;
import io.sentry.Hint;
import io.sentry.ILogger;
import io.sentry.SentryEvent;
import io.sentry.SentryLevel;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.protocol.SentryTransaction;
import io.sentry.util.thread.IThreadChecker;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class ViewHierarchyEventProcessor implements EventProcessor {

    /* renamed from: H, reason: collision with root package name */
    public final SentryAndroidOptions f9023H;

    /* renamed from: L, reason: collision with root package name */
    public final io.sentry.android.core.internal.util.g f9024L = new io.sentry.android.core.internal.util.g(2000, 3);

    public ViewHierarchyEventProcessor(SentryAndroidOptions sentryAndroidOptions) {
        this.f9023H = sentryAndroidOptions;
        if (sentryAndroidOptions.isAttachViewHierarchy()) {
            io.sentry.util.a.a("ViewHierarchy");
        }
    }

    public static void d(View view, io.sentry.protocol.z zVar, List list) {
        if (view instanceof ViewGroup) {
            Iterator it = list.iterator();
            if (!it.hasNext()) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                if (childCount == 0) {
                    return;
                }
                ArrayList arrayList = new ArrayList(childCount);
                for (int i6 = 0; i6 < childCount; i6++) {
                    View childAt = viewGroup.getChildAt(i6);
                    if (childAt != null) {
                        io.sentry.protocol.z e5 = e(childAt);
                        arrayList.add(e5);
                        d(childAt, e5, list);
                    }
                }
                zVar.f10239d0 = arrayList;
                return;
            }
            it.next().getClass();
            throw new ClassCastException();
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [io.sentry.protocol.z, java.lang.Object] */
    public static io.sentry.protocol.z e(View view) {
        ?? obj = new Object();
        obj.f10230L = U6.a(view);
        try {
            String b6 = T6.b(view);
            if (b6 != null) {
                obj.f10231M = b6;
            }
        } catch (Throwable unused) {
        }
        obj.f10235Z = Double.valueOf(view.getX());
        obj.f10236a0 = Double.valueOf(view.getY());
        obj.f10233X = Double.valueOf(view.getWidth());
        obj.f10234Y = Double.valueOf(view.getHeight());
        obj.f10238c0 = Double.valueOf(view.getAlpha());
        int visibility = view.getVisibility();
        if (visibility != 0) {
            if (visibility != 4) {
                if (visibility == 8) {
                    obj.f10237b0 = "gone";
                }
            } else {
                obj.f10237b0 = "invisible";
            }
        } else {
            obj.f10237b0 = "visible";
        }
        return obj;
    }

    @Override // io.sentry.EventProcessor
    public final SentryEvent c(SentryEvent sentryEvent, Hint hint) {
        if (sentryEvent.isErrored()) {
            SentryAndroidOptions sentryAndroidOptions = this.f9023H;
            if (!sentryAndroidOptions.isAttachViewHierarchy()) {
                sentryAndroidOptions.getLogger().r(SentryLevel.DEBUG, "attachViewHierarchy is disabled.", new Object[0]);
                return sentryEvent;
            }
            if (!io.sentry.util.a.m(hint)) {
                boolean a6 = this.f9024L.a();
                SentryAndroidOptions.BeforeCaptureCallback beforeViewHierarchyCaptureCallback = sentryAndroidOptions.getBeforeViewHierarchyCaptureCallback();
                if (beforeViewHierarchyCaptureCallback == null ? !a6 : beforeViewHierarchyCaptureCallback.execute(sentryEvent, hint, a6)) {
                    Activity a7 = Q.f8966b.a();
                    List<Object> viewHierarchyExporters = sentryAndroidOptions.getViewHierarchyExporters();
                    IThreadChecker threadChecker = sentryAndroidOptions.getThreadChecker();
                    ILogger logger = sentryAndroidOptions.getLogger();
                    io.sentry.protocol.y yVar = null;
                    if (a7 == null) {
                        logger.r(SentryLevel.INFO, "Missing activity for view hierarchy snapshot.", new Object[0]);
                    } else {
                        Window window = a7.getWindow();
                        if (window == null) {
                            logger.r(SentryLevel.INFO, "Missing window for view hierarchy snapshot.", new Object[0]);
                        } else {
                            View peekDecorView = window.peekDecorView();
                            if (peekDecorView == null) {
                                logger.r(SentryLevel.INFO, "Missing decor view for view hierarchy snapshot.", new Object[0]);
                            } else {
                                try {
                                    if (threadChecker.c()) {
                                        ArrayList arrayList = new ArrayList(1);
                                        io.sentry.protocol.y yVar2 = new io.sentry.protocol.y("android_view_system", arrayList);
                                        io.sentry.protocol.z e5 = e(peekDecorView);
                                        arrayList.add(e5);
                                        d(peekDecorView, e5, viewHierarchyExporters);
                                        yVar = yVar2;
                                    } else {
                                        CountDownLatch countDownLatch = new CountDownLatch(1);
                                        AtomicReference atomicReference = new AtomicReference(null);
                                        a7.runOnUiThread(new T1.a(atomicReference, peekDecorView, viewHierarchyExporters, countDownLatch, logger, 2));
                                        if (countDownLatch.await(1000L, TimeUnit.MILLISECONDS)) {
                                            yVar = (io.sentry.protocol.y) atomicReference.get();
                                        }
                                    }
                                } catch (Throwable th) {
                                    logger.E(SentryLevel.ERROR, "Failed to process view hierarchy.", th);
                                }
                            }
                        }
                    }
                    if (yVar != null) {
                        hint.setViewHierarchy(new Attachment(yVar));
                    }
                }
            }
        }
        return sentryEvent;
    }

    @Override // io.sentry.EventProcessor
    public final Long getOrder() {
        return 11000L;
    }

    @Override // io.sentry.EventProcessor
    public final SentryTransaction b(SentryTransaction sentryTransaction, Hint hint) {
        return sentryTransaction;
    }
}
