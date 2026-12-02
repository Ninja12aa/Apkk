package com.easytrip.user.core.models.myroute.calculateroute;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CalculateRouteDataInside.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/easytrip/user/core/models/myroute/calculateroute/CalculateRouteDataInside;", "", "casetas", "Lcom/easytrip/user/core/models/myroute/calculateroute/CasetasObject;", "routes", "", "Lcom/easytrip/user/core/models/myroute/calculateroute/RoutesObject;", "(Lcom/easytrip/user/core/models/myroute/calculateroute/CasetasObject;Ljava/util/List;)V", "getCasetas", "()Lcom/easytrip/user/core/models/myroute/calculateroute/CasetasObject;", "getRoutes", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class CalculateRouteDataInside {

    @SerializedName("casetas")
    private final CasetasObject casetas;

    @SerializedName("routes")
    private final List<RoutesObject> routes;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CalculateRouteDataInside copy$default(CalculateRouteDataInside calculateRouteDataInside, CasetasObject casetasObject, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            casetasObject = calculateRouteDataInside.casetas;
        }
        if ((i & 2) != 0) {
            list = calculateRouteDataInside.routes;
        }
        return calculateRouteDataInside.copy(casetasObject, list);
    }

    /* renamed from: component1, reason: from getter */
    public final CasetasObject getCasetas() {
        return this.casetas;
    }

    public final List<RoutesObject> component2() {
        return this.routes;
    }

    public final CalculateRouteDataInside copy(CasetasObject casetas, List<RoutesObject> routes) {
        return new CalculateRouteDataInside(casetas, routes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CalculateRouteDataInside)) {
            return false;
        }
        CalculateRouteDataInside calculateRouteDataInside = (CalculateRouteDataInside) other;
        return Intrinsics.areEqual(this.casetas, calculateRouteDataInside.casetas) && Intrinsics.areEqual(this.routes, calculateRouteDataInside.routes);
    }

    public int hashCode() {
        CasetasObject casetasObject = this.casetas;
        int hashCode = (casetasObject == null ? 0 : casetasObject.hashCode()) * 31;
        List<RoutesObject> list = this.routes;
        return hashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "CalculateRouteDataInside(casetas=" + this.casetas + ", routes=" + this.routes + ")";
    }

    public CalculateRouteDataInside(CasetasObject casetasObject, List<RoutesObject> list) {
        this.casetas = casetasObject;
        this.routes = list;
    }

    public final CasetasObject getCasetas() {
        return this.casetas;
    }

    public final List<RoutesObject> getRoutes() {
        return this.routes;
    }
}
