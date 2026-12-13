package o;

import java.util.ArrayList;
import q.b1;

/* loaded from: classes.dex */
public final class i extends E2.e {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f14489c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f14490d;

    /* renamed from: e, reason: collision with root package name */
    public int f14491e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f14492f;

    public i(Q6.b bVar) {
        this.f14489c = 0;
        this.f14492f = bVar;
        this.f14490d = false;
        this.f14491e = 0;
    }

    @Override // U.Q
    public final void a() {
        switch (this.f14489c) {
            case 0:
                int i9 = this.f14491e + 1;
                this.f14491e = i9;
                Q6.b bVar = (Q6.b) this.f14492f;
                if (i9 == ((ArrayList) bVar.f5470c).size()) {
                    E2.e eVar = (E2.e) bVar.f5472e;
                    if (eVar != null) {
                        eVar.a();
                    }
                    this.f14491e = 0;
                    this.f14490d = false;
                    bVar.f5469b = false;
                    break;
                }
                break;
            default:
                if (!this.f14490d) {
                    ((b1) this.f14492f).f15245a.setVisibility(this.f14491e);
                    break;
                }
                break;
        }
    }

    @Override // E2.e, U.Q
    public void b() {
        switch (this.f14489c) {
            case 1:
                this.f14490d = true;
                break;
        }
    }

    @Override // E2.e, U.Q
    public final void c() {
        switch (this.f14489c) {
            case 0:
                if (!this.f14490d) {
                    this.f14490d = true;
                    E2.e eVar = (E2.e) ((Q6.b) this.f14492f).f5472e;
                    if (eVar != null) {
                        eVar.c();
                        break;
                    }
                }
                break;
            default:
                ((b1) this.f14492f).f15245a.setVisibility(0);
                break;
        }
    }

    public i(b1 b1Var, int i9) {
        this.f14489c = 1;
        this.f14492f = b1Var;
        this.f14491e = i9;
        this.f14490d = false;
    }
}
