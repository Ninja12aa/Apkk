package X2;

import B.AbstractC0020i;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;

/* renamed from: X2.x1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0349x1 implements ObjectEncoder {

    /* renamed from: a, reason: collision with root package name */
    public static final C0349x1 f4023a = new C0349x1();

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
