package X2;

import B.AbstractC0020i;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;

/* renamed from: X2.t1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0325t1 implements ObjectEncoder {

    /* renamed from: a, reason: collision with root package name */
    public static final C0325t1 f4011a = new C0325t1();

    static {
        AbstractC0020i.n(1, FieldDescriptor.builder("errorCode"));
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) {
        if (obj != null) {
            throw new ClassCastException();
        }
        throw null;
    }
}
