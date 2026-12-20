package E1;

import android.graphics.Rect;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Bounds.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bB\u0011\b\u0016\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0007\u0010\u000b¨\u0006\f"}, d2 = {"LE1/b;", "", "", "left", "top", "right", "bottom", "<init>", "(IIII)V", "Landroid/graphics/Rect;", "rect", "(Landroid/graphics/Rect;)V", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1619a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1620b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1621c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f1622d;

    public b(int i10, int i11, int i12, int i13) {
        this.f1619a = i10;
        this.f1620b = i11;
        this.f1621c = i12;
        this.f1622d = i13;
        if (i10 > i12) {
            throw new IllegalArgumentException(android.support.v4.media.session.c.e(i10, i12, "Left must be less than or equal to right, left: ", ", right: ").toString());
        }
        if (i11 > i13) {
            throw new IllegalArgumentException(android.support.v4.media.session.c.e(i11, i13, "top must be less than or equal to bottom, top: ", ", bottom: ").toString());
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public b(@NotNull Rect rect) {
        this(rect.left, rect.top, rect.right, rect.bottom);
        Intrinsics.checkNotNullParameter(rect, "rect");
    }

    public final int a() {
        return this.f1622d - this.f1620b;
    }

    public final int b() {
        return this.f1621c - this.f1619a;
    }

    @NotNull
    public final Rect c() {
        return new Rect(this.f1619a, this.f1620b, this.f1621c, this.f1622d);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!b.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.d(obj, "null cannot be cast to non-null type androidx.window.core.Bounds");
        b bVar = (b) obj;
        return this.f1619a == bVar.f1619a && this.f1620b == bVar.f1620b && this.f1621c == bVar.f1621c && this.f1622d == bVar.f1622d;
    }

    public final int hashCode() {
        return (((((this.f1619a * 31) + this.f1620b) * 31) + this.f1621c) * 31) + this.f1622d;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(b.class.getSimpleName());
        sb2.append(" { [");
        sb2.append(this.f1619a);
        sb2.append(',');
        sb2.append(this.f1620b);
        sb2.append(',');
        sb2.append(this.f1621c);
        sb2.append(',');
        return p183l7.h.g(sb2, this.f1622d, "] }");
    }
}
