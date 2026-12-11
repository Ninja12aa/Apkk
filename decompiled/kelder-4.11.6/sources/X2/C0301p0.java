package X2;

import B.AbstractC0020i;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;

/* renamed from: X2.p0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0301p0 implements ObjectEncoder {

    /* renamed from: a, reason: collision with root package name */
    public static final C0301p0 f3998a = new C0301p0();

    static {
        AbstractC0020i.n(4, AbstractC0020i.f(3, AbstractC0020i.f(2, AbstractC0020i.f(1, FieldDescriptor.builder("durationMs"), "detectorOptions"), "eventType"), "errorCode"));
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) {
        if (obj != null) {
            throw new ClassCastException();
        }
        throw null;
    }
}
