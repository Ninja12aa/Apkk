package X2;

import B.AbstractC0020i;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.google.firebase.remoteconfig.RemoteConfigConstants;

/* renamed from: X2.d2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0231d2 implements ObjectEncoder {

    /* renamed from: a, reason: collision with root package name */
    public static final C0231d2 f3798a = new C0231d2();

    static {
        AbstractC0020i.n(5, AbstractC0020i.f(4, AbstractC0020i.f(3, FieldDescriptor.builder("languageOption"), "isUsingLegacyApi"), RemoteConfigConstants.RequestFieldKey.SDK_VERSION));
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) {
        if (obj != null) {
            throw new ClassCastException();
        }
        throw null;
    }
}
