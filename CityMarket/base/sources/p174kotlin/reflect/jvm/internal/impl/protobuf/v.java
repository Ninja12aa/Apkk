package p174kotlin.reflect.jvm.internal.impl.protobuf;

/* JADX INFO: compiled from: UninitializedMessageException.java */
/* JADX INFO: loaded from: classes3.dex */
public class v extends RuntimeException {
    public v(p pVar) {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }
}
