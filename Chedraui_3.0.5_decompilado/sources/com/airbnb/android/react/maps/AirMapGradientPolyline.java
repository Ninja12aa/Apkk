package com.airbnb.android.react.maps;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import android.util.Log;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.Tile;
import com.google.android.gms.maps.model.TileOverlay;
import com.google.android.gms.maps.model.TileOverlayOptions;
import com.google.android.gms.maps.model.TileProvider;
import com.google.maps.android.SphericalUtil;
import com.google.maps.android.geometry.Point;
import com.google.maps.android.projection.SphericalMercatorProjection;
import java.io.ByteArrayOutputStream;
import java.util.List;

/* loaded from: classes.dex */
public class AirMapGradientPolyline extends AirMapFeature {
    private int[] colors;
    protected final Context context;
    private GoogleMap map;
    private List<LatLng> points;
    private TileOverlay tileOverlay;
    private TileOverlayOptions tileOverlayOptions;
    private AirMapGradientPolylineProvider tileProvider;
    private float width;
    private float zIndex;

    public AirMapGradientPolyline(Context context) {
        super(context);
        this.context = context;
    }

    public void setCoordinates(List<LatLng> coordinates) {
        this.points = coordinates;
        TileOverlay tileOverlay = this.tileOverlay;
        if (tileOverlay != null) {
            tileOverlay.remove();
        }
        GoogleMap googleMap = this.map;
        if (googleMap != null) {
            this.tileOverlay = googleMap.addTileOverlay(createTileOverlayOptions());
        }
    }

    public void setStrokeColors(int[] colors) {
        this.colors = colors;
        TileOverlay tileOverlay = this.tileOverlay;
        if (tileOverlay != null) {
            tileOverlay.remove();
        }
        GoogleMap googleMap = this.map;
        if (googleMap != null) {
            this.tileOverlay = googleMap.addTileOverlay(createTileOverlayOptions());
        }
    }

    public void setZIndex(float zIndex) {
        this.zIndex = zIndex;
        TileOverlay tileOverlay = this.tileOverlay;
        if (tileOverlay != null) {
            tileOverlay.setZIndex(zIndex);
        }
    }

    public void setWidth(float width) {
        this.width = width;
        TileOverlay tileOverlay = this.tileOverlay;
        if (tileOverlay != null) {
            tileOverlay.remove();
        }
        GoogleMap googleMap = this.map;
        if (googleMap != null) {
            this.tileOverlay = googleMap.addTileOverlay(createTileOverlayOptions());
        }
    }

    private TileOverlayOptions createTileOverlayOptions() {
        TileOverlayOptions tileOverlayOptions = new TileOverlayOptions();
        tileOverlayOptions.zIndex(this.zIndex);
        AirMapGradientPolylineProvider airMapGradientPolylineProvider = new AirMapGradientPolylineProvider(this.context, this.points, this.colors, this.width);
        this.tileProvider = airMapGradientPolylineProvider;
        tileOverlayOptions.tileProvider(airMapGradientPolylineProvider);
        return tileOverlayOptions;
    }

