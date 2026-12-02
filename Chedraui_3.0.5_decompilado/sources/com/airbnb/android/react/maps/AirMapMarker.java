package com.airbnb.android.react.maps;

import android.animation.ObjectAnimator;
import android.animation.TypeEvaluator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.Property;
import android.view.View;
import android.widget.LinearLayout;
import com.airbnb.android.react.maps.AirMapMarkerManager;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.controller.ControllerListener;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.GenericDraweeHierarchyBuilder;
import com.facebook.drawee.view.DraweeHolder;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.image.CloseableStaticBitmap;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.ViewProps;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.model.BitmapDescriptor;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;
import javax.annotation.Nullable;

/* loaded from: classes.dex */
public class AirMapMarker extends AirMapFeature {
    private boolean anchorIsSet;
    private float anchorX;
    private float anchorY;
    private boolean calloutAnchorIsSet;
    private float calloutAnchorX;
    private float calloutAnchorY;
    private AirMapCallout calloutView;
    private final Context context;
    private DataSource<CloseableReference<CloseableImage>> dataSource;
    private boolean draggable;
    private boolean flat;
    private boolean hasCustomMarkerView;
    private boolean hasViewChanges;
    private int height;
    private Bitmap iconBitmap;
    private BitmapDescriptor iconBitmapDescriptor;
    private String identifier;
    private String imageUri;
    private final DraweeHolder<?> logoHolder;
    private Bitmap mLastBitmapCreated;
    private final ControllerListener<ImageInfo> mLogoControllerListener;
    private Marker marker;
    private float markerHue;
    private final AirMapMarkerManager markerManager;
    private MarkerOptions markerOptions;
    private float opacity;
    private LatLng position;
    private float rotation;
    private String snippet;
    private String title;
    private boolean tracksViewChanges;
    private boolean tracksViewChangesActive;
    private int width;
    private View wrappedCalloutView;
    private int zIndex;

