package org.sqldroid;

import android.content.Context;

/* loaded from: classes3.dex */
public class SQLDroidHelper {
    private static ISQLDroidData mData;

    public static String getSQLDroidData() {
        return mData.getSQLDroidData();
    }

    public static void initialize(Context context, ISQLDroidData iSQLDroidData) {
        mData = iSQLDroidData;
    }
}
