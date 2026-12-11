package X2;

import B.AbstractC0020i;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;

/* loaded from: classes.dex */
public final class O0 implements ObjectEncoder {

    /* renamed from: a, reason: collision with root package name */
    public static final O0 f3702a = new O0();

    static {
        AbstractC0020i.n(1, FieldDescriptor.builder("useCases"));
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) {
        if (obj != null) {
            throw new ClassCastException();
        }
        throw null;
    }
}
