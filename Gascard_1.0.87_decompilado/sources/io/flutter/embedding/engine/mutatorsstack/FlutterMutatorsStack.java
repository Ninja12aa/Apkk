package io.flutter.embedding.engine.mutatorsstack;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.List;
import m4.C1402a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class FlutterMutatorsStack {
    private List<C1402a> mutators = new ArrayList();
    private Matrix finalMatrix = new Matrix();
    private List<Path> finalClippingPaths = new ArrayList();
    private float finalOpacity = 1.0f;

    public List<Path> getFinalClippingPaths() {
        return this.finalClippingPaths;
    }

    public Matrix getFinalMatrix() {
        return this.finalMatrix;
    }

    public float getFinalOpacity() {
        return this.finalOpacity;
    }

    public List<C1402a> getMutators() {
        return this.mutators;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void pushClipPath(Path path) {
        this.mutators.add(new Object());
        path.transform(this.finalMatrix);
        this.finalClippingPaths.add(path);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void pushClipRRect(int i6, int i7, int i8, int i9, float[] fArr) {
        Rect rect = new Rect(i6, i7, i8, i9);
        this.mutators.add(new Object());
        Path path = new Path();
        path.addRoundRect(new RectF(rect), fArr, Path.Direction.CCW);
        path.transform(this.finalMatrix);
        this.finalClippingPaths.add(path);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void pushClipRect(int i6, int i7, int i8, int i9) {
        Rect rect = new Rect(i6, i7, i8, i9);
        this.mutators.add(new Object());
        Path path = new Path();
        path.addRect(new RectF(rect), Path.Direction.CCW);
        path.transform(this.finalMatrix);
        this.finalClippingPaths.add(path);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void pushOpacity(float f2) {
        this.mutators.add(new Object());
        this.finalOpacity *= f2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void pushTransform(float[] fArr) {
        Matrix matrix = new Matrix();
        matrix.setValues(fArr);
        this.mutators.add(new Object());
        this.finalMatrix.preConcat(matrix);
    }
}
