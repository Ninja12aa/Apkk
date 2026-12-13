package p7;

import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.util.Set;
import r2.C1187a;
import r2.C1190d;

/* renamed from: p7.M, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1075M extends ObjectInputStream {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15017a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1075M(InputStream inputStream, int i9) {
        super(inputStream);
        this.f15017a = i9;
    }

    @Override // java.io.ObjectInputStream
    public ObjectStreamClass readClassDescriptor() {
        switch (this.f15017a) {
            case 1:
                ObjectStreamClass resultClassDescriptor = super.readClassDescriptor();
                if (kotlin.jvm.internal.k.a(resultClassDescriptor.getName(), "com.facebook.appevents.AppEventsLogger$AccessTokenAppIdPair$SerializationProxyV1")) {
                    resultClassDescriptor = ObjectStreamClass.lookup(C1187a.class);
                } else if (kotlin.jvm.internal.k.a(resultClassDescriptor.getName(), "com.facebook.appevents.AppEventsLogger$AppEvent$SerializationProxyV2")) {
                    resultClassDescriptor = ObjectStreamClass.lookup(C1190d.class);
                }
                kotlin.jvm.internal.k.e(resultClassDescriptor, "resultClassDescriptor");
                return resultClassDescriptor;
            default:
                return super.readClassDescriptor();
        }
    }

    @Override // java.io.ObjectInputStream
    public Class resolveClass(ObjectStreamClass objectStreamClass) {
        switch (this.f15017a) {
            case 0:
                Set A8 = t2.c.A("java.util.Arrays$ArrayList", "java.util.ArrayList", "java.lang.String", "[Ljava.lang.String;");
                String name = objectStreamClass != null ? objectStreamClass.getName() : null;
                if (name == null || A8.contains(name)) {
                    return super.resolveClass(objectStreamClass);
                }
                throw new ClassNotFoundException(objectStreamClass.getName());
            default:
                return super.resolveClass(objectStreamClass);
        }
    }
}
