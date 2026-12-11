package io.flutter.plugins.googlemaps;

import io.flutter.plugin.common.StandardMessageCodec;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* loaded from: classes.dex */
class MessagesPigeonCodec extends StandardMessageCodec {
    @Override // io.flutter.plugin.common.StandardMessageCodec
    public Object readValueOfType(byte b2, ByteBuffer buffer) {
        kotlin.jvm.internal.l.f(buffer, "buffer");
        if (b2 == -127) {
            Long l6 = (Long) readValue(buffer);
            if (l6 != null) {
                return PlatformMapType.Companion.ofRaw((int) l6.longValue());
            }
            return null;
        }
        if (b2 == -126) {
            Long l7 = (Long) readValue(buffer);
            if (l7 != null) {
                return PlatformRendererType.Companion.ofRaw((int) l7.longValue());
            }
            return null;
        }
        if (b2 == -125) {
            Long l8 = (Long) readValue(buffer);
            if (l8 != null) {
                return PlatformMarkerCollisionBehavior.Companion.ofRaw((int) l8.longValue());
            }
            return null;
        }
        if (b2 == -124) {
            Long l9 = (Long) readValue(buffer);
            if (l9 != null) {
                return PlatformJointType.Companion.ofRaw((int) l9.longValue());
            }
            return null;
        }
        if (b2 == -123) {
            Long l10 = (Long) readValue(buffer);
            if (l10 != null) {
                return PlatformCapType.Companion.ofRaw((int) l10.longValue());
            }
            return null;
        }
        if (b2 == -122) {
            Long l11 = (Long) readValue(buffer);
            if (l11 != null) {
                return PlatformPatternItemType.Companion.ofRaw((int) l11.longValue());
            }
            return null;
        }
        if (b2 == -121) {
            Long l12 = (Long) readValue(buffer);
            if (l12 != null) {
                return PlatformMarkerType.Companion.ofRaw((int) l12.longValue());
            }
            return null;
        }
        if (b2 == -120) {
            Long l13 = (Long) readValue(buffer);
            if (l13 != null) {
                return PlatformMapBitmapScaling.Companion.ofRaw((int) l13.longValue());
            }
            return null;
        }
        if (b2 == -119) {
            Object readValue = readValue(buffer);
            List<? extends Object> list = readValue instanceof List ? (List) readValue : null;
            if (list != null) {
                return PlatformCameraPosition.Companion.fromList(list);
            }
            return null;
        }
        if (b2 == -118) {
            Object readValue2 = readValue(buffer);
            List<? extends Object> list2 = readValue2 instanceof List ? (List) readValue2 : null;
            if (list2 != null) {
                return PlatformCameraUpdate.Companion.fromList(list2);
            }
            return null;
        }
        if (b2 == -117) {
            Object readValue3 = readValue(buffer);
            List<? extends Object> list3 = readValue3 instanceof List ? (List) readValue3 : null;
            if (list3 != null) {
                return PlatformCameraUpdateNewCameraPosition.Companion.fromList(list3);
            }
            return null;
        }
        if (b2 == -116) {
            Object readValue4 = readValue(buffer);
            List<? extends Object> list4 = readValue4 instanceof List ? (List) readValue4 : null;
            if (list4 != null) {
                return PlatformCameraUpdateNewLatLng.Companion.fromList(list4);
            }
            return null;
        }
        if (b2 == -115) {
            Object readValue5 = readValue(buffer);
            List<? extends Object> list5 = readValue5 instanceof List ? (List) readValue5 : null;
            if (list5 != null) {
                return PlatformCameraUpdateNewLatLngBounds.Companion.fromList(list5);
            }
            return null;
        }
        if (b2 == -114) {
            Object readValue6 = readValue(buffer);
            List<? extends Object> list6 = readValue6 instanceof List ? (List) readValue6 : null;
            if (list6 != null) {
                return PlatformCameraUpdateNewLatLngZoom.Companion.fromList(list6);
            }
            return null;
        }
        if (b2 == -113) {
            Object readValue7 = readValue(buffer);
            List<? extends Object> list7 = readValue7 instanceof List ? (List) readValue7 : null;
            if (list7 != null) {
                return PlatformCameraUpdateScrollBy.Companion.fromList(list7);
            }
            return null;
        }
        if (b2 == -112) {
            Object readValue8 = readValue(buffer);
            List<? extends Object> list8 = readValue8 instanceof List ? (List) readValue8 : null;
            if (list8 != null) {
                return PlatformCameraUpdateZoomBy.Companion.fromList(list8);
            }
            return null;
        }
        if (b2 == -111) {
            Object readValue9 = readValue(buffer);
            List<? extends Object> list9 = readValue9 instanceof List ? (List) readValue9 : null;
            if (list9 != null) {
                return PlatformCameraUpdateZoom.Companion.fromList(list9);
            }
            return null;
        }
        if (b2 == -110) {
            Object readValue10 = readValue(buffer);
            List<? extends Object> list10 = readValue10 instanceof List ? (List) readValue10 : null;
            if (list10 != null) {
                return PlatformCameraUpdateZoomTo.Companion.fromList(list10);
            }
            return null;
        }
        if (b2 == -109) {
            Object readValue11 = readValue(buffer);
            List<? extends Object> list11 = readValue11 instanceof List ? (List) readValue11 : null;
            if (list11 != null) {
                return PlatformCircle.Companion.fromList(list11);
            }
            return null;
        }
        if (b2 == -108) {
            Object readValue12 = readValue(buffer);
            List<? extends Object> list12 = readValue12 instanceof List ? (List) readValue12 : null;
            if (list12 != null) {
                return PlatformHeatmap.Companion.fromList(list12);
            }
            return null;
        }
        if (b2 == -107) {
            Object readValue13 = readValue(buffer);
            List<? extends Object> list13 = readValue13 instanceof List ? (List) readValue13 : null;
            if (list13 != null) {
                return PlatformHeatmapGradient.Companion.fromList(list13);
            }
            return null;
        }
        if (b2 == -106) {
            Object readValue14 = readValue(buffer);
            List<? extends Object> list14 = readValue14 instanceof List ? (List) readValue14 : null;
            if (list14 != null) {
                return PlatformWeightedLatLng.Companion.fromList(list14);
            }
            return null;
        }
        if (b2 == -105) {
            Object readValue15 = readValue(buffer);
            List<? extends Object> list15 = readValue15 instanceof List ? (List) readValue15 : null;
            if (list15 != null) {
                return PlatformClusterManager.Companion.fromList(list15);
            }
            return null;
        }
        if (b2 == -104) {
            Object readValue16 = readValue(buffer);
            List<? extends Object> list16 = readValue16 instanceof List ? (List) readValue16 : null;
            if (list16 != null) {
                return PlatformDoublePair.Companion.fromList(list16);
            }
            return null;
        }
        if (b2 == -103) {
            Object readValue17 = readValue(buffer);
            List<? extends Object> list17 = readValue17 instanceof List ? (List) readValue17 : null;
            if (list17 != null) {
                return PlatformColor.Companion.fromList(list17);
            }
            return null;
        }
        if (b2 == -102) {
            Object readValue18 = readValue(buffer);
            List<? extends Object> list18 = readValue18 instanceof List ? (List) readValue18 : null;
            if (list18 != null) {
                return PlatformInfoWindow.Companion.fromList(list18);
            }
            return null;
        }
        if (b2 == -101) {
            Object readValue19 = readValue(buffer);
            List<? extends Object> list19 = readValue19 instanceof List ? (List) readValue19 : null;
            if (list19 != null) {
                return PlatformMarker.Companion.fromList(list19);
            }
            return null;
        }
        if (b2 == -100) {
            Object readValue20 = readValue(buffer);
            List<? extends Object> list20 = readValue20 instanceof List ? (List) readValue20 : null;
            if (list20 != null) {
                return PlatformPolygon.Companion.fromList(list20);
            }
            return null;
        }
        if (b2 == -99) {
            Object readValue21 = readValue(buffer);
            List<? extends Object> list21 = readValue21 instanceof List ? (List) readValue21 : null;
            if (list21 != null) {
                return PlatformPolyline.Companion.fromList(list21);
            }
            return null;
        }
        if (b2 == -98) {
            Object readValue22 = readValue(buffer);
            List<? extends Object> list22 = readValue22 instanceof List ? (List) readValue22 : null;
            if (list22 != null) {
                return PlatformCap.Companion.fromList(list22);
            }
            return null;
        }
        if (b2 == -97) {
            Object readValue23 = readValue(buffer);
            List<? extends Object> list23 = readValue23 instanceof List ? (List) readValue23 : null;
            if (list23 != null) {
                return PlatformPatternItem.Companion.fromList(list23);
            }
            return null;
        }
        if (b2 == -96) {
            Object readValue24 = readValue(buffer);
            List<? extends Object> list24 = readValue24 instanceof List ? (List) readValue24 : null;
            if (list24 != null) {
                return PlatformTile.Companion.fromList(list24);
            }
            return null;
        }
        if (b2 == -95) {
            Object readValue25 = readValue(buffer);
            List<? extends Object> list25 = readValue25 instanceof List ? (List) readValue25 : null;
            if (list25 != null) {
                return PlatformTileOverlay.Companion.fromList(list25);
            }
            return null;
        }
        if (b2 == -94) {
            Object readValue26 = readValue(buffer);
            List<? extends Object> list26 = readValue26 instanceof List ? (List) readValue26 : null;
            if (list26 != null) {
                return PlatformEdgeInsets.Companion.fromList(list26);
            }
            return null;
        }
        if (b2 == -93) {
            Object readValue27 = readValue(buffer);
            List<? extends Object> list27 = readValue27 instanceof List ? (List) readValue27 : null;
            if (list27 != null) {
                return PlatformLatLng.Companion.fromList(list27);
            }
            return null;
        }
        if (b2 == -92) {
            Object readValue28 = readValue(buffer);
            List<? extends Object> list28 = readValue28 instanceof List ? (List) readValue28 : null;
            if (list28 != null) {
                return PlatformLatLngBounds.Companion.fromList(list28);
            }
            return null;
        }
        if (b2 == -91) {
            Object readValue29 = readValue(buffer);
            List<? extends Object> list29 = readValue29 instanceof List ? (List) readValue29 : null;
            if (list29 != null) {
                return PlatformCluster.Companion.fromList(list29);
            }
            return null;
        }
        if (b2 == -90) {
            Object readValue30 = readValue(buffer);
            List<? extends Object> list30 = readValue30 instanceof List ? (List) readValue30 : null;
            if (list30 != null) {
                return PlatformGroundOverlay.Companion.fromList(list30);
            }
            return null;
        }
        if (b2 == -89) {
            Object readValue31 = readValue(buffer);
            List<? extends Object> list31 = readValue31 instanceof List ? (List) readValue31 : null;
            if (list31 != null) {
                return PlatformCameraTargetBounds.Companion.fromList(list31);
            }
            return null;
        }
        if (b2 == -88) {
            Object readValue32 = readValue(buffer);
            List<? extends Object> list32 = readValue32 instanceof List ? (List) readValue32 : null;
            if (list32 != null) {
                return PlatformMapViewCreationParams.Companion.fromList(list32);
            }
            return null;
        }
        if (b2 == -87) {
            Object readValue33 = readValue(buffer);
            List<? extends Object> list33 = readValue33 instanceof List ? (List) readValue33 : null;
            if (list33 != null) {
                return PlatformMapConfiguration.Companion.fromList(list33);
            }
            return null;
        }
        if (b2 == -86) {
            Object readValue34 = readValue(buffer);
            List<? extends Object> list34 = readValue34 instanceof List ? (List) readValue34 : null;
            if (list34 != null) {
                return PlatformPoint.Companion.fromList(list34);
            }
            return null;
        }
        if (b2 == -85) {
            Object readValue35 = readValue(buffer);
            List<? extends Object> list35 = readValue35 instanceof List ? (List) readValue35 : null;
            if (list35 != null) {
                return PlatformTileLayer.Companion.fromList(list35);
            }
            return null;
        }
        if (b2 == -84) {
            Object readValue36 = readValue(buffer);
            List<? extends Object> list36 = readValue36 instanceof List ? (List) readValue36 : null;
            if (list36 != null) {
                return PlatformZoomRange.Companion.fromList(list36);
            }
            return null;
        }
        if (b2 == -83) {
            Object readValue37 = readValue(buffer);
            List<? extends Object> list37 = readValue37 instanceof List ? (List) readValue37 : null;
            if (list37 != null) {
                return PlatformBitmap.Companion.fromList(list37);
            }
            return null;
        }
        if (b2 == -82) {
            Object readValue38 = readValue(buffer);
            List<? extends Object> list38 = readValue38 instanceof List ? (List) readValue38 : null;
            if (list38 != null) {
                return PlatformBitmapDefaultMarker.Companion.fromList(list38);
            }
            return null;
        }
        if (b2 == -81) {
            Object readValue39 = readValue(buffer);
            List<? extends Object> list39 = readValue39 instanceof List ? (List) readValue39 : null;
            if (list39 != null) {
                return PlatformBitmapBytes.Companion.fromList(list39);
            }
            return null;
        }
        if (b2 == -80) {
            Object readValue40 = readValue(buffer);
            List<? extends Object> list40 = readValue40 instanceof List ? (List) readValue40 : null;
            if (list40 != null) {
                return PlatformBitmapAsset.Companion.fromList(list40);
            }
            return null;
        }
        if (b2 == -79) {
            Object readValue41 = readValue(buffer);
            List<? extends Object> list41 = readValue41 instanceof List ? (List) readValue41 : null;
            if (list41 != null) {
                return PlatformBitmapAssetImage.Companion.fromList(list41);
            }
            return null;
        }
        if (b2 == -78) {
            Object readValue42 = readValue(buffer);
            List<? extends Object> list42 = readValue42 instanceof List ? (List) readValue42 : null;
            if (list42 != null) {
                return PlatformBitmapAssetMap.Companion.fromList(list42);
            }
            return null;
        }
        if (b2 == -77) {
            Object readValue43 = readValue(buffer);
            List<? extends Object> list43 = readValue43 instanceof List ? (List) readValue43 : null;
            if (list43 != null) {
                return PlatformBitmapBytesMap.Companion.fromList(list43);
            }
            return null;
        }
        if (b2 != -76) {
            return super.readValueOfType(b2, buffer);
        }
        Object readValue44 = readValue(buffer);
        List<? extends Object> list44 = readValue44 instanceof List ? (List) readValue44 : null;
        if (list44 != null) {
            return PlatformBitmapPinConfig.Companion.fromList(list44);
        }
        return null;
    }

