package X2;

import B.AbstractC0020i;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;

/* renamed from: X2.a2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0213a2 implements ObjectEncoder {

    /* renamed from: a, reason: collision with root package name */
    public static final C0213a2 f3770a = new C0213a2();

    static {
        AbstractC0020i.n(1, FieldDescriptor.builder("confidence"));
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) {
        if (obj != null) {
            throw new ClassCastException();
        }
        throw null;
    }
}
