package io.flutter.plugins.googlemaps;

import F2.C;
import V2.A;
import V2.r;
import V2.u;
import V2.y;
import X2.AbstractC0263i4;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Point;
import android.os.Parcel;
import android.os.RemoteException;
import c3.C0741a;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import d3.C1274a;
import e3.C1305B;
import e3.C1308c;
import e3.C1309d;
import e3.C1310e;
import e3.C1313h;
import e3.m;
import e3.q;
import e3.s;
import e3.x;
import io.flutter.FlutterInjector;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;
import x3.InterfaceC1882a;

/* loaded from: classes.dex */
class Convert {
    static final /* synthetic */ boolean $assertionsDisabled = false;

    /* renamed from: io.flutter.plugins.googlemaps.Convert$1, reason: invalid class name */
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
        public C1308c fromAsset(String str) {
            return AbstractC0263i4.a(str);
        }

        public C1308c fromBitmap(Bitmap bitmap) {
            return AbstractC0263i4.b(bitmap);
        }

        public C1308c fromPinConfig(s sVar) {
            try {
                u uVar = AbstractC0263i4.f3939a;
                C.i(uVar, "IBitmapDescriptorFactory is not initialized");
                V2.s sVar2 = (V2.s) uVar;
                Parcel K5 = sVar2.K();
                r.c(K5, sVar);
                Parcel f6 = sVar2.f(K5, 8);
                O2.a M5 = O2.b.M(f6.readStrongBinder());
                f6.recycle();
                return new C1308c(M5);
            } catch (RemoteException e6) {
                throw new x(e6);
            }
        }
    }

    public static class FlutterInjectorWrapper {
        public String getLookupKeyForAsset(String str) {
            return FlutterInjector.instance().flutterLoader().getLookupKeyForAsset(str);
        }
    }

    private static <T> void applyIfNotNull(T t3, Consumer<T> consumer) {
        if (t3 != null) {
            consumer.accept(t3);
        }
    }

    public static PlatformDoublePair buildGroundOverlayAnchorForPigeon(e3.k kVar) {
        LatLng c6 = kVar.c();
        LatLngBounds a3 = kVar.a();
        LatLng latLng = a3.f8016T;
        double d4 = latLng.f8013S;
        LatLng latLng2 = a3.f8015S;
        double d6 = latLng2.f8013S;
        double d7 = 1.0d - ((c6.f8013S - d6) / (d4 - d6));
        double d8 = latLng2.f8014T;
        double d9 = latLng.f8014T;
        double d10 = d8 <= d9 ? d9 - d8 : 360.0d - (d8 - d9);
        double d11 = c6.f8014T;
        if (d11 < d8) {
            d11 += 360.0d;
        }
        return new PlatformDoublePair((d11 - d8) / d10, d7);
    }

    private static e3.r buildPinGlyph(PlatformBitmapPinConfig platformBitmapPinConfig, AssetManager assetManager, float f6, BitmapDescriptorFactoryWrapper bitmapDescriptorFactoryWrapper) {
        String glyphText = platformBitmapPinConfig.getGlyphText();
        if (glyphText != null) {
            Integer nullableColor = nullableColor(platformBitmapPinConfig.getGlyphTextColor());
            return nullableColor != null ? new e3.r(glyphText, nullableColor.intValue()) : new e3.r(glyphText, -16777216);
        }
        PlatformBitmap glyphBitmap = platformBitmapPinConfig.getGlyphBitmap();
        if (glyphBitmap == null) {
            Integer nullableColor2 = nullableColor(platformBitmapPinConfig.getGlyphColor());
            if (nullableColor2 != null) {
                return new e3.r(nullableColor2.intValue());
            }
            return null;
        }
        C1308c bitmapDescriptor = toBitmapDescriptor(glyphBitmap, assetManager, f6, bitmapDescriptorFactoryWrapper);
        e3.r rVar = new e3.r();
        rVar.f8700U = -5041134;
        rVar.f8701V = -16777216;
        rVar.f8699T = bitmapDescriptor;
        return rVar;
    }

    public static CameraPosition cameraPositionFromPigeon(PlatformCameraPosition platformCameraPosition) {
        float bearing = (float) platformCameraPosition.getBearing();
        LatLng latLngFromPigeon = latLngFromPigeon(platformCameraPosition.getTarget());
        C.i(latLngFromPigeon, "location must not be null.");
        return new CameraPosition(latLngFromPigeon, (float) platformCameraPosition.getZoom(), (float) platformCameraPosition.getTilt(), bearing);
    }

    public static PlatformCameraPosition cameraPositionToPigeon(CameraPosition cameraPosition) {
        return new PlatformCameraPosition(cameraPosition.f8012V, latLngToPigeon(cameraPosition.f8009S), cameraPosition.f8011U, cameraPosition.f8010T);
    }

    public static C0741a cameraUpdateFromPigeon(PlatformCameraUpdate platformCameraUpdate, float f6) {
        Object cameraUpdate = platformCameraUpdate.getCameraUpdate();
        if (cameraUpdate instanceof PlatformCameraUpdateNewCameraPosition) {
            CameraPosition cameraPositionFromPigeon = cameraPositionFromPigeon(((PlatformCameraUpdateNewCameraPosition) cameraUpdate).getCameraPosition());
            C.i(cameraPositionFromPigeon, "cameraPosition must not be null");
            try {
                C1274a b2 = c3.r.b();
                Parcel K5 = b2.K();
                r.c(K5, cameraPositionFromPigeon);
                Parcel f7 = b2.f(K5, 7);
                O2.a M5 = O2.b.M(f7.readStrongBinder());
                f7.recycle();
                return new C0741a(M5);
            } catch (RemoteException e6) {
                throw new x(e6);
            }
        }
        if (cameraUpdate instanceof PlatformCameraUpdateNewLatLng) {
            LatLng latLngFromPigeon = latLngFromPigeon(((PlatformCameraUpdateNewLatLng) cameraUpdate).getLatLng());
            C.i(latLngFromPigeon, "latLng must not be null");
            try {
                C1274a b4 = c3.r.b();
                Parcel K6 = b4.K();
                r.c(K6, latLngFromPigeon);
                Parcel f8 = b4.f(K6, 8);
                O2.a M6 = O2.b.M(f8.readStrongBinder());
                f8.recycle();
                return new C0741a(M6);
            } catch (RemoteException e7) {
                throw new x(e7);
            }
        }
        if (cameraUpdate instanceof PlatformCameraUpdateNewLatLngZoom) {
            PlatformCameraUpdateNewLatLngZoom platformCameraUpdateNewLatLngZoom = (PlatformCameraUpdateNewLatLngZoom) cameraUpdate;
            LatLng latLngFromPigeon2 = latLngFromPigeon(platformCameraUpdateNewLatLngZoom.getLatLng());
            float zoom = (float) platformCameraUpdateNewLatLngZoom.getZoom();
            C.i(latLngFromPigeon2, "latLng must not be null");
            try {
                C1274a b6 = c3.r.b();
                Parcel K7 = b6.K();
                r.c(K7, latLngFromPigeon2);
                K7.writeFloat(zoom);
                Parcel f9 = b6.f(K7, 9);
                O2.a M7 = O2.b.M(f9.readStrongBinder());
                f9.recycle();
                return new C0741a(M7);
            } catch (RemoteException e8) {
                throw new x(e8);
            }
        }
        if (cameraUpdate instanceof PlatformCameraUpdateNewLatLngBounds) {
            PlatformCameraUpdateNewLatLngBounds platformCameraUpdateNewLatLngBounds = (PlatformCameraUpdateNewLatLngBounds) cameraUpdate;
            LatLngBounds latLngBoundsFromPigeon = latLngBoundsFromPigeon(platformCameraUpdateNewLatLngBounds.getBounds());
            int padding = (int) (platformCameraUpdateNewLatLngBounds.getPadding() * f6);
            C.i(latLngBoundsFromPigeon, "bounds must not be null");
            try {
                C1274a b7 = c3.r.b();
                Parcel K8 = b7.K();
                r.c(K8, latLngBoundsFromPigeon);
                K8.writeInt(padding);
                Parcel f10 = b7.f(K8, 10);
                O2.a M8 = O2.b.M(f10.readStrongBinder());
                f10.recycle();
                return new C0741a(M8);
            } catch (RemoteException e9) {
                throw new x(e9);
            }
        }
        if (cameraUpdate instanceof PlatformCameraUpdateScrollBy) {
            PlatformCameraUpdateScrollBy platformCameraUpdateScrollBy = (PlatformCameraUpdateScrollBy) cameraUpdate;
            float dx = ((float) platformCameraUpdateScrollBy.getDx()) * f6;
            float dy = ((float) platformCameraUpdateScrollBy.getDy()) * f6;
            try {
                C1274a b8 = c3.r.b();
                Parcel K9 = b8.K();
                K9.writeFloat(dx);
                K9.writeFloat(dy);
                Parcel f11 = b8.f(K9, 3);
                O2.a M9 = O2.b.M(f11.readStrongBinder());
                f11.recycle();
                return new C0741a(M9);
            } catch (RemoteException e10) {
                throw new x(e10);
            }
        }
        if (cameraUpdate instanceof PlatformCameraUpdateZoomBy) {
            PlatformCameraUpdateZoomBy platformCameraUpdateZoomBy = (PlatformCameraUpdateZoomBy) cameraUpdate;
            Point pointFromPigeon = pointFromPigeon(platformCameraUpdateZoomBy.getFocus(), f6);
            if (pointFromPigeon == null) {
                float amount = (float) platformCameraUpdateZoomBy.getAmount();
                try {
                    C1274a b9 = c3.r.b();
                    Parcel K10 = b9.K();
                    K10.writeFloat(amount);
                    Parcel f12 = b9.f(K10, 5);
                    O2.a M10 = O2.b.M(f12.readStrongBinder());
                    f12.recycle();
                    return new C0741a(M10);
                } catch (RemoteException e11) {
                    throw new x(e11);
                }
            }
            float amount2 = (float) platformCameraUpdateZoomBy.getAmount();
            try {
                C1274a b10 = c3.r.b();
                int i5 = pointFromPigeon.x;
                int i6 = pointFromPigeon.y;
                Parcel K11 = b10.K();
                K11.writeFloat(amount2);
                K11.writeInt(i5);
                K11.writeInt(i6);
                Parcel f13 = b10.f(K11, 6);
                O2.a M11 = O2.b.M(f13.readStrongBinder());
                f13.recycle();
                return new C0741a(M11);
            } catch (RemoteException e12) {
                throw new x(e12);
            }
        }
        if (cameraUpdate instanceof PlatformCameraUpdateZoomTo) {
            float zoom2 = (float) ((PlatformCameraUpdateZoomTo) cameraUpdate).getZoom();
            try {
                C1274a b11 = c3.r.b();
                Parcel K12 = b11.K();
                K12.writeFloat(zoom2);
                Parcel f14 = b11.f(K12, 4);
                O2.a M12 = O2.b.M(f14.readStrongBinder());
                f14.recycle();
                return new C0741a(M12);
            } catch (RemoteException e13) {
                throw new x(e13);
            }
        }
        if (!(cameraUpdate instanceof PlatformCameraUpdateZoom)) {
            throw new IllegalArgumentException("PlatformCameraUpdate's cameraUpdate field must be one of the PlatformCameraUpdate... case classes.");
        }
        if (((PlatformCameraUpdateZoom) cameraUpdate).getOut()) {
            try {
                C1274a b12 = c3.r.b();
                Parcel f15 = b12.f(b12.K(), 2);
                O2.a M13 = O2.b.M(f15.readStrongBinder());
                f15.recycle();
                return new C0741a(M13);
            } catch (RemoteException e14) {
                throw new x(e14);
            }
        }
        try {
            C1274a b13 = c3.r.b();
            Parcel f16 = b13.f(b13.K(), 1);
            O2.a M14 = O2.b.M(f16.readStrongBinder());
            f16.recycle();
            return new C0741a(M14);
        } catch (RemoteException e15) {
            throw new x(e15);
        }
    }

    private static C1310e capFromPigeon(PlatformCap platformCap, AssetManager assetManager, float f6) {
        int i5 = AnonymousClass1.$SwitchMap$io$flutter$plugins$googlemaps$PlatformCapType[platformCap.getType().ordinal()];
        if (i5 == 1) {
            return new C1309d(0);
        }
        if (i5 == 2) {
            return new C1309d(1);
        }
        if (i5 == 3) {
            return new C1309d(2);
        }
        if (i5 != 4) {
            throw new IncompatibleClassChangeError();
        }
        if (platformCap.getRefWidth() != null) {
            return new C1313h(toBitmapDescriptor(platformCap.getBitmapDescriptor(), assetManager, f6), platformCap.getRefWidth().floatValue());
        }
        throw new IllegalArgumentException("A Custom Cap must specify a refWidth value.");
    }

    public static PlatformCluster clusterToPigeon(String str, InterfaceC1882a interfaceC1882a) {
        int c6 = interfaceC1882a.c();
        String[] strArr = new String[c6];
        MarkerBuilder[] markerBuilderArr = (MarkerBuilder[]) interfaceC1882a.b().toArray(new MarkerBuilder[c6]);
        m a3 = LatLngBounds.a();
        for (int i5 = 0; i5 < c6; i5++) {
            MarkerBuilder markerBuilder = markerBuilderArr[i5];
            a3.b(markerBuilder.getPosition());
            strArr[i5] = markerBuilder.markerId();
        }
        return new PlatformCluster(str, latLngToPigeon(interfaceC1882a.getPosition()), latLngBoundsToPigeon(a3.a()), Arrays.asList(strArr));
    }

    public static int collisionBehaviorFromPigeon(PlatformMarkerCollisionBehavior platformMarkerCollisionBehavior) {
        int i5 = AnonymousClass1.$SwitchMap$io$flutter$plugins$googlemaps$PlatformMarkerCollisionBehavior[platformMarkerCollisionBehavior.ordinal()];
        if (i5 == 1) {
            return 0;
        }
        if (i5 == 2) {
            return 2;
        }
        if (i5 == 3) {
            return 1;
        }
        throw new IncompatibleClassChangeError();
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x004e, code lost:
    
        r7 = toInt(java.lang.Double.valueOf(r1.doubleValue() * r9));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static e3.C1308c getBitmapFromAsset(io.flutter.plugins.googlemaps.PlatformBitmapAssetMap r7, android.content.res.AssetManager r8, float r9, io.flutter.plugins.googlemaps.Convert.BitmapDescriptorFactoryWrapper r10, io.flutter.plugins.googlemaps.Convert.FlutterInjectorWrapper r11) {
        /*
            java.lang.String r0 = r7.getAssetName()
            java.lang.String r11 = r11.getLookupKeyForAsset(r0)
            io.flutter.plugins.googlemaps.PlatformMapBitmapScaling r1 = r7.getBitmapScaling()
            int[] r2 = io.flutter.plugins.googlemaps.Convert.AnonymousClass1.$SwitchMap$io$flutter$plugins$googlemaps$PlatformMapBitmapScaling
            int r1 = r1.ordinal()
            r1 = r2[r1]
            r2 = 1
            if (r1 == r2) goto L1c
            e3.c r7 = r10.fromAsset(r11)
            return r7
        L1c:
            java.lang.Double r1 = r7.getWidth()
            java.lang.Double r2 = r7.getHeight()
            java.io.InputStream r8 = r8.open(r11)     // Catch: java.lang.Exception -> L46
            android.graphics.Bitmap r11 = android.graphics.BitmapFactory.decodeStream(r8)     // Catch: java.lang.Throwable -> L4a
            if (r1 != 0) goto L4c
            if (r2 == 0) goto L31
            goto L4c
        L31:
            double r1 = (double) r9     // Catch: java.lang.Throwable -> L4a
            double r3 = r7.getImagePixelRatio()     // Catch: java.lang.Throwable -> L4a
            double r1 = r1 / r3
            float r7 = (float) r1     // Catch: java.lang.Throwable -> L4a
            android.graphics.Bitmap r7 = toScaledBitmap(r11, r7)     // Catch: java.lang.Throwable -> L4a
            e3.c r7 = r10.fromBitmap(r7)     // Catch: java.lang.Throwable -> L4a
            if (r8 == 0) goto L49
        L42:
            r8.close()     // Catch: java.lang.Exception -> L46
            return r7
        L46:
            r7 = move-exception
            goto Lb2
        L49:
            return r7
        L4a:
            r7 = move-exception
            goto La7
        L4c:
            if (r1 == 0) goto L5d
            double r3 = r1.doubleValue()     // Catch: java.lang.Throwable -> L4a
            double r5 = (double) r9     // Catch: java.lang.Throwable -> L4a
            double r3 = r3 * r5
            java.lang.Double r7 = java.lang.Double.valueOf(r3)     // Catch: java.lang.Throwable -> L4a
            int r7 = toInt(r7)     // Catch: java.lang.Throwable -> L4a
            goto L61
        L5d:
            int r7 = r11.getWidth()     // Catch: java.lang.Throwable -> L4a
        L61:
            if (r2 == 0) goto L72
            double r3 = r2.doubleValue()     // Catch: java.lang.Throwable -> L4a
            double r5 = (double) r9     // Catch: java.lang.Throwable -> L4a
            double r3 = r3 * r5
            java.lang.Double r9 = java.lang.Double.valueOf(r3)     // Catch: java.lang.Throwable -> L4a
            int r9 = toInt(r9)     // Catch: java.lang.Throwable -> L4a
            goto L76
        L72:
            int r9 = r11.getHeight()     // Catch: java.lang.Throwable -> L4a
        L76:
            if (r1 == 0) goto L89
            if (r2 != 0) goto L89
            int r9 = r11.getHeight()     // Catch: java.lang.Throwable -> L4a
            double r1 = (double) r9     // Catch: java.lang.Throwable -> L4a
            int r9 = r11.getWidth()     // Catch: java.lang.Throwable -> L4a
            double r3 = (double) r9     // Catch: java.lang.Throwable -> L4a
            double r1 = r1 / r3
            double r3 = (double) r7     // Catch: java.lang.Throwable -> L4a
            double r3 = r3 * r1
            int r9 = (int) r3     // Catch: java.lang.Throwable -> L4a
            goto L9b
        L89:
            if (r2 == 0) goto L9b
            if (r1 != 0) goto L9b
            int r7 = r11.getWidth()     // Catch: java.lang.Throwable -> L4a
            double r1 = (double) r7     // Catch: java.lang.Throwable -> L4a
            int r7 = r11.getHeight()     // Catch: java.lang.Throwable -> L4a
            double r3 = (double) r7     // Catch: java.lang.Throwable -> L4a
            double r1 = r1 / r3
            double r3 = (double) r9     // Catch: java.lang.Throwable -> L4a
            double r3 = r3 * r1
            int r7 = (int) r3     // Catch: java.lang.Throwable -> L4a
        L9b:
            android.graphics.Bitmap r7 = toScaledBitmap(r11, r7, r9)     // Catch: java.lang.Throwable -> L4a
            e3.c r7 = r10.fromBitmap(r7)     // Catch: java.lang.Throwable -> L4a
            if (r8 == 0) goto La6
            goto L42
        La6:
            return r7
        La7:
            if (r8 == 0) goto Lb1
            r8.close()     // Catch: java.lang.Throwable -> Lad
            goto Lb1
        Lad:
            r8 = move-exception
            r7.addSuppressed(r8)     // Catch: java.lang.Exception -> L46
        Lb1:
            throw r7     // Catch: java.lang.Exception -> L46
        Lb2:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r9 = "'asset' cannot open asset: "
            java.lang.String r9 = u.AbstractC1781v.d(r9, r0)
            r8.<init>(r9, r7)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: io.flutter.plugins.googlemaps.Convert.getBitmapFromAsset(io.flutter.plugins.googlemaps.PlatformBitmapAssetMap, android.content.res.AssetManager, float, io.flutter.plugins.googlemaps.Convert$BitmapDescriptorFactoryWrapper, io.flutter.plugins.googlemaps.Convert$FlutterInjectorWrapper):e3.c");
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x003b, code lost:
    
        r7 = toInt(java.lang.Double.valueOf(r1.doubleValue() * r8));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static e3.C1308c getBitmapFromBytes(io.flutter.plugins.googlemaps.PlatformBitmapBytesMap r7, float r8, io.flutter.plugins.googlemaps.Convert.BitmapDescriptorFactoryWrapper r9) {
        /*
            byte[] r0 = r7.getByteData()     // Catch: java.lang.Exception -> L91
            android.graphics.Bitmap r0 = toBitmap(r0)     // Catch: java.lang.Exception -> L91
            io.flutter.plugins.googlemaps.PlatformMapBitmapScaling r1 = r7.getBitmapScaling()     // Catch: java.lang.Exception -> L91
            int[] r2 = io.flutter.plugins.googlemaps.Convert.AnonymousClass1.$SwitchMap$io$flutter$plugins$googlemaps$PlatformMapBitmapScaling     // Catch: java.lang.Exception -> L91
            int r1 = r1.ordinal()     // Catch: java.lang.Exception -> L91
            r1 = r2[r1]     // Catch: java.lang.Exception -> L91
            r2 = 1
            if (r1 == r2) goto L1c
            e3.c r7 = r9.fromBitmap(r0)     // Catch: java.lang.Exception -> L91
            return r7
        L1c:
            java.lang.Double r1 = r7.getWidth()     // Catch: java.lang.Exception -> L91
            java.lang.Double r2 = r7.getHeight()     // Catch: java.lang.Exception -> L91
            if (r1 != 0) goto L39
            if (r2 == 0) goto L29
            goto L39
        L29:
            double r1 = (double) r8     // Catch: java.lang.Exception -> L91
            double r7 = r7.getImagePixelRatio()     // Catch: java.lang.Exception -> L91
            double r1 = r1 / r7
            float r7 = (float) r1     // Catch: java.lang.Exception -> L91
            android.graphics.Bitmap r7 = toScaledBitmap(r0, r7)     // Catch: java.lang.Exception -> L91
            e3.c r7 = r9.fromBitmap(r7)     // Catch: java.lang.Exception -> L91
            return r7
        L39:
            if (r1 == 0) goto L4a
            double r3 = r1.doubleValue()     // Catch: java.lang.Exception -> L91
            double r5 = (double) r8     // Catch: java.lang.Exception -> L91
            double r3 = r3 * r5
            java.lang.Double r7 = java.lang.Double.valueOf(r3)     // Catch: java.lang.Exception -> L91
            int r7 = toInt(r7)     // Catch: java.lang.Exception -> L91
            goto L4e
        L4a:
            int r7 = r0.getWidth()     // Catch: java.lang.Exception -> L91
        L4e:
            if (r2 == 0) goto L5f
            double r3 = r2.doubleValue()     // Catch: java.lang.Exception -> L91
            double r5 = (double) r8     // Catch: java.lang.Exception -> L91
            double r3 = r3 * r5
            java.lang.Double r8 = java.lang.Double.valueOf(r3)     // Catch: java.lang.Exception -> L91
            int r8 = toInt(r8)     // Catch: java.lang.Exception -> L91
            goto L63
        L5f:
            int r8 = r0.getHeight()     // Catch: java.lang.Exception -> L91
        L63:
            if (r1 == 0) goto L76
            if (r2 != 0) goto L76
            int r8 = r0.getHeight()     // Catch: java.lang.Exception -> L91
            double r1 = (double) r8     // Catch: java.lang.Exception -> L91
            int r8 = r0.getWidth()     // Catch: java.lang.Exception -> L91
            double r3 = (double) r8     // Catch: java.lang.Exception -> L91
            double r1 = r1 / r3
            double r3 = (double) r7     // Catch: java.lang.Exception -> L91
            double r3 = r3 * r1
            int r8 = (int) r3     // Catch: java.lang.Exception -> L91
            goto L88
        L76:
            if (r2 == 0) goto L88
            if (r1 != 0) goto L88
            int r7 = r0.getWidth()     // Catch: java.lang.Exception -> L91
            double r1 = (double) r7     // Catch: java.lang.Exception -> L91
            int r7 = r0.getHeight()     // Catch: java.lang.Exception -> L91
            double r3 = (double) r7     // Catch: java.lang.Exception -> L91
            double r1 = r1 / r3
            double r3 = (double) r8     // Catch: java.lang.Exception -> L91
            double r3 = r3 * r1
            int r7 = (int) r3     // Catch: java.lang.Exception -> L91
        L88:
            android.graphics.Bitmap r7 = toScaledBitmap(r0, r7, r8)     // Catch: java.lang.Exception -> L91
            e3.c r7 = r9.fromBitmap(r7)     // Catch: java.lang.Exception -> L91
            return r7
        L91:
            r7 = move-exception
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r9 = "Unable to interpret bytes as a valid image."
            r8.<init>(r9, r7)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: io.flutter.plugins.googlemaps.Convert.getBitmapFromBytes(io.flutter.plugins.googlemaps.PlatformBitmapBytesMap, float, io.flutter.plugins.googlemaps.Convert$BitmapDescriptorFactoryWrapper):e3.c");
    }

    private static C1308c getBitmapFromBytesLegacy(PlatformBitmapBytes platformBitmapBytes) {
        try {
            return AbstractC0263i4.b(toBitmap(platformBitmapBytes.getByteData()));
        } catch (Exception e6) {
            throw new IllegalArgumentException("Unable to interpret bytes as a valid image.", e6);
        }
    }

    public static C1308c getBitmapFromPinConfigBuilder(PlatformBitmapPinConfig platformBitmapPinConfig, AssetManager assetManager, float f6, BitmapDescriptorFactoryWrapper bitmapDescriptorFactoryWrapper) {
        try {
            return bitmapDescriptorFactoryWrapper.fromPinConfig(getPinConfigFromPlatformPinConfig(platformBitmapPinConfig, assetManager, f6, bitmapDescriptorFactoryWrapper));
        } catch (x | IllegalArgumentException e6) {
            throw new IllegalArgumentException("Unable to interpret pin config as a valid image.", e6);
        }
    }

    public static s getPinConfigFromPlatformPinConfig(PlatformBitmapPinConfig platformBitmapPinConfig, AssetManager assetManager, float f6, BitmapDescriptorFactoryWrapper bitmapDescriptorFactoryWrapper) {
        Integer nullableColor = nullableColor(platformBitmapPinConfig.getBackgroundColor());
        Integer nullableColor2 = nullableColor(platformBitmapPinConfig.getBorderColor());
        e3.r buildPinGlyph = buildPinGlyph(platformBitmapPinConfig, assetManager, f6, bitmapDescriptorFactoryWrapper);
        final B2.r rVar = new B2.r();
        rVar.f378b = -1424587;
        rVar.f379c = -3857889;
        rVar.f380d = new e3.r(-5041134);
        final int i5 = 0;
        applyIfNotNull(nullableColor, new Consumer() { // from class: io.flutter.plugins.googlemaps.b
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                switch (i5) {
                    case 0:
                        rVar.f378b = ((Integer) obj).intValue();
                        break;
                    case 1:
                        rVar.f379c = ((Integer) obj).intValue();
                        break;
                    default:
                        rVar.f380d = (e3.r) obj;
                        break;
                }
            }
        });
        final int i6 = 1;
        applyIfNotNull(nullableColor2, new Consumer() { // from class: io.flutter.plugins.googlemaps.b
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                switch (i6) {
                    case 0:
                        rVar.f378b = ((Integer) obj).intValue();
                        break;
                    case 1:
                        rVar.f379c = ((Integer) obj).intValue();
                        break;
                    default:
                        rVar.f380d = (e3.r) obj;
                        break;
                }
            }
        });
        final int i7 = 2;
        applyIfNotNull(buildPinGlyph, new Consumer() { // from class: io.flutter.plugins.googlemaps.b
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                switch (i7) {
                    case 0:
                        rVar.f378b = ((Integer) obj).intValue();
                        break;
                    case 1:
                        rVar.f379c = ((Integer) obj).intValue();
                        break;
                    default:
                        rVar.f380d = (e3.r) obj;
                        break;
                }
            }
        });
        return new s(rVar.f378b, rVar.f379c, (e3.r) rVar.f380d);
    }

    public static C3.b gradientFromPigeon(PlatformHeatmapGradient platformHeatmapGradient) {
        List<PlatformColor> colors = platformHeatmapGradient.getColors();
        int[] iArr = new int[colors.size()];
        for (int i5 = 0; i5 < colors.size(); i5++) {
            iArr[i5] = (int) colors.get(i5).getArgbValue();
        }
        List<Double> startPoints = platformHeatmapGradient.getStartPoints();
        float[] fArr = new float[startPoints.size()];
        for (int i6 = 0; i6 < startPoints.size(); i6++) {
            fArr[i6] = startPoints.get(i6).floatValue();
        }
        return new C3.b(iArr, fArr, (int) platformHeatmapGradient.getColorMapSize());
    }

    public static PlatformGroundOverlay groundOverlayToPigeon(e3.k kVar, String str, boolean z2) {
        PlatformLatLngBounds platformLatLngBounds;
        A a3;
        Double d4;
        PlatformDoublePair platformDoublePair;
        Double d6;
        double d7;
        double d8;
        long j;
        boolean z6;
        PlatformBitmap platformBitmap = new PlatformBitmap(new PlatformBitmapBytesMap(new byte[]{0}, PlatformMapBitmapScaling.NONE, 1.0d, null, null));
        PlatformLatLng platformLatLng = null;
        if (z2) {
            platformLatLngBounds = latLngBoundsToPigeon(kVar.a());
        } else {
            platformLatLngBounds = null;
            platformLatLng = latLngToPigeon(kVar.c());
        }
        kVar.getClass();
        A a6 = kVar.f8659a;
        try {
            y yVar = (y) a6;
            Parcel f6 = yVar.f(yVar.K(), 7);
            float readFloat = f6.readFloat();
            f6.recycle();
            Double valueOf = Double.valueOf(readFloat);
            try {
                y yVar2 = (y) a6;
                Parcel f7 = yVar2.f(yVar2.K(), 8);
                float readFloat2 = f7.readFloat();
                f7.recycle();
                Double valueOf2 = Double.valueOf(readFloat2);
                PlatformDoublePair buildGroundOverlayAnchorForPigeon = buildGroundOverlayAnchorForPigeon(kVar);
                try {
                    y yVar3 = (y) a6;
                    Parcel f8 = yVar3.f(yVar3.K(), 18);
                    float readFloat3 = f8.readFloat();
                    f8.recycle();
                    double d9 = readFloat3;
                    try {
                        y yVar4 = (y) a6;
                        Parcel f9 = yVar4.f(yVar4.K(), 12);
                        float readFloat4 = f9.readFloat();
                        f9.recycle();
                        double d10 = readFloat4;
                        try {
                            y yVar5 = (y) a6;
                            Parcel f10 = yVar5.f(yVar5.K(), 14);
                            float readFloat5 = f10.readFloat();
                            f10.recycle();
                            long j6 = (long) readFloat5;
                            try {
                                y yVar6 = (y) a6;
                                Parcel f11 = yVar6.f(yVar6.K(), 16);
                                int i5 = r.f3530a;
                                if (f11.readInt() != 0) {
                                    a3 = a6;
                                    d4 = valueOf;
                                    platformDoublePair = buildGroundOverlayAnchorForPigeon;
                                    d6 = valueOf2;
                                    d7 = d9;
                                    d8 = d10;
                                    j = j6;
                                    z6 = true;
                                } else {
                                    a3 = a6;
                                    d4 = valueOf;
                                    platformDoublePair = buildGroundOverlayAnchorForPigeon;
                                    d6 = valueOf2;
                                    d7 = d9;
                                    d8 = d10;
                                    j = j6;
                                    z6 = false;
                                }
                                f11.recycle();
                                try {
                                    y yVar7 = (y) a3;
                                    Parcel f12 = yVar7.f(yVar7.K(), 23);
                                    boolean z7 = f12.readInt() != 0;
                                    f12.recycle();
                                    return new PlatformGroundOverlay(str, platformBitmap, platformLatLng, platformLatLngBounds, d4, d6, platformDoublePair, d7, d8, j, z6, z7);
                                } catch (RemoteException e6) {
                                    throw new x(e6);
                                }
                            } catch (RemoteException e7) {
                                throw new x(e7);
                            }
                        } catch (RemoteException e8) {
                            throw new x(e8);
                        }
                    } catch (RemoteException e9) {
                        throw new x(e9);
                    }
                } catch (RemoteException e10) {
                    throw new x(e10);
                }
            } catch (RemoteException e11) {
                throw new x(e11);
            }
        } catch (RemoteException e12) {
            throw new x(e12);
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

    public static String interpretGroundOverlayOptions(PlatformGroundOverlay platformGroundOverlay, GroundOverlaySink groundOverlaySink, AssetManager assetManager, float f6, BitmapDescriptorFactoryWrapper bitmapDescriptorFactoryWrapper) {
        groundOverlaySink.setTransparency((float) platformGroundOverlay.getTransparency());
        groundOverlaySink.setZIndex(platformGroundOverlay.getZIndex());
        groundOverlaySink.setVisible(platformGroundOverlay.getVisible());
        if (platformGroundOverlay.getAnchor() != null) {
            groundOverlaySink.setAnchor((float) platformGroundOverlay.getAnchor().getX(), (float) platformGroundOverlay.getAnchor().getY());
        }
        groundOverlaySink.setBearing((float) platformGroundOverlay.getBearing());
        groundOverlaySink.setClickable(platformGroundOverlay.getClickable());
        groundOverlaySink.setImage(toBitmapDescriptor(platformGroundOverlay.getImage(), assetManager, f6, bitmapDescriptorFactoryWrapper));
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

    public static void interpretMapConfiguration(PlatformMapConfiguration platformMapConfiguration, GoogleMapOptionsSink googleMapOptionsSink) {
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

    public static void interpretMarkerOptions(PlatformMarker platformMarker, MarkerOptionsSink markerOptionsSink, AssetManager assetManager, float f6, BitmapDescriptorFactoryWrapper bitmapDescriptorFactoryWrapper) {
        markerOptionsSink.setAlpha((float) platformMarker.getAlpha());
        markerOptionsSink.setAnchor((float) platformMarker.getAnchor().getX(), (float) platformMarker.getAnchor().getY());
        markerOptionsSink.setConsumeTapEvents(platformMarker.getConsumeTapEvents());
        markerOptionsSink.setDraggable(platformMarker.getDraggable());
        markerOptionsSink.setFlat(platformMarker.getFlat());
        markerOptionsSink.setIcon(toBitmapDescriptor(platformMarker.getIcon(), assetManager, f6, bitmapDescriptorFactoryWrapper));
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

    public static String interpretPolylineOptions(PlatformPolyline platformPolyline, PolylineOptionsSink polylineOptionsSink, AssetManager assetManager, float f6) {
        polylineOptionsSink.setConsumeTapEvents(platformPolyline.getConsumesTapEvents());
        polylineOptionsSink.setColor((int) platformPolyline.getColor().getArgbValue());
        polylineOptionsSink.setEndCap(capFromPigeon(platformPolyline.getEndCap(), assetManager, f6));
        polylineOptionsSink.setStartCap(capFromPigeon(platformPolyline.getStartCap(), assetManager, f6));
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
        int i5 = AnonymousClass1.$SwitchMap$io$flutter$plugins$googlemaps$PlatformJointType[platformJointType.ordinal()];
        if (i5 == 1) {
            return 0;
        }
        if (i5 == 2) {
            return 1;
        }
        if (i5 == 3) {
            return 2;
        }
        throw new IncompatibleClassChangeError();
    }

    public static LatLngBounds latLngBoundsFromPigeon(PlatformLatLngBounds platformLatLngBounds) {
        return new LatLngBounds(latLngFromPigeon(platformLatLngBounds.getSouthwest()), latLngFromPigeon(platformLatLngBounds.getNortheast()));
    }

    public static PlatformLatLngBounds latLngBoundsToPigeon(LatLngBounds latLngBounds) {
        return new PlatformLatLngBounds(latLngToPigeon(latLngBounds.f8016T), latLngToPigeon(latLngBounds.f8015S));
    }

    public static LatLng latLngFromPigeon(PlatformLatLng platformLatLng) {
        return new LatLng(platformLatLng.getLatitude(), platformLatLng.getLongitude());
    }

    public static PlatformLatLng latLngToPigeon(LatLng latLng) {
        return new PlatformLatLng(latLng.f8013S, latLng.f8014T);
    }

    private static Integer nullableColor(PlatformColor platformColor) {
        if (platformColor == null) {
            return null;
        }
        return Integer.valueOf((int) platformColor.getArgbValue());
    }

    private static Float nullableDoubleToFloat(Double d4) {
        if (d4 == null) {
            return null;
        }
        return Float.valueOf(d4.floatValue());
    }

    private static List<q> patternFromPigeon(List<PlatformPatternItem> list) {
        if (list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (PlatformPatternItem platformPatternItem : list) {
            int i5 = AnonymousClass1.$SwitchMap$io$flutter$plugins$googlemaps$PlatformPatternItemType[platformPatternItem.getType().ordinal()];
            if (i5 == 1) {
                arrayList.add(new e3.j(1, null));
            } else if (i5 == 2) {
                arrayList.add(new e3.i(platformPatternItem.getLength().floatValue(), 0));
            } else if (i5 == 3) {
                arrayList.add(new e3.i(platformPatternItem.getLength().floatValue(), 1));
            }
        }
        return arrayList;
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

    public static C1305B tileFromPigeon(PlatformTile platformTile) {
        return new C1305B(platformTile.getData(), (int) platformTile.getWidth(), (int) platformTile.getHeight());
    }

    private static Bitmap toBitmap(byte[] bArr) {
        Bitmap decodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
        if (decodeByteArray != null) {
            return decodeByteArray;
        }
        throw new IllegalArgumentException("Unable to decode bytes as a valid bitmap.");
    }

    private static C1308c toBitmapDescriptor(PlatformBitmap platformBitmap, AssetManager assetManager, float f6) {
        return toBitmapDescriptor(platformBitmap, assetManager, f6, new BitmapDescriptorFactoryWrapper());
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

    public static c3.q toMapRendererType(PlatformRendererType platformRendererType) {
        if (platformRendererType == null) {
            return null;
        }
        int i5 = AnonymousClass1.$SwitchMap$io$flutter$plugins$googlemaps$PlatformRendererType[platformRendererType.ordinal()];
        if (i5 == 1) {
            return c3.q.f6540T;
        }
        if (i5 == 2) {
            return c3.q.f6539S;
        }
        throw new IncompatibleClassChangeError();
    }

    public static int toMapType(PlatformMapType platformMapType) {
        int i5 = AnonymousClass1.$SwitchMap$io$flutter$plugins$googlemaps$PlatformMapType[platformMapType.ordinal()];
        if (i5 == 1) {
            return 0;
        }
        if (i5 == 2) {
            return 1;
        }
        if (i5 == 3) {
            return 2;
        }
        if (i5 == 4) {
            return 3;
        }
        if (i5 == 5) {
            return 4;
        }
        throw new IncompatibleClassChangeError();
    }

    private static Bitmap toScaledBitmap(Bitmap bitmap, float f6) {
        return (Math.abs(f6 - 1.0f) <= 0.001f || f6 <= 0.0f) ? bitmap : toScaledBitmap(bitmap, (int) (bitmap.getWidth() * f6), (int) (bitmap.getHeight() * f6));
    }

    public static List<C3.f> weightedDataFromPigeon(List<PlatformWeightedLatLng> list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<PlatformWeightedLatLng> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(weightedLatLngFromPigeon(it.next()));
        }
        return arrayList;
    }

    public static C3.f weightedLatLngFromPigeon(PlatformWeightedLatLng platformWeightedLatLng) {
        return new C3.f(latLngFromPigeon(platformWeightedLatLng.getPoint()), platformWeightedLatLng.getWeight());
    }

    public static Point pointFromPigeon(PlatformDoublePair platformDoublePair, float f6) {
        if (platformDoublePair == null) {
            return null;
        }
        double d4 = f6;
        return new Point((int) (platformDoublePair.getX() * d4), (int) (platformDoublePair.getY() * d4));
    }

    private static C1308c toBitmapDescriptor(PlatformBitmap platformBitmap, AssetManager assetManager, float f6, BitmapDescriptorFactoryWrapper bitmapDescriptorFactoryWrapper) {
        Object bitmap = platformBitmap.getBitmap();
        if (!(bitmap instanceof PlatformBitmapDefaultMarker)) {
            if (bitmap instanceof PlatformBitmapAsset) {
                PlatformBitmapAsset platformBitmapAsset = (PlatformBitmapAsset) bitmap;
                String name = platformBitmapAsset.getName();
                String pkg = platformBitmapAsset.getPkg();
                return pkg == null ? AbstractC0263i4.a(FlutterInjector.instance().flutterLoader().getLookupKeyForAsset(name)) : AbstractC0263i4.a(FlutterInjector.instance().flutterLoader().getLookupKeyForAsset(name, pkg));
            }
            if (bitmap instanceof PlatformBitmapAssetImage) {
                return AbstractC0263i4.a(FlutterInjector.instance().flutterLoader().getLookupKeyForAsset(((PlatformBitmapAssetImage) bitmap).getName()));
            }
            if (bitmap instanceof PlatformBitmapBytes) {
                return getBitmapFromBytesLegacy((PlatformBitmapBytes) bitmap);
            }
            if (bitmap instanceof PlatformBitmapAssetMap) {
                return getBitmapFromAsset((PlatformBitmapAssetMap) bitmap, assetManager, f6, bitmapDescriptorFactoryWrapper, new FlutterInjectorWrapper());
            }
            if (bitmap instanceof PlatformBitmapBytesMap) {
                return getBitmapFromBytes((PlatformBitmapBytesMap) bitmap, f6, bitmapDescriptorFactoryWrapper);
            }
            if (bitmap instanceof PlatformBitmapPinConfig) {
                return getBitmapFromPinConfigBuilder((PlatformBitmapPinConfig) bitmap, assetManager, f6, bitmapDescriptorFactoryWrapper);
            }
            throw new IllegalArgumentException("PlatformBitmap did not contain a supported subtype.");
        }
        PlatformBitmapDefaultMarker platformBitmapDefaultMarker = (PlatformBitmapDefaultMarker) bitmap;
        if (platformBitmapDefaultMarker.getHue() == null) {
            try {
                u uVar = AbstractC0263i4.f3939a;
                C.i(uVar, "IBitmapDescriptorFactory is not initialized");
                V2.s sVar = (V2.s) uVar;
                Parcel f7 = sVar.f(sVar.K(), 4);
                O2.a M5 = O2.b.M(f7.readStrongBinder());
                f7.recycle();
                return new C1308c(M5);
            } catch (RemoteException e6) {
                throw new x(e6);
            }
        }
        float floatValue = platformBitmapDefaultMarker.getHue().floatValue();
        try {
            u uVar2 = AbstractC0263i4.f3939a;
            C.i(uVar2, "IBitmapDescriptorFactory is not initialized");
            V2.s sVar2 = (V2.s) uVar2;
            Parcel K5 = sVar2.K();
            K5.writeFloat(floatValue);
            Parcel f8 = sVar2.f(K5, 5);
            O2.a M6 = O2.b.M(f8.readStrongBinder());
            f8.recycle();
            return new C1308c(M6);
        } catch (RemoteException e7) {
            throw new x(e7);
        }
    }

    private static Bitmap toScaledBitmap(Bitmap bitmap, int i5, int i6) {
        return (i5 <= 0 || i6 <= 0) ? bitmap : (bitmap.getWidth() == i5 && bitmap.getHeight() == i6) ? bitmap : Bitmap.createScaledBitmap(bitmap, i5, i6, true);
    }
}
