package Y2;

import B.AbstractC0020i;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;

/* loaded from: classes.dex */
public final class P2 implements ObjectEncoder {

    /* renamed from: a, reason: collision with root package name */
    public static final P2 f4561a = new P2();

    static {
        AbstractC0020i.q(2, AbstractC0020i.o(1, FieldDescriptor.builder("classificationName"), "count"));
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) {
        if (obj != null) {
            throw new ClassCastException();
        }
        throw null;
    }
}
