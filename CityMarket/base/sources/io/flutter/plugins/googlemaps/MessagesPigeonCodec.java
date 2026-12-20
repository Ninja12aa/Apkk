package io.flutter.plugins.googlemaps;

import com.medallia.digital.mobilesdk.S0;
import io.flutter.plugin.common.StandardMessageCodec;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Messages.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0005\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0012\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0014J\u001a\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005H\u0014¨\u0006\u000f"}, d2 = {"Lio/flutter/plugins/googlemaps/MessagesPigeonCodec;", "Lio/flutter/plugin/common/StandardMessageCodec;", "<init>", "()V", "readValueOfType", "", S0.f24292a, "", "buffer", "Ljava/nio/ByteBuffer;", "writeValue", "", "stream", "Ljava/io/ByteArrayOutputStream;", "value", "google_maps_flutter_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
class MessagesPigeonCodec extends StandardMessageCodec {
    @Override // io.flutter.plugin.common.StandardMessageCodec
    @Nullable
    public Object readValueOfType(byte type, @NotNull ByteBuffer buffer) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        if (type == -127) {
            Long l9 = (Long) readValue(buffer);
            if (l9 != null) {
                return PlatformMapType.INSTANCE.ofRaw((int) l9.longValue());
            }
            return null;
        }
        if (type == -126) {
            Long l10 = (Long) readValue(buffer);
            if (l10 != null) {
                return PlatformRendererType.INSTANCE.ofRaw((int) l10.longValue());
            }
            return null;
        }
        if (type == -125) {
            Long l11 = (Long) readValue(buffer);
            if (l11 != null) {
                return PlatformMarkerCollisionBehavior.INSTANCE.ofRaw((int) l11.longValue());
            }
            return null;
        }
        if (type == -124) {
            Long l12 = (Long) readValue(buffer);
            if (l12 != null) {
                return PlatformJointType.INSTANCE.ofRaw((int) l12.longValue());
            }
            return null;
        }
        if (type == -123) {
            Long l13 = (Long) readValue(buffer);
            if (l13 != null) {
                return PlatformCapType.INSTANCE.ofRaw((int) l13.longValue());
            }
            return null;
        }
        if (type == -122) {
            Long l14 = (Long) readValue(buffer);
            if (l14 != null) {
                return PlatformPatternItemType.INSTANCE.ofRaw((int) l14.longValue());
            }
            return null;
        }
        if (type == -121) {
            Long l15 = (Long) readValue(buffer);
            if (l15 != null) {
                return PlatformMarkerType.INSTANCE.ofRaw((int) l15.longValue());
            }
            return null;
        }
        if (type == -120) {
            Long l16 = (Long) readValue(buffer);
            if (l16 != null) {
                return PlatformMapBitmapScaling.INSTANCE.ofRaw((int) l16.longValue());
            }
            return null;
        }
        if (type == -119) {
            Object value = readValue(buffer);
            List<? extends Object> list = value instanceof List ? (List) value : null;
            if (list != null) {
                return PlatformCameraPosition.INSTANCE.fromList(list);
            }
            return null;
        }
        if (type == -118) {
            Object value2 = readValue(buffer);
            List<? extends Object> list2 = value2 instanceof List ? (List) value2 : null;
            if (list2 != null) {
                return PlatformCameraUpdate.INSTANCE.fromList(list2);
            }
            return null;
        }
        if (type == -117) {
            Object value3 = readValue(buffer);
            List<? extends Object> list3 = value3 instanceof List ? (List) value3 : null;
            if (list3 != null) {
                return PlatformCameraUpdateNewCameraPosition.INSTANCE.fromList(list3);
            }
            return null;
        }
        if (type == -116) {
            Object value4 = readValue(buffer);
            List<? extends Object> list4 = value4 instanceof List ? (List) value4 : null;
            if (list4 != null) {
                return PlatformCameraUpdateNewLatLng.INSTANCE.fromList(list4);
            }
            return null;
        }
        if (type == -115) {
            Object value5 = readValue(buffer);
            List<? extends Object> list5 = value5 instanceof List ? (List) value5 : null;
            if (list5 != null) {
                return PlatformCameraUpdateNewLatLngBounds.INSTANCE.fromList(list5);
            }
            return null;
        }
        if (type == -114) {
            Object value6 = readValue(buffer);
            List<? extends Object> list6 = value6 instanceof List ? (List) value6 : null;
            if (list6 != null) {
                return PlatformCameraUpdateNewLatLngZoom.INSTANCE.fromList(list6);
            }
            return null;
        }
        if (type == -113) {
            Object value7 = readValue(buffer);
            List<? extends Object> list7 = value7 instanceof List ? (List) value7 : null;
            if (list7 != null) {
                return PlatformCameraUpdateScrollBy.INSTANCE.fromList(list7);
            }
            return null;
        }
        if (type == -112) {
            Object value8 = readValue(buffer);
            List<? extends Object> list8 = value8 instanceof List ? (List) value8 : null;
            if (list8 != null) {
                return PlatformCameraUpdateZoomBy.INSTANCE.fromList(list8);
            }
            return null;
        }
        if (type == -111) {
            Object value9 = readValue(buffer);
            List<? extends Object> list9 = value9 instanceof List ? (List) value9 : null;
            if (list9 != null) {
                return PlatformCameraUpdateZoom.INSTANCE.fromList(list9);
            }
            return null;
        }
        if (type == -110) {
            Object value10 = readValue(buffer);
            List<? extends Object> list10 = value10 instanceof List ? (List) value10 : null;
            if (list10 != null) {
                return PlatformCameraUpdateZoomTo.INSTANCE.fromList(list10);
            }
            return null;
        }
        if (type == -109) {
            Object value11 = readValue(buffer);
            List<? extends Object> list11 = value11 instanceof List ? (List) value11 : null;
            if (list11 != null) {
                return PlatformCircle.INSTANCE.fromList(list11);
            }
            return null;
        }
        if (type == -108) {
            Object value12 = readValue(buffer);
            List<? extends Object> list12 = value12 instanceof List ? (List) value12 : null;
            if (list12 != null) {
                return PlatformHeatmap.INSTANCE.fromList(list12);
            }
            return null;
        }
        if (type == -107) {
            Object value13 = readValue(buffer);
            List<? extends Object> list13 = value13 instanceof List ? (List) value13 : null;
            if (list13 != null) {
                return PlatformHeatmapGradient.INSTANCE.fromList(list13);
            }
            return null;
        }
        if (type == -106) {
            Object value14 = readValue(buffer);
            List<? extends Object> list14 = value14 instanceof List ? (List) value14 : null;
            if (list14 != null) {
                return PlatformWeightedLatLng.INSTANCE.fromList(list14);
            }
            return null;
        }
        if (type == -105) {
            Object value15 = readValue(buffer);
            List<? extends Object> list15 = value15 instanceof List ? (List) value15 : null;
            if (list15 != null) {
                return PlatformClusterManager.INSTANCE.fromList(list15);
            }
            return null;
        }
        if (type == -104) {
            Object value16 = readValue(buffer);
            List<? extends Object> list16 = value16 instanceof List ? (List) value16 : null;
            if (list16 != null) {
                return PlatformDoublePair.INSTANCE.fromList(list16);
            }
            return null;
        }
        if (type == -103) {
            Object value17 = readValue(buffer);
            List<? extends Object> list17 = value17 instanceof List ? (List) value17 : null;
            if (list17 != null) {
                return PlatformColor.INSTANCE.fromList(list17);
            }
            return null;
        }
        if (type == -102) {
            Object value18 = readValue(buffer);
            List<? extends Object> list18 = value18 instanceof List ? (List) value18 : null;
            if (list18 != null) {
                return PlatformInfoWindow.INSTANCE.fromList(list18);
            }
            return null;
        }
        if (type == -101) {
            Object value19 = readValue(buffer);
            List<? extends Object> list19 = value19 instanceof List ? (List) value19 : null;
            if (list19 != null) {
                return PlatformMarker.INSTANCE.fromList(list19);
            }
            return null;
        }
        if (type == -100) {
            Object value20 = readValue(buffer);
            List<? extends Object> list20 = value20 instanceof List ? (List) value20 : null;
            if (list20 != null) {
                return PlatformPolygon.INSTANCE.fromList(list20);
            }
            return null;
        }
        if (type == -99) {
            Object value21 = readValue(buffer);
            List<? extends Object> list21 = value21 instanceof List ? (List) value21 : null;
            if (list21 != null) {
                return PlatformPolyline.INSTANCE.fromList(list21);
            }
            return null;
        }
        if (type == -98) {
            Object value22 = readValue(buffer);
            List<? extends Object> list22 = value22 instanceof List ? (List) value22 : null;
            if (list22 != null) {
                return PlatformCap.INSTANCE.fromList(list22);
            }
            return null;
        }
        if (type == -97) {
            Object value23 = readValue(buffer);
            List<? extends Object> list23 = value23 instanceof List ? (List) value23 : null;
            if (list23 != null) {
                return PlatformPatternItem.INSTANCE.fromList(list23);
            }
            return null;
        }
        if (type == -96) {
            Object value24 = readValue(buffer);
            List<? extends Object> list24 = value24 instanceof List ? (List) value24 : null;
            if (list24 != null) {
                return PlatformTile.INSTANCE.fromList(list24);
            }
            return null;
        }
        if (type == -95) {
            Object value25 = readValue(buffer);
            List<? extends Object> list25 = value25 instanceof List ? (List) value25 : null;
            if (list25 != null) {
                return PlatformTileOverlay.INSTANCE.fromList(list25);
            }
            return null;
        }
        if (type == -94) {
            Object value26 = readValue(buffer);
            List<? extends Object> list26 = value26 instanceof List ? (List) value26 : null;
            if (list26 != null) {
                return PlatformEdgeInsets.INSTANCE.fromList(list26);
            }
            return null;
        }
        if (type == -93) {
            Object value27 = readValue(buffer);
            List<? extends Object> list27 = value27 instanceof List ? (List) value27 : null;
            if (list27 != null) {
                return PlatformLatLng.INSTANCE.fromList(list27);
            }
            return null;
        }
        if (type == -92) {
            Object value28 = readValue(buffer);
            List<? extends Object> list28 = value28 instanceof List ? (List) value28 : null;
            if (list28 != null) {
                return PlatformLatLngBounds.INSTANCE.fromList(list28);
            }
            return null;
        }
        if (type == -91) {
            Object value29 = readValue(buffer);
            List<? extends Object> list29 = value29 instanceof List ? (List) value29 : null;
            if (list29 != null) {
                return PlatformCluster.INSTANCE.fromList(list29);
            }
            return null;
        }
        if (type == -90) {
            Object value30 = readValue(buffer);
            List<? extends Object> list30 = value30 instanceof List ? (List) value30 : null;
            if (list30 != null) {
                return PlatformGroundOverlay.INSTANCE.fromList(list30);
            }
            return null;
        }
        if (type == -89) {
            Object value31 = readValue(buffer);
            List<? extends Object> list31 = value31 instanceof List ? (List) value31 : null;
            if (list31 != null) {
                return PlatformCameraTargetBounds.INSTANCE.fromList(list31);
            }
            return null;
        }
        if (type == -88) {
            Object value32 = readValue(buffer);
            List<? extends Object> list32 = value32 instanceof List ? (List) value32 : null;
            if (list32 != null) {
                return PlatformMapViewCreationParams.INSTANCE.fromList(list32);
            }
            return null;
        }
        if (type == -87) {
            Object value33 = readValue(buffer);
            List<? extends Object> list33 = value33 instanceof List ? (List) value33 : null;
            if (list33 != null) {
                return PlatformMapConfiguration.INSTANCE.fromList(list33);
            }
            return null;
        }
        if (type == -86) {
            Object value34 = readValue(buffer);
            List<? extends Object> list34 = value34 instanceof List ? (List) value34 : null;
            if (list34 != null) {
                return PlatformPoint.INSTANCE.fromList(list34);
            }
            return null;
        }
        if (type == -85) {
            Object value35 = readValue(buffer);
            List<? extends Object> list35 = value35 instanceof List ? (List) value35 : null;
            if (list35 != null) {
                return PlatformTileLayer.INSTANCE.fromList(list35);
            }
            return null;
        }
        if (type == -84) {
            Object value36 = readValue(buffer);
            List<? extends Object> list36 = value36 instanceof List ? (List) value36 : null;
            if (list36 != null) {
                return PlatformZoomRange.INSTANCE.fromList(list36);
            }
            return null;
        }
        if (type == -83) {
            Object value37 = readValue(buffer);
            List<? extends Object> list37 = value37 instanceof List ? (List) value37 : null;
            if (list37 != null) {
                return PlatformBitmap.INSTANCE.fromList(list37);
            }
            return null;
        }
        if (type == -82) {
            Object value38 = readValue(buffer);
            List<? extends Object> list38 = value38 instanceof List ? (List) value38 : null;
            if (list38 != null) {
                return PlatformBitmapDefaultMarker.INSTANCE.fromList(list38);
            }
            return null;
        }
        if (type == -81) {
            Object value39 = readValue(buffer);
            List<? extends Object> list39 = value39 instanceof List ? (List) value39 : null;
            if (list39 != null) {
                return PlatformBitmapBytes.INSTANCE.fromList(list39);
            }
            return null;
        }
        if (type == -80) {
            Object value40 = readValue(buffer);
            List<? extends Object> list40 = value40 instanceof List ? (List) value40 : null;
            if (list40 != null) {
                return PlatformBitmapAsset.INSTANCE.fromList(list40);
            }
            return null;
        }
        if (type == -79) {
            Object value41 = readValue(buffer);
            List<? extends Object> list41 = value41 instanceof List ? (List) value41 : null;
            if (list41 != null) {
                return PlatformBitmapAssetImage.INSTANCE.fromList(list41);
            }
            return null;
        }
        if (type == -78) {
            Object value42 = readValue(buffer);
            List<? extends Object> list42 = value42 instanceof List ? (List) value42 : null;
            if (list42 != null) {
                return PlatformBitmapAssetMap.INSTANCE.fromList(list42);
            }
            return null;
        }
        if (type == -77) {
            Object value43 = readValue(buffer);
            List<? extends Object> list43 = value43 instanceof List ? (List) value43 : null;
            if (list43 != null) {
                return PlatformBitmapBytesMap.INSTANCE.fromList(list43);
            }
            return null;
        }
        if (type != -76) {
            return super.readValueOfType(type, buffer);
        }
        Object value44 = readValue(buffer);
        List<? extends Object> list44 = value44 instanceof List ? (List) value44 : null;
        if (list44 != null) {
            return PlatformBitmapPinConfig.INSTANCE.fromList(list44);
        }
        return null;
    }

    @Override // io.flutter.plugin.common.StandardMessageCodec
    public void writeValue(@NotNull ByteArrayOutputStream stream, @Nullable Object value) {
        Intrinsics.checkNotNullParameter(stream, "stream");
        if (value instanceof PlatformMapType) {
            stream.write(129);
            writeValue(stream, Long.valueOf(((PlatformMapType) value).getRaw()));
            return;
        }
        if (value instanceof PlatformRendererType) {
            stream.write(130);
            writeValue(stream, Long.valueOf(((PlatformRendererType) value).getRaw()));
            return;
        }
        if (value instanceof PlatformMarkerCollisionBehavior) {
            stream.write(131);
            writeValue(stream, Long.valueOf(((PlatformMarkerCollisionBehavior) value).getRaw()));
            return;
        }
        if (value instanceof PlatformJointType) {
            stream.write(132);
            writeValue(stream, Long.valueOf(((PlatformJointType) value).getRaw()));
            return;
        }
        if (value instanceof PlatformCapType) {
            stream.write(133);
            writeValue(stream, Long.valueOf(((PlatformCapType) value).getRaw()));
            return;
        }
        if (value instanceof PlatformPatternItemType) {
            stream.write(134);
            writeValue(stream, Long.valueOf(((PlatformPatternItemType) value).getRaw()));
            return;
        }
        if (value instanceof PlatformMarkerType) {
            stream.write(135);
            writeValue(stream, Long.valueOf(((PlatformMarkerType) value).getRaw()));
            return;
        }
        if (value instanceof PlatformMapBitmapScaling) {
            stream.write(136);
            writeValue(stream, Long.valueOf(((PlatformMapBitmapScaling) value).getRaw()));
            return;
        }
        if (value instanceof PlatformCameraPosition) {
            stream.write(137);
            writeValue(stream, ((PlatformCameraPosition) value).toList());
            return;
        }
        if (value instanceof PlatformCameraUpdate) {
            stream.write(138);
            writeValue(stream, ((PlatformCameraUpdate) value).toList());
            return;
        }
        if (value instanceof PlatformCameraUpdateNewCameraPosition) {
            stream.write(139);
            writeValue(stream, ((PlatformCameraUpdateNewCameraPosition) value).toList());
            return;
        }
        if (value instanceof PlatformCameraUpdateNewLatLng) {
            stream.write(140);
            writeValue(stream, ((PlatformCameraUpdateNewLatLng) value).toList());
            return;
        }
        if (value instanceof PlatformCameraUpdateNewLatLngBounds) {
            stream.write(141);
            writeValue(stream, ((PlatformCameraUpdateNewLatLngBounds) value).toList());
            return;
        }
        if (value instanceof PlatformCameraUpdateNewLatLngZoom) {
            stream.write(142);
            writeValue(stream, ((PlatformCameraUpdateNewLatLngZoom) value).toList());
            return;
        }
        if (value instanceof PlatformCameraUpdateScrollBy) {
            stream.write(143);
            writeValue(stream, ((PlatformCameraUpdateScrollBy) value).toList());
            return;
        }
        if (value instanceof PlatformCameraUpdateZoomBy) {
            stream.write(144);
            writeValue(stream, ((PlatformCameraUpdateZoomBy) value).toList());
            return;
        }
        if (value instanceof PlatformCameraUpdateZoom) {
            stream.write(145);
            writeValue(stream, ((PlatformCameraUpdateZoom) value).toList());
            return;
        }
        if (value instanceof PlatformCameraUpdateZoomTo) {
            stream.write(146);
            writeValue(stream, ((PlatformCameraUpdateZoomTo) value).toList());
            return;
        }
        if (value instanceof PlatformCircle) {
            stream.write(147);
            writeValue(stream, ((PlatformCircle) value).toList());
            return;
        }
        if (value instanceof PlatformHeatmap) {
            stream.write(148);
            writeValue(stream, ((PlatformHeatmap) value).toList());
            return;
        }
        if (value instanceof PlatformHeatmapGradient) {
            stream.write(149);
            writeValue(stream, ((PlatformHeatmapGradient) value).toList());
            return;
        }
        if (value instanceof PlatformWeightedLatLng) {
            stream.write(150);
            writeValue(stream, ((PlatformWeightedLatLng) value).toList());
            return;
        }
        if (value instanceof PlatformClusterManager) {
            stream.write(151);
            writeValue(stream, ((PlatformClusterManager) value).toList());
            return;
        }
        if (value instanceof PlatformDoublePair) {
            stream.write(152);
            writeValue(stream, ((PlatformDoublePair) value).toList());
            return;
        }
        if (value instanceof PlatformColor) {
            stream.write(153);
            writeValue(stream, ((PlatformColor) value).toList());
            return;
        }
        if (value instanceof PlatformInfoWindow) {
            stream.write(154);
            writeValue(stream, ((PlatformInfoWindow) value).toList());
            return;
        }
        if (value instanceof PlatformMarker) {
            stream.write(155);
            writeValue(stream, ((PlatformMarker) value).toList());
            return;
        }
        if (value instanceof PlatformPolygon) {
            stream.write(156);
            writeValue(stream, ((PlatformPolygon) value).toList());
            return;
        }
        if (value instanceof PlatformPolyline) {
            stream.write(157);
            writeValue(stream, ((PlatformPolyline) value).toList());
            return;
        }
        if (value instanceof PlatformCap) {
            stream.write(158);
            writeValue(stream, ((PlatformCap) value).toList());
            return;
        }
        if (value instanceof PlatformPatternItem) {
            stream.write(159);
            writeValue(stream, ((PlatformPatternItem) value).toList());
            return;
        }
        if (value instanceof PlatformTile) {
            stream.write(160);
            writeValue(stream, ((PlatformTile) value).toList());
            return;
        }
        if (value instanceof PlatformTileOverlay) {
            stream.write(161);
            writeValue(stream, ((PlatformTileOverlay) value).toList());
            return;
        }
        if (value instanceof PlatformEdgeInsets) {
            stream.write(162);
            writeValue(stream, ((PlatformEdgeInsets) value).toList());
            return;
        }
        if (value instanceof PlatformLatLng) {
            stream.write(163);
            writeValue(stream, ((PlatformLatLng) value).toList());
            return;
        }
        if (value instanceof PlatformLatLngBounds) {
            stream.write(164);
            writeValue(stream, ((PlatformLatLngBounds) value).toList());
            return;
        }
        if (value instanceof PlatformCluster) {
            stream.write(165);
            writeValue(stream, ((PlatformCluster) value).toList());
            return;
        }
        if (value instanceof PlatformGroundOverlay) {
            stream.write(166);
            writeValue(stream, ((PlatformGroundOverlay) value).toList());
            return;
        }
        if (value instanceof PlatformCameraTargetBounds) {
            stream.write(167);
            writeValue(stream, ((PlatformCameraTargetBounds) value).toList());
            return;
        }
        if (value instanceof PlatformMapViewCreationParams) {
            stream.write(168);
            writeValue(stream, ((PlatformMapViewCreationParams) value).toList());
            return;
        }
        if (value instanceof PlatformMapConfiguration) {
            stream.write(169);
            writeValue(stream, ((PlatformMapConfiguration) value).toList());
            return;
        }
        if (value instanceof PlatformPoint) {
            stream.write(170);
            writeValue(stream, ((PlatformPoint) value).toList());
            return;
        }
        if (value instanceof PlatformTileLayer) {
            stream.write(171);
            writeValue(stream, ((PlatformTileLayer) value).toList());
            return;
        }
        if (value instanceof PlatformZoomRange) {
            stream.write(172);
            writeValue(stream, ((PlatformZoomRange) value).toList());
            return;
        }
        if (value instanceof PlatformBitmap) {
            stream.write(173);
            writeValue(stream, ((PlatformBitmap) value).toList());
            return;
        }
        if (value instanceof PlatformBitmapDefaultMarker) {
            stream.write(174);
            writeValue(stream, ((PlatformBitmapDefaultMarker) value).toList());
            return;
        }
        if (value instanceof PlatformBitmapBytes) {
            stream.write(175);
            writeValue(stream, ((PlatformBitmapBytes) value).toList());
            return;
        }
        if (value instanceof PlatformBitmapAsset) {
            stream.write(176);
            writeValue(stream, ((PlatformBitmapAsset) value).toList());
            return;
        }
        if (value instanceof PlatformBitmapAssetImage) {
            stream.write(177);
            writeValue(stream, ((PlatformBitmapAssetImage) value).toList());
            return;
        }
        if (value instanceof PlatformBitmapAssetMap) {
            stream.write(178);
            writeValue(stream, ((PlatformBitmapAssetMap) value).toList());
        } else if (value instanceof PlatformBitmapBytesMap) {
            stream.write(179);
            writeValue(stream, ((PlatformBitmapBytesMap) value).toList());
        } else if (!(value instanceof PlatformBitmapPinConfig)) {
            super.writeValue(stream, value);
        } else {
            stream.write(180);
            writeValue(stream, ((PlatformBitmapPinConfig) value).toList());
        }
    }
}
