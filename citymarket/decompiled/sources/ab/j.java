package ab;

import java.io.IOException;

/* loaded from: classes3.dex */
public final class j extends RuntimeException {

    /* renamed from: a, reason: collision with root package name */
    private IOException f640a;

    /* renamed from: b, reason: collision with root package name */
    private final IOException f641b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(IOException iOException) {
        super(iOException);
        aa.k.f(iOException, "firstConnectException");
        this.f641b = iOException;
        this.f640a = iOException;
    }

    public final void a(IOException iOException) {
        aa.k.f(iOException, "e");
        n9.b.a(this.f641b, iOException);
        this.f640a = iOException;
    }

    public final IOException b() {
        return this.f641b;
    }

    public final IOException c() {
        return this.f640a;
    }
}
