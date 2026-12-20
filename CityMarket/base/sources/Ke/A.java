package Ke;

import Je.AbstractC0874a;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TreeJsonDecoder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"LKe/A;", "LKe/y;", "LJe/a;", "json", "LJe/A;", "value", "<init>", "(LJe/a;LJe/A;)V", "kotlinx-serialization-json"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class A extends y {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public final Je.A f4419l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    public final List<String> f4420m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f4421n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f4422o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A(@NotNull AbstractC0874a json, @NotNull Je.A value) {
        super(json, value, null, null, 12, null);
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(value, "value");
        this.f4419l = value;
        List<String> listI0 = CollectionsKt.i0(value.f4034a.keySet());
        this.f4420m = listI0;
        this.f4421n = listI0.size() * 2;
        this.f4422o = -1;
    }

    @Override // Ke.y, Ie.O
    @NotNull
    public final String S(@NotNull Ge.f descriptor, int i10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return this.f4420m.get(i10 / 2);
    }

    @Override // Ke.y, Ke.AbstractC0884c
    @NotNull
    public final Je.h V(@NotNull String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (this.f4422o % 2 != 0) {
            return (Je.h) p174kotlin.collections.I.g(this.f4419l, tag);
        }
        Ie.A a10 = Je.i.f4086a;
        return tag == null ? Je.x.INSTANCE : new Je.t(tag, true, null, 4, null);
    }

    @Override // Ke.y, Ke.AbstractC0884c
    /* JADX INFO: renamed from: X */
    public final Je.h getF4499h() {
        return this.f4419l;
    }

    @Override // Ke.y
    @NotNull
    /* JADX INFO: renamed from: a0, reason: from getter */
    public final Je.A getF4467e() {
        return this.f4419l;
    }

    @Override // Ke.y, Ke.AbstractC0884c, Ie.i0, He.c
    public final void c(@NotNull Ge.f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
    }

    @Override // Ke.y, He.c
    public final int l(@NotNull Ge.f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        int i10 = this.f4422o;
        if (i10 >= this.f4421n - 1) {
            return -1;
        }
        int i11 = i10 + 1;
        this.f4422o = i11;
        return i11;
    }
}
