package p308t6;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.view.View;
import androidx.annotation.NonNull;
import java.util.Collection;
import p183l7.i;

/* JADX INFO: compiled from: MultiViewUpdateListener.java */
/* JADX INFO: loaded from: classes.dex */
public class l implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f36140a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View[] f36141b;

    /* JADX INFO: compiled from: MultiViewUpdateListener.java */
    public interface a {
        void d(@NonNull ValueAnimator valueAnimator, @NonNull View view);
    }

    @SuppressLint({"LambdaLast"})
    public l(@NonNull a aVar, @NonNull Collection<View> collection) {
        this.f36140a = aVar;
        this.f36141b = (View[]) collection.toArray(new View[0]);
    }

    @SuppressLint({"LambdaLast"})
    public l(@NonNull a aVar, @NonNull View... viewArr) {
        this.f36140a = aVar;
        this.f36141b = viewArr;
    }

    @NonNull
    public static l a(@NonNull View... viewArr) {
        return new l(new i(9), viewArr);
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
        for (View view : this.f36141b) {
            this.f36140a.d(valueAnimator, view);
        }
    }
}
