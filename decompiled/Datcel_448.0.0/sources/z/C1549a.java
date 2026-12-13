package z;

import java.util.concurrent.CancellationException;

/* renamed from: z.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1549a {

    /* renamed from: c, reason: collision with root package name */
    public static final C1549a f17878c;

    /* renamed from: d, reason: collision with root package name */
    public static final C1549a f17879d;

    /* renamed from: a, reason: collision with root package name */
    public final boolean f17880a;

    /* renamed from: b, reason: collision with root package name */
    public final CancellationException f17881b;

    static {
        if (h.f17893d) {
            f17879d = null;
            f17878c = null;
        } else {
            f17879d = new C1549a(false, null);
            f17878c = new C1549a(true, null);
        }
    }

    public C1549a(boolean z8, CancellationException cancellationException) {
        this.f17880a = z8;
        this.f17881b = cancellationException;
    }
}
