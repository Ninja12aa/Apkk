package com.genexus.android.core.externalobjects;

import com.genexus.android.core.externalapi.h;
import com.genexus.android.core.externalapi.superapps.SuperAppExternalApi;
import com.genexus.android.websockets.WebSocketClient;
import java.io.File;
import java.io.IOException;
import java.util.List;
import org.apache.commons.io.FilenameUtils;

/* loaded from: classes.dex */
public class DataBaseAPI extends SuperAppExternalApi {
    private static final String BLOB_ZIP_FILE = "blobs.zip";
    private static final String METHOD_BACKUP = "backup";
    private static final String METHOD_RESTORE = "restore";
    public static final String OBJECT_NAME = "GeneXus.SD.Offline.DataBase";
    private static final short RESULT_APP_NOT_OFFLINE = 1;
    private static final short RESULT_DB_MD5_NOTMATCH = 3;
    public static final short RESULT_INTERNAL_ERROR = 9;
    private static final short RESULT_OK = 0;
    private static final short RESULT_PATH_INCORRECT = 2;
    private static final String TMP_DIRECTORY = "tmp";
    private final h.d mBackupDB;
    private final h.d mRestoreDB;

    class a implements h.d {
        a() {
        }

        @Override // com.genexus.android.core.externalapi.h.d
        public com.genexus.android.core.externalapi.m invoke(List list) {
            return com.genexus.android.core.externalapi.m.i(Short.valueOf(DataBaseAPI.backupAllDB((String) list.get(0))));
        }
    }

    class b implements h.d {
        b() {
        }

        @Override // com.genexus.android.core.externalapi.h.d
        public com.genexus.android.core.externalapi.m invoke(List list) {
            return com.genexus.android.core.externalapi.m.i(Short.valueOf(DataBaseAPI.restoreAllDB((String) list.get(0))));
        }
    }

    public DataBaseAPI(x2.m mVar) {
        super(mVar);
        a aVar = new a();
        this.mBackupDB = aVar;
        b bVar = new b();
        this.mRestoreDB = bVar;
        addMethodHandler(METHOD_BACKUP, 1, aVar);
        addMethodHandler(METHOD_RESTORE, 1, bVar);
    }

    public static short backupAllDB(String str) {
        u3.g0.f34465j.h(OBJECT_NAME, "backup db");
        if (!u3.g0.f34456a.get().a0()) {
            return RESULT_APP_NOT_OFFLINE;
        }
        if (!u3.g0.f34473r.i(str)) {
            u3.g0.f34465j.h(OBJECT_NAME, "path is null or empty");
            return RESULT_PATH_INCORRECT;
        }
        File file = new File(str);
        String parent = file.getParent();
        if (parent == null) {
            return RESULT_PATH_INCORRECT;
        }
        y3.y2.c(parent);
        String backupTmpDir = getBackupTmpDir(file, parent);
        if (!disconnectDB() || !backupDB(backupTmpDir)) {
            return (short) 9;
        }
        if (!zipDBImagesFolder(backupTmpDir + BLOB_ZIP_FILE) || !zipDBBackup(str, backupTmpDir)) {
            return (short) 9;
        }
        y3.d0.b(backupTmpDir);
        reconnectDB();
        return RESULT_OK;
    }

    private static boolean backupDB(String str) {
        String n10 = b2.a.f5233a.n();
        File file = new File(n10);
        String str2 = str + file.getName();
        try {
            u3.g0.f34465j.g("DB Backup sqlite file");
            if (y3.d0.a(n10, str2, false)) {
                u3.g0.f34465j.b("DB Backup wal file ");
                y3.d0.a(n10 + "-wal", str2 + "-wal", true);
                u3.g0.f34465j.b("DB Backup shm file ");
                y3.d0.a(n10 + "-shm", str2 + "-shm", true);
                String l10 = b2.a.f5233a.l();
                u3.g0.f34465j.b("DB Backup hashes file ");
                y3.d0.a(l10, str + new File(l10).getName(), true);
                u3.g0.f34465j.b("DB Backup md5 file ");
                if (!y3.d0.j(u3.g0.f34456a.get().y(), str + FilenameUtils.removeExtension(file.getName()) + ".md5")) {
                    return false;
                }
                u3.g0.f34465j.g("Backup Completed");
                return true;
            }
        } catch (IOException e10) {
            u3.g0.f34465j.c("Unable to backup database. " + e10.getMessage());
        }
        return false;
    }

    private static boolean disconnectDB() {
        return l3.l.a(new File(b2.a.f5233a.n()));
    }

    public static String getBackupTmpDir(File file, String str) {
        String removeExtension = FilenameUtils.removeExtension(file.getName());
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        String str2 = File.separator;
        sb2.append(str2);
        sb2.append(removeExtension);
        sb2.append(TMP_DIRECTORY);
        sb2.append(str2);
        String sb3 = sb2.toString();
        y3.y2.c(sb3);
        return sb3;
    }

