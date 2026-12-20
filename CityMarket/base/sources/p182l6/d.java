package p182l6;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: CircularRevealHelper.java */
/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f33046a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final View f33047b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final Paint f33048c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public e.C0415e f33049d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Drawable f33050e;

    /* JADX INFO: compiled from: CircularRevealHelper.java */
    public interface a {
        void c(Canvas canvas);

        boolean d();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public d(a aVar) {
        this.f33046a = aVar;
        View view = (View) aVar;
        this.f33047b = view;
        view.setWillNotDraw(false);
        new Path();
        new Paint(7);
        Paint paint = new Paint(1);
        this.f33048c = paint;
        paint.setColor(0);
    }

    public final void a(@NonNull Canvas canvas) {
        e.C0415e c0415e = this.f33049d;
        boolean z10 = c0415e == null || c0415e.f33057c == Float.MAX_VALUE;
        Paint paint = this.f33048c;
        a aVar = this.f33046a;
        View view = this.f33047b;
        if (z10) {
            aVar.c(canvas);
            if (Color.alpha(paint.getColor()) != 0) {
                canvas.drawRect(0.0f, 0.0f, view.getWidth(), view.getHeight(), paint);
            }
        } else {
            aVar.c(canvas);
            if (Color.alpha(paint.getColor()) != 0) {
                canvas.drawRect(0.0f, 0.0f, view.getWidth(), view.getHeight(), paint);
            }
        }
        Drawable drawable = this.f33050e;
        if (drawable == null || this.f33049d == null) {
            return;
        }
        Rect bounds = drawable.getBounds();
        float fWidth = this.f33049d.f33055a - (bounds.width() / 2.0f);
        float fHeight = this.f33049d.f33056b - (bounds.height() / 2.0f);
        canvas.translate(fWidth, fHeight);
        this.f33050e.draw(canvas);
        canvas.translate(-fWidth, -fHeight);
    }

    public final void b(e.C0415e c0415e) {
        View view = this.f33047b;
        if (c0415e == null) {
            this.f33049d = null;
        } else {
            e.C0415e c0415e2 = this.f33049d;
            if (c0415e2 == null) {
                this.f33049d = new e.C0415e(c0415e);
            } else {
                float f10 = c0415e.f33055a;
                float f11 = c0415e.f33056b;
                float f12 = c0415e.f33057c;
                c0415e2.f33055a = f10;
                c0415e2.f33056b = f11;
                c0415e2.f33057c = f12;
            }
            if (c0415e.f33057c + 1.0E-4f >= p324u6.a.b(c0415e.f33055a, c0415e.f33056b, view.getWidth(), view.getHeight())) {
                this.f33049d.f33057c = Float.MAX_VALUE;
            }
        }
        view.invalidate();
    }
}
