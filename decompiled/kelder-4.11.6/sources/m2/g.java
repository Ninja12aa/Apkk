package m2;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import p2.C1681g;

/* loaded from: classes.dex */
public final class g implements ObjectEncoder {

    /* renamed from: a, reason: collision with root package name */
    public static final g f10882a = new g();

    /* renamed from: b, reason: collision with root package name */
    public static final FieldDescriptor f10883b = android.support.v4.media.session.a.i(1, FieldDescriptor.builder("startMs"));

    /* renamed from: c, reason: collision with root package name */
    public static final FieldDescriptor f10884c = android.support.v4.media.session.a.i(2, FieldDescriptor.builder("endMs"));

    @Override // com.google.firebase.encoders.Encoder
    public final void encode(Object obj, ObjectEncoderContext objectEncoderContext) {
        C1681g c1681g = (C1681g) obj;
        ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
        objectEncoderContext2.add(f10883b, c1681g.f11507a);
        objectEncoderContext2.add(f10884c, c1681g.f11508b);
    }
}
