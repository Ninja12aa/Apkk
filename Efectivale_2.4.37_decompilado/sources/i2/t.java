package i2;

import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.config.EncoderConfig;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class t implements EncoderConfig {

    /* renamed from: d, reason: collision with root package name */
    private static final ObjectEncoder f12016d = new ObjectEncoder() { // from class: i2.s
        @Override // com.google.firebase.encoders.ObjectEncoder
        public final void a(Object obj, Object obj2) {
            String str;
            int i6 = t.f12017e;
            String valueOf = String.valueOf(obj.getClass().getCanonicalName());
            if (valueOf.length() != 0) {
                str = "Couldn't find encoder for type ".concat(valueOf);
            } else {
                str = new String("Couldn't find encoder for type ");
            }
            throw new com.google.firebase.encoders.a(str);
        }
    };

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f12017e = 0;

    /* renamed from: a, reason: collision with root package name */
    private final Map f12018a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    private final Map f12019b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    private final ObjectEncoder f12020c = f12016d;

    @Override // com.google.firebase.encoders.config.EncoderConfig
    public final /* bridge */ /* synthetic */ EncoderConfig a(Class cls, ObjectEncoder objectEncoder) {
        this.f12018a.put(cls, objectEncoder);
        this.f12019b.remove(cls);
        return this;
    }

    public final u b() {
        return new u(new HashMap(this.f12018a), new HashMap(this.f12019b), this.f12020c);
    }
}
