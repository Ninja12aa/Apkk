package f8;

import B.q;
import F6.m;
import O5.C0977c;
import Q5.C1013a;
import Q5.C1014b;
import Q5.C1015c;
import Q5.C1016d;
import Q5.C1029q;
import Q5.C1037z;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.MessageQueue;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.citymarket.nuevaapp.R;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.maps.android.ui.RotationLayout;
import com.google.mlkit.common.MlKitException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import p056d8.b;

/* JADX INFO: compiled from: DefaultAdvancedMarkersClusterRenderer.java */
/* JADX INFO: loaded from: classes.dex */
public class c<T extends p056d8.b> implements f8.a<T> {
    private d8.c.b<T> mClickListener;
    private final p056d8.c<T> mClusterManager;
    private e<p056d8.a<T>> mClusterMarkerCache;
    private Set<? extends p056d8.a<T>> mClusters;
    private ShapeDrawable mColoredCircleBackground;
    private final float mDensity;
    private final p184l8.b mIconGenerator;
    private p056d8.c.InterfaceC0311c<T> mInfoWindowClickListener;
    private d8.c.d<T> mInfoWindowLongClickListener;
    private d8.c.e<T> mItemClickListener;
    private d8.c.f<T> mItemInfoWindowClickListener;
    private d8.c.g<T> mItemInfoWindowLongClickListener;
    private final C0977c mMap;
    private e<T> mMarkerCache;
    private final c<T>.i mViewModifier;
    private float mZoom;
    private static final int[] BUCKETS = {10, 20, 50, 100, MlKitException.CODE_SCANNER_UNAVAILABLE, 500, 1000};
    private static final TimeInterpolator ANIMATION_INTERP = new DecelerateInterpolator();
    private final Executor mExecutor = Executors.newSingleThreadExecutor();
    private Set<g> mMarkers = Collections.newSetFromMap(new ConcurrentHashMap());
    private SparseArray<C1015c> mIcons = new SparseArray<>();
    private int mMinClusterSize = 4;
    private boolean mAnimate = true;
    private long mAnimationDurationMs = 300;

    /* JADX INFO: compiled from: DefaultAdvancedMarkersClusterRenderer.java */
    public class a implements C0977c.l {
        public a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // O5.C0977c.l
        public final boolean onMarkerClick(@NonNull C1029q c1029q) {
            c cVar = c.this;
            return cVar.mItemClickListener != null && cVar.mItemClickListener.onClusterItemClick((p056d8.b) cVar.mMarkerCache.f27317b.get(c1029q));
        }
    }

    /* JADX INFO: compiled from: DefaultAdvancedMarkersClusterRenderer.java */
    public class b implements C0977c.h {
        public b() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // O5.C0977c.h
        public final void onInfoWindowClick(@NonNull C1029q c1029q) {
            c cVar = c.this;
            if (cVar.mItemInfoWindowClickListener != null) {
                cVar.mItemInfoWindowClickListener.onClusterItemInfoWindowClick((p056d8.b) cVar.mMarkerCache.f27317b.get(c1029q));
            }
        }
    }

    /* JADX INFO: renamed from: f8.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DefaultAdvancedMarkersClusterRenderer.java */
    public class C0324c extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final g f27305a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final C1029q f27306b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final LatLng f27307c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final LatLng f27308d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f27309e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public p103g8.b f27310f;

        private C0324c(g gVar, LatLng latLng, LatLng latLng2) {
            this.f27305a = gVar;
            this.f27306b = gVar.f27327a;
            this.f27307c = latLng;
            this.f27308d = latLng2;
        }

