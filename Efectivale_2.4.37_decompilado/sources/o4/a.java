package o4;

import com.google.gson.TypeAdapterFactory;
import j4.l;
import j4.o;
import java.sql.Date;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class a extends o {

    /* renamed from: b, reason: collision with root package name */
    static final TypeAdapterFactory f14028b = new C0156a();

    /* renamed from: a, reason: collision with root package name */
    private final DateFormat f14029a;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* renamed from: o4.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class C0156a implements TypeAdapterFactory {
        C0156a() {
        }

        @Override // com.google.gson.TypeAdapterFactory
        public o a(j4.c cVar, p4.a aVar) {
            C0156a c0156a = null;
            if (aVar.c() != Date.class) {
                return null;
            }
            return new a(c0156a);
        }
    }

    /* synthetic */ a(C0156a c0156a) {
        this();
    }

    @Override // j4.o
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public synchronized Date b(q4.a aVar) {
        if (aVar.B0() == q4.b.NULL) {
            aVar.x0();
            return null;
        }
        try {
            return new Date(this.f14029a.parse(aVar.z0()).getTime());
        } catch (ParseException e6) {
            throw new l(e6);
        }
    }

    @Override // j4.o
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public synchronized void d(q4.c cVar, Date date) {
        String format;
        if (date == null) {
            format = null;
        } else {
            format = this.f14029a.format((java.util.Date) date);
        }
        cVar.E0(format);
    }

    private a() {
        this.f14029a = new SimpleDateFormat("MMM d, yyyy");
    }
}
