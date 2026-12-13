package s7;

import Z6.n;
import android.content.Context;
import android.util.LongSparseArray;
import android.view.View;
import e3.g;
import io.flutter.plugin.platform.f;
import java.util.Objects;
import r7.C1215b;
import r7.InterfaceC1216c;
import r7.r;
import r7.w;
import u7.C1313c;

/* renamed from: s7.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1244b {

    /* renamed from: a, reason: collision with root package name */
    public final n f16047a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f16048b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f16049c;

    public C1244b(n nVar) {
        this.f16047a = nVar;
    }

    public final f a(Context context, Object obj) {
        switch (this.f16048b) {
            case 0:
                r rVar = (r) obj;
                Objects.requireNonNull(rVar);
                return new C1243a(context, ((w) ((LongSparseArray) ((g) this.f16049c).f11555b).get(rVar.f15805a)).f15815e);
            default:
                if (((Integer) obj) == null) {
                    throw new IllegalStateException("An identifier is required to retrieve a View instance.");
                }
                Object e9 = ((C1313c) this.f16049c).e(r4.intValue());
                if (e9 instanceof f) {
                    return (f) e9;
                }
                if (e9 instanceof View) {
                    return new C1243a((View) e9);
                }
                throw new IllegalStateException("Unable to find a PlatformView or View instance: " + obj + ", " + e9);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1244b(C1313c c1313c) {
        this(Z6.w.f8220a);
        this.f16048b = 1;
        this.f16049c = c1313c;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1244b(g gVar) {
        this(C1215b.a());
        this.f16048b = 0;
        InterfaceC1216c.f15757r.getClass();
        this.f16049c = gVar;
    }
}
