package X2;

import B.AbstractC0020i;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;

/* loaded from: classes.dex */
public final class I0 implements ObjectEncoder {

    /* renamed from: a, reason: collision with root package name */
    public static final I0 f3665a = new I0();

    static {
        AbstractC0020i.n(5, AbstractC0020i.f(4, AbstractC0020i.f(3, AbstractC0020i.f(2, AbstractC0020i.f(1, FieldDescriptor.builder("inferenceCommonLogEvent"), "options"), "inputsFormats"), "outputFormats"), "modelInitializationMs"));
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) {
        if (obj != null) {
            throw new ClassCastException();
        }
        throw null;
    }
}
