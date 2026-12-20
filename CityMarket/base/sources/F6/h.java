package F6;

import android.annotation.TargetApi;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: CutoutDrawable.java */
/* JADX INFO: loaded from: classes.dex */
public class h extends B6.g {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final /* synthetic */ int f2021z = 0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    public b f2022y;

    /* JADX INFO: compiled from: CutoutDrawable.java */
    public static final class b extends B6.g.b {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        @NonNull
        public final RectF f2023s;

        private b(@NonNull B6.l lVar, @NonNull RectF rectF) {
            super(lVar, null);
            this.f2023s = rectF;
        }

        private b(@NonNull b bVar) {
            super(bVar);
            this.f2023s = bVar.f2023s;
        }

        @Override // B6.g.b, android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public final Drawable newDrawable() {
            int i10 = h.f2021z;
            c cVar = new c(this);
            cVar.invalidateSelf();
            return cVar;
        }
    }

    /* JADX INFO: compiled from: CutoutDrawable.java */
    @TargetApi(18)
    public static class c extends h {
        public c(@NonNull b bVar) {
            super(bVar);
        }

        @Override // B6.g
        public final void f(@NonNull Canvas canvas) {
            if (this.f2022y.f2023s.isEmpty()) {
                super.f(canvas);
                return;
            }
            canvas.save();
            canvas.clipOutRect(this.f2022y.f2023s);
            super.f(canvas);
            canvas.restore();
        }
    }

    private h(@NonNull b bVar) {
        super(bVar);
        this.f2022y = bVar;
    }

    @Override // B6.g, android.graphics.drawable.Drawable
    @NonNull
    public final Drawable mutate() {
        this.f2022y = new b(this.f2022y);
        return this;
    }

    public final void x(float f10, float f11, float f12, float f13) {
        RectF rectF = this.f2022y.f2023s;
        if (f10 == rectF.left && f11 == rectF.top && f12 == rectF.right && f13 == rectF.bottom) {
            return;
        }
        rectF.set(f10, f11, f12, f13);
        invalidateSelf();
    }
}
