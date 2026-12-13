package x1;

import java.util.List;
import x4.AbstractC1451L;

/* renamed from: x1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1436a {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC1451L f17438a;

    /* renamed from: b, reason: collision with root package name */
    public final long f17439b;

    /* renamed from: c, reason: collision with root package name */
    public final long f17440c;

    /* renamed from: d, reason: collision with root package name */
    public final long f17441d;

    public C1436a(long j9, long j10, List list) {
        this.f17438a = AbstractC1451L.D(list);
        this.f17439b = j9;
        this.f17440c = j10;
        long j11 = -9223372036854775807L;
        if (j9 != -9223372036854775807L && j10 != -9223372036854775807L) {
            j11 = j9 + j10;
        }
        this.f17441d = j11;
    }
}
