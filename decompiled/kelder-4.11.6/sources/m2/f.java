package m2;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import p2.C1680f;

/* loaded from: classes.dex */
public final class f implements ObjectEncoder {

    /* renamed from: a, reason: collision with root package name */
    public static final f f10879a = new f();

    /* renamed from: b, reason: collision with root package name */
    public static final FieldDescriptor f10880b = android.support.v4.media.session.a.i(1, FieldDescriptor.builder("currentCacheSizeBytes"));

    /* renamed from: c, reason: collision with root package name */
    public static final FieldDescriptor f10881c = android.support.v4.media.session.a.i(2, FieldDescriptor.builder("maxCacheSizeBytes"));

    @Override // com.google.firebase.encoders.Encoder
    public final void encode(Object obj, ObjectEncoderContext objectEncoderContext) {
        C1680f c1680f = (C1680f) obj;
        ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
        objectEncoderContext2.add(f10880b, c1680f.f11505a);
        objectEncoderContext2.add(f10881c, c1680f.f11506b);
    }
}
