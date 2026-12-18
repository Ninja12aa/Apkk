package j$.time.chrono;

/* loaded from: classes2.dex */
public interface b extends j$.time.temporal.m, j$.time.temporal.o, Comparable {
    m a();

    @Override // j$.time.temporal.m
    b c(long j6, j$.time.temporal.q qVar);

    @Override // j$.time.temporal.m
    b d(long j6, j$.time.temporal.s sVar);

    @Override // j$.time.temporal.n
    boolean e(j$.time.temporal.q qVar);

    int hashCode();

    String toString();

    long w();

    e x(j$.time.j jVar);

    /* renamed from: z */
    int compareTo(b bVar);
}
