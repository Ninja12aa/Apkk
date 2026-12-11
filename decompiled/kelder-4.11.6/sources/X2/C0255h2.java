package X2;

import B.AbstractC0020i;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import io.flutter.plugins.firebase.analytics.Constants;

/* renamed from: X2.h2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0255h2 implements ObjectEncoder {

    /* renamed from: a, reason: collision with root package name */
    public static final C0255h2 f3932a = new C0255h2();

    static {
        AbstractC0020i.n(7, AbstractC0020i.f(6, AbstractC0020i.f(5, AbstractC0020i.f(4, AbstractC0020i.f(3, AbstractC0020i.f(2, AbstractC0020i.f(1, FieldDescriptor.builder("pipelineNamespace"), Constants.NAME), "clientLibraryName"), "clientLibraryVersion"), "minClientLibraryVersion"), "maxClientLibraryVersion"), "sourceProduct"));
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) {
        if (obj != null) {
            throw new ClassCastException();
        }
        throw null;
    }
}
