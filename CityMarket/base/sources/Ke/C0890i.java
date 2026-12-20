package Ke;

import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Ke.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Composers.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"LKe/i;", "LKe/h;", "LKe/m;", "writer", "", "forceQuoting", "<init>", "(LKe/m;Z)V", "kotlinx-serialization-json"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C0890i extends C0889h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f4479c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0890i(@NotNull m writer, boolean z10) {
        super(writer);
        Intrinsics.checkNotNullParameter(writer, "writer");
        this.f4479c = z10;
    }

    @Override // Ke.C0889h
    public final void j(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (this.f4479c) {
            super.j(value);
        } else {
            h(value);
        }
    }
}
