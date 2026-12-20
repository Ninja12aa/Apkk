package p259q5;

import java.util.Objects;
import p227o5.C3125b;

/* JADX INFO: renamed from: q5.z0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC3231z0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ B0 f35198a;

    public RunnableC3231z0(B0 b10) {
        Objects.requireNonNull(b10);
        this.f35198a = b10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f35198a.f34920k.b(new C3125b(4));
    }
}
