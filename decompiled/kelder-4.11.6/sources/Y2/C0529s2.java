package Y2;

import B.AbstractC0020i;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;

/* renamed from: Y2.s2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0529s2 implements ObjectEncoder {

    /* renamed from: a, reason: collision with root package name */
    public static final C0529s2 f4881a = new C0529s2();

    static {
        AbstractC0020i.q(3, AbstractC0020i.o(2, AbstractC0020i.o(1, FieldDescriptor.builder("identifyLanguageConfidenceThreshold"), "identifyAllLanguagesConfidenceThreshold"), "confidenceThreshold"));
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) {
        if (obj != null) {
            throw new ClassCastException();
        }
        throw null;
    }
}
