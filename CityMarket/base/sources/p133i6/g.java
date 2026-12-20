package p133i6;

import android.view.View;
import androidx.annotation.NonNull;
import com.google.android.material.carousel.CarouselLayoutManager;
import com.google.android.material.carousel.b;

/* JADX INFO: compiled from: CarouselStrategy.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class g {
    public static float a(float f10, float f11, float f12) {
        return 1.0f - ((f10 - f12) / (f11 - f12));
    }

    public abstract b b(@NonNull CarouselLayoutManager carouselLayoutManager, @NonNull View view);

    public boolean c(int i10, CarouselLayoutManager carouselLayoutManager) {
        return false;
    }
}
