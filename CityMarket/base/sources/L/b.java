package L;

import android.util.Range;
import androidx.camera.camera2.pipe.internal.j;
import androidx.camera.core.featuregroup.impl.feature.FeatureTypeInternal;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: FpsRangeFeature.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\u0007B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"LL/b;", "LJ/a;", "", "minFps", "maxFps", "<init>", "(II)V", "a", "camera-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class b extends J.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final Range<Integer> f4509e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4510b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4511c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final FeatureTypeInternal f4512d = FeatureTypeInternal.FPS_RANGE;

    /* JADX INFO: compiled from: FpsRangeFeature.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"LL/b$a;", "", "<init>", "()V", "Landroid/util/Range;", "", "DEFAULT_FPS_RANGE", "Landroid/util/Range;", "camera-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new a(null);
        f4509e = new Range<>(30, 30);
    }

    public b(int i10, int i11) {
        this.f4510b = i10;
        this.f4511c = i11;
    }

    @Override // J.a
    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final FeatureTypeInternal getF4514c() {
        return this.f4512d;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("FpsRangeFeature(minFps=");
        sb2.append(this.f4510b);
        sb2.append(", maxFps=");
        return j.o(sb2, this.f4511c, ')');
    }
}
