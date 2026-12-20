package m3;

import android.content.Context;
import e3.v;
import u3.g0;

/* loaded from: classes.dex */
public class c implements l3.h {

    /* renamed from: a, reason: collision with root package name */
    private final Context f30985a;

    public c(Context context) {
        this.f30985a = context;
    }

    @Override // l3.h
    public void a() {
        t3.b c10 = l3.i.c(this.f30985a, "domains");
        if (c10 != null) {
            t3.a d10 = c10.d("Domains");
            for (int i10 = 0; i10 < d10.length(); i10++) {
                g0.f34456a.getDefinition().F(new v(d10.M(i10)));
            }
        }
    }
}
