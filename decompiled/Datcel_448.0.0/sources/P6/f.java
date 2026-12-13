package P6;

import b5.C0444a;
import b5.C0445b;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import o5.m;
import org.apache.tika.mime.MimeTypesReaderMetKeys;
import org.apache.tika.parser.external.ExternalParsersConfigReaderMetKeys;

/* loaded from: classes.dex */
public final class f {

    /* renamed from: b, reason: collision with root package name */
    public static volatile f f5345b;

    /* renamed from: a, reason: collision with root package name */
    public HashMap f5346a = new HashMap();

    public f(C0445b c0445b) {
        HashMap hashMap = new HashMap();
        hashMap.put(ExternalParsersConfigReaderMetKeys.METADATA_KEY_ATTR, c0445b.f9426b.y());
        m mVar = c0445b.f9425a;
        hashMap.put(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR, mVar.f14685a.getValue());
        Object value = mVar.f14685a.g().getValue();
        hashMap.put(MimeTypesReaderMetKeys.MAGIC_PRIORITY_ATTR, value instanceof Long ? Double.valueOf(((Long) value).longValue()) : value);
        if (r2 == 0) {
            hashMap.put("childKeys", new ArrayList());
        } else {
            String[] strArr = new String[r2];
            d5.e eVar = new d5.e(new C0444a(c0445b, mVar.iterator()), 2);
            int i9 = 0;
            while (eVar.hasNext()) {
                strArr[i9] = ((C0445b) eVar.next()).f9426b.y();
                i9++;
            }
            hashMap.put("childKeys", Arrays.asList(strArr));
        }
        this.f5346a.put("snapshot", hashMap);
    }
}
