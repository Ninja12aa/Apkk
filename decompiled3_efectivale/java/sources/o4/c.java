package o4;

import com.google.gson.TypeAdapterFactory;
import j4.o;
import java.sql.Timestamp;
import java.util.Date;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
class c extends o {

    /* renamed from: b, reason: collision with root package name */
    static final TypeAdapterFactory f14029b = new a();

    /* renamed from: a, reason: collision with root package name */
    private final o f14030a;

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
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
        Date date = (Date) this.f14030a.b(aVar);
        if (date != null) {
            return new Timestamp(date.getTime());
        }
        return null;
    }

    @Override // j4.o
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public void d(q4.c cVar, Timestamp timestamp) {
        this.f14030a.d(cVar, timestamp);
    }

    private c(o oVar) {
        this.f14030a = oVar;
    }
}
