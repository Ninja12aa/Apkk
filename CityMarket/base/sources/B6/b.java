package B6;

import android.graphics.RectF;
import androidx.annotation.NonNull;
import java.util.Arrays;

/* JADX INFO: compiled from: AdjustedCornerSize.java */
/* JADX INFO: loaded from: classes.dex */
public final class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f366a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f367b;

    public b(float f10, @NonNull c cVar) {
        while (cVar instanceof b) {
            cVar = ((b) cVar).f366a;
            f10 += ((b) cVar).f367b;
        }
        this.f366a = cVar;
        this.f367b = f10;
    }

    @Override // B6.c
    public final float a(@NonNull RectF rectF) {
        return Math.max(0.0f, this.f366a.a(rectF) + this.f367b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f366a.equals(bVar.f366a) && this.f367b == bVar.f367b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f366a, Float.valueOf(this.f367b)});
    }
}
