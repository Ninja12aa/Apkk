package p371x6;

import android.graphics.Typeface;
import p308t6.c;
import p308t6.d;

/* JADX INFO: compiled from: CancelableFontCallback.java */
/* JADX INFO: loaded from: classes.dex */
public final class a extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Typeface f37357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC0493a f37358b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f37359c;

    /* JADX INFO: renamed from: x6.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CancelableFontCallback.java */
    public interface InterfaceC0493a {
    }

    public a(InterfaceC0493a interfaceC0493a, Typeface typeface) {
        this.f37357a = typeface;
        this.f37358b = interfaceC0493a;
    }

    @Override // p371x6.f
    public final void a(int i10) {
        if (this.f37359c) {
            return;
        }
        d dVar = ((c) this.f37358b).f36062a;
        if (dVar.j(this.f37357a)) {
            dVar.h(false);
        }
    }

    @Override // p371x6.f
    public final void b(Typeface typeface, boolean z10) {
        if (this.f37359c) {
            return;
        }
        d dVar = ((c) this.f37358b).f36062a;
        if (dVar.j(typeface)) {
            dVar.h(false);
        }
    }
}
