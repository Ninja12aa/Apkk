package io.sentry.android.replay.screenshot;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.DrawFilter;
import android.graphics.Matrix;
import android.graphics.Mesh;
import android.graphics.NinePatch;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Picture;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.graphics.fonts.Font;
import android.graphics.text.MeasuredText;
import android.os.Build;
import java.util.WeakHashMap;
import s5.C1678f;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class m extends Canvas {

    /* renamed from: a, reason: collision with root package name */
    public Canvas f9700a;

    /* renamed from: b, reason: collision with root package name */
    public final Paint f9701b = new Paint();

    /* renamed from: c, reason: collision with root package name */
    public final Paint f9702c = new Paint();

    /* renamed from: d, reason: collision with root package name */
    public final Rect f9703d = new Rect();

    /* renamed from: e, reason: collision with root package name */
    public final Bitmap f9704e;

    /* renamed from: f, reason: collision with root package name */
    public final Canvas f9705f;

    /* renamed from: g, reason: collision with root package name */
    public final Rect f9706g;

    /* renamed from: h, reason: collision with root package name */
    public final WeakHashMap f9707h;

    public m() {
        Bitmap createBitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
        G5.i.e("createBitmap(...)", createBitmap);
        this.f9704e = createBitmap;
        this.f9705f = new Canvas(createBitmap);
        this.f9706g = new Rect(0, 0, 1, 1);
        this.f9707h = new WeakHashMap();
    }

    public static BitmapShader c(Paint paint) {
        if (paint != null) {
            Shader shader = paint.getShader();
            if (shader instanceof BitmapShader) {
                paint.setShader(null);
                return (BitmapShader) shader;
            }
        }
        return null;
    }

    public final void a(float f2, float f6, Paint paint) {
        ColorFilter colorFilter = paint.getColorFilter();
        Paint paint2 = this.f9702c;
        paint2.setColorFilter(colorFilter);
        int color = paint.getColor();
        paint2.setColor(Color.argb(100, Color.red(color), Color.green(color), Color.blue(color)));
        Rect rect = this.f9703d;
        drawRoundRect(rect.left + f2, rect.top + f6, rect.right + f2, rect.bottom + f6, 10.0f, 10.0f, paint2);
    }

    public final Canvas b() {
        Canvas canvas = this.f9700a;
        if (canvas != null) {
            return canvas;
        }
        G5.i.i("delegate");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean clipOutPath(Path path) {
        G5.i.f("path", path);
        return b().clipOutPath(path);
    }

    @Override // android.graphics.Canvas
    public final boolean clipOutRect(RectF rectF) {
        G5.i.f("rect", rectF);
        return b().clipOutRect(rectF);
    }

    @Override // android.graphics.Canvas
    public final boolean clipPath(Path path, Region.Op op) {
        G5.i.f("path", path);
        G5.i.f("op", op);
        return b().clipPath(path, op);
    }

    @Override // android.graphics.Canvas
    public final boolean clipRect(RectF rectF, Region.Op op) {
        G5.i.f("rect", rectF);
        G5.i.f("op", op);
        return b().clipRect(rectF, op);
    }

    @Override // android.graphics.Canvas
    public final void concat(Matrix matrix) {
        b().concat(matrix);
    }

    public final int d(Bitmap bitmap, Paint paint, Rect rect) {
        int i6 = -16777216;
        if (bitmap.isRecycled()) {
            return -16777216;
        }
        WeakHashMap weakHashMap = this.f9707h;
        C1678f c1678f = (C1678f) weakHashMap.get(bitmap);
        if (c1678f != null && ((Number) c1678f.f12839H).intValue() == bitmap.getGenerationId()) {
            return ((Number) c1678f.f12840L).intValue();
        }
        Bitmap.Config config = bitmap.getConfig();
        Bitmap.Config config2 = Bitmap.Config.HARDWARE;
        Bitmap bitmap2 = this.f9704e;
        Rect rect2 = this.f9706g;
        Canvas canvas = this.f9705f;
        if (config == config2 && Build.VERSION.SDK_INT >= 31) {
            BitmapShader c6 = c(paint);
            canvas.drawBitmap(bitmap.asShared(), rect, rect2, paint);
            if (c6 != null && paint != null) {
                paint.setShader(c6);
            }
            i6 = bitmap2.getPixel(0, 0);
        } else if (bitmap.getConfig() != config2) {
            BitmapShader c7 = c(paint);
            canvas.drawBitmap(bitmap, rect, rect2, paint);
            if (c7 != null && paint != null) {
                paint.setShader(c7);
            }
            i6 = bitmap2.getPixel(0, 0);
        }
        weakHashMap.put(bitmap, new C1678f(Integer.valueOf(bitmap.getGenerationId()), Integer.valueOf(i6)));
        return i6;
    }

    @Override // android.graphics.Canvas
    public final void disableZ() {
        b().disableZ();
    }

    @Override // android.graphics.Canvas
    public final void drawARGB(int i6, int i7, int i8, int i9) {
        b().drawARGB(i6, i7, i8, i9);
    }

    @Override // android.graphics.Canvas
    public final void drawArc(RectF rectF, float f2, float f6, boolean z3, Paint paint) {
        G5.i.f("oval", rectF);
        G5.i.f("paint", paint);
        BitmapShader c6 = c(paint);
        b().drawArc(rectF, f2, f6, z3, paint);
        paint.setShader(c6);
    }

    @Override // android.graphics.Canvas
    public final void drawBitmap(int[] iArr, int i6, int i7, float f2, float f6, int i8, int i9, boolean z3, Paint paint) {
        G5.i.f("colors", iArr);
    }

    @Override // android.graphics.Canvas
    public final void drawBitmapMesh(Bitmap bitmap, int i6, int i7, float[] fArr, int i8, int[] iArr, int i9, Paint paint) {
        G5.i.f("bitmap", bitmap);
        G5.i.f("verts", fArr);
    }

    @Override // android.graphics.Canvas
    public final void drawCircle(float f2, float f6, float f7, Paint paint) {
        G5.i.f("paint", paint);
        BitmapShader c6 = c(paint);
        b().drawCircle(f2, f6, f7, paint);
        paint.setShader(c6);
    }

    @Override // android.graphics.Canvas
    public final void drawColor(int i6) {
        b().drawColor(i6);
    }

    @Override // android.graphics.Canvas
    public final void drawDoubleRoundRect(RectF rectF, float f2, float f6, RectF rectF2, float f7, float f8, Paint paint) {
        G5.i.f("outer", rectF);
        G5.i.f("inner", rectF2);
        G5.i.f("paint", paint);
        BitmapShader c6 = c(paint);
        b().drawDoubleRoundRect(rectF, f2, f6, rectF2, f7, f8, paint);
        paint.setShader(c6);
    }

    @Override // android.graphics.Canvas
    public final void drawGlyphs(int[] iArr, int i6, float[] fArr, int i7, int i8, Font font, Paint paint) {
        G5.i.f("glyphIds", iArr);
        G5.i.f("positions", fArr);
        G5.i.f("font", font);
        G5.i.f("paint", paint);
    }

    @Override // android.graphics.Canvas
    public final void drawLine(float f2, float f6, float f7, float f8, Paint paint) {
        G5.i.f("paint", paint);
        BitmapShader c6 = c(paint);
        b().drawLine(f2, f6, f7, f8, paint);
        paint.setShader(c6);
    }

    @Override // android.graphics.Canvas
    public final void drawLines(float[] fArr, int i6, int i7, Paint paint) {
        G5.i.f("pts", fArr);
        G5.i.f("paint", paint);
        BitmapShader c6 = c(paint);
        b().drawLines(fArr, i6, i7, paint);
        paint.setShader(c6);
    }

    @Override // android.graphics.Canvas
    public final void drawMesh(Mesh mesh, BlendMode blendMode, Paint paint) {
        G5.i.f("mesh", mesh);
        G5.i.f("paint", paint);
    }

    @Override // android.graphics.Canvas
    public final void drawOval(RectF rectF, Paint paint) {
        G5.i.f("oval", rectF);
        G5.i.f("paint", paint);
        BitmapShader c6 = c(paint);
        b().drawOval(rectF, paint);
        paint.setShader(c6);
    }

    @Override // android.graphics.Canvas
    public final void drawPaint(Paint paint) {
        G5.i.f("paint", paint);
        BitmapShader c6 = c(paint);
        b().drawPaint(paint);
        paint.setShader(c6);
    }

    @Override // android.graphics.Canvas
    public final void drawPatch(NinePatch ninePatch, Rect rect, Paint paint) {
        G5.i.f("patch", ninePatch);
        G5.i.f("dst", rect);
        BitmapShader c6 = c(paint);
        b().drawPatch(ninePatch, rect, paint);
        if (paint == null) {
            return;
        }
        paint.setShader(c6);
    }

    @Override // android.graphics.Canvas
    public final void drawPath(Path path, Paint paint) {
        G5.i.f("path", path);
        G5.i.f("paint", paint);
        BitmapShader c6 = c(paint);
        b().drawPath(path, paint);
        paint.setShader(c6);
    }

    @Override // android.graphics.Canvas
    public final void drawPicture(Picture picture) {
        G5.i.f("picture", picture);
        Paint paint = this.f9701b;
        paint.setColorFilter(null);
        paint.setColor(-16777216);
        b().drawRect(0.0f, 0.0f, picture.getWidth(), picture.getHeight(), paint);
    }

    @Override // android.graphics.Canvas
    public final void drawPoint(float f2, float f6, Paint paint) {
        G5.i.f("paint", paint);
        BitmapShader c6 = c(paint);
        b().drawPoint(f2, f6, paint);
        paint.setShader(c6);
    }

    @Override // android.graphics.Canvas
    public final void drawPoints(float[] fArr, int i6, int i7, Paint paint) {
        G5.i.f("paint", paint);
        BitmapShader c6 = c(paint);
        b().drawPoints(fArr, i6, i7, paint);
        paint.setShader(c6);
    }

    @Override // android.graphics.Canvas
    public final void drawPosText(String str, float[] fArr, Paint paint) {
        G5.i.f("text", str);
        G5.i.f("pos", fArr);
        G5.i.f("paint", paint);
    }

    @Override // android.graphics.Canvas
    public final void drawRGB(int i6, int i7, int i8) {
        b().drawRGB(i6, i7, i8);
    }

    @Override // android.graphics.Canvas
    public final void drawRect(RectF rectF, Paint paint) {
        G5.i.f("rect", rectF);
        G5.i.f("paint", paint);
        BitmapShader c6 = c(paint);
        b().drawRect(rectF, paint);
        paint.setShader(c6);
    }

    @Override // android.graphics.Canvas
    public final void drawRenderNode(RenderNode renderNode) {
        G5.i.f("renderNode", renderNode);
    }

    @Override // android.graphics.Canvas
    public final void drawRoundRect(RectF rectF, float f2, float f6, Paint paint) {
        G5.i.f("rect", rectF);
        G5.i.f("paint", paint);
        BitmapShader c6 = c(paint);
        b().drawRoundRect(rectF, f2, f6, paint);
        paint.setShader(c6);
    }

    @Override // android.graphics.Canvas
    public final void drawText(char[] cArr, int i6, int i7, float f2, float f6, Paint paint) {
        G5.i.f("text", cArr);
        G5.i.f("paint", paint);
        paint.getTextBounds(cArr, i6, i7, this.f9703d);
        a(f2, f6, paint);
    }

    @Override // android.graphics.Canvas
    public final void drawTextOnPath(String str, Path path, float f2, float f6, Paint paint) {
        G5.i.f("text", str);
        G5.i.f("path", path);
        G5.i.f("paint", paint);
    }

    @Override // android.graphics.Canvas
    public final void drawTextRun(char[] cArr, int i6, int i7, int i8, int i9, float f2, float f6, boolean z3, Paint paint) {
        G5.i.f("text", cArr);
        G5.i.f("paint", paint);
        paint.getTextBounds(cArr, 0, i6 + i7, this.f9703d);
        a(f2, f6, paint);
    }

    @Override // android.graphics.Canvas
    public final void drawVertices(Canvas.VertexMode vertexMode, int i6, float[] fArr, int i7, float[] fArr2, int i8, int[] iArr, int i9, short[] sArr, int i10, int i11, Paint paint) {
        G5.i.f("mode", vertexMode);
        G5.i.f("verts", fArr);
        G5.i.f("paint", paint);
    }

    @Override // android.graphics.Canvas
    public final void enableZ() {
        b().enableZ();
    }

    @Override // android.graphics.Canvas
    public final boolean getClipBounds(Rect rect) {
        G5.i.f("bounds", rect);
        return b().getClipBounds(rect);
    }

    @Override // android.graphics.Canvas
    public final int getDensity() {
        return b().getDensity();
    }

    @Override // android.graphics.Canvas
    public final DrawFilter getDrawFilter() {
        return b().getDrawFilter();
    }

    @Override // android.graphics.Canvas
    public final int getHeight() {
        return b().getHeight();
    }

    @Override // android.graphics.Canvas
    public final void getMatrix(Matrix matrix) {
        G5.i.f("ctm", matrix);
        b().getMatrix(matrix);
    }

    @Override // android.graphics.Canvas
    public final int getMaximumBitmapHeight() {
        return b().getMaximumBitmapHeight();
    }

    @Override // android.graphics.Canvas
    public final int getMaximumBitmapWidth() {
        return b().getMaximumBitmapWidth();
    }

    @Override // android.graphics.Canvas
    public final int getSaveCount() {
        return b().getSaveCount();
    }

    @Override // android.graphics.Canvas
    public final int getWidth() {
        return b().getWidth();
    }

    @Override // android.graphics.Canvas
    public final boolean isHardwareAccelerated() {
        return false;
    }

    @Override // android.graphics.Canvas
    public final boolean isOpaque() {
        return b().isOpaque();
    }

    @Override // android.graphics.Canvas
    public final boolean quickReject(RectF rectF, Canvas.EdgeType edgeType) {
        G5.i.f("rect", rectF);
        G5.i.f("type", edgeType);
        return b().quickReject(rectF, edgeType);
    }

    @Override // android.graphics.Canvas
    public final void restore() {
        b().restore();
    }

    @Override // android.graphics.Canvas
    public final void restoreToCount(int i6) {
        b().restoreToCount(i6);
    }

    @Override // android.graphics.Canvas
    public final void rotate(float f2) {
        b().rotate(f2);
    }

    @Override // android.graphics.Canvas
    public final int save() {
        return b().save();
    }

    @Override // android.graphics.Canvas
    public final int saveLayer(RectF rectF, Paint paint, int i6) {
        BitmapShader c6 = c(paint);
        int saveLayer = b().saveLayer(rectF, paint, i6);
        if (paint == null) {
            return saveLayer;
        }
        paint.setShader(c6);
        return saveLayer;
    }

    @Override // android.graphics.Canvas
    public final int saveLayerAlpha(RectF rectF, int i6, int i7) {
        return b().saveLayerAlpha(rectF, i6, i7);
    }

    @Override // android.graphics.Canvas
    public final void scale(float f2, float f6) {
        b().scale(f2, f6);
    }

    @Override // android.graphics.Canvas
    public final void setBitmap(Bitmap bitmap) {
        b().setBitmap(bitmap);
    }

    @Override // android.graphics.Canvas
    public final void setDensity(int i6) {
        b().setDensity(i6);
    }

    @Override // android.graphics.Canvas
    public final void setDrawFilter(DrawFilter drawFilter) {
        b().setDrawFilter(drawFilter);
    }

    @Override // android.graphics.Canvas
    public final void setMatrix(Matrix matrix) {
        b().setMatrix(matrix);
    }

    @Override // android.graphics.Canvas
    public final void skew(float f2, float f6) {
        b().skew(f2, f6);
    }

    @Override // android.graphics.Canvas
    public final void translate(float f2, float f6) {
        b().translate(f2, f6);
    }

    @Override // android.graphics.Canvas
    public final boolean clipOutRect(Rect rect) {
        G5.i.f("rect", rect);
        return b().clipOutRect(rect);
    }

    @Override // android.graphics.Canvas
    public final boolean clipPath(Path path) {
        G5.i.f("path", path);
        return b().clipPath(path);
    }

    @Override // android.graphics.Canvas
    public final boolean clipRect(Rect rect, Region.Op op) {
        G5.i.f("rect", rect);
        G5.i.f("op", op);
        return b().clipRect(rect, op);
    }

    @Override // android.graphics.Canvas
    public final void drawBitmap(int[] iArr, int i6, int i7, int i8, int i9, int i10, int i11, boolean z3, Paint paint) {
        G5.i.f("colors", iArr);
    }

    @Override // android.graphics.Canvas
    public final void drawColor(long j) {
        b().drawColor(j);
    }

    @Override // android.graphics.Canvas
    public final void drawPosText(char[] cArr, int i6, int i7, float[] fArr, Paint paint) {
        G5.i.f("text", cArr);
        G5.i.f("pos", fArr);
        G5.i.f("paint", paint);
    }

    @Override // android.graphics.Canvas
    public final void drawTextOnPath(char[] cArr, int i6, int i7, Path path, float f2, float f6, Paint paint) {
        G5.i.f("text", cArr);
        G5.i.f("path", path);
        G5.i.f("paint", paint);
    }

    @Override // android.graphics.Canvas
    public final boolean quickReject(RectF rectF) {
        G5.i.f("rect", rectF);
        return b().quickReject(rectF);
    }

    @Override // android.graphics.Canvas
    public final int saveLayerAlpha(RectF rectF, int i6) {
        return b().saveLayerAlpha(rectF, i6);
    }

    @Override // android.graphics.Canvas
    public final boolean clipOutRect(float f2, float f6, float f7, float f8) {
        return b().clipOutRect(f2, f6, f7, f8);
    }

    @Override // android.graphics.Canvas
    public final boolean clipRect(RectF rectF) {
        G5.i.f("rect", rectF);
        return b().clipRect(rectF);
    }

    @Override // android.graphics.Canvas
    public final void drawBitmap(Bitmap bitmap, float f2, float f6, Paint paint) {
        G5.i.f("bitmap", bitmap);
        int d6 = d(bitmap, paint, null);
        Paint paint2 = this.f9701b;
        paint2.setColor(d6);
        paint2.setColorFilter(null);
        b().drawRect(f2, f6, f2 + bitmap.getWidth(), f6 + bitmap.getHeight(), paint2);
    }

    @Override // android.graphics.Canvas
    public final void drawColor(int i6, PorterDuff.Mode mode) {
        G5.i.f("mode", mode);
        b().drawColor(i6, mode);
    }

    @Override // android.graphics.Canvas
    public final void drawText(String str, float f2, float f6, Paint paint) {
        G5.i.f("text", str);
        G5.i.f("paint", paint);
        paint.getTextBounds(str, 0, str.length(), this.f9703d);
        a(f2, f6, paint);
    }

    @Override // android.graphics.Canvas
    public final void drawTextRun(CharSequence charSequence, int i6, int i7, int i8, int i9, float f2, float f6, boolean z3, Paint paint) {
        G5.i.f("text", charSequence);
        G5.i.f("paint", paint);
        paint.getTextBounds(charSequence.toString(), i6, i7, this.f9703d);
        a(f2, f6, paint);
    }

    @Override // android.graphics.Canvas
    public final boolean quickReject(Path path, Canvas.EdgeType edgeType) {
        G5.i.f("path", path);
        G5.i.f("type", edgeType);
        return b().quickReject(path, edgeType);
    }

    @Override // android.graphics.Canvas
    public final int saveLayerAlpha(float f2, float f6, float f7, float f8, int i6, int i7) {
        return b().saveLayerAlpha(f2, f6, f7, f8, i6, i7);
    }

    @Override // android.graphics.Canvas
    public final boolean clipOutRect(int i6, int i7, int i8, int i9) {
        return b().clipOutRect(i6, i7, i8, i9);
    }

    @Override // android.graphics.Canvas
    public final boolean clipRect(Rect rect) {
        G5.i.f("rect", rect);
        return b().clipRect(rect);
    }

    @Override // android.graphics.Canvas
    public final void drawArc(float f2, float f6, float f7, float f8, float f9, float f10, boolean z3, Paint paint) {
        G5.i.f("paint", paint);
        BitmapShader c6 = c(paint);
        b().drawArc(f2, f6, f7, f8, f9, f10, z3, paint);
        paint.setShader(c6);
    }

    @Override // android.graphics.Canvas
    public final void drawColor(int i6, BlendMode blendMode) {
        G5.i.f("mode", blendMode);
        b().drawColor(i6, blendMode);
    }

    @Override // android.graphics.Canvas
    public final void drawDoubleRoundRect(RectF rectF, float[] fArr, RectF rectF2, float[] fArr2, Paint paint) {
        G5.i.f("outer", rectF);
        G5.i.f("outerRadii", fArr);
        G5.i.f("inner", rectF2);
        G5.i.f("innerRadii", fArr2);
        G5.i.f("paint", paint);
        BitmapShader c6 = c(paint);
        b().drawDoubleRoundRect(rectF, fArr, rectF2, fArr2, paint);
        paint.setShader(c6);
    }

    @Override // android.graphics.Canvas
    public final void drawLines(float[] fArr, Paint paint) {
        G5.i.f("pts", fArr);
        G5.i.f("paint", paint);
        BitmapShader c6 = c(paint);
        b().drawLines(fArr, paint);
        paint.setShader(c6);
    }

    @Override // android.graphics.Canvas
    public final void drawOval(float f2, float f6, float f7, float f8, Paint paint) {
        G5.i.f("paint", paint);
        BitmapShader c6 = c(paint);
        b().drawOval(f2, f6, f7, f8, paint);
        paint.setShader(c6);
    }

    @Override // android.graphics.Canvas
    public final void drawPatch(NinePatch ninePatch, RectF rectF, Paint paint) {
        G5.i.f("patch", ninePatch);
        G5.i.f("dst", rectF);
        BitmapShader c6 = c(paint);
        b().drawPatch(ninePatch, rectF, paint);
        if (paint == null) {
            return;
        }
        paint.setShader(c6);
    }

    @Override // android.graphics.Canvas
    public final void drawPicture(Picture picture, RectF rectF) {
        G5.i.f("picture", picture);
        G5.i.f("dst", rectF);
        Paint paint = this.f9701b;
        paint.setColorFilter(null);
        paint.setColor(-16777216);
        b().drawRect(rectF, paint);
    }

    @Override // android.graphics.Canvas
    public final void drawPoints(float[] fArr, Paint paint) {
        G5.i.f("pts", fArr);
        G5.i.f("paint", paint);
        BitmapShader c6 = c(paint);
        b().drawPoints(fArr, paint);
        paint.setShader(c6);
    }

    @Override // android.graphics.Canvas
    public final void drawRect(Rect rect, Paint paint) {
        G5.i.f("r", rect);
        G5.i.f("paint", paint);
        BitmapShader c6 = c(paint);
        b().drawRect(rect, paint);
        paint.setShader(c6);
    }

    @Override // android.graphics.Canvas
    public final void drawRoundRect(float f2, float f6, float f7, float f8, float f9, float f10, Paint paint) {
        G5.i.f("paint", paint);
        BitmapShader c6 = c(paint);
        b().drawRoundRect(f2, f6, f7, f8, f9, f10, paint);
        paint.setShader(c6);
    }

    @Override // android.graphics.Canvas
    public final boolean quickReject(Path path) {
        G5.i.f("path", path);
        return b().quickReject(path);
    }

    @Override // android.graphics.Canvas
    public final int saveLayer(RectF rectF, Paint paint) {
        BitmapShader c6 = c(paint);
        int saveLayer = b().saveLayer(rectF, paint);
        if (paint == null) {
            return saveLayer;
        }
        paint.setShader(c6);
        return saveLayer;
    }

    @Override // android.graphics.Canvas
    public final int saveLayerAlpha(float f2, float f6, float f7, float f8, int i6) {
        return b().saveLayerAlpha(f2, f6, f7, f8, i6);
    }

    @Override // android.graphics.Canvas
    public final boolean clipRect(float f2, float f6, float f7, float f8, Region.Op op) {
        G5.i.f("op", op);
        return b().clipRect(f2, f6, f7, f8, op);
    }

    @Override // android.graphics.Canvas
    public final void drawColor(long j, BlendMode blendMode) {
        G5.i.f("mode", blendMode);
        b().drawColor(j, blendMode);
    }

    @Override // android.graphics.Canvas
    public final void drawText(String str, int i6, int i7, float f2, float f6, Paint paint) {
        G5.i.f("text", str);
        G5.i.f("paint", paint);
        paint.getTextBounds(str, i6, i7, this.f9703d);
        a(f2, f6, paint);
    }

    @Override // android.graphics.Canvas
    public final void drawTextRun(MeasuredText measuredText, int i6, int i7, int i8, int i9, float f2, float f6, boolean z3, Paint paint) {
        G5.i.f("text", measuredText);
        G5.i.f("paint", paint);
        paint.getTextBounds(measuredText.toString(), i6, i7, this.f9703d);
        a(f2, f6, paint);
    }

    @Override // android.graphics.Canvas
    public final boolean quickReject(float f2, float f6, float f7, float f8, Canvas.EdgeType edgeType) {
        G5.i.f("type", edgeType);
        return b().quickReject(f2, f6, f7, f8, edgeType);
    }

    @Override // android.graphics.Canvas
    public final boolean clipRect(float f2, float f6, float f7, float f8) {
        return b().clipRect(f2, f6, f7, f8);
    }

    @Override // android.graphics.Canvas
    public final boolean quickReject(float f2, float f6, float f7, float f8) {
        return b().quickReject(f2, f6, f7, f8);
    }

    @Override // android.graphics.Canvas
    public final boolean clipRect(int i6, int i7, int i8, int i9) {
        return b().clipRect(i6, i7, i8, i9);
    }

    @Override // android.graphics.Canvas
    public final void drawBitmap(Bitmap bitmap, Rect rect, RectF rectF, Paint paint) {
        G5.i.f("bitmap", bitmap);
        G5.i.f("dst", rectF);
        int d6 = d(bitmap, paint, rect);
        Paint paint2 = this.f9701b;
        paint2.setColor(d6);
        paint2.setColorFilter(null);
        b().drawRect(rectF, paint2);
    }

    @Override // android.graphics.Canvas
    public final void drawPicture(Picture picture, Rect rect) {
        G5.i.f("picture", picture);
        G5.i.f("dst", rect);
        Paint paint = this.f9701b;
        paint.setColorFilter(null);
        paint.setColor(-16777216);
        b().drawRect(rect, paint);
    }

    @Override // android.graphics.Canvas
    public final void drawRect(float f2, float f6, float f7, float f8, Paint paint) {
        G5.i.f("paint", paint);
        BitmapShader c6 = c(paint);
        b().drawRect(f2, f6, f7, f8, paint);
        paint.setShader(c6);
    }

    @Override // android.graphics.Canvas
    public final void drawText(CharSequence charSequence, int i6, int i7, float f2, float f6, Paint paint) {
        G5.i.f("text", charSequence);
        G5.i.f("paint", paint);
        paint.getTextBounds(charSequence.toString(), 0, charSequence.length(), this.f9703d);
        a(f2, f6, paint);
    }

    @Override // android.graphics.Canvas
    public final int saveLayer(float f2, float f6, float f7, float f8, Paint paint, int i6) {
        BitmapShader c6 = c(paint);
        int saveLayer = b().saveLayer(f2, f6, f7, f8, paint, i6);
        if (paint == null) {
            return saveLayer;
        }
        paint.setShader(c6);
        return saveLayer;
    }

    @Override // android.graphics.Canvas
    public final int saveLayer(float f2, float f6, float f7, float f8, Paint paint) {
        BitmapShader c6 = c(paint);
        int saveLayer = b().saveLayer(f2, f6, f7, f8, paint);
        if (paint == null) {
            return saveLayer;
        }
        paint.setShader(c6);
        return saveLayer;
    }

    @Override // android.graphics.Canvas
    public final void drawBitmap(Bitmap bitmap, Rect rect, Rect rect2, Paint paint) {
        G5.i.f("bitmap", bitmap);
        G5.i.f("dst", rect2);
        int d6 = d(bitmap, paint, rect);
        Paint paint2 = this.f9701b;
        paint2.setColor(d6);
        paint2.setColorFilter(null);
        b().drawRect(rect2, paint2);
    }

    @Override // android.graphics.Canvas
    public final void drawBitmap(Bitmap bitmap, Matrix matrix, Paint paint) {
        G5.i.f("bitmap", bitmap);
        G5.i.f("matrix", matrix);
        int d6 = d(bitmap, paint, null);
        Paint paint2 = this.f9701b;
        paint2.setColor(d6);
        paint2.setColorFilter(null);
        int save = b().save();
        b().setMatrix(matrix);
        b().drawRect(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight(), paint2);
        b().restoreToCount(save);
    }
}
