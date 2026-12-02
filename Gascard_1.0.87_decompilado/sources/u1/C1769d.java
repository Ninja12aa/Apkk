package u1;

import java.io.Serializable;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: u1.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1769d implements Serializable {

    /* renamed from: H, reason: collision with root package name */
    public final String f13438H;

    /* renamed from: L, reason: collision with root package name */
    public final String f13439L;

    /* renamed from: M, reason: collision with root package name */
    public final boolean f13440M;

    /* renamed from: Q, reason: collision with root package name */
    public final boolean f13441Q;

    public C1769d(String str, String str2, boolean z3, boolean z4) {
        this.f13438H = str;
        this.f13439L = str2;
        this.f13440M = z3;
        this.f13441Q = z4;
    }

    private final Object readResolve() {
        return new C1770e(this.f13438H, this.f13439L, this.f13440M, this.f13441Q);
    }
}
