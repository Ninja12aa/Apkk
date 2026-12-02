package o5;

import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.util.Set;
import u1.C1766a;
import u1.C1769d;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: o5.G, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1510G extends ObjectInputStream {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f12238H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1510G(InputStream inputStream, int i6) {
        super(inputStream);
        this.f12238H = i6;
    }

    @Override // java.io.ObjectInputStream
    public ObjectStreamClass readClassDescriptor() {
        switch (this.f12238H) {
            case 1:
                ObjectStreamClass readClassDescriptor = super.readClassDescriptor();
                if (G5.i.a(readClassDescriptor.getName(), "com.facebook.appevents.AppEventsLogger$AccessTokenAppIdPair$SerializationProxyV1")) {
                    readClassDescriptor = ObjectStreamClass.lookup(C1766a.class);
                } else if (G5.i.a(readClassDescriptor.getName(), "com.facebook.appevents.AppEventsLogger$AppEvent$SerializationProxyV2")) {
                    readClassDescriptor = ObjectStreamClass.lookup(C1769d.class);
                }
                G5.i.e("resultClassDescriptor", readClassDescriptor);
                return readClassDescriptor;
            default:
                return super.readClassDescriptor();
        }
    }

    @Override // java.io.ObjectInputStream
    public Class resolveClass(ObjectStreamClass objectStreamClass) {
        String str;
        switch (this.f12238H) {
            case 0:
                Set c6 = t5.v.c("java.util.Arrays$ArrayList", "java.util.ArrayList", "java.lang.String", "[Ljava.lang.String;");
                if (objectStreamClass != null) {
                    str = objectStreamClass.getName();
                } else {
                    str = null;
                }
                if (str != null && !c6.contains(str)) {
                    throw new ClassNotFoundException(objectStreamClass.getName());
                }
                return super.resolveClass(objectStreamClass);
            default:
                return super.resolveClass(objectStreamClass);
        }
    }
}
