package com.genexus.db;

import b2.a;
import com.medallia.digital.mobilesdk.o2;
import h2.g;
import h2.w0;
import java.io.File;
import java.net.URI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class SQLAndroidBlobFileHelper {

    /* renamed from: a, reason: collision with root package name */
    private static List f7820a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    private static List f7821b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    private static List f7822c = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    private static List f7823d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f7824e = 0;

    private static String a(String str) {
        if (str.toLowerCase().startsWith(o2.f23978c) || !str.toLowerCase().contains("resources") || a.f5233a.a(str) == 0) {
            return str;
        }
        String s10 = w0.u().s();
        String str2 = "kbfile_" + str.replace(o2.f23978c, "_");
        return s10 + g.B0(str2) + "." + g.C0(str2);
    }

    public static void addDeletedBlobPath(String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        if (str.toLowerCase().startsWith("file://")) {
            URI create = URI.create(str);
            if ("file".equalsIgnoreCase(create.getScheme())) {
                str = create.getPath();
            }
        }
        f7821b.add(a(str));
    }

    public static void addInsertedBlobPath(String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        if (str.toLowerCase().startsWith("file://")) {
            URI create = URI.create(str);
            if ("file".equalsIgnoreCase(create.getScheme())) {
                str = create.getPath();
            }
        }
        f7820a.add(a(str));
    }

    private static String b(String str) {
        return g.B0(str) + "." + g.C0(str);
    }

    private static void c() {
        Iterator it = f7820a.iterator();
        while (it.hasNext()) {
            f7822c.add(b((String) it.next()));
        }
        Iterator it2 = f7821b.iterator();
        while (it2.hasNext()) {
            f7823d.add(b((String) it2.next()));
        }
    }

    public static List<String> getDeletedBlobs() {
        return f7821b;
    }

    public static List<String> getInsertedBlobs() {
        return f7820a;
    }

    public static void removeDeletedBlobsOnCommit() {
        c();
        for (String str : f7821b) {
            if (str != null && str.length() > 0 && !f7820a.contains(str) && !f7822c.contains(b(str))) {
                new File(str).delete();
            }
        }
        f7820a = new ArrayList();
        f7821b = new ArrayList();
        f7822c = new ArrayList();
        f7823d = new ArrayList();
    }

    public static void removeInsertedBlobsOnRollback() {
        c();
        for (String str : f7820a) {
            if (str != null && str.length() > 0 && !f7821b.contains(str) && !f7821b.contains(b(str))) {
                new File(str).delete();
            }
        }
        f7820a = new ArrayList();
        f7821b = new ArrayList();
        f7822c = new ArrayList();
        f7823d = new ArrayList();
    }
}
