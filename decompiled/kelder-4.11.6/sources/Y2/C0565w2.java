package Y2;

import B.AbstractC0020i;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;

/* renamed from: Y2.w2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0565w2 implements ObjectEncoder {

    /* renamed from: a, reason: collision with root package name */
    public static final C0565w2 f4917a = new C0565w2();

    static {
        AbstractC0020i.q(4, AbstractC0020i.o(3, AbstractC0020i.o(2, AbstractC0020i.o(1, FieldDescriptor.builder("cameraId"), "physicalCameraIds"), "deviceModel"), "enableMlDenoiser"));
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) {
        if (obj != null) {
            throw new ClassCastException();
        }
        throw null;
    }
}
