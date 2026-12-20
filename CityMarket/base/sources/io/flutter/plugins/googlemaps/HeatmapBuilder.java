package io.flutter.plugins.googlemaps;

import androidx.annotation.NonNull;
import java.util.List;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public class HeatmapBuilder implements HeatmapOptionsSink {

    @NonNull
    private final i8.b.a heatmapOptions = new i8.b.a();

    public p135i8.b build() {
        i8.b.a aVar = this.heatmapOptions;
        List list = aVar.f28798a;
        if (list == null || !(!list.isEmpty())) {
            throw new IllegalArgumentException("No input data: you must use either .data or .weightedData before building.");
        }
        return new p135i8.b(aVar, null);
    }

    @Override // io.flutter.plugins.googlemaps.HeatmapOptionsSink
    public void setGradient(@NonNull p135i8.a gradient) {
        i8.b.a aVar = this.heatmapOptions;
        aVar.getClass();
        Intrinsics.checkNotNullParameter(gradient, "gradient");
        aVar.f28800c = gradient;
    }

    @Override // io.flutter.plugins.googlemaps.HeatmapOptionsSink
    public void setMaxIntensity(double d10) {
        this.heatmapOptions.f28802e = d10;
    }

    @Override // io.flutter.plugins.googlemaps.HeatmapOptionsSink
    public void setOpacity(double d10) {
        this.heatmapOptions.f28801d = d10;
        if (0.0d > d10 || d10 > 1.0d) {
            throw new IllegalArgumentException("Opacity must be in range [0, 1]");
        }
    }

    @Override // io.flutter.plugins.googlemaps.HeatmapOptionsSink
    public void setRadius(int i10) {
        this.heatmapOptions.f28799b = i10;
        if (10 > i10 || i10 >= 51) {
            throw new IllegalArgumentException("Radius not within bounds.");
        }
    }

    @Override // io.flutter.plugins.googlemaps.HeatmapOptionsSink
    public void setWeightedData(@NonNull List<p135i8.c> weightedData) {
        i8.b.a aVar = this.heatmapOptions;
        aVar.getClass();
        Intrinsics.checkNotNullParameter(weightedData, "weightedData");
        aVar.f28798a = weightedData;
        if (weightedData == null || !(!weightedData.isEmpty())) {
            throw new IllegalArgumentException("No input points.");
        }
    }
}
