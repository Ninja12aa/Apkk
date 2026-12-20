package p302t0;

import androidx.annotation.NonNull;
import java.util.List;

/* JADX INFO: compiled from: GradientColorInflaterCompat.java */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f36000a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float[] f36001b;

    public f(int i10, int i11) {
        this.f36000a = new int[]{i10, i11};
        this.f36001b = new float[]{0.0f, 1.0f};
    }

    public f(int i10, int i11, int i12) {
        this.f36000a = new int[]{i10, i11, i12};
        this.f36001b = new float[]{0.0f, 0.5f, 1.0f};
    }

    public f(@NonNull List<Integer> list, @NonNull List<Float> list2) {
        int size = list.size();
        this.f36000a = new int[size];
        this.f36001b = new float[size];
        for (int i10 = 0; i10 < size; i10++) {
            this.f36000a[i10] = list.get(i10).intValue();
            this.f36001b[i10] = list2.get(i10).floatValue();
        }
    }
}
