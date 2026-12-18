package o4;

import com.google.gson.TypeAdapterFactory;
import java.sql.Date;
import java.sql.Timestamp;
import l4.d;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public static final boolean f14031a;

    /* renamed from: b, reason: collision with root package name */
    public static final d.b f14032b;

    /* renamed from: c, reason: collision with root package name */
    public static final d.b f14033c;

    /* renamed from: d, reason: collision with root package name */
    public static final TypeAdapterFactory f14034d;

    /* renamed from: e, reason: collision with root package name */
    public static final TypeAdapterFactory f14035e;

    /* renamed from: f, reason: collision with root package name */
    public static final TypeAdapterFactory f14036f;

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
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

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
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
        f14031a = z6;
        if (z6) {
            f14032b = new a(Date.class);
            f14033c = new b(Timestamp.class);
            f14034d = o4.a.f14025b;
            f14035e = o4.b.f14027b;
            f14036f = c.f14029b;
            return;
        }
        f14032b = null;
        f14033c = null;
        f14034d = null;
        f14035e = null;
        f14036f = null;
    }
}
