package X2;

import B.AbstractC0020i;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;

/* loaded from: classes.dex */
public final class B1 implements ObjectEncoder {

    /* renamed from: a, reason: collision with root package name */
    public static final B1 f3651a = new B1();

    static {
        AbstractC0020i.n(2, AbstractC0020i.f(1, FieldDescriptor.builder("isFaceMeshEnabled"), "useCase"));
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) {
        if (obj != null) {
            throw new ClassCastException();
        }
        throw null;
    }
}
