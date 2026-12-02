package com.huawei.hms.maps.internal;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import com.huawei.hms.feature.dynamic.IObjectWrapper;
import com.huawei.hms.maps.model.LatLng;
import com.huawei.hms.maps.model.StreetViewPanoramaCamera;
import com.huawei.hms.maps.model.StreetViewPanoramaLocation;
import com.huawei.hms.maps.model.StreetViewPanoramaOrientation;
import com.huawei.hms.maps.model.StreetViewSource;

/* loaded from: classes5.dex */
public interface IStreetViewPanoramaDelegate extends IInterface {

    /* loaded from: classes5.dex */
    public static abstract class Stub extends Binder implements IStreetViewPanoramaDelegate {

        /* loaded from: classes5.dex */
        private static class Proxy implements IStreetViewPanoramaDelegate {
            private IBinder a;

            Proxy(IBinder iBinder) {
                this.a = iBinder;
            }

            @Override // com.huawei.hms.maps.internal.IStreetViewPanoramaDelegate
            public void animateTo(StreetViewPanoramaCamera streetViewPanoramaCamera, long j) {
                com.huawei.hms.maps.model.internal.mab.a(this.a, "com.huawei.hms.maps.internal.IStreetViewPanoramaDelegate", 1, Long.valueOf(j), streetViewPanoramaCamera);
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.a;
            }

            @Override // com.huawei.hms.maps.internal.IStreetViewPanoramaDelegate
            public void enablePanning(boolean z) {
                com.huawei.hms.maps.model.internal.mab.a(z, this.a, "com.huawei.hms.maps.internal.IStreetViewPanoramaDelegate", 2);
            }

            @Override // com.huawei.hms.maps.internal.IStreetViewPanoramaDelegate
            public void enableStreetNames(boolean z) {
                com.huawei.hms.maps.model.internal.mab.a(z, this.a, "com.huawei.hms.maps.internal.IStreetViewPanoramaDelegate", 3);
            }

            @Override // com.huawei.hms.maps.internal.IStreetViewPanoramaDelegate
            public void enableUserNavigation(boolean z) {
                com.huawei.hms.maps.model.internal.mab.a(z, this.a, "com.huawei.hms.maps.internal.IStreetViewPanoramaDelegate", 4);
            }

            @Override // com.huawei.hms.maps.internal.IStreetViewPanoramaDelegate
            public void enableZoom(boolean z) {
                com.huawei.hms.maps.model.internal.mab.a(z, this.a, "com.huawei.hms.maps.internal.IStreetViewPanoramaDelegate", 5);
            }

            public String getInterfaceDescriptor() {
                return "com.huawei.hms.maps.internal.IStreetViewPanoramaDelegate";
            }

            @Override // com.huawei.hms.maps.internal.IStreetViewPanoramaDelegate
            public StreetViewPanoramaLocation getLocation() {
                return null;
            }

            @Override // com.huawei.hms.maps.internal.IStreetViewPanoramaDelegate
            public StreetViewPanoramaCamera getPanoramaCamera() {
                return null;
            }

            @Override // com.huawei.hms.maps.internal.IStreetViewPanoramaDelegate
            public StreetViewPanoramaLocation getStreetViewPanoramaLocation() {
                return null;
            }

            @Override // com.huawei.hms.maps.internal.IStreetViewPanoramaDelegate
            public boolean isPanningGesturesEnabled() {
                return com.huawei.hms.maps.model.internal.mab.a(this.a, "com.huawei.hms.maps.internal.IStreetViewPanoramaDelegate", 8);
            }

            @Override // com.huawei.hms.maps.internal.IStreetViewPanoramaDelegate
            public boolean isStreetNamesEnabled() {
                return com.huawei.hms.maps.model.internal.mab.a(this.a, "com.huawei.hms.maps.internal.IStreetViewPanoramaDelegate", 9);
            }

