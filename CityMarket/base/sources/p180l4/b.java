package p180l4;

import G.r;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.C3304t;
import p316te.M;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33032a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f33033b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f33034c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f33035d;

    public /* synthetic */ b(int i10, Object obj, Object obj2, Object obj3) {
        this.f33032a = i10;
        this.f33033b = obj;
        this.f33034c = obj2;
        this.f33035d = obj3;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x008b  */
    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z10;
        List<String> list;
        switch (this.f33032a) {
            case 0:
                R3.b it = (R3.b) obj;
                Intrinsics.checkNotNullParameter(it, "it");
                ((d) this.f33033b).getClass();
                String str = it.f6468a;
                Locale locale = Locale.ROOT;
                String lowerCase = str.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                String lowerCase2 = ((String) this.f33034c).toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                if (!Intrinsics.a(lowerCase, lowerCase2) || (list = it.f6478k) == null) {
                    z10 = false;
                } else {
                    String lowerCase3 = ((String) this.f33035d).toLowerCase(locale);
                    Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                    if (list.contains(lowerCase3)) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                }
                return Boolean.valueOf(z10);
            default:
                Throwable cause = (Throwable) obj;
                M m10 = (M) this.f33033b;
                Intrinsics.checkNotNullParameter(m10, "<this>");
                C3304t destination = (C3304t) this.f33034c;
                Intrinsics.checkNotNullParameter(destination, "destination");
                r transform = (r) this.f33035d;
                Intrinsics.checkNotNullParameter(transform, "transform");
                if (cause != null) {
                    Intrinsics.checkNotNullParameter(destination, "<this>");
                    Intrinsics.checkNotNullParameter(cause, "cause");
                    if (cause instanceof CancellationException) {
                        destination.b((CancellationException) cause);
                    } else {
                        destination.S(cause);
                    }
                } else {
                    destination.W(transform.invoke(m10.e()));
                }
                return Unit.f31176a;
        }
    }
}
