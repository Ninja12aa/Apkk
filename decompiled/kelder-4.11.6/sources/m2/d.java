package m2;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import p2.C1679e;

/* loaded from: classes.dex */
public final class d implements ObjectEncoder {

    /* renamed from: a, reason: collision with root package name */
    public static final d f10875a = new d();

    /* renamed from: b, reason: collision with root package name */
    public static final FieldDescriptor f10876b = android.support.v4.media.session.a.i(1, FieldDescriptor.builder("logSource"));

    /* renamed from: c, reason: collision with root package name */
    public static final FieldDescriptor f10877c = android.support.v4.media.session.a.i(2, FieldDescriptor.builder("logEventDropped"));

    @Override // com.google.firebase.encoders.Encoder
    public final void encode(Object obj, ObjectEncoderContext objectEncoderContext) {
        C1679e c1679e = (C1679e) obj;
        ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
        objectEncoderContext2.add(f10876b, c1679e.f11503a);
        objectEncoderContext2.add(f10877c, c1679e.f11504b);
    }
}
