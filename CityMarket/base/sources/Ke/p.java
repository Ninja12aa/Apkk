package Ke;

import Ie.C0678v;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.C2986p;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JsonElementMarker.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"LKe/p;", "", "LGe/f;", "descriptor", "<init>", "(LGe/f;)V", "kotlinx-serialization-json"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final C0678v f4486a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f4487b;

    /* JADX INFO: compiled from: JsonElementMarker.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a extends C2986p implements Function2<Ge.f, Integer, Boolean> {
        public a(Object obj) {
            super(2, obj, p.class, "readIfAbsent", "readIfAbsent(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Z", 0);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Boolean invoke(Ge.f fVar, Integer num) {
            Ge.f p10 = fVar;
            int iIntValue = num.intValue();
            Intrinsics.checkNotNullParameter(p10, "p0");
            p pVar = (p) this.receiver;
            pVar.getClass();
            boolean z10 = !p10.n(iIntValue) && p10.m(iIntValue).h();
            pVar.f4487b = z10;
            return Boolean.valueOf(z10);
        }
    }

    public p(@NotNull Ge.f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        this.f4486a = new C0678v(descriptor, new a(this));
    }
}
