package S0;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes.dex */
public final class B {

    /* renamed from: b, reason: collision with root package name */
    public static final AtomicLong f5877b = new AtomicLong();

    /* renamed from: a, reason: collision with root package name */
    public final long f5878a;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public B(A0.k kVar) {
        this(0L);
        Uri uri = kVar.f40a;
        Map map = Collections.EMPTY_MAP;
    }

    public B(long j9) {
        this.f5878a = j9;
    }
}
