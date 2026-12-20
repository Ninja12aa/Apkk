package va;

import com.google.android.gms.common.internal.ImagesContract;
import java.util.List;

/* loaded from: classes3.dex */
public interface n {

    /* renamed from: b, reason: collision with root package name */
    public static final a f35090b = new a(null);

    /* renamed from: a, reason: collision with root package name */
    public static final n f35089a = new a.C0305a();

    public static final class a {

        /* renamed from: va.n$a$a, reason: collision with other inner class name */
        private static final class C0305a implements n {
            @Override // va.n
            public List a(v vVar) {
                aa.k.f(vVar, ImagesContract.URL);
                return o9.o.h();
            }

            @Override // va.n
            public void b(v vVar, List list) {
                aa.k.f(vVar, ImagesContract.URL);
                aa.k.f(list, "cookies");
            }
        }

        private a() {
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }
    }

    List a(v vVar);

    void b(v vVar, List list);
}
