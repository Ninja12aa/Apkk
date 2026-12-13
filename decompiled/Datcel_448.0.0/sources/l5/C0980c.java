package l5;

import o5.m;
import org.apache.tika.utils.StringUtils;

/* renamed from: l5.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0980c {

    /* renamed from: a, reason: collision with root package name */
    public final int f14167a;

    /* renamed from: b, reason: collision with root package name */
    public final m f14168b;

    /* renamed from: c, reason: collision with root package name */
    public final m f14169c;

    /* renamed from: d, reason: collision with root package name */
    public final o5.c f14170d;

    /* renamed from: e, reason: collision with root package name */
    public final o5.c f14171e;

    public C0980c(int i9, m mVar, o5.c cVar, o5.c cVar2, m mVar2) {
        this.f14167a = i9;
        this.f14168b = mVar;
        this.f14170d = cVar;
        this.f14171e = cVar2;
        this.f14169c = mVar2;
    }

    public final String toString() {
        return "Change: " + h.e.r(this.f14167a) + StringUtils.SPACE + this.f14170d;
    }
}