    private static void reconnectDB() {
        File file = new File(b2.a.f5233a.n());
        u3.g0.f34456a.get().A0(h2.b.w(h2.e.c()));
        u3.g0.f34465j.b("begin connection to DB at startup : " + file.getAbsolutePath());
        u3.g0.f34474s.i(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
    }

    public static short restoreAllDB(String str) {
        u3.g0.f34465j.h(OBJECT_NAME, "restore db");
        if (!u3.g0.f34456a.get().a0()) {
            return RESULT_APP_NOT_OFFLINE;
        }
        if (!u3.g0.f34473r.i(str)) {
            u3.g0.f34465j.h(OBJECT_NAME, "path is null or empty");
            return RESULT_PATH_INCORRECT;
        }
        File file = new File(str);
        if (!file.exists()) {
            return RESULT_PATH_INCORRECT;
        }
        String parent = file.getParent();
        y3.y2.c(parent);
        String backupTmpDir = getBackupTmpDir(file, parent);
        if (!unzipDBBackup(str, backupTmpDir)) {
            return (short) 9;
        }
        if (!restoreMD5(backupTmpDir)) {
            return RESULT_DB_MD5_NOTMATCH;
        }
        if (!disconnectDB() || !restoreDB(backupTmpDir)) {
            return (short) 9;
        }
        if (!unzipDBImagesFolder(backupTmpDir + BLOB_ZIP_FILE)) {
            return (short) 9;
        }
        y3.d0.b(backupTmpDir);
        reconnectDB();
        return RESULT_OK;
    }

    private static boolean restoreDB(String str) {
        String n10 = b2.a.f5233a.n();
        String str2 = str + new File(n10).getName();
        try {
            u3.g0.f34465j.g("DB Restore sqlite file");
            if (y3.d0.a(str2, n10, false)) {
                u3.g0.f34465j.b("DB Restore wal file ");
                y3.d0.a(str2 + "-wal", n10 + "-wal", true);
                u3.g0.f34465j.b("DB Restore shm file ");
                y3.d0.a(str2 + "-shm", n10 + "-shm", true);
                String l10 = b2.a.f5233a.l();
                u3.g0.f34465j.b("DB Restore hashes file ");
                y3.d0.a(str + new File(l10).getName(), l10, true);
                u3.g0.f34465j.g("Restore Completed");
                return true;
            }
        } catch (IOException e10) {
            u3.g0.f34465j.c("Unable to restore database. " + e10.getMessage());
        }
        return false;
    }

    private static boolean restoreMD5(String str) {
        String f10 = y3.d0.f(str + FilenameUtils.removeExtension(new File(b2.a.f5233a.n()).getName()) + ".md5");
        u3.g0.f34465j.b("md5 in backup = " + f10);
        if (f10 != null && f10.equalsIgnoreCase(u3.g0.f34456a.get().y())) {
            return true;
        }
        u3.g0.f34465j.b("DB Backup md5 do not match ");
        return false;
    }

    private static boolean unzipDBBackup(String str, String str2) {
        if (!new File(str).exists() || !y3.y2.h(str, str2)) {
            return false;
        }
        u3.g0.f34465j.b("UnZip file successfully ");
        return true;
    }

    private static boolean unzipDBImagesFolder(String str) {
        if (!new File(str).exists()) {
            return true;
        }
        if (!y3.y2.h(str, b2.a.f5233a.t() + File.separator)) {
            return false;
        }
        u3.g0.f34465j.b("UnZip file successfully ");
        return true;
    }

    private static boolean zipDBBackup(String str, String str2) {
        File[] listFiles = new File(str2).listFiles();
        String[] strArr = new String[listFiles.length];
        u3.g0.f34465j.b("Files quantity : " + listFiles.length);
        if (listFiles.length == 0) {
            return false;
        }
        for (int i10 = 0; i10 < listFiles.length; i10++) {
            u3.g0.f34465j.b("Files FileName: " + listFiles[i10].getName());
            strArr[i10] = listFiles[i10].getAbsolutePath();
        }
        if (!y3.y2.i(strArr, str)) {
            return false;
        }
        u3.g0.f34465j.b("Zip file created " + str);
        return true;
    }

    private static boolean zipDBImagesFolder(String str) {
        File[] listFiles = new File(b2.a.f5233a.t()).listFiles();
        String[] strArr = new String[listFiles.length];
        u3.g0.f34465j.b("Files quantity : " + listFiles.length);
        if (listFiles.length <= 0) {
            return true;
        }
        for (int i10 = 0; i10 < listFiles.length; i10++) {
            u3.g0.f34465j.b("Files FileName: " + listFiles[i10].getName());
            strArr[i10] = listFiles[i10].getAbsolutePath();
        }
        if (!y3.y2.i(strArr, str)) {
            return false;
        }
        u3.g0.f34465j.b("Zip file created " + str);
        return true;
    }
}
