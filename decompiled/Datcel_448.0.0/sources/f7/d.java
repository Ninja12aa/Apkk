package f7;

import Q4.l;
import android.content.Context;
import java.util.HashMap;

/* loaded from: classes.dex */
public class d implements V6.b, j, i {

    /* renamed from: c, reason: collision with root package name */
    public static final HashMap f12017c = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    public Context f12018a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f12019b = false;

    public static f c(l lVar) {
        String str = lVar.f5458a;
        String str2 = lVar.f5462e;
        if (str2 == null) {
            str2 = null;
        }
        String str3 = lVar.f5464g;
        if (str3 == null) {
            str3 = null;
        }
        f fVar = new f();
        if (str == null) {
            throw new IllegalStateException("Nonnull field \"apiKey\" is null.");
        }
        fVar.f12022a = str;
        String str4 = lVar.f5459b;
        if (str4 == null) {
            throw new IllegalStateException("Nonnull field \"appId\" is null.");
        }
        fVar.f12023b = str4;
        if (str2 == null) {
            throw new IllegalStateException("Nonnull field \"messagingSenderId\" is null.");
        }
        fVar.f12024c = str2;
        if (str3 == null) {
            throw new IllegalStateException("Nonnull field \"projectId\" is null.");
        }
        fVar.f12025d = str3;
        fVar.f12026e = null;
        fVar.f12027f = lVar.f5460c;
        fVar.f12028g = lVar.f5463f;
        fVar.f12029h = null;
        fVar.f12030i = lVar.f5461d;
        fVar.f12031j = null;
        fVar.f12032k = null;
        fVar.l = null;
        fVar.m = null;
        fVar.f12033n = null;
        return fVar;
    }

    @Override // V6.b
    public final void onAttachedToEngine(V6.a aVar) {
        j.a(aVar.f7108c, this);
        i.b(aVar.f7108c, this);
        this.f12018a = aVar.f7106a;
    }

    @Override // V6.b
    public final void onDetachedFromEngine(V6.a aVar) {
        this.f12018a = null;
        j.a(aVar.f7108c, null);
        i.b(aVar.f7108c, null);
    }
}
