package f8;

import C6.h;
import O5.C0977c;
import Q5.C1015c;
import Q5.C1016d;
import Q5.C1029q;
import Q5.C1037z;
import Q5.r;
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

/* JADX INFO: compiled from: DefaultClusterRenderer.java */
/* JADX INFO: loaded from: classes.dex */
public class g<T extends p056d8.b> implements f8.a<T> {
    private d8.c.b<T> mClickListener;
    private final p056d8.c<T> mClusterManager;
    private c<p056d8.a<T>> mClusterMarkerCache;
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
    private c<T> mMarkerCache;
    private final g<T>.HandlerC0325g mViewModifier;
    private float mZoom;
    private static final int[] BUCKETS = {10, 20, 50, 100, MlKitException.CODE_SCANNER_UNAVAILABLE, 500, 1000};
    private static final TimeInterpolator ANIMATION_INTERP = new DecelerateInterpolator();
    private final Executor mExecutor = Executors.newSingleThreadExecutor();
    private Set<e> mMarkers = Collections.newSetFromMap(new ConcurrentHashMap());
    private SparseArray<C1015c> mIcons = new SparseArray<>();
    private int mMinClusterSize = 4;
    private boolean mAnimate = true;
    private long mAnimationDurationMs = 300;

    /* JADX INFO: compiled from: DefaultClusterRenderer.java */
    public class a extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final e f27345a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final C1029q f27346b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final LatLng f27347c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final LatLng f27348d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f27349e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public p103g8.b f27350f;

        private a(e eVar, LatLng latLng, LatLng latLng2) {
            this.f27345a = eVar;
            this.f27346b = eVar.f27367a;
            this.f27347c = latLng;
            this.f27348d = latLng2;
        }

