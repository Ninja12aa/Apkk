package io.flutter.plugins.googlemaps;

import java.util.List;

/* loaded from: classes.dex */
public class HeatmapBuilder implements HeatmapOptionsSink {
    private final C3.c heatmapOptions;

    public HeatmapBuilder() {
        C3.c cVar = new C3.c();
        cVar.f870b = 20;
        cVar.f871c = C3.e.f876l;
        cVar.f872d = 0.7d;
        this.heatmapOptions = cVar;
    }

    public C3.e build() {
        C3.c cVar = this.heatmapOptions;
        if (cVar.f869a == null || !(!r1.isEmpty())) {
            throw new IllegalArgumentException("No input data: you must use either .data or .weightedData before building.");
        }
        C3.e eVar = new C3.e();
        List list = cVar.f869a;
        kotlin.jvm.internal.l.c(list);
        eVar.f877b = list;
        int i5 = cVar.f870b;
        eVar.f878c = i5;
        eVar.f879d = cVar.f871c;
        eVar.f880e = cVar.f872d;
        eVar.f881f = cVar.f873e;
        eVar.j = P2.h.a(i5, i5 / 3.0d);
        eVar.b(eVar.f879d);
        eVar.c(eVar.f877b);
        return eVar;
    }

    @Override // io.flutter.plugins.googlemaps.HeatmapOptionsSink
    public void setGradient(C3.b gradient) {
        C3.c cVar = this.heatmapOptions;
        cVar.getClass();
        kotlin.jvm.internal.l.f(gradient, "gradient");
        cVar.f871c = gradient;
    }

    @Override // io.flutter.plugins.googlemaps.HeatmapOptionsSink
    public void setMaxIntensity(double d4) {
        this.heatmapOptions.f873e = d4;
    }

    @Override // io.flutter.plugins.googlemaps.HeatmapOptionsSink
    public void setOpacity(double d4) {
        this.heatmapOptions.f872d = d4;
        if (0.0d > d4 || d4 > 1.0d) {
            throw new IllegalArgumentException("Opacity must be in range [0, 1]");
        }
    }

    @Override // io.flutter.plugins.googlemaps.HeatmapOptionsSink
    public void setRadius(int i5) {
        this.heatmapOptions.f870b = i5;
        if (10 > i5 || i5 >= 51) {
            throw new IllegalArgumentException("Radius not within bounds.");
        }
    }

    @Override // io.flutter.plugins.googlemaps.HeatmapOptionsSink
    public void setWeightedData(List<C3.f> weightedData) {
        C3.c cVar = this.heatmapOptions;
        cVar.getClass();
        kotlin.jvm.internal.l.f(weightedData, "weightedData");
        cVar.f869a = weightedData;
        if (!(!weightedData.isEmpty())) {
            throw new IllegalArgumentException("No input points.");
        }
    }
}
