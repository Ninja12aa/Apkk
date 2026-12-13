package Z6;

import J5.B;
import android.util.Log;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class a implements e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8202a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f8203b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f8204c;

    public /* synthetic */ a(int i9, Object obj, Object obj2) {
        this.f8202a = i9;
        this.f8204c = obj;
        this.f8203b = obj2;
    }

    @Override // Z6.e
    public final void a(ByteBuffer byteBuffer) {
        switch (this.f8202a) {
            case 0:
                B b9 = (B) this.f8204c;
                try {
                    ((c) this.f8203b).h(((n) b9.f3832d).b(byteBuffer));
                    break;
                } catch (RuntimeException e9) {
                    Log.e("BasicMessageChannel#" + ((String) b9.f3830b), "Failed to handle message reply", e9);
                    return;
                }
            default:
                r rVar = (r) this.f8204c;
                q qVar = (q) this.f8203b;
                try {
                    if (byteBuffer == null) {
                        qVar.b();
                    } else {
                        try {
                            qVar.c(rVar.f8218c.f(byteBuffer));
                        } catch (k e10) {
                            qVar.a(e10.f8211b, e10.f8210a, e10.getMessage());
                        }
                    }
                    break;
                } catch (RuntimeException e11) {
                    Log.e("MethodChannel#" + rVar.f8217b, "Failed to handle method call result", e11);
                    return;
                }
        }
    }
}
