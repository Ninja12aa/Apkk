package m2;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import p2.C1675a;

/* renamed from: m2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1580a implements ObjectEncoder {

    /* renamed from: a, reason: collision with root package name */
    public static final C1580a f10865a = new C1580a();

    /* renamed from: b, reason: collision with root package name */
    public static final FieldDescriptor f10866b = android.support.v4.media.session.a.i(1, FieldDescriptor.builder("window"));

    /* renamed from: c, reason: collision with root package name */
    public static final FieldDescriptor f10867c = android.support.v4.media.session.a.i(2, FieldDescriptor.builder("logSourceMetrics"));

    /* renamed from: d, reason: collision with root package name */
    public static final FieldDescriptor f10868d = android.support.v4.media.session.a.i(3, FieldDescriptor.builder("globalMetrics"));

    /* renamed from: e, reason: collision with root package name */
    public static final FieldDescriptor f10869e = android.support.v4.media.session.a.i(4, FieldDescriptor.builder("appNamespace"));

    @Override // com.google.firebase.encoders.Encoder
    public final void encode(Object obj, ObjectEncoderContext objectEncoderContext) {
        C1675a c1675a = (C1675a) obj;
        ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
        objectEncoderContext2.add(f10866b, c1675a.f11486a);
        objectEncoderContext2.add(f10867c, c1675a.f11487b);
        objectEncoderContext2.add(f10868d, c1675a.f11488c);
        objectEncoderContext2.add(f10869e, c1675a.f11489d);
    }
}