    public AirMapMarker(Context context, AirMapMarkerManager markerManager) {
        super(context);
        this.markerHue = 0.0f;
        this.rotation = 0.0f;
        this.flat = false;
        this.draggable = false;
        this.zIndex = 0;
        this.opacity = 1.0f;
        this.tracksViewChanges = true;
        this.tracksViewChangesActive = false;
        this.hasViewChanges = true;
        this.hasCustomMarkerView = false;
        this.mLogoControllerListener = new BaseControllerListener<ImageInfo>() { // from class: com.airbnb.android.react.maps.AirMapMarker.1
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public void onFinalImageSet(String id, @Nullable final ImageInfo imageInfo, @Nullable Animatable animatable) {
                CloseableReference closeableReference;
                Throwable th;
                Bitmap underlyingBitmap;
                try {
                    closeableReference = (CloseableReference) AirMapMarker.this.dataSource.getResult();
                    if (closeableReference != null) {
                        try {
                            CloseableImage closeableImage = (CloseableImage) closeableReference.get();
                            if (closeableImage != null && (closeableImage instanceof CloseableStaticBitmap) && (underlyingBitmap = ((CloseableStaticBitmap) closeableImage).getUnderlyingBitmap()) != null) {
                                Bitmap copy = underlyingBitmap.copy(Bitmap.Config.ARGB_8888, true);
                                AirMapMarker.this.iconBitmap = copy;
                                AirMapMarker.this.iconBitmapDescriptor = BitmapDescriptorFactory.fromBitmap(copy);
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            AirMapMarker.this.dataSource.close();
                            if (closeableReference != null) {
                                CloseableReference.closeSafely((CloseableReference<?>) closeableReference);
                            }
                            throw th;
                        }
                    }
                    AirMapMarker.this.dataSource.close();
                    if (closeableReference != null) {
                        CloseableReference.closeSafely((CloseableReference<?>) closeableReference);
                    }
                    if (AirMapMarker.this.markerManager != null && AirMapMarker.this.imageUri != null) {
                        AirMapMarker.this.markerManager.getSharedIcon(AirMapMarker.this.imageUri).updateIcon(AirMapMarker.this.iconBitmapDescriptor, AirMapMarker.this.iconBitmap);
                    }
                    AirMapMarker.this.update(true);
                } catch (Throwable th3) {
                    closeableReference = null;
                    th = th3;
                }
            }
        };
        this.mLastBitmapCreated = null;
        this.context = context;
        this.markerManager = markerManager;
        DraweeHolder<?> create = DraweeHolder.create(createDraweeHierarchy(), context);
        this.logoHolder = create;
        create.onAttach();
    }

    public AirMapMarker(Context context, MarkerOptions options, AirMapMarkerManager markerManager) {
        super(context);
        this.markerHue = 0.0f;
        this.rotation = 0.0f;
        this.flat = false;
        this.draggable = false;
        this.zIndex = 0;
        this.opacity = 1.0f;
        this.tracksViewChanges = true;
        this.tracksViewChangesActive = false;
        this.hasViewChanges = true;
        this.hasCustomMarkerView = false;
        this.mLogoControllerListener = new BaseControllerListener<ImageInfo>() { // from class: com.airbnb.android.react.maps.AirMapMarker.1
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public void onFinalImageSet(String id, @Nullable final ImageInfo imageInfo, @Nullable Animatable animatable) {
                CloseableReference closeableReference;
                Throwable th;
                Bitmap underlyingBitmap;
                try {
                    closeableReference = (CloseableReference) AirMapMarker.this.dataSource.getResult();
                    if (closeableReference != null) {
                        try {
                            CloseableImage closeableImage = (CloseableImage) closeableReference.get();
                            if (closeableImage != null && (closeableImage instanceof CloseableStaticBitmap) && (underlyingBitmap = ((CloseableStaticBitmap) closeableImage).getUnderlyingBitmap()) != null) {
                                Bitmap copy = underlyingBitmap.copy(Bitmap.Config.ARGB_8888, true);
                                AirMapMarker.this.iconBitmap = copy;
                                AirMapMarker.this.iconBitmapDescriptor = BitmapDescriptorFactory.fromBitmap(copy);
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            AirMapMarker.this.dataSource.close();
                            if (closeableReference != null) {
                                CloseableReference.closeSafely((CloseableReference<?>) closeableReference);
                            }
                            throw th;
                        }
                    }
                    AirMapMarker.this.dataSource.close();
                    if (closeableReference != null) {
                        CloseableReference.closeSafely((CloseableReference<?>) closeableReference);
                    }
                    if (AirMapMarker.this.markerManager != null && AirMapMarker.this.imageUri != null) {
                        AirMapMarker.this.markerManager.getSharedIcon(AirMapMarker.this.imageUri).updateIcon(AirMapMarker.this.iconBitmapDescriptor, AirMapMarker.this.iconBitmap);
                    }
                    AirMapMarker.this.update(true);
                } catch (Throwable th3) {
                    closeableReference = null;
                    th = th3;
                }
            }
        };
        this.mLastBitmapCreated = null;
        this.context = context;
        this.markerManager = markerManager;
        DraweeHolder<?> create = DraweeHolder.create(createDraweeHierarchy(), context);
        this.logoHolder = create;
        create.onAttach();
        this.position = options.getPosition();
        setAnchor(options.getAnchorU(), options.getAnchorV());
        setCalloutAnchor(options.getInfoWindowAnchorU(), options.getInfoWindowAnchorV());
        setTitle(options.getTitle());
        setSnippet(options.getSnippet());
        setRotation(options.getRotation());
        setFlat(options.isFlat());
        setDraggable(options.isDraggable());
        setZIndex(Math.round(options.getZIndex()));
        setAlpha(options.getAlpha());
        this.iconBitmapDescriptor = options.getIcon();
    }

    private GenericDraweeHierarchy createDraweeHierarchy() {
        return new GenericDraweeHierarchyBuilder(getResources()).setActualImageScaleType(ScalingUtils.ScaleType.FIT_CENTER).setFadeDuration(0).build();
    }

    public void setCoordinate(ReadableMap coordinate) {
        LatLng latLng = new LatLng(coordinate.getDouble("latitude"), coordinate.getDouble("longitude"));
        this.position = latLng;
        Marker marker = this.marker;
        if (marker != null) {
            marker.setPosition(latLng);
        }
        update(false);
    }

    public void setIdentifier(String identifier) {
        this.identifier = identifier;
        update(false);
    }

    public String getIdentifier() {
        return this.identifier;
    }

    public void setTitle(String title) {
        this.title = title;
        Marker marker = this.marker;
        if (marker != null) {
            marker.setTitle(title);
        }
        update(false);
    }

    public void setSnippet(String snippet) {
        this.snippet = snippet;
        Marker marker = this.marker;
        if (marker != null) {
            marker.setSnippet(snippet);
        }
        update(false);
    }

    @Override // android.view.View
    public void setRotation(float rotation) {
        this.rotation = rotation;
        Marker marker = this.marker;
        if (marker != null) {
            marker.setRotation(rotation);
        }
        update(false);
    }

    public void setFlat(boolean flat) {
        this.flat = flat;
        Marker marker = this.marker;
        if (marker != null) {
            marker.setFlat(flat);
        }
        update(false);
    }

    public void setDraggable(boolean draggable) {
        this.draggable = draggable;
        Marker marker = this.marker;
        if (marker != null) {
            marker.setDraggable(draggable);
        }
        update(false);
    }

    public void setZIndex(int zIndex) {
        this.zIndex = zIndex;
        Marker marker = this.marker;
        if (marker != null) {
            marker.setZIndex(zIndex);
        }
        update(false);
    }

    public void setOpacity(float opacity) {
        this.opacity = opacity;
        Marker marker = this.marker;
        if (marker != null) {
            marker.setAlpha(opacity);
        }
        update(false);
    }

    public void setMarkerHue(float markerHue) {
        this.markerHue = markerHue;
        update(false);
    }

    public void setAnchor(double x, double y) {
        this.anchorIsSet = true;
        float f = (float) x;
        this.anchorX = f;
        float f2 = (float) y;
        this.anchorY = f2;
        Marker marker = this.marker;
        if (marker != null) {
            marker.setAnchor(f, f2);
        }
        update(false);
    }

    public void setCalloutAnchor(double x, double y) {
        this.calloutAnchorIsSet = true;
        float f = (float) x;
        this.calloutAnchorX = f;
        float f2 = (float) y;
        this.calloutAnchorY = f2;
        Marker marker = this.marker;
        if (marker != null) {
            marker.setInfoWindowAnchor(f, f2);
        }
        update(false);
    }

    public void setTracksViewChanges(boolean tracksViewChanges) {
        this.tracksViewChanges = tracksViewChanges;
        updateTracksViewChanges();
    }

    private void updateTracksViewChanges() {
        boolean z = this.tracksViewChanges && this.hasCustomMarkerView && this.marker != null;
        if (z == this.tracksViewChangesActive) {
            return;
        }
        this.tracksViewChangesActive = z;
        if (z) {
            ViewChangesTracker.getInstance().addMarker(this);
        } else {
            ViewChangesTracker.getInstance().removeMarker(this);
            updateMarkerIcon();
        }
    }

    public boolean updateCustomForTracking() {
        if (!this.tracksViewChangesActive) {
            return false;
        }
        updateMarkerIcon();
        return true;
    }

    public void updateMarkerIcon() {
        Marker marker = this.marker;
        if (marker == null) {
            return;
        }
        if (!this.hasCustomMarkerView) {
            this.hasViewChanges = false;
        }
        if (marker != null) {
            marker.setIcon(getIcon());
        }
    }

    public LatLng interpolate(float fraction, LatLng a, LatLng b) {
        double d = fraction;
        return new LatLng(((b.latitude - a.latitude) * d) + a.latitude, ((b.longitude - a.longitude) * d) + a.longitude);
    }

    public void animateToCoodinate(LatLng finalPosition, Integer duration) {
        ObjectAnimator ofObject = ObjectAnimator.ofObject(this.marker, (Property<Marker, V>) Property.of(Marker.class, LatLng.class, ViewProps.POSITION), new TypeEvaluator<LatLng>() { // from class: com.airbnb.android.react.maps.AirMapMarker.2
            @Override // android.animation.TypeEvaluator
            public LatLng evaluate(float fraction, LatLng startValue, LatLng endValue) {
                return AirMapMarker.this.interpolate(fraction, startValue, endValue);
            }
        }, finalPosition);
        ofObject.setDuration(duration.intValue());
        ofObject.start();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setImage(String uri) {
        boolean z;
        this.hasViewChanges = true;
        AirMapMarkerManager airMapMarkerManager = this.markerManager;
        if (airMapMarkerManager != null) {
            String str = this.imageUri;
            if (str != null) {
                airMapMarkerManager.getSharedIcon(str).removeMarker(this);
                this.markerManager.removeSharedIconIfEmpty(this.imageUri);
            }
            if (uri != null) {
                AirMapMarkerManager.AirMapMarkerSharedIcon sharedIcon = this.markerManager.getSharedIcon(uri);
                sharedIcon.addMarker(this);
                z = sharedIcon.shouldLoadImage();
                this.imageUri = uri;
                if (z) {
                    return;
                }
                if (uri == null) {
                    this.iconBitmapDescriptor = null;
                    update(true);
                    return;
                }
                if (uri.startsWith("http://") || uri.startsWith("https://") || uri.startsWith("file://") || uri.startsWith("asset://") || uri.startsWith("data:")) {
                    ImageRequest build = ImageRequestBuilder.newBuilderWithSource(Uri.parse(uri)).build();
                    this.dataSource = Fresco.getImagePipeline().fetchDecodedImage(build, this);
                    this.logoHolder.setController(Fresco.newDraweeControllerBuilder().setImageRequest(build).setControllerListener(this.mLogoControllerListener).setOldController(this.logoHolder.getController()).build());
                    return;
                }
                BitmapDescriptor bitmapDescriptorByName = getBitmapDescriptorByName(uri);
                this.iconBitmapDescriptor = bitmapDescriptorByName;
                if (bitmapDescriptorByName != null) {
                    int drawableResourceByName = getDrawableResourceByName(uri);
                    Bitmap decodeResource = BitmapFactory.decodeResource(getResources(), drawableResourceByName);
                    this.iconBitmap = decodeResource;
                    if (decodeResource == null) {
                        Drawable drawable = getResources().getDrawable(drawableResourceByName);
                        this.iconBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
                        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
                        drawable.draw(new Canvas(this.iconBitmap));
                    }
                }
                AirMapMarkerManager airMapMarkerManager2 = this.markerManager;
                if (airMapMarkerManager2 != null && uri != null) {
                    airMapMarkerManager2.getSharedIcon(uri).updateIcon(this.iconBitmapDescriptor, this.iconBitmap);
                }
                update(true);
                return;
            }
        }
        z = true;
        this.imageUri = uri;
        if (z) {
        }
    }

    public void setIconBitmapDescriptor(BitmapDescriptor bitmapDescriptor, Bitmap bitmap) {
        this.iconBitmapDescriptor = bitmapDescriptor;
        this.iconBitmap = bitmap;
        this.hasViewChanges = true;
        update(true);
    }

    public void setIconBitmap(Bitmap bitmap) {
        this.iconBitmap = bitmap;
    }

    public MarkerOptions getMarkerOptions() {
        if (this.markerOptions == null) {
            this.markerOptions = new MarkerOptions();
        }
        fillMarkerOptions(this.markerOptions);
        return this.markerOptions;
    }

    @Override // android.view.ViewGroup
    public void addView(View child, int index) {
        super.addView(child, index);
        if (!(child instanceof AirMapCallout)) {
            this.hasCustomMarkerView = true;
            updateTracksViewChanges();
        }
        update(true);
    }

    @Override // com.facebook.react.views.view.ReactViewGroup, android.view.View, android.view.ViewParent
    public void requestLayout() {
        super.requestLayout();
        if (getChildCount() == 0 && this.hasCustomMarkerView) {
            this.hasCustomMarkerView = false;
            clearDrawableCache();
            updateTracksViewChanges();
            update(true);
        }
    }

    @Override // com.airbnb.android.react.maps.AirMapFeature
    public Object getFeature() {
        return this.marker;
    }

    @Override // com.airbnb.android.react.maps.AirMapFeature
    public void addToMap(GoogleMap map) {
        this.marker = map.addMarker(getMarkerOptions());
        updateTracksViewChanges();
    }

    @Override // com.airbnb.android.react.maps.AirMapFeature
    public void removeFromMap(GoogleMap map) {
        Marker marker = this.marker;
        if (marker == null) {
            return;
        }
        marker.remove();
        this.marker = null;
        updateTracksViewChanges();
    }

    private BitmapDescriptor getIcon() {
        if (this.hasCustomMarkerView) {
            if (this.iconBitmapDescriptor != null) {
                Bitmap createDrawable = createDrawable();
                Bitmap createBitmap = Bitmap.createBitmap(Math.max(this.iconBitmap.getWidth(), createDrawable.getWidth()), Math.max(this.iconBitmap.getHeight(), createDrawable.getHeight()), this.iconBitmap.getConfig());
                Canvas canvas = new Canvas(createBitmap);
                canvas.drawBitmap(this.iconBitmap, 0.0f, 0.0f, (Paint) null);
                canvas.drawBitmap(createDrawable, 0.0f, 0.0f, (Paint) null);
                return BitmapDescriptorFactory.fromBitmap(createBitmap);
            }
            return BitmapDescriptorFactory.fromBitmap(createDrawable());
        }
        BitmapDescriptor bitmapDescriptor = this.iconBitmapDescriptor;
        return bitmapDescriptor != null ? bitmapDescriptor : BitmapDescriptorFactory.defaultMarker(this.markerHue);
    }

    private MarkerOptions fillMarkerOptions(MarkerOptions options) {
        options.position(this.position);
        if (this.anchorIsSet) {
            options.anchor(this.anchorX, this.anchorY);
        }
        if (this.calloutAnchorIsSet) {
            options.infoWindowAnchor(this.calloutAnchorX, this.calloutAnchorY);
        }
        options.title(this.title);
        options.snippet(this.snippet);
        options.rotation(this.rotation);
        options.flat(this.flat);
        options.draggable(this.draggable);
        options.zIndex(this.zIndex);
        options.alpha(this.opacity);
        options.icon(getIcon());
        return options;
    }

    public void update(boolean updateIcon) {
        if (this.marker == null) {
            return;
        }
        if (updateIcon) {
            updateMarkerIcon();
        }
        if (this.anchorIsSet) {
            this.marker.setAnchor(this.anchorX, this.anchorY);
        } else {
            this.marker.setAnchor(0.5f, 1.0f);
        }
        if (this.calloutAnchorIsSet) {
            this.marker.setInfoWindowAnchor(this.calloutAnchorX, this.calloutAnchorY);
        } else {
            this.marker.setInfoWindowAnchor(0.5f, 0.0f);
        }
    }

    public void update(int width, int height) {
        this.width = width;
        this.height = height;
        update(true);
    }

    private void clearDrawableCache() {
        this.mLastBitmapCreated = null;
    }

    private Bitmap createDrawable() {
        int i = this.width;
        if (i <= 0) {
            i = 100;
        }
        int i2 = this.height;
        int i3 = i2 > 0 ? i2 : 100;
        buildDrawingCache();
        Bitmap bitmap = this.mLastBitmapCreated;
        if (bitmap == null || bitmap.isRecycled() || bitmap.getWidth() != i || bitmap.getHeight() != i3) {
            bitmap = Bitmap.createBitmap(i, i3, Bitmap.Config.ARGB_8888);
            this.mLastBitmapCreated = bitmap;
        } else {
            bitmap.eraseColor(0);
        }
        draw(new Canvas(bitmap));
        return bitmap;
    }

    public void setCalloutView(AirMapCallout view) {
        this.calloutView = view;
    }

    public AirMapCallout getCalloutView() {
        return this.calloutView;
    }

    public View getCallout() {
        if (this.calloutView == null) {
            return null;
        }
        if (this.wrappedCalloutView == null) {
            wrapCalloutView();
        }
        if (this.calloutView.getTooltip()) {
            return this.wrappedCalloutView;
        }
        return null;
    }

    public View getInfoContents() {
        if (this.calloutView == null) {
            return null;
        }
        if (this.wrappedCalloutView == null) {
            wrapCalloutView();
        }
        if (this.calloutView.getTooltip()) {
            return null;
        }
        return this.wrappedCalloutView;
    }

    private void wrapCalloutView() {
        AirMapCallout airMapCallout = this.calloutView;
        if (airMapCallout == null || airMapCallout.getChildCount() == 0) {
            return;
        }
        LinearLayout linearLayout = new LinearLayout(this.context);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(this.calloutView.width, this.calloutView.height, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(this.context);
        linearLayout2.setOrientation(0);
        linearLayout2.setLayoutParams(new LinearLayout.LayoutParams(this.calloutView.width, this.calloutView.height, 0.0f));
        linearLayout.addView(linearLayout2);
        linearLayout2.addView(this.calloutView);
        this.wrappedCalloutView = linearLayout;
    }

    private int getDrawableResourceByName(String name) {
        return getResources().getIdentifier(name, "drawable", getContext().getPackageName());
    }

    private BitmapDescriptor getBitmapDescriptorByName(String name) {
        return BitmapDescriptorFactory.fromResource(getDrawableResourceByName(name));
    }
}
