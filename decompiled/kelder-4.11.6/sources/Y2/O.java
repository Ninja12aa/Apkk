package Y2;

import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.Date;

/* loaded from: classes.dex */
public abstract class O {
    public static Object a(ArrayList arrayList, FileInputStream fileInputStream) {
        m4.q qVar = new m4.q(fileInputStream);
        m4.r rVar = new m4.r(qVar, arrayList);
        Object readObject = rVar.readObject();
        try {
            fileInputStream.close();
            qVar.close();
            rVar.close();
            return readObject;
        } catch (Throwable th) {
            th.printStackTrace();
            return readObject;
        }
    }

    public static m4.f b(FileInputStream fileInputStream) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(m4.f.class);
        arrayList.add(ArrayList.class);
        arrayList.add(m4.c.class);
        arrayList.add(Enum.class);
        arrayList.add(String.class);
        arrayList.add(Date.class);
        arrayList.add(Long.class);
        arrayList.add(m4.u.class);
        arrayList.add(m4.b.class);
        return (m4.f) a(arrayList, fileInputStream);
    }

    public static m4.k c(FileInputStream fileInputStream) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(m4.k.class);
        arrayList.add(m4.j.class);
        arrayList.add(String.class);
        arrayList.add(Long.class);
        arrayList.add(Integer.class);
        arrayList.add(ArrayList.class);
        return (m4.k) a(arrayList, fileInputStream);
    }
}
