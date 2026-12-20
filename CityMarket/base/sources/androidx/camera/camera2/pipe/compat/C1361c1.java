package androidx.camera.camera2.pipe.compat;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: renamed from: androidx.camera.camera2.pipe.compat.c1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Configuration.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0080\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/camera/camera2/pipe/compat/c1;", "", "", "width", "height", "format", "<init>", "(III)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class C1361c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f12834a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f12835b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f12836c;

    public C1361c1(int i10, int i11, int i12) {
        this.f12834a = i10;
        this.f12835b = i11;
        this.f12836c = i12;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1361c1)) {
            return false;
        }
        C1361c1 c1361c1 = (C1361c1) obj;
        return this.f12834a == c1361c1.f12834a && this.f12835b == c1361c1.f12835b && this.f12836c == c1361c1.f12836c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f12836c) + p183l7.h.e(this.f12835b, Integer.hashCode(this.f12834a) * 31, 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("InputConfigData(width=");
        sb2.append(this.f12834a);
        sb2.append(", height=");
        sb2.append(this.f12835b);
        sb2.append(", format=");
        return androidx.camera.camera2.pipe.internal.j.o(sb2, this.f12836c, ')');
    }
}
