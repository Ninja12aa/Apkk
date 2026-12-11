package androidx.concurrent.futures;

import java.util.concurrent.CancellationException;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: c, reason: collision with root package name */
    public static final b f5570c;

    /* renamed from: d, reason: collision with root package name */
    public static final b f5571d;

    /* renamed from: a, reason: collision with root package name */
    public final boolean f5572a;

    /* renamed from: b, reason: collision with root package name */
    public final CancellationException f5573b;

    static {
        if (j.GENERATE_CANCELLATION_CAUSES) {
            f5571d = null;
            f5570c = null;
        } else {
            f5571d = new b(false, null);
            f5570c = new b(true, null);
        }
    }

    public b(boolean z2, CancellationException cancellationException) {
        this.f5572a = z2;
        this.f5573b = cancellationException;
    }
}
