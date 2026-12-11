package X2;

import B.AbstractC0020i;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import io.flutter.plugins.firebase.analytics.Constants;

/* renamed from: X2.o1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0296o1 implements ObjectEncoder {

    /* renamed from: a, reason: collision with root package name */
    public static final C0296o1 f3996a = new C0296o1();

    static {
        AbstractC0020i.n(4, AbstractC0020i.f(3, AbstractC0020i.f(2, AbstractC0020i.f(1, FieldDescriptor.builder(Constants.NAME), com.facebook.appevents.internal.Constants.GP_IAP_TYPE), "version"), "featureLevel"));
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) {
        if (obj != null) {
            throw new ClassCastException();
        }
        throw null;
    }
}
