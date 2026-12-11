package Y2;

import B.AbstractC0020i;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;

/* renamed from: Y2.k4, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0460k4 implements ObjectEncoder {

    /* renamed from: a, reason: collision with root package name */
    public static final C0460k4 f4775a = new C0460k4();

    static {
        AbstractC0020i.q(6, AbstractC0020i.o(5, AbstractC0020i.o(4, AbstractC0020i.o(3, AbstractC0020i.o(2, AbstractC0020i.o(1, FieldDescriptor.builder("appName"), "sessionId"), "startZoomLevel"), "endZoomLevel"), "durationMs"), "predictedArea"));
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) {
        if (obj != null) {
            throw new ClassCastException();
        }
        throw null;
    }
}
