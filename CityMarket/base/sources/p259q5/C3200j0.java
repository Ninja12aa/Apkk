package p259q5;

import F5.h;
import android.os.Looper;
import androidx.annotation.NonNull;
import p243p5.a;
import p243p5.g;
import p243p5.o;

/* JADX INFO: renamed from: q5.j0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C3200j0 extends C3230z {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f35128c;

    public C3200j0(g gVar) {
        super("Method is not supported by connectionless client. APIs supporting connectionless client must not call this method.");
        this.f35128c = gVar;
    }

    @Override // p243p5.h
    public final <A extends a.b, T extends com.google.android.gms.common.api.internal.a<? extends o, A>> T d(@NonNull T t10) {
        g gVar = this.f35128c;
        gVar.getClass();
        t10.h();
        C3191f c3191f = gVar.f34430j;
        c3191f.getClass();
        C3221u0 c3221u0 = new C3221u0(new I0(1, t10), c3191f.f35108i.get(), gVar);
        h hVar = c3191f.f35113n;
        hVar.sendMessage(hVar.obtainMessage(4, c3221u0));
        return t10;
    }

    @Override // p243p5.h
    public final Looper f() {
        return this.f35128c.f34427g;
    }
}
