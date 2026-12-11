package Y2;

import B.AbstractC0020i;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;

/* loaded from: classes.dex */
public final class X2 implements ObjectEncoder {

    /* renamed from: a, reason: collision with root package name */
    public static final X2 f4620a = new X2();

    static {
        AbstractC0020i.q(2, AbstractC0020i.o(1, FieldDescriptor.builder("inferenceCommonLogEvent"), "imageInfo"));
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) {
        if (obj != null) {
            throw new ClassCastException();
        }
        throw null;
    }
}
