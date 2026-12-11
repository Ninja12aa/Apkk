package X2;

import B.AbstractC0020i;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.google.firebase.remoteconfig.RemoteConfigConstants;

/* loaded from: classes.dex */
public final class L0 implements ObjectEncoder {

    /* renamed from: a, reason: collision with root package name */
    public static final L0 f3680a = new L0();

    static {
        AbstractC0020i.n(10, AbstractC0020i.f(9, AbstractC0020i.f(8, AbstractC0020i.f(7, AbstractC0020i.f(6, AbstractC0020i.f(5, AbstractC0020i.f(4, AbstractC0020i.f(3, AbstractC0020i.f(2, AbstractC0020i.f(1, FieldDescriptor.builder(RemoteConfigConstants.RequestFieldKey.SDK_VERSION), "osBuild"), "brand"), "device"), "hardware"), "manufacturer"), "model"), "product"), "soc"), "socMetaBuildId"));
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) {
        if (obj != null) {
            throw new ClassCastException();
        }
        throw null;
    }
}
