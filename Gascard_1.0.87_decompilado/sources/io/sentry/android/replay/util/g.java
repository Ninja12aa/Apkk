package io.sentry.android.replay.util;

import O2.I7;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.List;
import s5.EnumC1676d;
import t5.p;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class g implements Closeable {

    /* renamed from: H, reason: collision with root package name */
    public final Object f9728H;

    /* renamed from: L, reason: collision with root package name */
    public final Object f9729L;

    /* renamed from: M, reason: collision with root package name */
    public final Object f9730M;

    public g() {
        EnumC1676d enumC1676d = EnumC1676d.NONE;
        this.f9728H = I7.a(enumC1676d, e.f9720L);
        this.f9729L = I7.a(enumC1676d, new T0.j(4, this));
        this.f9730M = I7.a(enumC1676d, e.f9721M);
    }

    public final List a(Bitmap bitmap, io.sentry.android.replay.viewhierarchy.h hVar, Matrix matrix) {
        G5.i.f("bitmap", bitmap);
        if (bitmap.isRecycled()) {
            return p.f13078H;
        }
        ArrayList arrayList = new ArrayList();
        Canvas canvas = new Canvas(bitmap);
        if (matrix != null) {
            canvas.setMatrix(matrix);
        }
        hVar.a(new f(this, bitmap, matrix, arrayList, canvas));
        return arrayList;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ?? r02 = this.f9728H;
        if (r02.a() && !((Bitmap) r02.getValue()).isRecycled()) {
            ((Bitmap) r02.getValue()).recycle();
        }
    }
}
