package G0;

import android.net.Uri;
import java.util.ArrayList;
import v0.C1372o;
import x4.AbstractC1451L;

/* loaded from: classes.dex */
public final class l extends m {

    /* renamed from: f, reason: collision with root package name */
    public final j f2349f;

    /* renamed from: t, reason: collision with root package name */
    public final L5.c f2350t;

    public l(C1372o c1372o, AbstractC1451L abstractC1451L, r rVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        super(c1372o, abstractC1451L, rVar, arrayList, arrayList2, arrayList3);
        Uri.parse(((b) abstractC1451L.get(0)).f2299a);
        long j9 = rVar.f2368e;
        j jVar = j9 <= 0 ? null : new j(rVar.f2367d, j9, null);
        this.f2349f = jVar;
        this.f2350t = jVar == null ? new L5.c(new j(0L, -1L, null)) : null;
    }

    @Override // G0.m
    public final String a() {
        return null;
    }

    @Override // G0.m
    public final F0.k d() {
        return this.f2350t;
    }

    @Override // G0.m
    public final j f() {
        return this.f2349f;
    }
}
