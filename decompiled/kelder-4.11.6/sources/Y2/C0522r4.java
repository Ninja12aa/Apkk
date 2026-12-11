package Y2;

import B.AbstractC0020i;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;

/* renamed from: Y2.r4, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0522r4 implements ObjectEncoder {

    /* renamed from: a, reason: collision with root package name */
    public static final C0522r4 f4861a = new C0522r4();

    static {
        AbstractC0020i.q(2, AbstractC0020i.o(1, FieldDescriptor.builder("subjectSegmenterOptions"), "errorCode"));
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) {
        if (obj != null) {
            throw new ClassCastException();
        }
        throw null;
    }
}
