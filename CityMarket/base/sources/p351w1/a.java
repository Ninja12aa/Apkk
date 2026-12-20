package p351w1;

import android.text.TextUtils;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: CountingIdlingResource.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f36787a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicInteger f36788b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f36789c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile long f36790d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile long f36791e;

    public a(String str) {
        this(str, false);
    }

    public a(String str, boolean z10) {
        this.f36788b = new AtomicInteger(0);
        this.f36790d = 0L;
        this.f36791e = 0L;
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("resourceName cannot be empty or null!");
        }
        this.f36787a = str;
        this.f36789c = z10;
    }
}
