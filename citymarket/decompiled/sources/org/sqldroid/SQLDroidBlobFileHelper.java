package org.sqldroid;

import com.genexus.db.SQLAndroidBlobFileHelper;

/* loaded from: classes3.dex */
public class SQLDroidBlobFileHelper {
    private static final String CLAZZ_FULL_NAME = "com.genexus.db.SQLAndroidBlobFileHelper";

    public static void removeDeletedBlobsOnCommit() {
        try {
            int i10 = SQLAndroidBlobFileHelper.f7824e;
            SQLAndroidBlobFileHelper.class.getMethod("removeDeletedBlobsOnCommit", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
        }
    }

    public static void removeInsertedBlobsOnRollback() {
        try {
            int i10 = SQLAndroidBlobFileHelper.f7824e;
            SQLAndroidBlobFileHelper.class.getMethod("removeInsertedBlobsOnRollback", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
        }
    }
}
