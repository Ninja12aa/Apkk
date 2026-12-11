package Y2;

import B.AbstractC0020i;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;

/* renamed from: Y2.x3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0575x3 implements ObjectEncoder {

    /* renamed from: a, reason: collision with root package name */
    public static final C0575x3 f4925a = new C0575x3();

    static {
        AbstractC0020i.q(5, AbstractC0020i.o(4, AbstractC0020i.o(3, AbstractC0020i.o(2, AbstractC0020i.o(1, FieldDescriptor.builder("detectorOptions"), "errorCodes"), "totalInitializationMs"), "loggingInitializationMs"), "otherErrors"));
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) {
        if (obj != null) {
            throw new ClassCastException();
        }
        throw null;
    }
}
