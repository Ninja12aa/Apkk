package p317u;

import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import p350w0.b;

/* JADX INFO: renamed from: u.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AuthenticationCallbackProvider.java */
/* JADX INFO: loaded from: classes.dex */
public class C3318a extends b.AbstractC0482b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C3319b f36379a;

    public C3318a(C3319b c3319b) {
        this.f36379a = c3319b;
    }

    @Override // p350w0.b.AbstractC0482b
    public final void a(int i10, CharSequence charSequence) {
        this.f36379a.f36382c.a(i10, charSequence);
    }

    @Override // p350w0.b.AbstractC0482b
    public final void b() {
        this.f36379a.f36382c.b();
    }

    @Override // p350w0.b.AbstractC0482b
    public final void c(CharSequence charSequence) {
        this.f36379a.f36382c.c(charSequence);
    }

    @Override // p350w0.b.AbstractC0482b
    public final void d(b.c cVar) {
        q.c cVar2 = null;
        b.d dVar = cVar.f36783a;
        if (dVar != null) {
            Cipher cipher = dVar.f36785b;
            if (cipher != null) {
                cVar2 = new q.c(cipher);
            } else {
                Signature signature = dVar.f36784a;
                if (signature != null) {
                    cVar2 = new q.c(signature);
                } else {
                    Mac mac = dVar.f36786c;
                    if (mac != null) {
                        cVar2 = new q.c(mac);
                    }
                }
            }
        }
        this.f36379a.f36382c.d(new q.b(cVar2, 2));
    }
}