            @Override // com.huawei.hms.maps.internal.IStreetViewPanoramaDelegate
            public boolean isUserNavigationEnabled() {
                return com.huawei.hms.maps.model.internal.mab.a(this.a, "com.huawei.hms.maps.internal.IStreetViewPanoramaDelegate", 10);
            }

            @Override // com.huawei.hms.maps.internal.IStreetViewPanoramaDelegate
            public boolean isZoomGesturesEnabled() {
                return com.huawei.hms.maps.model.internal.mab.a(this.a, "com.huawei.hms.maps.internal.IStreetViewPanoramaDelegate", 11);
            }

            @Override // com.huawei.hms.maps.internal.IStreetViewPanoramaDelegate
            public IObjectWrapper orientationToPoint(StreetViewPanoramaOrientation streetViewPanoramaOrientation) {
                return IObjectWrapper.Stub.asInterface(com.huawei.hms.maps.model.internal.mab.a(this.a, "com.huawei.hms.maps.internal.IStreetViewPanoramaDelegate", 12, streetViewPanoramaOrientation));
            }

            @Override // com.huawei.hms.maps.internal.IStreetViewPanoramaDelegate
            public StreetViewPanoramaOrientation pointToOrientation(IObjectWrapper iObjectWrapper) {
                return null;
            }

            @Override // com.huawei.hms.maps.internal.IStreetViewPanoramaDelegate
            public void setOnStreetViewPanoramaCameraChangeListener(IOnStreetViewPanoramaCameraChangeListener iOnStreetViewPanoramaCameraChangeListener) {
                com.huawei.hms.maps.model.internal.mab.a(this.a, "com.huawei.hms.maps.internal.IStreetViewPanoramaDelegate", 14, iOnStreetViewPanoramaCameraChangeListener != null ? iOnStreetViewPanoramaCameraChangeListener.asBinder() : null);
            }

            @Override // com.huawei.hms.maps.internal.IStreetViewPanoramaDelegate
            public void setOnStreetViewPanoramaChangeListener(IOnStreetViewPanoramaChangeListener iOnStreetViewPanoramaChangeListener) {
                com.huawei.hms.maps.model.internal.mab.a(this.a, "com.huawei.hms.maps.internal.IStreetViewPanoramaDelegate", 15, iOnStreetViewPanoramaChangeListener != null ? iOnStreetViewPanoramaChangeListener.asBinder() : null);
            }

            @Override // com.huawei.hms.maps.internal.IStreetViewPanoramaDelegate
            public void setOnStreetViewPanoramaClickListener(IOnStreetViewPanoramaClickListener iOnStreetViewPanoramaClickListener) {
                com.huawei.hms.maps.model.internal.mab.a(this.a, "com.huawei.hms.maps.internal.IStreetViewPanoramaDelegate", 16, iOnStreetViewPanoramaClickListener != null ? iOnStreetViewPanoramaClickListener.asBinder() : null);
            }

            @Override // com.huawei.hms.maps.internal.IStreetViewPanoramaDelegate
            public void setOnStreetViewPanoramaLongClickListener(IOnStreetViewPanoramaLongClickListener iOnStreetViewPanoramaLongClickListener) {
                com.huawei.hms.maps.model.internal.mab.a(this.a, "com.huawei.hms.maps.internal.IStreetViewPanoramaDelegate", 17, iOnStreetViewPanoramaLongClickListener != null ? iOnStreetViewPanoramaLongClickListener.asBinder() : null);
            }

            @Override // com.huawei.hms.maps.internal.IStreetViewPanoramaDelegate
            public void setPanningGesturesEnabled(boolean z) {
                com.huawei.hms.maps.model.internal.mab.a(z, this.a, "com.huawei.hms.maps.internal.IStreetViewPanoramaDelegate", 24);
            }

            @Override // com.huawei.hms.maps.internal.IStreetViewPanoramaDelegate
            public void setPosition(LatLng latLng) {
                com.huawei.hms.maps.model.internal.mab.a(this.a, "com.huawei.hms.maps.internal.IStreetViewPanoramaDelegate", 18, latLng);
            }