    @Override // io.flutter.plugin.common.StandardMessageCodec
    public void writeValue(ByteArrayOutputStream stream, Object obj) {
        kotlin.jvm.internal.l.f(stream, "stream");
        if (obj instanceof PlatformMapType) {
            stream.write(129);
            writeValue(stream, Long.valueOf(((PlatformMapType) obj).getRaw()));
            return;
        }
        if (obj instanceof PlatformRendererType) {
            stream.write(130);
            writeValue(stream, Long.valueOf(((PlatformRendererType) obj).getRaw()));
            return;
        }
        if (obj instanceof PlatformMarkerCollisionBehavior) {
            stream.write(131);
            writeValue(stream, Long.valueOf(((PlatformMarkerCollisionBehavior) obj).getRaw()));
            return;
        }
        if (obj instanceof PlatformJointType) {
            stream.write(132);
            writeValue(stream, Long.valueOf(((PlatformJointType) obj).getRaw()));
            return;
        }
        if (obj instanceof PlatformCapType) {
            stream.write(133);
            writeValue(stream, Long.valueOf(((PlatformCapType) obj).getRaw()));
            return;
        }
        if (obj instanceof PlatformPatternItemType) {
            stream.write(134);
            writeValue(stream, Long.valueOf(((PlatformPatternItemType) obj).getRaw()));
            return;
        }
        if (obj instanceof PlatformMarkerType) {
            stream.write(135);
            writeValue(stream, Long.valueOf(((PlatformMarkerType) obj).getRaw()));
            return;
        }
        if (obj instanceof PlatformMapBitmapScaling) {
            stream.write(136);
            writeValue(stream, Long.valueOf(((PlatformMapBitmapScaling) obj).getRaw()));
            return;
        }
        if (obj instanceof PlatformCameraPosition) {
            stream.write(137);
            writeValue(stream, ((PlatformCameraPosition) obj).toList());
            return;
        }
        if (obj instanceof PlatformCameraUpdate) {
            stream.write(138);
            writeValue(stream, ((PlatformCameraUpdate) obj).toList());
            return;
        }
        if (obj instanceof PlatformCameraUpdateNewCameraPosition) {
            stream.write(139);
            writeValue(stream, ((PlatformCameraUpdateNewCameraPosition) obj).toList());
            return;
        }
        if (obj instanceof PlatformCameraUpdateNewLatLng) {
            stream.write(140);
            writeValue(stream, ((PlatformCameraUpdateNewLatLng) obj).toList());
            return;
        }
        if (obj instanceof PlatformCameraUpdateNewLatLngBounds) {
            stream.write(141);
            writeValue(stream, ((PlatformCameraUpdateNewLatLngBounds) obj).toList());
            return;
        }
        if (obj instanceof PlatformCameraUpdateNewLatLngZoom) {
            stream.write(142);
            writeValue(stream, ((PlatformCameraUpdateNewLatLngZoom) obj).toList());
            return;
        }
        if (obj instanceof PlatformCameraUpdateScrollBy) {
            stream.write(143);
            writeValue(stream, ((PlatformCameraUpdateScrollBy) obj).toList());
            return;
        }
        if (obj instanceof PlatformCameraUpdateZoomBy) {
            stream.write(144);
            writeValue(stream, ((PlatformCameraUpdateZoomBy) obj).toList());
            return;
        }
        if (obj instanceof PlatformCameraUpdateZoom) {
            stream.write(145);
            writeValue(stream, ((PlatformCameraUpdateZoom) obj).toList());
            return;
        }
        if (obj instanceof PlatformCameraUpdateZoomTo) {
            stream.write(146);
            writeValue(stream, ((PlatformCameraUpdateZoomTo) obj).toList());
            return;
        }
        if (obj instanceof PlatformCircle) {
            stream.write(147);
            writeValue(stream, ((PlatformCircle) obj).toList());
            return;
        }
        if (obj instanceof PlatformHeatmap) {
            stream.write(148);
            writeValue(stream, ((PlatformHeatmap) obj).toList());
            return;
        }
        if (obj instanceof PlatformHeatmapGradient) {
            stream.write(149);
            writeValue(stream, ((PlatformHeatmapGradient) obj).toList());
            return;
        }
        if (obj instanceof PlatformWeightedLatLng) {
            stream.write(150);
            writeValue(stream, ((PlatformWeightedLatLng) obj).toList());
            return;
        }
        if (obj instanceof PlatformClusterManager) {
            stream.write(151);
            writeValue(stream, ((PlatformClusterManager) obj).toList());
            return;
        }
        if (obj instanceof PlatformDoublePair) {
            stream.write(152);
            writeValue(stream, ((PlatformDoublePair) obj).toList());
            return;
        }
        if (obj instanceof PlatformColor) {
            stream.write(153);
            writeValue(stream, ((PlatformColor) obj).toList());
            return;
        }
        if (obj instanceof PlatformInfoWindow) {
            stream.write(154);
            writeValue(stream, ((PlatformInfoWindow) obj).toList());
            return;
        }
        if (obj instanceof PlatformMarker) {
            stream.write(155);
            writeValue(stream, ((PlatformMarker) obj).toList());
            return;
        }
        if (obj instanceof PlatformPolygon) {
            stream.write(156);
            writeValue(stream, ((PlatformPolygon) obj).toList());
            return;
        }
        if (obj instanceof PlatformPolyline) {
            stream.write(157);
            writeValue(stream, ((PlatformPolyline) obj).toList());
            return;
        }
        if (obj instanceof PlatformCap) {
            stream.write(158);
            writeValue(stream, ((PlatformCap) obj).toList());
            return;
        }
        if (obj instanceof PlatformPatternItem) {
            stream.write(159);
            writeValue(stream, ((PlatformPatternItem) obj).toList());
            return;
        }
        if (obj instanceof PlatformTile) {
            stream.write(160);
            writeValue(stream, ((PlatformTile) obj).toList());
            return;
        }
        if (obj instanceof PlatformTileOverlay) {
            stream.write(161);
            writeValue(stream, ((PlatformTileOverlay) obj).toList());
            return;
        }
        if (obj instanceof PlatformEdgeInsets) {
            stream.write(162);
            writeValue(stream, ((PlatformEdgeInsets) obj).toList());
            return;
        }
        if (obj instanceof PlatformLatLng) {
            stream.write(163);
            writeValue(stream, ((PlatformLatLng) obj).toList());
            return;
        }
        if (obj instanceof PlatformLatLngBounds) {
            stream.write(164);
            writeValue(stream, ((PlatformLatLngBounds) obj).toList());
            return;
        }
        if (obj instanceof PlatformCluster) {
            stream.write(165);
            writeValue(stream, ((PlatformCluster) obj).toList());
            return;
        }
        if (obj instanceof PlatformGroundOverlay) {
            stream.write(166);
            writeValue(stream, ((PlatformGroundOverlay) obj).toList());
            return;
        }
        if (obj instanceof PlatformCameraTargetBounds) {
            stream.write(167);
            writeValue(stream, ((PlatformCameraTargetBounds) obj).toList());
            return;
        }
        if (obj instanceof PlatformMapViewCreationParams) {
            stream.write(168);
            writeValue(stream, ((PlatformMapViewCreationParams) obj).toList());
            return;
        }
        if (obj instanceof PlatformMapConfiguration) {
            stream.write(169);
            writeValue(stream, ((PlatformMapConfiguration) obj).toList());
            return;
        }
        if (obj instanceof PlatformPoint) {
            stream.write(170);
            writeValue(stream, ((PlatformPoint) obj).toList());
            return;
        }
        if (obj instanceof PlatformTileLayer) {
            stream.write(171);
            writeValue(stream, ((PlatformTileLayer) obj).toList());
            return;
        }
        if (obj instanceof PlatformZoomRange) {
            stream.write(172);
            writeValue(stream, ((PlatformZoomRange) obj).toList());
            return;
        }
        if (obj instanceof PlatformBitmap) {
            stream.write(173);
            writeValue(stream, ((PlatformBitmap) obj).toList());
            return;
        }
        if (obj instanceof PlatformBitmapDefaultMarker) {
            stream.write(174);
            writeValue(stream, ((PlatformBitmapDefaultMarker) obj).toList());
            return;
        }
        if (obj instanceof PlatformBitmapBytes) {
            stream.write(175);
            writeValue(stream, ((PlatformBitmapBytes) obj).toList());
            return;
        }
        if (obj instanceof PlatformBitmapAsset) {
            stream.write(176);
            writeValue(stream, ((PlatformBitmapAsset) obj).toList());
            return;
        }
        if (obj instanceof PlatformBitmapAssetImage) {
            stream.write(177);
            writeValue(stream, ((PlatformBitmapAssetImage) obj).toList());
            return;
        }
        if (obj instanceof PlatformBitmapAssetMap) {
            stream.write(178);
            writeValue(stream, ((PlatformBitmapAssetMap) obj).toList());
        } else if (obj instanceof PlatformBitmapBytesMap) {
            stream.write(179);
            writeValue(stream, ((PlatformBitmapBytesMap) obj).toList());
        } else if (!(obj instanceof PlatformBitmapPinConfig)) {
            super.writeValue(stream, obj);
        } else {
            stream.write(180);
            writeValue(stream, ((PlatformBitmapPinConfig) obj).toList());
        }
    }
}
