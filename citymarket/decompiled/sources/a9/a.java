package a9;

import c9.n;
import c9.o;
import c9.s;
import c9.u;
import com.genexus.android.websockets.WebSocketClient;
import com.google.common.base.Preconditions;
import com.google.common.primitives.UnsignedLongs;
import e9.a;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes3.dex */
final class a extends e9.a {

    /* renamed from: b, reason: collision with root package name */
    static final List f516b = Collections.singletonList("X-Cloud-Trace-Context");

    /* renamed from: c, reason: collision with root package name */
    static final s f517c = s.a().b(true).a();

    /* renamed from: d, reason: collision with root package name */
    static final s f518d = s.f5877b;

    /* renamed from: e, reason: collision with root package name */
    static final int f519e = 3;

    /* renamed from: f, reason: collision with root package name */
    private static final u f520f = u.b().b();

    a() {
    }

    private static long b(o oVar) {
        ByteBuffer allocate = ByteBuffer.allocate(8);
        allocate.put(oVar.c());
        return allocate.getLong(0);
    }

    @Override // e9.a
    public void a(n nVar, Object obj, a.c cVar) {
        Preconditions.checkNotNull(nVar, "spanContext");
        Preconditions.checkNotNull(cVar, "setter");
        Preconditions.checkNotNull(obj, "carrier");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(nVar.b().c());
        sb2.append('/');
        sb2.append(UnsignedLongs.toString(b(nVar.a())));
        sb2.append(";o=");
        sb2.append(nVar.c().d() ? WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED : WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED);
        cVar.put(obj, "X-Cloud-Trace-Context", sb2.toString());
    }
}
