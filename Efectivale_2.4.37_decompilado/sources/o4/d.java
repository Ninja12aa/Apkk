package o4;

import com.google.gson.TypeAdapterFactory;
import java.sql.Date;
import java.sql.Timestamp;
import l4.d;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public static final boolean f14034a;

    /* renamed from: b, reason: collision with root package name */
    public static final d.b f14035b;

    /* renamed from: c, reason: collision with root package name */
    public static final d.b f14036c;

    /* renamed from: d, reason: collision with root package name */
    public static final TypeAdapterFactory f14037d;

    /* renamed from: e, reason: collision with root package name */
    public static final TypeAdapterFactory f14038e;

    /* renamed from: f, reason: collision with root package name */
    public static final TypeAdapterFactory f14039f;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a extends d.b {
        a(Class cls) {
            super(cls);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // l4.d.b
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Date d(java.util.Date date) {
            return new Date(date.getTime());
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class b extends d.b {
        b(Class cls) {
            super(cls);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // l4.d.b
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Timestamp d(java.util.Date date) {
            return new Timestamp(date.getTime());
        }
    }

    static {
        boolean z6;
        try {
            Class.forName("java.sql.Date");
            z6 = true;
        } catch (ClassNotFoundException unused) {
            z6 = false;
        }
        f14034a = z6;
        if (z6) {
            f14035b = new a(Date.class);
            f14036c = new b(Timestamp.class);
            f14037d = o4.a.f14028b;
            f14038e = o4.b.f14030b;
            f14039f = c.f14032b;
            return;
        }
        f14035b = null;
        f14036c = null;
        f14037d = null;
        f14038e = null;
        f14039f = null;
    }
}
