package Y6;

import R2.C;
import Z6.q;
import Z6.r;
import android.util.Log;

/* loaded from: classes.dex */
public final class i implements q {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8069a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8070b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f8071c;

    public /* synthetic */ i(int i9, Object obj, Object obj2) {
        this.f8069a = i9;
        this.f8071c = obj;
        this.f8070b = obj2;
    }

    @Override // Z6.q
    public final void a(Object obj, String str, String str2) {
        switch (this.f8069a) {
            case 0:
                Log.e("RestorationChannel", "Error " + str + " while sending restoration data to framework: " + str2);
                break;
            default:
                ((Q6.g) this.f8070b).a(((r) ((C) this.f8071c).f5718c).f8218c.c(obj, str, str2));
                break;
        }
    }

    @Override // Z6.q
    public final void b() {
        switch (this.f8069a) {
            case 0:
                break;
            default:
                ((Q6.g) this.f8070b).a(null);
                break;
        }
    }

    @Override // Z6.q
    public final void c(Object obj) {
        switch (this.f8069a) {
            case 0:
                ((O1.e) this.f8071c).f4980d = (byte[]) this.f8070b;
                break;
            default:
                ((Q6.g) this.f8070b).a(((r) ((C) this.f8071c).f5718c).f8218c.a(obj));
                break;
        }
    }

    private final void d() {
    }
}
