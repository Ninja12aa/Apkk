package Y2;

import B.AbstractC0020i;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;

/* loaded from: classes.dex */
public final class Z3 implements ObjectEncoder {

    /* renamed from: a, reason: collision with root package name */
    public static final Z3 f4632a = new Z3();

    /* renamed from: b, reason: collision with root package name */
    public static final FieldDescriptor f4633b = AbstractC0020i.p(1, FieldDescriptor.builder("errorCode"));

    @Override // com.google.firebase.encoders.Encoder
    public final void encode(Object obj, ObjectEncoderContext objectEncoderContext) {
        objectEncoderContext.add(f4633b, ((C0373a7) obj).f4644a);
    }
}
