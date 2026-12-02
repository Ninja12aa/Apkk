package io.sentry.android.core;

import android.app.Activity;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.SparseIntArray;
import androidx.core.app.FrameMetricsAggregator;
import c0.WindowOnFrameMetricsAvailableListenerC0755d;
import io.sentry.util.LazyEvaluator;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.sentry.android.core.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC1104b implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f9082H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ n.H0 f9083L;

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ Activity f9084M;

    public /* synthetic */ RunnableC1104b(n.H0 h0, Activity activity, int i6) {
        this.f9082H = i6;
        this.f9083L = h0;
        this.f9084M = activity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Activity activity;
        switch (this.f9082H) {
            case 0:
                r2.o oVar = ((FrameMetricsAggregator) ((LazyEvaluator) this.f9083L.f11847H).a()).f5790a;
                oVar.getClass();
                if (r2.o.f12529f == null) {
                    HandlerThread handlerThread = new HandlerThread("FrameMetricsAggregator");
                    r2.o.f12529f = handlerThread;
                    handlerThread.start();
                    r2.o.f12530g = new Handler(r2.o.f12529f.getLooper());
                }
                for (int i6 = 0; i6 <= 8; i6++) {
                    SparseIntArray[] sparseIntArrayArr = (SparseIntArray[]) oVar.f12532b;
                    if (sparseIntArrayArr[i6] == null && (oVar.f12531a & (1 << i6)) != 0) {
                        sparseIntArrayArr[i6] = new SparseIntArray();
                    }
                }
                Activity activity2 = this.f9084M;
                activity2.getWindow().addOnFrameMetricsAvailableListener((WindowOnFrameMetricsAvailableListenerC0755d) oVar.f12534d, r2.o.f12530g);
                ((ArrayList) oVar.f12533c).add(new WeakReference(activity2));
                return;
            default:
                r2.o oVar2 = ((FrameMetricsAggregator) ((LazyEvaluator) this.f9083L.f11847H).a()).f5790a;
                ArrayList arrayList = (ArrayList) oVar2.f12533c;
                Iterator it = arrayList.iterator();
                while (true) {
                    boolean hasNext = it.hasNext();
                    activity = this.f9084M;
                    if (hasNext) {
                        WeakReference weakReference = (WeakReference) it.next();
                        if (weakReference.get() == activity) {
                            arrayList.remove(weakReference);
                        }
                    }
                }
                activity.getWindow().removeOnFrameMetricsAvailableListener((WindowOnFrameMetricsAvailableListenerC0755d) oVar2.f12534d);
                return;
        }
    }
}
