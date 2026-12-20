package io.flutter.plugins.googlemaps;

import O5.C0977c;
import Q5.C1014b;
import Q5.C1029q;
import android.content.Context;
import androidx.annotation.NonNull;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import p174kotlin.Unit;

/* JADX INFO: loaded from: classes3.dex */
class ClusterManagersController implements C0977c.InterfaceC0073c, d8.c.b<MarkerBuilder> {
    private d8.c.e<MarkerBuilder> clusterItemClickListener;
    private d8.c.f<MarkerBuilder> clusterItemInfoWindowClickListener;
    private OnClusterItemRendered<MarkerBuilder> clusterItemRenderedListener;

    @NonNull
    protected final HashMap<String, p056d8.c<MarkerBuilder>> clusterManagerIdToManager = new HashMap<>();

    @NonNull
    private final Context context;

    @NonNull
    private final MapsCallbackApi flutterApi;
    private C0977c googleMap;
    private p103g8.b markerManager;

    @NonNull
    private final PlatformMarkerType markerType;

    /* JADX INFO: renamed from: io.flutter.plugins.googlemaps.ClusterManagersController$1, reason: invalid class name */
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

    public static class AdvancedMarkerClusterRenderer<T extends MarkerBuilder> extends f8.c<T> {
        private final ClusterManagersController clusterManagersController;

        public AdvancedMarkerClusterRenderer(Context context, C0977c c0977c, p056d8.c<T> cVar, ClusterManagersController clusterManagersController) {
            super(context, c0977c, cVar);
            this.clusterManagersController = clusterManagersController;
        }

        @Override // f8.c
        public void onBeforeClusterItemRendered(@NonNull T t10, @NonNull C1014b c1014b) {
            t10.update(c1014b);
        }

        @Override // f8.c
        public void onClusterItemRendered(@NonNull T t10, @NonNull C1029q c1029q) {
            super.onClusterItemRendered(t10, c1029q);
            this.clusterManagersController.onClusterItemRendered(t10, c1029q);
        }
    }

    public static class MarkerClusterRenderer<T extends MarkerBuilder> extends f8.g<T> {
        private final ClusterManagersController clusterManagersController;

        public MarkerClusterRenderer(Context context, C0977c c0977c, p056d8.c<T> cVar, ClusterManagersController clusterManagersController) {
            super(context, c0977c, cVar);
            this.clusterManagersController = clusterManagersController;
        }

        @Override // f8.g
        public void onBeforeClusterItemRendered(@NonNull T t10, @NonNull Q5.r rVar) {
            t10.update(rVar);
        }

        @Override // f8.g
        public void onClusterItemRendered(@NonNull T t10, @NonNull C1029q c1029q) {
            super.onClusterItemRendered(t10, c1029q);
            this.clusterManagersController.onClusterItemRendered(t10, c1029q);
        }
    }

    public interface OnClusterItemRendered<T extends p056d8.b> {
        void onClusterItemRendered(@NonNull T t10, @NonNull C1029q c1029q);
    }

