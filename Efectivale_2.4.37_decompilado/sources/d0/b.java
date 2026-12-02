package d0;

import android.database.Cursor;
import android.database.MatrixCursor;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class b {
    public static Cursor a(Cursor cursor) {
        try {
            MatrixCursor matrixCursor = new MatrixCursor(cursor.getColumnNames(), cursor.getCount());
            while (cursor.moveToNext()) {
                Object[] objArr = new Object[cursor.getColumnCount()];
                for (int i6 = 0; i6 < cursor.getColumnCount(); i6++) {
                    int type = cursor.getType(i6);
                    if (type != 0) {
                        if (type != 1) {
                            if (type != 2) {
                                if (type != 3) {
                                    if (type == 4) {
                                        objArr[i6] = cursor.getBlob(i6);
                                    } else {
                                        throw new IllegalStateException();
                                    }
                                } else {
                                    objArr[i6] = cursor.getString(i6);
                                }
                            } else {
                                objArr[i6] = Double.valueOf(cursor.getDouble(i6));
                            }
                        } else {
                            objArr[i6] = Long.valueOf(cursor.getLong(i6));
                        }
                    } else {
                        objArr[i6] = null;
                    }
                }
                matrixCursor.addRow(objArr);
            }
            cursor.close();
            return matrixCursor;
        } catch (Throwable th) {
            cursor.close();
            throw th;
        }
    }

    public static int b(Cursor cursor, String str) {
        int columnIndex = cursor.getColumnIndex(str);
        if (columnIndex >= 0) {
            return columnIndex;
        }
        return cursor.getColumnIndexOrThrow("`" + str + "`");
    }
}