        public /* synthetic */ a(g gVar, e eVar, LatLng latLng, LatLng latLng2, int i10) {
            this(eVar, latLng, latLng2);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            if (this.f27349e) {
                g gVar = g.this;
                c cVar = gVar.mMarkerCache;
                C1029q c1029q = this.f27346b;
                cVar.a(c1029q);
                gVar.mClusterMarkerCache.a(c1029q);
                this.f27350f.b(c1029q);
            }
            this.f27345a.f27368b = this.f27348d;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            LatLng latLng;
            C1029q c1029q;
            LatLng latLng2 = this.f27348d;
            if (latLng2 == null || (latLng = this.f27347c) == null || (c1029q = this.f27346b) == null) {
                return;
            }
            float animatedFraction = valueAnimator.getAnimatedFraction();
            double d10 = latLng2.f19448a;
            double d11 = latLng.f19448a;
            double d12 = animatedFraction;
            double d13 = ((d10 - d11) * d12) + d11;
            double dSignum = latLng2.f19449b - latLng.f19449b;
            if (Math.abs(dSignum) > 180.0d) {
                dSignum -= Math.signum(dSignum) * 360.0d;
            }
            c1029q.e(new LatLng(d13, (dSignum * d12) + latLng.f19449b));
        }
    }

    /* JADX INFO: compiled from: DefaultClusterRenderer.java */
    public class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p056d8.a<T> f27352a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Set<e> f27353b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final LatLng f27354c;

        public b(p056d8.a<T> aVar, Set<e> set, LatLng latLng) {
            this.f27352a = aVar;
            this.f27353b = set;
            this.f27354c = latLng;
        }

        public static void a(b bVar, d dVar) {
            e eVar;
            e eVar2;
            g gVar = g.this;
            p056d8.a<T> aVar = bVar.f27352a;
            boolean zShouldRenderAsCluster = gVar.shouldRenderAsCluster(aVar);
            int i10 = 0;
            Set<e> set = bVar.f27353b;
            LatLng latLng = bVar.f27354c;
            if (zShouldRenderAsCluster) {
                C1029q c1029qA = (C1029q) gVar.mClusterMarkerCache.f27356a.get(aVar);
                if (c1029qA == null) {
                    r rVar = new r();
                    rVar.B(latLng == null ? aVar.getPosition() : latLng);
                    gVar.onBeforeClusterRendered(aVar, rVar);
                    g8.b.a aVar2 = gVar.mClusterManager.f26563c;
                    c1029qA = p103g8.b.this.f27532a.a(rVar);
                    aVar2.f27535a.add(c1029qA);
                    p103g8.a.this.f27533b.put(c1029qA, aVar2);
                    c cVar = gVar.mClusterMarkerCache;
                    cVar.f27356a.put(aVar, c1029qA);
                    cVar.f27357b.put(c1029qA, aVar);
                    eVar = new e(c1029qA, 0);
                    if (latLng != null) {
                        LatLng position = aVar.getPosition();
                        ReentrantLock reentrantLock = dVar.f27358a;
                        reentrantLock.lock();
                        dVar.f27364g.add(new a(g.this, eVar, latLng, position, 0));
                        reentrantLock.unlock();
                    }
                } else {
                    eVar = new e(c1029qA, 0);
                    gVar.onClusterUpdated(aVar, c1029qA);
                }
                gVar.onClusterRendered(aVar, c1029qA);
                set.add(eVar);
                return;
            }
            Iterator<T> it = aVar.b().iterator();
            while (it.hasNext()) {
                T next = it.next();
                C1029q c1029q = (C1029q) gVar.mMarkerCache.f27356a.get(next);
                if (c1029q == null) {
                    r rVar2 = new r();
                    if (latLng != null) {
                        rVar2.f6262a = latLng;
                    } else {
                        rVar2.B(next.getPosition());
                        if (next.getZIndex() != null) {
                            rVar2.f6275n = next.getZIndex().floatValue();
                        }
                    }
                    gVar.onBeforeClusterItemRendered(next, rVar2);
                    g8.b.a aVar3 = gVar.mClusterManager.f26562b;
                    C1029q c1029qA2 = p103g8.b.this.f27532a.a(rVar2);
                    aVar3.f27535a.add(c1029qA2);
                    p103g8.a.this.f27533b.put(c1029qA2, aVar3);
                    eVar2 = new e(c1029qA2, i10);
                    c cVar2 = gVar.mMarkerCache;
                    cVar2.f27356a.put(next, c1029qA2);
                    cVar2.f27357b.put(c1029qA2, next);
                    if (latLng != null) {
                        LatLng position2 = next.getPosition();
                        ReentrantLock reentrantLock2 = dVar.f27358a;
                        reentrantLock2.lock();
                        dVar.f27364g.add(new a(g.this, eVar2, latLng, position2, 0));
                        reentrantLock2.unlock();
                    }
                    c1029q = c1029qA2;
                } else {
                    it = it;
                    eVar2 = new e(c1029q, 0);
                    gVar.onClusterItemUpdated(next, c1029q);
                }
                gVar.onClusterItemRendered(next, c1029q);
                set.add(eVar2);
                it = it;
                i10 = 0;
            }
        }
    }

    /* JADX INFO: compiled from: DefaultClusterRenderer.java */
    public static class c<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final HashMap f27356a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final HashMap f27357b;

        private c() {
            this.f27356a = new HashMap();
            this.f27357b = new HashMap();
        }

        public /* synthetic */ c(int i10) {
            this();
        }

        public final void a(C1029q c1029q) {
            HashMap map = this.f27357b;
            Object obj = map.get(c1029q);
            map.remove(c1029q);
            this.f27356a.remove(obj);
        }
    }

    /* JADX INFO: compiled from: DefaultClusterRenderer.java */
    @SuppressLint({"HandlerLeak"})
    public class d extends Handler implements MessageQueue.IdleHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ReentrantLock f27358a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Condition f27359b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final LinkedList f27360c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final LinkedList f27361d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final LinkedList f27362e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final LinkedList f27363f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final LinkedList f27364g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f27365h;

        private d() {
            super(Looper.getMainLooper());
            ReentrantLock reentrantLock = new ReentrantLock();
            this.f27358a = reentrantLock;
            this.f27359b = reentrantLock.newCondition();
            this.f27360c = new LinkedList();
            this.f27361d = new LinkedList();
            this.f27362e = new LinkedList();
            this.f27363f = new LinkedList();
            this.f27364g = new LinkedList();
        }

        public /* synthetic */ d(g gVar, int i10) {
            this();
        }

        public final void a(boolean z10, g<T>.b bVar) {
            ReentrantLock reentrantLock = this.f27358a;
            reentrantLock.lock();
            sendEmptyMessage(0);
            if (z10) {
                this.f27361d.add(bVar);
            } else {
                this.f27360c.add(bVar);
            }
            reentrantLock.unlock();
        }

        public final boolean b() {
            ReentrantLock reentrantLock = this.f27358a;
            try {
                reentrantLock.lock();
                return (this.f27360c.isEmpty() && this.f27361d.isEmpty() && this.f27363f.isEmpty() && this.f27362e.isEmpty() && this.f27364g.isEmpty()) ? false : true;
            } finally {
                reentrantLock.unlock();
            }
        }

        public final void c() {
            LinkedList linkedList = this.f27363f;
            boolean zIsEmpty = linkedList.isEmpty();
            g gVar = g.this;
            if (!zIsEmpty) {
                C1029q c1029q = (C1029q) linkedList.poll();
                gVar.mMarkerCache.a(c1029q);
                gVar.mClusterMarkerCache.a(c1029q);
                gVar.mClusterManager.f26561a.b(c1029q);
                return;
            }
            LinkedList linkedList2 = this.f27364g;
            if (!linkedList2.isEmpty()) {
                a aVar = (a) linkedList2.poll();
                aVar.getClass();
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat.setInterpolator(g.ANIMATION_INTERP);
                valueAnimatorOfFloat.setDuration(g.this.mAnimationDurationMs);
                valueAnimatorOfFloat.addUpdateListener(aVar);
                valueAnimatorOfFloat.addListener(aVar);
                valueAnimatorOfFloat.start();
                return;
            }
            LinkedList linkedList3 = this.f27361d;
            if (!linkedList3.isEmpty()) {
                b.a((b) linkedList3.poll(), this);
                return;
            }
            LinkedList linkedList4 = this.f27360c;
            if (!linkedList4.isEmpty()) {
                b.a((b) linkedList4.poll(), this);
                return;
            }
            LinkedList linkedList5 = this.f27362e;
            if (linkedList5.isEmpty()) {
                return;
            }
            C1029q c1029q2 = (C1029q) linkedList5.poll();
            gVar.mMarkerCache.a(c1029q2);
            gVar.mClusterMarkerCache.a(c1029q2);
            gVar.mClusterManager.f26561a.b(c1029q2);
        }

        public final void d(C1029q c1029q, boolean z10) {
            ReentrantLock reentrantLock = this.f27358a;
            reentrantLock.lock();
            sendEmptyMessage(0);
            if (z10) {
                this.f27363f.add(c1029q);
            } else {
                this.f27362e.add(c1029q);
            }
            reentrantLock.unlock();
        }

        public final void e() {
            while (b()) {
                sendEmptyMessage(0);
                ReentrantLock reentrantLock = this.f27358a;
                reentrantLock.lock();
                try {
                    try {
                        if (b()) {
                            this.f27359b.await();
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
            if (!this.f27365h) {
                Looper.myQueue().addIdleHandler(this);
                this.f27365h = true;
            }
            removeMessages(0);
            ReentrantLock reentrantLock = this.f27358a;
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
                this.f27365h = false;
                Looper.myQueue().removeIdleHandler(this);
                this.f27359b.signalAll();
            }
            reentrantLock.unlock();
        }

        @Override // android.os.MessageQueue.IdleHandler
        public final boolean queueIdle() {
            sendEmptyMessage(0);
            return true;
        }
    }

    /* JADX INFO: compiled from: DefaultClusterRenderer.java */
    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C1029q f27367a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public LatLng f27368b;

        private e(C1029q c1029q) {
            this.f27367a = c1029q;
            this.f27368b = c1029q.b();
        }

        public /* synthetic */ e(C1029q c1029q, int i10) {
            this(c1029q);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof e)) {
                return false;
            }
            return this.f27367a.equals(((e) obj).f27367a);
        }

        public final int hashCode() {
            return this.f27367a.hashCode();
        }
    }

    /* JADX INFO: compiled from: DefaultClusterRenderer.java */
    public class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Set<? extends p056d8.a<T>> f27369a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public h f27370b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public O5.g f27371c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public p151j8.b f27372d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f27373e;

        private f(Set<? extends p056d8.a<T>> set) {
            this.f27369a = set;
        }

        public /* synthetic */ f(g gVar, Set set, int i10) {
            this(set);
        }

        @Override // java.lang.Runnable
        @SuppressLint({"NewApi"})
        public final void run() throws InterruptedException {
            LatLngBounds latLngBoundsA;
            ArrayList arrayList;
            Object obj;
            g gVar = g.this;
            Set<? extends p056d8.a<T>> setImmutableOf = gVar.immutableOf(gVar.mClusters);
            Set<? extends p056d8.a<T>> set = this.f27369a;
            if (!gVar.shouldRender(setImmutableOf, gVar.immutableOf(set))) {
                this.f27370b.run();
                return;
            }
            d dVar = new d(gVar, 0);
            float f10 = this.f27373e;
            boolean z10 = true;
            boolean z11 = f10 > gVar.mZoom;
            float f11 = f10 - gVar.mZoom;
            Set<e> set2 = gVar.mMarkers;
            try {
                O5.g gVar2 = this.f27371c;
                gVar2.getClass();
                try {
                    latLngBoundsA = gVar2.f5489a.getVisibleRegion().f6224e;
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
            if (gVar.mClusters == null || !gVar.mAnimate) {
                arrayList = null;
            } else {
                arrayList = new ArrayList();
                for (p056d8.a<T> aVar2 : gVar.mClusters) {
                    if (gVar.shouldRenderAsCluster(aVar2) && latLngBoundsA.t(aVar2.getPosition())) {
                        arrayList.add(this.f27372d.b(aVar2.getPosition()));
                    }
                }
            }
            Set setNewSetFromMap = Collections.newSetFromMap(new ConcurrentHashMap());
            for (p056d8.a<T> aVar3 : set) {
                boolean zT = latLngBoundsA.t(aVar3.getPosition());
                if (z11 && zT && gVar.mAnimate) {
                    p119h8.b bVarFindClosestCluster = gVar.findClosestCluster(arrayList, this.f27372d.b(aVar3.getPosition()));
                    if (bVarFindClosestCluster != null) {
                        dVar.a(z10, new b(aVar3, setNewSetFromMap, this.f27372d.a(bVarFindClosestCluster)));
                        obj = null;
                    } else {
                        obj = null;
                        dVar.a(z10, new b(aVar3, setNewSetFromMap, null));
                    }
                } else {
                    dVar.a(zT, new b(aVar3, setNewSetFromMap, null));
                }
                z10 = true;
            }
            ArrayList arrayList2 = null;
            dVar.e();
            set2.removeAll(setNewSetFromMap);
            if (gVar.mAnimate) {
                arrayList2 = new ArrayList();
                for (p056d8.a<T> aVar4 : set) {
                    if (gVar.shouldRenderAsCluster(aVar4) && latLngBoundsA.t(aVar4.getPosition())) {
                        arrayList2.add(this.f27372d.b(aVar4.getPosition()));
                    }
                }
            }
            for (e eVar : set2) {
                boolean zT2 = latLngBoundsA.t(eVar.f27368b);
                C1029q c1029q = eVar.f27367a;
                if (z11 || f11 <= -3.0f || !zT2 || !gVar.mAnimate) {
                    dVar.d(c1029q, zT2);
                } else {
                    p119h8.b bVarFindClosestCluster2 = gVar.findClosestCluster(arrayList2, this.f27372d.b(eVar.f27368b));
                    if (bVarFindClosestCluster2 != null) {
                        LatLng latLngA = this.f27372d.a(bVarFindClosestCluster2);
                        LatLng latLng = eVar.f27368b;
                        ReentrantLock reentrantLock = dVar.f27358a;
                        reentrantLock.lock();
                        a aVar5 = new a(g.this, eVar, latLng, latLngA, 0);
                        aVar5.f27350f = g.this.mClusterManager.f26561a;
                        aVar5.f27349e = true;
                        dVar.f27364g.add(aVar5);
                        reentrantLock.unlock();
                    } else {
                        dVar.d(c1029q, true);
                    }
                }
            }
            dVar.e();
            gVar.mMarkers = setNewSetFromMap;
            gVar.mClusters = set;
            gVar.mZoom = f10;
            this.f27370b.run();
        }
    }

    /* JADX INFO: renamed from: f8.g$g, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DefaultClusterRenderer.java */
    @SuppressLint({"HandlerLeak"})
    public class HandlerC0325g extends Handler {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final /* synthetic */ int f27375d = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f27376a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public g<T>.f f27377b;

        private HandlerC0325g() {
            this.f27376a = false;
            this.f27377b = null;
        }

        public /* synthetic */ HandlerC0325g(g gVar, int i10) {
            this();
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            g<T>.f fVar;
            if (message.what == 1) {
                this.f27376a = false;
                if (this.f27377b != null) {
                    sendEmptyMessage(0);
                    return;
                }
                return;
            }
            removeMessages(0);
            if (this.f27376a || this.f27377b == null) {
                return;
            }
            O5.g gVarD = g.this.mMap.d();
            synchronized (this) {
                fVar = this.f27377b;
                this.f27377b = null;
                this.f27376a = true;
            }
            fVar.f27370b = new h(this, 24);
            fVar.f27371c = gVarD;
            float f10 = g.this.mMap.c().f19441b;
            fVar.f27373e = f10;
            fVar.f27372d = new p151j8.b(Math.pow(2.0d, Math.min(f10, g.this.mZoom)) * 256.0d);
            g.this.mExecutor.execute(fVar);
        }
    }

    public g(Context context, C0977c c0977c, p056d8.c<T> cVar) {
        int i10 = 0;
        this.mMarkerCache = new c<>(i10);
        this.mClusterMarkerCache = new c<>(i10);
        this.mViewModifier = new HandlerC0325g(this, i10);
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
    public boolean lambda$onAdd$0(C1029q c1029q) {
        d8.c.e<T> eVar = this.mItemClickListener;
        return eVar != null && eVar.onClusterItemClick((p056d8.b) this.mMarkerCache.f27357b.get(c1029q));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$onAdd$1(C1029q c1029q) {
        d8.c.f<T> fVar = this.mItemInfoWindowClickListener;
        if (fVar != null) {
            fVar.onClusterItemInfoWindowClick((p056d8.b) this.mMarkerCache.f27357b.get(c1029q));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onAdd$2(C1029q c1029q) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean lambda$onAdd$3(C1029q c1029q) {
        d8.c.b<T> bVar = this.mClickListener;
        return bVar != null && bVar.onClusterClick((p056d8.a) this.mClusterMarkerCache.f27357b.get(c1029q));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onAdd$4(C1029q c1029q) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onAdd$5(C1029q c1029q) {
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
        return (p056d8.a) this.mClusterMarkerCache.f27357b.get(c1029q);
    }

    public T getClusterItem(C1029q c1029q) {
        return (T) this.mMarkerCache.f27357b.get(c1029q);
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
        return (C1029q) this.mClusterMarkerCache.f27356a.get(aVar);
    }

    public C1029q getMarker(T t10) {
        return (C1029q) this.mMarkerCache.f27356a.get(t10);
    }

    public int getMinClusterSize() {
        return this.mMinClusterSize;
    }

    @Override // f8.a
    public void onAdd() {
        p056d8.c<T> cVar = this.mClusterManager;
        g8.b.a aVar = cVar.f26562b;
        final int i10 = 0;
        aVar.f27539e = new C0977c.l(this) { // from class: f8.d

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ g f27340b;

            {
                this.f27340b = this;
            }

            @Override // O5.C0977c.l
            public final boolean onMarkerClick(C1029q c1029q) {
                switch (i10) {
                    case 0:
                        return this.f27340b.lambda$onAdd$0(c1029q);
                    default:
                        return this.f27340b.lambda$onAdd$3(c1029q);
                }
            }
        };
        final int i11 = 0;
        aVar.f27537c = new C0977c.h(this) { // from class: f8.e

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ g f27342b;

            {
                this.f27342b = this;
            }

            @Override // O5.C0977c.h
            public final void onInfoWindowClick(C1029q c1029q) {
                switch (i11) {
                    case 0:
                        this.f27342b.lambda$onAdd$1(c1029q);
                        break;
                    default:
                        this.f27342b.lambda$onAdd$4(c1029q);
                        break;
                }
            }
        };
        final int i12 = 0;
        aVar.f27538d = new C0977c.i(this) { // from class: f8.f

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ g f27344b;

            {
                this.f27344b = this;
            }

            @Override // O5.C0977c.i
            public final void a(C1029q c1029q) {
                switch (i12) {
                    case 0:
                        this.f27344b.lambda$onAdd$2(c1029q);
                        break;
                    default:
                        this.f27344b.lambda$onAdd$5(c1029q);
                        break;
                }
            }
        };
        final int i13 = 1;
        C0977c.l lVar = new C0977c.l(this) { // from class: f8.d

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ g f27340b;

            {
                this.f27340b = this;
            }

            @Override // O5.C0977c.l
            public final boolean onMarkerClick(C1029q c1029q) {
                switch (i13) {
                    case 0:
                        return this.f27340b.lambda$onAdd$0(c1029q);
                    default:
                        return this.f27340b.lambda$onAdd$3(c1029q);
                }
            }
        };
        g8.b.a aVar2 = cVar.f26563c;
        aVar2.f27539e = lVar;
        final int i14 = 1;
        aVar2.f27537c = new C0977c.h(this) { // from class: f8.e

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ g f27342b;

            {
                this.f27342b = this;
            }

            @Override // O5.C0977c.h
            public final void onInfoWindowClick(C1029q c1029q) {
                switch (i14) {
                    case 0:
                        this.f27342b.lambda$onAdd$1(c1029q);
                        break;
                    default:
                        this.f27342b.lambda$onAdd$4(c1029q);
                        break;
                }
            }
        };
        final int i15 = 1;
        aVar2.f27538d = new C0977c.i(this) { // from class: f8.f

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ g f27344b;

            {
                this.f27344b = this;
            }

            @Override // O5.C0977c.i
            public final void a(C1029q c1029q) {
                switch (i15) {
                    case 0:
                        this.f27344b.lambda$onAdd$2(c1029q);
                        break;
                    default:
                        this.f27344b.lambda$onAdd$5(c1029q);
                        break;
                }
            }
        };
    }

    public void onBeforeClusterItemRendered(@NonNull T t10, @NonNull r rVar) {
        if (t10.getTitle() != null && t10.getSnippet() != null) {
            rVar.G(t10.getTitle());
            rVar.F(t10.getSnippet());
        } else if (t10.getTitle() != null) {
            rVar.G(t10.getTitle());
        } else if (t10.getSnippet() != null) {
            rVar.G(t10.getSnippet());
        }
        if (t10.getZIndex() != null) {
            rVar.I(t10.getZIndex().floatValue());
        }
    }

    public void onBeforeClusterRendered(@NonNull p056d8.a<T> aVar, @NonNull r rVar) {
        Float zIndex;
        rVar.z(getDescriptorForCluster(aVar));
        ArrayList arrayList = new ArrayList(aVar.b());
        if (arrayList.isEmpty() || (zIndex = ((p056d8.b) arrayList.get(0)).getZIndex()) == null) {
            return;
        }
        rVar.I(zIndex.floatValue());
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

    public void onClusterUpdated(@NonNull p056d8.a<T> aVar, @NonNull C1029q c1029q) {
        c1029q.d(getDescriptorForCluster(aVar));
    }

    @Override // f8.a
    public void onClustersChanged(Set<? extends p056d8.a<T>> set) {
        g<T>.HandlerC0325g handlerC0325g = this.mViewModifier;
        synchronized (handlerC0325g) {
            handlerC0325g.f27377b = new f(g.this, set, 0);
        }
        handlerC0325g.sendEmptyMessage(0);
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
