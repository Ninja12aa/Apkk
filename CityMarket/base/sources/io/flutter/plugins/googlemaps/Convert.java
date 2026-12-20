package io.flutter.plugins.googlemaps;

import I5.D;
import I5.x;
import O5.C0975a;
import O5.C0976b;
import Q5.A;
import Q5.C1015c;
import Q5.C1016d;
import Q5.C1017e;
import Q5.C1018f;
import Q5.C1021i;
import Q5.C1022j;
import Q5.C1023k;
import Q5.C1024l;
import Q5.C1025m;
import Q5.C1030s;
import Q5.C1031t;
import Q5.C1036y;
import Q5.C1037z;
import Q5.E;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Point;
import android.os.Parcelable;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.maps.MapsInitializer;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import io.flutter.FlutterInjector;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;
import p275r5.C3247p;

/* JADX INFO: loaded from: classes3.dex */
class Convert {
    static final /* synthetic */ boolean $assertionsDisabled = false;

    /* JADX INFO: renamed from: io.flutter.plugins.googlemaps.Convert$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$io$flutter$plugins$googlemaps$PlatformCapType;
        static final /* synthetic */ int[] $SwitchMap$io$flutter$plugins$googlemaps$PlatformJointType;
        static final /* synthetic */ int[] $SwitchMap$io$flutter$plugins$googlemaps$PlatformMapBitmapScaling;
        static final /* synthetic */ int[] $SwitchMap$io$flutter$plugins$googlemaps$PlatformMapType;
        static final /* synthetic */ int[] $SwitchMap$io$flutter$plugins$googlemaps$PlatformMarkerCollisionBehavior;
        static final /* synthetic */ int[] $SwitchMap$io$flutter$plugins$googlemaps$PlatformPatternItemType;
        static final /* synthetic */ int[] $SwitchMap$io$flutter$plugins$googlemaps$PlatformRendererType;

