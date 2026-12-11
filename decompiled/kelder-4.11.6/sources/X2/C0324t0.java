package X2;

import B.AbstractC0020i;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;

/* renamed from: X2.t0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0324t0 implements ObjectEncoder {

    /* renamed from: a, reason: collision with root package name */
    public static final C0324t0 f4010a = new C0324t0();

    static {
        AbstractC0020i.n(2, AbstractC0020i.f(1, FieldDescriptor.builder("maxResults"), "modelType"));
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) {
        if (obj != null) {
            throw new ClassCastException();
        }
        throw null;
    }
}
