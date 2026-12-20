package com.google.maps.android.ktx.utils.heatmaps;

import aa.k;
import com.google.android.gms.maps.model.LatLng;
import com.google.maps.android.heatmaps.Gradient;
import com.google.maps.android.heatmaps.HeatmapTileProvider;
import com.google.maps.android.heatmaps.WeightedLatLng;
import java.util.Collection;

/* loaded from: classes2.dex */
public final class HeatmapKt {
    public static final HeatmapTileProvider heatmapTileProviderWithData(Collection<LatLng> collection, int i10, Gradient gradient, double d10, double d11) {
        k.f(collection, "latLngs");
        k.f(gradient, "gradient");
        HeatmapTileProvider build = new HeatmapTileProvider.Builder().data(collection).radius(i10).gradient(gradient).opacity(d10).maxIntensity(d11).build();
        k.e(build, "Builder()\n        .data(…tensity)\n        .build()");
        return build;
    }

    public static /* synthetic */ HeatmapTileProvider heatmapTileProviderWithData$default(Collection collection, int i10, Gradient gradient, double d10, double d11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 20;
        }
        if ((i11 & 4) != 0) {
            gradient = HeatmapTileProvider.DEFAULT_GRADIENT;
            k.e(gradient, "DEFAULT_GRADIENT");
        }
        if ((i11 & 8) != 0) {
            d10 = 0.7d;
        }
        if ((i11 & 16) != 0) {
            d11 = 0.0d;
        }
        k.f(collection, "latLngs");
        k.f(gradient, "gradient");
        HeatmapTileProvider build = new HeatmapTileProvider.Builder().data(collection).radius(i10).gradient(gradient).opacity(d10).maxIntensity(d11).build();
        k.e(build, "Builder()\n        .data(…tensity)\n        .build()");
        return build;
    }

    public static final HeatmapTileProvider heatmapTileProviderWithWeightedData(Collection<? extends WeightedLatLng> collection, int i10, Gradient gradient, double d10, double d11) {
        k.f(collection, "latLngs");
        k.f(gradient, "gradient");
        HeatmapTileProvider build = new HeatmapTileProvider.Builder().weightedData(collection).radius(i10).gradient(gradient).opacity(d10).maxIntensity(d11).build();
        k.e(build, "Builder()\n        .weigh…tensity)\n        .build()");
        return build;
    }

    public static /* synthetic */ HeatmapTileProvider heatmapTileProviderWithWeightedData$default(Collection collection, int i10, Gradient gradient, double d10, double d11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 20;
        }
        if ((i11 & 4) != 0) {
            gradient = HeatmapTileProvider.DEFAULT_GRADIENT;
            k.e(gradient, "DEFAULT_GRADIENT");
        }
        if ((i11 & 8) != 0) {
            d10 = 0.7d;
        }
        if ((i11 & 16) != 0) {
            d11 = 0.0d;
        }
        k.f(collection, "latLngs");
        k.f(gradient, "gradient");
        HeatmapTileProvider build = new HeatmapTileProvider.Builder().weightedData(collection).radius(i10).gradient(gradient).opacity(d10).maxIntensity(d11).build();
        k.e(build, "Builder()\n        .weigh…tensity)\n        .build()");
        return build;
    }

    public static final WeightedLatLng toWeightedLatLng(LatLng latLng, double d10) {
        k.f(latLng, "<this>");
        return new WeightedLatLng(latLng, d10);
    }

    public static /* synthetic */ WeightedLatLng toWeightedLatLng$default(LatLng latLng, double d10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            d10 = 1.0d;
        }
        k.f(latLng, "<this>");
        return new WeightedLatLng(latLng, d10);
    }
}
