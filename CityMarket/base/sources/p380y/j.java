package p380y;

import D0.f;
import android.hardware.camera2.params.DynamicRangeProfiles;
import androidx.camera.core.F;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.M;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DynamicRangeProfilesCompatBaseImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Ly/j;", "Ly/h$b;", "<init>", "()V", "a", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class j implements h.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f37608a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final h f37609b = new h(new j());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final Set<F> f37610c = M.b(F.f13462d);

    /* JADX INFO: compiled from: DynamicRangeProfilesCompatBaseImpl.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001f\u0010\u0007\u001a\r\u0012\t\u0012\u00070\u0005¢\u0006\u0002\b\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Ly/j$a;", "", "<init>", "()V", "", "Landroidx/camera/core/F;", "Lkotlin/jvm/internal/EnhancedNullability;", "SDR_ONLY", "Ljava/util/Set;", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // y.h.b
    @NotNull
    public final Set<F> a() {
        return f37610c;
    }

    @Override // y.h.b
    @Nullable
    /* JADX INFO: renamed from: b */
    public final DynamicRangeProfiles getF37607a() {
        return null;
    }

    @Override // y.h.b
    @NotNull
    public final Set<F> c(@NotNull F dynamicRange) {
        Intrinsics.checkNotNullParameter(dynamicRange, "dynamicRange");
        f.a("DynamicRange is not supported: " + dynamicRange, Intrinsics.a(F.f13462d, dynamicRange));
        return f37610c;
    }
}