    public ClusterManagersController(@NonNull MapsCallbackApi mapsCallbackApi, @NonNull Context context, @NonNull PlatformMarkerType platformMarkerType) {
        this.context = context;
        this.flutterApi = mapsCallbackApi;
        this.markerType = platformMarkerType;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    private void initListenersForClusterManager(p056d8.c<MarkerBuilder> cVar, d8.c.b<MarkerBuilder> bVar, d8.c.e<MarkerBuilder> eVar, d8.c.f<MarkerBuilder> fVar) {
        cVar.f26572l = bVar;
        cVar.f26565e.setOnClusterClickListener(bVar);
        cVar.f26570j = eVar;
        cVar.f26565e.setOnClusterItemClickListener(eVar);
        cVar.f26571k = fVar;
        cVar.f26565e.setOnClusterItemInfoWindowClickListener(fVar);
    }

    private void initListenersForClusterManagers() {
        Iterator<Map.Entry<String, p056d8.c<MarkerBuilder>>> it = this.clusterManagerIdToManager.entrySet().iterator();
        while (it.hasNext()) {
            initListenersForClusterManager(it.next().getValue(), this, this.clusterItemClickListener, this.clusterItemInfoWindowClickListener);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void initializeRenderer(p056d8.c<MarkerBuilder> cVar) {
        f8.a markerClusterRenderer = AnonymousClass1.$SwitchMap$io$flutter$plugins$googlemaps$PlatformMarkerType[this.markerType.ordinal()] != 1 ? new MarkerClusterRenderer(this.context, this.googleMap, cVar, this) : new AdvancedMarkerClusterRenderer(this.context, this.googleMap, cVar, this);
        cVar.f26565e.setOnClusterClickListener(null);
        cVar.f26565e.setOnClusterItemClickListener(null);
        cVar.f26563c.a();
        cVar.f26562b.a();
        cVar.f26565e.onRemove();
        cVar.f26565e = markerClusterRenderer;
        markerClusterRenderer.onAdd();
        cVar.f26565e.setOnClusterClickListener(cVar.f26572l);
        cVar.f26565e.setOnClusterInfoWindowClickListener(null);
        cVar.f26565e.setOnClusterInfoWindowLongClickListener(null);
        cVar.f26565e.setOnClusterItemClickListener(cVar.f26570j);
        cVar.f26565e.setOnClusterItemInfoWindowClickListener(cVar.f26571k);
        cVar.f26565e.setOnClusterItemInfoWindowLongClickListener(null);
        cVar.a();
        initListenersForClusterManager(cVar, this, this.clusterItemClickListener, this.clusterItemInfoWindowClickListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Unit lambda$onClusterClick$0(Result result) {
        return Unit.f31176a;
    }

    private void removeClusterManager(String str) {
        p056d8.c<MarkerBuilder> cVarRemove = this.clusterManagerIdToManager.remove(str);
        if (cVarRemove == null) {
            return;
        }
        initListenersForClusterManager(cVarRemove, null, null, null);
        p072e8.e eVar = cVarRemove.f26564d;
        eVar.h();
        try {
            eVar.e();
            eVar.i();
            cVarRemove.a();
        } catch (Throwable th) {
            eVar.i();
            throw th;
        }
    }

    public void addClusterManager(String str) {
        p056d8.c<MarkerBuilder> cVar = new p056d8.c<>(this.context, this.googleMap, this.markerManager);
        initializeRenderer(cVar);
        this.clusterManagerIdToManager.put(str, cVar);
    }

    public void addClusterManagers(@NonNull List<PlatformClusterManager> list) {
        Iterator<PlatformClusterManager> it = list.iterator();
        while (it.hasNext()) {
            addClusterManager(it.next().getIdentifier());
        }
    }

    public void addItem(MarkerBuilder markerBuilder) {
        p056d8.c<MarkerBuilder> cVar = this.clusterManagerIdToManager.get(markerBuilder.clusterManagerId());
        if (cVar != null) {
            p072e8.e eVar = cVar.f26564d;
            eVar.h();
            try {
                eVar.f26828b.d(markerBuilder);
                eVar.i();
                cVar.a();
            } catch (Throwable th) {
                eVar.i();
                throw th;
            }
        }
    }

    public void addItems(String str, @NonNull List<MarkerBuilder> list) {
        p056d8.c<MarkerBuilder> cVar = this.clusterManagerIdToManager.get(str);
        if (cVar != null) {
            p072e8.e eVar = cVar.f26564d;
            eVar.h();
            try {
                eVar.f26828b.c(list);
                eVar.i();
                cVar.a();
            } catch (Throwable th) {
                eVar.i();
                throw th;
            }
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @NonNull
    public Set<? extends p056d8.a<MarkerBuilder>> getClustersWithClusterManagerId(String str) {
        p056d8.c<MarkerBuilder> cVar = this.clusterManagerIdToManager.get(str);
        if (cVar == null) {
            throw new FlutterError("Invalid clusterManagerId", B.l.k("getClusters called with invalid clusterManagerId:", str), null);
        }
        return cVar.f26564d.f26828b.b(this.googleMap.c().f19441b);
    }

    public void init(C0977c c0977c, p103g8.b bVar) {
        this.markerManager = bVar;
        this.googleMap = c0977c;
    }

    @Override // O5.C0977c.InterfaceC0073c
    public void onCameraIdle() {
        Iterator<Map.Entry<String, p056d8.c<MarkerBuilder>>> it = this.clusterManagerIdToManager.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().onCameraIdle();
        }
    }

    @Override // d8.c.b
    public boolean onClusterClick(p056d8.a<MarkerBuilder> aVar) {
        if (aVar.g() > 0) {
            this.flutterApi.onClusterTap(Convert.clusterToPigeon(((MarkerBuilder[]) aVar.b().toArray(new MarkerBuilder[0]))[0].clusterManagerId(), aVar), new b(0));
        }
        return false;
    }

    public void onClusterItemRendered(@NonNull MarkerBuilder markerBuilder, @NonNull C1029q c1029q) {
        OnClusterItemRendered<MarkerBuilder> onClusterItemRendered = this.clusterItemRenderedListener;
        if (onClusterItemRendered != null) {
            onClusterItemRendered.onClusterItemRendered(markerBuilder, c1029q);
        }
    }

    public void removeClusterManagers(@NonNull List<String> list) {
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            removeClusterManager(it.next());
        }
    }

    public void removeItem(MarkerBuilder markerBuilder) {
        p056d8.c<MarkerBuilder> cVar = this.clusterManagerIdToManager.get(markerBuilder.clusterManagerId());
        if (cVar != null) {
            p072e8.e eVar = cVar.f26564d;
            eVar.h();
            try {
                eVar.f26828b.a(markerBuilder);
                eVar.i();
                cVar.a();
            } catch (Throwable th) {
                eVar.i();
                throw th;
            }
        }
    }

    public void removeItems(String str, @NonNull List<MarkerBuilder> list) {
        p056d8.c<MarkerBuilder> cVar = this.clusterManagerIdToManager.get(str);
        if (cVar != null) {
            p072e8.e eVar = cVar.f26564d;
            eVar.h();
            try {
                eVar.f26828b.f(list);
                eVar.i();
                cVar.a();
            } catch (Throwable th) {
                eVar.i();
                throw th;
            }
        }
    }

    public void setClusterItemClickListener(d8.c.e<MarkerBuilder> eVar) {
        this.clusterItemClickListener = eVar;
        initListenersForClusterManagers();
    }

    public void setClusterItemInfoWindowClickListener(d8.c.f<MarkerBuilder> fVar) {
        this.clusterItemInfoWindowClickListener = fVar;
        initListenersForClusterManagers();
    }

    public void setClusterItemRenderedListener(OnClusterItemRendered<MarkerBuilder> onClusterItemRendered) {
        this.clusterItemRenderedListener = onClusterItemRendered;
    }
}
