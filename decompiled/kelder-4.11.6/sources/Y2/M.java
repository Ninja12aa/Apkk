package Y2;

import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ValueEncoder;
import com.google.firebase.encoders.config.EncoderConfig;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class M implements EncoderConfig {

    /* renamed from: V, reason: collision with root package name */
    public static final K f4528V = new K(1);

    /* renamed from: S, reason: collision with root package name */
    public Object f4529S;

    /* renamed from: T, reason: collision with root package name */
    public Object f4530T;

    /* renamed from: U, reason: collision with root package name */
    public Object f4531U;

    @Override // com.google.firebase.encoders.config.EncoderConfig
    public /* bridge */ /* synthetic */ EncoderConfig registerEncoder(Class cls, ObjectEncoder objectEncoder) {
        ((HashMap) this.f4529S).put(cls, objectEncoder);
        ((HashMap) this.f4530T).remove(cls);
        return this;
    }

    @Override // com.google.firebase.encoders.config.EncoderConfig
    public /* bridge */ /* synthetic */ EncoderConfig registerEncoder(Class cls, ValueEncoder valueEncoder) {
        ((HashMap) this.f4530T).put(cls, valueEncoder);
        ((HashMap) this.f4529S).remove(cls);
        return this;
    }
}
