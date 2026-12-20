package p259q5;

import W5.C1246k;
import androidx.annotation.NonNull;
import p227o5.C3127d;
import p243p5.a;
import p5.a.b;

/* JADX INFO: renamed from: q5.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3209o<A extends a.b, L> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3201k f35146a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3127d[] f35147b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f35148c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f35149d;

    public AbstractC3209o(@NonNull C3201k<L> c3201k) {
        this(c3201k, null, false, 0);
    }

    public AbstractC3209o(@NonNull C3201k<L> c3201k, @NonNull C3127d[] c3127dArr, boolean z10) {
        this(c3201k, c3127dArr, z10, 0);
    }

    public AbstractC3209o(@NonNull C3201k<L> c3201k, C3127d[] c3127dArr, boolean z10, int i10) {
        this.f35146a = c3201k;
        this.f35147b = c3127dArr;
        this.f35148c = z10;
        this.f35149d = i10;
    }

    public abstract void a(@NonNull A a10, @NonNull C1246k<Void> c1246k);
}