            @Override // com.huawei.hms.maps.internal.IStreetViewPanoramaDelegate
            public void setPositionWithID(String str) {
                com.huawei.hms.maps.model.internal.mab.a(str, this.a, "com.huawei.hms.maps.internal.IStreetViewPanoramaDelegate", 19);
            }

            @Override // com.huawei.hms.maps.internal.IStreetViewPanoramaDelegate
            public void setPositionWithRadius(LatLng latLng, int i) {
                com.huawei.hms.maps.model.internal.mab.a(this.a, "com.huawei.hms.maps.internal.IStreetViewPanoramaDelegate", 20, Integer.valueOf(i), latLng);
            }

            @Override // com.huawei.hms.maps.internal.IStreetViewPanoramaDelegate
            public void setPositionWithRadiusAndSource(LatLng latLng, int i, StreetViewSource streetViewSource) {
                com.huawei.hms.maps.model.internal.mab.a(this.a, "com.huawei.hms.maps.internal.IStreetViewPanoramaDelegate", 21, Integer.valueOf(i), latLng, streetViewSource);
            }

            @Override // com.huawei.hms.maps.internal.IStreetViewPanoramaDelegate
            public void setPositionWithSource(LatLng latLng, StreetViewSource streetViewSource) {
                com.huawei.hms.maps.model.internal.mab.a(this.a, "com.huawei.hms.maps.internal.IStreetViewPanoramaDelegate", 21, latLng, streetViewSource);
            }

            @Override // com.huawei.hms.maps.internal.IStreetViewPanoramaDelegate
            public void setStreetNamesEnabled(boolean z) {
                com.huawei.hms.maps.model.internal.mab.a(z, this.a, "com.huawei.hms.maps.internal.IStreetViewPanoramaDelegate", 25);
            }
        }

        public static IStreetViewPanoramaDelegate asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.huawei.hms.maps.internal.IStreetViewPanoramaDelegate");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof IStreetViewPanoramaDelegate)) ? new Proxy(iBinder) : (IStreetViewPanoramaDelegate) queryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }

    void animateTo(StreetViewPanoramaCamera streetViewPanoramaCamera, long j);

    void enablePanning(boolean z);

    void enableStreetNames(boolean z);

    void enableUserNavigation(boolean z);

    void enableZoom(boolean z);

    StreetViewPanoramaLocation getLocation();

    StreetViewPanoramaCamera getPanoramaCamera();

    StreetViewPanoramaLocation getStreetViewPanoramaLocation();

    boolean isPanningGesturesEnabled();

    boolean isStreetNamesEnabled();

    boolean isUserNavigationEnabled();

    boolean isZoomGesturesEnabled();

    IObjectWrapper orientationToPoint(StreetViewPanoramaOrientation streetViewPanoramaOrientation);

    StreetViewPanoramaOrientation pointToOrientation(IObjectWrapper iObjectWrapper);

    void setOnStreetViewPanoramaCameraChangeListener(IOnStreetViewPanoramaCameraChangeListener iOnStreetViewPanoramaCameraChangeListener);

    void setOnStreetViewPanoramaChangeListener(IOnStreetViewPanoramaChangeListener iOnStreetViewPanoramaChangeListener);

    void setOnStreetViewPanoramaClickListener(IOnStreetViewPanoramaClickListener iOnStreetViewPanoramaClickListener);

    void setOnStreetViewPanoramaLongClickListener(IOnStreetViewPanoramaLongClickListener iOnStreetViewPanoramaLongClickListener);

    void setPanningGesturesEnabled(boolean z);

    void setPosition(LatLng latLng);

    void setPositionWithID(String str);

    void setPositionWithRadius(LatLng latLng, int i);

    void setPositionWithRadiusAndSource(LatLng latLng, int i, StreetViewSource streetViewSource);

    void setPositionWithSource(LatLng latLng, StreetViewSource streetViewSource);

    void setStreetNamesEnabled(boolean z);
}
