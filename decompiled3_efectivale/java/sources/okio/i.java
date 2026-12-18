package okio;

import java.util.ArrayList;
import java.util.Map;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    private final boolean f14190a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f14191b;

    /* renamed from: c, reason: collision with root package name */
    private final o0 f14192c;

    /* renamed from: d, reason: collision with root package name */
    private final Long f14193d;

    /* renamed from: e, reason: collision with root package name */
    private final Long f14194e;

    /* renamed from: f, reason: collision with root package name */
    private final Long f14195f;

    /* renamed from: g, reason: collision with root package name */
    private final Long f14196g;

    /* renamed from: h, reason: collision with root package name */
    private final Map f14197h;

    public i(boolean z6, boolean z7, o0 o0Var, Long l6, Long l7, Long l8, Long l9, Map map) {
        s5.h.f(map, "extras");
        this.f14190a = z6;
        this.f14191b = z7;
        this.f14192c = o0Var;
        this.f14193d = l6;
        this.f14194e = l7;
        this.f14195f = l8;
        this.f14196g = l9;
        this.f14197h = kotlin.collections.c0.k(map);
    }

    public static /* synthetic */ i b(i iVar, boolean z6, boolean z7, o0 o0Var, Long l6, Long l7, Long l8, Long l9, Map map, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            z6 = iVar.f14190a;
        }
        if ((i6 & 2) != 0) {
            z7 = iVar.f14191b;
        }
        if ((i6 & 4) != 0) {
            o0Var = iVar.f14192c;
        }
        if ((i6 & 8) != 0) {
            l6 = iVar.f14193d;
        }
        if ((i6 & 16) != 0) {
            l7 = iVar.f14194e;
        }
        if ((i6 & 32) != 0) {
            l8 = iVar.f14195f;
        }
        if ((i6 & 64) != 0) {
            l9 = iVar.f14196g;
        }
        if ((i6 & 128) != 0) {
            map = iVar.f14197h;
        }
        Long l10 = l9;
        Map map2 = map;
        Long l11 = l7;
        Long l12 = l8;
        return iVar.a(z6, z7, o0Var, l6, l11, l12, l10, map2);
    }

    public final i a(boolean z6, boolean z7, o0 o0Var, Long l6, Long l7, Long l8, Long l9, Map map) {
        s5.h.f(map, "extras");
        return new i(z6, z7, o0Var, l6, l7, l8, l9, map);
    }

    public final Long c() {
        return this.f14193d;
    }

    public final o0 d() {
        return this.f14192c;
    }

    public final boolean e() {
        return this.f14191b;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList();
        if (this.f14190a) {
            arrayList.add("isRegularFile");
        }
        if (this.f14191b) {
            arrayList.add("isDirectory");
        }
        if (this.f14193d != null) {
            arrayList.add("byteCount=" + this.f14193d.longValue());
        }
        if (this.f14194e != null) {
            arrayList.add("createdAt=" + this.f14194e.longValue());
        }
        if (this.f14195f != null) {
            arrayList.add("lastModifiedAt=" + this.f14195f.longValue());
        }
        if (this.f14196g != null) {
            arrayList.add("lastAccessedAt=" + this.f14196g.longValue());
        }
        if (!this.f14197h.isEmpty()) {
            arrayList.add("extras=" + this.f14197h);
        }
        return kotlin.collections.m.L(arrayList, ", ", "FileMetadata(", ")", 0, null, null, 56, null);
    }

    public /* synthetic */ i(boolean z6, boolean z7, o0 o0Var, Long l6, Long l7, Long l8, Long l9, Map map, int i6, s5.f fVar) {
        this((i6 & 1) != 0 ? false : z6, (i6 & 2) != 0 ? false : z7, (i6 & 4) != 0 ? null : o0Var, (i6 & 8) != 0 ? null : l6, (i6 & 16) != 0 ? null : l7, (i6 & 32) != 0 ? null : l8, (i6 & 64) != 0 ? null : l9, (i6 & 128) != 0 ? kotlin.collections.c0.d() : map);
    }
}
