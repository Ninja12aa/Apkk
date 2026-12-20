package io.flutter.plugins.googlemaps;

import android.content.Context;
import androidx.annotation.NonNull;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.platform.PlatformView;
import io.flutter.plugin.platform.PlatformViewFactory;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public class GoogleMapFactory extends PlatformViewFactory {
    private final BinaryMessenger binaryMessenger;
    private final GoogleMapInitializer googleMapInitializer;
    private final LifecycleProvider lifecycleProvider;

    public GoogleMapFactory(BinaryMessenger binaryMessenger, Context context, LifecycleProvider lifecycleProvider) {
        super(MapsApi.INSTANCE.getCodec());
        this.binaryMessenger = binaryMessenger;
        this.lifecycleProvider = lifecycleProvider;
        this.googleMapInitializer = new GoogleMapInitializer(context, binaryMessenger);
    }

    @Override // io.flutter.plugin.platform.PlatformViewFactory
    @NonNull
    public PlatformView create(@NonNull Context context, int i10, Object obj) {
        PlatformMapViewCreationParams platformMapViewCreationParams = (PlatformMapViewCreationParams) obj;
        Objects.requireNonNull(platformMapViewCreationParams);
        GoogleMapBuilder googleMapBuilder = new GoogleMapBuilder();
        PlatformMapConfiguration mapConfiguration = platformMapViewCreationParams.getMapConfiguration();
        Convert.interpretMapConfiguration(mapConfiguration, googleMapBuilder);
        googleMapBuilder.setInitialCameraPosition(Convert.cameraPositionFromPigeon(platformMapViewCreationParams.getInitialCameraPosition()));
        googleMapBuilder.setInitialClusterManagers(platformMapViewCreationParams.getInitialClusterManagers());
        googleMapBuilder.setInitialMarkers(platformMapViewCreationParams.getInitialMarkers());
        googleMapBuilder.setInitialPolygons(platformMapViewCreationParams.getInitialPolygons());
        googleMapBuilder.setInitialPolylines(platformMapViewCreationParams.getInitialPolylines());
        googleMapBuilder.setInitialCircles(platformMapViewCreationParams.getInitialCircles());
        googleMapBuilder.setInitialHeatmaps(platformMapViewCreationParams.getInitialHeatmaps());
        googleMapBuilder.setInitialTileOverlays(platformMapViewCreationParams.getInitialTileOverlays());
        googleMapBuilder.setInitialGroundOverlays(platformMapViewCreationParams.getInitialGroundOverlays());
        String mapId = mapConfiguration.getMapId();
        if (mapId != null && !mapId.isEmpty()) {
            googleMapBuilder.setMapId(mapId);
        }
        return googleMapBuilder.build(i10, context, this.binaryMessenger, this.lifecycleProvider, mapConfiguration.getMarkerType());
    }
}
