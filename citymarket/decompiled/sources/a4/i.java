package a4;

import g4.k;
import ha.q;

/* loaded from: classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    private final String f494a;

    /* renamed from: b, reason: collision with root package name */
    private final k f495b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f496c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f497d;

    public i(String str, k kVar, boolean z10, boolean z11) {
        this.f494a = str;
        this.f495b = kVar;
        this.f496c = z10;
        this.f497d = z11;
    }

    public final k a() {
        return this.f495b;
    }

    public final String b() {
        return this.f494a;
    }

    public final boolean c() {
        return this.f496c;
    }

    public final boolean d() {
        k kVar = this.f495b;
        String imageTag = kVar != null ? kVar.getImageTag() : null;
        return imageTag != null && q.n(imageTag, this.f494a, true);
    }
}
