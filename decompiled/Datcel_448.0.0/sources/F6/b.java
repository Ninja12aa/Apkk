package F6;

import Y6.i;
import com.google.android.play.core.install.zza;

/* loaded from: classes.dex */
public final /* synthetic */ class b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2250a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f2251b;

    public /* synthetic */ b(h hVar, int i9) {
        this.f2250a = i9;
        this.f2251b = hVar;
    }

    public final void a(zza zzaVar) {
        switch (this.f2250a) {
            case 0:
                Z6.h hVar = this.f2251b.f2267d;
                if (hVar != null) {
                    hVar.b(Integer.valueOf(zzaVar.f10611a));
                    break;
                }
                break;
            default:
                h hVar2 = this.f2251b;
                Z6.h hVar3 = hVar2.f2267d;
                int i9 = zzaVar.f10611a;
                if (hVar3 != null) {
                    hVar3.b(Integer.valueOf(i9));
                }
                if (i9 != 11) {
                    int i10 = zzaVar.f10614d;
                    if (i10 != 0) {
                        i iVar = hVar2.f2269f;
                        if (iVar != null) {
                            iVar.a(null, "Error during installation", String.valueOf(i10));
                        }
                        hVar2.f2269f = null;
                        break;
                    }
                } else {
                    i iVar2 = hVar2.f2269f;
                    if (iVar2 != null) {
                        iVar2.c(null);
                    }
                    hVar2.f2269f = null;
                    break;
                }
                break;
        }
    }
}
