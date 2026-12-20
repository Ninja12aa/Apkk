package Ke;

import Je.AbstractC0874a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TreeJsonDecoder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"LKe/v;", "LKe/c;", "LJe/a;", "json", "LJe/h;", "value", "", "polymorphicDiscriminator", "<init>", "(LJe/a;LJe/h;Ljava/lang/String;)V", "kotlinx-serialization-json"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class v extends AbstractC0884c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final Je.h f4493h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(@NotNull AbstractC0874a json, @NotNull Je.h value, @Nullable String str) {
        super(json, value, str, null);
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(value, "value");
        this.f4493h = value;
        this.f3317b.add("primitive");
    }

    public /* synthetic */ v(AbstractC0874a abstractC0874a, Je.h hVar, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(abstractC0874a, hVar, (i10 & 4) != 0 ? null : str);
    }

    @Override // Ke.AbstractC0884c
    @NotNull
    public final Je.h V(@NotNull String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (tag == "primitive") {
            return this.f4493h;
        }
        throw new IllegalArgumentException("This input can only handle primitives with 'primitive' tag");
    }

    @Override // Ke.AbstractC0884c
    @NotNull
    /* JADX INFO: renamed from: X, reason: from getter */
    public final Je.h getF4493h() {
        return this.f4493h;
    }

    @Override // He.c
    public final int l(@NotNull Ge.f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return 0;
    }
}
