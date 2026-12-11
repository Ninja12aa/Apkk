package Y2;

import B.AbstractC0020i;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import io.flutter.plugins.firebase.analytics.Constants;

/* renamed from: Y2.f4, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0415f4 implements ObjectEncoder {

    /* renamed from: a, reason: collision with root package name */
    public static final C0415f4 f4701a = new C0415f4();

    static {
        AbstractC0020i.q(7, AbstractC0020i.o(6, AbstractC0020i.o(5, AbstractC0020i.o(4, AbstractC0020i.o(3, AbstractC0020i.o(2, AbstractC0020i.o(1, FieldDescriptor.builder("pipelineNamespace"), Constants.NAME), "clientLibraryName"), "clientLibraryVersion"), "minClientLibraryVersion"), "maxClientLibraryVersion"), "sourceProduct"));
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) {
        if (obj != null) {
            throw new ClassCastException();
        }
        throw null;
    }
}