        public /* synthetic */ C0324c(c cVar, g gVar, LatLng latLng, LatLng latLng2, int i10) {
            this(gVar, latLng, latLng2);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            if (this.f27309e) {
                c cVar = c.this;
                e eVar = cVar.mMarkerCache;
                C1029q c1029q = this.f27306b;
                eVar.a(c1029q);
                cVar.mClusterMarkerCache.a(c1029q);
                this.f27310f.b(c1029q);
            }
            this.f27305a.f27328b = this.f27308d;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            float animatedFraction = valueAnimator.getAnimatedFraction();
            LatLng latLng = this.f27308d;
            double d10 = latLng.f19448a;
            LatLng latLng2 = this.f27307c;
            double d11 = latLng2.f19448a;
            double d12 = animatedFraction;
            double d13 = ((d10 - d11) * d12) + d11;
            double dSignum = latLng.f19449b - latLng2.f19449b;
            if (Math.abs(dSignum) > 180.0d) {
                dSignum -= Math.signum(dSignum) * 360.0d;
            }
            this.f27306b.e(new LatLng(d13, (dSignum * d12) + latLng2.f19449b));
        }
    }

    /* JADX INFO: compiled from: DefaultAdvancedMarkersClusterRenderer.java */
    public class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p056d8.a<T> f27312a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Set<g> f27313b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final LatLng f27314c;

        public d(p056d8.a<T> aVar, Set<g> set, LatLng latLng) {
            this.f27312a = aVar;
            this.f27313b = set;
            this.f27314c = latLng;
        }

        public static void a(d dVar, f fVar) {
            g gVar;
            g gVar2;
            c cVar = c.this;
            p056d8.a<T> aVar = dVar.f27312a;
            boolean zShouldRenderAsCluster = cVar.shouldRenderAsCluster(aVar);
            Set<g> set = dVar.f27313b;
            LatLng latLng = dVar.f27314c;
            if (zShouldRenderAsCluster) {
                C1013a c1013a = (C1013a) ((C1029q) cVar.mClusterMarkerCache.f27316a.get(aVar));
                if (c1013a == null) {
                    C1014b c1014b = new C1014b();
                    c1014b.J(latLng == null ? aVar.getPosition() : latLng);
                    cVar.onBeforeClusterRendered(aVar, c1014b);
                    g8.b.a aVar2 = cVar.mClusterManager.f26563c;
                    C1029q c1029qA = p103g8.b.this.f27532a.a(c1014b);
                    aVar2.f27535a.add(c1029qA);
                    p103g8.a.this.f27533b.put(c1029qA, aVar2);
                    c1013a = (C1013a) c1029qA;
                    e eVar = cVar.mClusterMarkerCache;
                    eVar.f27316a.put(aVar, c1013a);
                    eVar.f27317b.put(c1013a, aVar);
                    gVar = new g(c1013a);
                    if (latLng != null) {
                        LatLng position = aVar.getPosition();
                        ReentrantLock reentrantLock = fVar.f27318a;
                        reentrantLock.lock();
                        fVar.f27324g.add(new C0324c(c.this, gVar, latLng, position, 0));
                        reentrantLock.unlock();
                    }
                } else {
                    gVar = new g(c1013a);
                    cVar.onClusterUpdated(aVar, c1013a);
                }
                cVar.onClusterRendered(aVar, c1013a);
                set.add(gVar);
                return;
            }
            Iterator<T> it = aVar.b().iterator();
            while (it.hasNext()) {
                T next = it.next();
                C1013a c1013a2 = (C1013a) ((C1029q) cVar.mMarkerCache.f27316a.get(next));
                if (c1013a2 == null) {
                    C1014b c1014b2 = new C1014b();
                    if (latLng != null) {
                        c1014b2.J(latLng);
                    } else {
                        c1014b2.J(next.getPosition());
                        if (next.getZIndex() != null) {
                            c1014b2.f6275n = next.getZIndex().floatValue();
                        }
                    }
                    cVar.onBeforeClusterItemRendered(next, c1014b2);
                    g8.b.a aVar3 = cVar.mClusterManager.f26562b;
                    C1029q c1029qA2 = p103g8.b.this.f27532a.a(c1014b2);
                    aVar3.f27535a.add(c1029qA2);
                    p103g8.a.this.f27533b.put(c1029qA2, aVar3);
                    C1013a c1013a3 = (C1013a) c1029qA2;
                    gVar2 = new g(c1013a3);
                    e eVar2 = cVar.mMarkerCache;
                    eVar2.f27316a.put(next, c1013a3);
                    eVar2.f27317b.put(c1013a3, next);
                    if (latLng != null) {
                        LatLng position2 = next.getPosition();
                        ReentrantLock reentrantLock2 = fVar.f27318a;
                        reentrantLock2.lock();
                        fVar.f27324g.add(new C0324c(c.this, gVar2, latLng, position2, 0));
                        reentrantLock2.unlock();
                    }
                    c1013a2 = c1013a3;
                } else {
                    it = it;
                    gVar2 = new g(c1013a2);
                    cVar.onClusterItemUpdated(next, c1013a2);
                }
                cVar.onClusterItemRendered(next, c1013a2);
                set.add(gVar2);
                it = it;
            }
        }
    }

    /* JADX INFO: compiled from: DefaultAdvancedMarkersClusterRenderer.java */
    public static class e<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final HashMap f27316a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final HashMap f27317b;

        private e() {
            this.f27316a = new HashMap();
            this.f27317b = new HashMap();
        }

        public /* synthetic */ e(int i10) {
            this();
        }

        public final void a(C1029q c1029q) {
            HashMap map = this.f27317b;
            Object obj = map.get(c1029q);
            map.remove(c1029q);
            this.f27316a.remove(obj);
        }
    }

    /* JADX INFO: compiled from: DefaultAdvancedMarkersClusterRenderer.java */
    @SuppressLint({"HandlerLeak"})
    public class f extends Handler implements MessageQueue.IdleHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ReentrantLock f27318a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Condition f27319b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final LinkedList f27320c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final LinkedList f27321d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final LinkedList f27322e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final LinkedList f27323f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final LinkedList f27324g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f27325h;

        private f() {
            super(Looper.getMainLooper());
            ReentrantLock reentrantLock = new ReentrantLock();
            this.f27318a = reentrantLock;
            this.f27319b = reentrantLock.newCondition();
            this.f27320c = new LinkedList();
            this.f27321d = new LinkedList();
            this.f27322e = new LinkedList();
            this.f27323f = new LinkedList();
            this.f27324g = new LinkedList();
        }

        public /* synthetic */ f(c cVar, int i10) {
            this();
        }

        public final void a(boolean z10, c<T>.d dVar) {
            ReentrantLock reentrantLock = this.f27318a;
            reentrantLock.lock();
            sendEmptyMessage(0);
            if (z10) {
                this.f27321d.add(dVar);
            } else {
                this.f27320c.add(dVar);
            }
            reentrantLock.unlock();
        }

        public final boolean b() {
            ReentrantLock reentrantLock = this.f27318a;
            try {
                reentrantLock.lock();
                return (this.f27320c.isEmpty() && this.f27321d.isEmpty() && this.f27323f.isEmpty() && this.f27322e.isEmpty() && this.f27324g.isEmpty()) ? false : true;
            } finally {
                reentrantLock.unlock();
            }
        }

        public final void c() {
            LinkedList linkedList = this.f27323f;
            boolean zIsEmpty = linkedList.isEmpty();
            c cVar = c.this;
            if (!zIsEmpty) {
                C1029q c1029q = (C1029q) linkedList.poll();
                cVar.mMarkerCache.a(c1029q);
                cVar.mClusterMarkerCache.a(c1029q);
                cVar.mClusterManager.f26561a.b(c1029q);
                return;
            }
            LinkedList linkedList2 = this.f27324g;
            if (!linkedList2.isEmpty()) {
                C0324c c0324c = (C0324c) linkedList2.poll();
                c0324c.getClass();
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat.setInterpolator(c.ANIMATION_INTERP);
                valueAnimatorOfFloat.setDuration(c.this.mAnimationDurationMs);
                valueAnimatorOfFloat.addUpdateListener(c0324c);
                valueAnimatorOfFloat.addListener(c0324c);
                valueAnimatorOfFloat.start();
                return;
            }
            LinkedList linkedList3 = this.f27321d;
            if (!linkedList3.isEmpty()) {
                d.a((d) linkedList3.poll(), this);
                return;
            }
            LinkedList linkedList4 = this.f27320c;
            if (!linkedList4.isEmpty()) {
                d.a((d) linkedList4.poll(), this);
                return;
            }
            LinkedList linkedList5 = this.f27322e;
            if (linkedList5.isEmpty()) {
                return;
            }
            C1029q c1029q2 = (C1029q) linkedList5.poll();
            cVar.mMarkerCache.a(c1029q2);
            cVar.mClusterMarkerCache.a(c1029q2);
            cVar.mClusterManager.f26561a.b(c1029q2);
        }

        public final void d(C1029q c1029q, boolean z10) {
            ReentrantLock reentrantLock = this.f27318a;
            reentrantLock.lock();
            sendEmptyMessage(0);
            if (z10) {
                this.f27323f.add(c1029q);
            } else {
                this.f27322e.add(c1029q);
            }
            reentrantLock.unlock();
        }

        public final void e() {
            while (b()) {
                sendEmptyMessage(0);
                ReentrantLock reentrantLock = this.f27318a;
                reentrantLock.lock();
                try {
                    try {
                        if (b()) {
                            this.f27319b.await();
                        }
                        reentrantLock.unlock();
                    } catch (InterruptedException e10) {
                        throw new RuntimeException(e10);
                    }
                } catch (Throwable th) {
                    reentrantLock.unlock();
                    throw th;
                }
            }
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            if (!this.f27325h) {
                Looper.myQueue().addIdleHandler(this);
                this.f27325h = true;
            }
            removeMessages(0);
            ReentrantLock reentrantLock = this.f27318a;
            reentrantLock.lock();
            for (int i10 = 0; i10 < 10; i10++) {
                try {
                    c();
                } catch (Throwable th) {
                    reentrantLock.unlock();
                    throw th;
                }
            }
            if (b()) {
                sendEmptyMessageDelayed(0, 10L);
            } else {
                this.f27325h = false;
                Looper.myQueue().removeIdleHandler(this);
                this.f27319b.signalAll();
            }
            reentrantLock.unlock();
        }

        @Override // android.os.MessageQueue.IdleHandler
        public final boolean queueIdle() {
            sendEmptyMessage(0);
            return true;
        }
    }

    /* JADX INFO: compiled from: DefaultAdvancedMarkersClusterRenderer.java */
    public static class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C1029q f27327a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public LatLng f27328b;

        public /* synthetic */ g(C1013a c1013a) {
            this((C1029q) c1013a);
        }

        private g(C1029q c1029q) {
            this.f27327a = c1029q;
            this.f27328b = c1029q.b();
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof g)) {
                return false;
            }
            return this.f27327a.equals(((g) obj).f27327a);
        }

        public final int hashCode() {
            return this.f27327a.hashCode();
        }
    }

    /* JADX INFO: compiled from: DefaultAdvancedMarkersClusterRenderer.java */
    public class h implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Set<? extends p056d8.a<T>> f27329a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public m f27330b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public O5.g f27331c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public p151j8.b f27332d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f27333e;

        private h(Set<? extends p056d8.a<T>> set) {
            this.f27329a = set;
        }

        public /* synthetic */ h(c cVar, Set set, int i10) {
            this(set);
        }

        @Override // java.lang.Runnable
        @SuppressLint({"NewApi"})
        public final void run() {
            LatLngBounds latLngBoundsA;
            ArrayList arrayList;
            Object obj;
            c cVar = c.this;
            Set<? extends p056d8.a<T>> setImmutableOf = cVar.immutableOf(cVar.mClusters);
            Set<? extends p056d8.a<T>> set = this.f27329a;
            if (!cVar.shouldRender(setImmutableOf, cVar.immutableOf(set))) {
                this.f27330b.run();
                return;
            }
            f fVar = new f(cVar, 0);
            float f10 = this.f27333e;
            boolean z10 = true;
            boolean z11 = f10 > cVar.mZoom;
            float f11 = f10 - cVar.mZoom;
            Set<g> set2 = cVar.mMarkers;
            try {
                O5.g gVar = this.f27331c;
                gVar.getClass();
                try {
                    latLngBoundsA = gVar.f5489a.getVisibleRegion().f6224e;
                } catch (RemoteException e10) {
                    throw new C1037z(e10);
                }
            } catch (Exception e11) {
                e11.printStackTrace();
                Parcelable.Creator<LatLngBounds> creator = LatLngBounds.CREATOR;
                LatLngBounds.a aVar = new LatLngBounds.a();
                aVar.b(new LatLng(0.0d, 0.0d));
                latLngBoundsA = aVar.a();
            }
            if (cVar.mClusters == null || !cVar.mAnimate) {
                arrayList = null;
            } else {
                arrayList = new ArrayList();
                for (p056d8.a<T> aVar2 : cVar.mClusters) {
                    if (cVar.shouldRenderAsCluster(aVar2) && latLngBoundsA.t(aVar2.getPosition())) {
                        arrayList.add(this.f27332d.b(aVar2.getPosition()));
                    }
                }
            }
            Set setNewSetFromMap = Collections.newSetFromMap(new ConcurrentHashMap());
            for (p056d8.a<T> aVar3 : set) {
                boolean zT = latLngBoundsA.t(aVar3.getPosition());
                if (z11 && zT && cVar.mAnimate) {
                    p119h8.b bVarFindClosestCluster = cVar.findClosestCluster(arrayList, this.f27332d.b(aVar3.getPosition()));
                    if (bVarFindClosestCluster != null) {
                        fVar.a(z10, new d(aVar3, setNewSetFromMap, this.f27332d.a(bVarFindClosestCluster)));
                        obj = null;
                    } else {
                        obj = null;
                        fVar.a(z10, new d(aVar3, setNewSetFromMap, null));
                    }
                } else {
                    fVar.a(zT, new d(aVar3, setNewSetFromMap, null));
                }
                z10 = true;
            }
            ArrayList arrayList2 = null;
            fVar.e();
            set2.removeAll(setNewSetFromMap);
            if (cVar.mAnimate) {
                arrayList2 = new ArrayList();
                for (p056d8.a<T> aVar4 : set) {
                    if (cVar.shouldRenderAsCluster(aVar4) && latLngBoundsA.t(aVar4.getPosition())) {
                        arrayList2.add(this.f27332d.b(aVar4.getPosition()));
                    }
                }
            }
            for (g gVar2 : set2) {
                boolean zT2 = latLngBoundsA.t(gVar2.f27328b);
                C1029q c1029q = gVar2.f27327a;
                if (z11 || f11 <= -3.0f || !zT2 || !cVar.mAnimate) {
                    fVar.d(c1029q, zT2);
                } else {
                    p119h8.b bVarFindClosestCluster2 = cVar.findClosestCluster(arrayList2, this.f27332d.b(gVar2.f27328b));
                    if (bVarFindClosestCluster2 != null) {
                        LatLng latLngA = this.f27332d.a(bVarFindClosestCluster2);
                        LatLng latLng = gVar2.f27328b;
                        ReentrantLock reentrantLock = fVar.f27318a;
                        reentrantLock.lock();
                        C0324c c0324c = new C0324c(c.this, gVar2, latLng, latLngA, 0);
                        c0324c.f27310f = c.this.mClusterManager.f26561a;
                        c0324c.f27309e = true;
                        fVar.f27324g.add(c0324c);
                        reentrantLock.unlock();
                    } else {
                        fVar.d(c1029q, true);
                    }
                }
            }
            fVar.e();
            cVar.mMarkers = setNewSetFromMap;
            cVar.mClusters = set;
            cVar.mZoom = f10;
            this.f27330b.run();
        }
    }

    /* JADX INFO: compiled from: DefaultAdvancedMarkersClusterRenderer.java */
    @SuppressLint({"HandlerLeak"})
    public class i extends Handler {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final /* synthetic */ int f27335d = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f27336a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public c<T>.h f27337b;

        private i() {
            this.f27336a = false;
            this.f27337b = null;
        }

        public /* synthetic */ i(c cVar, int i10) {
            this();
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            c<T>.h hVar;
            if (message.what == 1) {
                this.f27336a = false;
                if (this.f27337b != null) {
                    sendEmptyMessage(0);
                    return;
                }
                return;
            }
            removeMessages(0);
            if (this.f27336a || this.f27337b == null) {
                return;
            }
            O5.g gVarD = c.this.mMap.d();
            synchronized (this) {
                hVar = this.f27337b;
                this.f27337b = null;
                this.f27336a = true;
            }
            hVar.f27330b = new m(this, 25);
            hVar.f27331c = gVarD;
            float f10 = c.this.mMap.c().f19441b;
            hVar.f27333e = f10;
            hVar.f27332d = new p151j8.b(Math.pow(2.0d, Math.min(f10, c.this.mZoom)) * 256.0d);
            c.this.mExecutor.execute(hVar);
        }
    }

    public c(Context context, C0977c c0977c, p056d8.c<T> cVar) {
        int i10 = 0;
        this.mMarkerCache = new e<>(i10);
        this.mClusterMarkerCache = new e<>(i10);
        this.mViewModifier = new i(this, i10);
        this.mMap = c0977c;
        this.mDensity = context.getResources().getDisplayMetrics().density;
        p184l8.b bVar = new p184l8.b(context);
        this.mIconGenerator = bVar;
        p184l8.c cVarMakeSquareTextView = makeSquareTextView(context);
        RotationLayout rotationLayout = bVar.f33105c;
        rotationLayout.removeAllViews();
        rotationLayout.addView(cVarMakeSquareTextView);
        View viewFindViewById = rotationLayout.findViewById(R.id.amu_text);
        TextView textView = viewFindViewById instanceof TextView ? (TextView) viewFindViewById : null;
        bVar.f33106d = textView;
        if (textView != null) {
            textView.setTextAppearance(bVar.f33103a, R.style.amu_ClusterIcon_TextAppearance);
        }
        bVar.b(makeClusterBackground());
        this.mClusterManager = cVar;
    }

    private static double distanceSquared(p119h8.b bVar, p119h8.b bVar2) {
        double d10 = bVar.f28703a;
        double d11 = bVar2.f28703a;
        double d12 = (d10 - d11) * (d10 - d11);
        double d13 = bVar.f28704b;
        double d14 = bVar2.f28704b;
        return ((d13 - d14) * (d13 - d14)) + d12;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public p119h8.b findClosestCluster(List<p119h8.b> list, p119h8.b bVar) {
        p119h8.b bVar2 = null;
        if (list != null && !list.isEmpty()) {
            int iG = this.mClusterManager.f26564d.f26828b.g();
            double d10 = iG * iG;
            for (p119h8.b bVar3 : list) {
                double dDistanceSquared = distanceSquared(bVar3, bVar);
                if (dDistanceSquared < d10) {
                    bVar2 = bVar3;
                    d10 = dDistanceSquared;
                }
            }
        }
        return bVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Set<? extends p056d8.a<T>> immutableOf(Set<? extends p056d8.a<T>> set) {
        return set != null ? Collections.unmodifiableSet(set) : Collections.emptySet();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onAdd$0(C1029q c1029q) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean lambda$onAdd$1(C1029q c1029q) {
        d8.c.b<T> bVar = this.mClickListener;
        return bVar != null && bVar.onClusterClick((p056d8.a) this.mClusterMarkerCache.f27317b.get(c1029q));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onAdd$2(C1029q c1029q) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onAdd$3(C1029q c1029q) {
    }

    private LayerDrawable makeClusterBackground() {
        this.mColoredCircleBackground = new ShapeDrawable(new OvalShape());
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        shapeDrawable.getPaint().setColor(-2130706433);
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{shapeDrawable, this.mColoredCircleBackground});
        int i10 = (int) (this.mDensity * 3.0f);
        layerDrawable.setLayerInset(1, i10, i10, i10, i10);
        return layerDrawable;
    }

    private p184l8.c makeSquareTextView(Context context) {
        p184l8.c cVar = new p184l8.c(context);
        cVar.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        cVar.setId(R.id.amu_text);
        int i10 = (int) (this.mDensity * 12.0f);
        cVar.setPadding(i10, i10, i10, i10);
        return cVar;
    }

    public int getBucket(@NonNull p056d8.a<T> aVar) {
        int iG = aVar.g();
        int i10 = 0;
        if (iG <= BUCKETS[0]) {
            return iG;
        }
        while (true) {
            int[] iArr = BUCKETS;
            if (i10 >= iArr.length - 1) {
                return iArr[iArr.length - 1];
            }
            int i11 = i10 + 1;
            if (iG < iArr[i11]) {
                return iArr[i10];
            }
            i10 = i11;
        }
    }

    public p056d8.a<T> getCluster(C1029q c1029q) {
        return (p056d8.a) this.mClusterMarkerCache.f27317b.get(c1029q);
    }

    public T getClusterItem(C1029q c1029q) {
        return (T) this.mMarkerCache.f27317b.get(c1029q);
    }

    @NonNull
    public String getClusterText(int i10) {
        if (i10 < BUCKETS[0]) {
            return String.valueOf(i10);
        }
        return i10 + "+";
    }

    public int getClusterTextAppearance(int i10) {
        return R.style.amu_ClusterIcon_TextAppearance;
    }

    public int getColor(int i10) {
        float fMin = 300.0f - Math.min(i10, 300.0f);
        return Color.HSVToColor(new float[]{((fMin * fMin) / 90000.0f) * 220.0f, 1.0f, 0.6f});
    }

    @NonNull
    public C1015c getDescriptorForCluster(@NonNull p056d8.a<T> aVar) {
        int bucket = getBucket(aVar);
        C1015c c1015c = this.mIcons.get(bucket);
        if (c1015c != null) {
            return c1015c;
        }
        this.mColoredCircleBackground.getPaint().setColor(getColor(bucket));
        p184l8.b bVar = this.mIconGenerator;
        int clusterTextAppearance = getClusterTextAppearance(bucket);
        TextView textView = bVar.f33106d;
        if (textView != null) {
            textView.setTextAppearance(bVar.f33103a, clusterTextAppearance);
        }
        C1015c c1015cB = C1016d.b(this.mIconGenerator.a(getClusterText(bucket)));
        this.mIcons.put(bucket, c1015cB);
        return c1015cB;
    }

    public C1029q getMarker(p056d8.a<T> aVar) {
        return (C1029q) this.mClusterMarkerCache.f27316a.get(aVar);
    }

    public C1029q getMarker(T t10) {
        return (C1029q) this.mMarkerCache.f27316a.get(t10);
    }

    public int getMinClusterSize() {
        return this.mMinClusterSize;
    }

    @Override // f8.a
    public void onAdd() {
        this.mClusterManager.f26562b.f27539e = new a();
        this.mClusterManager.f26562b.f27537c = new b();
        p056d8.c<T> cVar = this.mClusterManager;
        final int i10 = 0;
        cVar.f26562b.f27538d = new C0977c.i(this) { // from class: f8.b

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ c f27302b;

            {
                this.f27302b = this;
            }

            @Override // O5.C0977c.i
            public final void a(C1029q c1029q) {
                switch (i10) {
                    case 0:
                        this.f27302b.lambda$onAdd$0(c1029q);
                        break;
                    default:
                        this.f27302b.lambda$onAdd$3(c1029q);
                        break;
                }
            }
        };
        I9.a aVar = new I9.a(this, 16);
        g8.b.a aVar2 = cVar.f26563c;
        aVar2.f27539e = aVar;
        aVar2.f27537c = new q(this, 26);
        final int i11 = 1;
        aVar2.f27538d = new C0977c.i(this) { // from class: f8.b

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ c f27302b;

            {
                this.f27302b = this;
            }

            @Override // O5.C0977c.i
            public final void a(C1029q c1029q) {
                switch (i11) {
                    case 0:
                        this.f27302b.lambda$onAdd$0(c1029q);
                        break;
                    default:
                        this.f27302b.lambda$onAdd$3(c1029q);
                        break;
                }
            }
        };
    }

    public void onBeforeClusterItemRendered(@NonNull T t10, @NonNull C1014b c1014b) {
        if (t10.getTitle() != null && t10.getSnippet() != null) {
            c1014b.f6263b = t10.getTitle();
            c1014b.f6264c = t10.getSnippet();
        } else if (t10.getTitle() != null) {
            c1014b.f6263b = t10.getTitle();
        } else if (t10.getSnippet() != null) {
            c1014b.f6263b = t10.getSnippet();
        }
    }

    public void onBeforeClusterRendered(@NonNull p056d8.a<T> aVar, @NonNull C1014b c1014b) {
        c1014b.f6265d = getDescriptorForCluster(aVar);
    }

    public void onClusterItemRendered(@NonNull T t10, @NonNull C1029q c1029q) {
    }

    public void onClusterItemUpdated(@NonNull T t10, @NonNull C1029q c1029q) {
        boolean z10 = true;
        boolean z11 = false;
        if (t10.getTitle() == null || t10.getSnippet() == null) {
            if (t10.getSnippet() != null && !t10.getSnippet().equals(c1029q.c())) {
                c1029q.f(t10.getSnippet());
            } else if (t10.getTitle() != null && !t10.getTitle().equals(c1029q.c())) {
                c1029q.f(t10.getTitle());
            }
            z11 = true;
        } else {
            String title = t10.getTitle();
            String strC = c1029q.c();
            I5.g gVar = c1029q.f6261a;
            if (!title.equals(strC)) {
                c1029q.f(t10.getTitle());
                z11 = true;
            }
            try {
                if (!t10.getSnippet().equals(gVar.d())) {
                    try {
                        gVar.o2(t10.getSnippet());
                        z11 = true;
                    } catch (RemoteException e10) {
                        throw new C1037z(e10);
                    }
                }
            } catch (RemoteException e11) {
                throw new C1037z(e11);
            }
        }
        boolean zEquals = c1029q.b().equals(t10.getPosition());
        I5.g gVar2 = c1029q.f6261a;
        if (zEquals) {
            z10 = z11;
        } else {
            c1029q.e(t10.getPosition());
            if (t10.getZIndex() != null) {
                try {
                    gVar2.m(t10.getZIndex().floatValue());
                } catch (RemoteException e12) {
                    throw new C1037z(e12);
                }
            }
        }
        if (z10) {
            try {
                if (gVar2.w()) {
                    try {
                        gVar2.n();
                    } catch (RemoteException e13) {
                        throw new C1037z(e13);
                    }
                }
            } catch (RemoteException e14) {
                throw new C1037z(e14);
            }
        }
    }

    public void onClusterRendered(@NonNull p056d8.a<T> aVar, @NonNull C1029q c1029q) {
    }

    public void onClusterUpdated(@NonNull p056d8.a<T> aVar, @NonNull C1013a c1013a) {
        c1013a.d(getDescriptorForCluster(aVar));
    }

    @Override // f8.a
    public void onClustersChanged(Set<? extends p056d8.a<T>> set) {
        c<T>.i iVar = this.mViewModifier;
        synchronized (iVar) {
            iVar.f27337b = new h(c.this, set, 0);
        }
        iVar.sendEmptyMessage(0);
    }

    @Override // f8.a
    public void onRemove() {
        p056d8.c<T> cVar = this.mClusterManager;
        g8.b.a aVar = cVar.f26562b;
        aVar.f27539e = null;
        aVar.f27537c = null;
        aVar.f27538d = null;
        g8.b.a aVar2 = cVar.f26563c;
        aVar2.f27539e = null;
        aVar2.f27537c = null;
        aVar2.f27538d = null;
    }

    public void setAnimation(boolean z10) {
        this.mAnimate = z10;
    }

    public void setAnimationDuration(long j10) {
        this.mAnimationDurationMs = j10;
    }

    public void setMinClusterSize(int i10) {
        this.mMinClusterSize = i10;
    }

    @Override // f8.a
    public void setOnClusterClickListener(d8.c.b<T> bVar) {
        this.mClickListener = bVar;
    }

    @Override // f8.a
    public void setOnClusterInfoWindowClickListener(p056d8.c.InterfaceC0311c<T> interfaceC0311c) {
    }

    @Override // f8.a
    public void setOnClusterInfoWindowLongClickListener(d8.c.d<T> dVar) {
    }

    @Override // f8.a
    public void setOnClusterItemClickListener(d8.c.e<T> eVar) {
        this.mItemClickListener = eVar;
    }

    @Override // f8.a
    public void setOnClusterItemInfoWindowClickListener(d8.c.f<T> fVar) {
        this.mItemInfoWindowClickListener = fVar;
    }

    @Override // f8.a
    public void setOnClusterItemInfoWindowLongClickListener(d8.c.g<T> gVar) {
    }

    public boolean shouldRender(@NonNull Set<? extends p056d8.a<T>> set, @NonNull Set<? extends p056d8.a<T>> set2) {
        return !set2.equals(set);
    }

    public boolean shouldRenderAsCluster(@NonNull p056d8.a<T> aVar) {
        return aVar.g() >= this.mMinClusterSize;
    }
}
