package o4;

import com.google.gson.TypeAdapterFactory;
import j4.l;
import j4.o;
import java.sql.Time;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
final class b extends o {

    /* renamed from: b, reason: collision with root package name */
    static final TypeAdapterFactory f14027b = new a();

    /* renamed from: a, reason: collision with root package name */
    private final DateFormat f14028a;

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    class a implements TypeAdapterFactory {
        a() {
        }

        @Override // com.google.gson.TypeAdapterFactory
        public o a(j4.c cVar, p4.a aVar) {
            a aVar2 = null;
            if (aVar.c() != Time.class) {
                return null;
            }
            return new b(aVar2);
        }
    }

    /* synthetic */ b(a aVar) {
        this();
    }

    @Override // j4.o
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public synchronized Time b(q4.a aVar) {
        if (aVar.B0() == q4.b.NULL) {
            aVar.x0();
            return null;
        }
        try {
            return new Time(this.f14028a.parse(aVar.z0()).getTime());
        } catch (ParseException e6) {
            throw new l(e6);
        }
    }

    @Override // j4.o
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public synchronized void d(q4.c cVar, Time time) {
        String format;
        if (time == null) {
            format = null;
        } else {
            format = this.f14028a.format((Date) time);
        }
        cVar.E0(format);
    }

    private b() {
        this.f14028a = new SimpleDateFormat("hh:mm:ss a");
    }
}
