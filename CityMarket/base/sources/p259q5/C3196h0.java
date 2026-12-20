package p259q5;

import androidx.annotation.NonNull;
import java.util.Objects;
import java.util.Set;
import p227o5.C3125b;
import p243p5.a;
import p275r5.AbstractC3234c;
import p275r5.InterfaceC3242k;

/* JADX INFO: renamed from: q5.h0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C3196h0 implements AbstractC3234c.InterfaceC0450c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a.f f35120a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3183b f35121b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public InterfaceC3242k f35122c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Set f35123d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f35124e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C3191f f35125f;

    public C3196h0(C3191f c3191f, a.f fVar, C3183b c3183b) {
        Objects.requireNonNull(c3191f);
        this.f35125f = c3191f;
        this.f35122c = null;
        this.f35123d = null;
        this.f35124e = false;
        this.f35120a = fVar;
        this.f35121b = c3183b;
    }

    @Override // p275r5.AbstractC3234c.InterfaceC0450c
    public final void a(@NonNull C3125b c3125b) {
        this.f35125f.f35113n.post(new RunnableC3194g0(this, c3125b));
    }

    public final void b(C3125b c3125b) {
        C3190e0 c3190e0 = (C3190e0) this.f35125f.f35109j.get(this.f35121b);
        if (c3190e0 != null) {
            c3190e0.m(c3125b);
        }
    }
}
