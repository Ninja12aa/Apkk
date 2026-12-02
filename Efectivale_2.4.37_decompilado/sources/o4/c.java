package o4;

import com.google.gson.TypeAdapterFactory;
import j4.o;
import java.sql.Timestamp;
import java.util.Date;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
class c extends o {

    /* renamed from: b, reason: collision with root package name */
    static final TypeAdapterFactory f14032b = new a();

    /* renamed from: a, reason: collision with root package name */
    private final o f14033a;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a implements TypeAdapterFactory {
        a() {
        }

        @Override // com.google.gson.TypeAdapterFactory
        public o a(j4.c cVar, p4.a aVar) {
            a aVar2 = null;
            if (aVar.c() != Timestamp.class) {
                return null;
            }
            return new c(cVar.k(Date.class), aVar2);
        }
    }

    /* synthetic */ c(o oVar, a aVar) {
        this(oVar);
    }

    @Override // j4.o
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public Timestamp b(q4.a aVar) {
        Date date = (Date) this.f14033a.b(aVar);
        if (date != null) {
            return new Timestamp(date.getTime());
        }
        return null;
    }

    @Override // j4.o
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public void d(q4.c cVar, Timestamp timestamp) {
        this.f14033a.d(cVar, timestamp);
    }

    private c(o oVar) {
        this.f14033a = oVar;
    }
}
