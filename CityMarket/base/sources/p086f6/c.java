package p086f6;

import F0.j;
import android.view.View;
import androidx.annotation.NonNull;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* JADX INFO: compiled from: BottomSheetBehavior.java */
/* JADX INFO: loaded from: classes.dex */
public class c implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27272a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BottomSheetBehavior f27273b;

    public c(BottomSheetBehavior bottomSheetBehavior, int i10) {
        this.f27273b = bottomSheetBehavior;
        this.f27272a = i10;
    }

    @Override // F0.j
    public final boolean a(@NonNull View view) {
        this.f27273b.G(this.f27272a);
        return true;
    }
}
