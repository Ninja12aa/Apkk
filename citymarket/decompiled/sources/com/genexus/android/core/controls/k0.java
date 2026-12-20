package com.genexus.android.core.controls;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Movie;
import android.graphics.Paint;
import android.os.SystemClock;
import android.view.View;

/* loaded from: classes.dex */
public final class k0 extends View implements f1 {

    /* renamed from: a, reason: collision with root package name */
    private final Movie f6830a;

    /* renamed from: b, reason: collision with root package name */
    private final int f6831b;

    /* renamed from: c, reason: collision with root package name */
    private f3.f f6832c;

    /* renamed from: d, reason: collision with root package name */
    private Integer f6833d;

    /* renamed from: e, reason: collision with root package name */
    private Integer f6834e;

    /* renamed from: f, reason: collision with root package name */
    private long f6835f;

    /* renamed from: g, reason: collision with root package name */
    private final Paint f6836g;

    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f6837a;

        static {
            int[] iArr = new int[f3.f.values().length];
            iArr[f3.f.NO_SCALE.ordinal()] = 1;
            iArr[f3.f.FILL.ordinal()] = 2;
            iArr[f3.f.FILL_KEEPING_ASPECT.ordinal()] = 3;
            iArr[f3.f.FIT.ordinal()] = 4;
            iArr[f3.f.TILE.ordinal()] = 5;
            f6837a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(Context context, d5.c cVar, k3.w wVar, Movie movie) {
        super(context);
        aa.k.f(context, "context");
        aa.k.f(movie, "movie");
        this.f6830a = movie;
        this.f6832c = f3.f.FIT;
        this.f6831b = wVar != null ? l0.e(wVar.Q0()) : 0;
        setLayerType(1, null);
        Paint paint = new Paint();
        this.f6836g = paint;
        paint.setAntiAlias(true);
    }

    @Override // com.genexus.android.core.controls.f1
    public void f(int i10, int i11) {
        Integer num;
        Integer num2 = this.f6833d;
        if (num2 != null && i10 == num2.intValue() && (num = this.f6834e) != null && i11 == num.intValue()) {
            return;
        }
        this.f6833d = Integer.valueOf(i10);
        this.f6834e = Integer.valueOf(i11);
        invalidate();
    }

    @Override // com.genexus.android.core.controls.f1
    public boolean h() {
        return false;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        int i10;
        Movie movie;
        aa.k.f(canvas, "canvas");
        super.onDraw(canvas);
        long uptimeMillis = SystemClock.uptimeMillis();
        if (this.f6835f == 0) {
            this.f6835f = uptimeMillis;
        }
        int duration = this.f6830a.duration();
        if (duration == 0) {
            movie = this.f6830a;
            i10 = 0;
        } else {
            i10 = (int) ((uptimeMillis - this.f6835f) % duration);
            movie = this.f6830a;
        }
        movie.setTime(i10);
        Integer num = this.f6833d;
        float intValue = num != null ? num.intValue() : getWidth();
        Integer num2 = this.f6834e;
        float width = intValue / this.f6830a.width();
        float intValue2 = (num2 != null ? num2.intValue() : getHeight()) / this.f6830a.height();
        int i11 = a.f6837a[this.f6832c.ordinal()];
        if (i11 == 1) {
            width = 1.0f;
            intValue2 = 1.0f;
        } else if (i11 != 2) {
            if (i11 == 3) {
                width = Math.max(width, intValue2);
            } else {
                if (i11 != 4 && i11 != 5) {
                    throw new n9.l();
                }
                width = Math.min(width, intValue2);
            }
            intValue2 = width;
        }
        if (width != 1.0f || intValue2 != 1.0f) {
            canvas.scale(width, intValue2);
        }
        float width2 = (getWidth() / width) - this.f6830a.width();
        float height = (getHeight() / intValue2) - this.f6830a.height();
        int i12 = this.f6831b;
        if ((i12 & 7) == 1) {
            width2 /= 2;
        } else if ((i12 & 7) != 5) {
            width2 = 0.0f;
        }
        if ((i12 & 112) == 16) {
            height /= 2;
        } else if ((i12 & 112) != 80) {
            height = 0.0f;
        }
        this.f6830a.draw(canvas, width2, height, this.f6836g);
        if (duration != 0) {
            invalidate();
        }
    }

    @Override // com.genexus.android.core.controls.f1
    public void setImagePropertiesFromThemeClass(p3.j jVar) {
        aa.k.f(jVar, "themeClass");
        f3.f u12 = jVar.u1();
        aa.k.e(u12, "themeClass.imageScaleType");
        this.f6832c = u12;
        this.f6833d = jVar.v1();
        this.f6834e = jVar.s1();
        invalidate();
    }

    @Override // com.genexus.android.core.controls.f1
    public void setImageScaleType(f3.f fVar) {
        aa.k.f(fVar, "type");
        if (this.f6832c != fVar) {
            this.f6832c = fVar;
            invalidate();
        }
    }
}
