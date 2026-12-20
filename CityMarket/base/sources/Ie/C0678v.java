package Ie;

import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Ie.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ElementMarker.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001\nB)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"LIe/v;", "", "LGe/f;", "descriptor", "Lkotlin/Function2;", "", "", "readIfAbsent", "<init>", "(LGe/f;Lkotlin/jvm/functions/Function2;)V", "a", "kotlinx-serialization-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C0678v {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final long[] f3355e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Ge.f f3356a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Function2<Ge.f, Integer, Boolean> f3357b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f3358c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final long[] f3359d;

    /* JADX INFO: renamed from: Ie.v$a */
    /* JADX INFO: compiled from: ElementMarker.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0016\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"LIe/v$a;", "", "<init>", "()V", "", "EMPTY_HIGH_MARKS", "[J", "kotlinx-serialization-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new a(null);
        f3355e = new long[0];
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0678v(@NotNull Ge.f descriptor, @NotNull Function2<? super Ge.f, ? super Integer, Boolean> readIfAbsent) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(readIfAbsent, "readIfAbsent");
        this.f3356a = descriptor;
        this.f3357b = readIfAbsent;
        int iJ = descriptor.j();
        if (iJ <= 64) {
            this.f3358c = iJ != 64 ? (-1) << iJ : 0L;
            this.f3359d = f3355e;
            return;
        }
        this.f3358c = 0L;
        int i10 = (iJ - 1) >>> 6;
        long[] jArr = new long[i10];
        if ((iJ & 63) != 0) {
            Intrinsics.checkNotNullParameter(jArr, "<this>");
            jArr[i10 - 1] = (-1) << iJ;
        }
        this.f3359d = jArr;
    }
}
