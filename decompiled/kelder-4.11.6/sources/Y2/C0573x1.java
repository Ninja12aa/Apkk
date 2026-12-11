package Y2;

import B.AbstractC0020i;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;

/* renamed from: Y2.x1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0573x1 implements ObjectEncoder {

    /* renamed from: a, reason: collision with root package name */
    public static final C0573x1 f4923a = new C0573x1();

    static {
        AbstractC0020i.q(1, FieldDescriptor.builder("format"));
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) {
        if (obj != null) {
            throw new ClassCastException();
        }
        throw null;
    }
}
