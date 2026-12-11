package X2;

import B.AbstractC0020i;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;

/* loaded from: classes.dex */
public final class V1 implements ObjectEncoder {

    /* renamed from: a, reason: collision with root package name */
    public static final V1 f3740a = new V1();

    static {
        AbstractC0020i.n(6, AbstractC0020i.f(5, AbstractC0020i.f(4, AbstractC0020i.f(3, AbstractC0020i.f(2, AbstractC0020i.f(1, FieldDescriptor.builder("inferenceCommonLogEvent"), "imageInfo"), "detectorOptions"), "loadDurationMs"), "sessionDurationMs"), "sessionTotalInferenceDurationMs"));
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) {
        if (obj != null) {
            throw new ClassCastException();
        }
        throw null;
    }
}
