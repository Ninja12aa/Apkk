package i2;

import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.config.EncoderConfig;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class t implements EncoderConfig {

    /* renamed from: d, reason: collision with root package name */
    private static final ObjectEncoder f12013d = new ObjectEncoder() { // from class: i2.s
        @Override // com.google.firebase.encoders.ObjectEncoder
        public final void a(Object obj, Object obj2) {
            String str;
            int i6 = t.f12014e;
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
    public static final /* synthetic */ int f12014e = 0;

    /* renamed from: a, reason: collision with root package name */
    private final Map f12015a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    private final Map f12016b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    private final ObjectEncoder f12017c = f12013d;

    @Override // com.google.firebase.encoders.config.EncoderConfig
    public final /* bridge */ /* synthetic */ EncoderConfig a(Class cls, ObjectEncoder objectEncoder) {
        this.f12015a.put(cls, objectEncoder);
        this.f12016b.remove(cls);
        return this;
    }

    public final u b() {
        return new u(new HashMap(this.f12015a), new HashMap(this.f12016b), this.f12017c);
    }
}
