package Y2;

import B.AbstractC0020i;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;

/* renamed from: Y2.y4, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0585y4 implements ObjectEncoder {

    /* renamed from: a, reason: collision with root package name */
    public static final C0585y4 f5048a = new C0585y4();

    static {
        AbstractC0020i.q(3, AbstractC0020i.o(2, AbstractC0020i.o(1, FieldDescriptor.builder("language"), "durationMs"), "errorCode"));
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) {
        if (obj != null) {
            throw new ClassCastException();
        }
        throw null;
    }
}
