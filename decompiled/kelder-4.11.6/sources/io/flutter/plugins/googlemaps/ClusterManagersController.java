package io.flutter.plugins.googlemaps;

import android.content.Context;
import c3.InterfaceC0742b;
import c3.o;
import e3.C1307b;
import e3.p;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import u.AbstractC1781v;
import x3.InterfaceC1882a;
import x3.InterfaceC1883b;
import z3.InterfaceC1899a;
import z3.r;

/* loaded from: classes.dex */
class ClusterManagersController implements InterfaceC0742b, x3.d {
    private x3.g clusterItemClickListener;
    private x3.h clusterItemInfoWindowClickListener;
    private OnClusterItemRendered<MarkerBuilder> clusterItemRenderedListener;
    protected final HashMap<String, x3.j> clusterManagerIdToManager = new HashMap<>();
    private final Context context;
    private final MapsCallbackApi flutterApi;
    private o googleMap;
    private A3.c markerManager;
    private final PlatformMarkerType markerType;

    /* renamed from: io.flutter.plugins.googlemaps.ClusterManagersController$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$io$flutter$plugins$googlemaps$PlatformMarkerType;

        static {
            int[] iArr = new int[PlatformMarkerType.values().length];
            $SwitchMap$io$flutter$plugins$googlemaps$PlatformMarkerType = iArr;
            try {
                iArr[PlatformMarkerType.ADVANCED_MARKER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    public static class AdvancedMarkerClusterRenderer<T extends MarkerBuilder> extends z3.k {
        private final ClusterManagersController clusterManagersController;

        public AdvancedMarkerClusterRenderer(Context context, o oVar, x3.j jVar, ClusterManagersController clusterManagersController) {
            super(context, oVar, jVar);
            this.clusterManagersController = clusterManagersController;
        }

        @Override // z3.k
        public void onBeforeClusterItemRendered(T t3, C1307b c1307b) {
            t3.update(c1307b);
        }

        @Override // z3.k
        public void onClusterItemRendered(T t3, e3.o oVar) {
            this.clusterManagersController.onClusterItemRendered(t3, oVar);
        }
    }

    public static class MarkerClusterRenderer<T extends MarkerBuilder> extends r {
        private final ClusterManagersController clusterManagersController;

        public MarkerClusterRenderer(Context context, o oVar, x3.j jVar, ClusterManagersController clusterManagersController) {
            super(context, oVar, jVar);
            this.clusterManagersController = clusterManagersController;
        }

        @Override // z3.r
        public void onBeforeClusterItemRendered(T t3, p pVar) {
            t3.update(pVar);
        }

        @Override // z3.r
        public void onClusterItemRendered(T t3, e3.o oVar) {
            this.clusterManagersController.onClusterItemRendered(t3, oVar);
        }
    }

    public interface OnClusterItemRendered<T extends InterfaceC1883b> {
        void onClusterItemRendered(T t3, e3.o oVar);
    }

    public ClusterManagersController(MapsCallbackApi mapsCallbackApi, Context context, PlatformMarkerType platformMarkerType) {
        this.context = context;
        this.flutterApi = mapsCallbackApi;
        this.markerType = platformMarkerType;
    }

    private void initListenersForClusterManager(x3.j jVar, x3.d dVar, x3.g gVar, x3.h hVar) {
        jVar.f12609d0 = dVar;
        jVar.f12602W.setOnClusterClickListener(dVar);
        jVar.f12607b0 = gVar;
        jVar.f12602W.setOnClusterItemClickListener(gVar);
        jVar.f12608c0 = hVar;
        jVar.f12602W.setOnClusterItemInfoWindowClickListener(hVar);
    }

    private void initListenersForClusterManagers() {
        Iterator<Map.Entry<String, x3.j>> it = this.clusterManagerIdToManager.entrySet().iterator();
        while (it.hasNext()) {
            initListenersForClusterManager(it.next().getValue(), this, this.clusterItemClickListener, this.clusterItemInfoWindowClickListener);
        }
    }

    private void initializeRenderer(x3.j jVar) {
        InterfaceC1899a markerClusterRenderer = AnonymousClass1.$SwitchMap$io$flutter$plugins$googlemaps$PlatformMarkerType[this.markerType.ordinal()] != 1 ? new MarkerClusterRenderer(this.context, this.googleMap, jVar, this) : new AdvancedMarkerClusterRenderer(this.context, this.googleMap, jVar, this);
        jVar.f12602W.setOnClusterClickListener(null);
        jVar.f12602W.setOnClusterItemClickListener(null);
        jVar.f12600U.a();
        jVar.f12599T.a();
        jVar.f12602W.onRemove();
        jVar.f12602W = markerClusterRenderer;
        markerClusterRenderer.onAdd();
        jVar.f12602W.setOnClusterClickListener(jVar.f12609d0);
        jVar.f12602W.setOnClusterInfoWindowClickListener(null);
        jVar.f12602W.setOnClusterInfoWindowLongClickListener(null);
        jVar.f12602W.setOnClusterItemClickListener(jVar.f12607b0);
        jVar.f12602W.setOnClusterItemInfoWindowClickListener(jVar.f12608c0);
        jVar.f12602W.setOnClusterItemInfoWindowLongClickListener(null);
        jVar.a();
        initListenersForClusterManager(jVar, this, this.clusterItemClickListener, this.clusterItemInfoWindowClickListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ F4.p lambda$onClusterClick$0(F4.j jVar) {
        return F4.p.f1660a;
    }

    private void removeClusterManager(String str) {
        x3.j remove = this.clusterManagerIdToManager.remove(str);
        if (remove == null) {
            return;
        }
        initListenersForClusterManager(remove, null, null, null);
        y3.d dVar = remove.f12601V;
        dVar.A();
        try {
            dVar.D();
            dVar.B();
            remove.a();
        } catch (Throwable th) {
            dVar.B();
            throw th;
        }
    }

    public void addClusterManager(String str) {
        x3.j jVar = new x3.j(this.context, this.googleMap, this.markerManager);
        initializeRenderer(jVar);
        this.clusterManagerIdToManager.put(str, jVar);
    }

    public void addClusterManagers(List<PlatformClusterManager> list) {
        Iterator<PlatformClusterManager> it = list.iterator();
        while (it.hasNext()) {
            addClusterManager(it.next().getIdentifier());
        }
    }

    public void addItem(MarkerBuilder markerBuilder) {
        x3.j jVar = this.clusterManagerIdToManager.get(markerBuilder.clusterManagerId());
        if (jVar != null) {
            y3.d dVar = jVar.f12601V;
            dVar.A();
            try {
                y3.c cVar = dVar.f12666T;
                if (cVar.f12662T.D(markerBuilder)) {
                    cVar.f12663U.e(-1);
                }
                dVar.B();
                jVar.a();
            } catch (Throwable th) {
                dVar.B();
                throw th;
            }
        }
    }

    public void addItems(String str, List<MarkerBuilder> list) {
        x3.j jVar = this.clusterManagerIdToManager.get(str);
        if (jVar != null) {
            y3.d dVar = jVar.f12601V;
            dVar.A();
            try {
                y3.c cVar = dVar.f12666T;
                y3.b bVar = cVar.f12662T;
                bVar.getClass();
                Iterator<MarkerBuilder> it = list.iterator();
                boolean z2 = false;
                while (it.hasNext()) {
                    if (bVar.D(it.next())) {
                        z2 = true;
                    }
                }
                if (z2) {
                    cVar.f12663U.e(-1);
                }
                dVar.B();
                jVar.a();
            } catch (Throwable th) {
                dVar.B();
                throw th;
            }
        }
    }

    public Set<? extends InterfaceC1882a> getClustersWithClusterManagerId(String str) {
        x3.j jVar = this.clusterManagerIdToManager.get(str);
        if (jVar == null) {
            throw new FlutterError("Invalid clusterManagerId", AbstractC1781v.d("getClusters called with invalid clusterManagerId:", str), null);
        }
        return jVar.f12601V.f12666T.D(this.googleMap.c().f8010T);
    }

    public void init(o oVar, A3.c cVar) {
        this.markerManager = cVar;
        this.googleMap = oVar;
    }

    @Override // c3.InterfaceC0742b
    public void onCameraIdle() {
        Iterator<Map.Entry<String, x3.j>> it = this.clusterManagerIdToManager.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().onCameraIdle();
        }
    }

    @Override // x3.d
    public boolean onClusterClick(InterfaceC1882a interfaceC1882a) {
        if (interfaceC1882a.c() > 0) {
            this.flutterApi.onClusterTap(Convert.clusterToPigeon(((MarkerBuilder[]) interfaceC1882a.b().toArray(new MarkerBuilder[0]))[0].clusterManagerId(), interfaceC1882a), new a(1));
        }
        return false;
    }

    public void onClusterItemRendered(MarkerBuilder markerBuilder, e3.o oVar) {
        OnClusterItemRendered<MarkerBuilder> onClusterItemRendered = this.clusterItemRenderedListener;
        if (onClusterItemRendered != null) {
            onClusterItemRendered.onClusterItemRendered(markerBuilder, oVar);
        }
    }

    public void removeClusterManagers(List<String> list) {
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            removeClusterManager(it.next());
        }
    }

    public void removeItem(MarkerBuilder markerBuilder) {
        x3.j jVar = this.clusterManagerIdToManager.get(markerBuilder.clusterManagerId());
        if (jVar != null) {
            y3.d dVar = jVar.f12601V;
            dVar.A();
            try {
                dVar.f12666T.F(markerBuilder);
                dVar.B();
                jVar.a();
            } catch (Throwable th) {
                dVar.B();
                throw th;
            }
        }
    }

    public void removeItems(String str, List<MarkerBuilder> list) {
        x3.j jVar = this.clusterManagerIdToManager.get(str);
        if (jVar != null) {
            y3.d dVar = jVar.f12601V;
            dVar.A();
            try {
                dVar.f12666T.G(list);
                dVar.B();
                jVar.a();
            } catch (Throwable th) {
                dVar.B();
                throw th;
            }
        }
    }

    public void setClusterItemClickListener(x3.g gVar) {
        this.clusterItemClickListener = gVar;
        initListenersForClusterManagers();
    }

    public void setClusterItemInfoWindowClickListener(x3.h hVar) {
        this.clusterItemInfoWindowClickListener = hVar;
        initListenersForClusterManagers();
    }

    public void setClusterItemRenderedListener(OnClusterItemRendered<MarkerBuilder> onClusterItemRendered) {
        this.clusterItemRenderedListener = onClusterItemRendered;
    }
}