        static {
            int[] iArr = new int[PlatformCapType.values().length];
            $SwitchMap$io$flutter$plugins$googlemaps$PlatformCapType = iArr;
            try {
                iArr[PlatformCapType.BUTT_CAP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$io$flutter$plugins$googlemaps$PlatformCapType[PlatformCapType.ROUND_CAP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$io$flutter$plugins$googlemaps$PlatformCapType[PlatformCapType.SQUARE_CAP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$io$flutter$plugins$googlemaps$PlatformCapType[PlatformCapType.CUSTOM_CAP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[PlatformPatternItemType.values().length];
            $SwitchMap$io$flutter$plugins$googlemaps$PlatformPatternItemType = iArr2;
            try {
                iArr2[PlatformPatternItemType.DOT.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$io$flutter$plugins$googlemaps$PlatformPatternItemType[PlatformPatternItemType.DASH.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$io$flutter$plugins$googlemaps$PlatformPatternItemType[PlatformPatternItemType.GAP.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            int[] iArr3 = new int[PlatformMarkerCollisionBehavior.values().length];
            $SwitchMap$io$flutter$plugins$googlemaps$PlatformMarkerCollisionBehavior = iArr3;
            try {
                iArr3[PlatformMarkerCollisionBehavior.REQUIRED_DISPLAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$io$flutter$plugins$googlemaps$PlatformMarkerCollisionBehavior[PlatformMarkerCollisionBehavior.OPTIONAL_AND_HIDES_LOWER_PRIORITY.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$io$flutter$plugins$googlemaps$PlatformMarkerCollisionBehavior[PlatformMarkerCollisionBehavior.REQUIRED_AND_HIDES_OPTIONAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            int[] iArr4 = new int[PlatformJointType.values().length];
            $SwitchMap$io$flutter$plugins$googlemaps$PlatformJointType = iArr4;
            try {
                iArr4[PlatformJointType.MITERED.ordinal()] = 1;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$io$flutter$plugins$googlemaps$PlatformJointType[PlatformJointType.BEVEL.ordinal()] = 2;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$io$flutter$plugins$googlemaps$PlatformJointType[PlatformJointType.ROUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused13) {
            }
            int[] iArr5 = new int[PlatformRendererType.values().length];
            $SwitchMap$io$flutter$plugins$googlemaps$PlatformRendererType = iArr5;
            try {
                iArr5[PlatformRendererType.LATEST.ordinal()] = 1;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$io$flutter$plugins$googlemaps$PlatformRendererType[PlatformRendererType.LEGACY.ordinal()] = 2;
            } catch (NoSuchFieldError unused15) {
            }
            int[] iArr6 = new int[PlatformMapType.values().length];
            $SwitchMap$io$flutter$plugins$googlemaps$PlatformMapType = iArr6;
            try {
                iArr6[PlatformMapType.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                $SwitchMap$io$flutter$plugins$googlemaps$PlatformMapType[PlatformMapType.NORMAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                $SwitchMap$io$flutter$plugins$googlemaps$PlatformMapType[PlatformMapType.SATELLITE.ordinal()] = 3;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                $SwitchMap$io$flutter$plugins$googlemaps$PlatformMapType[PlatformMapType.TERRAIN.ordinal()] = 4;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                $SwitchMap$io$flutter$plugins$googlemaps$PlatformMapType[PlatformMapType.HYBRID.ordinal()] = 5;
            } catch (NoSuchFieldError unused20) {
            }
            int[] iArr7 = new int[PlatformMapBitmapScaling.values().length];
            $SwitchMap$io$flutter$plugins$googlemaps$PlatformMapBitmapScaling = iArr7;
            try {
                iArr7[PlatformMapBitmapScaling.AUTO.ordinal()] = 1;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                $SwitchMap$io$flutter$plugins$googlemaps$PlatformMapBitmapScaling[PlatformMapBitmapScaling.NONE.ordinal()] = 2;
            } catch (NoSuchFieldError unused22) {
            }
        }
    }

    public static class BitmapDescriptorFactoryWrapper {
        public C1015c fromAsset(String str) {
            return C1016d.a(str);
        }

        public C1015c fromBitmap(Bitmap bitmap) {
            return C1016d.b(bitmap);
        }

        public C1015c fromPinConfig(C1031t c1031t) {
            try {
                x xVar = C1016d.f6228a;
                C3247p.i(xVar, "IBitmapDescriptorFactory is not initialized");
                return new C1015c(xVar.S3(c1031t));
            } catch (RemoteException e10) {
                throw new C1037z(e10);
            }
        }
    }

    public static class FlutterInjectorWrapper {
        public String getLookupKeyForAsset(@NonNull String str) {
            return FlutterInjector.instance().flutterLoader().getLookupKeyForAsset(str);
        }
    }

    private static <T> void applyIfNotNull(T t10, Consumer<T> consumer) {
        if (t10 != null) {
            consumer.accept(t10);
        }
    }

    @NonNull
    public static PlatformDoublePair buildGroundOverlayAnchorForPigeon(@NonNull C1025m c1025m) {
        c1025m.getClass();
        D d10 = c1025m.f6246a;
        try {
            LatLng latLngE = d10.e();
            try {
                LatLngBounds latLngBoundsD = d10.d();
                LatLng latLng = latLngBoundsD.f19451b;
                double d11 = latLng.f19448a;
                LatLng latLng2 = latLngBoundsD.f19450a;
                double d12 = latLng2.f19448a;
                double d13 = 1.0d - ((latLngE.f19448a - d12) / (d11 - d12));
                double d14 = latLng2.f19449b;
                double d15 = latLng.f19449b;
                double d16 = d14 <= d15 ? d15 - d14 : 360.0d - (d14 - d15);
                double d17 = latLngE.f19449b;
                if (d17 < d14) {
                    d17 += 360.0d;
                }
                return new PlatformDoublePair((d17 - d14) / d16, d13);
            } catch (RemoteException e10) {
                throw new C1037z(e10);
            }
        } catch (RemoteException e11) {
            throw new C1037z(e11);
        }
    }

    private static C1031t.b buildPinGlyph(PlatformBitmapPinConfig platformBitmapPinConfig, AssetManager assetManager, float f10, BitmapDescriptorFactoryWrapper bitmapDescriptorFactoryWrapper) {
        String glyphText = platformBitmapPinConfig.getGlyphText();
        if (glyphText != null) {
            Integer numNullableColor = nullableColor(platformBitmapPinConfig.getGlyphTextColor());
            return numNullableColor != null ? new C1031t.b(glyphText, numNullableColor.intValue()) : new C1031t.b(glyphText);
        }
        PlatformBitmap glyphBitmap = platformBitmapPinConfig.getGlyphBitmap();
        if (glyphBitmap != null) {
            return new C1031t.b(toBitmapDescriptor(glyphBitmap, assetManager, f10, bitmapDescriptorFactoryWrapper));
        }
        Integer numNullableColor2 = nullableColor(platformBitmapPinConfig.getGlyphColor());
        if (numNullableColor2 != null) {
            return new C1031t.b(numNullableColor2.intValue());
        }
        return null;
    }

    @NonNull
    public static CameraPosition cameraPositionFromPigeon(@NonNull PlatformCameraPosition platformCameraPosition) {
        Parcelable.Creator<CameraPosition> creator = CameraPosition.CREATOR;
        CameraPosition.a aVar = new CameraPosition.a();
        aVar.f19447d = (float) platformCameraPosition.getBearing();
        LatLng latLngLatLngFromPigeon = latLngFromPigeon(platformCameraPosition.getTarget());
        C3247p.i(latLngLatLngFromPigeon, "location must not be null.");
        aVar.f19444a = latLngLatLngFromPigeon;
        aVar.f19446c = (float) platformCameraPosition.getTilt();
        aVar.f19445b = (float) platformCameraPosition.getZoom();
        return new CameraPosition(aVar.f19444a, aVar.f19445b, aVar.f19446c, aVar.f19447d);
    }

    @NonNull
    public static PlatformCameraPosition cameraPositionToPigeon(@NonNull CameraPosition cameraPosition) {
        return new PlatformCameraPosition(cameraPosition.f19443d, latLngToPigeon(cameraPosition.f19440a), cameraPosition.f19442c, cameraPosition.f19441b);
    }

    public static C0975a cameraUpdateFromPigeon(PlatformCameraUpdate platformCameraUpdate, float f10) {
        Object cameraUpdate = platformCameraUpdate.getCameraUpdate();
        if (cameraUpdate instanceof PlatformCameraUpdateNewCameraPosition) {
            CameraPosition cameraPositionCameraPositionFromPigeon = cameraPositionFromPigeon(((PlatformCameraUpdateNewCameraPosition) cameraUpdate).getCameraPosition());
            C3247p.i(cameraPositionCameraPositionFromPigeon, "cameraPosition must not be null");
            try {
                return new C0975a(C0976b.a().x2(cameraPositionCameraPositionFromPigeon));
            } catch (RemoteException e10) {
                throw new C1037z(e10);
            }
        }
        if (cameraUpdate instanceof PlatformCameraUpdateNewLatLng) {
            LatLng latLngLatLngFromPigeon = latLngFromPigeon(((PlatformCameraUpdateNewLatLng) cameraUpdate).getLatLng());
            C3247p.i(latLngLatLngFromPigeon, "latLng must not be null");
            try {
                return new C0975a(C0976b.a().L0(latLngLatLngFromPigeon));
            } catch (RemoteException e11) {
                throw new C1037z(e11);
            }
        }
        if (cameraUpdate instanceof PlatformCameraUpdateNewLatLngZoom) {
            PlatformCameraUpdateNewLatLngZoom platformCameraUpdateNewLatLngZoom = (PlatformCameraUpdateNewLatLngZoom) cameraUpdate;
            LatLng latLngLatLngFromPigeon2 = latLngFromPigeon(platformCameraUpdateNewLatLngZoom.getLatLng());
            float zoom = (float) platformCameraUpdateNewLatLngZoom.getZoom();
            C3247p.i(latLngLatLngFromPigeon2, "latLng must not be null");
            try {
                return new C0975a(C0976b.a().x3(latLngLatLngFromPigeon2, zoom));
            } catch (RemoteException e12) {
                throw new C1037z(e12);
            }
        }
        if (cameraUpdate instanceof PlatformCameraUpdateNewLatLngBounds) {
            PlatformCameraUpdateNewLatLngBounds platformCameraUpdateNewLatLngBounds = (PlatformCameraUpdateNewLatLngBounds) cameraUpdate;
            LatLngBounds latLngBoundsLatLngBoundsFromPigeon = latLngBoundsFromPigeon(platformCameraUpdateNewLatLngBounds.getBounds());
            int padding = (int) (platformCameraUpdateNewLatLngBounds.getPadding() * ((double) f10));
            C3247p.i(latLngBoundsLatLngBoundsFromPigeon, "bounds must not be null");
            try {
                return new C0975a(C0976b.a().D(latLngBoundsLatLngBoundsFromPigeon, padding));
            } catch (RemoteException e13) {
                throw new C1037z(e13);
            }
        }
        if (cameraUpdate instanceof PlatformCameraUpdateScrollBy) {
            PlatformCameraUpdateScrollBy platformCameraUpdateScrollBy = (PlatformCameraUpdateScrollBy) cameraUpdate;
            try {
                return new C0975a(C0976b.a().y3(((float) platformCameraUpdateScrollBy.getDx()) * f10, ((float) platformCameraUpdateScrollBy.getDy()) * f10));
            } catch (RemoteException e14) {
                throw new C1037z(e14);
            }
        }
        if (cameraUpdate instanceof PlatformCameraUpdateZoomBy) {
            PlatformCameraUpdateZoomBy platformCameraUpdateZoomBy = (PlatformCameraUpdateZoomBy) cameraUpdate;
            Point pointPointFromPigeon = pointFromPigeon(platformCameraUpdateZoomBy.getFocus(), f10);
            if (pointPointFromPigeon != null) {
                try {
                    return new C0975a(C0976b.a().k2(pointPointFromPigeon.x, pointPointFromPigeon.y, (float) platformCameraUpdateZoomBy.getAmount()));
                } catch (RemoteException e15) {
                    throw new C1037z(e15);
                }
            }
            try {
                return new C0975a(C0976b.a().K((float) platformCameraUpdateZoomBy.getAmount()));
            } catch (RemoteException e16) {
                throw new C1037z(e16);
            }
        }
        if (cameraUpdate instanceof PlatformCameraUpdateZoomTo) {
            try {
                return new C0975a(C0976b.a().j3((float) ((PlatformCameraUpdateZoomTo) cameraUpdate).getZoom()));
            } catch (RemoteException e17) {
                throw new C1037z(e17);
            }
        }
        if (!(cameraUpdate instanceof PlatformCameraUpdateZoom)) {
            throw new IllegalArgumentException("PlatformCameraUpdate's cameraUpdate field must be one of the PlatformCameraUpdate... case classes.");
        }
        if (((PlatformCameraUpdateZoom) cameraUpdate).getOut()) {
            try {
                return new C0975a(C0976b.a().P2());
            } catch (RemoteException e18) {
                throw new C1037z(e18);
            }
        }
        try {
            return new C0975a(C0976b.a().f1());
        } catch (RemoteException e19) {
            throw new C1037z(e19);
        }
    }

    private static C1018f capFromPigeon(PlatformCap platformCap, AssetManager assetManager, float f10) {
        int i10 = AnonymousClass1.$SwitchMap$io$flutter$plugins$googlemaps$PlatformCapType[platformCap.getType().ordinal()];
        if (i10 == 1) {
            return new C1017e();
        }
        if (i10 == 2) {
            return new C1036y();
        }
        if (i10 == 3) {
            return new A();
        }
        if (i10 != 4) {
            throw new IncompatibleClassChangeError();
        }
        if (platformCap.getRefWidth() != null) {
            return new C1021i(toBitmapDescriptor(platformCap.getBitmapDescriptor(), assetManager, f10), platformCap.getRefWidth().floatValue());
        }
        throw new IllegalArgumentException("A Custom Cap must specify a refWidth value.");
    }

    public static PlatformCluster clusterToPigeon(String str, p056d8.a<MarkerBuilder> aVar) {
        int iG = aVar.g();
        String[] strArr = new String[iG];
        MarkerBuilder[] markerBuilderArr = (MarkerBuilder[]) aVar.b().toArray(new MarkerBuilder[iG]);
        Parcelable.Creator<LatLngBounds> creator = LatLngBounds.CREATOR;
        LatLngBounds.a aVar2 = new LatLngBounds.a();
        for (int i10 = 0; i10 < iG; i10++) {
            MarkerBuilder markerBuilder = markerBuilderArr[i10];
            aVar2.b(markerBuilder.getPosition());
            strArr[i10] = markerBuilder.markerId();
        }
        return new PlatformCluster(str, latLngToPigeon(aVar.getPosition()), latLngBoundsToPigeon(aVar2.a()), Arrays.asList(strArr));
    }

    public static int collisionBehaviorFromPigeon(@NonNull PlatformMarkerCollisionBehavior platformMarkerCollisionBehavior) {
        int i10 = AnonymousClass1.$SwitchMap$io$flutter$plugins$googlemaps$PlatformMarkerCollisionBehavior[platformMarkerCollisionBehavior.ordinal()];
        if (i10 == 1) {
            return 0;
        }
        if (i10 == 2) {
            return 2;
        }
        if (i10 == 3) {
            return 1;
        }
        throw new IncompatibleClassChangeError();
    }

    public static C1015c getBitmapFromAsset(PlatformBitmapAssetMap platformBitmapAssetMap, AssetManager assetManager, float f10, BitmapDescriptorFactoryWrapper bitmapDescriptorFactoryWrapper, FlutterInjectorWrapper flutterInjectorWrapper) {
        String assetName = platformBitmapAssetMap.getAssetName();
        String lookupKeyForAsset = flutterInjectorWrapper.getLookupKeyForAsset(assetName);
        if (AnonymousClass1.$SwitchMap$io$flutter$plugins$googlemaps$PlatformMapBitmapScaling[platformBitmapAssetMap.getBitmapScaling().ordinal()] != 1) {
            return bitmapDescriptorFactoryWrapper.fromAsset(lookupKeyForAsset);
        }
        Double width = platformBitmapAssetMap.getWidth();
        Double height = platformBitmapAssetMap.getHeight();
        try {
            InputStream inputStreamOpen = assetManager.open(lookupKeyForAsset);
            try {
                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpen);
                if (width == null && height == null) {
                    C1015c c1015cFromBitmap = bitmapDescriptorFactoryWrapper.fromBitmap(toScaledBitmap(bitmapDecodeStream, (float) (((double) f10) / platformBitmapAssetMap.getImagePixelRatio())));
                    if (inputStreamOpen != null) {
                        inputStreamOpen.close();
                    }
                    return c1015cFromBitmap;
                }
                int width2 = width != null ? toInt(Double.valueOf(width.doubleValue() * ((double) f10))) : bitmapDecodeStream.getWidth();
                int height2 = height != null ? toInt(Double.valueOf(height.doubleValue() * ((double) f10))) : bitmapDecodeStream.getHeight();
                if (width != null && height == null) {
                    height2 = (int) (((double) width2) * (((double) bitmapDecodeStream.getHeight()) / ((double) bitmapDecodeStream.getWidth())));
                } else if (height != null && width == null) {
                    width2 = (int) (((double) height2) * (((double) bitmapDecodeStream.getWidth()) / ((double) bitmapDecodeStream.getHeight())));
                }
                C1015c c1015cFromBitmap2 = bitmapDescriptorFactoryWrapper.fromBitmap(toScaledBitmap(bitmapDecodeStream, width2, height2));
                if (inputStreamOpen != null) {
                    inputStreamOpen.close();
                }
                return c1015cFromBitmap2;
            } catch (Throwable th) {
                if (inputStreamOpen != null) {
                    try {
                        inputStreamOpen.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (Exception e10) {
            throw new IllegalArgumentException(B.l.k("'asset' cannot open asset: ", assetName), e10);
        }
    }

    public static C1015c getBitmapFromBytes(PlatformBitmapBytesMap platformBitmapBytesMap, float f10, BitmapDescriptorFactoryWrapper bitmapDescriptorFactoryWrapper) {
        try {
            Bitmap bitmap = toBitmap(platformBitmapBytesMap.getByteData());
            if (AnonymousClass1.$SwitchMap$io$flutter$plugins$googlemaps$PlatformMapBitmapScaling[platformBitmapBytesMap.getBitmapScaling().ordinal()] != 1) {
                return bitmapDescriptorFactoryWrapper.fromBitmap(bitmap);
            }
            Double width = platformBitmapBytesMap.getWidth();
            Double height = platformBitmapBytesMap.getHeight();
            if (width == null && height == null) {
                return bitmapDescriptorFactoryWrapper.fromBitmap(toScaledBitmap(bitmap, (float) (((double) f10) / platformBitmapBytesMap.getImagePixelRatio())));
            }
            int width2 = width != null ? toInt(Double.valueOf(width.doubleValue() * ((double) f10))) : bitmap.getWidth();
            int height2 = height != null ? toInt(Double.valueOf(height.doubleValue() * ((double) f10))) : bitmap.getHeight();
            if (width != null && height == null) {
                height2 = (int) (((double) width2) * (((double) bitmap.getHeight()) / ((double) bitmap.getWidth())));
            } else if (height != null && width == null) {
                width2 = (int) (((double) height2) * (((double) bitmap.getWidth()) / ((double) bitmap.getHeight())));
            }
            return bitmapDescriptorFactoryWrapper.fromBitmap(toScaledBitmap(bitmap, width2, height2));
        } catch (Exception e10) {
            throw new IllegalArgumentException("Unable to interpret bytes as a valid image.", e10);
        }
    }

    private static C1015c getBitmapFromBytesLegacy(PlatformBitmapBytes platformBitmapBytes) {
        try {
            return C1016d.b(toBitmap(platformBitmapBytes.getByteData()));
        } catch (Exception e10) {
            throw new IllegalArgumentException("Unable to interpret bytes as a valid image.", e10);
        }
    }

    public static C1015c getBitmapFromPinConfigBuilder(PlatformBitmapPinConfig platformBitmapPinConfig, AssetManager assetManager, float f10, BitmapDescriptorFactoryWrapper bitmapDescriptorFactoryWrapper) {
        try {
            return bitmapDescriptorFactoryWrapper.fromPinConfig(getPinConfigFromPlatformPinConfig(platformBitmapPinConfig, assetManager, f10, bitmapDescriptorFactoryWrapper));
        } catch (C1037z | IllegalArgumentException e10) {
            throw new IllegalArgumentException("Unable to interpret pin config as a valid image.", e10);
        }
    }

    public static C1031t getPinConfigFromPlatformPinConfig(PlatformBitmapPinConfig platformBitmapPinConfig, AssetManager assetManager, float f10, BitmapDescriptorFactoryWrapper bitmapDescriptorFactoryWrapper) {
        Integer numNullableColor = nullableColor(platformBitmapPinConfig.getBackgroundColor());
        Integer numNullableColor2 = nullableColor(platformBitmapPinConfig.getBorderColor());
        C1031t.b bVarBuildPinGlyph = buildPinGlyph(platformBitmapPinConfig, assetManager, f10, bitmapDescriptorFactoryWrapper);
        Parcelable.Creator<C1031t> creator = C1031t.CREATOR;
        final C1031t.a aVar = new C1031t.a();
        applyIfNotNull(numNullableColor, new Consumer() { // from class: io.flutter.plugins.googlemaps.c
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                aVar.f6285a = ((Integer) obj).intValue();
            }
        });
        applyIfNotNull(numNullableColor2, new Consumer() { // from class: io.flutter.plugins.googlemaps.d
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                aVar.f6286b = ((Integer) obj).intValue();
            }
        });
        applyIfNotNull(bVarBuildPinGlyph, new Consumer() { // from class: io.flutter.plugins.googlemaps.e
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                aVar.f6287c = (C1031t.b) obj;
            }
        });
        return new C1031t(aVar.f6285a, aVar.f6286b, aVar.f6287c);
    }

    public static p135i8.a gradientFromPigeon(PlatformHeatmapGradient platformHeatmapGradient) {
        List<PlatformColor> colors = platformHeatmapGradient.getColors();
        int[] iArr = new int[colors.size()];
        for (int i10 = 0; i10 < colors.size(); i10++) {
            iArr[i10] = (int) colors.get(i10).getArgbValue();
        }
        List<Double> startPoints = platformHeatmapGradient.getStartPoints();
        float[] fArr = new float[startPoints.size()];
        for (int i11 = 0; i11 < startPoints.size(); i11++) {
            fArr[i11] = startPoints.get(i11).floatValue();
        }
        return new p135i8.a(iArr, fArr, (int) platformHeatmapGradient.getColorMapSize());
    }

    @NonNull
    public static PlatformGroundOverlay groundOverlayToPigeon(@NonNull C1025m c1025m, @NonNull String str, boolean z10) {
        PlatformLatLng platformLatLngLatLngToPigeon;
        PlatformLatLngBounds platformLatLngBoundsLatLngBoundsToPigeon;
        PlatformBitmap platformBitmap = new PlatformBitmap(new PlatformBitmapBytesMap(new byte[]{0}, PlatformMapBitmapScaling.NONE, 1.0d, null, null));
        if (z10) {
            c1025m.getClass();
            try {
                platformLatLngBoundsLatLngBoundsToPigeon = latLngBoundsToPigeon(c1025m.f6246a.d());
                platformLatLngLatLngToPigeon = null;
            } catch (RemoteException e10) {
                throw new C1037z(e10);
            }
        } else {
            c1025m.getClass();
            try {
                platformLatLngLatLngToPigeon = latLngToPigeon(c1025m.f6246a.e());
                platformLatLngBoundsLatLngBoundsToPigeon = null;
            } catch (RemoteException e11) {
                throw new C1037z(e11);
            }
        }
        c1025m.getClass();
        D d10 = c1025m.f6246a;
        try {
            try {
                try {
                    try {
                        try {
                            try {
                                try {
                                    return new PlatformGroundOverlay(str, platformBitmap, platformLatLngLatLngToPigeon, platformLatLngBoundsLatLngBoundsToPigeon, Double.valueOf(d10.h()), Double.valueOf(d10.zze()), buildGroundOverlayAnchorForPigeon(c1025m), d10.zzf(), d10.zzd(), (long) d10.zzh(), d10.q(), d10.x());
                                } catch (RemoteException e12) {
                                    throw new C1037z(e12);
                                }
                            } catch (RemoteException e13) {
                                throw new C1037z(e13);
                            }
                        } catch (RemoteException e14) {
                            throw new C1037z(e14);
                        }
                    } catch (RemoteException e15) {
                        throw new C1037z(e15);
                    }
                } catch (RemoteException e16) {
                    throw new C1037z(e16);
                }
            } catch (RemoteException e17) {
                throw new C1037z(e17);
            }
        } catch (RemoteException e18) {
            throw new C1037z(e18);
        }
    }

    public static String interpretCircleOptions(PlatformCircle platformCircle, CircleOptionsSink circleOptionsSink) {
        circleOptionsSink.setConsumeTapEvents(platformCircle.getConsumeTapEvents());
        circleOptionsSink.setFillColor((int) platformCircle.getFillColor().getArgbValue());
        circleOptionsSink.setStrokeColor((int) platformCircle.getStrokeColor().getArgbValue());
        circleOptionsSink.setStrokeWidth(platformCircle.getStrokeWidth());
        circleOptionsSink.setZIndex((float) platformCircle.getZIndex());
        circleOptionsSink.setCenter(latLngFromPigeon(platformCircle.getCenter()));
        circleOptionsSink.setRadius(platformCircle.getRadius());
        circleOptionsSink.setVisible(platformCircle.getVisible());
        return platformCircle.getCircleId();
    }

    @NonNull
    public static String interpretGroundOverlayOptions(@NonNull PlatformGroundOverlay platformGroundOverlay, @NonNull GroundOverlaySink groundOverlaySink, @NonNull AssetManager assetManager, float f10, @NonNull BitmapDescriptorFactoryWrapper bitmapDescriptorFactoryWrapper) {
        groundOverlaySink.setTransparency((float) platformGroundOverlay.getTransparency());
        groundOverlaySink.setZIndex(platformGroundOverlay.getZIndex());
        groundOverlaySink.setVisible(platformGroundOverlay.getVisible());
        if (platformGroundOverlay.getAnchor() != null) {
            groundOverlaySink.setAnchor((float) platformGroundOverlay.getAnchor().getX(), (float) platformGroundOverlay.getAnchor().getY());
        }
        groundOverlaySink.setBearing((float) platformGroundOverlay.getBearing());
        groundOverlaySink.setClickable(platformGroundOverlay.getClickable());
        groundOverlaySink.setImage(toBitmapDescriptor(platformGroundOverlay.getImage(), assetManager, f10, bitmapDescriptorFactoryWrapper));
        if (platformGroundOverlay.getPosition() != null) {
            if (platformGroundOverlay.getWidth() == null) {
                throw new FlutterError("Invalid GroundOverlay", "Width is required when using a ground overlay with a position.", null);
            }
            groundOverlaySink.setPosition(latLngFromPigeon(platformGroundOverlay.getPosition()), Float.valueOf(platformGroundOverlay.getWidth().floatValue()), platformGroundOverlay.getHeight() != null ? Float.valueOf(platformGroundOverlay.getHeight().floatValue()) : null);
        } else if (platformGroundOverlay.getBounds() != null) {
            groundOverlaySink.setPositionFromBounds(latLngBoundsFromPigeon(platformGroundOverlay.getBounds()));
        }
        return platformGroundOverlay.getGroundOverlayId();
    }

    public static String interpretHeatmapOptions(PlatformHeatmap platformHeatmap, HeatmapOptionsSink heatmapOptionsSink) {
        heatmapOptionsSink.setWeightedData(weightedDataFromPigeon(platformHeatmap.getData()));
        PlatformHeatmapGradient gradient = platformHeatmap.getGradient();
        if (gradient != null) {
            heatmapOptionsSink.setGradient(gradientFromPigeon(gradient));
        }
        Double maxIntensity = platformHeatmap.getMaxIntensity();
        if (maxIntensity != null) {
            heatmapOptionsSink.setMaxIntensity(maxIntensity.doubleValue());
        }
        heatmapOptionsSink.setOpacity(platformHeatmap.getOpacity());
        heatmapOptionsSink.setRadius((int) platformHeatmap.getRadius());
        return platformHeatmap.getHeatmapId();
    }

    private static void interpretInfoWindowOptions(MarkerOptionsSink markerOptionsSink, PlatformInfoWindow platformInfoWindow) {
        String title = platformInfoWindow.getTitle();
        if (title != null) {
            markerOptionsSink.setInfoWindowText(title, platformInfoWindow.getSnippet());
        }
        PlatformDoublePair anchor = platformInfoWindow.getAnchor();
        markerOptionsSink.setInfoWindowAnchor((float) anchor.getX(), (float) anchor.getY());
    }

    public static void interpretMapConfiguration(@NonNull PlatformMapConfiguration platformMapConfiguration, @NonNull GoogleMapOptionsSink googleMapOptionsSink) {
        PlatformCameraTargetBounds cameraTargetBounds = platformMapConfiguration.getCameraTargetBounds();
        if (cameraTargetBounds != null) {
            PlatformLatLngBounds bounds = cameraTargetBounds.getBounds();
            googleMapOptionsSink.setCameraTargetBounds(bounds == null ? null : latLngBoundsFromPigeon(bounds));
        }
        Boolean compassEnabled = platformMapConfiguration.getCompassEnabled();
        if (compassEnabled != null) {
            googleMapOptionsSink.setCompassEnabled(compassEnabled.booleanValue());
        }
        Boolean mapToolbarEnabled = platformMapConfiguration.getMapToolbarEnabled();
        if (mapToolbarEnabled != null) {
            googleMapOptionsSink.setMapToolbarEnabled(mapToolbarEnabled.booleanValue());
        }
        PlatformMapType mapType = platformMapConfiguration.getMapType();
        if (mapType != null) {
            googleMapOptionsSink.setMapType(toMapType(mapType));
        }
        PlatformZoomRange minMaxZoomPreference = platformMapConfiguration.getMinMaxZoomPreference();
        if (minMaxZoomPreference != null) {
            googleMapOptionsSink.setMinMaxZoomPreference(nullableDoubleToFloat(minMaxZoomPreference.getMin()), nullableDoubleToFloat(minMaxZoomPreference.getMax()));
        }
        PlatformEdgeInsets padding = platformMapConfiguration.getPadding();
        if (padding != null) {
            googleMapOptionsSink.setPadding((float) padding.getTop(), (float) padding.getLeft(), (float) padding.getBottom(), (float) padding.getRight());
        }
        Boolean rotateGesturesEnabled = platformMapConfiguration.getRotateGesturesEnabled();
        if (rotateGesturesEnabled != null) {
            googleMapOptionsSink.setRotateGesturesEnabled(rotateGesturesEnabled.booleanValue());
        }
        Boolean scrollGesturesEnabled = platformMapConfiguration.getScrollGesturesEnabled();
        if (scrollGesturesEnabled != null) {
            googleMapOptionsSink.setScrollGesturesEnabled(scrollGesturesEnabled.booleanValue());
        }
        Boolean tiltGesturesEnabled = platformMapConfiguration.getTiltGesturesEnabled();
        if (tiltGesturesEnabled != null) {
            googleMapOptionsSink.setTiltGesturesEnabled(tiltGesturesEnabled.booleanValue());
        }
        Boolean trackCameraPosition = platformMapConfiguration.getTrackCameraPosition();
        if (trackCameraPosition != null) {
            googleMapOptionsSink.setTrackCameraPosition(trackCameraPosition.booleanValue());
        }
        Boolean zoomGesturesEnabled = platformMapConfiguration.getZoomGesturesEnabled();
        if (zoomGesturesEnabled != null) {
            googleMapOptionsSink.setZoomGesturesEnabled(zoomGesturesEnabled.booleanValue());
        }
        Boolean liteModeEnabled = platformMapConfiguration.getLiteModeEnabled();
        if (liteModeEnabled != null) {
            googleMapOptionsSink.setLiteModeEnabled(liteModeEnabled.booleanValue());
        }
        Boolean myLocationEnabled = platformMapConfiguration.getMyLocationEnabled();
        if (myLocationEnabled != null) {
            googleMapOptionsSink.setMyLocationEnabled(myLocationEnabled.booleanValue());
        }
        Boolean zoomControlsEnabled = platformMapConfiguration.getZoomControlsEnabled();
        if (zoomControlsEnabled != null) {
            googleMapOptionsSink.setZoomControlsEnabled(zoomControlsEnabled.booleanValue());
        }
        Boolean myLocationButtonEnabled = platformMapConfiguration.getMyLocationButtonEnabled();
        if (myLocationButtonEnabled != null) {
            googleMapOptionsSink.setMyLocationButtonEnabled(myLocationButtonEnabled.booleanValue());
        }
        Boolean indoorViewEnabled = platformMapConfiguration.getIndoorViewEnabled();
        if (indoorViewEnabled != null) {
            googleMapOptionsSink.setIndoorEnabled(indoorViewEnabled.booleanValue());
        }
        Boolean trafficEnabled = platformMapConfiguration.getTrafficEnabled();
        if (trafficEnabled != null) {
            googleMapOptionsSink.setTrafficEnabled(trafficEnabled.booleanValue());
        }
        Boolean buildingsEnabled = platformMapConfiguration.getBuildingsEnabled();
        if (buildingsEnabled != null) {
            googleMapOptionsSink.setBuildingsEnabled(buildingsEnabled.booleanValue());
        }
        String style = platformMapConfiguration.getStyle();
        if (style != null) {
            googleMapOptionsSink.setMapStyle(style);
        }
    }

    public static void interpretMarkerOptions(PlatformMarker platformMarker, MarkerOptionsSink markerOptionsSink, AssetManager assetManager, float f10, BitmapDescriptorFactoryWrapper bitmapDescriptorFactoryWrapper) {
        markerOptionsSink.setAlpha((float) platformMarker.getAlpha());
        markerOptionsSink.setAnchor((float) platformMarker.getAnchor().getX(), (float) platformMarker.getAnchor().getY());
        markerOptionsSink.setConsumeTapEvents(platformMarker.getConsumeTapEvents());
        markerOptionsSink.setDraggable(platformMarker.getDraggable());
        markerOptionsSink.setFlat(platformMarker.getFlat());
        markerOptionsSink.setIcon(toBitmapDescriptor(platformMarker.getIcon(), assetManager, f10, bitmapDescriptorFactoryWrapper));
        interpretInfoWindowOptions(markerOptionsSink, platformMarker.getInfoWindow());
        markerOptionsSink.setPosition(latLngFromPigeon(platformMarker.getPosition()));
        markerOptionsSink.setRotation((float) platformMarker.getRotation());
        markerOptionsSink.setVisible(platformMarker.getVisible());
        markerOptionsSink.setZIndex((float) platformMarker.getZIndex());
        markerOptionsSink.setCollisionBehavior(collisionBehaviorFromPigeon(platformMarker.getCollisionBehavior()));
    }

    public static String interpretPolygonOptions(PlatformPolygon platformPolygon, PolygonOptionsSink polygonOptionsSink) {
        polygonOptionsSink.setConsumeTapEvents(platformPolygon.getConsumesTapEvents());
        polygonOptionsSink.setGeodesic(platformPolygon.getGeodesic());
        polygonOptionsSink.setVisible(platformPolygon.getVisible());
        polygonOptionsSink.setFillColor((int) platformPolygon.getFillColor().getArgbValue());
        polygonOptionsSink.setStrokeColor((int) platformPolygon.getStrokeColor().getArgbValue());
        polygonOptionsSink.setStrokeWidth(platformPolygon.getStrokeWidth());
        polygonOptionsSink.setZIndex(platformPolygon.getZIndex());
        polygonOptionsSink.setPoints(pointsFromPigeon(platformPolygon.getPoints()));
        polygonOptionsSink.setHoles(toHoles(platformPolygon.getHoles()));
        return platformPolygon.getPolygonId();
    }

    public static String interpretPolylineOptions(PlatformPolyline platformPolyline, PolylineOptionsSink polylineOptionsSink, AssetManager assetManager, float f10) {
        polylineOptionsSink.setConsumeTapEvents(platformPolyline.getConsumesTapEvents());
        polylineOptionsSink.setColor((int) platformPolyline.getColor().getArgbValue());
        polylineOptionsSink.setEndCap(capFromPigeon(platformPolyline.getEndCap(), assetManager, f10));
        polylineOptionsSink.setStartCap(capFromPigeon(platformPolyline.getStartCap(), assetManager, f10));
        polylineOptionsSink.setGeodesic(platformPolyline.getGeodesic());
        polylineOptionsSink.setJointType(jointTypeFromPigeon(platformPolyline.getJointType()));
        polylineOptionsSink.setVisible(platformPolyline.getVisible());
        polylineOptionsSink.setWidth(platformPolyline.getWidth());
        polylineOptionsSink.setZIndex(platformPolyline.getZIndex());
        polylineOptionsSink.setPoints(pointsFromPigeon(platformPolyline.getPoints()));
        polylineOptionsSink.setPattern(patternFromPigeon(platformPolyline.getPatterns()));
        return platformPolyline.getPolylineId();
    }

    public static String interpretTileOverlayOptions(PlatformTileOverlay platformTileOverlay, TileOverlaySink tileOverlaySink) {
        tileOverlaySink.setFadeIn(platformTileOverlay.getFadeIn());
        tileOverlaySink.setTransparency((float) platformTileOverlay.getTransparency());
        tileOverlaySink.setZIndex(platformTileOverlay.getZIndex());
        tileOverlaySink.setVisible(platformTileOverlay.getVisible());
        return platformTileOverlay.getTileOverlayId();
    }

    public static int jointTypeFromPigeon(PlatformJointType platformJointType) {
        int i10 = AnonymousClass1.$SwitchMap$io$flutter$plugins$googlemaps$PlatformJointType[platformJointType.ordinal()];
        if (i10 == 1) {
            return 0;
        }
        if (i10 == 2) {
            return 1;
        }
        if (i10 == 3) {
            return 2;
        }
        throw new IncompatibleClassChangeError();
    }

    @NonNull
    public static LatLngBounds latLngBoundsFromPigeon(@NonNull PlatformLatLngBounds platformLatLngBounds) {
        return new LatLngBounds(latLngFromPigeon(platformLatLngBounds.getSouthwest()), latLngFromPigeon(platformLatLngBounds.getNortheast()));
    }

    public static PlatformLatLngBounds latLngBoundsToPigeon(LatLngBounds latLngBounds) {
        return new PlatformLatLngBounds(latLngToPigeon(latLngBounds.f19451b), latLngToPigeon(latLngBounds.f19450a));
    }

    public static LatLng latLngFromPigeon(PlatformLatLng platformLatLng) {
        return new LatLng(platformLatLng.getLatitude(), platformLatLng.getLongitude());
    }

    public static PlatformLatLng latLngToPigeon(LatLng latLng) {
        return new PlatformLatLng(latLng.f19448a, latLng.f19449b);
    }

    private static Integer nullableColor(PlatformColor platformColor) {
        if (platformColor == null) {
            return null;
        }
        return Integer.valueOf((int) platformColor.getArgbValue());
    }

    private static Float nullableDoubleToFloat(Double d10) {
        if (d10 == null) {
            return null;
        }
        return Float.valueOf(d10.floatValue());
    }

    private static List<C1030s> patternFromPigeon(List<PlatformPatternItem> list) {
        if (list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (PlatformPatternItem platformPatternItem : list) {
            int i10 = AnonymousClass1.$SwitchMap$io$flutter$plugins$googlemaps$PlatformPatternItemType[platformPatternItem.getType().ordinal()];
            if (i10 == 1) {
                arrayList.add(new C1023k());
            } else if (i10 == 2) {
                arrayList.add(new C1022j(platformPatternItem.getLength().floatValue()));
            } else if (i10 == 3) {
                arrayList.add(new C1024l(platformPatternItem.getLength().floatValue()));
            }
        }
        return arrayList;
    }

    public static Point pointFromPigeon(PlatformDoublePair platformDoublePair, float f10) {
        if (platformDoublePair == null) {
            return null;
        }
        double d10 = f10;
        return new Point((int) (platformDoublePair.getX() * d10), (int) (platformDoublePair.getY() * d10));
    }

    public static Point pointFromPigeon(PlatformPoint platformPoint) {
        return new Point((int) platformPoint.getX(), (int) platformPoint.getY());
    }

    public static PlatformPoint pointToPigeon(Point point) {
        return new PlatformPoint(point.x, point.y);
    }

    public static List<LatLng> pointsFromPigeon(List<PlatformLatLng> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (PlatformLatLng platformLatLng : list) {
            arrayList.add(new LatLng(platformLatLng.getLatitude(), platformLatLng.getLongitude()));
        }
        return arrayList;
    }

    public static E tileFromPigeon(PlatformTile platformTile) {
        return new E((int) platformTile.getWidth(), (int) platformTile.getHeight(), platformTile.getData());
    }

    private static Bitmap toBitmap(byte[] bArr) {
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
        if (bitmapDecodeByteArray != null) {
            return bitmapDecodeByteArray;
        }
        throw new IllegalArgumentException("Unable to decode bytes as a valid bitmap.");
    }

    private static C1015c toBitmapDescriptor(PlatformBitmap platformBitmap, AssetManager assetManager, float f10) {
        return toBitmapDescriptor(platformBitmap, assetManager, f10, new BitmapDescriptorFactoryWrapper());
    }

    private static C1015c toBitmapDescriptor(PlatformBitmap platformBitmap, AssetManager assetManager, float f10, BitmapDescriptorFactoryWrapper bitmapDescriptorFactoryWrapper) {
        Object bitmap = platformBitmap.getBitmap();
        if (bitmap instanceof PlatformBitmapDefaultMarker) {
            PlatformBitmapDefaultMarker platformBitmapDefaultMarker = (PlatformBitmapDefaultMarker) bitmap;
            if (platformBitmapDefaultMarker.getHue() == null) {
                try {
                    x xVar = C1016d.f6228a;
                    C3247p.i(xVar, "IBitmapDescriptorFactory is not initialized");
                    return new C1015c(xVar.zzd());
                } catch (RemoteException e10) {
                    throw new C1037z(e10);
                }
            }
            float fFloatValue = platformBitmapDefaultMarker.getHue().floatValue();
            try {
                x xVar2 = C1016d.f6228a;
                C3247p.i(xVar2, "IBitmapDescriptorFactory is not initialized");
                return new C1015c(xVar2.X(fFloatValue));
            } catch (RemoteException e11) {
                throw new C1037z(e11);
            }
        }
        if (bitmap instanceof PlatformBitmapAsset) {
            PlatformBitmapAsset platformBitmapAsset = (PlatformBitmapAsset) bitmap;
            String name = platformBitmapAsset.getName();
            String pkg = platformBitmapAsset.getPkg();
            return pkg == null ? C1016d.a(FlutterInjector.instance().flutterLoader().getLookupKeyForAsset(name)) : C1016d.a(FlutterInjector.instance().flutterLoader().getLookupKeyForAsset(name, pkg));
        }
        if (bitmap instanceof PlatformBitmapAssetImage) {
            return C1016d.a(FlutterInjector.instance().flutterLoader().getLookupKeyForAsset(((PlatformBitmapAssetImage) bitmap).getName()));
        }
        if (bitmap instanceof PlatformBitmapBytes) {
            return getBitmapFromBytesLegacy((PlatformBitmapBytes) bitmap);
        }
        if (bitmap instanceof PlatformBitmapAssetMap) {
            return getBitmapFromAsset((PlatformBitmapAssetMap) bitmap, assetManager, f10, bitmapDescriptorFactoryWrapper, new FlutterInjectorWrapper());
        }
        if (bitmap instanceof PlatformBitmapBytesMap) {
            return getBitmapFromBytes((PlatformBitmapBytesMap) bitmap, f10, bitmapDescriptorFactoryWrapper);
        }
        if (bitmap instanceof PlatformBitmapPinConfig) {
            return getBitmapFromPinConfigBuilder((PlatformBitmapPinConfig) bitmap, assetManager, f10, bitmapDescriptorFactoryWrapper);
        }
        throw new IllegalArgumentException("PlatformBitmap did not contain a supported subtype.");
    }

    private static List<List<LatLng>> toHoles(List<List<PlatformLatLng>> list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<List<PlatformLatLng>> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(pointsFromPigeon(it.next()));
        }
        return arrayList;
    }

    private static int toInt(Object obj) {
        return ((Number) obj).intValue();
    }

    public static MapsInitializer.Renderer toMapRendererType(PlatformRendererType platformRendererType) {
        if (platformRendererType == null) {
            return null;
        }
        int i10 = AnonymousClass1.$SwitchMap$io$flutter$plugins$googlemaps$PlatformRendererType[platformRendererType.ordinal()];
        if (i10 == 1) {
            return MapsInitializer.Renderer.LATEST;
        }
        if (i10 == 2) {
            return MapsInitializer.Renderer.LEGACY;
        }
        throw new IncompatibleClassChangeError();
    }

    public static int toMapType(@NonNull PlatformMapType platformMapType) {
        int i10 = AnonymousClass1.$SwitchMap$io$flutter$plugins$googlemaps$PlatformMapType[platformMapType.ordinal()];
        if (i10 == 1) {
            return 0;
        }
        int i11 = 2;
        if (i10 == 2) {
            return 1;
        }
        if (i10 != 3) {
            i11 = 4;
            if (i10 == 4) {
                return 3;
            }
            if (i10 != 5) {
                throw new IncompatibleClassChangeError();
            }
        }
        return i11;
    }

    private static Bitmap toScaledBitmap(Bitmap bitmap, float f10) {
        return (Math.abs(f10 - 1.0f) <= 0.001f || f10 <= 0.0f) ? bitmap : toScaledBitmap(bitmap, (int) (bitmap.getWidth() * f10), (int) (bitmap.getHeight() * f10));
    }

    private static Bitmap toScaledBitmap(Bitmap bitmap, int i10, int i11) {
        if (i10 <= 0 || i11 <= 0) {
            return bitmap;
        }
        return (bitmap.getWidth() == i10 && bitmap.getHeight() == i11) ? bitmap : Bitmap.createScaledBitmap(bitmap, i10, i11, true);
    }

    public static List<p135i8.c> weightedDataFromPigeon(List<PlatformWeightedLatLng> list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<PlatformWeightedLatLng> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(weightedLatLngFromPigeon(it.next()));
        }
        return arrayList;
    }

    public static p135i8.c weightedLatLngFromPigeon(PlatformWeightedLatLng platformWeightedLatLng) {
        return new p135i8.c(latLngFromPigeon(platformWeightedLatLng.getPoint()), platformWeightedLatLng.getWeight());
    }
}
