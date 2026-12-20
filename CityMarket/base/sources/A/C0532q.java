package A;

import androidx.camera.camera2.compat.quirk.ExtraCroppingQuirk;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: A.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MaxPreviewSize.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"LA/q;", "", "Landroidx/camera/camera2/compat/quirk/ExtraCroppingQuirk;", "extraCroppingQuirk", "<init>", "(Landroidx/camera/camera2/compat/quirk/ExtraCroppingQuirk;)V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C0532q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final ExtraCroppingQuirk f57a;

    /* JADX WARN: Multi-variable type inference failed */
    public C0532q() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public C0532q(@Nullable ExtraCroppingQuirk extraCroppingQuirk) {
        this.f57a = extraCroppingQuirk;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C0532q(ExtraCroppingQuirk extraCroppingQuirk, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i10 & 1) != 0) {
            p396z.c.f38130a.getClass();
            extraCroppingQuirk = (ExtraCroppingQuirk) p396z.c.a(ExtraCroppingQuirk.class);
        }
        this(extraCroppingQuirk);
    }
}
