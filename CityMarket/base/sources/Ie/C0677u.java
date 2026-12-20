package Ie;

import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.time.Duration;
import p174kotlin.time.DurationUnit;

/* JADX INFO: renamed from: Ie.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BuiltInSerializers.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"LIe/u;", "LEe/b;", "Lkotlin/time/a;", "<init>", "()V", "kotlinx-serialization-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C0677u implements Ee.b<Duration> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final C0677u f3351a = new C0677u();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final a0 f3352b = new a0("kotlin.time.Duration", Ge.e.i.f2486a);

    private C0677u() {
    }

    @Override // Ee.h, Ee.a
    @NotNull
    public final Ge.f a() {
        return f3352b;
    }

    @Override // Ee.a
    public final Object b(He.e decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Duration.a aVar = Duration.f32970b;
        String value = decoder.r();
        aVar.getClass();
        Intrinsics.checkNotNullParameter(value, "value");
        try {
            long jD = p174kotlin.time.b.d(value);
            if (jD == Duration.f32973e) {
                throw new IllegalStateException("invariant failed");
            }
            return Duration.d(jD);
        } catch (IllegalArgumentException e10) {
            throw new IllegalArgumentException(android.support.v4.media.session.c.k("Invalid ISO duration string format: '", value, "'."), e10);
        }
    }

    @Override // Ee.h
    public final void d(He.f encoder, Object obj) {
        long j10;
        long j11 = ((Duration) obj).f32974a;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Duration.a aVar = Duration.f32970b;
        StringBuilder sb2 = new StringBuilder();
        if (j11 < 0) {
            sb2.append('-');
        }
        sb2.append("PT");
        boolean z10 = true;
        if (j11 < 0) {
            j10 = ((-(j11 >> 1)) << 1) + ((long) (((int) j11) & 1));
            Duration.f32970b.getClass();
            int i10 = p268qe.a.f35415a;
        } else {
            j10 = j11;
        }
        long jM = Duration.m(j10, DurationUnit.HOURS);
        int iM = Duration.k(j10) ? 0 : (int) (Duration.m(j10, DurationUnit.MINUTES) % ((long) 60));
        int iM2 = Duration.k(j10) ? 0 : (int) (Duration.m(j10, DurationUnit.SECONDS) % ((long) 60));
        int iJ = Duration.j(j10);
        if (Duration.k(j11)) {
            jM = 9999999999999L;
        }
        boolean z11 = jM != 0;
        boolean z12 = (iM2 == 0 && iJ == 0) ? false : true;
        if (iM == 0 && (!z12 || !z11)) {
            z10 = false;
        }
        if (z11) {
            sb2.append(jM);
            sb2.append('H');
        }
        if (z10) {
            sb2.append(iM);
            sb2.append('M');
        }
        if (z12 || (!z11 && !z10)) {
            Duration.c(sb2, iM2, iJ, 9, "S", true);
        }
        encoder.C(sb2.toString());
    }
}
