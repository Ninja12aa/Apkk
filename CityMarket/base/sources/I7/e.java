package I7;

import androidx.annotation.NonNull;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: compiled from: JsonDataEncoderBuilder.java */
/* JADX INFO: loaded from: classes.dex */
public final class e implements H7.b<e> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final I7.a f2929e = new I7.a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final b f2930f = new b();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final c f2931g = new c();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f2932h = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f2933a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f2934b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final I7.a f2935c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f2936d;

    /* JADX INFO: compiled from: JsonDataEncoderBuilder.java */
    public static final class a implements G7.f<Date> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final SimpleDateFormat f2937a;

        static {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
            f2937a = simpleDateFormat;
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        }

        private a() {
        }

        public /* synthetic */ a(d dVar) {
            this();
        }

        @Override // G7.a
        public final void encode(@NonNull Object obj, @NonNull G7.g gVar) {
            gVar.add(f2937a.format((Date) obj));
        }
    }

    public e() {
        HashMap map = new HashMap();
        this.f2933a = map;
        HashMap map2 = new HashMap();
        this.f2934b = map2;
        this.f2935c = f2929e;
        this.f2936d = false;
        map2.put(String.class, f2930f);
        map.remove(String.class);
        map2.put(Boolean.class, f2931g);
        map.remove(Boolean.class);
        map2.put(Date.class, f2932h);
        map.remove(Date.class);
    }

    @Override // H7.b
    @NonNull
    public final H7.b registerEncoder(@NonNull Class cls, @NonNull G7.d dVar) {
        this.f2933a.put(cls, dVar);
        this.f2934b.remove(cls);
        return this;
    }
}
