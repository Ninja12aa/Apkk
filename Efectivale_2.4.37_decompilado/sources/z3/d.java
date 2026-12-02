package z3;

import com.google.firebase.encoders.DataEncoder;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.google.firebase.encoders.ValueEncoder;
import com.google.firebase.encoders.ValueEncoderContext;
import com.google.firebase.encoders.config.Configurator;
import com.google.firebase.encoders.config.EncoderConfig;
import j$.util.DesugarTimeZone;
import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class d implements EncoderConfig {

    /* renamed from: e, reason: collision with root package name */
    private static final ObjectEncoder f15564e = new ObjectEncoder() { // from class: z3.a
        @Override // com.google.firebase.encoders.ObjectEncoder
        public final void a(Object obj, Object obj2) {
            d.c(obj, (ObjectEncoderContext) obj2);
        }
    };

    /* renamed from: f, reason: collision with root package name */
    private static final ValueEncoder f15565f = new ValueEncoder() { // from class: z3.b
        @Override // com.google.firebase.encoders.ValueEncoder
        public final void a(Object obj, Object obj2) {
            ((ValueEncoderContext) obj2).d((String) obj);
        }
    };

    /* renamed from: g, reason: collision with root package name */
    private static final ValueEncoder f15566g = new ValueEncoder() { // from class: z3.c
        @Override // com.google.firebase.encoders.ValueEncoder
        public final void a(Object obj, Object obj2) {
            ((ValueEncoderContext) obj2).e(((Boolean) obj).booleanValue());
        }
    };

    /* renamed from: h, reason: collision with root package name */
    private static final b f15567h = new b(null);

    /* renamed from: a, reason: collision with root package name */
    private final Map f15568a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    private final Map f15569b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    private ObjectEncoder f15570c = f15564e;

    /* renamed from: d, reason: collision with root package name */
    private boolean f15571d = false;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a implements DataEncoder {
        a() {
        }

        @Override // com.google.firebase.encoders.DataEncoder
        public void a(Object obj, Writer writer) {
            e eVar = new e(writer, d.this.f15568a, d.this.f15569b, d.this.f15570c, d.this.f15571d);
            eVar.i(obj, false);
            eVar.r();
        }

        @Override // com.google.firebase.encoders.DataEncoder
        public String b(Object obj) {
            StringWriter stringWriter = new StringWriter();
            try {
                a(obj, stringWriter);
            } catch (IOException unused) {
            }
            return stringWriter.toString();
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private static final class b implements ValueEncoder {

        /* renamed from: a, reason: collision with root package name */
        private static final DateFormat f15573a;

        static {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
            f15573a = simpleDateFormat;
            simpleDateFormat.setTimeZone(DesugarTimeZone.getTimeZone("UTC"));
        }

        private b() {
        }

        @Override // com.google.firebase.encoders.ValueEncoder
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(Date date, ValueEncoderContext valueEncoderContext) {
            valueEncoderContext.d(f15573a.format(date));
        }

        /* synthetic */ b(a aVar) {
            this();
        }
    }

    public d() {
        m(String.class, f15565f);
        m(Boolean.class, f15566g);
        m(Date.class, f15567h);
    }

    public static /* synthetic */ void c(Object obj, ObjectEncoderContext objectEncoderContext) {
        throw new com.google.firebase.encoders.a("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
    }

    public DataEncoder i() {
        return new a();
    }

    public d j(Configurator configurator) {
        configurator.a(this);
        return this;
    }

    public d k(boolean z6) {
        this.f15571d = z6;
        return this;
    }

    @Override // com.google.firebase.encoders.config.EncoderConfig
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public d a(Class cls, ObjectEncoder objectEncoder) {
        this.f15568a.put(cls, objectEncoder);
        this.f15569b.remove(cls);
        return this;
    }

    public d m(Class cls, ValueEncoder valueEncoder) {
        this.f15569b.put(cls, valueEncoder);
        this.f15568a.remove(cls);
        return this;
    }
}
