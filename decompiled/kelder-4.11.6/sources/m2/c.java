package m2;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import io.flutter.plugins.firebase.crashlytics.Constants;
import p2.C1678d;

/* loaded from: classes.dex */
public final class c implements ObjectEncoder {

    /* renamed from: a, reason: collision with root package name */
    public static final c f10872a = new c();

    /* renamed from: b, reason: collision with root package name */
    public static final FieldDescriptor f10873b = android.support.v4.media.session.a.i(1, FieldDescriptor.builder("eventsDroppedCount"));

    /* renamed from: c, reason: collision with root package name */
    public static final FieldDescriptor f10874c = android.support.v4.media.session.a.i(3, FieldDescriptor.builder(Constants.REASON));

    @Override // com.google.firebase.encoders.Encoder
    public final void encode(Object obj, ObjectEncoderContext objectEncoderContext) {
        C1678d c1678d = (C1678d) obj;
        ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
        objectEncoderContext2.add(f10873b, c1678d.f11500a);
        objectEncoderContext2.add(f10874c, c1678d.f11501b);
    }
}
