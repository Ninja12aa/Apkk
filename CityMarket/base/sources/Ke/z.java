package Ke;

import Je.AbstractC0874a;
import Je.C0875b;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TreeJsonDecoder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"LKe/z;", "LKe/c;", "LJe/a;", "json", "LJe/b;", "value", "<init>", "(LJe/a;LJe/b;)V", "kotlinx-serialization-json"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class z extends AbstractC0884c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final C0875b f4503h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f4504i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f4505j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(@NotNull AbstractC0874a json, @NotNull C0875b value) {
        super(json, value, null, 4, null);
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(value, "value");
        this.f4503h = value;
        this.f4504i = value.f4047a.size();
        this.f4505j = -1;
    }

    @Override // Ie.O
    @NotNull
    public final String S(@NotNull Ge.f descriptor, int i10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return String.valueOf(i10);
    }

    @Override // Ke.AbstractC0884c
    @NotNull
    public final Je.h V(@NotNull String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        return this.f4503h.f4047a.get(Integer.parseInt(tag));
    }

    @Override // Ke.AbstractC0884c
    /* JADX INFO: renamed from: X */
    public final Je.h getF4467e() {
        return this.f4503h;
    }

    @Override // He.c
    public final int l(@NotNull Ge.f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        int i10 = this.f4505j;
        if (i10 >= this.f4504i - 1) {
            return -1;
        }
        int i11 = i10 + 1;
        this.f4505j = i11;
        return i11;
    }
}
