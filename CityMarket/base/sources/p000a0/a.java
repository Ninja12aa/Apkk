package p000a0;

import android.graphics.Rect;
import android.util.Size;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PreferredChildSize.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0080\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"La0/a;", "", "Landroid/graphics/Rect;", "cropRectBeforeScaling", "Landroid/util/Size;", "childSizeToScale", "originalSelectedChildSize", "<init>", "(Landroid/graphics/Rect;Landroid/util/Size;Landroid/util/Size;)V", "camera-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Rect f10433a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Size f10434b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Size f10435c;

    public a(@NotNull Rect cropRectBeforeScaling, @NotNull Size childSizeToScale, @NotNull Size originalSelectedChildSize) {
        Intrinsics.checkNotNullParameter(cropRectBeforeScaling, "cropRectBeforeScaling");
        Intrinsics.checkNotNullParameter(childSizeToScale, "childSizeToScale");
        Intrinsics.checkNotNullParameter(originalSelectedChildSize, "originalSelectedChildSize");
        this.f10433a = cropRectBeforeScaling;
        this.f10434b = childSizeToScale;
        this.f10435c = originalSelectedChildSize;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.a(this.f10433a, aVar.f10433a) && Intrinsics.a(this.f10434b, aVar.f10434b) && Intrinsics.a(this.f10435c, aVar.f10435c);
    }

    public final int hashCode() {
        return this.f10435c.hashCode() + ((this.f10434b.hashCode() + (this.f10433a.hashCode() * 31)) * 31);
    }

    @NotNull
    public final String toString() {
        return "PreferredChildSize(cropRectBeforeScaling=" + this.f10433a + ", childSizeToScale=" + this.f10434b + ", originalSelectedChildSize=" + this.f10435c + ')';
    }
}
