package io.sentry.internal.modules;

import io.sentry.ILogger;
import io.sentry.SentryLevel;
import java.net.URL;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b extends c {

    /* renamed from: e, reason: collision with root package name */
    public final Pattern f9943e;

    /* renamed from: f, reason: collision with root package name */
    public final Pattern f9944f;

    /* renamed from: g, reason: collision with root package name */
    public final ClassLoader f9945g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(ILogger iLogger) {
        super(iLogger);
        ClassLoader classLoader = b.class.getClassLoader();
        this.f9943e = Pattern.compile(".*/(.+)!/META-INF/MANIFEST.MF");
        this.f9944f = Pattern.compile("(.*?)-(\\d+\\.\\d+.*).jar");
        this.f9945g = io.sentry.util.a.d(classLoader);
    }

    @Override // io.sentry.internal.modules.c
    public final Map b() {
        String str;
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        try {
            Enumeration<URL> resources = this.f9945g.getResources("META-INF/MANIFEST.MF");
            while (resources.hasMoreElements()) {
                Matcher matcher = this.f9943e.matcher(resources.nextElement().toString());
                a aVar = null;
                if (matcher.matches() && matcher.groupCount() == 1) {
                    str = matcher.group(1);
                } else {
                    str = null;
                }
                if (str != null) {
                    Matcher matcher2 = this.f9944f.matcher(str);
                    if (matcher2.matches() && matcher2.groupCount() == 2) {
                        aVar = new a(matcher2.group(1), matcher2.group(2));
                    }
                }
                if (aVar != null) {
                    arrayList.add(aVar);
                }
            }
        } catch (Throwable th) {
            this.f9947a.E(SentryLevel.ERROR, "Unable to detect modules via manifest files.", th);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            a aVar2 = (a) it.next();
            hashMap.put(aVar2.f9941a, aVar2.f9942b);
        }
        return hashMap;
    }
}
