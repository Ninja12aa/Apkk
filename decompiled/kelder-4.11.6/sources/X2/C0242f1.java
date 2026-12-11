package X2;

import B.AbstractC0020i;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;

/* renamed from: X2.f1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0242f1 implements ObjectEncoder {

    /* renamed from: a, reason: collision with root package name */
    public static final C0242f1 f3811a = new C0242f1();

    static {
        AbstractC0020i.n(3, AbstractC0020i.f(2, AbstractC0020i.f(1, FieldDescriptor.builder("identifyLanguageConfidenceThreshold"), "identifyAllLanguagesConfidenceThreshold"), "confidenceThreshold"));
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) {
        if (obj != null) {
            throw new ClassCastException();
        }
        throw null;
    }
}