    public static int interpolateColor(int[] colors, float proportion) {
        float length = proportion * (colors.length - 1);
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < colors.length; i4++) {
            float max = Math.max(1.0f - Math.abs(length - i4), 0.0f);
            i += (int) (Color.red(colors[i4]) * max);
            i2 += (int) (Color.green(colors[i4]) * max);
            i3 += (int) (Color.blue(colors[i4]) * max);
        }
        return Color.rgb(i, i2, i3);
    }

    /* loaded from: classes.dex */
    public class AirMapGradientPolylineProvider implements TileProvider {
        public static final int BASE_TILE_SIZE = 256;
        protected final int[] colors;
        protected final float density;
        protected final List<LatLng> points;
        protected Point[] projectedPtMids;
        protected Point[] projectedPts;
        protected final SphericalMercatorProjection projection;
        protected final int tileDimension;
        protected LatLng[] trailLatLngs;
        protected final float width;

        public AirMapGradientPolylineProvider(Context context, List<LatLng> points, int[] colors, float width) {
            this.points = points;
            this.colors = colors;
            this.width = width;
            float f = context.getResources().getDisplayMetrics().density;
            this.density = f;
            this.tileDimension = (int) (f * 256.0f);
            this.projection = new SphericalMercatorProjection(256.0d);
            calculatePoints();
        }

        public void calculatePoints() {
            this.trailLatLngs = new LatLng[this.points.size()];
            this.projectedPts = new Point[this.points.size()];
            this.projectedPtMids = new Point[Math.max(this.points.size() - 1, 0)];
            for (int i = 0; i < this.points.size(); i++) {
                LatLng latLng = this.points.get(i);
                this.trailLatLngs[i] = latLng;
                this.projectedPts[i] = this.projection.toPoint(latLng);
                if (i > 0) {
                    int i2 = i - 1;
                    this.projectedPtMids[i2] = this.projection.toPoint(SphericalUtil.interpolate(this.points.get(i2), latLng, 0.5d));
                }
            }
        }

        @Override // com.google.android.gms.maps.model.TileProvider
        public Tile getTile(int x, int y, int zoom) {
            int i = this.tileDimension;
            Bitmap createBitmap = Bitmap.createBitmap(i, i, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            Matrix matrix = new Matrix();
            Paint paint = new Paint();
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(this.width);
            paint.setStrokeCap(Paint.Cap.BUTT);
            paint.setStrokeJoin(Paint.Join.ROUND);
            paint.setFlags(1);
            paint.setShader(new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, this.colors, (float[]) null, Shader.TileMode.CLAMP));
            paint.getShader().setLocalMatrix(matrix);
            Paint paint2 = new Paint();
            paint2.setStyle(Paint.Style.STROKE);
            paint2.setStrokeWidth(this.width);
            paint2.setStrokeCap(Paint.Cap.BUTT);
            paint2.setStrokeJoin(Paint.Join.ROUND);
            paint2.setFlags(1);
            renderTrail(canvas, matrix, paint, paint2, (float) (Math.pow(2.0d, zoom) * this.density), x, y);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            createBitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
            int i2 = this.tileDimension;
            return new Tile(i2, i2, byteArrayOutputStream.toByteArray());
        }

        public void renderTrail(Canvas canvas, Matrix shaderMat, Paint gradientPaint, Paint colorPaint, float scale, int x, int y) {
            Canvas canvas2 = canvas;
            MutPoint mutPoint = new MutPoint();
            MutPoint mutPoint2 = new MutPoint();
            MutPoint mutPoint3 = new MutPoint();
            MutPoint mutPoint4 = new MutPoint();
            MutPoint mutPoint5 = new MutPoint();
            float f = 1.0f;
            if (this.points.size() == 1) {
                mutPoint.set(this.projectedPts[0], scale, x, y, this.tileDimension);
                colorPaint.setStyle(Paint.Style.FILL);
                colorPaint.setColor(AirMapGradientPolyline.interpolateColor(this.colors, 1.0f));
                canvas2.drawCircle((float) mutPoint.x, (float) mutPoint.y, colorPaint.getStrokeWidth() / 2.0f, colorPaint);
                colorPaint.setStyle(Paint.Style.STROKE);
                return;
            }
            if (this.points.size() == 2) {
                mutPoint.set(this.projectedPts[0], scale, x, y, this.tileDimension);
                mutPoint2.set(this.projectedPts[1], scale, x, y, this.tileDimension);
                drawLine(canvas, colorPaint, mutPoint, mutPoint2, 0.0f);
                return;
            }
            int i = 2;
            while (i < this.points.size()) {
                int i2 = i - 2;
                mutPoint.set(this.projectedPts[i2], scale, x, y, this.tileDimension);
                int i3 = i - 1;
                mutPoint2.set(this.projectedPts[i3], scale, x, y, this.tileDimension);
                mutPoint3.set(this.projectedPts[i], scale, x, y, this.tileDimension);
                mutPoint4.set(this.projectedPtMids[i2], scale, x, y, this.tileDimension);
                mutPoint5.set(this.projectedPtMids[i3], scale, x, y, this.tileDimension);
                float f2 = i;
                float size = (f2 - 2.0f) / this.points.size();
                float size2 = (f2 - f) / this.points.size();
                float f3 = (size + size2) / 2.0f;
                Log.d("AirMapGradientPolyline", String.valueOf(f3));
                colorPaint.setStyle(Paint.Style.FILL);
                colorPaint.setColor(AirMapGradientPolyline.interpolateColor(this.colors, f3));
                canvas2.drawCircle((float) mutPoint2.x, (float) mutPoint2.y, colorPaint.getStrokeWidth() / 2.0f, colorPaint);
                colorPaint.setStyle(Paint.Style.STROKE);
                int i4 = i;
                drawLine(canvas, shaderMat, gradientPaint, colorPaint, i2 == 0 ? mutPoint : mutPoint4, mutPoint2, size, f3);
                drawLine(canvas, shaderMat, gradientPaint, colorPaint, mutPoint2, i4 == this.points.size() + (-1) ? mutPoint3 : mutPoint5, f3, size2);
                i = i4 + 1;
                canvas2 = canvas;
                f = 1.0f;
            }
        }

        public void drawLine(Canvas canvas, Matrix shaderMat, Paint gradientPaint, Paint colorPaint, MutPoint pt1, MutPoint pt2, float ratio1, float ratio2) {
            if (ratio1 == ratio2) {
                drawLine(canvas, colorPaint, pt1, pt2, ratio1);
                return;
            }
            shaderMat.reset();
            shaderMat.preRotate((float) Math.toDegrees(Math.atan2(pt2.y - pt1.y, pt2.x - pt1.x)), (float) pt1.x, (float) pt1.y);
            shaderMat.preTranslate((float) pt1.x, (float) pt1.y);
            float sqrt = (float) Math.sqrt(Math.pow(pt2.x - pt1.x, 2.0d) + Math.pow(pt2.y - pt1.y, 2.0d));
            shaderMat.preScale(sqrt, sqrt);
            float f = 1.0f / (ratio2 - ratio1);
            shaderMat.preScale(f, f);
            shaderMat.preTranslate(-ratio1, 0.0f);
            gradientPaint.getShader().setLocalMatrix(shaderMat);
            canvas.drawLine((float) pt1.x, (float) pt1.y, (float) pt2.x, (float) pt2.y, gradientPaint);
        }

        public void drawLine(Canvas canvas, Paint colorPaint, MutPoint pt1, MutPoint pt2, float ratio) {
            colorPaint.setColor(AirMapGradientPolyline.interpolateColor(this.colors, ratio));
            canvas.drawLine((float) pt1.x, (float) pt1.y, (float) pt2.x, (float) pt2.y, colorPaint);
        }
    }

    @Override // com.airbnb.android.react.maps.AirMapFeature
    public Object getFeature() {
        return this.tileOverlay;
    }

    @Override // com.airbnb.android.react.maps.AirMapFeature
    public void addToMap(GoogleMap map) {
        Log.d("AirMapGradientPolyline", "ADDTOMAP");
        this.map = map;
        this.tileOverlay = map.addTileOverlay(createTileOverlayOptions());
    }

    @Override // com.airbnb.android.react.maps.AirMapFeature
    public void removeFromMap(GoogleMap map) {
        this.tileOverlay.remove();
    }

    /* loaded from: classes.dex */
    public static class MutPoint {
        public double x;
        public double y;

        public MutPoint set(Point point, float scale, int x, int y, int tileDimension) {
            double d = scale;
            this.x = (point.x * d) - (x * tileDimension);
            this.y = (point.y * d) - (y * tileDimension);
            return this;
        }
    }
}
