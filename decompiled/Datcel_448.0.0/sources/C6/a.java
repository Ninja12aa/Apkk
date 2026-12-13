package C6;

import Y6.i;
import java.util.HashMap;

/* loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1145a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f1146b;

    public /* synthetic */ a(i iVar, int i9) {
        this.f1145a = i9;
        this.f1146b = iVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1145a) {
            case 0:
                this.f1146b.c(new HashMap());
                break;
            case 1:
                this.f1146b.c(new HashMap());
                break;
            case 2:
                this.f1146b.c(new HashMap());
                break;
            default:
                this.f1146b.b();
                break;
        }
    }
}
