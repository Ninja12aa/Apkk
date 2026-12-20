package androidx.room;

import java.io.File;
import t0.c;

/* loaded from: classes.dex */
class k implements c.InterfaceC0289c {

    /* renamed from: a, reason: collision with root package name */
    private final String f4567a;

    /* renamed from: b, reason: collision with root package name */
    private final File f4568b;

    /* renamed from: c, reason: collision with root package name */
    private final c.InterfaceC0289c f4569c;

    k(String str, File file, c.InterfaceC0289c interfaceC0289c) {
        this.f4567a = str;
        this.f4568b = file;
        this.f4569c = interfaceC0289c;
    }

    @Override // t0.c.InterfaceC0289c
    public t0.c a(c.b bVar) {
        return new j(bVar.f34210a, this.f4567a, this.f4568b, bVar.f34212c.f34209a, this.f4569c.a(bVar));
    }
}
